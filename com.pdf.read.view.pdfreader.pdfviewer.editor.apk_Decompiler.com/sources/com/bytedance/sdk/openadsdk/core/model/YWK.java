package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

public class YWK {
    private double EM;
    private int Eq;
    private String Is;
    private boolean eV;
    private String rJU;
    private int vDE;

    public double EM() {
        return this.EM;
    }

    public int Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public String bTR() {
        return this.rJU;
    }

    public boolean eV() {
        return !TextUtils.isEmpty(this.Is) && this.vDE > 0 && this.Eq > 0;
    }

    public boolean rJU() {
        return this.eV;
    }

    public int vDE() {
        return this.vDE;
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(int i) {
        this.Eq = i;
    }

    public void Is(int i) {
        this.vDE = i;
    }

    public void vDE(String str) {
        this.rJU = str;
    }

    public void Is(boolean z) {
        this.eV = z;
    }
}
