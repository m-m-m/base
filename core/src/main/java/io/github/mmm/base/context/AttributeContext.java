/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.context;

import java.util.function.Supplier;

import io.github.mmm.base.exception.ObjectNotFoundException;

/// Interface for an object that holds a [context][#getContext()]. A context can be any object and is used to exchange data and communicate between modular
/// components avoiding tight coupling. In simple cases the context can be e.g. an object to build. For more complex cases the context should be a more generic
/// and mutable object like a [java.util.Map] but ideally better typed and specialised for your use-case.
///
/// @see #getContext(Supplier)
/// @since 1.0.0
public interface AttributeContext {

  /// @return `true` if a {@link #getContext() context} is present, `false` otherwise.
  boolean hasContext();

  /// @param <C> type of the context object. Needs to match the type of the context.
  /// @return the associated context object. See [#getContext(Supplier)].
  /// @throws ObjectNotFoundException if no context is available.
  /// @see #getContext(Supplier)
  default <C> C getContext() {

    return getContext(null);
  }

  /// @param <C> type of the context object.
  /// @param factory the [Supplier] used to [Supplier#get() create] the context if [not yet present][#hasContext()].
  /// @return the context object already associated or just created from the given [Supplier] and now associated for further calls to this method.
  <C> C getContext(Supplier<C> factory);

}
