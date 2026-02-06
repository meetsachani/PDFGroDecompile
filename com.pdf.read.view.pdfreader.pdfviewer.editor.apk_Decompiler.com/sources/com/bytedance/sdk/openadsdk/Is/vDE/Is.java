package com.bytedance.sdk.openadsdk.Is.vDE;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.Is.vDE.Is.Eq;
import com.bytedance.sdk.openadsdk.VH.EM;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.Da.Da;
import com.bytedance.sdk.openadsdk.core.Da.Dv;
import com.bytedance.sdk.openadsdk.core.Da.VH;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.PLq.rJU;
import com.bytedance.sdk.openadsdk.core.model.YWK;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import java.lang.ref.WeakReference;
import java.util.List;

public class Is {
    private WeakReference<rJU> Bm;
    private PAGMediaView Da;
    private boolean EM;
    private final String Eq;
    protected final feP Is;
    private com.bytedance.sdk.openadsdk.core.vDE.Is PLq;
    private ySz VH;
    private Eq bTR;
    private vDE eAq;
    private WeakReference<com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU> eV;
    private PAGMediaView nO;
    private vDE rJU;
    private final Context vDE;
    private boolean vZ = false;

    public Is(Context context, feP fep, String str) {
        this.vDE = context;
        this.Is = fep;
        this.Eq = str;
    }

    private PAGMediaView Bm() {
        if (feP.eV(this.Is)) {
            Eq eq = this.bTR;
            if (eq == null || !(eq instanceof com.bytedance.sdk.openadsdk.Is.vDE.Is.vDE)) {
                return null;
            }
            Dv dv = (Dv) eq.EM();
            dv.setTag(520093762, Boolean.TRUE);
            if (!this.vZ) {
                this.bTR.eV();
            }
            this.vZ = true;
            return Is((View) dv);
        }
        Eq eq2 = this.bTR;
        if (eq2 == null) {
            return null;
        }
        ySz EM2 = eq2.EM();
        EM2.setTag(520093762, Boolean.TRUE);
        if (!this.vZ) {
            this.bTR.eV();
        }
        this.vZ = true;
        return Is((View) EM2);
    }

    public PAGMediaView Da() {
        return this.nO;
    }

    public String EM() {
        feP fep = this.Is;
        if (fep != null) {
            return Is(fep);
        }
        return null;
    }

    public PAGImageItem Eq() {
        feP fep = this.Is;
        if (fep == null || fep.Kc() == null) {
            return null;
        }
        return new PAGImageItem(this.Is.Kc().Eq(), this.Is.Kc().vDE(), this.Is.Kc().Is(), (float) this.Is.Kc().EM());
    }

    public void Is(vDE vde) {
        this.rJU = vde;
    }

    public View PLq() {
        feP fep;
        if (uQ.Is() == null || (fep = this.Is) == null || !fep.sZy() || !this.Is.uQ()) {
            return null;
        }
        ImageView imageView = new ImageView(uQ.Is());
        com.bytedance.sdk.openadsdk.ID.vDE.Is().Is((int) Ayh.Is(uQ.Is(), 14.0f, true), imageView, this.Is);
        return imageView;
    }

    public PAGMediaView VH() {
        if (feP.eV(this.Is)) {
            vDE vde = this.rJU;
            if (vde != null) {
                View eV2 = vde.eV();
                if (eV2 != null) {
                    if (eV2.getParent() instanceof ViewGroup) {
                        ((ViewGroup) eV2.getParent()).removeView(eV2);
                    }
                    PAGMediaView pAGMediaView = this.Da;
                    if (pAGMediaView != null) {
                        pAGMediaView.setOnClickListener((View.OnClickListener) null);
                        this.Da.setOnTouchListener((View.OnTouchListener) null);
                    }
                    PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.vDE, eV2, this);
                    pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
                    if (this.PLq == null || !vZ.eC().Eq(String.valueOf(this.Is.aqf()))) {
                        AnonymousClass2 r0 = new com.bytedance.sdk.openadsdk.core.vDE.Eq() {
                            public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
                                try {
                                    ((PAGVideoMediaView) view).handleInterruptVideo();
                                } catch (Exception unused) {
                                }
                            }
                        };
                        pAGVideoMediaView.setOnClickListener(r0);
                        pAGVideoMediaView.setOnTouchListener(r0);
                    } else {
                        pAGVideoMediaView.setOnClickListener(this.PLq);
                        pAGVideoMediaView.setOnTouchListener(this.PLq);
                    }
                    this.Da = pAGVideoMediaView;
                    pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    return pAGVideoMediaView;
                }
                ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
                return null;
            }
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        List<YWK> ki = this.Is.ki();
        if (ki == null || ki.isEmpty()) {
            ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
            return null;
        }
        ImageView imageView = new ImageView(this.vDE);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        YWK ywk = ki.get(0);
        if (ywk != null) {
            EM.Is(ywk).Eq(1).Is(com.bytedance.sdk.openadsdk.VH.Eq.Is(this.Is, ywk.Is(), imageView));
        }
        PAGMediaView Is2 = Is((View) imageView);
        if (this.PLq == null || !vZ.eC().Eq(String.valueOf(this.Is.aqf()))) {
            Is2.setOnClickListener((View.OnClickListener) null);
            Is2.setOnTouchListener((View.OnTouchListener) null);
        } else {
            Is2.setOnClickListener(this.PLq);
            Is2.setOnTouchListener(this.PLq);
        }
        Is2.setTag(520093762, Boolean.TRUE);
        PAGMediaView pAGMediaView2 = this.Da;
        if (pAGMediaView2 != null) {
            pAGMediaView2.setOnClickListener((View.OnClickListener) null);
            this.Da.setOnTouchListener((View.OnTouchListener) null);
        }
        this.Da = Is2;
        return Is2;
    }

    public PAGMediaView bTR() {
        PAGMediaView pAGMediaView;
        com.bytedance.sdk.openadsdk.utils.vDE.Is(this.Is);
        if (this.Is.Lv() == 2) {
            pAGMediaView = Bm();
            Is(pAGMediaView);
        } else {
            pAGMediaView = VH();
        }
        if (pAGMediaView != null) {
            pAGMediaView.setMrcTrackerKey(eV.vDE(this.Is));
        } else {
            pAGMediaView = new PAGMediaView(this.vDE) {
                public void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.EM.Is((ViewGroup) this, Is.this.Is);
                }
            };
        }
        if (pAGMediaView instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) pAGMediaView).setMaterialMeta(this.Is);
        }
        this.nO = pAGMediaView;
        return pAGMediaView;
    }

    public void eAq() {
        Context context = this.vDE;
        if (context != null) {
            TTWebsiteActivity.Is(context, this.Is, this.Eq);
        }
    }

    public String eV() {
        feP fep = this.Is;
        if (fep != null) {
            return vDE(fep);
        }
        return null;
    }

    public View nO() {
        if (uQ.Is() == null) {
            return null;
        }
        AnonymousClass4 r0 = new PAGLogoView(uQ.Is()) {
            int Is = 0;
            int vDE = 0;

            public void onLayout(boolean z, int i, int i2, int i3, int i4) {
                super.onLayout(z, i, i2, i3, i4);
                try {
                    ViewParent parent = getParent();
                    if (parent != null && this.Is != 0 && this.vDE != 0) {
                        int width = ((View) parent).getWidth();
                        int height = ((View) parent).getHeight();
                        int i5 = this.Is;
                        if (width < i5 || height < this.vDE) {
                            float min = Math.min(((float) height) / ((float) this.vDE), ((float) width) / ((float) i5));
                            int i6 = (width - this.Is) / 2;
                            if (min != 1.0f) {
                                setScaleX(min);
                                setScaleY(min);
                                setTranslationX((float) i6);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.getMessage();
                }
            }

            public void onMeasure(int i, int i2) {
                if (this.Is == 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), i2);
                    this.Is = getMeasuredWidth();
                    this.vDE = this.containerHeight;
                }
                setMeasuredDimension(this.Is, this.vDE);
            }
        };
        r0.initData(this.Is);
        r0.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                Is.this.eAq();
            }
        });
        return r0;
    }

    public String rJU() {
        feP fep = this.Is;
        if (fep != null) {
            return fep.tXw();
        }
        return null;
    }

    public ySz vDE() {
        return this.VH;
    }

    public void vZ() {
        rJU rju;
        WeakReference<rJU> weakReference = this.Bm;
        if (weakReference != null && (rju = weakReference.get()) != null) {
            rju.Is(13);
        }
    }

    private String vDE(feP fep) {
        if (!TextUtils.isEmpty(fep.qw())) {
            return fep.qw();
        }
        if (!TextUtils.isEmpty(fep.Io())) {
            return fep.Io();
        }
        return "";
    }

    public void Is(com.bytedance.sdk.openadsdk.Is.vDE.Is.Eq eq) {
        this.bTR = eq;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju) {
        this.eV = new WeakReference<>(rju);
    }

    public void Is(boolean z) {
        this.EM = z;
    }

    public PAGMediaView Is() {
        return this.Da;
    }

    public void Is(com.bytedance.sdk.openadsdk.core.vDE.Is is) {
        this.PLq = is;
    }

    private String Is(feP fep) {
        if (fep.Ucx() != null && !TextUtils.isEmpty(fep.Ucx().vDE())) {
            return fep.Ucx().vDE();
        }
        if (!TextUtils.isEmpty(fep.ob())) {
            return fep.ob();
        }
        if (!TextUtils.isEmpty(fep.qw())) {
            return fep.qw();
        }
        return "";
    }

    private Eq vDE(final PAGVideoAdListener pAGVideoAdListener) {
        return new Eq() {
            public void Eq(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
                if (pAGVideoAdListener != null) {
                    pAGVideoAdListener.onVideoAdComplete();
                }
            }

            public void Is(int i, int i2) {
                PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
                if (pAGVideoAdListener != null) {
                    pAGVideoAdListener.onVideoError();
                }
            }

            public void vDE(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
                if (pAGVideoAdListener != null) {
                    pAGVideoAdListener.onVideoAdPaused();
                }
            }

            public void Is(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener = pAGVideoAdListener;
                if (pAGVideoAdListener != null) {
                    pAGVideoAdListener.onVideoAdPlay();
                }
            }
        };
    }

    public void Is(vDE vde) {
        this.eAq = vde;
    }

    private void Is(PAGMediaView pAGMediaView) {
        if (pAGMediaView != null) {
            try {
                pAGMediaView.setBackgroundColor(-16777216);
            } catch (Exception unused) {
            }
        }
    }

    private PAGMediaView Is(final View view) {
        int i;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        ySz ysz = this.VH;
        if (ysz != null) {
            ysz.setClickListener((VH) null);
            this.VH.setClickCreativeListener((Da) null);
        }
        vDE vde = this.eAq;
        if (vde != null && (vde instanceof VH) && (view instanceof ySz)) {
            ((ySz) view).setClickListener((VH) vde);
        }
        com.bytedance.sdk.openadsdk.core.vDE.Is is = this.PLq;
        if (is != null && (is instanceof Da) && (view instanceof ySz)) {
            ((ySz) view).setClickCreativeListener((Da) is);
        }
        AnonymousClass3 r0 = new PAGMediaView(this.vDE) {
            private void Is(boolean z) {
                Integer num = this.Is;
                if (num != null) {
                    eV.Is(eV.Is(num), z ? 4 : 8);
                }
                feP fep = Is.this.Is;
                if (fep != null) {
                    com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(fep, z);
                }
            }

            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.EM.Is((ViewGroup) this, Is.this.Is);
            }

            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (!(view instanceof ySz)) {
                    Is(z);
                }
            }

            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                Is.this.Is(pAGVideoAdListener);
            }
        };
        int i2 = -1;
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i2 = layoutParams.width;
            i = layoutParams.height;
        } else {
            i = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i2, i);
        layoutParams2.gravity = 17;
        r0.addView(view, layoutParams2);
        if (view instanceof ySz) {
            this.VH = (ySz) view;
        }
        return r0;
    }

    public void Is(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.Is.vDE.Is.Eq eq;
        if (this.Is.Lv() != 2 || !feP.eV(this.Is) || (eq = this.bTR) == null || !(eq instanceof com.bytedance.sdk.openadsdk.Is.vDE.Is.vDE)) {
            vDE vde = this.rJU;
            if (vde != null) {
                vde.Is(vDE(pAGVideoAdListener));
                return;
            }
            return;
        }
        Dv dv = (Dv) eq.EM();
        if (dv != null) {
            dv.setVideoAdListener(vDE(pAGVideoAdListener));
        }
    }

    public void Is(rJU rju) {
        this.Bm = new WeakReference<>(rju);
    }
}
