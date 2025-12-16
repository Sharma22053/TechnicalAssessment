package org.technical.assessment.lab2;

import java.time.LocalDateTime;

public class Vampire {

    public boolean canHunt(LocalDateTime huntingTime) {
        return huntingTime.getHour() > 0 && huntingTime.getHour() < 6;
    }
}
