package com.ping.comed.base;

import oOOO0O0O.oO00OOO.OooOO0O;

enum Predicates$ObjectPredicate implements OooOO0O {
    ALWAYS_TRUE {
        public boolean apply(Object obj) {
            return true;
        }

        public String toString() {
            return "Predicates.alwaysTrue()";
        }
    },
    ALWAYS_FALSE {
        public boolean apply(Object obj) {
            return false;
        }

        public String toString() {
            return "Predicates.alwaysFalse()";
        }
    },
    IS_NULL {
        public boolean apply(Object obj) {
            return obj == null;
        }

        public String toString() {
            return "Predicates.isNull()";
        }
    },
    NOT_NULL {
        public boolean apply(Object obj) {
            return obj != null;
        }

        public String toString() {
            return "Predicates.notNull()";
        }
    };

    public <T> OooOO0O withNarrowedType() {
        return this;
    }
}
