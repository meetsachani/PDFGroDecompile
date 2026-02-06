package com.bytedance.sdk.openadsdk.core.settings;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class vDE {
    public int Bm;
    public int Da;
    public int DaZ;
    public int Dv;
    public int EM;
    public int Eq;
    public int HO;
    public int ID;
    public String Is;
    public int JB;
    public int PLq;
    public int SSI;
    public int Tf;
    public int VH;
    public int Xfp;
    public int YWK;
    public boolean aW;
    public int bTR;
    public boolean by;
    public int eAq;
    public int eV;
    public boolean feP;
    public int hi;
    public List<String> iEF;
    public JSONObject jT;
    public int nO;
    public int rJU;
    public int sWS;
    public int uQ;
    public int vDE;
    public boolean vW;
    public int vZ;
    public int ySz;
    public int zN;

    public vDE(JSONObject jSONObject) {
        this.vDE = 1;
        this.Eq = 1;
        this.EM = 2;
        this.eV = 1;
        this.rJU = 100;
        this.bTR = 0;
        this.Da = 2;
        this.VH = 1;
        this.nO = 3;
        this.PLq = 30;
        this.eAq = 30;
        this.vZ = 1;
        this.Bm = 1;
        this.sWS = 2;
        this.YWK = 1500;
        this.uQ = 2;
        this.ID = 3500;
        this.Dv = 0;
        this.ySz = 5;
        this.feP = false;
        this.HO = 0;
        this.Xfp = 2;
        this.DaZ = -1;
        this.SSI = 0;
        this.hi = 0;
        this.zN = 5;
        this.aW = true;
        this.vW = false;
        this.by = false;
        this.Tf = 0;
        this.JB = -1;
        new JSONObject();
        this.jT = jSONObject;
        if (jSONObject != null) {
            this.Is = jSONObject.optString("code_id");
            this.vDE = jSONObject.optInt("auto_play", 1);
            this.JB = jSONObject.optInt("endcard_close_time", -1);
            this.Eq = jSONObject.optInt("voice_control", 1);
            this.EM = jSONObject.optInt("rv_preload", 2);
            this.eV = jSONObject.optInt("nv_preload", 1);
            this.rJU = Math.min(100, Math.max(0, jSONObject.optInt("proportion_watching", 100)));
            this.bTR = jSONObject.optInt("skip_time_displayed", 0);
            this.Da = jSONObject.optInt("video_skip_result", 2);
            this.VH = jSONObject.optInt("reg_creative_control", 1);
            this.nO = jSONObject.optInt("play_bar_show_time", 3);
            int optInt = jSONObject.optInt("rv_skip_time", 30);
            this.PLq = optInt;
            if (optInt < 0) {
                this.PLq = 30;
            }
            this.vZ = jSONObject.optInt("voice_control", 2);
            this.Bm = jSONObject.optInt("if_show_win", 1);
            this.sWS = jSONObject.optInt("sp_preload", 2);
            this.YWK = jSONObject.optInt("stop_time", 1500);
            this.uQ = jSONObject.optInt("native_playable_delay", 2);
            this.ID = jSONObject.optInt("time_out_control", -1);
            this.DaZ = jSONObject.optInt("playable_close_time", -1);
            this.Dv = jSONObject.optInt("playable_reward_type", 0);
            this.HO = jSONObject.optInt("reward_is_callback", 0);
            int optInt2 = jSONObject.optInt("iv_skip_time", 5);
            this.ySz = optInt2;
            if (optInt2 < 0) {
                this.ySz = 5;
            }
            Is(jSONObject.optJSONArray("parent_tpl_ids"));
            this.Xfp = jSONObject.optInt("slot_type", 2);
            this.feP = jSONObject.optBoolean("close_on_click", false);
            this.SSI = jSONObject.optInt("allow_system_back", 0);
            this.hi = jSONObject.optInt("splash_skip_time", 0);
            this.zN = jSONObject.optInt("splash_image_count_down_time", 5);
            this.vW = jSONObject.optBoolean("splash_count_down_time_off", false);
            this.by = jSONObject.optBoolean("splash_close_on_click", false);
            int optInt3 = jSONObject.optInt("splash_load_strategy", 0);
            this.Tf = optInt3;
            if (optInt3 < 0 || optInt3 > 1) {
                this.Tf = 0;
            }
            this.aW = jSONObject.optBoolean("allow_mediaview_click", true);
            if (!Is(this.Eq)) {
                this.Eq = 1;
            }
            if (!Is(this.vZ)) {
                this.vZ = 1;
            }
            this.eAq = jSONObject.optInt("multi_rv_skip_time", 30);
        }
    }

    private static boolean Is(int i) {
        return i == 1 || i == 2;
    }

    public void Is(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            this.iEF = new ArrayList();
            int i = 0;
            while (i < jSONArray.length()) {
                try {
                    this.iEF.add(jSONArray.get(i).toString());
                    i++;
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    public vDE(String str, int i) {
        this.vDE = 1;
        this.Eq = 1;
        this.EM = 2;
        this.eV = 1;
        this.rJU = 100;
        this.bTR = 0;
        this.Da = 2;
        this.VH = 1;
        this.nO = 3;
        this.PLq = 30;
        this.eAq = 30;
        this.vZ = 1;
        this.Bm = 1;
        this.sWS = 2;
        this.YWK = 1500;
        this.uQ = 2;
        this.ID = 3500;
        this.Dv = 0;
        this.ySz = 5;
        this.feP = false;
        this.HO = 0;
        this.Xfp = 2;
        this.DaZ = -1;
        this.SSI = 0;
        this.hi = 0;
        this.zN = 5;
        this.aW = true;
        this.vW = false;
        this.by = false;
        this.Tf = 0;
        this.JB = -1;
        this.jT = new JSONObject();
        this.Is = str;
        this.Eq = i;
    }
}
