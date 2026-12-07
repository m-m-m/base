/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.qname;

/// Interface for a qualified name.
///
/// @since 1.0.0
public interface QualifiedName {

  /// @return the parent [QualifiedName] or `null` if this is the root segment with [name][#getName()] == [simpleName][#getSimpleName()].
  QualifiedName getParent();

  /// @return the fully qualified name.
  /// @see Class#getName()
  String getName();

  /// @return the simple name.
  /// @see Class#getSimpleName()
  String getSimpleName();

}
