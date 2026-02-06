package com.bytedance.sdk.openadsdk.EM;

import org.json.JSONObject;

public class bTR {
    private long EM;
    private long Eq;
    private long Is;
    private long eV;
    private long vDE;

    public void EM(long j) {
        if (this.EM <= 0) {
            this.EM = j;
        }
    }

    public void Eq(long j) {
        if (this.Eq <= 0) {
            this.Eq = j;
        }
    }

    public void Is(long j) {
        if (this.Is <= 0) {
            this.Is = j;
        }
    }

    public void eV(long j) {
        if (this.eV <= 0) {
            this.eV = j;
        }
    }

    public void vDE(long j) {
        if (this.vDE <= 0) {
            this.vDE = j;
        }
    }

    public boolean Is() {
        return this.Is > 0;
    }

    public JSONObject vDE() {
        return Is((JSONObject) null);
    }

    public void Is(long j, float f) {
        if (f > 0.0f) {
            Is(j);
        }
        double d = (double) f;
        if (d >= 0.25d) {
            Is(j);
            vDE(j);
        }
        if (d >= 0.5d) {
            Is(j);
            vDE(j);
            Eq(j);
        }
        if (d >= 0.75d) {
            Is(j);
            vDE(j);
            Eq(j);
            EM(j);
        }
        if (f >= 1.0f) {
            Is(j);
            vDE(j);
            Eq(j);
            EM(j);
            eV(j);
        }
    }

    public JSONObject Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        long j = this.Is;
        if (j > 0) {
            jSONObject.put("show_start", j);
            long j2 = this.vDE;
            if (j2 > 0) {
                jSONObject.put("show_firstQuartile", j2);
                long j3 = this.Eq;
                if (j3 > 0) {
                    jSONObject.put("show_mid", j3);
                    long j4 = this.EM;
                    if (j4 > 0) {
                        jSONObject.put("show_thirdQuartile", j4);
                        long j5 = this.eV;
                        if (j5 > 0) {
                            jSONObject.put("show_full", j5);
                        }
                    }
                }
            }
        }
        return jSONObject;
    }
}
