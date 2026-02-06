package com.bytedance.sdk.component.rJU.Is.eV;

import java.util.UUID;

public abstract class eV implements Comparable<eV>, Runnable {
    private String Eq;
    private int Is = 5;
    private String vDE = (UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime()));

    public eV(String str) {
        this.Eq = str;
    }

    public void Is(int i) {
        this.Is = i;
    }

    public int Is() {
        return this.Is;
    }

    /* renamed from: Is */
    public int compareTo(eV eVVar) {
        if (Is() < eVVar.Is()) {
            return 1;
        }
        return Is() >= eVVar.Is() ? -1 : 0;
    }
}
