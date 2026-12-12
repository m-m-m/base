/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.text;

/// [Enum] with the available position types in a text/string.
///
/// @since 1.0.0
public enum TextPositionType {

  /// Prefix or start of the text.
  PREFIX("p", "prefix"),

  /// Infix or middle of the text.
  INFIX("i", "infix"),

  /// Suffix or end of the text.
  SUFFIX("s", "suffix");

  private final String syntax;

  private final String title;

  /// The constructor.
  ///
  /// @param syntax is the [syntax][#getSyntax()].
  /// @param title is the [string representation][#toString()].
  private TextPositionType(String syntax, String title) {

    this.syntax = syntax;
    this.title = title;
  }

  /// @return the compact ASCII syntax.
  public String getSyntax() {

    return this.syntax;
  }

  @Override
  public String toString() {

    return this.title;
  }
}
