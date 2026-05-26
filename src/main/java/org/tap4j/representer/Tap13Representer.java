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
package org.tap4j.representer;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;
import org.tap4j.model.BailOut;
import org.tap4j.model.Comment;
import org.tap4j.model.Footer;
import org.tap4j.model.Header;
import org.tap4j.model.Plan;
import org.tap4j.model.TapElement;
import org.tap4j.model.TestResult;
import org.tap4j.model.TestSet;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.DumperOptions.LineBreak;
import org.yaml.snakeyaml.Yaml;

/**
 * A TAP 13 representer.
 *
 * @since 1.0
 */
public class Tap13Representer implements Representer {

    /**
     * Line separator.
     */
    private static final CharSequence LINE_SEPARATOR = "\n";

    /**
     * Dumper options.
     */
    private final org.tap4j.representer.DumperOptions options;

    /**
     * YAML parser and emitter.
     */
    private Yaml yaml = null;

    /**
     * Default constructor.
     */
    public Tap13Representer() {
        this(new org.tap4j.representer.DumperOptions());
    }

    /**
     * @param options Dumper options
     */
    public Tap13Representer(org.tap4j.representer.DumperOptions options) {
        super();
        this.options = options;
        if (options.isPrintDiagnostics()) {
            final DumperOptions yamlDumperOptions = new DumperOptions();
            yamlDumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
            yamlDumperOptions.setLineBreak(LineBreak.getPlatformLineBreak());
            yamlDumperOptions.setExplicitStart(true);
            yamlDumperOptions.setExplicitEnd(true);
            yaml = new Yaml(yamlDumperOptions);
        }
    }

    /**
     * @return the options
     */
    public org.tap4j.representer.DumperOptions getOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    public String representData(TestSet testSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param pw Print Writer
     * @param tapResult TAP test result
     */
    protected void printTapLine(PrintWriter pw, TapElement tapResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param pw Print Writer
     * @param testResult TAP test result
     */
    protected void printTestResult(PrintWriter pw, TestResult testResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param pw Print Writer
     * @param bailOut Bail Out!
     */
    protected void printBailOut(PrintWriter pw, BailOut bailOut) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param pw Print Writer
     * @param footer Footer
     */
    protected void printFooter(PrintWriter pw, Footer footer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param pw Print Writer
     * @param plan Plan
     */
    protected void printPlan(PrintWriter pw, Plan plan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param pw Print Writer
     * @param header Header
     */
    protected void printHeader(PrintWriter pw, Header header) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param pw Print Writer
     * @param comment Comment
     */
    protected void printComment(PrintWriter pw, Comment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Prints diagnostic of the TAP Element into the Print Writer.
     *
     * @param pw Print Writer
     * @param tapElement TAP element
     */
    protected void printDiagnostic(PrintWriter pw, TapElement tapElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Print filler.
     *
     * @param pw Print Writer
     */
    protected void printFiller(PrintWriter pw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
