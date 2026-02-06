package com.google.common.util.concurrent;

import java.util.logging.Level;
import oOOO0O0O.o0Ooooo0.OooOOO;

public enum CycleDetectingLockFactory$Policies {
    THROW {
        public void handlePotentialDeadlock(CycleDetectingLockFactory$PotentialDeadlockException cycleDetectingLockFactory$PotentialDeadlockException) {
            throw cycleDetectingLockFactory$PotentialDeadlockException;
        }
    },
    WARN {
        public void handlePotentialDeadlock(CycleDetectingLockFactory$PotentialDeadlockException cycleDetectingLockFactory$PotentialDeadlockException) {
            OooOOO.logger.HISPj7KHQ7().log(Level.SEVERE, "Detected potential deadlock", cycleDetectingLockFactory$PotentialDeadlockException);
        }
    },
    DISABLED {
        public void handlePotentialDeadlock(CycleDetectingLockFactory$PotentialDeadlockException cycleDetectingLockFactory$PotentialDeadlockException) {
        }
    }
}
