package com.bytedance.adsdk.vDE.Eq.vDE;

import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.Is.Is.feP;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;

public class Dv implements Eq {
    private final vDE EM;
    private final vDE Eq;
    private final String Is;
    private final vDE eV;
    private final boolean rJU;
    private final Is vDE;

    public enum Is {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static Is Is(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type ".concat(String.valueOf(i)));
        }
    }

    public Dv(String str, Is is, vDE vde, vDE vde2, vDE vde3, boolean z) {
        this.Is = str;
        this.vDE = is;
        this.Eq = vde;
        this.EM = vde2;
        this.eV = vde3;
        this.rJU = z;
    }

    public vDE EM() {
        return this.Eq;
    }

    public vDE Eq() {
        return this.EM;
    }

    public String Is() {
        return this.Is;
    }

    public vDE eV() {
        return this.eV;
    }

    public boolean rJU() {
        return this.rJU;
    }

    public String toString() {
        return "Trim Path: {start: " + this.Eq + ", end: " + this.EM + ", offset: " + this.eV + "}";
    }

    public Is vDE() {
        return this.vDE;
    }

    public Eq Is(VH vh, bTR btr, com.bytedance.adsdk.vDE.Eq.Eq.Is is) {
        return new feP(is, this);
    }
}
