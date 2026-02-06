package com.bytedance.adsdk.vDE.Eq.vDE;

import android.graphics.PointF;
import com.bytedance.adsdk.vDE.Eq.Is.vDE;
import com.bytedance.adsdk.vDE.Eq.Is.vZ;
import com.bytedance.adsdk.vDE.Is.Is.Bm;
import com.bytedance.adsdk.vDE.Is.Is.Eq;
import com.bytedance.adsdk.vDE.VH;
import com.bytedance.adsdk.vDE.bTR;

public class nO implements Eq {
    private final vDE Da;
    private final vZ<PointF, PointF> EM;
    private final vDE Eq;
    private final String Is;
    private final boolean PLq;
    private final vDE VH;
    private final vDE bTR;
    private final vDE eV;
    private final boolean nO;
    private final vDE rJU;
    private final Is vDE;

    public enum Is {
        STAR(1),
        POLYGON(2);
        
        private final int Eq;

        private Is(int i) {
            this.Eq = i;
        }

        public static Is Is(int i) {
            for (Is is : values()) {
                if (is.Eq == i) {
                    return is;
                }
            }
            return null;
        }
    }

    public nO(String str, Is is, vDE vde, vZ<PointF, PointF> vZVar, vDE vde2, vDE vde3, vDE vde4, vDE vde5, vDE vde6, boolean z, boolean z2) {
        this.Is = str;
        this.vDE = is;
        this.Eq = vde;
        this.EM = vZVar;
        this.eV = vde2;
        this.rJU = vde3;
        this.bTR = vde4;
        this.Da = vde5;
        this.VH = vde6;
        this.nO = z;
        this.PLq = z2;
    }

    public vDE Da() {
        return this.Da;
    }

    public vZ<PointF, PointF> EM() {
        return this.EM;
    }

    public vDE Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public boolean PLq() {
        return this.PLq;
    }

    public vDE VH() {
        return this.VH;
    }

    public vDE bTR() {
        return this.bTR;
    }

    public vDE eV() {
        return this.eV;
    }

    public boolean nO() {
        return this.nO;
    }

    public vDE rJU() {
        return this.rJU;
    }

    public Is vDE() {
        return this.vDE;
    }

    public Eq Is(VH vh, bTR btr, com.bytedance.adsdk.vDE.Eq.Eq.Is is) {
        return new Bm(vh, is, this);
    }
}
