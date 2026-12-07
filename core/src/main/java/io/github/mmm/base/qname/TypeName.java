/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.qname;

import java.util.regex.Pattern;

/// Implementation of [PackageName] for a [Class].
///
/// @since 1.0.0
public final class TypeName extends AbstractQualifiedName<PackageName> {

  private static final Pattern SIMPLE_NAME_PATTERN = Pattern.compile("[A-Z][a-zA-Z0-9_$]*");

  /// @param parent the [parent][#getParent()].
  /// @param simpleName the [simpleName][#getSimpleName()].
  public TypeName(PackageName parent, String simpleName) {

    super(parent, simpleName);
  }

  @Override
  protected Pattern getSimpleNamePattern() {

    return SIMPLE_NAME_PATTERN;
  }

}
