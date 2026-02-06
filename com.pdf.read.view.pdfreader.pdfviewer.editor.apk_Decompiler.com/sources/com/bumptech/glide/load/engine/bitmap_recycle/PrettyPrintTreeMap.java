package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.Map;
import java.util.TreeMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

class PrettyPrintTreeMap<K, V> extends TreeMap<K, V> {
    public String toString() {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O("( ");
        for (Map.Entry entry : entrySet()) {
            OooOO0O.append('{');
            OooOO0O.append(entry.getKey());
            OooOO0O.append(':');
            OooOO0O.append(entry.getValue());
            OooOO0O.append("}, ");
        }
        if (!isEmpty()) {
            OooOO0O.replace(OooOO0O.length() - 2, OooOO0O.length(), "");
        }
        OooOO0O.append(" )");
        return OooOO0O.toString();
    }
}
