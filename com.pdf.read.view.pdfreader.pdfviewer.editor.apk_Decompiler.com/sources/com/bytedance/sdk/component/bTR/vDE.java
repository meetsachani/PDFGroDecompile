package com.bytedance.sdk.component.bTR;

import com.bytedance.sdk.component.vDE.Is.nO;
import java.io.File;
import java.util.Map;

public class vDE {
    private File Da = null;
    final String EM;
    final Map<String, String> Eq;
    final int Is;
    private final boolean VH;
    nO bTR;
    final long eV;
    private byte[] nO = null;
    final long rJU;
    final String vDE;

    public vDE(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2) {
        this.VH = z;
        this.Is = i;
        this.vDE = str;
        this.Eq = map;
        this.EM = str2;
        this.eV = j;
        this.rJU = j2;
    }

    public String EM() {
        return this.EM;
    }

    public Map<String, String> Eq() {
        return this.Eq;
    }

    public int Is() {
        return this.Is;
    }

    public nO bTR() {
        return this.bTR;
    }

    public File eV() {
        return this.Da;
    }

    public boolean rJU() {
        return this.VH;
    }

    public String vDE() {
        return this.vDE;
    }

    public void Is(File file) {
        this.Da = file;
    }

    public void Is(byte[] bArr) {
        this.nO = bArr;
    }

    public void Is(nO nOVar) {
        this.bTR = nOVar;
    }
}
