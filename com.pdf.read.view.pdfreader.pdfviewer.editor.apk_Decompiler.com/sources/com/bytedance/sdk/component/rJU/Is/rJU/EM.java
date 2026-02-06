package com.bytedance.sdk.component.rJU.Is.rJU;

import android.text.TextUtils;
import java.util.Map;

public class EM {
    private String Da;
    private int EM = -1;
    private final boolean Eq;
    private final String Is;
    private boolean PLq;
    private int VH = 0;
    private String bTR;
    private final int eV;
    private String nO = null;
    private final String rJU;
    private final String vDE;

    public EM(String str, String str2, boolean z, int i, String str3) {
        this.Is = str;
        this.vDE = str2;
        this.Eq = z;
        this.eV = i;
        this.rJU = str3;
    }

    public int Da() {
        return this.VH;
    }

    public int EM() {
        return this.EM;
    }

    public boolean Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public boolean PLq() {
        return this.EM == -1;
    }

    public String VH() {
        return this.Da;
    }

    public String bTR() {
        return this.bTR;
    }

    public int eV() {
        return this.eV;
    }

    public boolean nO() {
        return this.PLq;
    }

    public String rJU() {
        return this.rJU;
    }

    public String vDE() {
        return this.vDE;
    }

    public void Eq(String str) {
        this.nO = str;
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(this.Da)) {
                this.Da = String.valueOf(this.nO);
                return;
            }
            this.Da += "," + this.nO;
        }
    }

    public void Is(int i) {
        this.EM = i;
    }

    public void vDE(int i) {
        this.VH = i;
        if (i != 0) {
            if (TextUtils.isEmpty(this.bTR)) {
                this.bTR = String.valueOf(this.VH);
                return;
            }
            this.bTR += "," + this.VH;
        }
    }

    public void Is(String str) {
        this.bTR = str;
    }

    public void Is(boolean z) {
        this.PLq = z;
    }

    public Runnable Is(String str, Map<String, String> map) {
        return Is.Is().Is(this, str, map);
    }

    public void vDE(String str) {
        this.Da = str;
    }
}
