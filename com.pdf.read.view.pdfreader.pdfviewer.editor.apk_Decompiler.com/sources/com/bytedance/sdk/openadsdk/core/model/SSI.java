package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ySz;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import org.json.JSONException;
import org.json.JSONObject;

public class SSI {
    private int Bm = 20;
    private int Da;
    private int EM;
    private boolean Eq;
    private int Is;
    private int PLq = 5;
    private int VH;
    private String YWK = "Next ad in %1$ds";
    private int bTR;
    private int eAq = 5;
    private String eV;
    private boolean nO;
    private String rJU;
    private String sWS = "Next Ad";
    private String uQ = "Play Now";
    private int vDE;
    private int vZ = 10;

    public SSI(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.Eq = jSONObject.optBoolean("is_playable");
            boolean z = false;
            this.EM = jSONObject.optInt("playable_type", 0);
            this.eV = jSONObject.optString("playable_style");
            JSONObject optJSONObject = jSONObject.optJSONObject("playable");
            if (optJSONObject != null) {
                this.rJU = optJSONObject.optString("playable_url", "");
                this.bTR = optJSONObject.optInt("playable_orientation", 0);
                this.vDE = optJSONObject.optInt("new_style", 0);
                this.Is = optJSONObject.optInt("close_2_app", 0);
                int vDE2 = vDE(this.EM);
                this.Da = optJSONObject.optInt("playable_webview_timeout", vDE2);
                this.VH = optJSONObject.optInt("playable_js_timeout", vDE2);
                this.nO = optJSONObject.optInt("playable_backup_enable", 0) == 1 ? true : z;
                this.PLq = optJSONObject.optInt("wait_tips_time", 5);
                this.eAq = optJSONObject.optInt("auto_to_next_time", 5);
                this.vZ = optJSONObject.optInt("next_ad_tips_show_time", 10);
                this.Bm = optJSONObject.optInt("max_show_time", 20);
                this.YWK = optJSONObject.optString("next_ad_in_xs");
                this.sWS = optJSONObject.optString("next_ad_text");
                this.uQ = optJSONObject.optString("play_now_text");
            }
        }
    }

    public static boolean Bm(feP fep) {
        return true;
    }

    public static boolean Da(feP fep) {
        SSI Dr = fep.Dr();
        if (Dr == null || fep.QnE() || !Dr.Eq || Dr.vDE != 1) {
            return false;
        }
        return true;
    }

    public static String DaZ(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return null;
        }
        return vW.bTR();
    }

    public static long Dv(feP fep) {
        return Math.max(ySz(fep), feP(fep));
    }

    public static boolean HO(feP fep) {
        SSI vW = vW(fep);
        return vW != null && vW.nO();
    }

    public static boolean ID(feP fep) {
        return bTR(fep) && by(fep) == 0;
    }

    public static int Is(int i) {
        return i + 10;
    }

    public static String PLq(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return null;
        }
        return vW.eV;
    }

    public static String SSI(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return null;
        }
        return vW.rJU();
    }

    public static boolean VH(feP fep) {
        SSI Dr = fep.Dr();
        if (Dr != null && Dr.Eq && Dr.vDE == 1) {
            return true;
        }
        return false;
    }

    public static String Xfp(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return null;
        }
        return vW.eV();
    }

    public static int YWK(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return 0;
        }
        return vW.bTR;
    }

    public static int aW(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return 0;
        }
        return vW.EM();
    }

    private static int by(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return 0;
        }
        return vW.EM;
    }

    public static String eAq(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return null;
        }
        return vW.rJU;
    }

    public static long feP(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return 5;
        }
        return (long) vW.VH();
    }

    public static int hi(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return 0;
        }
        return vW.vDE();
    }

    public static int iEF(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return 0;
        }
        return vW.Is();
    }

    public static boolean nO(feP fep) {
        SSI Dr = fep.Dr();
        if (Dr == null || !fep.QnE() || !Dr.Eq || Dr.vDE != 1) {
            return false;
        }
        return true;
    }

    public static boolean sWS(feP fep) {
        Wja3o2vx62 Zs = fep.Zs();
        return Zs != null && Zs.OooOoo0() == 1;
    }

    public static boolean uQ(feP fep) {
        return bTR(fep) && by(fep) == 1;
    }

    private static int vDE(int i) {
        return i == 1 ? 10 : 5;
    }

    private static SSI vW(feP fep) {
        if (fep == null) {
            return null;
        }
        return fep.Dr();
    }

    public static String vZ(feP fep) {
        if (fep == null) {
            return null;
        }
        SSI Dr = fep.Dr();
        if (Dr != null && Dr.Eq) {
            String str = Dr.rJU;
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        if (fep.SFV() == 20) {
            return fep.iM();
        }
        if (fep.Zs() != null) {
            return fep.Zs().OooOOO0();
        }
        return null;
    }

    public static long ySz(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return 5;
        }
        return (long) vW.Da();
    }

    public static int zN(feP fep) {
        SSI vW = vW(fep);
        if (vW == null) {
            return 0;
        }
        return vW.Eq();
    }

    public int EM() {
        return this.Bm;
    }

    public int Eq() {
        return this.vZ;
    }

    public String bTR() {
        return this.uQ;
    }

    public String eV() {
        return this.sWS;
    }

    public String rJU() {
        return this.YWK;
    }

    public static boolean EM(feP fep) {
        return Eq(fep) && !VH(fep);
    }

    public static boolean Eq(feP fep) {
        return vDE(fep) && by(fep) == 1;
    }

    public static boolean bTR(feP fep) {
        SSI vW = vW(fep);
        if (vW == null || fep.QnE() || !vW.Eq || TextUtils.isEmpty(vZ(fep))) {
            return false;
        }
        return true;
    }

    public static boolean eV(feP fep) {
        SSI vW = vW(fep);
        if (vW == null || !fep.QnE() || !vW.Eq || TextUtils.isEmpty(vZ(fep))) {
            return false;
        }
        return true;
    }

    public static boolean rJU(feP fep) {
        return eV(fep) && by(fep) == 1;
    }

    public int Is() {
        return this.PLq;
    }

    public int vDE() {
        return this.eAq;
    }

    public static int Is(feP fep) {
        int i;
        SSI Dr = fep.Dr();
        if (Dr != null && (i = Dr.Is) >= 0 && i <= 100) {
            return i;
        }
        return 0;
    }

    public static boolean vDE(feP fep) {
        SSI vW = vW(fep);
        if (vW != null && vW.Eq && !TextUtils.isEmpty(vZ(fep))) {
            return true;
        }
        return false;
    }

    public int VH() {
        return this.VH;
    }

    public int Da() {
        return this.Da;
    }

    public boolean nO() {
        return this.nO;
    }

    public void Is(JSONObject jSONObject) {
        try {
            jSONObject.put("is_playable", this.Eq);
        } catch (JSONException e) {
            ySz.Eq("PlayableModel", e.getMessage());
        }
        if (!TextUtils.isEmpty(this.rJU)) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("playable_url", this.rJU);
                jSONObject2.put("playable_orientation", this.bTR);
                jSONObject2.put("new_style", this.vDE);
                jSONObject2.put("close_2_app", this.Is);
                jSONObject2.put("playable_webview_timeout", this.Da);
                jSONObject2.put("playable_js_timeout", this.VH);
                jSONObject2.put("playable_backup_enable", this.nO ? 1 : 0);
                jSONObject2.put("wait_tips_time", this.PLq);
                jSONObject2.put("auto_to_next_time", this.eAq);
                jSONObject2.put("next_ad_tips_show_time", this.vZ);
                jSONObject2.put("max_show_time", this.Bm);
                jSONObject2.put("next_ad_in_xs", this.YWK);
                jSONObject2.put("play_now_text", this.uQ);
                jSONObject2.put("next_ad_text", this.sWS);
                jSONObject.put("playable", jSONObject2);
            } catch (Exception e2) {
                ySz.Eq("PlayableModel", e2.getMessage());
            }
        }
        try {
            jSONObject.put("playable_type", this.EM);
        } catch (JSONException e3) {
            ySz.Eq("PlayableModel", e3.getMessage());
        }
        try {
            jSONObject.put("playable_style", this.eV);
        } catch (JSONException e4) {
            ySz.Eq("PlayableModel", e4.getMessage());
        }
    }
}
