package com.bytedance.adsdk.ugeno;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.EM.VH;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.bTR.Da;
import com.bytedance.adsdk.ugeno.core.eAq;
import com.bytedance.adsdk.ugeno.core.eV;
import com.bytedance.adsdk.ugeno.rJU.Eq;
import com.bytedance.adsdk.ugeno.vDE.Is;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class vDE extends Is<com.bytedance.adsdk.ugeno.rJU.vDE> implements Eq {
    private boolean GVh = true;
    private float HZ = 0.0f;
    private int Io = 0;
    private float JSb = 0.0f;
    private int Kc = Color.parseColor("#666666");
    private JSONArray Sau;
    private boolean Tg = false;
    private int Ucx;
    private int YOp = 0;
    private float Zs = 500.0f;
    private String eC = "slide";
    private String iM = "row";
    private float ki = 1.0f;
    private boolean mE;
    private int mZS = Color.parseColor("#ffffff");
    private float nr = 8.0f;
    private float ob = 2000.0f;
    private boolean qd = true;
    private int qw = 0;
    private boolean rQ = true;
    private float rU = 0.0f;
    private float rmy = 50.0f;
    private float sBS = 90.0f;
    private boolean tXw = true;
    private String tm = "dot";
    private float wt = 8.0f;
    private boolean zA = false;

    public vDE(Context context) {
        super(context);
        float Is = Da.Is(this.vDE, 8.0f);
        this.nr = Is;
        this.wt = Is;
    }

    private void Da(int i) {
        VH vh = this.oS;
        if (vh != null) {
            vh.Is("SwiperView://slide", Integer.valueOf(this.Ucx), Integer.valueOf(i), Integer.valueOf(this.mE ^ true ? 1 : 0));
        }
    }

    private void SFV() {
        List<com.bytedance.adsdk.ugeno.vDE.Eq<View>> list = this.Is;
        if (list != null && !list.isEmpty()) {
            com.bytedance.adsdk.ugeno.vDE.Eq eq = this.Is.get(0);
            if (this.Sau != null) {
                for (int i = 0; i < this.Sau.length(); i++) {
                    eAq eaq = new eAq(this.vDE);
                    Is(eaq);
                    eaq.Is(this.Zz);
                    try {
                        JSONObject optJSONObject = this.Sau.optJSONObject(i);
                        if (optJSONObject != null) {
                            if (optJSONObject.has("$chunk")) {
                                this.EM.put("$item", optJSONObject.optJSONArray("$chunk"));
                            } else {
                                this.EM.put("$item", optJSONObject);
                            }
                            ((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).Is(eaq.Is(eq.aW(), this.EM, (JSONObject) null));
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    private void Zc() {
        for (int i = 0; i < this.Is.size(); i++) {
            com.bytedance.adsdk.ugeno.vDE.Eq eq = this.Is.get(i);
            if (eq != null) {
                eAq eaq = new eAq(this.vDE);
                Is(eaq);
                eaq.Is(this.Zz);
                ((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).Is(eaq.Is(eq.aW(), this.EM, (JSONObject) null));
            }
        }
    }

    private void bTR(int i) {
        if (this.oS != null) {
            if (this.Ucx == 0 && i == sIi() - 1) {
                this.oS.Is("SwiperView://reloop", 1);
                Log.d("BaseSwiper", "onPageSelected: reloop monitor FIRST_TO_LAST");
            }
            if (this.Ucx == sIi() - 1 && i == 0) {
                this.oS.Is("SwiperView://reloop", 0);
                Log.d("BaseSwiper", "onPageSelected: reloop monitor LAST_TO_FIRST");
            }
        }
    }

    private int sIi() {
        if (this.qw == 1) {
            List<com.bytedance.adsdk.ugeno.vDE.Eq<View>> list = this.Is;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
        JSONArray jSONArray = this.Sau;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    public void EM() {
        ((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).vZ(((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).getCurrentItem() - 1);
    }

    public void Eq() {
        ((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).vZ(((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).getCurrentItem() + 1);
    }

    public View Is() {
        T vde = new com.bytedance.adsdk.ugeno.rJU.vDE(this.vDE);
        this.eV = vde;
        vde.Is(this);
        return this.eV;
    }

    public void vDE() {
        super.vDE();
        ((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).Eq((int) this.Zs).eV(this.Tg).Is(this.tm).Is(this.nr).vDE(this.wt).Eq(this.rmy).EM(this.sBS).vDE(this.iM).Is(this.YOp).vDE().EM(this.qd).Is(this.rQ).vDE((int) this.Zs).EM((int) this.ob).vDE(this.tXw).Eq(this.zA).rJU(this.Kc).eV(this.mZS).Da((int) this.JSb).VH((int) this.HZ).bTR((int) this.rU).eV(this.ki).Eq(this.eC).vZ(this.Io);
        ((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).setOnPageChangeListener(this);
        if (this.qw == 1) {
            Zc();
        } else {
            SFV();
        }
        ((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).Eq();
    }

    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq eq) {
        if (eq != null) {
            this.Is.add(eq);
        }
    }

    public void Is(com.bytedance.adsdk.ugeno.vDE.Eq eq, ViewGroup.LayoutParams layoutParams) {
        if (eq != null) {
            this.Is.add(eq);
        }
    }

    public void Is(String str, String str2) {
        super.Is(str, str2);
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            char c = 65535;
            switch (str.hashCode()) {
                case -1593646704:
                    if (str.equals("startIndex")) {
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
                case -1560813342:
                    if (str.equals("indicatorStyle")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1557466889:
                    if (str.equals("indicatorWidth")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1469828074:
                    if (str.equals("indicatorHeight")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1453344127:
                    if (str.equals("nextMargin")) {
                        c = 5;
                        break;
                    }
                    break;
                case -1367379379:
                    if (str.equals("driveMode")) {
                        c = 6;
                        break;
                    }
                    break;
                case -1306084975:
                    if (str.equals("effect")) {
                        c = 7;
                        break;
                    }
                    break;
                case -962590849:
                    if (str.equals("direction")) {
                        c = 8;
                        break;
                    }
                    break;
                case -855614293:
                    if (str.equals("disableOnInteraction")) {
                        c = 9;
                        break;
                    }
                    break;
                case -711999985:
                    if (str.equals("indicator")) {
                        c = 10;
                        break;
                    }
                    break;
                case -597162967:
                    if (str.equals("indicatorX")) {
                        c = 11;
                        break;
                    }
                    break;
                case -597162966:
                    if (str.equals("indicatorY")) {
                        c = 12;
                        break;
                    }
                    break;
                case -202057851:
                    if (str.equals("previousMargin")) {
                        c = 13;
                        break;
                    }
                    break;
                case 3327652:
                    if (str.equals("loop")) {
                        c = 14;
                        break;
                    }
                    break;
                case 95467907:
                    if (str.equals("delay")) {
                        c = 15;
                        break;
                    }
                    break;
                case 109641799:
                    if (str.equals("speed")) {
                        c = 16;
                        break;
                    }
                    break;
                case 195414576:
                    if (str.equals("indicatorDirection")) {
                        c = 17;
                        break;
                    }
                    break;
                case 497874535:
                    if (str.equals("allowTouchMove")) {
                        c = 18;
                        break;
                    }
                    break;
                case 857882560:
                    if (str.equals("pageCount")) {
                        c = 19;
                        break;
                    }
                    break;
                case 1097821469:
                    if (str.equals("pageMargin")) {
                        c = 20;
                        break;
                    }
                    break;
                case 1196931001:
                    if (str.equals("indicatorSelectedColor")) {
                        c = 21;
                        break;
                    }
                    break;
                case 1439562083:
                    if (str.equals("autoplay")) {
                        c = 22;
                        break;
                    }
                    break;
                case 1788817256:
                    if (str.equals("dataList")) {
                        c = 23;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.Io = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0);
                    return;
                case 1:
                    this.Kc = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2, this.Kc);
                    return;
                case 2:
                    this.tm = str2;
                    return;
                case 3:
                    this.nr = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 8.0f));
                    return;
                case 4:
                    this.wt = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 8.0f));
                    return;
                case 5:
                    this.HZ = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 6:
                    this.qw = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0);
                    return;
                case 7:
                    this.eC = str2;
                    return;
                case 8:
                    if (TextUtils.equals(str2, "vertical")) {
                        this.YOp = 1;
                        return;
                    } else {
                        this.YOp = 0;
                        return;
                    }
                case 9:
                    this.Tg = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, false);
                    return;
                case 10:
                    this.zA = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, false);
                    return;
                case 11:
                    this.rmy = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 50.0f);
                    return;
                case 12:
                    this.sBS = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 90.0f);
                    return;
                case 13:
                    this.JSb = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 14:
                    this.qd = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, true);
                    return;
                case 15:
                    this.ob = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 2000.0f);
                    return;
                case 16:
                    this.Zs = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 500.0f);
                    return;
                case 17:
                    this.iM = str2;
                    return;
                case 18:
                    this.tXw = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, true);
                    return;
                case 19:
                    this.ki = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 1.0f);
                    return;
                case 20:
                    this.rU = Da.Is(this.vDE, com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, 0.0f));
                    return;
                case 21:
                    this.mZS = com.bytedance.adsdk.ugeno.bTR.Is.Is(str2, this.mZS);
                    return;
                case 22:
                    this.rQ = com.bytedance.adsdk.ugeno.bTR.Eq.Is(str2, true);
                    return;
                case 23:
                    this.Sau = com.bytedance.adsdk.ugeno.bTR.vDE.Is(str2, (JSONArray) null);
                    return;
                default:
                    return;
            }
        }
    }

    public void Is(int i) {
        if (((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).getCurrentItem() != i) {
            ((com.bytedance.adsdk.ugeno.rJU.vDE) this.eV).vZ(i);
        }
    }

    public void Is(boolean z, int i, float f, int i2) {
        Log.d("BaseSwiper", "onPageScrolled: loop=" + z + "; position=" + i + "; positionOffset=" + f + "; positionOffsetPixels=" + i2);
        Is(z, i, f);
    }

    public void Is(boolean z, int i, int i2, boolean z2, boolean z3) {
        if (this.Ucx != i) {
            bTR(i);
            Da(i);
            this.Ucx = i;
        }
        Log.d("BaseSwiper", "onPageSelected: loop=" + z + "; position=" + i + "; loopPosition=" + i2 + "; isFirst=" + z2 + "; isLast=" + z3);
    }

    public void Is(boolean z, int i) {
        if (i == 0) {
            if (!z) {
                this.GVh = true;
            }
            this.mE = false;
        } else if (i == 1) {
            this.mE = true;
        }
        Log.d("BaseSwiper", "onPageScrollStateChanged: loop=" + z + "; state=" + i);
    }

    private void Is(boolean z, int i, float f) {
        if (this.oS != null && !z && i == sIi() - 1 && f == 0.0f && this.GVh) {
            this.oS.Is("SwiperView://finish", new Object[0]);
            Log.d("BaseSwiper", "onPageScrolled: finish monitor");
            this.GVh = false;
        }
    }

    private void Is(eAq eaq) {
        if (this.Tg) {
            eaq.Is((eV) new eV() {
                public void Is(com.bytedance.adsdk.ugeno.vDE.Eq eq, String str, List<rJU.Is> list) {
                    if ((TextUtils.equals(str, "tap") || TextUtils.equals(str, "slide") || TextUtils.equals(str, "touchStart") || TextUtils.equals(str, "touchEnd")) && vDE.this.eV != null) {
                        ((com.bytedance.adsdk.ugeno.rJU.vDE) vDE.this.eV).rJU();
                    }
                }
            });
        }
    }
}
