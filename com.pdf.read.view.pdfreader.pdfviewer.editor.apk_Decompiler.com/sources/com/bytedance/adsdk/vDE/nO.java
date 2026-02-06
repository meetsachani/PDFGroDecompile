package com.bytedance.adsdk.vDE;

import android.graphics.Bitmap;
import java.util.List;
import org.json.JSONArray;

public class nO {
    private final String Da;
    private final String EM;
    private final String Eq;
    private final int Is;
    private Bitmap PLq;
    private final int[][] VH;
    private final List<Is> bTR;
    private final String eV;
    private final JSONArray nO;
    private final String rJU;
    private final int vDE;

    public static class Is {
        public String EM;
        public String Eq;
        public int Is;
        public String bTR;
        public int eV;
        public int rJU;
        public int vDE;
    }

    public nO(int i, int i2, String str, String str2, String str3, String str4, List<Is> list, String str5, int[][] iArr, JSONArray jSONArray) {
        this.Is = i;
        this.vDE = i2;
        this.Eq = str;
        this.EM = str2;
        this.eV = str3;
        this.rJU = str4;
        this.bTR = list;
        this.Da = str5;
        this.VH = iArr;
        this.nO = jSONArray;
    }

    public String Da() {
        return this.Eq;
    }

    public String EM() {
        return this.rJU;
    }

    public List<Is> Eq() {
        return this.bTR;
    }

    public int Is() {
        return this.Is;
    }

    public Bitmap PLq() {
        return this.PLq;
    }

    public String VH() {
        return this.EM;
    }

    public JSONArray bTR() {
        return this.nO;
    }

    public String eV() {
        return this.Da;
    }

    public String nO() {
        return this.eV;
    }

    public int[][] rJU() {
        return this.VH;
    }

    public int vDE() {
        return this.vDE;
    }

    public void Is(Bitmap bitmap) {
        this.PLq = bitmap;
    }
}
