package com.bytedance.adsdk.Is;

import com.bytedance.adsdk.ugeno.Eq.Is;
import org.json.JSONObject;

public class Eq implements com.bytedance.adsdk.ugeno.Eq.Is {

    public static class Is implements Is.C0034Is {
        private com.bytedance.adsdk.Is.vDE.Is Is;
        private String vDE;

        private Is(String str) {
            this.vDE = str;
            this.Is = com.bytedance.adsdk.Is.vDE.Is.Is(str);
        }

        public static Is Is(String str) {
            return new Is(str);
        }

        public Object Is(JSONObject jSONObject) {
            com.bytedance.adsdk.Is.vDE.Is is = this.Is;
            if (is == null) {
                return this.vDE;
            }
            Object Is2 = is.Is(jSONObject);
            if (Is2 instanceof String) {
                return Is2;
            }
            if (Is2 instanceof com.bytedance.adsdk.Is.vDE.Is.Is) {
                return String.valueOf(PLq.Is((com.bytedance.adsdk.Is.vDE.Is.Is) Is2));
            }
            return String.valueOf(Is2);
        }
    }

    public Is.C0034Is Is(String str) {
        return Is.Is(str);
    }
}
