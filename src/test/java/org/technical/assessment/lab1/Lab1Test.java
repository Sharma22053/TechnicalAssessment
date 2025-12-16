package org.technical.assessment.lab1;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class Lab1Test {

    @Test
    void testA() {
        assertThat(Lab1.encode("A")).isEqualTo("A");
    }

    @Test
    void testAA() {
        assertThat(Lab1.encode("AA")).isEqualTo("2A");
    }

    @Test
    void testABA() {
        assertThat(Lab1.encode("ABA")).isEqualTo("ABA");
    }

    @Test
    void testABBA() {
        assertThat(Lab1.encode("ABBA")).isEqualTo("A2BA");
    }

    @Test
    void testAbBA() {
        assertThat(Lab1.encode("AbBA")).isEqualTo("AbBA");
    }

    @Test
    void testAAAABBBCCDAA() {
        assertThat(Lab1.encode("AAAABBBCCDAA")).isEqualTo("4A3B2CD2A");
    }
}
