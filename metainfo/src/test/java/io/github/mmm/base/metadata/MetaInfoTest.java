package io.github.mmm.base.metadata;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import io.github.mmm.base.exception.ObjectNotFoundException;
import io.github.mmm.base.metainfo.MetaInfo;
import io.github.mmm.base.metainfo.MetaInfos;
import io.github.mmm.base.metainfo.impl.AbstractMetaInfo;

/// Test of [MetaInfo].
@MetaInfos({ "key1=value1", "key2=value2" })
class MetaInfoTest extends Assertions {

  private String toString(MetaInfo metaInfo) {

    return ((AbstractMetaInfo) metaInfo).toString(true);
  }

  /// Test of [MetaInfo#empty()].
  @Test
  void testEmpty() {

    // arrange
    // act
    MetaInfo metaInfo = MetaInfo.empty();
    // assert
    assertThat(metaInfo.isEmpty()).isTrue();
    assertThat(metaInfo.size()).isEqualTo(0);
    assertThat(metaInfo).isEmpty();
    assertThat(metaInfo.get("key1")).isEqualTo(null);
    assertThat(metaInfo.get("key2")).isEqualTo(null);
    assertThat(metaInfo.getParent()).isNull();
    assertThat(toString(metaInfo)).isEqualTo("{}");
  }

  /// Test of [MetaInfo#getRequired(String)].
  @Test
  void testGetRequired() {

    // arrange
    // act
    MetaInfo metaInfo = MetaInfo.empty().with(Map.of("key", "value", "long", "123456789012345567", "boolean", "true"));
    // assert
    assertThat(metaInfo.getRequired("key")).isEqualTo("value");
    assertThat(metaInfo.getAsLongRequired("long")).isEqualTo(123456789012345567L);
    assertThat(metaInfo.getAsBooleanRequired("boolean")).isTrue();
    try {
      metaInfo.getRequired("key2");
      failBecauseExceptionWasNotThrown(ObjectNotFoundException.class);
    } catch (ObjectNotFoundException e) {
      assertThat(e).hasMessageContaining("Could not find MetaInfo-value for key 'key2'.");
    }
  }

  /// Test of [MetaInfo#with(String, String)].
  @Test
  void testWithSingle() {

    // arrange
    String key = "key1";
    String value = "value1";
    MetaInfo metaInfo = MetaInfo.empty();
    // act
    metaInfo = metaInfo.with(key, value);
    // assert
    assertThat(metaInfo.isEmpty()).isFalse();
    assertThat(metaInfo.size()).isEqualTo(1);
    assertThat(metaInfo).containsExactly(key);
    assertThat(metaInfo.get("key1")).isEqualTo("value1");
    assertThat(metaInfo.get("key2")).isEqualTo(null);
    assertThat(metaInfo.getParent()).isNull();
    assertThat(toString(metaInfo)).isEqualTo("{key1=value1}");
  }

  /// Test of [MetaInfo#with(java.lang.reflect.AnnotatedElement)].
  @Test
  void testWithClass() {

    // arrange
    Class<MetaInfoTest> annotatedClass = MetaInfoTest.class;
    // act
    MetaInfo metaInfo = MetaInfo.empty().with(annotatedClass);
    // assert
    assertThat(metaInfo.size()).isEqualTo(2);
    assertThat(metaInfo).containsExactly("key1", "key2");
    assertThat(metaInfo.get("key1")).isEqualTo("value1");
    assertThat(metaInfo.get("key2")).isEqualTo("value2");
    assertThat(toString(metaInfo)).isEqualTo("{key1=value1, key2=value2}");

    // and act
    MetaInfo metaInfo2 = metaInfo.with(Map.of("key2", "two", "key3", "value3"));
    // and assert
    assertThat(metaInfo2.get("key1")).isEqualTo("value1");
    assertThat(metaInfo2.get(true, "key1")).isEqualTo("value1");
    assertThat(metaInfo2.get(false, "key1")).isNull();
    assertThat(metaInfo2.get("key2")).isEqualTo("two");
    assertThat(metaInfo2.get("key3")).isEqualTo("value3");
    assertThat(metaInfo2).containsExactlyInAnyOrder("key1", "key2", "key3");
    assertThat(metaInfo2.getParent()).isSameAs(metaInfo);
    assertThat(toString(metaInfo2)).isEqualTo("{key1=value1, key2=two, key3=value3}");
  }

  /// Test of [MetaInfo#with(Map)].
  @Test
  void testWithMap() {

    // arrange
    Map<String, String> map = Map.of("key1", "42", "key2", "true", "key3", "magicValue");
    // act
    MetaInfo metaInfo = MetaInfo.empty().with(map);
    // assert
    assertThat(metaInfo.size()).isEqualTo(map.size());
    assertThat(metaInfo).containsExactly(map.keySet().toArray(new String[map.size()]));
    assertThat(metaInfo.getAsLong(true, "key1", -1)).isEqualTo(42L);
    assertThat(metaInfo.getAsBoolean(true, "key2", false)).isTrue();
    assertThat(metaInfo.get("key3")).isEqualTo("magicValue");
    assertThat(toString(metaInfo)).isEqualTo("{key1=42, key2=true, key3=magicValue}");
  }

  /// Test of [MetaInfo#with(Properties)].
  @Test
  void testWithProperties() {

    // arrange
    Properties root = new Properties();
    root.setProperty("key2", "false");
    Properties properties = new Properties(root);
    properties.setProperty("key3", "magicValue");
    properties.setProperty("key2", "true");
    root.setProperty("key1", "42");
    // act
    MetaInfo metaInfo = MetaInfo.empty().with(properties);
    // assert
    assertThat(metaInfo.size()).isEqualTo(3); // properties.size() returns 2 even though we have key1-3
    assertThat(metaInfo).containsExactly(properties.stringPropertyNames().toArray(new String[3]));
    assertThat(metaInfo.getAsLong("key1", -1)).isEqualTo(42L);
    assertThat(metaInfo.getAsBoolean(true, "key2", false)).isTrue();
    assertThat(metaInfo.get("key3")).isEqualTo("magicValue");
    assertThat(toString(metaInfo)).isEqualTo("{key1=42, key2=true, key3=magicValue}");
  }

  /// Test of [MetaInfo#withPrefix(String)].
  @Test
  void testWithPrefix() {

    // arrange
    Map<String, String> map = Map.of("prefix.name", "Name", "other.value", "Value", "prefix.version", "1.0", "prefix", "Prefix");
    MetaInfo metaInfo = MetaInfo.empty().with(map);
    metaInfo = metaInfo.with(new Properties());
    // act
    metaInfo = metaInfo.withPrefix("prefix.");
    // assert
    assertThat(metaInfo.size()).isEqualTo(2);
    assertThat(metaInfo).containsExactlyInAnyOrder("name", "version");
    assertThat(metaInfo.get("name")).isEqualTo("Name");
    assertThat(metaInfo.get("version")).isEqualTo("1.0");
    assertThat(toString(metaInfo)).isEqualTo("{name=Name, version=1.0}");
    assertThat(metaInfo.getParent()).isNull();
    try {
      metaInfo.getRequired("key2");
      failBecauseExceptionWasNotThrown(ObjectNotFoundException.class);
    } catch (ObjectNotFoundException e) {
      assertThat(e.getNlsMessage().getMessage()).isEqualTo("Could not find MetaInfo-value for key 'prefix.key2'.");
    }

    // and act
    map = new HashMap<>(map);
    map.put("version", "1.1");
    MetaInfo metaInfo2 = metaInfo.with(map);
    // and assert
    assertThat(toString(metaInfo2)).isEqualTo("{name=Name, other.value=Value, prefix=Prefix, prefix.name=Name, prefix.version=1.0, version=1.1}");
  }

  /// Test of [MetaInfo#config()].
  @Test
  void testConfig() {

    // arrange
    MetaInfo systemProperties = null;

    // act
    systemProperties = MetaInfo.config();

    // assert
    assertThat(systemProperties.get("app")).isEqualTo("app-name-overridden"); // assert overridden in app-config/application.properties
    assertThat(systemProperties.get("foo")).isEqualTo("foo-value"); // declared only in application.properties
    assertThat(systemProperties.get("foo.bar")).isEqualTo("foo.bar"); // declared only in application.properties
    assertThat(systemProperties.get("bar")).isEqualTo("bar-value"); // declared only in app-config/application.properties
    assertThat(systemProperties.get("java.version")).startsWith("25.");
    assertThat(systemProperties.get(MetaInfo.KEY_SOURCE)).isEqualTo(MetaInfo.VALUE_SOURCE_SYSTEM_PROPERTIES);
    // MetaInfo is immutable
    systemProperties.asMap().put("app", "modified");
    assertThat(systemProperties.get("app")).isEqualTo("app-name-overridden");

    // systemProperties MetaInfo inherits from app-config application.properties
    MetaInfo appConfig = systemProperties.getParent();
    assertThat(appConfig.get(MetaInfo.KEY_SOURCE)).endsWith("app-config/application.properties");

    // app-config MetaInfo inherits from systemEnvironment
    MetaInfo systemEnv = appConfig.getParent();
    assertThat(systemEnv.get("app")).isEqualTo("app-name");
    assertThat(systemEnv.get(MetaInfo.KEY_SOURCE)).isEqualTo(MetaInfo.VALUE_SOURCE_SYSTEM_ENVIRONMENT);
    // hopefully one of the following variables
    boolean success = verify_dot_and_case_conversion(systemEnv, "PROCESSOR_ARCHITECTURE");
    success |= verify_dot_and_case_conversion(systemEnv, "JAVA_HOME");
    if (!success) {
      for (String key : systemEnv) {
        if (key.indexOf('_') > 0) {
          success = verify_dot_and_case_conversion(systemEnv, key);
          break;
        }
      }
      if (!success) {
        System.err.println("No environment variable found with underscore.");
      }
    }

    // systemEnvironment MetaInfo inherits from root application.properties
    MetaInfo config = systemEnv.getParent();
    assertThat(config.get(MetaInfo.KEY_SOURCE)).endsWith("application.properties").doesNotEndWith("app-config/application.properties");

    // test with prefix
    MetaInfo foo = systemProperties.withPrefix("foo.");
    assertThat(foo.get("bar")).isEqualTo("foo.bar");
    foo = MetaInfo.empty().with(foo.asProperties());
    assertThat(foo.get("bar")).isEqualTo("foo.bar");
  }

  private boolean verify_dot_and_case_conversion(MetaInfo systemEnv, String key) {

    String value = systemEnv.get(false, key);
    if (value == null) {
      return false;
    }
    String keyDot = key.replace('_', '.');
    assertThat(systemEnv.get(keyDot)).isSameAs(value);
    assertThat(systemEnv.get(keyDot.toLowerCase(Locale.ROOT))).isSameAs(value);
    return true;
  }

}
