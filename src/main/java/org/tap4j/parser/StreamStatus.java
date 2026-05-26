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

import org.tap4j.model.TapElement;
import org.tap4j.model.TestSet;

/**
 * StreamStatus for parsers. Stores information about a parser in certain moment
 * of the parsing method.
 *
 * @since 3.0
 */
public class StreamStatus {

    /**
     * If it processed only the first line.
     */
    private boolean firstLine = true;

    /**
     * If the plan must come before the test result.
     */
    private boolean planBeforeTestResult = false;

    /**
     * The last line processed.
     */
    private String lastLine = null;

    /**
     * The last element parsed.
     */
    private TapElement lastParsedElement = null;

    /**
     * Indicator of the base indentation level. Usually defined by the TAP
     * Header.
     */
    private int indentationLevel = 0;

    /**
     * If we are processing a YAMLish block.
     */
    private boolean currentlyInYaml = false;

    /**
     * The indentation of the Yaml block.
     */
    private String yamlIndentation = "";

    /**
     * Diagnostics buffer.
     */
    private final StringBuilder diagnosticBuffer = new StringBuilder();

    /**
     * The immutable test set.
     */
    private final TestSet testSet = new TestSet();

    /**
     * Default constructor.
     */
    public StreamStatus() {
        super();
    }

    /**
     * @return if is first line
     */
    public boolean isFirstLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param firstLine is first line value
     */
    public void setFirstLine(boolean firstLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the planBeforeTestResult
     */
    public boolean isPlanBeforeTestResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param planBeforeTestResult the planBeforeTestResult to set
     */
    public void setPlanBeforeTestResult(boolean planBeforeTestResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the lastLine
     */
    public String getLastLine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param lastLine the lastLine to set
     */
    public void setLastLine(String lastLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the lastParsedElement
     */
    public TapElement getLastParsedElement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param lastParsedElement the lastParsedElement to set
     */
    public void setLastParsedElement(TapElement lastParsedElement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the baseIndentationLevel
     */
    public int getIndentationLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param indentationLevel the baseIndentationLevel to set
     */
    public void setIndentationLevel(int indentationLevel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the currentlyInYaml
     */
    public boolean isInYaml() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param currentlyInYaml the currentlyInYaml to set
     */
    public void setInYaml(boolean currentlyInYaml) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the diagnosticBuffer
     */
    public StringBuilder getDiagnosticBuffer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the testSet
     */
    public TestSet getTestSet() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the yamlIndentation
     */
    public String getYamlIndentation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param yamlIndentation the yamlIndentation to set
     */
    public void setYamlIndentation(String yamlIndentation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
