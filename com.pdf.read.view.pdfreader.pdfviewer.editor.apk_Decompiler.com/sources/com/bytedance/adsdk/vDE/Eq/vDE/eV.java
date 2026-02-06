package com.bytedance.adsdk.vDE.Eq.vDE;

import android.graphics.Path;
import com.bytedance.adsdk.vDE.Eq.Eq.Is;
import com.bytedance.adsdk.vDE.Eq.Is.EM;
import com.bytedance.adsdk.vDE.Eq.Is.Eq;
import com.bytedance.adsdk.vDE.Eq.Is.rJU;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Is.Is.Da;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;

public class eV implements Eq {
    private final vDE Da;
    private final EM EM;
    private final Eq Eq;
    private final bTR Is;
    private final vDE VH;
    private final String bTR;
    private final rJU eV;
    private final boolean nO;
    private final rJU rJU;
    private final Path.FillType vDE;

    public eV(String str, bTR btr, Path.FillType fillType, Eq eq, EM em, rJU rju, rJU rju2, vDE vde, vDE vde2, boolean z) {
        this.Is = btr;
        this.vDE = fillType;
        this.Eq = eq;
        this.EM = em;
        this.eV = rju;
        this.rJU = rju2;
        this.bTR = str;
        this.Da = vde;
        this.VH = vde2;
        this.nO = z;
    }

    public boolean Da() {
        return this.nO;
    }

    public Eq EM() {
        return this.Eq;
    }

    public Path.FillType Eq() {
        return this.vDE;
    }

    public String Is() {
        return this.bTR;
    }

    public rJU bTR() {
        return this.rJU;
    }

    public EM eV() {
        return this.EM;
    }

    public rJU rJU() {
        return this.eV;
    }

    public bTR vDE() {
        return this.Is;
    }

    public com.bytedance.adsdk.vDE.Is.Is.Eq Is(VH vh, bTR btr, Is is) {
        return new Da(vh, btr, is, this);
    }
}
