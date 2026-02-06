package com.google.common.collect;

import java.util.Map;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

enum Maps$EntryFunction implements C5368OooO0o {
    KEY {
        public Object apply(Map.Entry<?, ?> entry) {
            return entry.getKey();
        }
    },
    VALUE {
        public Object apply(Map.Entry<?, ?> entry) {
            return entry.getValue();
        }
    }
}
