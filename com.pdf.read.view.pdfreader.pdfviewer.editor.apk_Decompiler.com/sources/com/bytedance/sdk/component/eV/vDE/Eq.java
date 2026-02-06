package com.bytedance.sdk.component.eV.vDE;

import com.bytedance.sdk.component.eV.bTR;
import com.bytedance.sdk.component.eV.rJU;
import java.util.Map;

public class Eq<T> implements rJU {
    private String EM;
    private T Eq;
    Map<String, String> Is;
    private bTR eV;
    private int vDE;

    public Eq(int i, T t, String str) {
        this.vDE = i;
        this.Eq = t;
        this.EM = str;
    }

    public String EM() {
        return this.EM;
    }

    public T Eq() {
        return this.Eq;
    }

    public bTR Is() {
        return this.eV;
    }

    public Map<String, String> eV() {
        return this.Is;
    }

    public int vDE() {
        return this.vDE;
    }

    public void Is(bTR btr) {
        this.eV = btr;
    }

    public Eq(int i, T t, String str, Map<String, String> map) {
        this(i, t, str);
        this.Is = map;
    }
}
