package com.artifex.sonui.editor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOLib;
import com.artifex.solib.o;
import com.artifex.sonui.editor.b.a;
import com.artifex.sonui.editor.b.b;
import com.artifex.sonui.editor.b.c;
import com.artifex.sonui.editor.b.d;
import com.artifex.sonui.editor.b.e;
import com.artifex.sonui.editor.b.f;
import com.artifex.sonui.editor.b.g;
import com.artifex.sonui.editor.b.i;
import com.artifex.sonui.editor.b.j;
import com.artifex.sonui.editor.b.k;
import com.artifex.sonui.editor.b.l;
import com.artifex.sonui.editor.b.m;
import com.artifex.sonui.editor.b.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;

public class SlideShowView extends RelativeLayout implements ComponentCallbacks2, MemoryInfoProvider, SlideAnimationsListener {
    private static SODoc e;
    private static SOLib f;
    private boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private String f3908b = "SlideShowView";
    private SODoc c;
    private SOLib d;
    private SlideShowViewListener g = null;
    private int h = -1;
    /* access modifiers changed from: private */
    public final SlideShowPageLayout[] i = {null, null};
    /* access modifiers changed from: private */
    public int j = 0;
    private int k = 1;
    /* access modifiers changed from: private */
    public int l = 0;
    /* access modifiers changed from: private */
    public RelativeLayout m;
    private LayerBitmapManager n = null;
    private ViewPropertyAnimator o = null;
    private boolean p = false;

    public SlideShowView(Context context) {
        super(context);
        a();
    }

    /* access modifiers changed from: private */
    public void c() {
        nextSlide();
    }

    private void d() {
        SlideShowViewListener slideShowViewListener = this.g;
        if (slideShowViewListener != null) {
            slideShowViewListener.slideStarted(this.h);
        }
        int i2 = 1 - this.j;
        this.j = i2;
        this.k = 1 - this.k;
        this.m.bringChildToFront(this.i[i2]);
        this.i[this.j].setVisibility(4);
        this.i[this.j].setupPage(this.h, this.m.getWidth(), this.m.getHeight());
        this.i[this.j].startRenderPass();
        this.i[this.j].render(new o() {
            public void a(int i) {
                if (i == 0) {
                    SlideShowView.this.i[SlideShowView.this.j].endRenderPass();
                    SlideShowView.this.e();
                }
            }
        });
    }

    public static /* synthetic */ int g(SlideShowView slideShowView) {
        int i2 = slideShowView.l;
        slideShowView.l = i2 - 1;
        return i2;
    }

    private void i(String str, View view, final View view2, int i2) {
        this.l = 1;
        view2.setScaleX(0.0f);
        view2.setScaleY(0.0f);
        view2.setRotation(0.0f);
        view2.setAlpha(0.3f);
        view2.setVisibility(0);
        a(view2).scaleX(1.0f).scaleY(1.0f).rotation(360.0f).alpha(1.0f).setDuration((long) i2).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view2.setRotation(0.0f);
                SlideShowView.g(SlideShowView.this);
            }
        });
    }

    private void j(String str, final View view, final View view2, int i2) {
        this.l = 2;
        int measuredHeight = str.equals("d") ? view2.getMeasuredHeight() : 0;
        if (str.equals("u")) {
            measuredHeight = -view2.getMeasuredHeight();
        }
        int i3 = str.equals("l") ? -view2.getMeasuredWidth() : 0;
        if (str.equals(CampaignEx.JSON_KEY_AD_R)) {
            i3 = view2.getMeasuredWidth();
        }
        view2.setTranslationY((float) (-measuredHeight));
        view2.setTranslationX((float) (-i3));
        view2.setVisibility(0);
        final ViewPropertyAnimator animate = view2.animate();
        long j2 = (long) i2;
        animate.translationX(0.0f).translationY(0.0f).setDuration(j2).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view2.setTranslationY(0.0f);
                view2.setTranslationX(0.0f);
                SlideShowView.g(SlideShowView.this);
                animate.setListener((Animator.AnimatorListener) null);
                animate.cancel();
            }
        });
        view.setVisibility(0);
        final ViewPropertyAnimator animate2 = view.animate();
        animate2.translationX((float) i3).translationY((float) measuredHeight).setDuration(j2).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                SlideShowView.g(SlideShowView.this);
                animate2.setListener((Animator.AnimatorListener) null);
                animate2.cancel();
            }
        });
    }

    private void k(String str, View view, View view2, int i2) {
        this.l = 1;
        int measuredHeight = str.contains("d") ? view2.getMeasuredHeight() : 0;
        if (str.contains("u")) {
            measuredHeight = -view2.getMeasuredHeight();
        }
        int i3 = str.contains("l") ? -view2.getMeasuredWidth() : 0;
        if (str.contains(CampaignEx.JSON_KEY_AD_R)) {
            i3 = view2.getMeasuredWidth();
        }
        view2.setTranslationY((float) (-measuredHeight));
        view2.setTranslationX((float) (-i3));
        view2.setVisibility(0);
        a(view2).translationX(0.0f).translationY(0.0f).setDuration((long) i2).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                SlideShowView.g(SlideShowView.this);
            }
        });
    }

    private void l(String str, View view, final View view2, int i2) {
        this.l = 1;
        a aVar = new a(str, view, view2, i2);
        aVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(aVar);
    }

    private void m(String str, View view, final View view2, int i2) {
        this.l = 1;
        b bVar = new b(str, view, view2, i2);
        bVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(bVar);
    }

    private void n(String str, View view, View view2, int i2) {
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        String str2 = str;
        View view3 = view2;
        this.l = 2;
        view3.setVisibility(4);
        int measuredWidth = view2.getMeasuredWidth();
        int measuredHeight = view2.getMeasuredHeight();
        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        view3.layout(0, 0, measuredWidth, measuredHeight);
        view3.draw(canvas);
        ClippedImageView a2 = a(view3, createBitmap);
        ClippedImageView a3 = a(view3, createBitmap);
        Path path = new Path();
        for (int i3 = 0; i3 < 20; i3 += 2) {
            if (str2.equals("horz")) {
                f6 = (float) (((i3 + 1) * measuredHeight) / 20);
                f7 = (float) measuredWidth;
                f8 = (float) ((i3 * measuredHeight) / 20);
                f9 = 0.0f;
            } else {
                f7 = (float) (((i3 + 1) * measuredWidth) / 20);
                f6 = (float) measuredHeight;
                f9 = (float) ((i3 * measuredWidth) / 20);
                f8 = 0.0f;
            }
            path.addRect(f9, f8, f7, f6, Path.Direction.CW);
        }
        a2.setClipPath(path);
        Path path2 = new Path();
        for (int i4 = 1; i4 < 20; i4 += 2) {
            if (str2.equals("horz")) {
                f3 = (float) measuredWidth;
                f2 = (float) (((i4 + 1) * measuredHeight) / 20);
                f5 = 0.0f;
                f4 = (float) ((i4 * measuredHeight) / 20);
            } else {
                f3 = (float) (((i4 + 1) * measuredWidth) / 20);
                f2 = (float) measuredHeight;
                f4 = 0.0f;
                f5 = (float) ((i4 * measuredWidth) / 20);
            }
            path2.addRect(f5, f4, f3, f2, Path.Direction.CW);
        }
        a3.setClipPath(path2);
        if (str2.equals("horz")) {
            a2.setTranslationX((float) (-measuredWidth));
            a3.setTranslationX((float) measuredWidth);
        } else {
            a2.setTranslationY((float) (-measuredHeight));
            a3.setTranslationY((float) measuredHeight);
        }
        final ViewPropertyAnimator animate = a2.animate();
        long j2 = (long) i2;
        final View view4 = view2;
        final ClippedImageView clippedImageView = a2;
        final ClippedImageView clippedImageView2 = a3;
        animate.translationX(0.0f).translationY(0.0f).setDuration(j2).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                SlideShowView.g(SlideShowView.this);
                if (SlideShowView.this.l == 0) {
                    view4.setVisibility(0);
                    SlideShowView.this.m.removeView(clippedImageView);
                    SlideShowView.this.m.removeView(clippedImageView2);
                }
                animate.cancel();
                animate.setListener((Animator.AnimatorListener) null);
            }
        });
        final ViewPropertyAnimator animate2 = a3.animate();
        animate2.translationX(0.0f).translationY(0.0f).setDuration(j2).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                SlideShowView.g(SlideShowView.this);
                if (SlideShowView.this.l == 0) {
                    view4.setVisibility(0);
                    SlideShowView.this.m.removeView(clippedImageView);
                    SlideShowView.this.m.removeView(clippedImageView2);
                }
                animate2.cancel();
                animate2.setListener((Animator.AnimatorListener) null);
            }
        });
    }

    private void o(String str, View view, final View view2, int i2) {
        this.l = 1;
        g gVar = new g(str, view, view2, i2);
        gVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(gVar);
    }

    private void p(String str, View view, final View view2, int i2) {
        this.l = 1;
        this.m.bringChildToFront(view);
        com.artifex.sonui.editor.b.o oVar = new com.artifex.sonui.editor.b.o(str, view, view2, i2);
        oVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                SlideShowView.this.m.bringChildToFront(view2);
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(oVar);
    }

    private void q(String str, View view, final View view2, int i2) {
        this.l = 1;
        l lVar = new l(str, view, view2, i2);
        lVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(lVar);
    }

    private void r(String str, View view, final View view2, int i2) {
        this.l = 1;
        e eVar = new e(str, view, view2, i2);
        eVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(eVar);
    }

    public static void setDoc(SODoc sODoc) {
        e = sODoc;
    }

    public static void setLib(SOLib sOLib) {
        f = sOLib;
    }

    public void animating(int i2) {
        SlideShowViewListener slideShowViewListener = this.g;
        if (slideShowViewListener != null) {
            slideShowViewListener.slideAnimating(i2);
        }
    }

    public void animationsCompleted(int i2) {
        SlideShowViewListener slideShowViewListener = this.g;
        if (slideShowViewListener != null) {
            slideShowViewListener.slideAnimationsCompleted(i2);
        }
    }

    public void animationsStarted(int i2) {
        SlideShowViewListener slideShowViewListener = this.g;
        if (slideShowViewListener != null) {
            slideShowViewListener.slideAnimationsStarted(i2);
        }
    }

    public void animationsWaiting(int i2) {
        SlideShowViewListener slideShowViewListener = this.g;
        if (slideShowViewListener != null) {
            slideShowViewListener.slideAnimationsWaiting(i2);
        }
    }

    public boolean checkMemoryAvailable(long j2) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) getContext().getSystemService("activity")).getMemoryInfo(memoryInfo);
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = runtime.freeMemory() + (runtime.maxMemory() - runtime.totalMemory());
        if (this.a) {
            Log.v(this.f3908b, String.format("total memory: %d, low mem:%b, trimming:%b", new Object[]{Long.valueOf(memoryInfo.totalMem), Boolean.valueOf(memoryInfo.lowMemory), Boolean.valueOf(this.p)}));
            Log.v(this.f3908b, String.format("Memory left: %d, bytes wanted:%d", new Object[]{Long.valueOf(freeMemory), Long.valueOf(j2)}));
        }
        if (freeMemory > memoryInfo.totalMem / 25) {
            this.p = false;
        }
        return !this.p && freeMemory > 5242880 && !memoryInfo.lowMemory && freeMemory > (j2 * 5) / 4;
    }

    public void dispose() {
        this.c = null;
        this.d = null;
        this.g = null;
        int i2 = 0;
        while (true) {
            SlideShowPageLayout[] slideShowPageLayoutArr = this.i;
            if (i2 >= slideShowPageLayoutArr.length) {
                break;
            }
            SlideShowPageLayout slideShowPageLayout = slideShowPageLayoutArr[i2];
            if (slideShowPageLayout != null) {
                slideShowPageLayout.finish();
                this.i[i2] = null;
            }
            i2++;
        }
        this.m.removeAllViews();
        this.m = null;
        this.n.setMemoryInfoProvider((MemoryInfoProvider) null);
        this.n.dispose();
        this.n = null;
        ViewPropertyAnimator viewPropertyAnimator = this.o;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.setListener((Animator.AnimatorListener) null);
            this.o.cancel();
            this.o = null;
        }
    }

    public PointF getPageViewOffset() {
        int[] iArr = {0, 0};
        SlideShowPageLayout slideShowPageLayout = this.i[this.j];
        if (slideShowPageLayout != null) {
            slideShowPageLayout.getLocationOnScreen(iArr);
        }
        return new PointF((float) iArr[0], (float) iArr[1]);
    }

    public double getPageViewZoomScale() {
        SlideShowPageLayout slideShowPageLayout = this.i[this.j];
        if (slideShowPageLayout != null) {
            return slideShowPageLayout.getZoomScale();
        }
        return 1.0d;
    }

    public void goBack() {
        if (!this.i[this.j].prevAnim()) {
            previousSlide();
        }
    }

    public void goForward() {
        if (!this.i[this.j].nextAnim()) {
            nextSlide();
        }
    }

    public void nextSlide() {
        int i2;
        if (this.l <= 0) {
            SlideShowViewListener slideShowViewListener = this.g;
            if (slideShowViewListener != null && (i2 = this.h) >= 0) {
                slideShowViewListener.slideEnded(i2);
            }
            int i3 = this.h + 1;
            this.h = i3;
            if (i3 >= this.c.r()) {
                SlideShowViewListener slideShowViewListener2 = this.g;
                if (slideShowViewListener2 != null) {
                    slideShowViewListener2.slideShowCompleted();
                    return;
                }
                return;
            }
            d();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.m.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                SlideShowView.this.m.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                SlideShowView.this.resize(SlideShowView.this.m.getWidth(), SlideShowView.this.m.getHeight(), true);
            }
        });
    }

    public void onLowMemory() {
    }

    public void onTrimMemory(int i2) {
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long j2 = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        if (this.a) {
            Log.i(this.f3908b, String.format("onTrimMemory(), Memory: %d, level:%d", new Object[]{Long.valueOf((maxMemory - j2) + freeMemory), Integer.valueOf(i2)}));
        }
        if (i2 == 5 || i2 == 10 || i2 == 15) {
            this.p = true;
            if (this.l == 0) {
                this.i[1 - this.j].clearUpAnimTiles(true);
            }
        }
    }

    public void previousSlide() {
        int i2;
        if (this.l <= 0 && (i2 = this.h) > 0) {
            SlideShowViewListener slideShowViewListener = this.g;
            if (slideShowViewListener != null) {
                slideShowViewListener.slideEnded(i2);
            }
            this.h--;
            d();
        }
    }

    public void resize(int i2, int i3, boolean z) {
        for (int i4 = 0; i4 <= 1; i4++) {
            if (this.i[i4].getPageNumber() >= 0) {
                this.i[i4].resize(i2, i3, z);
            }
        }
    }

    public void setListener(SlideShowViewListener slideShowViewListener) {
        this.g = slideShowViewListener;
    }

    public SlideShowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    /* access modifiers changed from: private */
    public ViewPropertyAnimator a(View view) {
        synchronized (this) {
            if (view == null) {
                return null;
            }
            try {
                ViewPropertyAnimator viewPropertyAnimator = this.o;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.setListener((Animator.AnimatorListener) null);
                    this.o.cancel();
                    this.o = null;
                }
                ViewPropertyAnimator animate = view.animate();
                this.o = animate;
                return animate;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public void b() {
        this.i[0] = new SlideShowPageLayout(this.c, this.n, getContext(), this.d);
        this.i[1] = new SlideShowPageLayout(this.c, this.n, getContext(), this.d);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.sodk_editor_slideshow_doc_inner_container);
        this.m = relativeLayout;
        relativeLayout.removeAllViews();
        this.m.addView(this.i[0]);
        this.m.addView(this.i[1]);
        this.i[0].setListener(this);
        this.i[1].setListener(this);
        this.m.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                SlideShowView.this.m.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                SlideShowView.this.c();
            }
        });
    }

    private void c(final View view, View view2, int i2) {
        this.l++;
        view2.setAlpha(0.0f);
        view2.setVisibility(0);
        a(view2).alpha(1.0f).setDuration((long) i2).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(4);
                SlideShowView.g(SlideShowView.this);
            }
        });
    }

    private void d(String str, View view, final View view2, int i2) {
        this.l = 1;
        this.m.bringChildToFront(view);
        i iVar = new i(str, view, view2, i2);
        iVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                SlideShowView.this.m.bringChildToFront(view2);
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(iVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x034c, code lost:
        if (r1.equals("thrublk") != false) goto L_0x0350;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x030d, code lost:
        if (r1.equals("thrublk") != false) goto L_0x0311;
     */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0352  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x0360  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0313  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x0325  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e() {
        /*
            r10 = this;
            com.artifex.sonui.editor.SlideShowPageLayout[] r0 = r10.i
            int r1 = r10.j
            r0 = r0[r1]
            int r0 = r0.getMeasuredWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r2 = r10.j
            r1 = r1[r2]
            int r1 = r1.getMeasuredHeight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "view w,h = %d %d"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            java.lang.String r1 = "sonui"
            android.util.Log.i(r1, r0)
            com.artifex.sonui.editor.SlideShowPageLayout[] r0 = r10.i
            int r2 = r10.j
            r0 = r0[r2]
            com.artifex.solib.SOPage r0 = r0.getPage()
            com.artifex.solib.q r0 = r0.p()
            int r2 = r10.h
            r3 = 1
            int r2 = r2 + r3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r4 = r0.a
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r4}
            java.lang.String r4 = "page %d transition: %s"
            java.lang.String r2 = java.lang.String.format(r4, r2)
            android.util.Log.i(r1, r2)
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r2 = r10.k
            r1 = r1[r2]
            r2 = 1065353216(0x3f800000, float:1.0)
            r1.setAlpha(r2)
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r4 = r10.k
            r1 = r1[r4]
            r4 = 0
            r1.setVisibility(r4)
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r5 = r10.k
            r1 = r1[r5]
            r5 = 0
            r1.setClipPath(r5)
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r6 = r10.j
            r1 = r1[r6]
            r1.setAlpha(r2)
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r2 = r10.j
            r1 = r1[r2]
            r1.setVisibility(r4)
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r2 = r10.j
            r1 = r1[r2]
            r1.setClipPath(r5)
            java.lang.String r1 = r0.f3682b
            int r2 = r1.hashCode()
            r5 = -1
            switch(r2) {
                case -1386333250: goto L_0x0176;
                case -1360216880: goto L_0x016b;
                case -891985829: goto L_0x0160;
                case -593123110: goto L_0x0156;
                case 98882: goto L_0x014c;
                case 3059457: goto L_0x0141;
                case 3135100: goto L_0x0137;
                case 3444122: goto L_0x012c;
                case 3452485: goto L_0x0122;
                case 3452698: goto L_0x0116;
                case 3649607: goto L_0x010b;
                case 3744723: goto L_0x0100;
                case 94852023: goto L_0x00f4;
                case 109648666: goto L_0x00e8;
                case 113007284: goto L_0x00dd;
                case 113097563: goto L_0x00d1;
                case 116052483: goto L_0x00c5;
                case 287951985: goto L_0x00ba;
                case 307310845: goto L_0x00ae;
                case 742313909: goto L_0x00a2;
                case 1655054676: goto L_0x0096;
                default: goto L_0x0094;
            }
        L_0x0094:
            goto L_0x0181
        L_0x0096:
            java.lang.String r2 = "diamond"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 12
            goto L_0x0182
        L_0x00a2:
            java.lang.String r2 = "checker"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 18
            goto L_0x0182
        L_0x00ae:
            java.lang.String r2 = "newsflash"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 14
            goto L_0x0182
        L_0x00ba:
            java.lang.String r2 = "dissolve"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 5
            goto L_0x0182
        L_0x00c5:
            java.lang.String r2 = "randombars"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 20
            goto L_0x0182
        L_0x00d1:
            java.lang.String r2 = "wheel"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 8
            goto L_0x0182
        L_0x00dd:
            java.lang.String r2 = "wedge"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 4
            goto L_0x0182
        L_0x00e8:
            java.lang.String r2 = "split"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 9
            goto L_0x0182
        L_0x00f4:
            java.lang.String r2 = "cover"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 16
            goto L_0x0182
        L_0x0100:
            java.lang.String r2 = "zoom"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 7
            goto L_0x0182
        L_0x010b:
            java.lang.String r2 = "wipe"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 3
            goto L_0x0182
        L_0x0116:
            java.lang.String r2 = "push"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 15
            goto L_0x0182
        L_0x0122:
            java.lang.String r2 = "pull"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 6
            goto L_0x0182
        L_0x012c:
            java.lang.String r2 = "plus"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 13
            goto L_0x0182
        L_0x0137:
            java.lang.String r2 = "fade"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = r3
            goto L_0x0182
        L_0x0141:
            java.lang.String r2 = "comb"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 19
            goto L_0x0182
        L_0x014c:
            java.lang.String r2 = "cut"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 2
            goto L_0x0182
        L_0x0156:
            java.lang.String r2 = "alphafade"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = r4
            goto L_0x0182
        L_0x0160:
            java.lang.String r2 = "strips"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 10
            goto L_0x0182
        L_0x016b:
            java.lang.String r2 = "circle"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 11
            goto L_0x0182
        L_0x0176:
            java.lang.String r2 = "blinds"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0181
            r1 = 17
            goto L_0x0182
        L_0x0181:
            r1 = r5
        L_0x0182:
            java.lang.String r2 = "thrublk"
            java.lang.String r6 = "any"
            r7 = 96748(0x179ec, float:1.35573E-40)
            r8 = -1337459126(0xffffffffb047fe4a, float:-7.2757145E-10)
            switch(r1) {
                case 0: goto L_0x0370;
                case 1: goto L_0x0335;
                case 2: goto L_0x02f6;
                case 3: goto L_0x02e3;
                case 4: goto L_0x02d0;
                case 5: goto L_0x02bd;
                case 6: goto L_0x02aa;
                case 7: goto L_0x0297;
                case 8: goto L_0x0284;
                case 9: goto L_0x0271;
                case 10: goto L_0x025e;
                case 11: goto L_0x024b;
                case 12: goto L_0x0238;
                case 13: goto L_0x0225;
                case 14: goto L_0x0212;
                case 15: goto L_0x01ff;
                case 16: goto L_0x01ec;
                case 17: goto L_0x01d9;
                case 18: goto L_0x01c6;
                case 19: goto L_0x01b3;
                case 20: goto L_0x01a0;
                default: goto L_0x018f;
            }
        L_0x018f:
            com.artifex.sonui.editor.SlideShowPageLayout[] r0 = r10.i
            int r1 = r10.k
            r1 = r0[r1]
            int r2 = r10.j
            r0 = r0[r2]
            r2 = 500(0x1f4, float:7.0E-43)
            r10.c(r1, r0, r2)
            goto L_0x037f
        L_0x01a0:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.o(r1, r3, r2, r0)
            goto L_0x037f
        L_0x01b3:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.n(r1, r3, r2, r0)
            goto L_0x037f
        L_0x01c6:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.m(r1, r3, r2, r0)
            goto L_0x037f
        L_0x01d9:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.l(r1, r3, r2, r0)
            goto L_0x037f
        L_0x01ec:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.k(r1, r3, r2, r0)
            goto L_0x037f
        L_0x01ff:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.j(r1, r3, r2, r0)
            goto L_0x037f
        L_0x0212:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.i(r1, r3, r2, r0)
            goto L_0x037f
        L_0x0225:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.h(r1, r3, r2, r0)
            goto L_0x037f
        L_0x0238:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.g(r1, r3, r2, r0)
            goto L_0x037f
        L_0x024b:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.f(r1, r3, r2, r0)
            goto L_0x037f
        L_0x025e:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.e(r1, r3, r2, r0)
            goto L_0x037f
        L_0x0271:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.d(r1, r3, r2, r0)
            goto L_0x037f
        L_0x0284:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.c(r1, r3, r2, r0)
            goto L_0x037f
        L_0x0297:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.p(r1, r3, r2, r0)
            goto L_0x037f
        L_0x02aa:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.b(r1, r3, r2, r0)
            goto L_0x037f
        L_0x02bd:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.r(r1, r3, r2, r0)
            goto L_0x037f
        L_0x02d0:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.q(r1, r3, r2, r0)
            goto L_0x037f
        L_0x02e3:
            java.lang.String r1 = r0.c
            com.artifex.sonui.editor.SlideShowPageLayout[] r2 = r10.i
            int r3 = r10.k
            r3 = r2[r3]
            int r4 = r10.j
            r2 = r2[r4]
            int r0 = r0.e
            r10.a(r1, r3, r2, r0)
            goto L_0x037f
        L_0x02f6:
            java.lang.String r1 = r0.c
            int r9 = r1.hashCode()
            if (r9 == r8) goto L_0x0309
            if (r9 == r7) goto L_0x0301
            goto L_0x0310
        L_0x0301:
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x0310
            r4 = r3
            goto L_0x0311
        L_0x0309:
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0310
            goto L_0x0311
        L_0x0310:
            r4 = r5
        L_0x0311:
            if (r4 == 0) goto L_0x0325
            if (r4 == r3) goto L_0x0317
            goto L_0x037f
        L_0x0317:
            com.artifex.sonui.editor.SlideShowPageLayout[] r0 = r10.i
            int r1 = r10.k
            r1 = r0[r1]
            int r2 = r10.j
            r0 = r0[r2]
            r10.a((android.view.View) r1, (android.view.View) r0)
            goto L_0x037f
        L_0x0325:
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r2 = r10.k
            r2 = r1[r2]
            int r3 = r10.j
            r1 = r1[r3]
            int r0 = r0.e
            r10.a(r2, r1, r0)
            goto L_0x037f
        L_0x0335:
            java.lang.String r1 = r0.c
            int r9 = r1.hashCode()
            if (r9 == r8) goto L_0x0348
            if (r9 == r7) goto L_0x0340
            goto L_0x034f
        L_0x0340:
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L_0x034f
            r4 = r3
            goto L_0x0350
        L_0x0348:
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x034f
            goto L_0x0350
        L_0x034f:
            r4 = r5
        L_0x0350:
            if (r4 == 0) goto L_0x0360
            if (r4 == r3) goto L_0x0355
            goto L_0x037f
        L_0x0355:
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r2 = r10.k
            r2 = r1[r2]
            int r3 = r10.j
            r1 = r1[r3]
            goto L_0x037a
        L_0x0360:
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r2 = r10.k
            r2 = r1[r2]
            int r3 = r10.j
            r1 = r1[r3]
            int r0 = r0.e
            r10.b(r2, r1, r0)
            goto L_0x037f
        L_0x0370:
            com.artifex.sonui.editor.SlideShowPageLayout[] r1 = r10.i
            int r2 = r10.k
            r2 = r1[r2]
            int r3 = r10.j
            r1 = r1[r3]
        L_0x037a:
            int r0 = r0.e
            r10.c(r2, r1, r0)
        L_0x037f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.SlideShowView.e():void");
    }

    private void f(String str, View view, final View view2, int i2) {
        this.l = 1;
        c cVar = new c(str, view, view2, i2);
        cVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(cVar);
    }

    private void g(String str, View view, final View view2, int i2) {
        this.l = 1;
        d dVar = new d(str, view, view2, i2);
        dVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(dVar);
    }

    private void h(String str, View view, final View view2, int i2) {
        this.l = 1;
        f fVar = new f(str, view, view2, i2);
        fVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(fVar);
    }

    public SlideShowView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a();
    }

    private void b(final View view, final View view2, final int i2) {
        this.l = 1;
        view2.setAlpha(0.0f);
        a(view).alpha(0.0f).setDuration((long) (i2 / 2)).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                view.setVisibility(4);
                view2.setVisibility(0);
                SlideShowView.this.a(view2).alpha(1.0f).setDuration((long) (i2 / 2)).setListener(new AnimatorListenerAdapter() {
                    public void onAnimationEnd(Animator animator) {
                        int unused = SlideShowView.this.l = 0;
                    }
                });
            }
        });
    }

    private void e(String str, View view, final View view2, int i2) {
        this.l = 1;
        j jVar = new j(str, view, view2, i2);
        jVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(jVar);
    }

    private ClippedImageView a(View view, Bitmap bitmap) {
        ClippedImageView clippedImageView = new ClippedImageView(getContext());
        clippedImageView.setImageBitmap(bitmap);
        this.m.addView(clippedImageView);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = view.getWidth();
        layoutParams.height = view.getHeight();
        layoutParams.addRule(15, -1);
        clippedImageView.setLayoutParams(layoutParams);
        return clippedImageView;
    }

    private void b(String str, final View view, final View view2, int i2) {
        this.m.bringChildToFront(view);
        int measuredHeight = view.getMeasuredHeight();
        int measuredWidth = view.getMeasuredWidth();
        float f2 = 0.0f;
        float f3 = (str.equals("l") || str.equals("lu") || str.equals("ld")) ? (float) (-measuredWidth) : 0.0f;
        if (str.equals(CampaignEx.JSON_KEY_AD_R) || str.equals("ru") || str.equals("rd")) {
            f3 = (float) measuredWidth;
        }
        if (str.equals("d") || str.equals("rd") || str.equals("ld")) {
            f2 = (float) measuredHeight;
        }
        if (str.equals("u") || str.equals("ru") || str.equals("lu")) {
            f2 = (float) (-measuredHeight);
        }
        this.l = 1;
        a(view).translationX(f3).translationY(f2).setDuration((long) i2).setListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                SlideShowView.this.m.bringChildToFront(view2);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                SlideShowView.g(SlideShowView.this);
            }
        });
    }

    private void c(String str, View view, final View view2, int i2) {
        this.l = 1;
        m mVar = new m(str, view, view2, i2);
        mVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(mVar);
    }

    private void a() {
        LayoutInflater.from(getContext()).inflate(R.layout.sodk_editor_slide_show_layout, this);
        this.c = e;
        this.d = f;
        LayerBitmapManager layerBitmapManager = new LayerBitmapManager();
        this.n = layerBitmapManager;
        layerBitmapManager.setMemoryInfoProvider(this);
        if (this.c == null || this.d == null) {
            throw new IllegalArgumentException("Document Session or Smart Office library is invalid ");
        }
        findViewById(R.id.sodk_editor_slideshow_doc_inner_container).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            public void onGlobalLayout() {
                SlideShowView.this.findViewById(R.id.sodk_editor_slideshow_doc_inner_container).getViewTreeObserver().removeOnGlobalLayoutListener(this);
                SlideShowView.this.b();
            }
        });
    }

    private void a(View view, View view2) {
        view2.setVisibility(0);
        view.setVisibility(4);
    }

    private void a(View view, final View view2, int i2) {
        this.l = 1;
        view2.setVisibility(4);
        view.setVisibility(4);
        new Handler().postDelayed(new Runnable() {
            public void run() {
                view2.setVisibility(0);
                int unused = SlideShowView.this.l = 0;
            }
        }, (long) i2);
    }

    private void a(String str, View view, final View view2, int i2) {
        this.l = 1;
        n nVar = new n(str, view, view2, i2);
        nVar.a(new k.a() {
            public void a() {
                view2.clearAnimation();
                int unused = SlideShowView.this.l = 0;
            }
        });
        view2.startAnimation(nVar);
    }
}
