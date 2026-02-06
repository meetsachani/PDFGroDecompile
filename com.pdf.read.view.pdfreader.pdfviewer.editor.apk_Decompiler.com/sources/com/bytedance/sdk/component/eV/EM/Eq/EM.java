package com.bytedance.sdk.component.eV.EM.Eq;

import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.bTR;
import java.util.Map;

public class EM<T> implements PLq {
    private boolean Da;
    private T EM;
    private T Eq;
    private String Is;
    private int PLq;
    private boolean VH;
    private Map<String, String> bTR;
    private int eV;
    private bTR nO;
    private int rJU;
    private String vDE;

    public Map<String, String> EM() {
        return this.bTR;
    }

    public T Eq() {
        return this.EM;
    }

    public EM Is(Eq eq, T t) {
        this.Eq = t;
        this.Is = eq.nO();
        this.vDE = eq.Is();
        this.eV = eq.vDE();
        this.rJU = eq.Eq();
        this.VH = eq.vZ();
        this.nO = eq.sWS();
        this.PLq = eq.YWK();
        return this;
    }

    public int bTR() {
        return this.PLq;
    }

    public boolean eV() {
        return this.Da;
    }

    public boolean rJU() {
        return this.VH;
    }

    public T vDE() {
        return this.Eq;
    }

    public EM Is(Eq eq, T t, Map<String, String> map, boolean z) {
        this.bTR = map;
        this.Da = z;
        return Is(eq, t);
    }

    public String Is() {
        return this.vDE;
    }

    public void Is(Object obj) {
        this.EM = this.Eq;
        this.Eq = obj;
    }
}
