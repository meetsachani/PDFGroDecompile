package com.bytedance.adsdk.ugeno.EM;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0OooOO.C8027R7N8DF4OVS;
import org.json.JSONArray;
import org.json.JSONObject;

public class rJU {
    private Is Is;
    private List<Is> vDE;

    public static class Is {
        private String EM;
        private String Eq = "global";
        private String Is;
        private Map<String, String> eV;
        private Map<String, Object> rJU;
        private String vDE;

        public String EM() {
            return this.Is;
        }

        public Map<String, String> Eq() {
            return this.eV;
        }

        public String Is() {
            return this.Eq;
        }

        public String eV() {
            return this.vDE;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Action{scheme='");
            sb.append(this.Eq);
            sb.append("', name='");
            sb.append(this.EM);
            sb.append("', params=");
            sb.append(this.eV);
            sb.append(", host='");
            sb.append(this.vDE);
            sb.append("', origin='");
            sb.append(this.Is);
            sb.append("', extra=");
            return C3038OoooO.OooO0oO(sb, this.rJU, '}');
        }

        public String vDE() {
            return this.EM;
        }

        public void EM(String str) {
            this.vDE = str;
        }

        public void Eq(String str) {
            this.Is = str;
        }

        public void Is(String str) {
            this.Eq = str;
        }

        public void vDE(String str) {
            this.EM = str;
        }

        public void Is(Map<String, String> map) {
            this.eV = map;
        }

        public void vDE(Map<String, Object> map) {
            this.rJU = map;
        }
    }

    public Is Is() {
        return this.Is;
    }

    public List<Is> vDE() {
        return this.vDE;
    }

    public static rJU Is(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        rJU rju = new rJU();
        String optString = jSONObject.optString(C8027R7N8DF4OVS.o0000OoO);
        JSONArray optJSONArray = jSONObject.optJSONArray("handlers");
        rju.Is = eAq.Is(optString, jSONObject2);
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < optJSONArray.length(); i++) {
            Is Is2 = eAq.Is(optJSONArray.optString(i), jSONObject2);
            if (Is2 != null) {
                arrayList.add(Is2);
            }
        }
        rju.vDE = arrayList;
        return rju;
    }
}
