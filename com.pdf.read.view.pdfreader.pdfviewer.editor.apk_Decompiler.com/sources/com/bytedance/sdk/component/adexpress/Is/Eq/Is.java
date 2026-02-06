package com.bytedance.sdk.component.adexpress.Is.Eq;

import android.text.TextUtils;
import android.util.Pair;
import com.facebook.internal.ServerProtocol;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.json.JSONArray;
import org.json.JSONObject;

public class Is {
    private List<C0048Is> EM;
    private String Eq;
    private String Is;
    private Map<String, Is> bTR = new ConcurrentHashMap();
    private vDE eV;
    private String rJU;
    private String vDE;

    /* renamed from: com.bytedance.sdk.component.adexpress.Is.Eq.Is$Is  reason: collision with other inner class name */
    public static class C0048Is {
        private int Eq;
        private String Is;
        private String vDE;

        public int Eq() {
            return this.Eq;
        }

        public String Is() {
            return this.Is;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
            r0 = r3.vDE;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean equals(java.lang.Object r4) {
            /*
                r3 = this;
                boolean r0 = r4 instanceof com.bytedance.sdk.component.adexpress.Is.Eq.Is.C0048Is
                if (r0 == 0) goto L_0x0026
                java.lang.String r0 = r3.Is
                r1 = 0
                if (r0 == 0) goto L_0x0025
                com.bytedance.sdk.component.adexpress.Is.Eq.Is$Is r4 = (com.bytedance.sdk.component.adexpress.Is.Eq.Is.C0048Is) r4
                java.lang.String r2 = r4.Is()
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L_0x0025
                java.lang.String r0 = r3.vDE
                if (r0 == 0) goto L_0x0025
                java.lang.String r4 = r4.vDE()
                boolean r4 = r0.equals(r4)
                if (r4 == 0) goto L_0x0025
                r4 = 1
                return r4
            L_0x0025:
                return r1
            L_0x0026:
                boolean r4 = super.equals(r4)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.Is.Eq.Is.C0048Is.equals(java.lang.Object):boolean");
        }

        public String vDE() {
            return this.vDE;
        }

        public void Is(String str) {
            this.Is = str;
        }

        public void vDE(String str) {
            this.vDE = str;
        }

        public void Is(int i) {
            this.Eq = i;
        }
    }

    public static class vDE {
        private List<Pair<String, String>> Eq;
        /* access modifiers changed from: private */
        public String Is;
        /* access modifiers changed from: private */
        public String vDE;

        public String Is() {
            return this.Is;
        }

        public void vDE(String str) {
            this.vDE = str;
        }

        public void Is(String str) {
            this.Is = str;
        }

        public List<Pair<String, String>> vDE() {
            return this.Eq;
        }

        public void Is(List<Pair<String, String>> list) {
            this.Eq = list;
        }
    }

    public boolean Da() {
        return !TextUtils.isEmpty(EM()) && !TextUtils.isEmpty(Eq()) && !TextUtils.isEmpty(vDE());
    }

    public String EM() {
        return this.Eq;
    }

    public String Eq() {
        return this.vDE;
    }

    public Map<String, Is> Is() {
        return this.bTR;
    }

    public JSONObject VH() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", vDE());
            jSONObject.putOpt(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, Eq());
            jSONObject.putOpt(d9.h.Z, EM());
            if (!TextUtils.isEmpty(this.rJU)) {
                jSONObject.put("template_fetch_url", this.rJU);
            }
            JSONArray jSONArray = new JSONArray();
            if (rJU() != null) {
                for (C0048Is next : rJU()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", next.Is());
                    jSONObject2.putOpt("md5", next.vDE());
                    jSONObject2.putOpt("level", Integer.valueOf(next.Eq()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.bTR.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z = false;
                for (String next2 : this.bTR.keySet()) {
                    Is is = this.bTR.get(next2);
                    if (is != null) {
                        jSONObject3.put(next2, is.VH());
                        z = true;
                    }
                }
                if (z) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            vDE eV2 = eV();
            if (eV2 != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", eV2.Is);
                jSONObject4.put("md5", eV2.vDE);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> vDE2 = eV2.vDE();
                if (vDE2 != null) {
                    for (Pair next3 : vDE2) {
                        jSONObject5.put((String) next3.first, next3.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String bTR() {
        return this.rJU;
    }

    public vDE eV() {
        return this.eV;
    }

    public String nO() {
        JSONObject VH;
        if (!Da() || (VH = VH()) == null) {
            return null;
        }
        return VH.toString();
    }

    public List<C0048Is> rJU() {
        if (this.EM == null) {
            this.EM = new ArrayList();
        }
        return this.EM;
    }

    public String vDE() {
        return this.Is;
    }

    public static Is eV(String str) {
        if (str == null) {
            return null;
        }
        try {
            return Is(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void EM(String str) {
        this.rJU = str;
    }

    public void Eq(String str) {
        this.Eq = str;
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(String str) {
        this.vDE = str;
    }

    public void Is(vDE vde) {
        this.eV = vde;
    }

    public void Is(List<C0048Is> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.EM = list;
    }

    public static Is Is(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null) {
            return null;
        }
        Is is = new Is();
        is.Is(jSONObject.optString("name"));
        is.vDE(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION));
        is.Eq(jSONObject.optString(d9.h.Z));
        is.EM(jSONObject.optString("template_fetch_url", ""));
        JSONArray optJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                C0048Is is2 = new C0048Is();
                is2.Is(optJSONObject2.optString("url"));
                is2.vDE(optJSONObject2.optString("md5"));
                is2.Is(optJSONObject2.optInt("level"));
                arrayList.add(is2);
            }
        }
        is.Is((List<C0048Is>) arrayList);
        try {
            JSONObject optJSONObject3 = jSONObject.optJSONObject("engines");
            if (optJSONObject3 != null) {
                Iterator<String> keys = optJSONObject3.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Is Is2 = Is(optJSONObject3.optJSONObject(next));
                    if (Is2 != null) {
                        is.Is().put(next, Is2);
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        if (jSONObject.has("resources_archive") && (optJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            vDE vde = new vDE();
            vde.Is(optJSONObject.optString("url"));
            vde.vDE(optJSONObject.optString("md5"));
            JSONObject optJSONObject4 = optJSONObject.optJSONObject("map");
            if (optJSONObject4 != null) {
                Iterator<String> keys2 = optJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    OooOOO0.OooOOOO(next2, optJSONObject4.optString(next2), arrayList2);
                }
                vde.Is((List<Pair<String, String>>) arrayList2);
            }
            is.Is(vde);
        }
        if (!is.Da()) {
            return null;
        }
        return is;
    }
}
