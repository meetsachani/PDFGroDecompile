package com.bytedance.adsdk.Is.vDE;

import com.bytedance.adsdk.Is.vDE.Eq.Is.Da;
import com.bytedance.adsdk.Is.vDE.Eq.Is.EM;
import com.bytedance.adsdk.Is.vDE.Eq.Is.Eq;
import com.bytedance.adsdk.Is.vDE.Eq.Is.VH;
import com.bytedance.adsdk.Is.vDE.Eq.Is.bTR;
import com.bytedance.adsdk.Is.vDE.Eq.Is.eV;
import com.bytedance.adsdk.Is.vDE.Eq.Is.nO;
import com.bytedance.adsdk.Is.vDE.Eq.Is.rJU;
import com.bytedance.adsdk.Is.vDE.Eq.Is.vDE;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class Is {
    private static final com.bytedance.adsdk.Is.vDE.Eq.Is Is;
    private Deque<com.bytedance.adsdk.Is.vDE.vDE.Is> EM = new LinkedList();
    private com.bytedance.adsdk.Is.vDE.vDE.Is Eq;
    private String eV;
    private final com.bytedance.adsdk.Is.vDE.Eq.Is vDE;

    static {
        int i = 8;
        rJU[] rjuArr = {new nO(), new EM(), new VH(), new vDE(), new eV(), new com.bytedance.adsdk.Is.vDE.Eq.Is.Is(), new bTR(), new Eq(), new Da()};
        final com.bytedance.adsdk.Is.vDE.Eq.Is r1 = new com.bytedance.adsdk.Is.vDE.Eq.Is() {
            public int Is(String str, int i, Deque<com.bytedance.adsdk.Is.vDE.vDE.Is> deque) {
                return i;
            }
        };
        while (i >= 0) {
            final rJU rju = rjuArr[i];
            i--;
            r1 = new com.bytedance.adsdk.Is.vDE.Eq.Is() {
                public int Is(String str, int i, Deque<com.bytedance.adsdk.Is.vDE.vDE.Is> deque) {
                    return rJU.this.Is(str, i, deque, r1);
                }
            };
        }
        Is = r1;
    }

    private Is(String str, com.bytedance.adsdk.Is.vDE.Eq.Is is) {
        this.vDE = is;
        this.eV = str;
        try {
            Is();
        } catch (Exception e) {
            throw new com.bytedance.adsdk.Is.Is.vDE(str, e);
        }
    }

    public static Is Is(String str) {
        return new Is(str, Is);
    }

    private void Is() {
        int length = this.eV.length();
        int i = 0;
        while (i < length) {
            int Is2 = this.vDE.Is(this.eV, i, this.EM);
            if (Is2 != i) {
                i = Is2;
            } else {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.eV.substring(0, i));
            }
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.Is.vDE.vDE.Is pollFirst = this.EM.pollFirst();
            if (pollFirst != null) {
                arrayList.add(0, pollFirst);
            } else {
                this.Eq = com.bytedance.adsdk.Is.vDE.eV.vDE.Is((List<com.bytedance.adsdk.Is.vDE.vDE.Is>) arrayList, this.eV, i);
                this.EM = null;
                return;
            }
        }
    }

    public <T> T Is(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("default_key", jSONObject);
        return Is((Map<String, JSONObject>) hashMap);
    }

    public <T> T Is(Map<String, JSONObject> map) {
        return this.Eq.Is(map);
    }
}
