package com.bytedance.sdk.openadsdk.core.model;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class nO {
    private final int Bm;
    private final float Da;
    private final JSONObject Dv;
    private final int[] EM;
    private final int[] Eq;
    private final String ID;
    private final int[] Is;
    private final int PLq;
    private final long VH;
    private final int YWK;
    private final float bTR;
    private final int eAq;
    private final float eV;
    private final long nO;
    private final float rJU;
    private final SparseArray<Eq.Is> sWS;
    private final JSONObject uQ;
    private final int[] vDE;
    private final int vZ;

    public static class Is {
        /* access modifiers changed from: private */
        public int Bm;
        /* access modifiers changed from: private */
        public float Da;
        /* access modifiers changed from: private */
        public String Dv;
        /* access modifiers changed from: private */
        public long EM;
        float Eq;
        /* access modifiers changed from: private */
        public JSONObject HO;
        /* access modifiers changed from: private */
        public int ID;
        float Is;
        /* access modifiers changed from: private */
        public int[] PLq;
        /* access modifiers changed from: private */
        public float VH;
        /* access modifiers changed from: private */
        public int YWK;
        /* access modifiers changed from: private */
        public float bTR;
        /* access modifiers changed from: private */
        public int[] eAq;
        /* access modifiers changed from: private */
        public long eV;
        /* access modifiers changed from: private */
        public JSONObject feP;
        /* access modifiers changed from: private */
        public int[] nO;
        /* access modifiers changed from: private */
        public float rJU;
        /* access modifiers changed from: private */
        public int sWS;
        /* access modifiers changed from: private */
        public SparseArray<Eq.Is> uQ;
        int vDE;
        /* access modifiers changed from: private */
        public int[] vZ;
        /* access modifiers changed from: private */
        public int ySz;

        public Is EM(float f) {
            this.bTR = f;
            return this;
        }

        public Is Eq(int i) {
            this.vDE = i;
            return this;
        }

        public Is Is(int i) {
            this.ySz = i;
            return this;
        }

        public Is eV(float f) {
            this.Da = f;
            return this;
        }

        public Is rJU(float f) {
            this.VH = f;
            return this;
        }

        public Is vDE(JSONObject jSONObject) {
            this.HO = jSONObject;
            return this;
        }

        public Is EM(int[] iArr) {
            this.vZ = iArr;
            return this;
        }

        public Is Eq(float f) {
            this.rJU = f;
            return this;
        }

        public Is Is(JSONObject jSONObject) {
            this.feP = jSONObject;
            return this;
        }

        public Is eV(int i) {
            this.sWS = i;
            return this;
        }

        public Is rJU(int i) {
            this.YWK = i;
            return this;
        }

        public Is vDE(int i) {
            this.ID = i;
            return this;
        }

        public Is EM(int i) {
            this.Bm = i;
            return this;
        }

        public Is Eq(int[] iArr) {
            this.eAq = iArr;
            return this;
        }

        public Is Is(SparseArray<Eq.Is> sparseArray) {
            this.uQ = sparseArray;
            return this;
        }

        public Is vDE(float f) {
            this.Eq = f;
            return this;
        }

        public Is Is(float f) {
            this.Is = f;
            return this;
        }

        public Is vDE(long j) {
            this.eV = j;
            return this;
        }

        public Is Is(long j) {
            this.EM = j;
            return this;
        }

        public Is vDE(int[] iArr) {
            this.PLq = iArr;
            return this;
        }

        public Is Is(int[] iArr) {
            this.nO = iArr;
            return this;
        }

        public Is Is(String str) {
            this.Dv = str;
            return this;
        }

        public nO Is() {
            return new nO(this);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(16:1|2|(3:4|5|(2:8|6))|9|10|(1:14)|15|(1:19)|20|(1:24)|25|(1:29)|30|(1:32)|33|(1:35)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0023 */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x012b A[Catch:{ Exception -> 0x013d }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0138 A[Catch:{ Exception -> 0x013d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONObject Is() {
        /*
            r7 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            org.json.JSONObject r1 = r7.Dv     // Catch:{ Exception -> 0x013d }
            if (r1 == 0) goto L_0x0023
            java.util.Iterator r1 = r1.keys()     // Catch:{ Exception -> 0x0023 }
        L_0x000d:
            boolean r2 = r1.hasNext()     // Catch:{ Exception -> 0x0023 }
            if (r2 == 0) goto L_0x0023
            java.lang.Object r2 = r1.next()     // Catch:{ Exception -> 0x0023 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x0023 }
            org.json.JSONObject r3 = r7.Dv     // Catch:{ Exception -> 0x0023 }
            java.lang.Object r3 = r3.opt(r2)     // Catch:{ Exception -> 0x0023 }
            r0.putOpt(r2, r3)     // Catch:{ Exception -> 0x0023 }
            goto L_0x000d
        L_0x0023:
            int[] r1 = r7.Is     // Catch:{ Exception -> 0x013d }
            r2 = 1
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L_0x0046
            int r5 = r1.length     // Catch:{ Exception -> 0x013d }
            if (r5 != r4) goto L_0x0046
            java.lang.String r5 = "ad_x"
            r1 = r1[r3]     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r0.putOpt(r5, r1)     // Catch:{ Exception -> 0x013d }
            java.lang.String r5 = "ad_y"
            int[] r6 = r7.Is     // Catch:{ Exception -> 0x013d }
            r6 = r6[r2]     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x013d }
            r1.putOpt(r5, r6)     // Catch:{ Exception -> 0x013d }
        L_0x0046:
            int[] r1 = r7.vDE     // Catch:{ Exception -> 0x013d }
            if (r1 == 0) goto L_0x0066
            int r5 = r1.length     // Catch:{ Exception -> 0x013d }
            if (r5 != r4) goto L_0x0066
            java.lang.String r5 = "width"
            r1 = r1[r3]     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r0.putOpt(r5, r1)     // Catch:{ Exception -> 0x013d }
            java.lang.String r5 = "height"
            int[] r6 = r7.vDE     // Catch:{ Exception -> 0x013d }
            r6 = r6[r2]     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x013d }
            r1.putOpt(r5, r6)     // Catch:{ Exception -> 0x013d }
        L_0x0066:
            int[] r1 = r7.Eq     // Catch:{ Exception -> 0x013d }
            if (r1 == 0) goto L_0x0086
            int r5 = r1.length     // Catch:{ Exception -> 0x013d }
            if (r5 != r4) goto L_0x0086
            java.lang.String r5 = "button_x"
            r1 = r1[r3]     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r0.putOpt(r5, r1)     // Catch:{ Exception -> 0x013d }
            java.lang.String r5 = "button_y"
            int[] r6 = r7.Eq     // Catch:{ Exception -> 0x013d }
            r6 = r6[r2]     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x013d }
            r1.putOpt(r5, r6)     // Catch:{ Exception -> 0x013d }
        L_0x0086:
            int[] r1 = r7.EM     // Catch:{ Exception -> 0x013d }
            if (r1 == 0) goto L_0x00a6
            int r5 = r1.length     // Catch:{ Exception -> 0x013d }
            if (r5 != r4) goto L_0x00a6
            java.lang.String r4 = "button_width"
            r1 = r1[r3]     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r0.putOpt(r4, r1)     // Catch:{ Exception -> 0x013d }
            java.lang.String r3 = "button_height"
            int[] r4 = r7.EM     // Catch:{ Exception -> 0x013d }
            r2 = r4[r2]     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x013d }
            r1.putOpt(r3, r2)     // Catch:{ Exception -> 0x013d }
        L_0x00a6:
            java.lang.String r1 = "down_x"
            float r2 = r7.eV     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = java.lang.Float.toString(r2)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r0.putOpt(r1, r2)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "down_y"
            float r3 = r7.rJU     // Catch:{ Exception -> 0x013d }
            java.lang.String r3 = java.lang.Float.toString(r3)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "up_x"
            float r3 = r7.bTR     // Catch:{ Exception -> 0x013d }
            java.lang.String r3 = java.lang.Float.toString(r3)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "up_y"
            float r3 = r7.Da     // Catch:{ Exception -> 0x013d }
            java.lang.String r3 = java.lang.Float.toString(r3)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "down_time"
            long r3 = r7.VH     // Catch:{ Exception -> 0x013d }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "up_time"
            long r3 = r7.nO     // Catch:{ Exception -> 0x013d }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "toolType"
            int r3 = r7.PLq     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "deviceId"
            int r3 = r7.eAq     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "source"
            int r3 = r7.vZ     // Catch:{ Exception -> 0x013d }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "ft"
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq$Is> r3 = r7.sWS     // Catch:{ Exception -> 0x013d }
            int r4 = r7.Bm     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r3 = Is(r3, r4)     // Catch:{ Exception -> 0x013d }
            org.json.JSONObject r1 = r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            java.lang.String r2 = "click_area_type"
            java.lang.String r3 = r7.ID     // Catch:{ Exception -> 0x013d }
            r1.putOpt(r2, r3)     // Catch:{ Exception -> 0x013d }
            int r1 = r7.YWK     // Catch:{ Exception -> 0x013d }
            if (r1 <= 0) goto L_0x0134
            java.lang.String r2 = "areaType"
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x013d }
            r0.putOpt(r2, r1)     // Catch:{ Exception -> 0x013d }
        L_0x0134:
            org.json.JSONObject r1 = r7.uQ     // Catch:{ Exception -> 0x013d }
            if (r1 == 0) goto L_0x013d
            java.lang.String r2 = "rectInfo"
            r0.putOpt(r2, r1)     // Catch:{ Exception -> 0x013d }
        L_0x013d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.nO.Is():org.json.JSONObject");
    }

    private nO(@NonNull Is is) {
        this.Is = is.PLq;
        this.vDE = is.eAq;
        this.EM = is.vZ;
        this.Eq = is.nO;
        this.eV = is.VH;
        this.rJU = is.Da;
        this.bTR = is.bTR;
        this.Da = is.rJU;
        this.VH = is.eV;
        this.nO = is.EM;
        this.PLq = is.Bm;
        this.eAq = is.sWS;
        this.vZ = is.YWK;
        this.Bm = is.ID;
        this.sWS = is.uQ;
        this.ID = is.Dv;
        this.YWK = is.ySz;
        this.uQ = is.feP;
        this.Dv = is.HO;
    }

    public static JSONObject Is(SparseArray<Eq.Is> sparseArray, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            if (sparseArray != null) {
                for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                    Eq.Is valueAt = sparseArray.valueAt(i2);
                    if (valueAt != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("force", Double.valueOf(valueAt.Eq)).putOpt("mr", Double.valueOf(valueAt.vDE)).putOpt("phase", Integer.valueOf(valueAt.Is)).putOpt("ts", Long.valueOf(valueAt.EM));
                        jSONArray.put(jSONObject2);
                        jSONObject.putOpt("ftc", Integer.valueOf(i)).putOpt("info", jSONArray);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
