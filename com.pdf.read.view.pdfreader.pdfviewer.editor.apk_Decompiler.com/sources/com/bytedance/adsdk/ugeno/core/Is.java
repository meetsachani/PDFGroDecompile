package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.bytedance.adsdk.ugeno.Eq.vDE;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    private long EM;
    private List<C0038Is> Eq;
    private String Is;
    private long eV;
    private String rJU;
    private float vDE;

    /* renamed from: com.bytedance.adsdk.ugeno.core.Is$Is  reason: collision with other inner class name */
    public static class C0038Is {
        private float[] Da;
        private long EM;
        private String Eq;
        private long Is;
        private String VH;
        private float bTR;
        private String eV;
        private String nO;
        private float rJU;
        private float vDE;

        public float[] Da() {
            return this.Da;
        }

        public long EM() {
            return this.EM;
        }

        public String Eq() {
            return this.Eq;
        }

        public long Is() {
            return this.Is;
        }

        public String VH() {
            return this.VH;
        }

        public float bTR() {
            return this.bTR;
        }

        public String eV() {
            return this.eV;
        }

        public String nO() {
            return this.nO;
        }

        public float rJU() {
            return this.rJU;
        }

        public float vDE() {
            return this.vDE;
        }

        public void EM(String str) {
            this.VH = str;
        }

        public void Eq(float f) {
            this.bTR = f;
        }

        public void Is(long j) {
            this.Is = j;
        }

        public void vDE(long j) {
            this.EM = j;
        }

        public void Eq(String str) {
            this.nO = str;
        }

        public void Is(float f) {
            this.vDE = f;
        }

        public void vDE(String str) {
            this.eV = str;
        }

        public void Is(String str) {
            this.Eq = str;
        }

        public void vDE(float f) {
            this.rJU = f;
        }

        public void Is(float[] fArr) {
            this.Da = fArr;
        }

        public static C0038Is Is(JSONObject jSONObject, Eq eq) {
            Context context = null;
            if (jSONObject == null) {
                return null;
            }
            C0038Is is = new C0038Is();
            is.Is(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
            String optString = jSONObject.optString("loop");
            if (TextUtils.equals("infinite", optString)) {
                is.Is(-1.0f);
            } else {
                try {
                    is.Is(Float.parseFloat(optString));
                } catch (NumberFormatException unused) {
                    is.Is(0.0f);
                }
            }
            is.Is(jSONObject.optString("loopMode"));
            is.vDE(jSONObject.optString("type"));
            if (TextUtils.equals(is.eV(), "ripple")) {
                is.Eq(jSONObject.optString("rippleColor"));
            }
            View PLq = eq.PLq();
            if (PLq != null) {
                context = PLq.getContext();
            }
            if (TextUtils.equals(is.eV(), TtmlNode.ATTR_TTS_BACKGROUND_COLOR)) {
                String Is2 = vDE.Is(jSONObject.optString("valueTo"), eq.eAq());
                int Is3 = com.bytedance.adsdk.ugeno.bTR.Is.Is(jSONObject.optString("valueFrom"));
                int Is4 = com.bytedance.adsdk.ugeno.bTR.Is.Is(Is2);
                is.vDE((float) Is3);
                is.Eq((float) Is4);
            } else if ((TextUtils.equals(is.eV(), "translateX") || TextUtils.equals(is.eV(), "translateY")) && context != null) {
                try {
                    float Is5 = Da.Is(context, (float) jSONObject.optDouble("valueFrom"));
                    float Is6 = Da.Is(context, (float) jSONObject.optDouble("valueTo"));
                    is.vDE(Is5);
                    is.Eq(Is6);
                } catch (Exception unused2) {
                    Log.e("animation", "animation ");
                }
            } else {
                is.vDE((float) jSONObject.optDouble("valueFrom"));
                is.Eq((float) jSONObject.optDouble("valueTo"));
            }
            is.EM(jSONObject.optString("interpolator"));
            String Is7 = vDE.Is(jSONObject.optString("startDelay"), eq.eAq());
            Log.d("TAG", "createAnimationModel: ");
            is.vDE(com.bytedance.adsdk.ugeno.bTR.Eq.Is(Is7, 0));
            JSONArray optJSONArray = jSONObject.optJSONArray("values");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                float[] fArr = new float[optJSONArray.length()];
                int i = 0;
                if ((TextUtils.equals(is.eV(), "translateX") || TextUtils.equals(is.eV(), "translateY")) && context != null) {
                    while (i < optJSONArray.length()) {
                        fArr[i] = Da.Is(context, (float) Is.Is((Object) optJSONArray.optString(i), eq.eAq()));
                        i++;
                    }
                } else {
                    while (i < optJSONArray.length()) {
                        fArr[i] = (float) Is.Is((Object) optJSONArray.optString(i), eq.eAq());
                        i++;
                    }
                }
                is.Is(fArr);
            }
            return is;
        }
    }

    public long EM() {
        return this.EM;
    }

    public List<C0038Is> Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public long eV() {
        return this.eV;
    }

    public String rJU() {
        return this.rJU;
    }

    public float vDE() {
        return this.vDE;
    }

    public void Is(String str) {
        this.Is = str;
    }

    public void vDE(long j) {
        this.eV = j;
    }

    public void Is(float f) {
        this.vDE = f;
    }

    public void vDE(String str) {
        this.rJU = str;
    }

    public void Is(List<C0038Is> list) {
        this.Eq = list;
    }

    public void Is(long j) {
        this.EM = j;
    }

    public static Is Is(String str, Eq eq) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Is(new JSONObject(str), eq);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static Is Is(JSONObject jSONObject, Eq eq) {
        return Is(jSONObject, (JSONObject) null, eq);
    }

    public static Is Is(JSONObject jSONObject, JSONObject jSONObject2, Eq eq) {
        if (jSONObject == null) {
            return null;
        }
        Is is = new Is();
        is.Is(jSONObject.optString("ordering"));
        String optString = jSONObject.optString("loop");
        if (TextUtils.equals("infinite", optString)) {
            is.Is(-1.0f);
        } else {
            try {
                is.Is(Float.parseFloat(optString));
            } catch (NumberFormatException unused) {
                is.Is(0.0f);
            }
        }
        is.Is(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION, 0));
        is.vDE(com.bytedance.adsdk.ugeno.bTR.Eq.Is(vDE.Is(jSONObject.optString("startDelay"), eq.eAq()), 0));
        is.vDE(jSONObject.optString("loopMode"));
        JSONArray optJSONArray = jSONObject.optJSONArray("animators");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (jSONObject2 != null) {
                    com.bytedance.adsdk.ugeno.bTR.vDE.Is(jSONObject2, optJSONObject);
                }
                arrayList.add(C0038Is.Is(optJSONObject, eq));
            }
            is.Is((List<C0038Is>) arrayList);
        }
        return is;
    }

    public static double Is(Object obj, JSONObject jSONObject) {
        if (obj instanceof String) {
            return com.bytedance.adsdk.ugeno.bTR.Eq.Is(vDE.Is((String) obj, jSONObject), 0.0d);
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Long) {
            return ((Double) obj).doubleValue();
        }
        if (obj instanceof Integer) {
            return ((Double) obj).doubleValue();
        }
        return 0.0d;
    }
}
