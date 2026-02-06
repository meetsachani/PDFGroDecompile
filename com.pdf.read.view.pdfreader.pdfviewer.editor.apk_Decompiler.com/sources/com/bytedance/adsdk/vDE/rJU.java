package com.bytedance.adsdk.vDE;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.vDE.bTR;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import org.json.JSONArray;

public class rJU extends ImageView {
    private static final String Is = "rJU";
    /* access modifiers changed from: private */
    public static final PLq<Throwable> vDE = new PLq<Throwable>() {
        public void Is(Throwable th) {
            com.bytedance.adsdk.vDE.rJU.rJU.Is(th);
        }
    };
    private final Set<Object> Bm = new HashSet();
    private String Da;
    /* access modifiers changed from: private */
    public int DaZ;
    /* access modifiers changed from: private */
    public Handler Dv;
    private final PLq<Throwable> EM = new PLq<Throwable>() {
        public void Is(Throwable th) {
            if (rJU.this.rJU != 0) {
                rJU rju = rJU.this;
                rju.setImageResource(rju.rJU);
            }
            (rJU.this.eV == null ? rJU.vDE : rJU.this.eV).Is(th);
        }
    };
    private final PLq<bTR> Eq = new PLq<bTR>() {
        public void Is(bTR btr) {
            rJU.this.setComposition(btr);
        }
    };
    /* access modifiers changed from: private */
    public int HO;
    /* access modifiers changed from: private */
    public int ID = 0;
    private boolean PLq = false;
    /* access modifiers changed from: private */
    public String SSI;
    private int VH;
    /* access modifiers changed from: private */
    public int Xfp;
    private bTR YWK;
    /* access modifiers changed from: private */
    public vDE aW;
    /* access modifiers changed from: private */
    public final VH bTR = new VH();
    /* access modifiers changed from: private */
    public boolean eAq = true;
    /* access modifiers changed from: private */
    public PLq<Throwable> eV;
    /* access modifiers changed from: private */
    public com.bytedance.adsdk.vDE.Eq.Eq.Eq feP;
    /* access modifiers changed from: private */
    public JSONArray hi;
    /* access modifiers changed from: private */
    public int iEF;
    private boolean nO = false;
    /* access modifiers changed from: private */
    public int rJU = 0;
    private vZ<bTR> sWS;
    private final Handler uQ = new Handler(Looper.getMainLooper());
    /* access modifiers changed from: private */
    public Is vW;
    private final Set<EM> vZ = new HashSet();
    /* access modifiers changed from: private */
    public long ySz = 0;
    private final Runnable zN = new Runnable() {
        public void run() {
            Log.i("TMe", "--==--- timer callback, timer: " + rJU.this.HO + ", " + rJU.this.iEF);
            if (rJU.this.HO > rJU.this.iEF) {
                rJU.ID(rJU.this);
                com.bytedance.adsdk.vDE.Eq.Eq.Eq Dv = rJU.this.feP;
                StringBuilder sb = new StringBuilder();
                sb.append(rJU.this.HO);
                Dv.Is(sb.toString());
                rJU.this.invalidate();
                rJU.this.sWS();
                return;
            }
            if (rJU.this.Xfp < 0 || rJU.this.DaZ < 0) {
                Log.i("TMe", "--==--- timer end, frame invalid: " + rJU.this.Xfp + "," + rJU.this.DaZ);
            } else {
                Log.i("TMe", "--==--- timer end, play anim, startframe: " + rJU.this.Xfp);
                rJU.this.Is();
                rJU rju = rJU.this;
                rju.setFrame(rju.Xfp);
                rJU.this.Is((ValueAnimator.AnimatorUpdateListener) new ValueAnimator.AnimatorUpdateListener() {
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (rJU.this.getFrame() >= rJU.this.DaZ - 1 && rJU.this.getFrame() < rJU.this.DaZ + 2) {
                            Log.i("TMe", "--==--- timer end, play anim, endframe: " + rJU.this.DaZ);
                            rJU.this.vDE((ValueAnimator.AnimatorUpdateListener) this);
                            rJU.this.rJU();
                        }
                    }
                });
            }
            if ((!TextUtils.isEmpty(rJU.this.SSI) || (rJU.this.hi != null && rJU.this.hi.length() > 0)) && rJU.this.aW != null) {
                vDE unused = rJU.this.aW;
                String unused2 = rJU.this.SSI;
                JSONArray unused3 = rJU.this.hi;
            }
        }
    };

    /* renamed from: com.bytedance.adsdk.vDE.rJU$5  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                android.widget.ImageView$ScaleType[] r0 = android.widget.ImageView.ScaleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER_INSIDE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0028 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0033 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.vDE.rJU.AnonymousClass5.<clinit>():void");
        }
    }

    public enum EM {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public static class Eq extends View.BaseSavedState {
        public static final Parcelable.Creator<Eq> CREATOR = new Parcelable.Creator<Eq>() {
            /* renamed from: Is */
            public Eq createFromParcel(Parcel parcel) {
                return new Eq(parcel);
            }

            /* renamed from: Is */
            public Eq[] newArray(int i) {
                return new Eq[i];
            }
        };
        boolean EM;
        float Eq;
        String Is;
        int bTR;
        String eV;
        int rJU;
        int vDE;

        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.Is);
            parcel.writeFloat(this.Eq);
            parcel.writeInt(this.EM ? 1 : 0);
            parcel.writeString(this.eV);
            parcel.writeInt(this.rJU);
            parcel.writeInt(this.bTR);
        }

        public Eq(Parcelable parcelable) {
            super(parcelable);
        }

        private Eq(Parcel parcel) {
            super(parcel);
            this.Is = parcel.readString();
            this.Eq = parcel.readFloat();
            this.EM = parcel.readInt() != 1 ? false : true;
            this.eV = parcel.readString();
            this.rJU = parcel.readInt();
            this.bTR = parcel.readInt();
        }
    }

    public interface Is {
    }

    public interface vDE {
    }

    public rJU(Context context) {
        super(context);
        Da();
    }

    public static /* synthetic */ int ID(rJU rju) {
        int i = rju.HO;
        rju.HO = i - 1;
        return i;
    }

    public static /* synthetic */ int eV(rJU rju) {
        int i = rju.ID;
        rju.ID = i + 1;
        return i;
    }

    /* access modifiers changed from: private */
    public bTR.Is getGlobalConfig() {
        bTR SSI2;
        VH vh = this.bTR;
        if (vh == null || (SSI2 = vh.SSI()) == null) {
            return null;
        }
        return SSI2.PLq();
    }

    private bTR.vDE getGlobalEvent() {
        bTR SSI2;
        VH vh = this.bTR;
        if (vh == null || (SSI2 = vh.SSI()) == null) {
            return null;
        }
        return SSI2.nO();
    }

    /* access modifiers changed from: private */
    public String getPlayDelayedELExpressTimeS() {
        bTR SSI2;
        VH vh = this.bTR;
        if (vh == null || (SSI2 = vh.SSI()) == null) {
            return null;
        }
        return SSI2.VH();
    }

    private void setCompositionTask(vZ<bTR> vZVar) {
        this.vZ.add(EM.SET_ANIMATION);
        uQ();
        vZ();
        this.sWS = vZVar.Is(this.Eq).Eq(this.EM);
    }

    public boolean getClipToCompositionBounds() {
        return this.bTR.Eq();
    }

    public bTR getComposition() {
        return this.YWK;
    }

    public long getDuration() {
        bTR btr = this.YWK;
        if (btr != null) {
            return (long) btr.eV();
        }
        return 0;
    }

    public int getFrame() {
        return this.bTR.Dv();
    }

    public String getImageAssetsFolder() {
        return this.bTR.EM();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.bTR.eV();
    }

    public float getMaxFrame() {
        return this.bTR.sWS();
    }

    public float getMinFrame() {
        return this.bTR.Bm();
    }

    public ID getPerformanceTracker() {
        return this.bTR.Da();
    }

    public float getProgress() {
        return this.bTR.aW();
    }

    public Dv getRenderMode() {
        return this.bTR.rJU();
    }

    public int getRepeatCount() {
        return this.bTR.feP();
    }

    public int getRepeatMode() {
        return this.bTR.ySz();
    }

    public float getSpeed() {
        return this.bTR.YWK();
    }

    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof VH) && ((VH) drawable).rJU() == Dv.SOFTWARE) {
            this.bTR.invalidateSelf();
        }
    }

    public void invalidateDrawable(Drawable drawable) {
        Drawable drawable2 = getDrawable();
        VH vh = this.bTR;
        if (drawable2 == vh) {
            super.invalidateDrawable(vh);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.PLq) {
            this.bTR.PLq();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        YWK();
        Handler handler = this.Dv;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        Eq();
        vDE();
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof Eq)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Eq eq = (Eq) parcelable;
        super.onRestoreInstanceState(eq.getSuperState());
        this.Da = eq.Is;
        Set<EM> set = this.vZ;
        EM em = EM.SET_ANIMATION;
        if (!set.contains(em) && !TextUtils.isEmpty(this.Da)) {
            setAnimation(this.Da);
        }
        this.VH = eq.vDE;
        if (!this.vZ.contains(em) && (i = this.VH) != 0) {
            setAnimation(i);
        }
        if (!this.vZ.contains(EM.SET_PROGRESS)) {
            Is(eq.Eq, false);
        }
        if (!this.vZ.contains(EM.PLAY_OPTION) && eq.EM) {
            Is();
        }
        if (!this.vZ.contains(EM.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(eq.eV);
        }
        if (!this.vZ.contains(EM.SET_REPEAT_MODE)) {
            setRepeatMode(eq.rJU);
        }
        if (!this.vZ.contains(EM.SET_REPEAT_COUNT)) {
            setRepeatCount(eq.bTR);
        }
    }

    public Parcelable onSaveInstanceState() {
        Eq eq = new Eq(super.onSaveInstanceState());
        eq.Is = this.Da;
        eq.vDE = this.VH;
        eq.Eq = this.bTR.aW();
        eq.EM = this.bTR.iEF();
        eq.eV = this.bTR.EM();
        eq.rJU = this.bTR.ySz();
        eq.bTR = this.bTR.feP();
        return eq;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int[][] iArr;
        com.bytedance.adsdk.vDE.Eq.Eq.Is Is2 = Is(motionEvent);
        if (Is2 != null) {
            String VH2 = Is2.VH();
            if (!(Is2 instanceof com.bytedance.adsdk.vDE.Eq.Eq.vDE)) {
                if (VH2 != null && VH2.startsWith("CSJCLOSE")) {
                    YWK();
                }
                nO Is3 = Is(Is2.eV());
                if (Is3 != null && motionEvent.getAction() == 1) {
                    Is(VH2, Is3.eV(), Is3.bTR());
                    int[][] rJU2 = Is3.rJU();
                    if (rJU2 != null) {
                        Is(rJU2);
                    } else if (!(getGlobalEvent() == null || (iArr = getGlobalEvent().vDE) == null)) {
                        Is(iArr);
                    }
                }
                if (VH2 == null || !VH2.startsWith("CSJNTP")) {
                    return super.onTouchEvent(motionEvent);
                }
                return false;
            } else if (getGlobalConfig() == null || getGlobalConfig().Is != 1) {
                return super.onTouchEvent(motionEvent);
            } else {
                return false;
            }
        } else if (getGlobalConfig() == null || getGlobalConfig().Is != 1) {
            return super.onTouchEvent(motionEvent);
        } else {
            return false;
        }
    }

    public void setAnimation(int i) {
        this.VH = i;
        this.Da = null;
        setCompositionTask(Is(i));
    }

    public void setAnimationFromJson(String str) {
        Is(str, (String) null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.eAq ? Da.Is(getContext(), str) : Da.Is(getContext(), str, (String) null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.bTR.eV(z);
    }

    public void setCacheComposition(boolean z) {
        this.eAq = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        this.bTR.Is(z);
    }

    public void setComposition(bTR btr) {
        if (eV.Is) {
            Log.v(Is, "Set Composition \n".concat(String.valueOf(btr)));
        }
        this.bTR.setCallback(this);
        this.YWK = btr;
        this.nO = true;
        boolean Is2 = this.bTR.Is(btr, getContext().getApplicationContext());
        this.nO = false;
        if (getDrawable() != this.bTR || Is2) {
            if (!Is2) {
                ID();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<Object> it2 = this.Bm.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.bTR.bTR(str);
    }

    public void setFailureListener(PLq<Throwable> pLq) {
        this.eV = pLq;
    }

    public void setFallbackResource(int i) {
        this.rJU = i;
    }

    public void setFontAssetDelegate(Eq eq) {
        this.bTR.Is(eq);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.bTR.Is(map);
    }

    public void setFrame(int i) {
        this.bTR.Eq(i);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.bTR.bTR(z);
    }

    public void setImageAssetDelegate(EM em) {
        this.bTR.Is(em);
    }

    public void setImageAssetsFolder(String str) {
        this.bTR.Is(str);
    }

    public void setImageBitmap(Bitmap bitmap) {
        vZ();
        super.setImageBitmap(bitmap);
    }

    public void setImageDrawable(Drawable drawable) {
        vZ();
        super.setImageDrawable(drawable);
    }

    public void setImageResource(int i) {
        vZ();
        super.setImageResource(i);
    }

    public void setLottieAnimListener(Is is) {
        this.vW = is;
    }

    public void setLottieClicklistener(vDE vde) {
        this.aW = vde;
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.bTR.vDE(z);
    }

    public void setMaxFrame(int i) {
        this.bTR.vDE(i);
    }

    public void setMaxProgress(float f) {
        this.bTR.vDE(f);
    }

    public void setMinAndMaxFrame(String str) {
        this.bTR.EM(str);
    }

    public void setMinFrame(int i) {
        this.bTR.Is(i);
    }

    public void setMinProgress(float f) {
        this.bTR.Is(f);
    }

    public void setOutlineMasksAndMattes(boolean z) {
        this.bTR.EM(z);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.bTR.Eq(z);
    }

    public void setProgress(float f) {
        Is(f, true);
    }

    public void setRenderMode(Dv dv) {
        this.bTR.Is(dv);
    }

    public void setRepeatCount(int i) {
        this.vZ.add(EM.SET_REPEAT_COUNT);
        this.bTR.eV(i);
    }

    public void setRepeatMode(int i) {
        this.vZ.add(EM.SET_REPEAT_MODE);
        this.bTR.EM(i);
    }

    public void setSafeMode(boolean z) {
        this.bTR.rJU(z);
    }

    public void setSpeed(float f) {
        this.bTR.Eq(f);
    }

    public void setTextDelegate(ySz ysz) {
        this.bTR.Is(ysz);
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.bTR.Da(z);
    }

    public void setView(View view) {
        this.bTR.Is(view);
    }

    public void unscheduleDrawable(Drawable drawable) {
        VH vh;
        if (!this.nO && drawable == (vh = this.bTR) && vh.HO()) {
            rJU();
        } else if (!this.nO && (drawable instanceof VH)) {
            VH vh2 = (VH) drawable;
            if (vh2.HO()) {
                vh2.zN();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* access modifiers changed from: private */
    public void Bm() {
        VH vh;
        int i;
        int i2;
        final int i3;
        if (this.YWK != null && (vh = this.bTR) != null) {
            ySz Xfp2 = vh.Xfp();
            bTR.Eq Da2 = this.YWK.Da();
            if (Da2 != null && Xfp2 != null) {
                final int i4 = Da2.Is;
                if (i4 < 0) {
                    Log.i("TMe", "--==--- timer fail, ke is invalid: ".concat(String.valueOf(i4)));
                    return;
                }
                int[] iArr = Da2.eV;
                final int i5 = -1;
                if (iArr == null || iArr.length < 2) {
                    i2 = -1;
                    i = -1;
                } else {
                    i = iArr[0];
                    i2 = iArr[1];
                }
                String Is2 = Xfp2.Is(Da2.Eq);
                String Is3 = Xfp2.Is(Da2.EM);
                try {
                    i3 = Integer.parseInt(Is2);
                    try {
                        i5 = Integer.parseInt(Is3);
                    } catch (NumberFormatException unused) {
                    }
                } catch (NumberFormatException unused2) {
                    i3 = -1;
                }
                Log.i("TMe", "--==--- prepare timer, startS: " + i3 + ", lenS: " + i5);
                if (!TextUtils.isEmpty(Da2.vDE)) {
                    Log.i("TMe", "--==--- timer, id:" + Da2.vDE);
                    com.bytedance.adsdk.vDE.Eq.Eq.Eq Eq2 = Eq(Da2.vDE);
                    if (Eq2 != null) {
                        Log.i("TMe", "--==--- timer success");
                        this.SSI = Da2.rJU;
                        this.hi = Da2.bTR;
                        this.feP = Eq2;
                        this.HO = i3;
                        this.iEF = i3 - i5;
                        this.Xfp = i;
                        this.DaZ = i2;
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.HO);
                        Eq2.Is(sb.toString());
                        Is((ValueAnimator.AnimatorUpdateListener) new ValueAnimator.AnimatorUpdateListener() {
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                if (rJU.this.getFrame() >= i4 - 1 && rJU.this.getFrame() < i4 + 2) {
                                    Log.i("TMe", "--==--- enter timer point, frame: " + rJU.this.getFrame());
                                    rJU.this.vDE((ValueAnimator.AnimatorUpdateListener) this);
                                    if (i3 < 0 || i5 < 0) {
                                        Log.i("TMe", "--==--- enter timer callback, NOT start timer");
                                    } else {
                                        Log.i("TMe", "--==--- enter timer callback, start timer");
                                        rJU.this.sWS();
                                    }
                                    rJU.this.rJU();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                Log.i("TMe", "--==--- timer fail, id is invalid: " + Da2.vDE);
            }
        }
    }

    private void Da() {
        boolean z = false;
        setSaveEnabled(false);
        this.eAq = true;
        setFallbackResource(0);
        setImageAssetsFolder("");
        Is(0.0f, false);
        Is(false, getContext().getApplicationContext());
        setIgnoreDisabledSystemAnimations(false);
        VH vh = this.bTR;
        if (com.bytedance.adsdk.vDE.rJU.rJU.Is(getContext()) != 0.0f) {
            z = true;
        }
        vh.Is(Boolean.valueOf(z));
        VH();
        nO();
        eAq();
    }

    private void EM(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 >= f || f4 >= f2) {
            if (f3 / f4 >= f / f2) {
                float f5 = f / f3;
                matrix.preScale(f5, f5);
                matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
                return;
            }
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        } else if (f3 / f4 >= f / f2) {
            float f7 = f / f3;
            matrix.preScale(f7, f7);
            matrix.postTranslate(0.0f, (f2 - (f4 * f7)) / 2.0f);
        } else {
            float f8 = f2 / f4;
            matrix.preScale(f8, f8);
            matrix.postTranslate((f - (f3 * f8)) / 2.0f, 0.0f);
        }
    }

    private void Eq(Matrix matrix, float f, float f2, float f3, float f4) {
        matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
    }

    private void ID() {
        boolean EM2 = EM();
        setImageDrawable((Drawable) null);
        setImageDrawable(this.bTR);
        if (EM2) {
            this.bTR.vZ();
        }
    }

    /* access modifiers changed from: private */
    public void PLq() {
        final bTR.Is globalConfig = getGlobalConfig();
        if (globalConfig != null && globalConfig.eV > 0) {
            if (!TextUtils.isEmpty(globalConfig.rJU) || globalConfig.bTR != null) {
                int i = globalConfig.eV;
                if (((float) i) > getMaxFrame()) {
                    i = (int) getMaxFrame();
                }
                final float maxFrame = ((float) i) / getMaxFrame();
                Is((ValueAnimator.AnimatorUpdateListener) new ValueAnimator.AnimatorUpdateListener() {
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        if ((animatedValue instanceof Float) && ((Float) animatedValue).floatValue() >= maxFrame) {
                            rJU.this.vDE((ValueAnimator.AnimatorUpdateListener) this);
                            if (rJU.this.aW != null) {
                                vDE unused = rJU.this.aW;
                            }
                        }
                    }
                });
            }
        }
    }

    private void VH() {
        Is((Animator.AnimatorListener) new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                rJU.this.vDE((Animator.AnimatorListener) this);
                rJU.this.Bm();
                rJU.this.PLq();
            }
        });
    }

    private void YWK() {
        this.uQ.removeCallbacksAndMessages((Object) null);
    }

    private void eAq() {
        Is((Animator.AnimatorListener) new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                ySz Xfp;
                final long elapsedRealtime = SystemClock.elapsedRealtime() - rJU.this.ySz;
                rJU.this.vDE((Animator.AnimatorListener) this);
                String PLq = rJU.this.getPlayDelayedELExpressTimeS();
                if (!TextUtils.isEmpty(PLq) && (Xfp = rJU.this.bTR.Xfp()) != null) {
                    try {
                        int parseInt = Integer.parseInt(Xfp.Is(PLq)) * 1000;
                        if (rJU.this.ySz > 0) {
                            long nO = (rJU.this.ySz + ((long) parseInt)) - SystemClock.elapsedRealtime();
                            Log.i("TMe", "--==-- lottie delayed time: ".concat(String.valueOf(nO)));
                            if (nO > 0) {
                                rJU.this.rJU();
                                rJU.this.setVisibility(8);
                                if (rJU.this.Dv == null) {
                                    Handler unused = rJU.this.Dv = new Handler(Looper.getMainLooper());
                                }
                                rJU.this.Dv.removeCallbacksAndMessages((Object) null);
                                rJU.this.Dv.postDelayed(new Runnable() {
                                    public void run() {
                                        Log.i("TMe", "--==-- lottie real start play");
                                        rJU.this.setVisibility(0);
                                        rJU.this.Is();
                                        rJU.this.Is(elapsedRealtime);
                                    }
                                }, nO);
                                return;
                            }
                        }
                    } catch (NumberFormatException unused2) {
                    }
                }
                rJU.this.Is(elapsedRealtime);
            }
        });
    }

    private void nO() {
        Is((ValueAnimator.AnimatorUpdateListener) new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i;
                Object animatedValue = valueAnimator.getAnimatedValue();
                if ((animatedValue instanceof Float) && ((Float) animatedValue).floatValue() >= 0.98f) {
                    rJU.eV(rJU.this);
                    bTR.Is rJU = rJU.this.getGlobalConfig();
                    if (rJU == null || (i = rJU.EM) <= 0 || i <= rJU.this.ID) {
                        rJU.this.vDE((ValueAnimator.AnimatorUpdateListener) this);
                        if (rJU.this.vW != null) {
                            Is unused = rJU.this.vW;
                            return;
                        }
                        return;
                    }
                    rJU.this.Bm();
                    rJU.this.Is();
                    rJU.this.setProgress(0.0f);
                }
            }
        });
    }

    /* access modifiers changed from: private */
    public void sWS() {
        this.uQ.postDelayed(this.zN, 1000);
    }

    private void uQ() {
        this.YWK = null;
        this.bTR.nO();
    }

    private void vDE(RectF rectF, RectF rectF2) {
        float width = (float) getWidth();
        float height = (float) getHeight();
        float width2 = (float) this.bTR.getBounds().width();
        float height2 = (float) this.bTR.getBounds().height();
        if (width != 0.0f && height != 0.0f && width2 != 0.0f && height2 != 0.0f) {
            Matrix matrix = new Matrix();
            int i = AnonymousClass5.Is[getScaleType().ordinal()];
            if (i == 1) {
                Is(matrix, width, height, width2, height2);
            } else if (i == 2) {
                vDE(matrix, width, height, width2, height2);
            } else if (i == 3) {
                Eq(matrix, width, height, width2, height2);
            } else if (i == 4) {
                EM(matrix, width, height, width2, height2);
            }
            matrix.mapRect(rectF, rectF2);
        }
    }

    private void vZ() {
        vZ<bTR> vZVar = this.sWS;
        if (vZVar != null) {
            vZVar.vDE(this.Eq);
            this.sWS.EM(this.EM);
        }
    }

    public void eV() {
        this.vZ.add(EM.PLAY_OPTION);
        this.bTR.hi();
    }

    public void rJU() {
        this.PLq = false;
        this.bTR.zN();
    }

    public void setMaxFrame(String str) {
        this.bTR.Eq(str);
    }

    public void setMinFrame(String str) {
        this.bTR.vDE(str);
    }

    private com.bytedance.adsdk.vDE.Eq.Eq.Eq Eq(String str) {
        com.bytedance.adsdk.vDE.Eq.Eq.vDE vDE2;
        VH vh = this.bTR;
        if (vh == null || (vDE2 = vh.vDE()) == null) {
            return null;
        }
        return Is(vDE2, str);
    }

    /* access modifiers changed from: private */
    public void Is(long j) {
        Map<String, Object> map;
        bTR.Is globalConfig = getGlobalConfig();
        if (this.vW != null) {
            HashMap hashMap = new HashMap();
            hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j));
            if (globalConfig != null && (map = globalConfig.vDE) != null && !map.isEmpty()) {
                hashMap.putAll(globalConfig.vDE);
            }
        }
    }

    public void setAnimation(String str) {
        this.Da = str;
        this.VH = 0;
        setCompositionTask(vDE(str));
    }

    public void Eq() {
        this.bTR.ID();
    }

    private nO Is(String str) {
        VH vh;
        bTR SSI2;
        Map<String, nO> YWK2;
        if (TextUtils.isEmpty(str) || (vh = this.bTR) == null || (SSI2 = vh.SSI()) == null || (YWK2 = SSI2.YWK()) == null) {
            return null;
        }
        return YWK2.get(str);
    }

    public boolean EM() {
        return this.bTR.HO();
    }

    private void vDE(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 < f && f4 < f2) {
            matrix.postTranslate((f - f3) / 2.0f, (f2 - f4) / 2.0f);
        } else if (f3 / f4 >= f / f2) {
            float f5 = f / f3;
            matrix.preScale(f5, f5);
            matrix.postTranslate(0.0f, (f2 - (f4 * f5)) / 2.0f);
        } else {
            float f6 = f2 / f4;
            matrix.preScale(f6, f6);
            matrix.postTranslate((f - (f3 * f6)) / 2.0f, 0.0f);
        }
    }

    private void Is(int[][] iArr) {
        if (iArr != null && iArr.length != 0) {
            try {
                int[] iArr2 = iArr[0];
                int i = iArr2[0];
                final int i2 = iArr2[1];
                if (i >= 0 && i2 >= 0) {
                    Log.i("TMe", "--==--- inel enter, play anim, startframe: ".concat(String.valueOf(i)));
                    YWK();
                    Is();
                    setFrame(i);
                    Is((ValueAnimator.AnimatorUpdateListener) new ValueAnimator.AnimatorUpdateListener() {
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            if (rJU.this.getFrame() >= i2 - 1 && rJU.this.getFrame() < i2 + 2) {
                                Log.i("TMe", "--==--- inel enter, play anim end, endframe: " + i2 + ", realFrame: " + rJU.this.getFrame());
                                rJU.this.vDE((ValueAnimator.AnimatorUpdateListener) this);
                                rJU.this.rJU();
                            }
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        }
    }

    private vZ<bTR> vDE(final String str) {
        if (isInEditMode()) {
            return new vZ<>(new Callable<eAq<bTR>>() {
                /* renamed from: Is */
                public eAq<bTR> call() throws Exception {
                    return rJU.this.eAq ? Da.Eq(rJU.this.getContext(), str) : Da.Eq(rJU.this.getContext(), str, (String) null);
                }
            }, true);
        }
        return this.eAq ? Da.vDE(getContext(), str) : Da.vDE(getContext(), str, (String) null);
    }

    public void vDE(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.bTR.vDE(animatorUpdateListener);
    }

    private void Is(String str, String str2, JSONArray jSONArray) {
        bTR.vDE globalEvent = getGlobalEvent();
        if (!(globalEvent == null || str == null)) {
            if (TextUtils.isEmpty(str2) && !str.contains("CSJNO")) {
                str2 = globalEvent.Is;
            }
            if ((jSONArray == null || jSONArray.length() <= 0) && !str.contains("CSJLELNO")) {
                jSONArray = globalEvent.Eq;
            }
        }
        if (TextUtils.isEmpty(str2) && jSONArray != null) {
            jSONArray.length();
        }
    }

    public void vDE() {
        this.bTR.uQ();
    }

    public void vDE(Animator.AnimatorListener animatorListener) {
        this.bTR.vDE(animatorListener);
    }

    private com.bytedance.adsdk.vDE.Eq.Eq.Is Is(MotionEvent motionEvent) {
        com.bytedance.adsdk.vDE.Eq.Eq.vDE vDE2;
        VH vh = this.bTR;
        if (vh == null || (vDE2 = vh.vDE()) == null) {
            return null;
        }
        return Is(vDE2, motionEvent);
    }

    private com.bytedance.adsdk.vDE.Eq.Eq.Is Is(com.bytedance.adsdk.vDE.Eq.Eq.vDE vde, MotionEvent motionEvent) {
        com.bytedance.adsdk.vDE.Eq.Eq.Is Is2;
        for (com.bytedance.adsdk.vDE.Eq.Eq.Is next : vde.eAq()) {
            if (next instanceof com.bytedance.adsdk.vDE.Eq.Eq.vDE) {
                if (next.Da() && next.rJU() > 0.0f) {
                    RectF rectF = new RectF();
                    next.Is(rectF, next.EM(), true);
                    if (rectF.width() >= 3.0f && rectF.height() >= 3.0f && (Is2 = Is((com.bytedance.adsdk.vDE.Eq.Eq.vDE) next, motionEvent)) != null) {
                        return Is2;
                    }
                }
            } else if (next.Da() && next.rJU() > 0.0f) {
                RectF rectF2 = new RectF();
                VH vh = this.bTR;
                if (vh == null || !vh.bTR()) {
                    RectF rectF3 = new RectF();
                    next.Is(rectF3, next.EM(), true);
                    vDE(rectF2, rectF3);
                } else {
                    next.Is(rectF2, next.EM(), true);
                    RectF vW2 = this.bTR.vW();
                    if (vW2 != null) {
                        Is(rectF2, vW2);
                    }
                }
                if (Is(motionEvent, rectF2)) {
                    return next;
                }
            }
        }
        return null;
    }

    private boolean Is(MotionEvent motionEvent, RectF rectF) {
        if (!(motionEvent == null || rectF == null)) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (x < rectF.left || x > rectF.right || y < rectF.top || y > rectF.bottom) {
                return false;
            }
            return true;
        }
        return false;
    }

    private void Is(RectF rectF, RectF rectF2) {
        float width = (float) getWidth();
        float height = (float) getHeight();
        float width2 = rectF2.width();
        float height2 = rectF2.height();
        if (width != 0.0f && height != 0.0f && width2 != 0.0f && height2 != 0.0f) {
            Matrix matrix = new Matrix();
            int i = AnonymousClass5.Is[getScaleType().ordinal()];
            if (i == 1) {
                Is(matrix, width, height, width2, height2);
            } else if (i == 2) {
                vDE(matrix, width, height, width2, height2);
            } else if (i == 3) {
                Eq(matrix, width, height, width2, height2);
            } else if (i == 4) {
                EM(matrix, width, height, width2, height2);
            }
            matrix.mapRect(rectF);
        }
    }

    private void Is(Matrix matrix, float f, float f2, float f3, float f4) {
        if (f3 / f4 >= f / f2) {
            float f5 = f2 / f4;
            matrix.preScale(f5, f5);
            matrix.postTranslate(-(((f3 * f5) - f) / 2.0f), 0.0f);
            return;
        }
        float f6 = f / f3;
        matrix.preScale(f6, f6);
        matrix.postTranslate(0.0f, -(((f4 * f6) - f2) / 2.0f));
    }

    public void Is(boolean z, Context context) {
        this.bTR.Is(z, context);
    }

    private vZ<bTR> Is(final int i) {
        if (isInEditMode()) {
            return new vZ<>(new Callable<eAq<bTR>>() {
                /* renamed from: Is */
                public eAq<bTR> call() throws Exception {
                    return rJU.this.eAq ? Da.vDE(rJU.this.getContext(), i) : Da.vDE(rJU.this.getContext(), i, (String) null);
                }
            }, true);
        }
        return this.eAq ? Da.Is(getContext(), i) : Da.Is(getContext(), i, (String) null);
    }

    public void Is(String str, String str2) {
        Is((InputStream) new ByteArrayInputStream(str.getBytes()), str2);
    }

    public void Is(InputStream inputStream, String str) {
        setCompositionTask(Da.Is(inputStream, str));
    }

    private com.bytedance.adsdk.vDE.Eq.Eq.Eq Is(com.bytedance.adsdk.vDE.Eq.Eq.vDE vde, String str) {
        for (com.bytedance.adsdk.vDE.Eq.Eq.Is next : vde.eAq()) {
            if (next instanceof com.bytedance.adsdk.vDE.Eq.Eq.vDE) {
                com.bytedance.adsdk.vDE.Eq.Eq.Eq Is2 = Is((com.bytedance.adsdk.vDE.Eq.Eq.vDE) next, str);
                if (Is2 != null) {
                    return Is2;
                }
            } else if (TextUtils.equals(str, next.VH()) && (next instanceof com.bytedance.adsdk.vDE.Eq.Eq.Eq)) {
                return (com.bytedance.adsdk.vDE.Eq.Eq.Eq) next;
            }
        }
        return null;
    }

    public void Is() {
        if (this.ySz == 0) {
            this.ySz = SystemClock.elapsedRealtime();
        }
        this.vZ.add(EM.PLAY_OPTION);
        this.bTR.PLq();
    }

    public void Is(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.bTR.Is(animatorUpdateListener);
    }

    public void Is(Animator.AnimatorListener animatorListener) {
        this.bTR.Is(animatorListener);
    }

    public void Is(boolean z) {
        this.bTR.eV(z ? -1 : 0);
    }

    public Bitmap Is(String str, Bitmap bitmap) {
        return this.bTR.Is(str, bitmap);
    }

    private void Is(float f, boolean z) {
        if (z) {
            this.vZ.add(EM.SET_PROGRESS);
        }
        this.bTR.EM(f);
    }
}
