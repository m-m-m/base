/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.text;

import java.util.Objects;

/// A message that occurred whilst reading (parsing) or writing (formatting) textual data.
public class TextFormatMessage implements TextPosition {

  private final int line;

  private final int column;

  private final TextFormatMessageType type;

  private final String text;

  /// The constructor.
  ///
  /// @param line the [line][#getLine()].
  /// @param column the [column][#getColumn()].
  /// @param type the [type][#getType()].
  /// @param text the [text][#getText()].
  public TextFormatMessage(int line, int column, String text, TextFormatMessageType type) {

    super();
    Objects.requireNonNull(type);
    Objects.requireNonNull(text);
    this.line = line;
    this.column = column;
    this.text = text;
    this.type = type;
  }

  @Override
  public int getLine() {

    return this.line;
  }

  @Override
  public int getColumn() {

    return this.column;
  }

  /// @return the [TextFormatMessageType].
  public TextFormatMessageType getType() {

    return this.type;
  }

  /// @return the message text.  **ATTENTION:** Be careful not to include sensitive data here that may be logged or included into exceptions.
  public String getText() {

    return this.text;
  }

  /// @param sb the [StringBuilder] where to append this entire message to.
  public void appendMessage(StringBuilder sb) {

    if (!sb.isEmpty()) {
      sb.append('\n');
    }
    sb.append('[');
    sb.append(this.type);
    sb.append(']');
    appendPosition(sb);
    sb.append(": ");
    sb.append(this.text);
  }

  @Override
  public String toString() {

    return this.type + "@" + this.line + "," + this.column + ":" + this.text;
  }
}