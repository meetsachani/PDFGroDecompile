package com.airbnb.lottie;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oOoo0.C3176OooO;
import oOOO0O0O.o00oOoo0.C3179OooO0OO;
import oOOO0O0O.o00oOoo0.C3180OooO0Oo;
import oOOO0O0O.o00oOoo0.C3181OooO0o;
import oOOO0O0O.o00oOoo0.C3182OooO0o0;
import oOOO0O0O.o00oOoo0.C3183OooO0oO;
import oOOO0O0O.o00oOoo0.C3184OooO0oo;
import oOOO0O0O.o00oOoo0.C3185OooOO0;
import oOOO0O0O.o00oOoo0.C3186OooOO0O;
import oOOO0O0O.o00oOoo0.C3187OooOO0o;
import oOOO0O0O.o00oOoo0.C3189OooOOO0;
import oOOO0O0O.o00oOoo0.C3191OooOOOo;
import oOOO0O0O.o00oOoo0.C3196OooOo00;
import oOOO0O0O.o00oOoo0.C3202Wja3o2vx62;
import oOOO0O0O.o00oOoo0.C3203cWbN6pumKk;
import oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV;
import oOOO0O0O.o00oo0O.C3254BsUTWEAMAI;
import oOOO0O0O.o00oo0O.C3259SJowARcXwM;
import oOOO0O0O.o00oo0O.C3262eyd3OXAZgV;
import oOOO0O0O.o00oo0O0.C3263HISPj7KHQ7;
import oOOO0O0O.o00oo0O0.C3264Wja3o2vx62;
import oOOO0O0O.o00oo0Oo.C3269OooO00o;
import oOOO0O0O.o00oo0Oo.C3270OooO0O0;
import oOOO0O0O.o00oo0Oo.C3271OooO0OO;
import oOOO0O0O.o00oo0Oo.C3276Wja3o2vx62;
import oOOO0O0O.o00oo0o.C3279BsUTWEAMAI;
import oOOO0O0O.o00oo0o.C3291cWbN6pumKk;
import oOOO0O0O.o00oo0o0.C3295HISPj7KHQ7;
import oOOO0O0O.o00ooO0.C3314eyd3OXAZgV;
import oOOO0O0O.o00ooO00.C3315BsUTWEAMAI;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;
import oOOO0O0O.o00ooO00.C3321OyIbF7L6XB;
import oOOO0O0O.o00ooO00.C3324Wja3o2vx62;
import oOOO0O0O.o00ooO00.C3325cWbN6pumKk;
import oOOO0O0O.o0O0o.C3445OooOO0o;
import oOOO0O0O.o0O0o.OyIbF7L6XB;

public final class Wja3o2vx62 extends Drawable implements Drawable.Callback, Animatable {
    private static final List<String> ALLOWED_REDUCED_MOTION_MARKERS = Arrays.asList(new String[]{"reduced motion", "reduced_motion", "reduced-motion", "reducedmotion"});
    private static final float MAX_DELTA_MS_ASYNC_SET_PROGRESS = 50.0f;
    private static final boolean invalidateSelfOnMainThread = false;
    private static final Executor setProgressExecutor = new ThreadPoolExecutor(0, 2, 35, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new C3315BsUTWEAMAI());
    private int alpha = 255;
    private final C3325cWbN6pumKk animator;
    private AsyncUpdates asyncUpdates;
    private Rect canvasClipBounds;
    private RectF canvasClipBoundsRectF;
    private boolean clipTextToBoundingBox = false;
    private boolean clipToCompositionBounds = true;
    private C3203cWbN6pumKk composition;
    private C3279BsUTWEAMAI compositionLayer;
    private C3263HISPj7KHQ7 fontAssetManager;
    private Map<String, Typeface> fontMap;
    private boolean ignoreSystemAnimationsDisabled = false;
    private C3202Wja3o2vx62 imageAssetDelegate;
    private C3264Wja3o2vx62 imageAssetManager;
    private String imageAssetsFolder;
    private Runnable invalidateSelfRunnable;
    private boolean isApplyingOpacityToLayersEnabled;
    private boolean isApplyingShadowToLayersEnabled;
    private boolean isDirty = false;
    private float lastDrawnProgress;
    private final ArrayList<C3186OooOO0O> lazyCompositionTasks = new ArrayList<>();
    private final C3187OooOO0o lottieFeatureFlags = new C3187OooOO0o();
    private Handler mainThreadHandler;
    private boolean maintainOriginalImageBounds = false;
    public String o0000OO0;
    private LottieDrawable$OnVisibleAction onVisibleAction = LottieDrawable$OnVisibleAction.NONE;
    private boolean outlineMasksAndMattes;
    private boolean performanceTrackingEnabled;
    private final ValueAnimator.AnimatorUpdateListener progressUpdateListener;
    private RenderMode renderMode = RenderMode.AUTOMATIC;
    private final Matrix renderingMatrix = new Matrix();
    private boolean safeMode = false;
    private final Semaphore setProgressDrawLock;
    private Bitmap softwareRenderingBitmap;
    private Canvas softwareRenderingCanvas;
    private Rect softwareRenderingDstBoundsRect;
    private RectF softwareRenderingDstBoundsRectF;
    private Matrix softwareRenderingOriginalCanvasMatrix;
    private float[] softwareRenderingOriginalCanvasMatrixElements = new float[9];
    private Matrix softwareRenderingOriginalCanvasMatrixInverse;
    private Paint softwareRenderingPaint;
    private Rect softwareRenderingSrcBoundsRect;
    private RectF softwareRenderingTransformedBounds;
    private boolean systemAnimationsEnabled = true;
    private final Runnable updateProgressRunnable;
    private boolean useSoftwareRendering = false;

    public Wja3o2vx62() {
        C3325cWbN6pumKk cwbn6pumkk = new C3325cWbN6pumKk();
        this.animator = cwbn6pumkk;
        C3185OooOO0 oooOO0 = new C3185OooOO0(this, 0);
        this.progressUpdateListener = oooOO0;
        this.setProgressDrawLock = new Semaphore(1);
        this.updateProgressRunnable = new C3184OooO0oo(this, 1);
        this.lastDrawnProgress = -3.4028235E38f;
        cwbn6pumkk.addUpdateListener(oooOO0);
    }

    public static void HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62.OooO0Oo() == AsyncUpdates.ENABLED) {
            wja3o2vx62.invalidateSelf();
            return;
        }
        C3279BsUTWEAMAI bsUTWEAMAI = wja3o2vx62.compositionLayer;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.OooOO0(wja3o2vx62.animator.OyIbF7L6XB());
        }
    }

    public static void OooO00o(Rect rect, RectF rectF) {
        rect.set((int) Math.floor((double) rectF.left), (int) Math.floor((double) rectF.top), (int) Math.ceil((double) rectF.right), (int) Math.ceil((double) rectF.bottom));
    }

    public static /* synthetic */ void Wja3o2vx62(Wja3o2vx62 wja3o2vx62) {
        C3279BsUTWEAMAI bsUTWEAMAI = wja3o2vx62.compositionLayer;
        if (bsUTWEAMAI != null) {
            try {
                wja3o2vx62.setProgressDrawLock.acquire();
                bsUTWEAMAI.OooOO0(wja3o2vx62.animator.OyIbF7L6XB());
                if (invalidateSelfOnMainThread && wja3o2vx62.isDirty) {
                    if (wja3o2vx62.mainThreadHandler == null) {
                        wja3o2vx62.mainThreadHandler = new Handler(Looper.getMainLooper());
                        wja3o2vx62.invalidateSelfRunnable = new C3184OooO0oo(wja3o2vx62, 0);
                    }
                    wja3o2vx62.mainThreadHandler.post(wja3o2vx62.invalidateSelfRunnable);
                }
            } catch (InterruptedException unused) {
            } catch (Throwable th) {
                wja3o2vx62.setProgressDrawLock.release();
                throw th;
            }
            wja3o2vx62.setProgressDrawLock.release();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean BsUTWEAMAI(android.content.Context r4) {
        /*
            r3 = this;
            boolean r0 = r3.ignoreSystemAnimationsDisabled
            r1 = 1
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            boolean r0 = r3.systemAnimationsEnabled
            if (r0 == 0) goto L_0x0033
            oOOO0O0O.o00oo0OO.HISPj7KHQ7 r0 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.BsUTWEAMAI()
            oOOO0O0O.o00OO0o.OooO0o0 r0 = (oOOO0O0O.o00OO0o.C2264OooO0o0) r0
            r0.getClass()
            if (r4 == 0) goto L_0x002c
            android.graphics.Matrix r0 = oOOO0O0O.o00ooO00.C3320OooO0OO.HISPj7KHQ7
            android.content.ContentResolver r4 = r4.getContentResolver()
            java.lang.String r0 = "animator_duration_scale"
            r2 = 1065353216(0x3f800000, float:1.0)
            float r4 = android.provider.Settings.Global.getFloat(r4, r0, r2)
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 == 0) goto L_0x0029
            goto L_0x002c
        L_0x0029:
            com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode r4 = com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode.REDUCED_MOTION
            goto L_0x002e
        L_0x002c:
            com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode r4 = com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode.STANDARD_MOTION
        L_0x002e:
            com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode r0 = com.airbnb.lottie.configurations.reducemotion.ReducedMotionMode.STANDARD_MOTION
            if (r4 != r0) goto L_0x0033
            goto L_0x0034
        L_0x0033:
            r1 = 0
        L_0x0034:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.Wja3o2vx62.BsUTWEAMAI(android.content.Context):boolean");
    }

    public final void DxDJysLV5r(C3254BsUTWEAMAI bsUTWEAMAI, Object obj, C3314eyd3OXAZgV eyd3oxazgv) {
        List list;
        C3279BsUTWEAMAI bsUTWEAMAI2 = this.compositionLayer;
        if (bsUTWEAMAI2 == null) {
            this.lazyCompositionTasks.add(new C3182OooO0o0(this, bsUTWEAMAI, obj, eyd3oxazgv));
            return;
        }
        boolean z = true;
        if (bsUTWEAMAI == C3254BsUTWEAMAI.HISPj7KHQ7) {
            bsUTWEAMAI2.eyd3OXAZgV(obj, eyd3oxazgv);
        } else if (bsUTWEAMAI.eyd3OXAZgV() != null) {
            bsUTWEAMAI.eyd3OXAZgV().eyd3OXAZgV(obj, eyd3oxazgv);
        } else {
            if (this.compositionLayer == null) {
                C3316DxDJysLV5r.eyd3OXAZgV("Cannot resolve KeyPath. Composition is not set yet.");
                list = Collections.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                this.compositionLayer.DxDJysLV5r(bsUTWEAMAI, 0, arrayList, new C3254BsUTWEAMAI(new String[0]));
                list = arrayList;
            }
            for (int i = 0; i < list.size(); i++) {
                ((C3254BsUTWEAMAI) list.get(i)).eyd3OXAZgV().eyd3OXAZgV(obj, eyd3oxazgv);
            }
            z = true ^ list.isEmpty();
        }
        if (z) {
            invalidateSelf();
            if (obj == C3191OooOOOo.OooOOo0) {
                Ooooo00(this.animator.OyIbF7L6XB());
            }
        }
    }

    public final Context OooO() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final void OooO0O0(Canvas canvas) {
        C3279BsUTWEAMAI bsUTWEAMAI = this.compositionLayer;
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (bsUTWEAMAI != null && cwbn6pumkk != null) {
            this.renderingMatrix.reset();
            Rect bounds = getBounds();
            if (!bounds.isEmpty()) {
                float width = ((float) bounds.width()) / ((float) cwbn6pumkk.Wja3o2vx62().width());
                float height = ((float) bounds.height()) / ((float) cwbn6pumkk.Wja3o2vx62().height());
                this.renderingMatrix.preTranslate((float) bounds.left, (float) bounds.top);
                this.renderingMatrix.preScale(width, height);
            }
            bsUTWEAMAI.cWbN6pumKk(canvas, this.renderingMatrix, this.alpha, (C3324Wja3o2vx62) null);
        }
    }

    public final void OooO0OO(LottieFeatureFlag lottieFeatureFlag, boolean z) {
        boolean HISPj7KHQ7 = this.lottieFeatureFlags.HISPj7KHQ7(lottieFeatureFlag, z);
        if (this.composition != null && HISPj7KHQ7) {
            R7N8DF4OVS();
        }
    }

    public final AsyncUpdates OooO0Oo() {
        AsyncUpdates asyncUpdates2 = this.asyncUpdates;
        return asyncUpdates2 != null ? asyncUpdates2 : C3204eyd3OXAZgV.eyd3OXAZgV();
    }

    public final boolean OooO0o() {
        return this.clipTextToBoundingBox;
    }

    public final Bitmap OooO0o0(String str) {
        C3264Wja3o2vx62 wja3o2vx62 = this.imageAssetManager;
        if (wja3o2vx62 != null && !wja3o2vx62.Wja3o2vx62(OooO())) {
            this.imageAssetManager = null;
        }
        if (this.imageAssetManager == null) {
            this.imageAssetManager = new C3264Wja3o2vx62(getCallback(), this.imageAssetsFolder, this.composition.OooO00o());
        }
        C3264Wja3o2vx62 wja3o2vx622 = this.imageAssetManager;
        if (wja3o2vx622 != null) {
            return wja3o2vx622.HISPj7KHQ7(str);
        }
        return null;
    }

    public final boolean OooO0oO() {
        return this.clipToCompositionBounds;
    }

    public final C3203cWbN6pumKk OooO0oo() {
        return this.composition;
    }

    public final C3263HISPj7KHQ7 OooOO0() {
        if (getCallback() == null) {
            return null;
        }
        if (this.fontAssetManager == null) {
            C3263HISPj7KHQ7 hISPj7KHQ7 = new C3263HISPj7KHQ7(getCallback());
            this.fontAssetManager = hISPj7KHQ7;
            String str = this.o0000OO0;
            if (str != null) {
                hISPj7KHQ7.Wja3o2vx62(str);
            }
        }
        return this.fontAssetManager;
    }

    public final int OooOO0O() {
        return (int) this.animator.OooO00o();
    }

    public final String OooOO0o() {
        return this.imageAssetsFolder;
    }

    public final boolean OooOOO() {
        return this.maintainOriginalImageBounds;
    }

    public final C3189OooOOO0 OooOOO0(String str) {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            return null;
        }
        return (C3189OooOOO0) cwbn6pumkk.OooO00o().get(str);
    }

    public final float OooOOOO() {
        return this.animator.OooO0O0();
    }

    public final float OooOOOo() {
        return this.animator.OooO0OO();
    }

    public final float OooOOo() {
        return this.animator.OyIbF7L6XB();
    }

    public final C3196OooOo00 OooOOo0() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk != null) {
            return cwbn6pumkk.OooO0o0();
        }
        return null;
    }

    public final RenderMode OooOOoo() {
        return this.useSoftwareRendering ? RenderMode.SOFTWARE : RenderMode.HARDWARE;
    }

    public final boolean OooOo() {
        C3325cWbN6pumKk cwbn6pumkk = this.animator;
        if (cwbn6pumkk == null) {
            return false;
        }
        return cwbn6pumkk.o0000OO0;
    }

    public final int OooOo0() {
        return this.animator.getRepeatMode();
    }

    public final int OooOo00() {
        return this.animator.getRepeatCount();
    }

    public final float OooOo0O() {
        return this.animator.OooO0Oo();
    }

    public final Typeface OooOo0o(C3262eyd3OXAZgV eyd3oxazgv) {
        Map<String, Typeface> map = this.fontMap;
        if (map != null) {
            String HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
            if (map.containsKey(HISPj7KHQ7)) {
                return map.get(HISPj7KHQ7);
            }
            String Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62();
            if (map.containsKey(Wja3o2vx62)) {
                return map.get(Wja3o2vx62);
            }
            String str = eyd3oxazgv.HISPj7KHQ7() + "-" + eyd3oxazgv.eyd3OXAZgV();
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C3263HISPj7KHQ7 OooOO0 = OooOO0();
        if (OooOO0 != null) {
            return OooOO0.HISPj7KHQ7(eyd3oxazgv);
        }
        return null;
    }

    public final boolean OooOoO() {
        return this.isApplyingOpacityToLayersEnabled;
    }

    public final boolean OooOoO0() {
        if (isVisible()) {
            return this.animator.o0000OO0;
        }
        LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = this.onVisibleAction;
        return lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.PLAY || lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.RESUME;
    }

    public final boolean OooOoOO() {
        return this.isApplyingShadowToLayersEnabled;
    }

    public final void OooOoo() {
        this.lazyCompositionTasks.clear();
        C3325cWbN6pumKk cwbn6pumkk = this.animator;
        cwbn6pumkk.OooO0oO(true);
        cwbn6pumkk.eyd3OXAZgV();
        if (!isVisible()) {
            this.onVisibleAction = LottieDrawable$OnVisibleAction.NONE;
        }
    }

    public final boolean OooOoo0(LottieFeatureFlag lottieFeatureFlag) {
        return this.lottieFeatureFlags.Wja3o2vx62(lottieFeatureFlag);
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a A[LOOP:0: B:15:0x004a->B:18:0x005c, LOOP_START, PHI: r1 
      PHI: (r1v1 oOOO0O0O.o00oo0O.SJowARcXwM) = (r1v0 oOOO0O0O.o00oo0O.SJowARcXwM), (r1v8 oOOO0O0O.o00oo0O.SJowARcXwM) binds: [B:14:0x0043, B:18:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOooO() {
        /*
            r3 = this;
            oOOO0O0O.o00oo0o.BsUTWEAMAI r0 = r3.compositionLayer
            if (r0 != 0) goto L_0x0010
            java.util.ArrayList<oOOO0O0O.o00oOoo0.OooOO0O> r0 = r3.lazyCompositionTasks
            oOOO0O0O.o00oOoo0.OooO r1 = new oOOO0O0O.o00oOoo0.OooO
            r2 = 1
            r1.<init>(r3, r2)
            r0.add(r1)
            return
        L_0x0010:
            r3.OyIbF7L6XB()
            android.content.Context r0 = r3.OooO()
            boolean r0 = r3.BsUTWEAMAI(r0)
            if (r0 != 0) goto L_0x0025
            oOOO0O0O.o00ooO00.cWbN6pumKk r0 = r3.animator
            int r0 = r0.getRepeatCount()
            if (r0 != 0) goto L_0x0039
        L_0x0025:
            boolean r0 = r3.isVisible()
            if (r0 == 0) goto L_0x0035
            oOOO0O0O.o00ooO00.cWbN6pumKk r0 = r3.animator
            r0.OooO0o()
            com.airbnb.lottie.LottieDrawable$OnVisibleAction r0 = com.airbnb.lottie.LottieDrawable$OnVisibleAction.NONE
            r3.onVisibleAction = r0
            goto L_0x0039
        L_0x0035:
            com.airbnb.lottie.LottieDrawable$OnVisibleAction r0 = com.airbnb.lottie.LottieDrawable$OnVisibleAction.PLAY
            r3.onVisibleAction = r0
        L_0x0039:
            android.content.Context r0 = r3.OooO()
            boolean r0 = r3.BsUTWEAMAI(r0)
            if (r0 != 0) goto L_0x009a
            java.util.List<java.lang.String> r0 = ALLOWED_REDUCED_MOTION_MARKERS
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x004a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x005e
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            oOOO0O0O.o00oOoo0.cWbN6pumKk r2 = r3.composition
            oOOO0O0O.o00oo0O.SJowARcXwM r1 = r2.OooO0OO(r1)
            if (r1 == 0) goto L_0x004a
        L_0x005e:
            if (r1 == 0) goto L_0x0067
            float r0 = r1.HISPj7KHQ7
            int r0 = (int) r0
            r3.Oooo0oO(r0)
            goto L_0x0083
        L_0x0067:
            oOOO0O0O.o00ooO00.cWbN6pumKk r0 = r3.animator
            float r0 = r0.OooO0Oo()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0079
            oOOO0O0O.o00ooO00.cWbN6pumKk r0 = r3.animator
            float r0 = r0.OooO0OO()
            goto L_0x007f
        L_0x0079:
            oOOO0O0O.o00ooO00.cWbN6pumKk r0 = r3.animator
            float r0 = r0.OooO0O0()
        L_0x007f:
            int r0 = (int) r0
            r3.Oooo0oO(r0)
        L_0x0083:
            oOOO0O0O.o00ooO00.cWbN6pumKk r0 = r3.animator
            r1 = 1
            r0.OooO0oO(r1)
            boolean r1 = r0.OooO0o0()
            r0.Wja3o2vx62(r1)
            boolean r0 = r3.isVisible()
            if (r0 != 0) goto L_0x009a
            com.airbnb.lottie.LottieDrawable$OnVisibleAction r0 = com.airbnb.lottie.LottieDrawable$OnVisibleAction.NONE
            r3.onVisibleAction = r0
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.Wja3o2vx62.OooOooO():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x00ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOooo(android.graphics.Canvas r11, oOOO0O0O.o00oo0o.C3279BsUTWEAMAI r12) {
        /*
            r10 = this;
            oOOO0O0O.o00oOoo0.cWbN6pumKk r0 = r10.composition
            if (r0 == 0) goto L_0x01d3
            if (r12 != 0) goto L_0x0008
            goto L_0x01d3
        L_0x0008:
            android.graphics.Canvas r0 = r10.softwareRenderingCanvas
            if (r0 == 0) goto L_0x000d
            goto L_0x0053
        L_0x000d:
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>()
            r10.softwareRenderingCanvas = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r10.softwareRenderingTransformedBounds = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r10.softwareRenderingOriginalCanvasMatrix = r0
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r10.softwareRenderingOriginalCanvasMatrixInverse = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r10.canvasClipBounds = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r10.canvasClipBoundsRectF = r0
            oOOO0O0O.o00oOooo.HISPj7KHQ7 r0 = new oOOO0O0O.o00oOooo.HISPj7KHQ7
            r0.<init>()
            r10.softwareRenderingPaint = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r10.softwareRenderingSrcBoundsRect = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r10.softwareRenderingDstBoundsRect = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r10.softwareRenderingDstBoundsRectF = r0
        L_0x0053:
            android.graphics.Matrix r0 = r10.softwareRenderingOriginalCanvasMatrix
            r11.getMatrix(r0)
            android.graphics.Rect r0 = r10.canvasClipBounds
            r11.getClipBounds(r0)
            android.graphics.Rect r0 = r10.canvasClipBounds
            android.graphics.RectF r1 = r10.canvasClipBoundsRectF
            int r2 = r0.left
            float r2 = (float) r2
            int r3 = r0.top
            float r3 = (float) r3
            int r4 = r0.right
            float r4 = (float) r4
            int r0 = r0.bottom
            float r0 = (float) r0
            r1.set(r2, r3, r4, r0)
            android.graphics.Matrix r0 = r10.softwareRenderingOriginalCanvasMatrix
            android.graphics.RectF r1 = r10.canvasClipBoundsRectF
            r0.mapRect(r1)
            android.graphics.RectF r0 = r10.canvasClipBoundsRectF
            android.graphics.Rect r1 = r10.canvasClipBounds
            OooO00o(r1, r0)
            boolean r0 = r10.clipToCompositionBounds
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L_0x0095
            android.graphics.RectF r0 = r10.softwareRenderingTransformedBounds
            int r3 = r10.getIntrinsicWidth()
            float r3 = (float) r3
            int r4 = r10.getIntrinsicHeight()
            float r4 = (float) r4
            r5 = 0
            r0.set(r5, r5, r3, r4)
            goto L_0x009a
        L_0x0095:
            android.graphics.RectF r0 = r10.softwareRenderingTransformedBounds
            r12.BsUTWEAMAI(r0, r1, r2)
        L_0x009a:
            android.graphics.Matrix r0 = r10.softwareRenderingOriginalCanvasMatrix
            android.graphics.RectF r3 = r10.softwareRenderingTransformedBounds
            r0.mapRect(r3)
            android.graphics.Rect r0 = r10.getBounds()
            int r3 = r0.width()
            float r3 = (float) r3
            int r4 = r10.getIntrinsicWidth()
            float r4 = (float) r4
            float r3 = r3 / r4
            int r0 = r0.height()
            float r0 = (float) r0
            int r4 = r10.getIntrinsicHeight()
            float r4 = (float) r4
            float r0 = r0 / r4
            android.graphics.RectF r4 = r10.softwareRenderingTransformedBounds
            float r5 = r4.left
            float r5 = r5 * r3
            float r6 = r4.top
            float r6 = r6 * r0
            float r7 = r4.right
            float r7 = r7 * r3
            float r8 = r4.bottom
            float r8 = r8 * r0
            r4.set(r5, r6, r7, r8)
            android.graphics.drawable.Drawable$Callback r4 = r10.getCallback()
            boolean r5 = r4 instanceof android.view.View
            r6 = 1
            if (r5 != 0) goto L_0x00d7
        L_0x00d5:
            r4 = r2
            goto L_0x00e8
        L_0x00d7:
            android.view.View r4 = (android.view.View) r4
            android.view.ViewParent r4 = r4.getParent()
            boolean r5 = r4 instanceof android.view.ViewGroup
            if (r5 == 0) goto L_0x00d5
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            boolean r4 = r4.getClipChildren()
            r4 = r4 ^ r6
        L_0x00e8:
            if (r4 != 0) goto L_0x00fd
            android.graphics.RectF r4 = r10.softwareRenderingTransformedBounds
            android.graphics.Rect r5 = r10.canvasClipBounds
            int r7 = r5.left
            float r7 = (float) r7
            int r8 = r5.top
            float r8 = (float) r8
            int r9 = r5.right
            float r9 = (float) r9
            int r5 = r5.bottom
            float r5 = (float) r5
            r4.intersect(r7, r8, r9, r5)
        L_0x00fd:
            android.graphics.RectF r4 = r10.softwareRenderingTransformedBounds
            float r4 = r4.width()
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            android.graphics.RectF r5 = r10.softwareRenderingTransformedBounds
            float r5 = r5.height()
            double r7 = (double) r5
            double r7 = java.lang.Math.ceil(r7)
            int r5 = (int) r7
            if (r4 <= 0) goto L_0x01d3
            if (r5 > 0) goto L_0x011b
            goto L_0x01d3
        L_0x011b:
            android.graphics.Bitmap r7 = r10.softwareRenderingBitmap
            if (r7 == 0) goto L_0x014e
            int r7 = r7.getWidth()
            if (r7 < r4) goto L_0x014e
            android.graphics.Bitmap r7 = r10.softwareRenderingBitmap
            int r7 = r7.getHeight()
            if (r7 >= r5) goto L_0x012e
            goto L_0x014e
        L_0x012e:
            android.graphics.Bitmap r7 = r10.softwareRenderingBitmap
            int r7 = r7.getWidth()
            if (r7 > r4) goto L_0x013e
            android.graphics.Bitmap r7 = r10.softwareRenderingBitmap
            int r7 = r7.getHeight()
            if (r7 <= r5) goto L_0x015d
        L_0x013e:
            android.graphics.Bitmap r7 = r10.softwareRenderingBitmap
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r7, r2, r2, r4, r5)
            r10.softwareRenderingBitmap = r7
            android.graphics.Canvas r8 = r10.softwareRenderingCanvas
            r8.setBitmap(r7)
            r10.isDirty = r6
            goto L_0x015d
        L_0x014e:
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r4, r5, r7)
            r10.softwareRenderingBitmap = r7
            android.graphics.Canvas r8 = r10.softwareRenderingCanvas
            r8.setBitmap(r7)
            r10.isDirty = r6
        L_0x015d:
            boolean r6 = r10.isDirty
            if (r6 == 0) goto L_0x01c3
            android.graphics.Matrix r6 = r10.softwareRenderingOriginalCanvasMatrix
            float[] r7 = r10.softwareRenderingOriginalCanvasMatrixElements
            r6.getValues(r7)
            float[] r6 = r10.softwareRenderingOriginalCanvasMatrixElements
            r7 = r6[r2]
            r8 = 4
            r6 = r6[r8]
            android.graphics.Matrix r8 = r10.renderingMatrix
            android.graphics.Matrix r9 = r10.softwareRenderingOriginalCanvasMatrix
            r8.set(r9)
            android.graphics.Matrix r8 = r10.renderingMatrix
            r8.preScale(r3, r0)
            android.graphics.Matrix r0 = r10.renderingMatrix
            android.graphics.RectF r3 = r10.softwareRenderingTransformedBounds
            float r8 = r3.left
            float r8 = -r8
            float r3 = r3.top
            float r3 = -r3
            r0.postTranslate(r8, r3)
            android.graphics.Matrix r0 = r10.renderingMatrix
            r3 = 1065353216(0x3f800000, float:1.0)
            float r8 = r3 / r7
            float r3 = r3 / r6
            r0.postScale(r8, r3)
            android.graphics.Bitmap r0 = r10.softwareRenderingBitmap
            r0.eraseColor(r2)
            android.graphics.Canvas r0 = r10.softwareRenderingCanvas
            android.graphics.Matrix r3 = oOOO0O0O.o00ooO00.C3320OooO0OO.HISPj7KHQ7
            r0.setMatrix(r3)
            android.graphics.Canvas r0 = r10.softwareRenderingCanvas
            r0.scale(r7, r6)
            android.graphics.Canvas r0 = r10.softwareRenderingCanvas
            android.graphics.Matrix r3 = r10.renderingMatrix
            int r6 = r10.alpha
            r12.cWbN6pumKk(r0, r3, r6, r1)
            android.graphics.Matrix r12 = r10.softwareRenderingOriginalCanvasMatrix
            android.graphics.Matrix r0 = r10.softwareRenderingOriginalCanvasMatrixInverse
            r12.invert(r0)
            android.graphics.Matrix r12 = r10.softwareRenderingOriginalCanvasMatrixInverse
            android.graphics.RectF r0 = r10.softwareRenderingDstBoundsRectF
            android.graphics.RectF r1 = r10.softwareRenderingTransformedBounds
            r12.mapRect(r0, r1)
            android.graphics.RectF r12 = r10.softwareRenderingDstBoundsRectF
            android.graphics.Rect r0 = r10.softwareRenderingDstBoundsRect
            OooO00o(r0, r12)
        L_0x01c3:
            android.graphics.Rect r12 = r10.softwareRenderingSrcBoundsRect
            r12.set(r2, r2, r4, r5)
            android.graphics.Bitmap r12 = r10.softwareRenderingBitmap
            android.graphics.Rect r0 = r10.softwareRenderingSrcBoundsRect
            android.graphics.Rect r1 = r10.softwareRenderingDstBoundsRect
            android.graphics.Paint r2 = r10.softwareRenderingPaint
            r11.drawBitmap(r12, r0, r1, r2)
        L_0x01d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.Wja3o2vx62.OooOooo(android.graphics.Canvas, oOOO0O0O.o00oo0o.BsUTWEAMAI):void");
    }

    public final void Oooo(String str) {
        this.imageAssetsFolder = str;
    }

    public final void Oooo0(AsyncUpdates asyncUpdates2) {
        this.asyncUpdates = asyncUpdates2;
    }

    public final void Oooo000() {
        if (this.compositionLayer == null) {
            this.lazyCompositionTasks.add(new C3176OooO(this, 0));
            return;
        }
        OyIbF7L6XB();
        if (BsUTWEAMAI(OooO()) || this.animator.getRepeatCount() == 0) {
            if (isVisible()) {
                this.animator.OooO0oo();
                this.onVisibleAction = LottieDrawable$OnVisibleAction.NONE;
            } else {
                this.onVisibleAction = LottieDrawable$OnVisibleAction.RESUME;
            }
        }
        if (!BsUTWEAMAI(OooO())) {
            Oooo0oO((int) (this.animator.OooO0Oo() < 0.0f ? this.animator.OooO0OO() : this.animator.OooO0O0()));
            C3325cWbN6pumKk cwbn6pumkk = this.animator;
            cwbn6pumkk.OooO0oO(true);
            cwbn6pumkk.Wja3o2vx62(cwbn6pumkk.OooO0o0());
            if (!isVisible()) {
                this.onVisibleAction = LottieDrawable$OnVisibleAction.NONE;
            }
        }
    }

    public final void Oooo00O(boolean z) {
        this.isApplyingOpacityToLayersEnabled = z;
    }

    public final void Oooo00o(boolean z) {
        this.isApplyingShadowToLayersEnabled = z;
    }

    public final void Oooo0O0(boolean z) {
        if (z != this.clipTextToBoundingBox) {
            this.clipTextToBoundingBox = z;
            invalidateSelf();
        }
    }

    public final void Oooo0OO(boolean z) {
        if (z != this.clipToCompositionBounds) {
            this.clipToCompositionBounds = z;
            C3279BsUTWEAMAI bsUTWEAMAI = this.compositionLayer;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.OooOO0o(z);
            }
            invalidateSelf();
        }
    }

    public final void Oooo0o(Map map) {
        if (map != this.fontMap) {
            this.fontMap = map;
            invalidateSelf();
        }
    }

    public final boolean Oooo0o0(C3203cWbN6pumKk cwbn6pumkk) {
        if (this.composition == cwbn6pumkk) {
            return false;
        }
        this.isDirty = true;
        SJowARcXwM();
        this.composition = cwbn6pumkk;
        R7N8DF4OVS();
        this.animator.OooO(cwbn6pumkk);
        Ooooo00(this.animator.getAnimatedFraction());
        Iterator it2 = new ArrayList(this.lazyCompositionTasks).iterator();
        while (it2.hasNext()) {
            C3186OooOO0O oooOO0O = (C3186OooOO0O) it2.next();
            if (oooOO0O != null) {
                oooOO0O.run();
            }
            it2.remove();
        }
        this.lazyCompositionTasks.clear();
        cwbn6pumkk.OooOOO0(this.performanceTrackingEnabled);
        OyIbF7L6XB();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable((Drawable) null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public final void Oooo0oO(int i) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new C3180OooO0Oo(this, i, 2));
        } else {
            this.animator.OooOO0((float) i);
        }
    }

    public final void Oooo0oo(boolean z) {
        this.ignoreSystemAnimationsDisabled = z;
    }

    public final void OoooO(float f) {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            this.lazyCompositionTasks.add(new C3181OooO0o(this, f, 0));
        } else {
            this.animator.OooOO0O(C3321OyIbF7L6XB.R7N8DF4OVS(cwbn6pumkk.OooO0oO(), this.composition.R7N8DF4OVS(), f));
        }
    }

    public final void OoooO0(int i) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new C3180OooO0Oo(this, i, 0));
        } else {
            this.animator.OooOO0O(((float) i) + 0.99f);
        }
    }

    public final void OoooO00(boolean z) {
        this.maintainOriginalImageBounds = z;
    }

    public final void OoooO0O(String str) {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            this.lazyCompositionTasks.add(new C3179OooO0OO(this, str, 1));
            return;
        }
        C3259SJowARcXwM OooO0OO = cwbn6pumkk.OooO0OO(str);
        if (OooO0OO != null) {
            OoooO0((int) (OooO0OO.HISPj7KHQ7 + OooO0OO.Wja3o2vx62));
            return;
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("Cannot find marker with name ", str, "."));
    }

    public final void OoooOO0(int i, int i2) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new C3183OooO0oO(this, i, i2));
        } else {
            this.animator.OooOO0o((float) i, ((float) i2) + 0.99f);
        }
    }

    public final void OoooOOO(int i) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new C3180OooO0Oo(this, i, 1));
        } else {
            this.animator.OooOOO0(i);
        }
    }

    public final void OoooOOo(String str) {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            this.lazyCompositionTasks.add(new C3179OooO0OO(this, str, 2));
            return;
        }
        C3259SJowARcXwM OooO0OO = cwbn6pumkk.OooO0OO(str);
        if (OooO0OO != null) {
            OoooOOO((int) OooO0OO.HISPj7KHQ7);
            return;
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("Cannot find marker with name ", str, "."));
    }

    public final void OoooOo0(float f) {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            this.lazyCompositionTasks.add(new C3181OooO0o(this, f, 1));
        } else {
            OoooOOO((int) C3321OyIbF7L6XB.R7N8DF4OVS(cwbn6pumkk.OooO0oO(), this.composition.R7N8DF4OVS(), f));
        }
    }

    public final void OoooOoO(boolean z) {
        if (this.outlineMasksAndMattes != z) {
            this.outlineMasksAndMattes = z;
            C3279BsUTWEAMAI bsUTWEAMAI = this.compositionLayer;
            if (bsUTWEAMAI != null) {
                bsUTWEAMAI.OooO0oo(z);
            }
        }
    }

    public final void OoooOoo(boolean z) {
        this.performanceTrackingEnabled = z;
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.OooOOO0(z);
        }
    }

    public final void Ooooo00(float f) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new C3181OooO0o(this, f, 2));
            return;
        }
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.HISPj7KHQ7("Drawable#setProgress");
        }
        this.animator.OooOO0(this.composition.SJowARcXwM(f));
        if (C3204eyd3OXAZgV.R7N8DF4OVS()) {
            C3204eyd3OXAZgV.Wja3o2vx62("Drawable#setProgress");
        }
    }

    public final void Ooooo0o(RenderMode renderMode2) {
        this.renderMode = renderMode2;
        OyIbF7L6XB();
    }

    public final void OooooO0(int i) {
        this.animator.setRepeatCount(i);
    }

    public final void OooooOO(int i) {
        this.animator.setRepeatMode(i);
    }

    public final void OooooOo(boolean z) {
        this.safeMode = z;
    }

    public final void Oooooo(boolean z) {
        this.animator.OooOOOO(z);
    }

    public final void Oooooo0(float f) {
        this.animator.OooOOO(f);
    }

    public final boolean OoooooO() {
        return this.fontMap == null && this.composition.eyd3OXAZgV().cWbN6pumKk() > 0;
    }

    public final void OyIbF7L6XB() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk != null) {
            this.useSoftwareRendering = this.renderMode.useSoftwareRendering(Build.VERSION.SDK_INT, cwbn6pumkk.OooO0oo(), cwbn6pumkk.OooO0Oo());
        }
    }

    public final void R7N8DF4OVS() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk != null) {
            int i = C3445OooOO0o.HISPj7KHQ7;
            Rect Wja3o2vx62 = cwbn6pumkk.Wja3o2vx62();
            List emptyList = Collections.emptyList();
            Layer$LayerType layer$LayerType = Layer$LayerType.PRE_COMP;
            List emptyList2 = Collections.emptyList();
            C3271OooO0OO oooO0OO = r5;
            C3271OooO0OO oooO0OO2 = new C3271OooO0OO();
            C3291cWbN6pumKk cwbn6pumkk2 = r1;
            C3203cWbN6pumKk cwbn6pumkk3 = cwbn6pumkk;
            C3291cWbN6pumKk cwbn6pumkk4 = new C3291cWbN6pumKk(emptyList, cwbn6pumkk, "__container", -1, layer$LayerType, -1, (String) null, emptyList2, oooO0OO, 0, 0, 0, 0.0f, 0.0f, (float) Wja3o2vx62.width(), (float) Wja3o2vx62.height(), (C3269OooO00o) null, (C3270OooO0O0) null, Collections.emptyList(), Layer$MatteType.NONE, (C3276Wja3o2vx62) null, false, (C3295HISPj7KHQ7) null, (OyIbF7L6XB) null, LBlendMode.NORMAL);
            C3279BsUTWEAMAI bsUTWEAMAI = new C3279BsUTWEAMAI(this, cwbn6pumkk2, cwbn6pumkk3.OooO0O0(), cwbn6pumkk3);
            this.compositionLayer = bsUTWEAMAI;
            if (this.outlineMasksAndMattes) {
                bsUTWEAMAI.OooO0oo(true);
            }
            this.compositionLayer.OooOO0o(this.clipToCompositionBounds);
        }
    }

    public final void SJowARcXwM() {
        C3325cWbN6pumKk cwbn6pumkk = this.animator;
        if (cwbn6pumkk.o0000OO0) {
            cwbn6pumkk.cancel();
            if (!isVisible()) {
                this.onVisibleAction = LottieDrawable$OnVisibleAction.NONE;
            }
        }
        this.composition = null;
        this.compositionLayer = null;
        this.imageAssetManager = null;
        this.lastDrawnProgress = -3.4028235E38f;
        this.animator.SJowARcXwM();
        invalidateSelf();
    }

    public final void cWbN6pumKk() {
        this.lazyCompositionTasks.clear();
        this.animator.cancel();
        if (!isVisible()) {
            this.onVisibleAction = LottieDrawable$OnVisibleAction.NONE;
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:30|31) */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        oOOO0O0O.o00ooO00.C3316DxDJysLV5r.Wja3o2vx62();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x0061 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void draw(android.graphics.Canvas r8) {
        /*
            r7 = this;
            oOOO0O0O.o00oo0o.BsUTWEAMAI r0 = r7.compositionLayer
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            com.airbnb.lottie.AsyncUpdates r1 = r7.OooO0Oo()
            com.airbnb.lottie.AsyncUpdates r2 = com.airbnb.lottie.AsyncUpdates.ENABLED
            r3 = 0
            if (r1 != r2) goto L_0x0010
            r1 = 1
            goto L_0x0011
        L_0x0010:
            r1 = r3
        L_0x0011:
            java.lang.String r2 = "Drawable#draw"
            if (r1 == 0) goto L_0x001e
            java.util.concurrent.Semaphore r4 = r7.setProgressDrawLock     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            r4.acquire()     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            goto L_0x001e
        L_0x001b:
            r8 = move-exception
            goto L_0x0098
        L_0x001e:
            boolean r4 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            if (r4 == 0) goto L_0x0027
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.HISPj7KHQ7(r2)     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
        L_0x0027:
            if (r1 == 0) goto L_0x0051
            oOOO0O0O.o00oOoo0.cWbN6pumKk r4 = r7.composition     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            if (r4 != 0) goto L_0x002e
            goto L_0x0051
        L_0x002e:
            float r5 = r7.lastDrawnProgress     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            oOOO0O0O.o00ooO00.cWbN6pumKk r6 = r7.animator     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            float r6 = r6.OyIbF7L6XB()     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            r7.lastDrawnProgress = r6     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            float r4 = r4.DxDJysLV5r()     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            float r6 = r6 - r5
            float r5 = java.lang.Math.abs(r6)     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            float r5 = r5 * r4
            r4 = 1112014848(0x42480000, float:50.0)
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 < 0) goto L_0x0051
            oOOO0O0O.o00ooO00.cWbN6pumKk r4 = r7.animator     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            float r4 = r4.OyIbF7L6XB()     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            r7.Ooooo00(r4)     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
        L_0x0051:
            boolean r4 = r7.safeMode     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            if (r4 == 0) goto L_0x0065
            boolean r4 = r7.useSoftwareRendering     // Catch:{ all -> 0x0061 }
            if (r4 == 0) goto L_0x005d
            r7.OooOooo(r8, r0)     // Catch:{ all -> 0x0061 }
            goto L_0x0070
        L_0x005d:
            r7.OooO0O0(r8)     // Catch:{ all -> 0x0061 }
            goto L_0x0070
        L_0x0061:
            oOOO0O0O.o00ooO00.C3316DxDJysLV5r.Wja3o2vx62()     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            goto L_0x0070
        L_0x0065:
            boolean r4 = r7.useSoftwareRendering     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            if (r4 == 0) goto L_0x006d
            r7.OooOooo(r8, r0)     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            goto L_0x0070
        L_0x006d:
            r7.OooO0O0(r8)     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
        L_0x0070:
            r7.isDirty = r3     // Catch:{ InterruptedException -> 0x00be, all -> 0x001b }
            boolean r8 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r8 == 0) goto L_0x007b
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r2)
        L_0x007b:
            if (r1 == 0) goto L_0x00dd
            java.util.concurrent.Semaphore r8 = r7.setProgressDrawLock
            r8.release()
            float r8 = r0.OooOO0O()
            oOOO0O0O.o00ooO00.cWbN6pumKk r0 = r7.animator
            float r0 = r0.OyIbF7L6XB()
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 == 0) goto L_0x00dd
        L_0x0090:
            java.util.concurrent.Executor r8 = setProgressExecutor
            java.lang.Runnable r0 = r7.updateProgressRunnable
            r8.execute(r0)
            goto L_0x00dd
        L_0x0098:
            boolean r3 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r3 == 0) goto L_0x00a1
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r2)
        L_0x00a1:
            if (r1 == 0) goto L_0x00bd
            java.util.concurrent.Semaphore r1 = r7.setProgressDrawLock
            r1.release()
            float r0 = r0.OooOO0O()
            oOOO0O0O.o00ooO00.cWbN6pumKk r1 = r7.animator
            float r1 = r1.OyIbF7L6XB()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 == 0) goto L_0x00bd
            java.util.concurrent.Executor r0 = setProgressExecutor
            java.lang.Runnable r1 = r7.updateProgressRunnable
            r0.execute(r1)
        L_0x00bd:
            throw r8
        L_0x00be:
            boolean r8 = oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.R7N8DF4OVS()
            if (r8 == 0) goto L_0x00c7
            oOOO0O0O.o00oOoo0.C3204eyd3OXAZgV.Wja3o2vx62(r2)
        L_0x00c7:
            if (r1 == 0) goto L_0x00dd
            java.util.concurrent.Semaphore r8 = r7.setProgressDrawLock
            r8.release()
            float r8 = r0.OooOO0O()
            oOOO0O0O.o00ooO00.cWbN6pumKk r0 = r7.animator
            float r0 = r0.OyIbF7L6XB()
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 == 0) goto L_0x00dd
            goto L_0x0090
        L_0x00dd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.Wja3o2vx62.draw(android.graphics.Canvas):void");
    }

    public final void eyd3OXAZgV(C0385OooOo0O oooOo0O) {
        this.animator.addListener(oooOo0O);
    }

    public final int getAlpha() {
        return this.alpha;
    }

    public final int getIntrinsicHeight() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            return -1;
        }
        return cwbn6pumkk.Wja3o2vx62().height();
    }

    public final int getIntrinsicWidth() {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            return -1;
        }
        return cwbn6pumkk.Wja3o2vx62().width();
    }

    public final int getOpacity() {
        return -3;
    }

    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public final void invalidateSelf() {
        Drawable.Callback callback;
        if (!this.isDirty) {
            this.isDirty = true;
            if ((!invalidateSelfOnMainThread || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
                callback.invalidateDrawable(this);
            }
        }
    }

    public final boolean isRunning() {
        return OooOo();
    }

    public final void o000oOoO(String str) {
        C3203cWbN6pumKk cwbn6pumkk = this.composition;
        if (cwbn6pumkk == null) {
            this.lazyCompositionTasks.add(new C3179OooO0OO(this, str, 0));
            return;
        }
        C3259SJowARcXwM OooO0OO = cwbn6pumkk.OooO0OO(str);
        if (OooO0OO != null) {
            int i = (int) OooO0OO.HISPj7KHQ7;
            OoooOO0(i, ((int) OooO0OO.Wja3o2vx62) + i);
            return;
        }
        throw new IllegalArgumentException(OooOOO0.OooO00o("Cannot find marker with name ", str, "."));
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    public final void setAlpha(int i) {
        this.alpha = i;
        invalidateSelf();
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        C3316DxDJysLV5r.eyd3OXAZgV("Use addColorFilter instead.");
    }

    public final boolean setVisible(boolean z, boolean z2) {
        boolean z3 = !isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            LottieDrawable$OnVisibleAction lottieDrawable$OnVisibleAction = this.onVisibleAction;
            if (lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.PLAY) {
                OooOooO();
            } else if (lottieDrawable$OnVisibleAction == LottieDrawable$OnVisibleAction.RESUME) {
                Oooo000();
            }
        } else if (this.animator.o0000OO0) {
            OooOoo();
            this.onVisibleAction = LottieDrawable$OnVisibleAction.RESUME;
        } else if (!z3) {
            this.onVisibleAction = LottieDrawable$OnVisibleAction.NONE;
        }
        return visible;
    }

    public final void start() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View) || !((View) callback).isInEditMode()) {
            OooOooO();
        }
    }

    public final void stop() {
        this.lazyCompositionTasks.clear();
        C3325cWbN6pumKk cwbn6pumkk = this.animator;
        cwbn6pumkk.OooO0oO(true);
        cwbn6pumkk.Wja3o2vx62(cwbn6pumkk.OooO0o0());
        if (!isVisible()) {
            this.onVisibleAction = LottieDrawable$OnVisibleAction.NONE;
        }
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
