package com.bytedance.adsdk.vDE.Eq.vDE;

import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.Is.Is.eAq;
import com.bytedance.adsdk.vDE.bTR;

public class VH implements Eq {
    private final boolean Eq;
    private final String Is;
    private final Is vDE;

    public enum Is {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static Is Is(int i) {
            return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? MERGE : EXCLUDE_INTERSECTIONS : INTERSECT : SUBTRACT : ADD : MERGE;
        }
    }

    public VH(String str, Is is, boolean z) {
        this.Is = str;
        this.vDE = is;
        this.Eq = z;
    }

    public boolean Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public String toString() {
        return "MergePaths{mode=" + this.vDE + '}';
    }

    public Is vDE() {
        return this.vDE;
    }

    public Eq Is(com.bytedance.adsdk.vDE.VH vh, bTR btr, com.bytedance.adsdk.vDE.Eq.Eq.Is is) {
        return new eAq(this);
    }
}
