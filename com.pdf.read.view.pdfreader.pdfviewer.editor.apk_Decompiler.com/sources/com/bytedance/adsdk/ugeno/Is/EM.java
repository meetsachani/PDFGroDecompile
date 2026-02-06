package com.bytedance.adsdk.ugeno.Is;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Is.Eq;
import com.bytedance.adsdk.ugeno.bTR.vDE;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EM {
    public static float[] Eq(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray Is = vDE.Is(str, (JSONArray) null);
        if (Is != null && Is.length() == 2) {
            fArr[0] = (float) Is.optDouble(0);
            fArr[1] = (float) Is.optDouble(1);
        }
        return fArr;
    }

    public static int Is(int i) {
        if (i < 0) {
            return -1;
        }
        if (i == 0) {
            return Integer.MIN_VALUE;
        }
        return i - 1;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.view.animation.Interpolator vDE(java.lang.String r3) {
        /*
            int r0 = r3.hashCode()
            r1 = 2
            r2 = 1
            switch(r0) {
                case -1965072618: goto L_0x0028;
                case -1102672091: goto L_0x001e;
                case -787702915: goto L_0x0014;
                case 1065009829: goto L_0x000a;
                default: goto L_0x0009;
            }
        L_0x0009:
            goto L_0x0032
        L_0x000a:
            java.lang.String r0 = "ease_in_out"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0032
            r3 = r2
            goto L_0x0033
        L_0x0014:
            java.lang.String r0 = "ease_out"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0032
            r3 = r1
            goto L_0x0033
        L_0x001e:
            java.lang.String r0 = "linear"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0032
            r3 = 3
            goto L_0x0033
        L_0x0028:
            java.lang.String r0 = "ease_in"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L_0x0032
            r3 = 0
            goto L_0x0033
        L_0x0032:
            r3 = -1
        L_0x0033:
            if (r3 == 0) goto L_0x004b
            if (r3 == r2) goto L_0x0045
            if (r3 == r1) goto L_0x003f
            android.view.animation.LinearInterpolator r3 = new android.view.animation.LinearInterpolator
            r3.<init>()
            return r3
        L_0x003f:
            android.view.animation.DecelerateInterpolator r3 = new android.view.animation.DecelerateInterpolator
            r3.<init>()
            return r3
        L_0x0045:
            android.view.animation.AccelerateDecelerateInterpolator r3 = new android.view.animation.AccelerateDecelerateInterpolator
            r3.<init>()
            return r3
        L_0x004b:
            android.view.animation.AccelerateInterpolator r3 = new android.view.animation.AccelerateInterpolator
            r3.<init>()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Is.EM.vDE(java.lang.String):android.view.animation.Interpolator");
    }

    public static List<Eq> Is(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return null;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(Is(optJSONObject, jSONObject));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static Eq.Is vDE(String str, JSONObject jSONObject) {
        JSONArray Is;
        if (TextUtils.isEmpty(str) || (Is = vDE.Is(str, (JSONArray) null)) == null || Is.length() != 2) {
            return null;
        }
        Eq.Is is = new Eq.Is();
        is.Is = com.bytedance.adsdk.ugeno.Eq.vDE.Is(Is.optString(0), jSONObject);
        is.vDE = com.bytedance.adsdk.ugeno.Eq.vDE.Is(Is.optString(1), jSONObject);
        return is;
    }

    public static Eq Is(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        Eq eq = new Eq();
        eq.vDE(com.bytedance.adsdk.ugeno.bTR.Eq.Is(com.bytedance.adsdk.ugeno.Eq.vDE.Is(jSONObject.optString("delay"), jSONObject2), 0));
        eq.Eq(com.bytedance.adsdk.ugeno.Eq.vDE.Is(jSONObject.optString("name"), jSONObject2));
        eq.vDE(com.bytedance.adsdk.ugeno.bTR.Eq.Is(com.bytedance.adsdk.ugeno.Eq.vDE.Is(jSONObject.optString("playState"), jSONObject2), 1));
        eq.Is(Math.max(com.bytedance.adsdk.ugeno.bTR.Eq.Is(com.bytedance.adsdk.ugeno.Eq.vDE.Is(jSONObject.optString(IronSourceConstants.EVENTS_DURATION), jSONObject2), 0), 0));
        eq.Is(com.bytedance.adsdk.ugeno.bTR.Eq.Is(com.bytedance.adsdk.ugeno.Eq.vDE.Is(jSONObject.optString("playCount"), jSONObject2), 1));
        eq.Is(com.bytedance.adsdk.ugeno.Eq.vDE.Is(jSONObject.optString("playDirection"), jSONObject2));
        eq.Is(vDE(jSONObject.optString("transformOrigin"), jSONObject2));
        eq.vDE(com.bytedance.adsdk.ugeno.Eq.vDE.Is(jSONObject.optString("timingFunction", "linear"), jSONObject2));
        eq.Is(jSONObject.optJSONObject("effect"));
        eq.Is(Is(jSONObject.optJSONArray("keyframes"), jSONObject2));
        return eq;
    }

    public static Map<String, TreeMap<Float, String>> Is(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                float optDouble = (float) optJSONObject.optDouble("offset");
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    TreeMap treeMap = (TreeMap) hashMap.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (!hashMap.containsKey(next) || treeMap == null) {
                            TreeMap treeMap2 = new TreeMap();
                            treeMap2.put(Float.valueOf(optDouble), com.bytedance.adsdk.ugeno.Eq.vDE.Is(optJSONObject.optString(next), jSONObject));
                            hashMap.put(next, treeMap2);
                        } else {
                            treeMap.put(Float.valueOf(optDouble), com.bytedance.adsdk.ugeno.Eq.vDE.Is(optJSONObject.optString(next), jSONObject));
                        }
                    }
                }
            }
        }
        return hashMap;
    }

    public static int Is(String str) {
        int hashCode = str.hashCode();
        if (hashCode == -1408024454) {
            return str.equals("alternate") ? 2 : 1;
        }
        if (hashCode != -1039745817) {
            return 1;
        }
        str.equals("normal");
        return 1;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0035, code lost:
        if (r6.equals(com.facebook.appevents.internal.ViewHierarchyConstants.DIMENSION_TOP_KEY) == false) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int Is(java.lang.String r6, int r7) {
        /*
            r0 = 1
            r1 = 0
            r2 = 2
            int r3 = r7 / 2
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L_0x000c
            return r3
        L_0x000c:
            r6.getClass()
            r4 = -1
            int r5 = r6.hashCode()
            switch(r5) {
                case -1383228885: goto L_0x0043;
                case -1364013995: goto L_0x0038;
                case 115029: goto L_0x002f;
                case 3317767: goto L_0x0024;
                case 108511772: goto L_0x0019;
                default: goto L_0x0017;
            }
        L_0x0017:
            r2 = r4
            goto L_0x004d
        L_0x0019:
            java.lang.String r2 = "right"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L_0x0022
            goto L_0x0017
        L_0x0022:
            r2 = 4
            goto L_0x004d
        L_0x0024:
            java.lang.String r2 = "left"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L_0x002d
            goto L_0x0017
        L_0x002d:
            r2 = 3
            goto L_0x004d
        L_0x002f:
            java.lang.String r5 = "top"
            boolean r5 = r6.equals(r5)
            if (r5 != 0) goto L_0x004d
            goto L_0x0017
        L_0x0038:
            java.lang.String r2 = "center"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L_0x0041
            goto L_0x0017
        L_0x0041:
            r2 = r0
            goto L_0x004d
        L_0x0043:
            java.lang.String r2 = "bottom"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L_0x004c
            goto L_0x0017
        L_0x004c:
            r2 = r1
        L_0x004d:
            switch(r2) {
                case 0: goto L_0x0075;
                case 1: goto L_0x0074;
                case 2: goto L_0x0073;
                case 3: goto L_0x0073;
                case 4: goto L_0x0075;
                default: goto L_0x0050;
            }
        L_0x0050:
            java.lang.String r2 = "%"
            boolean r2 = r6.endsWith(r2)
            if (r2 == 0) goto L_0x006d
            int r2 = r6.length()     // Catch:{ NumberFormatException -> 0x006c }
            int r2 = r2 - r0
            java.lang.String r6 = r6.substring(r1, r2)     // Catch:{ NumberFormatException -> 0x006c }
            float r6 = java.lang.Float.parseFloat(r6)     // Catch:{ NumberFormatException -> 0x006c }
            float r7 = (float) r7
            float r7 = r7 * r6
            r6 = 1120403456(0x42c80000, float:100.0)
            float r7 = r7 / r6
            int r6 = (int) r7
            return r6
        L_0x006c:
            return r3
        L_0x006d:
            int r6 = java.lang.Integer.parseInt(r6)     // Catch:{ NumberFormatException -> 0x0072 }
            return r6
        L_0x0072:
            return r3
        L_0x0073:
            return r1
        L_0x0074:
            return r3
        L_0x0075:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.Is.EM.Is(java.lang.String, int):int");
    }
}
