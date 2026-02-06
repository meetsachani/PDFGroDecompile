package com.bytedance.adsdk.vDE.Eq;

import android.util.Pair;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class bTR<T> {
    T Is;
    T vDE;

    private static boolean vDE(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public void Is(T t, T t2) {
        this.Is = t;
        this.vDE = t2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return vDE(pair.first, this.Is) && vDE(pair.second, this.vDE);
    }

    public int hashCode() {
        T t = this.Is;
        int i = 0;
        int hashCode = t == null ? 0 : t.hashCode();
        T t2 = this.vDE;
        if (t2 != null) {
            i = t2.hashCode();
        }
        return hashCode ^ i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Pair{");
        sb.append(this.Is);
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        return C0810OooO0o.OooOO0(sb, this.vDE, "}");
    }
}
