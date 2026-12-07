/* Copyright (c) The m-m-m Team, Licensed under the Apache License, Version 2.0
 * http://www.apache.org/licenses/LICENSE-2.0 */
package io.github.mmm.base.text;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

/// Test of [CharacterHelper].
class CharacterHelperTest extends Assertions {

  @Test
  void testCp2debugString() {

    assertThat(CharacterHelper.cp2debugString(0x01F680)).isEqualTo("'🚀' (0x01F680)");
  }

}
