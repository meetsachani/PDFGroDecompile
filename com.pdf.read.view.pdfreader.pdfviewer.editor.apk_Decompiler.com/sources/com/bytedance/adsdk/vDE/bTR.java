package com.bytedance.adsdk.vDE;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.adsdk.vDE.Eq.EM;
import com.bytedance.adsdk.vDE.Eq.Eq.eV;
import com.bytedance.adsdk.vDE.Eq.rJU;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

public class bTR {
    private boolean Bm;
    private LongSparseArray<eV> Da;
    private vDE Dv;
    private Map<String, nO> EM;
    private Map<String, List<eV>> Eq;
    private Is ID;
    private final ID Is = new ID();
    private float PLq;
    private List<eV> VH;
    private Eq YWK;
    private SparseArray<EM> bTR;
    private float eAq;
    private Map<String, com.bytedance.adsdk.vDE.Eq.Eq> eV;
    private Rect nO;
    private List<rJU> rJU;
    private int sWS = 0;
    private String uQ = "";
    private final HashSet<String> vDE = new HashSet<>();
    private float vZ;

    public static class Eq {
        public String EM;
        public String Eq;
        public int Is;
        public JSONArray bTR;
        public int[] eV;
        public String rJU;
        public String vDE;
    }

    public static class Is {
        public int EM;
        public Map<String, Object> Eq;
        public int Is;
        public JSONArray bTR;
        public int eV;
        public String rJU;
        public Map<String, Object> vDE;
    }

    public static class vDE {
        public JSONArray Eq;
        public String Is;
        public int[][] vDE;
    }

    public SparseArray<EM> Bm() {
        return this.bTR;
    }

    public Eq Da() {
        return this.YWK;
    }

    public Rect EM() {
        return this.nO;
    }

    public ID Eq() {
        return this.Is;
    }

    public void Is(Rect rect, float f, float f2, float f3, List<eV> list, LongSparseArray<eV> longSparseArray, Map<String, List<eV>> map, Map<String, nO> map2, SparseArray<EM> sparseArray, Map<String, com.bytedance.adsdk.vDE.Eq.Eq> map3, List<rJU> list2, Eq eq, String str, Is is, vDE vde) {
        this.nO = rect;
        this.PLq = f;
        this.eAq = f2;
        this.vZ = f3;
        this.VH = list;
        this.Da = longSparseArray;
        this.Eq = map;
        this.EM = map2;
        this.bTR = sparseArray;
        this.eV = map3;
        this.rJU = list2;
        this.YWK = eq;
        this.uQ = str;
        this.ID = is;
        this.Dv = vde;
    }

    public Is PLq() {
        return this.ID;
    }

    public String VH() {
        return this.uQ;
    }

    public Map<String, nO> YWK() {
        return this.EM;
    }

    public float bTR() {
        return this.eAq;
    }

    public float eAq() {
        return this.vZ;
    }

    public float eV() {
        return (float) ((long) ((uQ() / this.vZ) * 1000.0f));
    }

    public vDE nO() {
        return this.Dv;
    }

    public float rJU() {
        return this.PLq;
    }

    public Map<String, com.bytedance.adsdk.vDE.Eq.Eq> sWS() {
        return this.eV;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        for (eV Is2 : this.VH) {
            sb.append(Is2.Is("\t"));
        }
        return sb.toString();
    }

    public float uQ() {
        return this.eAq - this.PLq;
    }

    public int vDE() {
        return this.sWS;
    }

    public List<eV> vZ() {
        return this.VH;
    }

    public rJU Eq(String str) {
        int size = this.rJU.size();
        for (int i = 0; i < size; i++) {
            rJU rju = this.rJU.get(i);
            if (rju.Is(str)) {
                return rju;
            }
        }
        return null;
    }

    public void vDE(boolean z) {
        this.Is.Is(z);
    }

    public List<eV> vDE(String str) {
        return this.Eq.get(str);
    }

    public void Is(String str) {
        this.vDE.add(str);
    }

    public void Is(boolean z) {
        this.Bm = z;
    }

    public void Is(int i) {
        this.sWS += i;
    }

    public boolean Is() {
        return this.Bm;
    }

    public eV Is(long j) {
        return this.Da.get(j);
    }

    public float Is(float f) {
        return com.bytedance.adsdk.vDE.rJU.eV.Is(this.PLq, this.eAq, f);
    }
}
