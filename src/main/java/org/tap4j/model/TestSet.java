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
package org.tap4j.model;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;
import org.tap4j.util.StatusValues;

/**
 * A Test Set is the top element in a TAP File. It holds references to the
 * Header, Plan, List of Test Results and the rest of elements in TAP spec.
 *
 * @since 1.0
 */
public class TestSet implements Serializable {

    /**
     * Serial Version UID.
     */
    private static final long serialVersionUID = 114777557084672201L;

    /**
     * TAP Header.
     */
    private Header header;

    /**
     * TAP Plan.
     */
    private Plan plan;

    /**
     * List of TAP Lines.
     */
    private final List<TapElement> tapLines = new LinkedList<>();

    /**
     * List of Test Results.
     */
    private final List<TestResult> testResults = new LinkedList<>();

    /**
     * List of Bail Outs.
     */
    private final List<BailOut> bailOuts = new LinkedList<>();

    /**
     * List of comments.
     */
    private final List<Comment> comments = new LinkedList<>();

    /**
     * TAP Footer.
     */
    private Footer footer;

    /**
     * Default constructor.
     */
    public TestSet() {
        super();
    }

    /**
     * @return TAP Header.
     */
    public Header getHeader() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param header TAP Header.
     */
    public void setHeader(Header header) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return TAP Plan.
     */
    public Plan getPlan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param plan TAP Plan.
     */
    public void setPlan(Plan plan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return List of TAP Lines. These lines may be either a TestResult or a
     *         BailOut.
     */
    public List<TapElement> getTapLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return List of Test Results.
     */
    public List<TestResult> getTestResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Next test number.
     */
    public int getNextTestNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return List of Bail Outs.
     */
    public List<BailOut> getBailOuts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return List of Comments.
     */
    public List<Comment> getComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a new TAP Line.
     *
     * @param tapLine TAP Line.
     * @return True if the TAP Line could be added into the list successfully.
     */
    public boolean addTapLine(TapResult tapLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a TestResult into the list of TestResults. If the TestResult Test
     * Number is null or less than or equals to zero it is changed to the next
     * Test Number in the sequence.
     *
     * @param testResult TAP TestResult.
     * @return Whether could add to TestResult list or not.
     */
    public boolean addTestResult(TestResult testResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param bailOut Bail Out.
     * @return Whether could add to BailOut list or not.
     */
    public boolean addBailOut(BailOut bailOut) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param comment Comment. Whether could add to Comment list or not.
     * @return True if could successfully add the comment.
     */
    public boolean addComment(Comment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes a TAP Line from the list.
     *
     * @param tapLine TAP Line object.
     * @return True if could successfully remove the TAP Line from the list.
     */
    protected boolean removeTapLine(TapResult tapLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes a Test Result from the list.
     *
     * @param testResult Test Result.
     * @return True if could successfully remove the Test Result from the list.
     */
    public boolean removeTestResult(TestResult testResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes a Bail Out from the list.
     *
     * @param bailOut Bail Out object.
     * @return True if could successfully remove the Bail Out from the list.
     */
    public boolean removeBailOut(BailOut bailOut) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes a Comment from the list.
     *
     * @param comment Comment.
     * @return True if could successfully remove the Comment from the list.
     */
    public boolean removeComment(Comment comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Number of TAP Lines. It includes Test Results, Bail Outs and
     *         Comments (the footer is not included).
     */
    public int getNumberOfTapLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Number of Test Results.
     */
    public int getNumberOfTestResults() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Number of Bail Outs.
     */
    public int getNumberOfBailOuts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Number of Comments.
     */
    public int getNumberOfComments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Footer
     */
    public Footer getFooter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param footer Footer
     */
    public void setFooter(Footer footer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return <code>true</code> if it has any Bail Out statement,
     *         <code>false</code> otherwise.
     */
    public boolean hasBailOut() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return <code>true</code> if it contains OK status, <code>false</code>
     *         otherwise.
     */
    public Boolean containsOk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return <code>true</code> if it contains NOT OK status,
     *         <code>false</code> otherwise.
     */
    public Boolean containsNotOk() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return <code>true</code> if it contains BAIL OUT!, <code>false</code>
     *         otherwise.
     */
    public Boolean containsBailOut() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param testNumber test result number.
     * @return Test Result with given number.
     */
    public TestResult getTestResult(Integer testNumber) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
