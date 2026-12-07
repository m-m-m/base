/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.text;

/// Interface for an object that has a position in a text with [line][#getLine()] and [column][#getColumn()] number.
public interface TextPosition {

  /// @return the line number starting from `1` for the first line.
  int getLine();

  /// @return the column number starting from `1` for the first character in the [line][#getLine()].
  int getColumn();

  /// @param sb the [StringBuilder] where to append the [line][#getLine()] and [column][#getColumn()].
  default void appendPosition(StringBuilder sb) {

    sb.append(" in line ");
    sb.append(getLine());
    sb.append(" and column ");
    sb.append(getColumn());
  }
}
