/*
 * The MIT License
 *
 * Copyright (c) 2016 tap4j team (see AUTHORS)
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

import java.util.regex.Matcher;
import org.tap4j.util.DirectiveValues;
import org.tap4j.util.StatusValues;

/**
 * Factory to produce {@link TapElement}s from given textual source.
 * @since 4.2.0
 */
public final class TapElementFactory {

    /**
     * Hidden constructor.
     */
    private TapElementFactory() {
        // prevent instantiation
    }

    /**
     * Create a {@link TapElement} given a TAP stream line. If any TAP element matches the line, it is returned,
     * {@code null} is returned otherwise.
     * @param tapLine TAP stream line
     * @return a {@link TapElement} created with from the given TAP stream line, or {@code null} if not a valid token
     */
    public static TapElement createTapElement(String tapLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a text element. This element is created when none of the other elements have matched the TAP stream line.
     * @param tapLine TAP stream line
     * @return a {@link Text} TAP element
     */
    public static Text createTextElement(String tapLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add a comment to a {@link TapElement}, as long as the comment is not empty.
     * @param element TAP element
     * @param comment a comment
     */
    public static void addComment(TapElement element, String comment) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
