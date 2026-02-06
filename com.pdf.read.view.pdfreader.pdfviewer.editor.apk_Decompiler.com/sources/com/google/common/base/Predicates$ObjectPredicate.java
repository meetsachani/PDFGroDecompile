package com.google.common.base;

import oOOO0O0O.o0Ooo0oO.C5380OooOOo0;

enum Predicates$ObjectPredicate implements C5380OooOOo0 {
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

    public <T> C5380OooOOo0 withNarrowedType() {
        return this;
    }
}
