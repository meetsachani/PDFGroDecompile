package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.artifex.sonui.editor.R;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.Is.sWS;
import com.bytedance.sdk.openadsdk.component.reward.vDE.EM;
import com.bytedance.sdk.openadsdk.component.reward.vDE.Eq;
import com.bytedance.sdk.openadsdk.component.reward.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.eV.rJU;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.model.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.eV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PLq;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

public class eAq {
    protected final AtomicBoolean Bm = new AtomicBoolean(false);
    View Da;
    /* access modifiers changed from: private */
    public final String Dv;
    final feP EM;
    protected final Is Eq;
    private eV HO;
    private final boolean ID;
    int Is = 3;
    RelativeLayout PLq;
    PAGLogoView VH;
    rJU YWK;
    View bTR;
    sWS eAq;
    ImageView eV;
    private boolean feP;
    @Nullable
    private PLq iEF;
    ImageView nO;
    FrameLayout rJU;
    public ID sWS;
    Runnable uQ = new Runnable() {
        public void run() {
            ImageView imageView;
            try {
                feP fep = eAq.this.EM;
                if ((fep == null || !fep.aQC()) && (imageView = eAq.this.eV) != null) {
                    int[] iArr = new int[2];
                    imageView.getLocationOnScreen(iArr);
                    eAq.this.Eq.jT.Is(iArr[0]);
                }
            } catch (Exception unused) {
            }
        }
    };
    final Activity vDE;
    protected int vZ = 0;
    private int ySz;

    public eAq(Is is) {
        this.Eq = is;
        this.vDE = is.Vf;
        this.EM = is.vDE;
        this.Dv = is.eV;
        this.ID = is.EM;
    }

    private void ID() {
        RelativeLayout relativeLayout;
        eV eVVar = (eV) this.Eq.Ayh.findViewById(YWK.eAq);
        this.HO = eVVar;
        eVVar.Is(this.Eq);
        PLq pLq = (PLq) this.Eq.Ayh.findViewById(YWK.cXu);
        this.iEF = pLq;
        if (pLq != null) {
            Is is = this.Eq;
            pLq.Is(is.vDE, is.eV, (com.bytedance.sdk.openadsdk.core.vDE.Is) null);
        }
        this.VH = (PAGLogoView) this.Eq.Ayh.findViewById(520093757);
        this.nO = (ImageView) this.Eq.Ayh.findViewById(YWK.Rr);
        this.eV = (ImageView) this.Eq.Ayh.findViewById(520093708);
        this.rJU = (FrameLayout) this.Eq.Ayh.findViewById(YWK.PLq);
        this.bTR = this.Eq.Ayh.findViewById(YWK.uQ);
        this.Da = this.Eq.Ayh.findViewById(YWK.Zz);
        this.PLq = (RelativeLayout) this.Eq.Ayh.findViewById(YWK.XLR);
        sWS sws = this.eAq;
        if (sws != null && sws.EM() != null && (relativeLayout = this.PLq) != null) {
            relativeLayout.addView(this.eAq.EM(), new LinearLayout.LayoutParams(-1, -1));
            this.eAq.vDE();
        }
    }

    public void Bm() {
        ID id = this.sWS;
        if (id != null) {
            id.rJU();
        }
        ImageView imageView = this.eV;
        if (imageView != null) {
            imageView.removeCallbacks(this.uQ);
        }
    }

    public void Da() {
        eV eVVar = this.HO;
        if (eVVar != null) {
            eVVar.Is();
        }
    }

    public void EM() {
        if (!this.Eq.vDE.AXT() || !SSI.Eq(this.Eq.vDE)) {
            Ayh.Is((View) this.rJU, 8);
            Ayh.Is((View) this.iEF, 8);
            Ayh.Is(this.bTR, 8);
            Ayh.Is(this.Da, 8);
            vDE(8);
            Ayh.Is((View) this.eV, 8);
            Ayh.Is((View) this.VH, 8);
            Ayh.Is((View) this.PLq, 8);
            Ayh.Is((View) this.nO, 8);
        }
    }

    public void Eq() {
        this.rJU.removeAllViews();
    }

    public boolean Is() {
        return true;
    }

    public View PLq() {
        return this.HO;
    }

    public boolean VH() {
        ImageView imageView = this.eV;
        return imageView != null && imageView.getVisibility() == 0;
    }

    public void YWK() {
        ID id = this.sWS;
        if (id != null) {
            id.Da();
        }
    }

    public void bTR() {
        if (this.nO.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.nO.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.nO.setLayoutParams(marginLayoutParams);
        }
    }

    public void eAq() {
        try {
            sWS sws = this.eAq;
            if (sws != null) {
                sws.Eq();
            }
            RelativeLayout relativeLayout = this.PLq;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable unused) {
            RelativeLayout relativeLayout2 = this.PLq;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    public void eV() {
        int sJ = this.EM.sJ();
        this.Is = sJ;
        if (sJ == -200) {
            this.Is = uQ.EM().Bm(String.valueOf(this.EM.aqf()));
        }
        if (this.Is == -1 && !Is()) {
            vDE vde = this.Eq.fbV;
            if (!(vde instanceof EM) && !(vde instanceof Eq)) {
                vDE(0);
            }
        }
    }

    public View nO() {
        return this.eV;
    }

    public FrameLayout rJU() {
        return this.rJU;
    }

    public void sWS() {
        ID id = this.sWS;
        if (id != null) {
            id.bTR();
        }
    }

    public void uQ() {
        eV eV2 = this.Eq.zN.eV();
        View view = this.HO;
        if (view == null) {
            view = this.Eq.Ayh;
        }
        eV2.onClick(view);
    }

    public void vDE() {
        if (!this.feP) {
            this.feP = true;
            this.ySz = this.Eq.SFV;
            if (Is()) {
                sWS sws = new sWS(this.Eq);
                this.eAq = sws;
                sws.Is();
            }
            ID();
            Activity activity = this.vDE;
            feP fep = this.EM;
            String str = this.Dv;
            FrameLayout frameLayout = this.rJU;
            Is is = this.Eq;
            ID id = new ID(activity, fep, str, frameLayout, is.Ki, is.Ayh);
            this.sWS = id;
            id.Is();
        }
    }

    public void vZ() {
        try {
            Activity activity = this.Eq.Vf;
            Animation loadAnimation = AnimationUtils.loadAnimation(activity, iEF.VH(activity, "tt_fade_out"));
            if (loadAnimation != null) {
                loadAnimation.setAnimationListener(new Animation.AnimationListener() {
                    public void onAnimationEnd(Animation animation) {
                        eAq.this.Eq.sp.eAq();
                    }

                    public void onAnimationRepeat(Animation animation) {
                    }

                    public void onAnimationStart(Animation animation) {
                    }
                });
                this.Eq.sp.Is(loadAnimation);
                return;
            }
            this.Eq.sp.eAq();
        } catch (Throwable unused) {
            this.Eq.sp.eAq();
        }
    }

    public void Eq(int i) {
        feP fep = this.EM;
        if (fep != null && fep.AXT() && SSI.Eq(this.EM)) {
            Ayh.Is((View) this.iEF, i);
        }
    }

    public void rJU(int i) {
        Ayh.Is((View) this.eV, i);
        if (i == 0 && !this.Eq.nO.get() && SSI.bTR(this.Eq.vDE)) {
            Is is = this.Eq;
            com.bytedance.sdk.openadsdk.EM.Eq.Is(is.vDE, is.eV, "show_close_button", (JSONObject) null, System.currentTimeMillis() - this.Eq.Hnc);
        }
    }

    public void Is(boolean z) {
        int i = 0;
        Ayh.Is((View) this.VH, SSI.Eq(this.EM) ? 8 : 0);
        ImageView imageView = this.nO;
        if (!this.EM.sZy() || !this.EM.uQ()) {
            i = 8;
        }
        Ayh.Is((View) imageView, i);
        vDE(z);
        if (this.ID) {
            eV();
        }
    }

    public void eV(int i) {
        int i2 = this.Is;
        if (i2 != -1 && i == i2 && !this.Bm.get()) {
            vDE(0);
            this.Bm.set(true);
            Da();
        }
    }

    public void Is(int i) {
        if (this.YWK == null) {
            this.YWK = new rJU(this.Eq.Vf);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(R.styleable.AppCompatTheme_windowNoTitle, R.styleable.AppCompatTheme_windowNoTitle);
            layoutParams.gravity = 17;
            this.YWK.setLayoutParams(layoutParams);
            this.YWK.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.PLq.Is((Context) this.Eq.Vf, "tt_video_loading_progress_bar"));
            this.Eq.sp.rJU().addView(this.YWK);
        }
        this.YWK.setVisibility(i);
    }

    public void vDE(boolean z) {
        ImageView imageView;
        int Is2;
        if (!(this.ySz == 1 || (imageView = this.eV) == null || !z)) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (Is2 = Is("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (Is2 > marginLayoutParams.rightMargin) {
                    marginLayoutParams.rightMargin = Is2;
                }
            }
        }
        vDE vde = this.Eq.fbV;
        if (!(vde instanceof EM) && !(vde instanceof Eq)) {
            vDE(0);
        }
    }

    public void EM(int i) {
        Ayh.Is((View) this.VH, i);
    }

    public void Is(int i, int i2) {
        FrameLayout frameLayout;
        if (this.EM.Pal() == 1 && (frameLayout = this.rJU) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int Eq2 = Ayh.Eq((Context) this.vDE);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rJU.getLayoutParams();
            layoutParams.width = Eq2;
            int i3 = (Eq2 * 9) / 16;
            layoutParams.height = i3;
            this.rJU.setLayoutParams(layoutParams);
            this.vZ = (Ayh.eV((Context) this.vDE) - i3) / 2;
        }
    }

    public void vDE(int i) {
        feP fep = this.EM;
        if (fep == null || !fep.sZy() || !vZ.Is(this.EM)) {
            Ayh.Is((View) this.HO, i);
        } else {
            Ayh.Is((View) this.HO, 8);
        }
    }

    public void Is(com.bytedance.sdk.openadsdk.core.vDE.Eq eq, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        feP fep;
        if (!(this.rJU == null || (fep = this.EM) == null || fep.sY() == null)) {
            if (!this.EM.sY().rJU || ID.vDE(this.EM)) {
                Is(onClickListener);
            } else {
                Is((View.OnClickListener) eq);
                Is(eq);
            }
        }
        feP fep2 = this.EM;
        if (fep2 != null && fep2.Pal() == 1) {
            if (!(this.EM.sY() == null || (view2 = this.bTR) == null)) {
                Ayh.Is(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.bTR.getLayoutParams();
                layoutParams.height = this.vZ;
                this.bTR.setLayoutParams(layoutParams);
                if (this.EM.sY().vDE) {
                    this.bTR.setOnClickListener(eq);
                    this.bTR.setOnTouchListener(onTouchListener);
                } else {
                    this.bTR.setOnClickListener(onClickListener);
                }
            }
            if (!(this.EM.sY() == null || (view = this.Da) == null)) {
                Ayh.Is(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.Da.getLayoutParams();
                layoutParams2.height = this.vZ;
                this.Da.setLayoutParams(layoutParams2);
                if (this.EM.sY().EM) {
                    this.Da.setOnClickListener(eq);
                    this.Da.setOnTouchListener(onTouchListener);
                } else {
                    this.Da.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.VH;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    try {
                        eAq eaq = eAq.this;
                        TTWebsiteActivity.Is(eaq.vDE, eaq.EM, eaq.Dv);
                    } catch (Throwable th) {
                        ySz.Eq("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.nO;
        if (imageView != null) {
            imageView.setClickable(true);
            com.bytedance.sdk.openadsdk.ID.vDE.Is().Is((int) Ayh.Is(uQ.Is(), 14.0f, true), this.nO, this.Eq.vDE);
        }
    }

    private int Is(String str) {
        Resources resources = this.vDE.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", "android"));
        }
        return 0;
    }

    public void Is(View.OnClickListener onClickListener) {
        Ayh.Is((View) this.rJU, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    private void Is(com.bytedance.sdk.openadsdk.core.vDE.Eq eq) {
        Ayh.Is((View) this.rJU, (View.OnTouchListener) eq, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void Is(float f) {
        Ayh.Is((View) this.eV, f);
    }

    public void Is(Animation animation) {
        RelativeLayout relativeLayout = this.PLq;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    public void Is(int i, Bm bm) {
        ID id = this.sWS;
        if (id != null) {
            id.Is(i, bm);
        }
    }
}
