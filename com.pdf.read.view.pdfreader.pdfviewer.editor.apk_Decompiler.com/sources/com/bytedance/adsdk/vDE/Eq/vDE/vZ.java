package com.bytedance.adsdk.vDE.Eq.vDE;

import com.bytedance.adsdk.vDE.Eq.Eq.Is;
import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.Is.Is.uQ;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;

public class vZ implements Eq {
    private final String Is;
    private final com.bytedance.adsdk.vDE.Eq.Is.vZ<Float, Float> vDE;

    public vZ(String str, com.bytedance.adsdk.vDE.Eq.Is.vZ<Float, Float> vZVar) {
        this.Is = str;
        this.vDE = vZVar;
    }

    public String Is() {
        return this.Is;
    }

    public com.bytedance.adsdk.vDE.Eq.Is.vZ<Float, Float> vDE() {
        return this.vDE;
    }

    public Eq Is(VH vh, bTR btr, Is is) {
        return new uQ(vh, is, this);
    }
}
