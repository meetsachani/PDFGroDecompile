package com.bytedance.sdk.openadsdk.core.Eq;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Da.Dv;
import com.bytedance.sdk.openadsdk.core.Da.VH;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.Eq.bTR;
import com.bytedance.sdk.openadsdk.core.bTR;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Vf;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.bytedance.sdk.openadsdk.utils.vDE;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;
import org.json.JSONException;
import org.json.JSONObject;

public class Is {
    /* access modifiers changed from: private */
    public boolean Bm = false;
    private final boolean Da;
    private long Dv;
    /* access modifiers changed from: private */
    public feP EM;
    /* access modifiers changed from: private */
    public String Eq = "banner_ad";
    private final View.OnAttachStateChangeListener ID = new View.OnAttachStateChangeListener() {
        public void onViewAttachedToWindow(View view) {
            if (Is.this.uQ != 0 && !Is.this.VH) {
                Is is = Is.this;
                is.Is(is.Is.getCurView(), Is.this.EM);
            }
        }

        public void onViewDetachedFromWindow(View view) {
            if (!Is.this.Bm) {
                Is.this.rJU();
            } else {
                int unused = Is.this.uQ = 0;
            }
        }
    };
    protected EM Is;
    /* access modifiers changed from: private */
    public ySz PLq;
    /* access modifiers changed from: private */
    public boolean VH;
    private final int YWK = 0;
    private long bTR = 0;
    private bTR eAq;
    /* access modifiers changed from: private */
    public PAGBannerAdWrapperListener eV;
    /* access modifiers changed from: private */
    public rJU nO;
    /* access modifiers changed from: private */
    public final Context rJU;
    private final int sWS = 1;
    /* access modifiers changed from: private */
    public int uQ = -1;
    protected AdSlot vDE;
    /* access modifiers changed from: private */
    public final AtomicBoolean vZ = new AtomicBoolean(false);

    /* renamed from: com.bytedance.sdk.openadsdk.core.Eq.Is$Is  reason: collision with other inner class name */
    public static class C0074Is extends Da {
        WeakReference<Is> Eq;
        boolean Is;
        feP vDE;

        public C0074Is(boolean z, feP fep, Is is) {
            super("ReportWindowFocusChangedAdShow");
            this.Is = z;
            this.vDE = fep;
            this.Eq = new WeakReference<>(is);
        }

        public void run() {
            WeakReference<Is> weakReference = this.Eq;
            if (weakReference != null && weakReference.get() != null) {
                this.Eq.get().vDE(this.Is, this.vDE);
            }
        }
    }

    public Is(Context context, feP fep, AdSlot adSlot, bTR btr, boolean z) {
        this.rJU = context;
        this.EM = fep;
        this.vDE = adSlot;
        this.eAq = btr;
        this.Bm = z;
        Is(context, fep, adSlot);
        this.Da = false;
        this.VH = false;
    }

    private void eAq() {
        this.EM.Is(SystemClock.elapsedRealtime());
        this.Is.eV();
    }

    private bTR.Is PLq() {
        return new bTR.Is() {
            public void Is() {
                int width = Is.this.PLq.getWidth();
                int height = Is.this.PLq.getHeight();
                View Is2 = Is(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                Is.this.PLq.HO();
                Is.this.PLq.removeAllViews();
                Is.this.PLq.addView(Is2, new ViewGroup.LayoutParams(width, height));
                Is.this.PLq.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.Da.Da) null);
                Is.this.PLq.setClickListener((VH) null);
                if (Is.this.eV != null) {
                    Is.this.eV.onAdDismissed();
                }
                boolean unused = Is.this.VH = true;
            }

            private View Is(boolean z) {
                Eq eq = new Eq(Is.this.rJU);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                eq.setBackgroundColor(-1);
                eq.setLayoutParams(layoutParams);
                View view = new View(Is.this.rJU);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                eq.addView(view, layoutParams2);
                Eq eq2 = new Eq(Is.this.rJU);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z) {
                    eq2.setBackground(iEF.Eq(Is.this.rJU, "tt_ad_closed_background_300_250"));
                } else {
                    eq2.setBackground(iEF.Eq(Is.this.rJU, "tt_ad_closed_background_320_50"));
                }
                eq.addView(eq2, layoutParams3);
                PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(Is.this.rJU, Is.this.EM);
                createPAGLogoViewByMaterial.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z) {
                    int vDE = Ayh.vDE(Is.this.rJU, 16.0f);
                    layoutParams4.width = Ayh.vDE(Is.this.rJU, 77.0f);
                    layoutParams4.height = Ayh.vDE(Is.this.rJU, 14.0f);
                    layoutParams4.leftMargin = vDE;
                    layoutParams4.topMargin = vDE;
                } else {
                    int vDE2 = Ayh.vDE(Is.this.rJU, 8.0f);
                    layoutParams4.width = Ayh.vDE(Is.this.rJU, 45.0f);
                    layoutParams4.height = Ayh.vDE(Is.this.rJU, 8.18f);
                    layoutParams4.leftMargin = vDE2;
                    layoutParams4.topMargin = vDE2;
                }
                eq2.addView(createPAGLogoViewByMaterial, layoutParams4);
                com.bytedance.sdk.openadsdk.core.eV.Da da = new com.bytedance.sdk.openadsdk.core.eV.Da(Is.this.rJU);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                da.setAlpha(0.5f);
                da.setLines(1);
                da.setText(iEF.Is(Is.this.rJU, "tt_ad_is_closed"));
                if (z) {
                    da.setTextSize(18.0f);
                } else {
                    da.setTextSize(12.0f);
                }
                eq2.addView(da, layoutParams5);
                AnonymousClass1 r9 = new View.OnClickListener() {
                    public void onClick(View view) {
                        TTWebsiteActivity.Is(Is.this.rJU, Is.this.EM, Is.this.Eq);
                    }
                };
                createPAGLogoViewByMaterial.setOnClickListener(r9);
                da.setOnClickListener(r9);
                return eq;
            }
        };
    }

    /* access modifiers changed from: private */
    public void nO() {
        eAq();
    }

    public void Da() {
        EM em = this.Is;
        if (em instanceof Eq) {
            ((Eq) em).vDE();
        }
    }

    public void EM() {
        vDE(this.EM);
        this.bTR = 0;
    }

    public com.bytedance.sdk.openadsdk.multipro.vDE.Is Eq() {
        EM em = this.Is;
        if (em instanceof Eq) {
            return ((Eq) em).getVideoModel();
        }
        return null;
    }

    public void VH() {
        EM em = this.Is;
        if (em instanceof Eq) {
            ((Eq) em).Is();
        }
    }

    public void bTR() {
        if (this.Is != null) {
            try {
                rJU();
                this.Is.removeOnAttachStateChangeListener(this.ID);
            } catch (Throwable unused) {
            }
        }
    }

    public void eV() {
        this.bTR = System.currentTimeMillis();
    }

    public void rJU() {
        this.uQ = 1;
        this.Is.EM();
    }

    public boolean vDE() {
        return this.Is instanceof Eq;
    }

    /* access modifiers changed from: private */
    public void vDE(boolean z, feP fep) {
        if (z) {
            try {
                this.bTR = System.currentTimeMillis();
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ySz.Eq("PAGBannerAdImpl", e.getMessage());
            }
        } else if (this.bTR > 0 && this.PLq != null) {
            String valueOf = String.valueOf(System.currentTimeMillis() - this.bTR);
            this.bTR = 0;
            com.bytedance.sdk.openadsdk.EM.Eq.Is(valueOf, fep, this.Eq, this.PLq.getAdShowTime());
        }
    }

    public void Is(int i) {
        EM em = this.Is;
        if (em != null) {
            em.setCurrentIndex(i);
        }
    }

    /* access modifiers changed from: private */
    public void vDE(feP fep) {
        if (this.bTR > 0 && fep != null) {
            try {
                if (this.PLq != null) {
                    String valueOf = String.valueOf(System.currentTimeMillis() - this.bTR);
                    this.bTR = 0;
                    com.bytedance.sdk.openadsdk.EM.Eq.Is(valueOf, fep, this.Eq, this.PLq.getAdShowTime());
                }
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ySz.Eq("PAGBannerAdImpl", e.getMessage());
            }
        }
    }

    public void Is(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        Da da = new Da(pAGBannerAdInteractionCallback);
        this.eV = da;
        this.Is.setExpressInteractionListener(da);
    }

    public void Is(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        Da da = new Da(pAGBannerAdInteractionListener);
        this.eV = da;
        this.Is.setExpressInteractionListener(da);
    }

    public View Is() {
        vDE.Is(this.EM);
        IPMiBroadcastReceiver.Is(this.rJU, this.EM);
        return this.Is;
    }

    private void Is(Context context, feP fep, AdSlot adSlot) {
        if (fep.Zs() != null) {
            Eq eq = new Eq(context, fep, adSlot, this.Bm);
            this.Is = eq;
            eq.addOnAttachStateChangeListener(this.ID);
            return;
        }
        EM em = new EM(context, fep, adSlot, this.Bm);
        this.Is = em;
        em.addOnAttachStateChangeListener(this.ID);
    }

    /* access modifiers changed from: private */
    public void Is(boolean z, feP fep) {
        if (z && this.EM.nQz() && !this.EM.feP()) {
            this.EM.rJU(true);
            feP fep2 = this.EM;
            com.bytedance.sdk.openadsdk.EM.Eq.Is(fep2, this.Eq, fep2.VeN());
        }
        jT.vDE(new C0074Is(z, fep, this), 10);
    }

    /* access modifiers changed from: private */
    public void Is(View view, ySz ysz, feP fep, String str, bTR.Is is) {
        com.bytedance.sdk.openadsdk.core.VH.vDE().Is(str, is);
        this.bTR = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            if (ysz != null) {
                jSONObject.put("dynamic_show_type", ysz.getDynamicShowType());
                ysz.Is(jSONObject, fep);
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("width", view.getWidth());
                    jSONObject2.put("height", view.getHeight());
                    jSONObject2.put("alpha", (double) view.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, this.Eq, jSONObject);
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(fep);
        } catch (JSONException unused2) {
            com.bytedance.sdk.component.utils.ySz.Eq("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.eV;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, fep.tm());
        }
        if (fep.slp()) {
            sp.Is(fep, view);
        }
    }

    private rJU Is(feP fep) {
        if (fep.tm() == 4) {
            return com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR.Is(this.rJU, this.Eq);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void Is(@NonNull final ySz ysz, @NonNull feP fep) {
        com.bytedance.sdk.openadsdk.core.bTR btr;
        if (ysz != null && fep != null) {
            this.EM = fep;
            this.nO = Is(fep);
            this.PLq = ysz;
            final String Is2 = Xfp.Is();
            final bTR.Is PLq2 = PLq();
            ysz.setClosedListenerKey(Is2);
            ysz.setBannerClickClosedListener(PLq2);
            ysz.setBackupListener(new com.bytedance.sdk.component.adexpress.vDE.Eq() {
                public boolean Is(ViewGroup viewGroup, int i) {
                    try {
                        ysz.ySz();
                        if (Is.this.EM.sZy()) {
                            VH vh = new VH(ysz.getContext());
                            vh.setClosedListenerKey(Is2);
                            vh.Is(Is.this.EM, ysz, Is.this.nO);
                            vh.setAdInteractionListener(Is.this.eV);
                            ysz.setVastVideoHelper(vh);
                            return true;
                        }
                        vDE vde = new vDE(ysz.getContext());
                        vde.setClosedListenerKey(Is2);
                        vde.Is(Is.this.EM, ysz, Is.this.nO);
                        vde.setAdInteractionListener(Is.this.eV);
                        return true;
                    } catch (Exception unused) {
                        return false;
                    }
                }
            });
            if (!this.Da) {
                com.bytedance.sdk.openadsdk.core.bTR Is3 = Is((ViewGroup) ysz);
                if (Is3 == null) {
                    Is3 = new com.bytedance.sdk.openadsdk.core.bTR(this.rJU, ysz, this.eAq.Is());
                    ysz.addView(Is3);
                }
                btr = Is3;
                btr.setAdType(1);
                final feP fep2 = fep;
                final ySz ysz2 = ysz;
                btr.setCallback(new bTR.Is() {
                    public void Is(boolean z) {
                        Is.this.Is(z, fep2);
                    }

                    public void vDE() {
                        Is is = Is.this;
                        is.vDE(is.EM);
                    }

                    public void Is() {
                        if (Is.this.uQ != 0) {
                            Is.this.nO();
                        }
                    }

                    public void Is(View view) {
                        if (Is.this.vZ.compareAndSet(false, true)) {
                            Is.this.Is(view, ysz2, fep2, Is2, PLq2);
                        }
                        EM em = Is.this.Is;
                        if (em != null && em.getCurView() != null) {
                            Is.this.Is.getCurView().nO();
                            Is.this.Is.getCurView().ID();
                            Is.this.Is.setIsShow(true);
                        }
                    }
                });
            } else {
                final feP fep3 = fep;
                final ySz ysz3 = ysz;
                Vf.Is(ysz, true, 1, this.eAq.Is(), new Vf.vDE() {
                    public void Is(boolean z) {
                        Is.this.Is(z, fep3);
                    }

                    public void vDE() {
                        Is is = Is.this;
                        is.vDE(is.EM);
                    }

                    public void Is() {
                        if (Is.this.uQ != 0) {
                            Is.this.nO();
                        }
                    }

                    public void Is(View view, boolean z) {
                        if (!z) {
                            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(Is.this.EM, 8);
                            return;
                        }
                        com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(Is.this.EM, 4);
                        if (Is.this.vZ.compareAndSet(false, true)) {
                            Is.this.Is(view, ysz3, fep3, Is2, PLq2);
                        }
                        EM em = Is.this.Is;
                        if (em != null && em.getCurView() != null) {
                            Is.this.Is.getCurView().nO();
                            Is.this.Is.getCurView().ID();
                            Is.this.Is.setIsShow(true);
                        }
                    }
                }, (List<ViewGroup>) null);
                btr = null;
            }
            Context Is4 = com.bytedance.sdk.component.utils.vDE.Is((View) ysz);
            if (Is4 == null) {
                Is4 = this.rJU;
            }
            VH vh = new VH(Is4, fep, this.Eq, 2);
            vh.Is((View) ysz);
            vh.Is(this);
            vh.Is(this.nO);
            vh.Is((vDE.Is) new vDE.Is() {
                public void Is(View view, int i) {
                    if (Is.this.eV != null) {
                        Is.this.eV.onAdClicked();
                    }
                }
            });
            ysz.setClickListener(vh);
            com.bytedance.sdk.openadsdk.core.Da.Da da = new com.bytedance.sdk.openadsdk.core.Da.Da(this.rJU, fep, this.Eq, 2);
            da.Is((View) ysz);
            da.Is(this);
            da.Is((vDE.Is) new vDE.Is() {
                public void Is(View view, int i) {
                    if (Is.this.eV != null) {
                        Is.this.eV.onAdClicked();
                    }
                }
            });
            ySz ysz4 = this.PLq;
            if (ysz4 instanceof Dv) {
                da.Is((C3788BsUTWEAMAI) ((Dv) ysz4).getVideoController());
            }
            da.Is(this.nO);
            ysz.setClickCreativeListener(da);
            if (!this.Da) {
                btr.setNeedCheckingShow(true);
            }
        }
    }

    private com.bytedance.sdk.openadsdk.core.bTR Is(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        int i = 0;
        while (i < viewGroup.getChildCount()) {
            try {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof com.bytedance.sdk.openadsdk.core.bTR) {
                    return (com.bytedance.sdk.openadsdk.core.bTR) childAt;
                }
                i++;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void Is(final com.bytedance.sdk.openadsdk.Is.Is.vDE vde) {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.Dv > 500) {
            this.Dv = currentTimeMillis;
            EM em = this.Is;
            if (em instanceof Eq) {
                em.postDelayed(new Runnable() {
                    public void run() {
                        ((Eq) Is.this.Is).Is(vde);
                    }
                }, 500);
            }
        }
    }
}
