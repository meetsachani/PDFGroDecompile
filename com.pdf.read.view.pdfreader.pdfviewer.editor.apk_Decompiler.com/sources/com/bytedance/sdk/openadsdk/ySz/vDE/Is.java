package com.bytedance.sdk.openadsdk.ySz.vDE;

import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    private List<C0094Is> Eq;
    private String Is;
    private List<C0094Is> vDE;

    /* renamed from: com.bytedance.sdk.openadsdk.ySz.vDE.Is$Is  reason: collision with other inner class name */
    public static class C0094Is {
        /* access modifiers changed from: private */
        public int Eq;
        private String Is;
        private String vDE;

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0013, code lost:
            r0 = r3.vDE;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                boolean r0 = r4 instanceof com.bytedance.sdk.openadsdk.ySz.vDE.Is.C0094Is
                if (r0 == 0) goto L_0x0022
                java.lang.String r0 = r3.Is
                r1 = 0
                if (r0 == 0) goto L_0x0021
                com.bytedance.sdk.openadsdk.ySz.vDE.Is$Is r4 = (com.bytedance.sdk.openadsdk.ySz.vDE.Is.C0094Is) r4
                java.lang.String r2 = r4.Is
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L_0x0021
                java.lang.String r0 = r3.vDE
                if (r0 == 0) goto L_0x0021
                java.lang.String r4 = r4.vDE
                boolean r4 = r0.equals(r4)
                if (r4 == 0) goto L_0x0021
                r4 = 1
                return r4
            L_0x0021:
                return r1
            L_0x0022:
                boolean r4 = super.equals(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.ySz.vDE.Is.C0094Is.equals(java.lang.Object):boolean");
        }

        public static C0094Is Is(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0094Is is = new C0094Is();
            is.Is = jSONObject.optString("url");
            is.vDE = jSONObject.optString("md5");
            is.Eq = jSONObject.optInt("type");
            return is;
        }

        public String Is() {
            return this.Is;
        }
    }

    public List<C0094Is> Eq() {
        return this.Eq;
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(List<C0094Is> list) {
        this.Eq = list;
    }

    public void Is(List<C0094Is> list) {
        this.vDE = list;
    }

    public List<C0094Is> vDE() {
        return this.vDE;
    }

    public static Is vDE(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Is is = new Is();
            is.Is(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION));
            JSONArray optJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C0094Is Is2 = C0094Is.Is(optJSONArray.optJSONObject(i));
                    if (Is2 != null) {
                        if (Is2.Eq == 1) {
                            arrayList.add(Is2);
                        } else if (Is2.Eq == 2 && arrayList2.size() < 10) {
                            arrayList2.add(Is2);
                        }
                    }
                }
            }
            is.Is((List<C0094Is>) arrayList);
            is.vDE((List<C0094Is>) arrayList2);
            return is;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String Is() {
        return this.Is;
    }
}
