package com.yevgenyk;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.endsWith;
import static org.hamcrest.Matchers.is;

import java.util.Properties;
import org.junit.jupiter.api.Test;

/**
 * Main class tests template.
 *
 * @author Yevgeny Kuznetsov
 * @since 1.0.0, 19 August 2019
 **/
class MainTest {

    @Test
    void shouldInjectActiveProfileValueIntoProperties() {
        final Properties properties = Main.loadPropertiesFromFile(Main.PROPERTIES_FILE);

        // The active Maven profile's value replaces ${fromPom.p1} in temp.properties at build time
        assertThat(properties.getProperty("p1"), endsWith("_profile_is_active"));
    }

    @Test
    void shouldReturnEmptyPropertiesWhenFileIsMissing() {
        assertThat(Main.loadPropertiesFromFile("missing.properties").isEmpty(), is(true));
    }
}
