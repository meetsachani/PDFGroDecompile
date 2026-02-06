package com.bytedance.sdk.openadsdk.core.PLq;

import com.bytedance.sdk.openadsdk.core.PLq.Eq.Is;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Eq {
    protected String Da;
    protected Is.vDE EM;
    protected Is.C0075Is Eq;
    protected int Is;
    private final AtomicBoolean PLq = new AtomicBoolean(false);
    protected String VH;
    protected List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> bTR = new ArrayList();
    private feP eAq;
    protected String eV;
    private String nO;
    protected List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> rJU = new ArrayList();
    protected int vDE;

    /* renamed from: com.bytedance.sdk.openadsdk.core.PLq.Eq$1  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE[] r0 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.STATIC_RESOURCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.HTML_RESOURCE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bytedance.sdk.openadsdk.core.PLq.Eq.Is$vDE r1 = com.bytedance.sdk.openadsdk.core.PLq.Eq.Is.vDE.IFRAME_RESOURCE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.PLq.Eq.AnonymousClass1.<clinit>():void");
        }
    }

    public Eq(int i, int i2, Is.C0075Is is, Is.vDE vde, String str, List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> list, List<com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq> list2, String str2) {
        this.Is = i;
        this.vDE = i2;
        this.Eq = is;
        this.EM = vde;
        this.eV = str;
        this.rJU = list;
        this.bTR = list2;
        this.Da = str2;
        this.VH = "endcard_click";
    }

    public String EM() {
        int i = AnonymousClass1.Is[this.EM.ordinal()];
        if (i == 1) {
            Is.C0075Is is = this.Eq;
            if (is == Is.C0075Is.IMAGE) {
                return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("<html><head></head><body style=\"margin:0;padding:0\"><img src=\""), this.eV, "\" width=\"100%\" style=\"max-width:100%;max-height:100%;\" /></body></html>");
            }
            if (is == Is.C0075Is.JAVASCRIPT) {
                return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("<script src=\""), this.eV, "\"></script>");
            }
            return null;
        } else if (i == 2) {
            return this.eV;
        } else {
            if (i != 3) {
                return null;
            }
            StringBuilder sb = new StringBuilder("<iframe frameborder=\"0\" scrolling=\"no\" marginheight=\"0\" marginwidth=\"0\" style=\"border: 0px; margin: 0px;\" width=\"");
            sb.append(this.Is);
            sb.append("\" height=\"");
            sb.append(this.vDE);
            sb.append("\" src=\"");
            return C2371HISPj7KHQ7.OooO0oO(sb, this.eV, "\"></iframe>");
        }
    }

    public int Eq() {
        return this.vDE;
    }

    public void Is(long j) {
        com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq.Is(this.rJU, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null, j, this.nO, new Eq.vDE(this.VH, this.eAq));
    }

    public String eV() {
        if (this.EM == Is.vDE.STATIC_RESOURCE && this.Eq == Is.C0075Is.IMAGE) {
            return this.eV;
        }
        return null;
    }

    public String rJU() {
        return this.eV;
    }

    public int vDE() {
        return this.Is;
    }

    public static float Is(int i, int i2, int i3, int i4, Is.vDE vde, Is.C0075Is is) {
        if (i2 == 0 || i4 == 0) {
            return 0.0f;
        }
        float f = (float) i;
        float f2 = (float) i3;
        return Is(vde, is) / ((Math.abs((f - f2) / f) + Math.abs((f / ((float) i2)) - (f2 / ((float) i4)))) + 1.0f);
    }

    public void vDE(long j) {
        if (this.PLq.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq.vDE(this.bTR, (com.bytedance.sdk.openadsdk.core.PLq.Is.Is) null, j, this.nO);
        }
    }

    public static Eq vDE(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("width");
        int optInt2 = jSONObject.optInt("height");
        String optString = jSONObject.optString("creativeType", Is.C0075Is.NONE.toString());
        String optString2 = jSONObject.optString("resourceType", Is.vDE.HTML_RESOURCE.toString());
        String optString3 = jSONObject.optString("contentUrl");
        String optString4 = jSONObject.optString("clickThroughUri");
        JSONArray optJSONArray = jSONObject.optJSONArray("clickTrackers");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("creativeViewTrackers");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            arrayList.add(new Eq.Is(optJSONArray.optString(i)).Is());
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
            arrayList2.add(new Eq.Is(optJSONArray2.optString(i2)).Is());
        }
        return new Eq(optInt, optInt2, Is.C0075Is.valueOf(optString), Is.vDE.valueOf(optString2), optString3, arrayList, arrayList2, optString4);
    }

    private static float Is(Is.vDE vde, Is.C0075Is is) {
        int i = AnonymousClass1.Is[vde.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return i != 3 ? 0.0f : 1.0f;
            }
            return 1.2f;
        } else if (Is.C0075Is.JAVASCRIPT.equals(is)) {
            return 1.0f;
        } else {
            if (Is.C0075Is.IMAGE.equals(is)) {
                return 0.8f;
            }
            return 0.0f;
        }
    }

    public void Is(String str) {
        this.nO = str;
    }

    public JSONObject Is() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", this.Is);
        jSONObject.put("height", this.vDE);
        jSONObject.put("creativeType", this.Eq.toString());
        jSONObject.put("resourceType", this.EM.toString());
        jSONObject.put("contentUrl", this.eV);
        jSONObject.put("clickThroughUri", this.Da);
        jSONObject.put("clickTrackers", com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq.Is(this.rJU));
        jSONObject.put("creativeViewTrackers", com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq.Is(this.bTR));
        return jSONObject;
    }

    public void Is(feP fep) {
        this.eAq = fep;
    }
}
