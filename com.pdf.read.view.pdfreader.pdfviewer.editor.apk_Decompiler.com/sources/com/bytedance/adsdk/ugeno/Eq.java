package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.core.eAq;
import com.bytedance.adsdk.ugeno.rJU.vDE;
import com.bytedance.adsdk.ugeno.vDE.Is;
import org.json.JSONArray;
import org.json.JSONObject;

@Deprecated
public class Eq extends Is<vDE> {
    private float Kc;
    private String YOp;
    private float Zs = 0.0f;
    private String eC = "normal";
    private float iM;
    private float mZS;
    private int nr = Color.parseColor("#666666");
    private float ob = 2000.0f;
    private boolean qd = true;
    private boolean rQ = true;
    private float rmy;
    private JSONArray sBS;
    private boolean tm = true;
    private int wt = Color.parseColor("#ffffff");
    private com.bytedance.adsdk.ugeno.vDE.Eq zA;

    public Eq(Context context) {
        super(context);
    }

    public void Is(JSONObject jSONObject) {
    }

    public void vDE() {
        super.vDE();
        JSONArray jSONArray = this.sBS;
        if (jSONArray != null && jSONArray.length() > 0) {
            ((vDE) this.eV).bTR((int) this.Kc).Da((int) this.mZS).VH((int) this.iM).Eq(this.tm).eV(this.wt).rJU(this.nr).Eq(this.eC).EM(this.qd).eV(this.rmy).Is(this.rQ).EM((int) this.ob).Eq(this.tm);
            for (int i = 0; i < this.sBS.length(); i++) {
                eAq eaq = new eAq(this.vDE);
                eaq.Is(this.Zz);
                com.bytedance.adsdk.ugeno.vDE.Eq<View> vDE = eaq.vDE(this.zA.aW(), (com.bytedance.adsdk.ugeno.vDE.Eq<View>) null);
                eaq.vDE(this.sBS.optJSONObject(i));
                ((vDE) this.eV).Is(vDE);
            }
            if (this.rQ) {
                ((vDE) this.eV).Eq();
            }
        }
    }

    public View Is() {
        T vde = new vDE(this.vDE);
        this.eV = vde;
        vde.Is(this);
        return this.eV;
    }

    public void Is(com.bytedance.adsdk.ugeno.rJU.Eq eq) {
        T t = this.eV;
        if (t != null) {
            ((vDE) t).setOnPageChangeListener(eq);
        }
    }

    public void Is(int i) {
        T t = this.eV;
        if (t != null) {
            ((vDE) t).vZ(i);
        }
    }

    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq eq) {
        this.zA = eq;
    }

    public void Is(String str, String str2) {
        super.Is(str, str2);
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -1657957217:
                    if (str.equals("delayStart")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1575751020:
                    if (str.equals("indicatorColor")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1453344127:
                    if (str.equals("nextMargin")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1306084975:
                    if (str.equals("effect")) {
                        c = 3;
                        break;
                    }
                    break;
                case -962590849:
                    if (str.equals("direction")) {
                        c = 4;
                        break;
                    }
                    break;
                case -711999985:
                    if (str.equals("indicator")) {
                        c = 5;
                        break;
                    }
                    break;
                case -202057851:
                    if (str.equals("previousMargin")) {
                        c = 6;
                        break;
                    }
                    break;
                case 3327652:
                    if (str.equals("loop")) {
                        c = 7;
                        break;
                    }
                    break;
                case 109641799:
                    if (str.equals("speed")) {
                        c = 8;
                        break;
                    }
                    break;
                case 857882560:
                    if (str.equals("pageCount")) {
                        c = 9;
                        break;
                    }
                    break;
                case 1097821469:
                    if (str.equals("pageMargin")) {
                        c = 10;
                        break;
                    }
                    break;
                case 1196931001:
                    if (str.equals("indicatorSelectedColor")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1439562083:
                    if (str.equals("autoplay")) {
                        c = 12;
                        break;
                    }
                    break;
                case 1788817256:
                    if (str.equals("dataList")) {
                        c = 13;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.Zs = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f);
                    return;
                case 1:
                    this.nr = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2);
                    return;
                case 2:
                    this.iM = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 3:
                    this.eC = str2;
                    return;
                case 4:
                    this.YOp = str2;
                    return;
                case 5:
                    this.tm = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, true);
                    return;
                case 6:
                    this.mZS = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 7:
                    this.qd = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, true);
                    return;
                case 8:
                    this.ob = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 500.0f);
                    return;
                case 9:
                    this.rmy = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 1.0f);
                    return;
                case 10:
                    this.Kc = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 11:
                    this.wt = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2);
                    return;
                case 12:
                    this.rQ = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, true);
                    return;
                case 13:
                    this.sBS = com.bytedance.adsdk.ugeno.bTR.vDE.Is(str2, (JSONArray) null);
                    return;
                default:
                    return;
            }
        }
    }
}
