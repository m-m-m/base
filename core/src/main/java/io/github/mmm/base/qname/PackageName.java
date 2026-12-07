/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.qname;

import java.util.regex.Pattern;

import io.github.mmm.base.filter.CharFilter;

/// Implementation of [QualifiedName] for a [Package].
///
/// @since 1.0.0
public final class PackageName extends AbstractQualifiedName<PackageName> {

  /// [CharFilter] for first segment character.
  public static final CharFilter FILTER_FIRST = CharFilter.LATIN_LOWER_CASE_LETTER.compose(FILTER_SPECIALS);

  /// [CharFilter] for further segment characters.
  public static final CharFilter FILTER_FURTHER = CharFilter.LATIN_LOWER_CASE_LETTER_OR_DIGIT.compose(FILTER_SPECIALS);

  private static final Pattern SIMPLE_NAME_PATTERN = Pattern.compile("[a-z_$][a-z0-9_$]*");

  /// @param parent the [parent][#getParent()].
  /// @param simpleName the [simpleName][#getSimpleName()].
  public PackageName(PackageName parent, String simpleName) {

    super(parent, simpleName);
  }

  @Override
  protected Pattern getSimpleNamePattern() {

    return SIMPLE_NAME_PATTERN;
  }

}
