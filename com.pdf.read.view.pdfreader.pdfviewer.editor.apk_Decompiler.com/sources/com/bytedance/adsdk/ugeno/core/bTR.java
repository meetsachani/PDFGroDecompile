package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.bTR.vDE;
import com.facebook.appevents.codeless.internal.Constants;
import com.facebook.internal.ServerProtocol;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class bTR {
    private float Da;
    private JSONObject EM;
    private String Eq;
    private JSONObject Is;
    private float VH;
    private boolean bTR;
    private String eV;
    private JSONObject rJU;
    private JSONObject vDE;

    public static class Is {
        /* access modifiers changed from: private */
        public String Da;
        /* access modifiers changed from: private */
        public JSONObject EM;
        /* access modifiers changed from: private */
        public JSONObject Eq;
        /* access modifiers changed from: private */
        public String Is;
        private boolean VH;
        /* access modifiers changed from: private */
        public String bTR;
        private LinkedList<Is> eV;
        private boolean nO;
        /* access modifiers changed from: private */
        public Is rJU;
        /* access modifiers changed from: private */
        public String vDE;

        public List<Is> eV() {
            return this.eV;
        }

        public JSONObject rJU() {
            return this.EM;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("UGNode{id='");
            sb.append(this.Is);
            sb.append("', name='");
            return C2371HISPj7KHQ7.OooO0oO(sb, this.vDE, "'}");
        }

        public JSONObject EM() {
            return this.Eq;
        }

        public String Eq() {
            return this.vDE;
        }

        public String vDE() {
            return this.bTR;
        }

        public String Is() {
            return this.Is;
        }

        public void vDE(boolean z) {
            this.nO = z;
        }

        public void Is(String str) {
            this.vDE = str;
        }

        public void vDE(Is is) {
            if (this.eV == null) {
                this.eV = new LinkedList<>();
            }
            this.eV.addLast(is);
        }

        public void Is(boolean z) {
            this.VH = z;
        }

        public void Is(Is is) {
            if (this.eV == null) {
                this.eV = new LinkedList<>();
            }
            this.eV.add(is);
        }

        public void Is(int i, Is is) {
            if (this.eV == null) {
                this.eV = new LinkedList<>();
            }
            this.eV.add(i, is);
        }
    }

    public bTR(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, (JSONObject) null);
    }

    private Is eV() {
        if (!EM()) {
            return Is(this.Is, (Is) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("flexDirection", "row");
            jSONObject.put("justifyContent", "flex_start");
            jSONObject.put("alignItems", "flex_start");
            jSONObject.put("clickable", false);
            jSONObject.put("width", "match_parent");
            jSONObject.put("height", "wrap_content");
            float f = this.Da;
            if (f > 0.0f) {
                jSONObject.put("width", (double) f);
            }
            float f2 = this.VH;
            if (f2 > 0.0f) {
                jSONObject.put("height", (double) f2);
            }
            String optString = this.EM.optString("xSize");
            if (!TextUtils.isEmpty(optString)) {
                JSONObject jSONObject2 = new JSONObject(optString);
                if (jSONObject2.optInt("width") > 0) {
                    jSONObject.put("width", jSONObject2.optInt("width"));
                }
                if (jSONObject2.optInt("height") > 0) {
                    jSONObject.put("height", jSONObject2.optInt("height"));
                }
            }
        } catch (JSONException unused) {
        }
        Is is = new Is();
        String unused2 = is.vDE = "View";
        String unused3 = is.Is = "virtualNode";
        JSONObject unused4 = is.Eq = jSONObject;
        Is unused5 = is.rJU = null;
        String unused6 = is.bTR = this.Eq;
        String unused7 = is.Da = this.eV;
        is.Is(Is(this.Is, is));
        return is;
    }

    public boolean EM() {
        return this.bTR;
    }

    public List<Is> Eq() {
        if (this.vDE == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = this.vDE.keys();
        while (keys.hasNext()) {
            Is Is2 = Is(this.vDE.optJSONObject(keys.next()), (Is) null);
            if (Is2 != null) {
                arrayList.add(Is2);
            }
        }
        return arrayList;
    }

    public Is Is() {
        return eV();
    }

    public String vDE() {
        return this.Eq;
    }

    public bTR(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject jSONObject4;
        if (jSONObject != null) {
            if (jSONObject.has("body")) {
                this.Is = jSONObject.optJSONObject("body");
            } else {
                this.Is = jSONObject.optJSONObject("main_template");
            }
            this.vDE = jSONObject.optJSONObject("sub_templates");
            if (jSONObject.has("meta")) {
                jSONObject4 = jSONObject.optJSONObject("meta");
            } else {
                jSONObject4 = jSONObject.optJSONObject("template_info");
            }
            if (jSONObject4 != null) {
                if (jSONObject.has("body")) {
                    this.bTR = true;
                    String optString = jSONObject4.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
                    this.Eq = optString;
                    if (TextUtils.isEmpty(optString)) {
                        this.Eq = "3.0";
                    }
                } else {
                    this.Eq = jSONObject4.optString("sdk_version");
                }
                if (jSONObject4.has("adType")) {
                    this.eV = jSONObject4.optString("adType");
                }
            } else if (jSONObject.has("body")) {
                this.Eq = "3.0";
                this.bTR = true;
            }
            this.EM = jSONObject2;
            this.rJU = jSONObject3;
        }
    }

    public static boolean EM(Is is) {
        return (is == null || is.Eq == null) ? false : true;
    }

    public void Is(float f, float f2) {
        this.Da = f;
        this.VH = f2;
    }

    public boolean vDE(Is is) {
        JSONObject EM2;
        if (is == null || (EM2 = is.EM()) == null) {
            return false;
        }
        return TextUtils.equals(EM2.optString("height"), "match_parent");
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0101  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.bytedance.adsdk.ugeno.core.bTR.Is Is(org.json.JSONObject r12, com.bytedance.adsdk.ugeno.core.bTR.Is r13) {
        /*
            r11 = this;
            r0 = 0
            if (r12 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.lang.String r1 = "type"
            boolean r2 = r12.has(r1)
            java.lang.String r3 = "name"
            if (r2 == 0) goto L_0x0013
            java.lang.String r2 = r12.optString(r1)
            goto L_0x0017
        L_0x0013:
            java.lang.String r2 = r12.optString(r3)
        L_0x0017:
            java.lang.String r4 = "id"
            java.lang.String r5 = r12.optString(r4)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.util.Iterator r7 = r12.keys()
        L_0x0026:
            boolean r8 = r7.hasNext()
            java.lang.String r9 = "children"
            if (r8 == 0) goto L_0x0042
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r9 = android.text.TextUtils.equals(r8, r9)
            if (r9 != 0) goto L_0x0026
            java.lang.Object r9 = r12.opt(r8)     // Catch:{ JSONException -> 0x0026 }
            r6.put(r8, r9)     // Catch:{ JSONException -> 0x0026 }
            goto L_0x0026
        L_0x0042:
            com.bytedance.adsdk.ugeno.core.bTR$Is r7 = new com.bytedance.adsdk.ugeno.core.bTR$Is
            r7.<init>()
            java.lang.String unused = r7.Is = r5
            boolean r5 = r11.bTR
            if (r5 == 0) goto L_0x006b
            java.lang.String r5 = "Video"
            boolean r5 = android.text.TextUtils.equals(r5, r2)
            if (r5 == 0) goto L_0x006b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            java.lang.String r8 = "V3"
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            java.lang.String unused = r7.vDE = r5
            goto L_0x006e
        L_0x006b:
            java.lang.String unused = r7.vDE = r2
        L_0x006e:
            org.json.JSONObject unused = r7.Eq = r6
            com.bytedance.adsdk.ugeno.core.bTR.Is unused = r7.rJU = r13
            java.lang.String r13 = r11.Eq
            java.lang.String unused = r7.bTR = r13
            java.lang.String r13 = r11.eV
            java.lang.String unused = r7.Da = r13
            java.lang.String r13 = "i18n"
            boolean r5 = r6.has(r13)
            if (r5 == 0) goto L_0x008d
            org.json.JSONObject r13 = r6.optJSONObject(r13)
            org.json.JSONObject unused = r7.EM = r13
        L_0x008d:
            java.lang.String r13 = "CustomComponent"
            boolean r13 = android.text.TextUtils.equals(r2, r13)
            if (r13 == 0) goto L_0x009c
            org.json.JSONObject r13 = r7.Eq
            r11.Is((org.json.JSONObject) r12, (org.json.JSONObject) r13)
        L_0x009c:
            org.json.JSONArray r13 = r12.optJSONArray(r9)
            if (r13 == 0) goto L_0x010b
            int r2 = r13.length()
            if (r2 > 0) goto L_0x00a9
            goto L_0x010b
        L_0x00a9:
            r2 = 0
            r5 = r2
        L_0x00ab:
            int r6 = r13.length()
            if (r2 >= r6) goto L_0x010b
            org.json.JSONObject r6 = r13.optJSONObject(r2)
            boolean r8 = r12.has(r1)
            if (r8 == 0) goto L_0x00c0
            java.lang.String r8 = r12.optString(r1)
            goto L_0x00c4
        L_0x00c0:
            java.lang.String r8 = r12.optString(r3)
        L_0x00c4:
            java.lang.String r9 = r6.optString(r4)
            org.json.JSONObject r10 = r11.EM
            java.lang.String r9 = com.bytedance.adsdk.ugeno.Eq.vDE.Is(r9, r10)
            java.lang.String r10 = "Template"
            boolean r8 = android.text.TextUtils.equals(r8, r10)
            if (r8 == 0) goto L_0x00e1
            org.json.JSONObject r6 = r11.vDE
            if (r6 == 0) goto L_0x00df
            org.json.JSONObject r6 = r6.optJSONObject(r9)
            goto L_0x00e1
        L_0x00df:
            r6 = r0
            goto L_0x00e5
        L_0x00e1:
            com.bytedance.adsdk.ugeno.core.bTR$Is r6 = r11.Is((org.json.JSONObject) r6, (com.bytedance.adsdk.ugeno.core.bTR.Is) r7)
        L_0x00e5:
            if (r6 == 0) goto L_0x00f5
            boolean r8 = r11.vDE(r6)
            r6.vDE((boolean) r8)
            boolean r8 = r11.Is(r6)
            r6.Is((boolean) r8)
        L_0x00f5:
            boolean r8 = r11.Eq(r6)
            if (r8 == 0) goto L_0x0101
            int r5 = r5 + 1
            r7.vDE((com.bytedance.adsdk.ugeno.core.bTR.Is) r6)
            goto L_0x0108
        L_0x0101:
            if (r6 == 0) goto L_0x0108
            int r8 = r2 - r5
            r7.Is((int) r8, (com.bytedance.adsdk.ugeno.core.bTR.Is) r6)
        L_0x0108:
            int r2 = r2 + 1
            goto L_0x00ab
        L_0x010b:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.core.bTR.Is(org.json.JSONObject, com.bytedance.adsdk.ugeno.core.bTR$Is):com.bytedance.adsdk.ugeno.core.bTR$Is");
    }

    public boolean Eq(Is is) {
        JSONObject EM2;
        if (is == null || (EM2 = is.EM()) == null) {
            return false;
        }
        return TextUtils.equals(EM2.optString(d9.h.L), Constants.PATH_TYPE_ABSOLUTE);
    }

    public boolean Is(Is is) {
        JSONObject EM2;
        if (is == null || (EM2 = is.EM()) == null) {
            return false;
        }
        return TextUtils.equals(EM2.optString("width"), "match_parent");
    }

    private void Is(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.rJU != null && jSONObject2 != null) {
            try {
                String optString = this.rJU.optString(jSONObject2.optString("targetId"));
                if (!TextUtils.isEmpty(optString)) {
                    JSONObject jSONObject3 = new JSONObject(optString);
                    JSONObject optJSONObject = jSONObject2.optJSONObject("targetProps");
                    if (optJSONObject != null) {
                        Iterator<String> keys = optJSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            Object opt = optJSONObject.opt(next);
                            if (!TextUtils.equals(next, "events") || !jSONObject3.has("events")) {
                                jSONObject3.put(next, opt);
                            } else if (opt instanceof JSONArray) {
                                vDE.Is(jSONObject3.optJSONArray("events"), (JSONArray) opt);
                            }
                        }
                        JSONArray optJSONArray = jSONObject.optJSONArray("children");
                        if (optJSONArray == null) {
                            optJSONArray = new JSONArray();
                        }
                        optJSONArray.put(jSONObject3);
                        if (!jSONObject.has("children")) {
                            jSONObject.put("children", optJSONArray);
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
    }
}
