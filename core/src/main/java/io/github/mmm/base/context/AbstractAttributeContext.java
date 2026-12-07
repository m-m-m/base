/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.context;

import java.util.function.Supplier;

import io.github.mmm.base.exception.ObjectNotFoundException;

/// Abstract base implementation of [AttributeContext].
///
/// @since 1.0.0
public abstract class AbstractAttributeContext implements AttributeContext {

  private Object context;

  @Override
  public boolean hasContext() {

    return this.context != null;
  }

  @SuppressWarnings("unchecked")
  @Override
  public <C> C getContext(Supplier<C> factory) {

    if (this.context == null) {
      if (factory != null) {
        this.context = factory.get();
      }
      if (this.context == null) {
        throw new ObjectNotFoundException("context");
      }
    }
    return (C) this.context;
  }

}
