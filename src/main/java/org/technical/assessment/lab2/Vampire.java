package org.technical.assessment.lab2;

import java.time.LocalDateTime;

public class Vampire {

    public boolean canHunt(LocalDateTime huntingTime) {
       //allow hunting at midnight; clarify inclusive/exclusive window
        return huntingTime.getHour() >= 0 && huntingTime.getHour() < 6;
    }
}
