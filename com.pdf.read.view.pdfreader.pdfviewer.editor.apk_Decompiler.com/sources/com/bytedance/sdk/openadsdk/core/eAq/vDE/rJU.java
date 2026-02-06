package com.bytedance.sdk.openadsdk.core.eAq.vDE;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ID;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.Da.Xfp;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.by;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O0OOO.C3790HISPj7KHQ7;
import oOOO0O0O.o0O0OOO.C3792Wja3o2vx62;
import oOOO0O0O.o0O0OOO.C3793cWbN6pumKk;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import oOOO0O0O.o0O0OoO0.C3820Wja3o2vx62;

public class rJU extends Eq implements C3794eyd3OXAZgV, zN.Is, Eq.Is {
    /* access modifiers changed from: private */
    public static final Integer HO = 0;
    private static final Integer iEF = 1;
    private C3792Wja3o2vx62 Ayh;
    boolean Bm;
    protected ImageView Da;
    private boolean DaZ;
    private boolean Dv;
    protected boolean EM;
    protected FrameLayout Eq;
    /* access modifiers changed from: private */
    public ViewGroup ID;
    protected final feP Is;
    private long JB;
    private final AtomicBoolean Ki;
    private final ViewTreeObserver.OnScrollChangedListener OD;
    protected boolean PLq;
    private boolean SSI;
    /* access modifiers changed from: private */
    public boolean Tf;
    protected ImageView VH;
    /* access modifiers changed from: private */
    public ViewTreeObserver.OnGlobalLayoutListener Vf;
    private String Xfp;
    public vDE YWK;
    private final String Zgl;
    private long aW;
    protected RelativeLayout bTR;
    private final Handler by;
    protected String eAq;
    public boolean eV;
    private String feP;
    private boolean hi;
    private boolean jT;
    protected ImageView nO;
    private final Runnable oGK;
    private final AtomicBoolean qE;
    public bTR rJU;
    protected boolean sWS;
    private View sp;
    private final Context uQ;
    protected Eq vDE;
    private final boolean vW;
    protected int vZ;
    private boolean ySz;
    private boolean zN;

    public interface Is {
        void Is(View view, int i);
    }

    public interface vDE {
        void Is(boolean z, long j, long j2, long j3, boolean z2);
    }

    public rJU(@NonNull Context context, @NonNull feP fep, boolean z, bTR btr) {
        this(context, fep, z, "embeded_ad", false, false, btr);
    }

    private boolean DaZ() {
        feP fep = this.Is;
        if (fep == null) {
            return false;
        }
        return fep.RA();
    }

    private void Dv() {
        this.vDE = new Eq(this.uQ, this.Eq, this.Is, this.eAq, !Tf(), this.SSI, this.hi, this.rJU);
        ySz();
        if (this.Vf == null) {
            this.Vf = new ViewTreeObserver.OnGlobalLayoutListener() {
                /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
                    r0 = r3.Is;
                 */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void onGlobalLayout() {
                    /*
                        r3 = this;
                        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU r0 = com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU.this
                        android.view.ViewGroup r0 = r0.ID
                        if (r0 == 0) goto L_0x0043
                        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU r0 = com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU.this
                        android.view.ViewGroup r0 = r0.ID
                        android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                        if (r0 == 0) goto L_0x0043
                        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU r0 = com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU.this
                        com.bytedance.sdk.openadsdk.core.eAq.vDE.Eq r1 = r0.vDE
                        if (r1 != 0) goto L_0x001b
                        goto L_0x0043
                    L_0x001b:
                        android.view.ViewGroup r0 = r0.ID
                        int r0 = r0.getWidth()
                        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU r2 = com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU.this
                        android.view.ViewGroup r2 = r2.ID
                        int r2 = r2.getHeight()
                        r1.Is((int) r0, (int) r2)
                        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU r0 = com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU.this
                        android.view.ViewGroup r0 = r0.ID
                        android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                        r0.removeOnGlobalLayoutListener(r3)
                        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU r0 = com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU.this
                        r1 = 0
                        android.view.ViewTreeObserver.OnGlobalLayoutListener unused = r0.Vf = r1
                    L_0x0043:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU.AnonymousClass3.onGlobalLayout():void");
                }
            };
            this.ID.getViewTreeObserver().addOnGlobalLayoutListener(this.Vf);
        }
    }

    private void EM() {
        Is(0, 0);
        this.Ayh = null;
    }

    private void HO() {
        this.YWK = null;
        if ((this.vDE instanceof Eq) && !Tf()) {
            this.vDE.Zgl();
        }
        PLq();
        Is(false);
        iEF();
    }

    /* access modifiers changed from: private */
    public void ID() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Handler handler = this.by;
        if (handler != null && elapsedRealtime - this.JB > 500) {
            this.JB = elapsedRealtime;
            handler.sendEmptyMessageDelayed(1, 500);
        }
    }

    private void JB() {
        Ayh.eV((View) this.VH);
        Ayh.eV((View) this.bTR);
    }

    private boolean SSI() {
        if (Tf() || !DaZ()) {
            return false;
        }
        return com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_is_from_detail_page", false) || com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_isfromvideodetailpage", false);
    }

    private boolean Tf() {
        return this.ySz;
    }

    private void Xfp() {
        this.Tf = eAq();
        jT.Is(this.oGK);
    }

    private void aW() {
        if (this.vDE != null && !Tf()) {
            if ((!DaZ() || com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_is_update_flag", false)) && DaZ()) {
                long VH2 = this.vDE.VH();
                boolean Is2 = com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_native_video_complete", false);
                long Is3 = com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_current_play_position", 0);
                long Is4 = com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_total_play_duration", this.vDE.bTR() + VH2);
                long Is5 = com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_duration", VH2);
                com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_is_update_flag", Boolean.FALSE);
                this.vDE.vDE(Is2);
                this.vDE.vDE(Is3);
                this.vDE.Eq(Is4);
                this.vDE.EM(Is5);
            }
        }
    }

    private boolean by() {
        return 5 == uQ.EM().vDE(this.Is.aqf());
    }

    private void eV() {
        addView(Is(this.uQ));
        Dv();
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
            public void onViewAttachedToWindow(View view) {
                rJU.this.ID();
            }

            public void onViewDetachedFromWindow(View view) {
                rJU.this.ID();
            }
        });
    }

    private void feP() {
        Eq eq = this.vDE;
        if (eq == null) {
            Dv();
        } else if ((eq instanceof Eq) && !Tf()) {
            this.vDE.YWK();
        }
        if (this.vDE != null && this.Ki.get()) {
            this.Ki.set(false);
            vDE();
            if (Da()) {
                Ayh.Is((View) this.bTR, 8);
                ImageView imageView = this.VH;
                if (imageView != null) {
                    Ayh.Is((View) imageView, 8);
                }
                feP fep = this.Is;
                if (fep != null && fep.Zs() != null) {
                    com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(this.Is.sEn())).Wja3o2vx62(), this.Is);
                    Is2.vDE(this.Is.GVh());
                    Is2.vDE(this.ID.getWidth());
                    Is2.Eq(this.ID.getHeight());
                    Is2.Eq(this.Is.TO());
                    Is2.Is(0);
                    Is2.Is(VH());
                    Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
                    this.vDE.Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
                    this.vDE.vDE(false);
                }
            } else if (this.vDE.vZ()) {
                this.vDE.vZ();
                vDE(true);
            } else {
                bTR();
                Ayh.Is((View) this.bTR, 0);
            }
        }
    }

    private void hi() {
        if (!Tf() && DaZ()) {
            Boolean bool = Boolean.FALSE;
            com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
            com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_is_from_detail_page", bool);
        }
    }

    private void iEF() {
        if (!this.Ki.get()) {
            this.Ki.set(true);
            Eq eq = this.vDE;
            if (eq != null) {
                eq.Is(true, 3);
            }
        }
        this.qE.set(false);
    }

    private boolean vW() {
        return 2 == uQ.EM().vDE(this.Is.aqf());
    }

    private void ySz() {
        Eq eq = this.vDE;
        if (eq != null) {
            eq.EM(this.Dv);
            this.vDE.Is((Eq.Is) this);
            this.vDE.Is((C3794eyd3OXAZgV) this);
        }
    }

    private void zN() {
        this.by.removeMessages(1);
        Bm.Eq().removeCallbacks(this.oGK);
    }

    public void Bm() {
        if (getNativeVideoController() != null && (getNativeVideoController() instanceof Eq)) {
            Eq nativeVideoController = getNativeVideoController();
            nativeVideoController.Is((C3793cWbN6pumKk) nativeVideoController.eAq(), (View) this);
        }
    }

    public boolean Da() {
        return this.Dv;
    }

    public void Is() {
    }

    public void PLq() {
        eV feP2;
        Eq eq = this.vDE;
        if (eq != null && (feP2 = eq.eAq()) != null) {
            feP2.Is();
            View Eq2 = feP2.Eq();
            if (Eq2 != null) {
                Eq2.setVisibility(8);
                if (Eq2.getParent() != null) {
                    ((ViewGroup) Eq2.getParent()).removeView(Eq2);
                }
            }
        }
    }

    public boolean VH() {
        return this.EM;
    }

    public void YWK() {
        feP fep = this.Is;
        if (fep != null && fep.LCB() != null) {
            this.Is.LCB().sWS();
            this.Is.LCB().Is().eV(this.aW);
        }
    }

    public void bTR() {
        View view;
        if (this.uQ != null && (view = this.sp) != null && view.getParent() != null && this.Is != null && this.bTR == null) {
            ViewParent parent = this.sp.getParent();
            RelativeLayout vDE2 = vDE(this.uQ);
            if (parent != null && (parent instanceof ViewGroup)) {
                Is((View) vDE2, (ViewGroup) parent, this.sp);
            }
            this.bTR = vDE2;
            if (this.PLq) {
                Ayh.Is((View) this.nO, 0);
            }
            if (!(this.Is.Zs() == null || this.Is.Zs().OooOOo() == null)) {
                com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(this.Is.Zs().OooOOo(), this.Is.Zs().SJowARcXwM(), this.Is.Zs().OooOo(), this.Da, this.Is);
            }
            ImageView imageView = this.nO;
            if (imageView != null) {
                imageView.setClickable(true);
                this.nO.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        rJU.this.Eq();
                    }
                });
            }
        }
    }

    public boolean eAq() {
        return by.Is(this, 50, Xfp.vDE(this.eAq) ? 1 : 5, false);
    }

    public double getCurrentPlayTime() {
        Eq eq = this.vDE;
        if (eq != null) {
            return (((double) eq.rJU()) * 1.0d) / 1000.0d;
        }
        return 0.0d;
    }

    public Eq getNativeVideoController() {
        return this.vDE;
    }

    public void nO() {
        Eq eq = this.vDE;
        if (eq != null) {
            eV feP2 = eq.eAq();
            if (feP2 != null) {
                feP2.Is();
            }
            JB();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        feP();
        if (this.sWS) {
            getViewTreeObserver().addOnScrollChangedListener(this.OD);
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        HO();
        if (this.sWS) {
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnScrollChangedListener(this.OD);
            }
            ViewGroup viewGroup = this.ID;
            if (viewGroup != null && this.Vf != null) {
                ViewTreeObserver viewTreeObserver2 = viewGroup.getViewTreeObserver();
                if (viewTreeObserver2.isAlive()) {
                    viewTreeObserver2.removeOnGlobalLayoutListener(this.Vf);
                    this.Vf = null;
                }
            }
        }
    }

    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        feP();
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vDE vde;
        Eq eq;
        if (!(this.ySz || (vde = this.YWK) == null || (eq = this.vDE) == null)) {
            vde.Is(eq.vZ(), this.vDE.VH(), this.vDE.JB(), this.vDE.rJU(), this.Dv);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        HO();
    }

    public void onWindowFocusChanged(boolean z) {
        Eq eq;
        Eq eq2;
        Eq eq3;
        Eq eq4;
        if (!"open_ad".equals(this.eAq)) {
            this.DaZ = z;
            super.onWindowFocusChanged(z);
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(this.Is, z);
            aW();
            if (this.sWS) {
                if (!SSI() || (eq4 = this.vDE) == null || !eq4.vZ()) {
                    vDE();
                    if (Tf() || !Da() || (eq2 = this.vDE) == null || eq2.iEF()) {
                        if (Da()) {
                            return;
                        }
                        if (!z && (eq = this.vDE) != null && eq.PLq() != null && this.vDE.PLq().rJU()) {
                            zN();
                            Is(false, HO.intValue());
                        } else if (z) {
                            this.by.obtainMessage(1).sendToTarget();
                        }
                    } else if (this.by == null) {
                    } else {
                        if (!z || (eq3 = this.vDE) == null || eq3.vZ()) {
                            zN();
                            Is(false, HO.intValue());
                            return;
                        }
                        this.by.obtainMessage(1).sendToTarget();
                    }
                } else {
                    hi();
                    Ayh.Is((View) this.bTR, 8);
                    vDE(true);
                    EM();
                }
            }
        } else {
            zN();
        }
    }

    public void onWindowVisibilityChanged(int i) {
        Eq eq;
        feP fep;
        Eq eq2;
        Eq eq3;
        super.onWindowVisibilityChanged(i);
        aW();
        if (!SSI() || (eq3 = this.vDE) == null || !eq3.vZ()) {
            vDE();
            if (!Tf() && Da() && (eq = this.vDE) != null && !eq.iEF() && (fep = this.Is) != null) {
                if (this.zN && fep.Zs() != null) {
                    this.Is.Zs();
                    com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(this.Is.sEn())).Wja3o2vx62(), this.Is);
                    Is2.vDE(this.Is.GVh());
                    Is2.vDE(this.ID.getWidth());
                    Is2.Eq(this.ID.getHeight());
                    Is2.Eq(this.Is.TO());
                    Is2.Is(this.aW);
                    Is2.Is(VH());
                    Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
                    this.vDE.Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
                    this.zN = false;
                    Ayh.Is((View) this.bTR, 8);
                }
                if (i == 0 && this.sWS && this.by != null && (eq2 = this.vDE) != null && !eq2.vZ()) {
                    this.by.obtainMessage(1).sendToTarget();
                    return;
                }
                return;
            }
            return;
        }
        hi();
        Ayh.Is((View) this.bTR, 8);
        vDE(true);
        EM();
    }

    public void rJU() {
        C3792Wja3o2vx62 wja3o2vx62 = this.Ayh;
        if (wja3o2vx62 != null) {
            wja3o2vx62.g_();
        }
    }

    public void sWS() {
        if (ID.Eq(uQ.Is()) != 0 && eAq()) {
            if (this.vDE.PLq() != null) {
                if (this.vDE.PLq().bTR()) {
                    Is(true, iEF.intValue());
                    vDE();
                    Handler handler = this.by;
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(1, 500);
                        return;
                    }
                    return;
                } else if (this.vDE.PLq().vDE() && !this.sWS) {
                    nO();
                    Eq eq = this.vDE;
                    if (eq instanceof Eq) {
                        eq.Ayh();
                        return;
                    }
                    return;
                }
            }
            if (!Da() && !this.qE.get()) {
                this.qE.set(true);
                JB();
                feP fep = this.Is;
                if (!(fep == null || fep.Zs() == null)) {
                    JB();
                    this.Is.Zs();
                    com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(this.Is.sEn())).Wja3o2vx62(), this.Is);
                    Is2.vDE(this.Is.GVh());
                    Is2.vDE(this.ID.getWidth());
                    Is2.Eq(this.ID.getHeight());
                    Is2.Eq(this.Is.TO());
                    Is2.Is(this.aW);
                    Is2.Is(VH());
                    Is2.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(this.Is.sEn())).Wja3o2vx62());
                    Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
                    this.vDE.Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
                }
                Handler handler2 = this.by;
                if (handler2 != null) {
                    handler2.sendEmptyMessageDelayed(1, 500);
                }
                Is(false);
            }
        }
    }

    public void setAdCreativeClickListener(Is is) {
        Eq eq = this.vDE;
        if (eq != null) {
            eq.Is(is);
        }
    }

    public void setControllerStatusCallBack(vDE vde) {
        this.YWK = vde;
    }

    public void setIsAutoPlay(boolean z) {
        if (!this.jT) {
            int vDE2 = uQ.EM().vDE(this.Is.aqf());
            if (z && vDE2 != 4 && (!ID.eV(this.uQ) ? !(!ID.rJU(this.uQ) ? ID.EM(this.uQ) : vW() || by()) : !vW())) {
                z = false;
            }
            this.Dv = z;
            Eq eq = this.vDE;
            if (eq != null) {
                eq.EM(z);
            }
            if (!this.Dv) {
                bTR();
                RelativeLayout relativeLayout = this.bTR;
                if (relativeLayout != null) {
                    Ayh.Is((View) relativeLayout, 0);
                    feP fep = this.Is;
                    if (!(fep == null || fep.Zs() == null)) {
                        com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(this.Is.Zs().OooOOo(), this.Is.Zs().SJowARcXwM(), this.Is.Zs().OooOo(), this.Da, this.Is);
                    }
                }
            } else {
                Ayh.Is((View) this.bTR, 8);
            }
            this.jT = true;
        }
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.PLq = z;
    }

    public void setNeedSelfManagerVideo(boolean z) {
        this.sWS = z;
    }

    public void setVideoAdClickListenerTTNativeAd(PAGNativeAd pAGNativeAd) {
        Eq eq = this.vDE;
        if (eq != null) {
            eq.Is(pAGNativeAd);
        }
    }

    public void setVideoAdInteractionListener(C3792Wja3o2vx62 wja3o2vx62) {
        this.Ayh = wja3o2vx62;
    }

    public void setVideoAdLoadListener(C3790HISPj7KHQ7 hISPj7KHQ7) {
        Eq eq = this.vDE;
        if (eq != null) {
            eq.Is(hISPj7KHQ7);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.feP = str;
    }

    public void setVideoPlayCallback(vDE vde) {
        Eq eq = this.vDE;
        if (eq != null) {
            eq.Is(vde);
        }
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            iEF();
        }
    }

    public void vDE(long j, int i) {
    }

    public boolean vZ() {
        boolean z = false;
        if (ID.Eq(uQ.Is()) == 0) {
            return false;
        }
        if (this.vDE.PLq() != null && this.vDE.PLq().rJU()) {
            Is(false, HO.intValue());
            Handler handler = this.by;
            z = true;
            if (handler != null) {
                handler.removeMessages(1);
            }
        }
        return z;
    }

    public rJU(@NonNull Context context, @NonNull feP fep, String str, boolean z, boolean z2, bTR btr) {
        this(context, fep, false, str, z, z2, btr);
    }

    public void Eq() {
        if (!vZ()) {
            sWS();
        }
    }

    public rJU(@NonNull Context context, @NonNull feP fep, bTR btr) {
        this(context, fep, false, btr);
    }

    public void vDE() {
        feP fep = this.Is;
        if (fep != null) {
            int aqf = fep.aqf();
            int vDE2 = uQ.EM().vDE(aqf);
            int Eq2 = ID.Eq(uQ.Is());
            if (vDE2 == 1) {
                this.Dv = sp.EM(Eq2);
            } else if (vDE2 == 2) {
                this.Dv = sp.eV(Eq2) || sp.EM(Eq2) || sp.rJU(Eq2);
            } else if (vDE2 == 3) {
                this.Dv = false;
            } else if (vDE2 == 4) {
                this.Bm = true;
            } else if (vDE2 == 5) {
                this.Dv = sp.EM(Eq2) || sp.rJU(Eq2);
            }
            if (this.ySz) {
                this.EM = false;
            } else if (!this.eV || !Xfp.vDE(this.eAq)) {
                this.EM = uQ.EM().vDE(String.valueOf(aqf));
            }
            if ("open_ad".equals(this.eAq)) {
                this.Dv = true;
                this.EM = true;
            }
            if (Xfp.vDE(this.eAq)) {
                this.EM = true;
            }
            Eq eq = this.vDE;
            if (eq != null) {
                eq.EM(this.Dv);
            }
            this.eV = true;
        }
    }

    public rJU(@NonNull Context context, @NonNull feP fep, boolean z, String str, boolean z2, boolean z3, bTR btr) {
        super(context);
        this.Dv = true;
        this.EM = true;
        this.ySz = false;
        this.eV = false;
        this.DaZ = true;
        this.SSI = false;
        this.hi = true;
        this.PLq = true;
        this.eAq = "embeded_ad";
        this.vZ = 50;
        this.zN = true;
        this.vW = false;
        this.by = new zN(Bm.vDE().getLooper(), this);
        this.jT = false;
        this.Zgl = Build.MODEL;
        this.Bm = false;
        this.sWS = true;
        this.Ki = new AtomicBoolean(false);
        this.oGK = new Runnable() {
            public void run() {
                rJU rju = rJU.this;
                rju.Is(rju.Tf, rJU.HO.intValue());
            }
        };
        this.qE = new AtomicBoolean(false);
        this.OD = new ViewTreeObserver.OnScrollChangedListener() {
            public void onScrollChanged() {
                rJU.this.ID();
            }
        };
        try {
            if (fep.nwm()) {
                this.Xfp = ((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(0)).cWbN6pumKk();
            }
        } catch (Throwable unused) {
        }
        if (btr != null) {
            this.rJU = btr;
        }
        this.eAq = str;
        this.uQ = context;
        this.Is = fep;
        this.ySz = z;
        setContentDescription("NativeVideoTsView");
        this.SSI = z2;
        this.hi = z3;
        vDE();
        eV();
    }

    public void Is(long j, int i) {
        C3792Wja3o2vx62 wja3o2vx62 = this.Ayh;
        if (wja3o2vx62 != null) {
            wja3o2vx62.j_();
        }
    }

    public void Is(long j, long j2) {
        C3792Wja3o2vx62 wja3o2vx62 = this.Ayh;
        if (wja3o2vx62 != null) {
            wja3o2vx62.Is(j, j2);
        }
    }

    private View Is(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        new FrameLayout.LayoutParams(-1, -1).gravity = 17;
        frameLayout.setVisibility(8);
        this.ID = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams);
        frameLayout.addView(frameLayout2);
        this.Eq = frameLayout2;
        View view = new View(context);
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(view);
        this.sp = view;
        return frameLayout;
    }

    private RelativeLayout vDE(Context context) {
        com.bytedance.sdk.openadsdk.core.eV.bTR btr = new com.bytedance.sdk.openadsdk.core.eV.bTR(context);
        btr.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        btr.setVisibility(8);
        EM em = new EM(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        em.setLayoutParams(layoutParams);
        em.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.Da = em;
        EM em2 = new EM(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        em2.setLayoutParams(layoutParams2);
        em2.setVisibility(8);
        em2.setBackground(iEF.Eq(context, "tt_new_play_video"));
        this.nO = em2;
        btr.addView(em);
        btr.addView(em2);
        return btr;
    }

    private void Is(View view, ViewGroup viewGroup, View view2) {
        int indexOfChild = viewGroup.indexOfChild(view2);
        viewGroup.removeViewInLayout(view2);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
    }

    public boolean Is(long j, boolean z, boolean z2) {
        boolean z3 = false;
        this.ID.setVisibility(0);
        this.aW = j;
        if (!Tf()) {
            return true;
        }
        this.vDE.Is(false);
        feP fep = this.Is;
        if (!(fep == null || fep.Zs() == null)) {
            com.bytedance.sdk.openadsdk.core.eAq.Is.vDE Is2 = feP.Is(((C3820Wja3o2vx62) CacheDirFactory.getICacheDir(this.Is.sEn())).Wja3o2vx62(), this.Is);
            Is2.vDE(this.Is.GVh());
            Is2.vDE(this.ID.getWidth());
            Is2.Eq(this.ID.getHeight());
            Is2.Eq(this.Is.TO());
            Is2.Is(j);
            Is2.Is(VH());
            Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
            if (z2) {
                this.vDE.vDE((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
                return true;
            }
            z3 = this.vDE.Is((com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) Is2);
        }
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (((i > 0 && !z && !z2) || (i > 0 && z)) && this.vDE != null) {
            sWS.Is is = new sWS.Is();
            is.vDE(this.vDE.rJU());
            is.EM(this.vDE.VH());
            is.Eq(this.vDE.bTR());
            com.bytedance.sdk.openadsdk.EM.eV.Is.Is.vDE(this.vDE.eAq(), is);
        }
        return z3;
    }

    public void vDE(boolean z) {
        Eq eq = this.vDE;
        if (eq != null) {
            eq.vDE(z);
            eV feP2 = this.vDE.eAq();
            if (feP2 != null) {
                feP2.vDE();
                View Eq2 = feP2.Eq();
                if (Eq2 != null) {
                    if (Eq2.getParent() != null) {
                        ((ViewGroup) Eq2.getParent()).removeView(Eq2);
                    }
                    Eq2.setVisibility(0);
                    addView(Eq2);
                    feP2.Is(this.Is, new WeakReference(this.uQ), false);
                }
            }
        }
    }

    public void Is(Message message) {
        if (message.what == 1) {
            Xfp();
        }
    }

    /* access modifiers changed from: private */
    public void Is(boolean z, int i) {
        if (this.Is != null && this.vDE != null) {
            boolean SSI2 = SSI();
            hi();
            if (SSI2 && this.vDE.vZ()) {
                this.vDE.vZ();
                vDE(true);
                EM();
            } else if (!z || !this.DaZ || this.vDE.vZ() || this.vDE.iEF()) {
                if (this.vDE.PLq() != null && this.vDE.PLq().rJU()) {
                    this.vDE.vDE();
                    Is(true);
                    C3792Wja3o2vx62 wja3o2vx62 = this.Ayh;
                    if (wja3o2vx62 != null) {
                        wja3o2vx62.h_();
                    }
                }
            } else if (this.vDE.PLq() == null || !this.vDE.PLq().bTR()) {
                if (this.Dv && this.vDE.PLq() == null) {
                    if (!this.Ki.get()) {
                        this.Ki.set(true);
                    }
                    this.qE.set(false);
                    feP();
                }
            } else if (this.Dv || i == 1) {
                Eq eq = this.vDE;
                if (eq != null) {
                    Is(eq.Xfp(), "changeVideoStatus");
                }
                if ("ALP-AL00".equals(this.Zgl)) {
                    this.vDE.Eq();
                } else {
                    if (!VH.vDE().uQ()) {
                        SSI2 = true;
                    }
                    this.vDE.bTR(SSI2);
                }
                Is(false);
                C3792Wja3o2vx62 wja3o2vx622 = this.Ayh;
                if (wja3o2vx622 != null) {
                    wja3o2vx622.i_();
                }
            }
        }
    }

    public void Is(boolean z, String str) {
        if (Xfp.vDE(this.eAq)) {
            z = true;
        }
        this.EM = z;
        Eq eq = this.vDE;
        if (eq != null) {
            eq.Is(z, str);
        }
    }

    public void Is(int i) {
        vDE();
    }

    public void Is(boolean z) {
        if (this.VH == null) {
            this.VH = new ImageView(getContext());
            if (VH.vDE().ID() != null) {
                this.VH.setImageBitmap(VH.vDE().ID());
            } else {
                this.VH.setImageResource(iEF.EM(uQ.Is(), "tt_new_play_video"));
            }
            this.VH.setScaleType(ImageView.ScaleType.FIT_XY);
            int vDE2 = Ayh.vDE(getContext(), (float) this.vZ);
            int vDE3 = Ayh.vDE(getContext(), 10.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(vDE2, vDE2);
            layoutParams.gravity = 17;
            layoutParams.rightMargin = vDE3;
            layoutParams.bottomMargin = vDE3;
            this.ID.addView(this.VH, layoutParams);
            this.VH.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    rJU.this.sWS();
                }
            });
        }
        if (z) {
            this.VH.setVisibility(0);
        } else {
            this.VH.setVisibility(8);
        }
    }

    public com.bytedance.sdk.openadsdk.core.PLq.rJU Is(List<Pair<View, FriendlyObstructionPurpose>> list) {
        Eq eq = this.vDE;
        if (eq instanceof Eq) {
            return eq.Is((View) this, list);
        }
        return null;
    }

    private void Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq) {
        try {
            if (this.Is.nwm()) {
                eq.Is(this.Xfp);
            }
        } catch (Throwable unused) {
        }
    }
}
