package com.bytedance.adsdk.vDE.Eq.vDE;

import com.bytedance.adsdk.vDE.Eq.Eq.Is;
import com.bytedance.adsdk.vDE.Is.Is.EM;
import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;
import java.util.Arrays;
import java.util.List;

public class YWK implements Eq {
    private final boolean Eq;
    private final String Is;
    private final List<Eq> vDE;

    public YWK(String str, List<Eq> list, boolean z) {
        this.Is = str;
        this.vDE = list;
        this.Eq = z;
    }

    public boolean Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.Is + "' Shapes: " + Arrays.toString(this.vDE.toArray()) + '}';
    }

    public List<Eq> vDE() {
        return this.vDE;
    }

    public Eq Is(VH vh, bTR btr, Is is) {
        return new EM(vh, is, this, btr);
    }
}
