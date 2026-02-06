package com.bytedance.adsdk.ugeno.Is;

import java.util.Map;
import java.util.TreeMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public class Eq {
    private String Da;
    private String EM;
    private int Eq;
    private Map<String, TreeMap<Float, String>> Is;
    private int VH = 1;
    private String bTR;
    private long eV;
    private JSONObject nO;
    private Is rJU;
    private long vDE;

    public static class Is {
        public String Is;
        public String vDE;
    }

    public String Da() {
        return this.bTR;
    }

    public int EM() {
        return this.Eq;
    }

    public long Eq() {
        return this.vDE;
    }

    public JSONObject Is() {
        return this.nO;
    }

    public String VH() {
        return this.Da;
    }

    public Is bTR() {
        return this.rJU;
    }

    public String eV() {
        return this.EM;
    }

    public int nO() {
        return this.VH;
    }

    public long rJU() {
        return this.eV;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AnimationModel{mKeyFramesMap=");
        sb.append(this.Is);
        sb.append(", mDuration=");
        sb.append(this.vDE);
        sb.append(", mPlayCount=");
        sb.append(this.Eq);
        sb.append(", mPlayDirection=");
        sb.append(this.EM);
        sb.append(", mDelay=");
        sb.append(this.eV);
        sb.append(", mName=");
        sb.append(this.Da);
        sb.append(", mPlayState=");
        sb.append(this.VH);
        sb.append(", mTransformOrigin='");
        sb.append(this.rJU);
        sb.append("', mTimingFunction='");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.bTR, "'}");
    }

    public Map<String, TreeMap<Float, String>> vDE() {
        return this.Is;
    }

    public void Eq(String str) {
        this.Da = str;
    }

    public void Is(JSONObject jSONObject) {
        this.nO = jSONObject;
    }

    public void vDE(long j) {
        this.eV = j;
    }

    public void Is(Map<String, TreeMap<Float, String>> map) {
        this.Is = map;
    }

    public void vDE(String str) {
        this.bTR = str;
    }

    public void Is(long j) {
        this.vDE = j;
    }

    public void vDE(int i) {
        this.VH = i;
    }

    public void Is(int i) {
        this.Eq = i;
    }

    public void Is(String str) {
        this.EM = str;
    }

    public void Is(Is is) {
        this.rJU = is;
    }
}
