package com.bytedance.adsdk.vDE.Eq;

import com.bytedance.adsdk.vDE.Eq.vDE.YWK;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;

public class EM {
    private final double EM;
    private final double Eq;
    private final List<YWK> Is;
    private final String eV;
    private final String rJU;
    private final char vDE;

    public EM(List<YWK> list, char c, double d, double d2, String str, String str2) {
        this.Is = list;
        this.vDE = c;
        this.Eq = d;
        this.EM = d2;
        this.eV = str;
        this.rJU = str2;
    }

    public static int Is(char c, String str, String str2) {
        return str2.hashCode() + OooOOO0.HISPj7KHQ7(c * 31, 31, str);
    }

    public int hashCode() {
        return Is(this.vDE, this.rJU, this.eV);
    }

    public double vDE() {
        return this.EM;
    }

    public List<YWK> Is() {
        return this.Is;
    }
}
