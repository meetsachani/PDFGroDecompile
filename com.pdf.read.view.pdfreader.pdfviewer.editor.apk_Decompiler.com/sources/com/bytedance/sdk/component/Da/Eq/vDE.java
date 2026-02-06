package com.bytedance.sdk.component.Da.Eq;

public abstract class vDE implements Comparable<vDE>, Runnable {
    private long EM;
    private Runnable Eq;
    private int Is;
    private long eV;
    private long rJU;
    private String vDE;

    public vDE(String str) {
        this.Is = 5;
        this.vDE = str;
    }

    public Runnable Da() {
        return this.Eq;
    }

    public long EM() {
        return this.eV;
    }

    public long Eq() {
        return this.EM;
    }

    public void Is(int i) {
        this.Is = i;
    }

    public long bTR() {
        return this.rJU - this.eV;
    }

    public long eV() {
        return this.rJU;
    }

    public long rJU() {
        return this.eV - this.EM;
    }

    public String vDE() {
        return this.vDE;
    }

    public void Eq(long j) {
        this.rJU = j;
    }

    public int Is() {
        return this.Is;
    }

    public void vDE(long j) {
        this.eV = j;
    }

    /* renamed from: Is */
    public int compareTo(vDE vde) {
        if (Is() < vde.Is()) {
            return 1;
        }
        return Is() >= vde.Is() ? -1 : 0;
    }

    public vDE(int i, String str) {
        this.Is = i;
        this.vDE = str;
    }

    public void Is(long j) {
        this.EM = j;
    }

    public vDE(String str, Runnable runnable) {
        this.Is = 5;
        this.vDE = str;
        this.Eq = runnable;
    }
}
