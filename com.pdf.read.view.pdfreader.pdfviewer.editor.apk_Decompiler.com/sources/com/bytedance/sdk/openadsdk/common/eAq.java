package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.VH.EM;
import com.bytedance.sdk.openadsdk.VH.vDE;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.Dv;
import com.bytedance.sdk.openadsdk.core.model.YWK;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.hi;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;

public class eAq extends Eq {
    private boolean Da = false;
    private long EM = 10;
    /* access modifiers changed from: private */
    public int Eq;
    protected PLq Is;
    private int VH = 1;
    private PAGLogoView bTR;
    private Runnable eV;
    private Runnable rJU;
    protected boolean vDE = true;

    public eAq(@NonNull Context context) {
        super(context);
        Eq();
    }

    private void Eq() {
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        setVisibility(8);
    }

    /* access modifiers changed from: private */
    public void vDE(int i) {
        PLq pLq = this.Is;
        if (pLq != null) {
            pLq.Is(i);
        }
        if (i == 100 && this.vDE) {
            vDE();
        }
    }

    public PLq getLoadingStyle() {
        return this.Is;
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Eq(configuration.orientation);
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.eV;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.eV = null;
        }
    }

    public void setOnlyLoading(boolean z) {
        this.Da = z;
    }

    private void Eq(int i) {
        if (this.VH != i) {
            this.VH = i;
            PAGLogoView pAGLogoView = this.bTR;
            if (pAGLogoView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pAGLogoView.getLayoutParams();
                if (this.VH == 1) {
                    marginLayoutParams.width = Ayh.vDE(getContext(), 64.0f);
                    marginLayoutParams.height = Ayh.vDE(getContext(), 24.0f);
                    marginLayoutParams.bottomMargin = Ayh.vDE(getContext(), 60.0f);
                } else {
                    marginLayoutParams.width = Ayh.vDE(getContext(), 41.0f);
                    marginLayoutParams.height = Ayh.vDE(getContext(), 15.0f);
                    marginLayoutParams.bottomMargin = Ayh.vDE(getContext(), 24.0f);
                }
                this.bTR.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public void Is(final feP fep) {
        Dv ID;
        if (!(fep == null || (ID = fep.ID()) == null)) {
            this.EM = ID.Is();
        }
        PLq pLq = new PLq(getContext());
        this.Is = pLq;
        View Is2 = pLq.Is();
        if (Is2.getParent() instanceof ViewGroup) {
            ((ViewGroup) Is2.getParent()).removeView(Is2);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        Is2.setLayoutParams(layoutParams);
        if (fep != null) {
            boolean rmy = fep.rmy();
            uQ vDE2 = this.Is.vDE();
            if (vDE2 != null) {
                if (this.Da || rmy) {
                    vDE2.setVisibility(8);
                } else {
                    YWK Kc = (fep.Kc() == null || TextUtils.isEmpty(fep.Kc().Is())) ? null : fep.Kc();
                    if (Kc != null && !TextUtils.isEmpty(Kc.Is())) {
                        try {
                            EM.Is(Kc).Eq(1).Is((com.bytedance.sdk.component.eV.YWK) new vDE(fep, Kc.Is(), new hi(vDE2)));
                        } catch (Throwable unused) {
                        }
                    }
                    vDE2.setVisibility(8);
                }
            }
            Da Eq2 = this.Is.Eq();
            if (Eq2 != null) {
                if (this.Da || rmy) {
                    Eq2.setText("Loading");
                } else if (!TextUtils.isEmpty(fep.qw())) {
                    Eq2.setText(fep.qw());
                } else {
                    Eq2.setVisibility(8);
                }
            }
        }
        addView(Is2);
        this.bTR = PAGLogoView.createPAGLogoViewByMaterial(getContext(), fep);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(Ayh.vDE(getContext(), 64.0f), Ayh.vDE(getContext(), 24.0f));
        layoutParams2.bottomMargin = Ayh.vDE(getContext(), 60.0f);
        layoutParams2.gravity = 81;
        this.bTR.setLayoutParams(layoutParams2);
        addView(this.bTR);
        this.bTR.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Context context = eAq.this.getContext();
                feP fep = fep;
                TTWebsiteActivity.Is(context, fep, sp.Is(fep));
            }
        });
        Eq(getResources().getConfiguration().orientation);
    }

    public void vDE() {
        this.Eq = 0;
        PLq pLq = this.Is;
        if (pLq != null) {
            removeView(pLq.Is);
            this.Is.EM();
        }
        setVisibility(8);
        this.Is = null;
        Runnable runnable = this.eV;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.rJU;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.rJU = null;
        this.eV = null;
    }

    public void Is() {
        post(new Runnable() {
            public void run() {
                eAq eaq = eAq.this;
                if (eaq.Is != null) {
                    eaq.setVisibility(0);
                }
            }
        });
        if (this.eV == null) {
            this.eV = new Runnable() {
                public void run() {
                    eAq.this.vDE();
                }
            };
        }
        postDelayed(this.eV, this.EM * 1000);
    }

    public void Is(int i) {
        if (i == 100 || Math.abs(i - this.Eq) >= 7) {
            this.Eq = i;
            if (C6887OooO0oo.Wja3o2vx62()) {
                vDE(this.Eq);
                return;
            }
            if (this.rJU == null) {
                this.rJU = new Runnable() {
                    public void run() {
                        eAq eaq = eAq.this;
                        eaq.vDE(eaq.Eq);
                    }
                };
            }
            post(this.rJU);
        }
    }
}
