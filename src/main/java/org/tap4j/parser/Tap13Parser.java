/*
 * The MIT License
 *
 * Copyright (c) 2010 tap4j team (see AUTHORS)
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN
 * THE SOFTWARE.
 */
package org.tap4j.parser;

import org.tap4j.model.BailOut;
import org.tap4j.model.Comment;
import org.tap4j.model.Footer;
import org.tap4j.model.Header;
import org.tap4j.model.Plan;
import org.tap4j.model.TapElement;
import org.tap4j.model.TapElementFactory;
import org.tap4j.model.TestResult;
import org.tap4j.model.TestSet;
import org.tap4j.model.Text;
import org.yaml.snakeyaml.Yaml;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.UnsupportedCharsetException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * TAP 13 parser.
 *
 * @since 1.0
 */
public class Tap13Parser implements Parser {

    /**
     * Logger.
     */
    private static final Logger LOGGER = Logger.getLogger(Tap13Parser.class.getCanonicalName());

    /**
     * UTF-8 encoding constant.
     */
    private static final String UTF8_ENCODING = "UTF-8";

    /**
     * Stack of stream status information bags. Every bag stores state of the parser
     * related to certain indentation level. This is to support subtest feature.
     */
    private final Stack<StreamStatus> states = new Stack<>();

    /**
     * The current state.
     */
    private StreamStatus state = null;

    private int baseIndentation;

    /**
     * Decoder used. This is only used when trying to parse something that is
     * encoded (like a raw file or byte stream) and the encoding isn't otherwise
     * known.
     */
    private CharsetDecoder decoder;

    /**
     * Require a TAP plan.
     */
    private final boolean planRequired;

    /**
     * Enable subtests.
     */
    private final boolean enableSubtests;

    /**
     * A stack that holds subtests for which we don't know exact parent yet.
     */
    private final Stack<StreamStatus> subStack = new Stack<>();

    /**
     * Remove corrupted YAML. YAML parser error should not cause TAP parser error.
     * The content that failed to be parsed as YAML will be just removed from the TAP diagnostic data.
     * Switched off by default.
     */
    private final boolean removeYamlIfCorrupted;

    /**
     * Parser Constructor.
     *
     * A parser constructed this way will enforce that any input should include
     * a plan.
     *
     * @param encoding Encoding. This will not matter when parsing sources that
     * are already decoded (e.g. {@link String} or {@link Readable}), but it
     * will be used in the {@link #parseFile} method (whether or not it is the
     * right encoding for the File being parsed).
     * @param enableSubtests Whether subtests are enabled or not
     */
    public Tap13Parser(String encoding, boolean enableSubtests) {
        this(encoding, enableSubtests, true);
    }

    /**
     * Parser Constructor.
     *
     * @param encoding Encoding. This will not matter when parsing sources that
     * are already decoded (e.g. {@link String} or {@link Readable}), but it
     * will be used in the {@link #parseFile} method (whether or not it is the
     * right encoding for the File being parsed).
     * @param enableSubtests Whether subtests are enabled or not
     * @param planRequired flag that defines whether a plan is required or not
     */
    public Tap13Parser(String encoding, boolean enableSubtests, boolean planRequired) {
        this(encoding, enableSubtests, planRequired, false);
    }

    /**
     * Parser Constructor.
     *
     * @param encoding Encoding. This will not matter when parsing sources that
     * are already decoded (e.g. {@link String} or {@link Readable}), but it
     * will be used in the {@link #parseFile} method (whether or not it is the
     * right encoding for the File being parsed).
     * @param enableSubtests Whether subtests are enabled or not
     * @param planRequired flag that defines whether a plan is required or not
     * @param removeYamlIfCorrupted flag that defines whether a corrupted YAML content will be removed without causing whole TAP processing failure
     */
    public Tap13Parser(String encoding, boolean enableSubtests, boolean planRequired, boolean removeYamlIfCorrupted) {
        super();
        /*
         * Resolving the encoding name to a CharsetDecoder here has two
         * benefits. First, if it isn't known or supported, the caller finds out
         * as early as possible. Second, a decoder obtained this way will check
         * the validity of its input and throw exceptions if it doesn't match
         * the encoding. All the other ways to specify an encoding result in a
         * default behavior to silently drop or change data ... not great in a
         * testing tool.
         */
        try {
            if (null != encoding) {
                this.decoder = Charset.forName(encoding).newDecoder();
            }
        } catch (UnsupportedCharsetException uce) {
            throw new ParserException(String.format("Invalid encoding: %s", encoding), uce);
        }
        this.enableSubtests = enableSubtests;
        this.planRequired = planRequired;
        this.removeYamlIfCorrupted = removeYamlIfCorrupted;
    }

    /**
     * Parser Constructor.
     *
     * A parser created with this constructor will assume that any input to the
     * {@link #parseFile} method is encoded in {@code UTF-8}.
     *
     * @param enableSubtests Whether subtests are enabled or not
     */
    public Tap13Parser(boolean enableSubtests) {
        this(UTF8_ENCODING, enableSubtests);
    }

    /**
     * Parser Constructor.
     *
     * A parser created with this constructor will assume that any input to the
     * {@link #parseFile} method is encoded in {@code UTF-8}, and will not
     * recognize subtests.
     */
    public Tap13Parser() {
        this(UTF8_ENCODING, false);
    }

    /**
     * Saves the current state in the stack.
     * @param indentation state indentation
     */
    private void pushState(int indentation) {
        states.push(state);
        state = new StreamStatus();
        state.setIndentationLevel(indentation);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public TestSet parseTapStream(String tapStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public TestSet parseFile(File tapFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public TestSet parseTapStream(Readable tapStream) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse a TAP line.
     *
     * @param tapLineOrig TAP line
     */
    public void parseLine(String tapLineOrig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Called after the rest of the stream has been processed.
     */
    private void onFinish() {
        if (planRequired && state.getTestSet().getPlan() == null) {
            throw new ParserException("Missing TAP Plan.");
        }
        parseDiagnostics();
        while (!states.isEmpty() && state.getIndentationLevel() > baseIndentation) {
            state = states.pop();
        }
    }

    /* -- Utility methods --*/
    /**
     * <p>
     * Checks if there is any diagnostic information on the diagnostic buffer.
     * </p>
     * <p>
     * If so, tries to parse it using snakeyaml.
     * </p>
     */
    private void parseDiagnostics() {
        // If we found any meta, then process it with SnakeYAML
        if (state.getDiagnosticBuffer().length() > 0) {
            if (state.getLastParsedElement() == null) {
                throw new ParserException("Found diagnostic information without a previous TAP element.");
            }
            try {
                @SuppressWarnings("unchecked")
                Map<String, Object> metaIterable = (Map<String, Object>) new Yaml().load(state.getDiagnosticBuffer().toString());
                state.getLastParsedElement().setDiagnostic(metaIterable);
            } catch (Exception ex) {
                if (this.removeYamlIfCorrupted) {
                    Map<String, Object> metaInfo = new HashMap<>();
                    metaInfo.put("TAP processing error", "could not parse original diagnostic YAML data");
                    state.getLastParsedElement().setDiagnostic(metaInfo);
                } else {
                    throw new ParserException("Error parsing YAML [" + state.getDiagnosticBuffer().toString() + "]: " + ex.getMessage(), ex);
                }
            }
            this.state.getDiagnosticBuffer().setLength(0);
        }
    }
}
