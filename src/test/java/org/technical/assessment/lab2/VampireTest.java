package org.technical.assessment.lab2;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

public class VampireTest {

    @Test
    public void vampireCanHuntDuringNightTime() {
        Vampire vampire = new Vampire();
        boolean canHunt = vampire.canHunt(LocalDateTime.of(2025, 12, 6, 3, 0));
        assertThat(canHunt).isTrue();
    }

    @Test
    public void vampireCanNotHuntDuringDayTime() {
        Vampire vampire = new Vampire();
        boolean canHunt = vampire.canHunt(LocalDateTime.of(2025, 12, 6, 13, 0));
        assertThat(canHunt).isFalse();
    }

    @Test
    public void vampireCanHuntAtMidnight() {
        Vampire vampire = new Vampire();
        boolean canHunt = vampire.canHunt(LocalDateTime.of(2025, 12, 6, 0, 0));
        assertThat(canHunt).isTrue();
    }


    @Test
    public void vampireCannotHuntAtSixAmBoundary() {
        Vampire vampire = new Vampire();
        boolean canHunt = vampire.canHunt(LocalDateTime.of(2025, 12, 6, 6, 0));
        assertThat(canHunt).isFalse();
    }


}
