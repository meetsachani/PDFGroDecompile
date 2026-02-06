package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.Eq;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import org.json.JSONObject;

public class Bm implements Eq {
    public SparseArray<Eq.Is> Bm;
    public final int Da;
    public int Dv;
    public final float EM;
    public final float Eq;
    public boolean ID;
    public final float Is;
    public final String PLq;
    public final int VH;
    public int YWK;
    public final int bTR;
    public int eAq;
    public final long eV;
    public final int nO;
    public final long rJU;
    public final boolean sWS;
    public JSONObject uQ;
    public final float vDE;
    public JSONObject vZ;

    public static class Is {
        /* access modifiers changed from: private */
        public int Bm;
        /* access modifiers changed from: private */
        public int Da;
        /* access modifiers changed from: private */
        public boolean Dv;
        /* access modifiers changed from: private */
        public float EM;
        /* access modifiers changed from: private */
        public long Eq;
        /* access modifiers changed from: private */
        public boolean ID = false;
        protected SparseArray<Eq.Is> Is = new SparseArray<>();
        /* access modifiers changed from: private */
        public int PLq;
        /* access modifiers changed from: private */
        public int VH;
        /* access modifiers changed from: private */
        public int YWK;
        /* access modifiers changed from: private */
        public float bTR;
        /* access modifiers changed from: private */
        public int eAq;
        /* access modifiers changed from: private */
        public float eV;
        /* access modifiers changed from: private */
        public int nO;
        /* access modifiers changed from: private */
        public float rJU;
        /* access modifiers changed from: private */
        public JSONObject sWS;
        /* access modifiers changed from: private */
        public JSONObject uQ;
        /* access modifiers changed from: private */
        public long vDE;
        /* access modifiers changed from: private */
        public String vZ;

        public Is EM(float f) {
            this.bTR = f;
            return this;
        }

        public Is Eq(int i) {
            this.eAq = i;
            return this;
        }

        public Is Is(int i) {
            this.YWK = i;
            return this;
        }

        public Is bTR(int i) {
            this.PLq = i;
            return this;
        }

        public Is eV(int i) {
            this.VH = i;
            return this;
        }

        public Is rJU(int i) {
            this.nO = i;
            return this;
        }

        public Is vDE(int i) {
            this.Bm = i;
            return this;
        }

        public Is EM(int i) {
            this.Da = i;
            return this;
        }

        public Is Eq(float f) {
            this.rJU = f;
            return this;
        }

        public Is Is(JSONObject jSONObject) {
            this.sWS = jSONObject;
            return this;
        }

        public Is vDE(long j) {
            this.Eq = j;
            return this;
        }

        public Is Is(boolean z) {
            this.Dv = z;
            return this;
        }

        public Is vDE(float f) {
            this.eV = f;
            return this;
        }

        public Is Is(long j) {
            this.vDE = j;
            return this;
        }

        public Is vDE(JSONObject jSONObject) {
            this.uQ = jSONObject;
            return this;
        }

        public Is Is(float f) {
            this.EM = f;
            return this;
        }

        public Is vDE(boolean z) {
            this.ID = z;
            return this;
        }

        public Is Is(String str) {
            this.vZ = str;
            return this;
        }

        public Is Is(SparseArray<Eq.Is> sparseArray) {
            this.Is = sparseArray;
            return this;
        }

        public Bm Is() {
            return new Bm(this);
        }
    }

    private Bm(@NonNull Is is) {
        this.ID = false;
        this.Is = is.bTR;
        this.vDE = is.rJU;
        this.Eq = is.eV;
        this.EM = is.EM;
        this.eV = is.Eq;
        this.rJU = is.vDE;
        this.bTR = is.Da;
        this.Da = is.VH;
        this.VH = is.nO;
        this.nO = is.PLq;
        this.PLq = is.vZ;
        this.Bm = is.Is;
        this.sWS = is.Dv;
        this.eAq = is.Bm;
        this.vZ = is.sWS;
        this.YWK = is.YWK;
        this.uQ = is.uQ;
        this.ID = is.ID;
        this.Dv = is.eAq;
    }
}
