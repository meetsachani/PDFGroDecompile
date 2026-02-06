package com.bytedance.sdk.openadsdk.component.reward.vDE;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.EM;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU;
import com.bytedance.sdk.openadsdk.VH.Eq;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.component.reward.view.bTR;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.YWK;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Da extends vDE {
    private String ID = "fullscreen_interstitial_ad";
    private ViewGroup YWK;
    private final int sWS = this.vDE.sLi();
    private bTR uQ;

    public Da(Is is) {
        super(is);
    }

    private rJU Eq(feP fep) {
        if (fep.tm() == 4) {
            return new EM(uQ.Is(), this.ID);
        }
        return null;
    }

    private void Is(ImageView imageView) {
        List<YWK> ki;
        YWK ywk;
        feP fep = this.vDE;
        if (fep != null && (ki = fep.ki()) != null && ki.size() > 0 && (ywk = ki.get(0)) != null) {
            com.bytedance.sdk.openadsdk.VH.EM.Is(ki.get(0)).Eq(1).Is(Eq.Is(this.vDE, ywk.Is(), imageView));
        }
    }

    private boolean Tf() {
        feP fep = this.vDE;
        return fep != null && fep.Lv() == 2;
    }

    private void aW() {
        FrameLayout frameLayout = new FrameLayout(this.Is.Vf);
        this.YWK = frameLayout;
        frameLayout.setId(com.bytedance.sdk.openadsdk.utils.YWK.ioX);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.YWK.setLayoutParams(layoutParams);
        View PLq = this.Is.sp.PLq();
        if (PLq != null) {
            layoutParams.bottomMargin = PLq.getHeight();
        }
        bTR btr = new bTR(this.Is.Vf);
        this.uQ = btr;
        btr.setId(com.bytedance.sdk.openadsdk.utils.YWK.RP);
        FrameLayout.LayoutParams layoutParams2 = this.Is.vDE.rXH() == 1 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        this.uQ.setLayoutParams(layoutParams2);
        this.YWK.addView(this.uQ);
        vW();
    }

    private void by() {
        YWK ywk;
        List<YWK> ki = this.vDE.ki();
        if (ki != null && ki.size() > 0 && (ywk = ki.get(0)) != null) {
            try {
                int vDE = ywk.vDE();
                int Eq = ywk.Eq();
                if (vDE != 0) {
                    if (Eq != 0) {
                        this.uQ.setRatio(((float) vDE) / ((float) Eq));
                        return;
                    }
                }
                int i = this.sWS;
                if (i == 33) {
                    this.uQ.setRatio(1.0f);
                } else if (i == 3) {
                    this.uQ.setRatio(1.91f);
                } else {
                    this.uQ.setRatio(0.56f);
                }
            } catch (Exception e) {
                ySz.Eq("TTAD.RFTI", e.getMessage());
            }
        }
    }

    private void vDE(feP fep) {
        if (fep != null && this.uQ != null) {
            by();
            Is((ImageView) this.uQ);
        }
    }

    private void vW() {
        if (this.YWK != null) {
            Is((View) this.uQ);
        }
    }

    public void bTR() {
        if (ID.vDE(this.vDE)) {
            this.rJU.vDE(8);
        }
        this.Da.Eq(false);
        this.Da.EM(false);
        if (this.vDE.Lv() == 2) {
            this.Da.Is(false);
            this.rJU.rJU(8);
            return;
        }
        this.Da.Is(this.vDE.BI());
        if (this.Is.zcA) {
            Message obtain = Message.obtain();
            obtain.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
            Is is = this.Is;
            int Zgl = (int) (is.iEF.Zgl() * 1000.0d);
            is.VH = Zgl;
            obtain.arg1 = Zgl;
            this.Is.qE.sendMessage(obtain);
        }
    }

    public boolean eV() {
        return Tf() || SSI.bTR(this.vDE);
    }

    public boolean rJU() {
        return Tf();
    }

    public void Is(View view) {
        if (view != null && this.Is.Vf != null && this.vDE != null) {
            vDE vde = this.eAq;
            if (vde == null) {
                Activity activity = this.Is.Vf;
                feP fep = this.vDE;
                String str = this.ID;
                vde = new com.bytedance.sdk.openadsdk.core.vDE.Is(activity, fep, str, sp.Is(str));
                vde.Is(Eq(this.vDE));
                HashMap hashMap = new HashMap();
                if (SSI.uQ(this.vDE)) {
                    hashMap.put("click_scence", 3);
                } else {
                    hashMap.put("click_scence", 1);
                }
                vde.Is((Map<String, Object>) hashMap);
            }
            Activity activity2 = this.Is.Vf;
            if (activity2 != null) {
                vde.Is(activity2);
            }
            view.setOnTouchListener(vde);
            view.setOnClickListener(vde);
        }
    }

    public void Is(FrameLayout frameLayout) {
        try {
            aW();
            vDE(this.vDE);
            frameLayout.addView(this.YWK);
        } catch (Exception e) {
            Log.e("TTAD.RFTI", "bindAd: ", e);
        }
    }

    public void Is(VH vh) {
        if (ID.vDE(this.vDE)) {
            EM.Is((FrameLayout) vh, this.vDE);
            Is is = this.Is;
            is.mKm.Is((long) (is.iEF.Zgl() * 1000.0d));
        } else if (ID.EM(this.vDE) || ID.eV(this.vDE)) {
            EM.vDE(vh, this.vDE);
            Is is2 = this.Is;
            is2.mKm.Is((long) (is2.iEF.Zgl() * 1000.0d));
        } else {
            super.Is(vh);
        }
    }

    public static boolean Is(feP fep) {
        if (!feP.eV(fep) && fep.DDX() == 100.0f) {
            return true;
        }
        return false;
    }
}
