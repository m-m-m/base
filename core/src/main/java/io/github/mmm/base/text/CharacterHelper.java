/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.text;

import java.util.Locale;

/// Simple helper for dealing with [Character]s and especially [code-points][String#codePointAt(int)].
public final class CharacterHelper {

  /// Construction prohibited.
  private CharacterHelper() {

    super();
  }

  /// @param codePoint the [code-point][String#codePointAt(int)].
  /// @return the given [code-point][String#codePointAt(int)] converted to [String].
  public static String cp2string(int codePoint) {

    return Character.toString(codePoint);
  }

  /// @param codePoint the [code-point][String#codePointAt(int)].
  /// @return a [string representation][#toString()] of the given [code-point][String#codePointAt(int)] for debugging (containing both the glyph and its
  ///         hexadecimal code).
  public static String cp2debugString(int codePoint) {

    return '\'' + Character.toString(codePoint) + "' (0x0" + Integer.toString(codePoint, 16).toUpperCase(Locale.ROOT) + ")";

  }

}
