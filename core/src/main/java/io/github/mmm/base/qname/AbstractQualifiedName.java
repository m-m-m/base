/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.qname;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import io.github.mmm.base.filter.CharFilter;
import io.github.mmm.base.filter.ListCharFilter;

/// Abstract base implementation of [QualifiedName].
///
/// @param <P> type of the [parent][#getParent()].
/// @since 1.0.0
public abstract class AbstractQualifiedName<P extends AbstractQualifiedName<?>> implements QualifiedName {

  /// [CharFilter] for special characters in [segments][#getSimpleName()].
  public static final CharFilter FILTER_SPECIALS = new ListCharFilter("_$");

  private final P parent;

  private final String simpleName;

  private final String name;

  AbstractQualifiedName(P parent, String simpleName) {

    super();
    Objects.requireNonNull(simpleName);
    Pattern pattern = getSimpleNamePattern();
    Matcher matcher = pattern.matcher(simpleName);
    if (!matcher.matches()) {
      throw new IllegalArgumentException("Invalid simpleName '" + simpleName + "' for " + getClass().getSimpleName() + " - has to match " + pattern);
    }
    this.parent = parent;
    this.simpleName = simpleName;
    if (parent == null) {
      this.name = simpleName;
    } else {
      AbstractQualifiedName<?> p = this.parent; // pointless cast required to convince Eclipse compiler to access fields.
      this.name = p.name + "." + simpleName;
    }
  }

  /// @return the [Pattern] the [simpleName][#getSimpleName()] has to match.
  protected abstract Pattern getSimpleNamePattern();

  @Override
  public P getParent() {

    return this.parent;
  }

  @Override
  public String getSimpleName() {

    return this.simpleName;
  }

  @Override
  public String getName() {

    return this.name;
  }

  @Override
  public int hashCode() {

    return this.name.hashCode();
  }

  @Override
  public boolean equals(Object obj) {

    if (this == obj) {
      return true;
    } else if ((obj == null) || (getClass() != obj.getClass())) {
      return false;
    }
    AbstractQualifiedName<?> other = (AbstractQualifiedName<?>) obj;
    return this.name.equals(other.name);
  }

  @Override
  public String toString() {

    return this.name;
  }

}
