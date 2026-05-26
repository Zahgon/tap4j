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

import java.nio.charset.Charset;

/**
 * Options used by a representer.
 *
 * @since 0.1
 */
public class DumperOptions {

    /**
     * Default number of spaces.
     */
    static final int DEFAULT_SPACES = 4;

    /**
     * Verbose diagnostics.
     */
    private boolean printDiagnostics = Boolean.FALSE;

    /**
     * Verbose subtests.
     */
    private boolean printSubtests = Boolean.TRUE;

    /**
     * Allow an empty (or missing) Plan.
     */
    private boolean allowEmptyTestPlan = Boolean.TRUE;

    /**
     * Indentation.
     */
    private int indent = 0;

    /**
     * Number of spaces for a tab.
     */
    private int spaces = DEFAULT_SPACES;

    /**
     * Charset.
     */
    private String charset = Charset.defaultCharset().toString();

    /**
     * Default constructor.
     */
    public DumperOptions() {
    }

    /**
     * @return the printDiagnostics
     */
    public boolean isPrintDiagnostics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param printDiagnostics the printDiagnostics to set
     */
    public void setPrintDiagnostics(boolean printDiagnostics) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the printSubtests
     */
    public boolean isPrintSubtests() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param printSubtests the printSubtests to set
     */
    public void setPrintSubtests(boolean printSubtests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param indent the indent to set
     */
    public void setIndent(int indent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the indent
     */
    public int getIndent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param spaces the spaces to set
     */
    public void setSpaces(int spaces) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the spaces
     */
    public int getSpaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param allowEmptyTestPlan the allowEmptyTestPlan to set
     */
    public void setAllowEmptyTestPlan(boolean allowEmptyTestPlan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the allowEmptyTestPlan
     */
    public boolean isAllowEmptyTestPlan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return the charset
     */
    public String getCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param charset the charset to set
     */
    public void setCharset(String charset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
