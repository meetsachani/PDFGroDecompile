package com.ping.comed.collect;

import java.util.Map;
import oOOO0O0O.oO00OOO.OooO0OO;

enum Maps$EntryFunction implements OooO0OO {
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
