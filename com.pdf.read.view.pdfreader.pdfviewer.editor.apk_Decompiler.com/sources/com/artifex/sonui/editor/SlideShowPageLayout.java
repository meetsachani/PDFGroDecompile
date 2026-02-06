package com.artifex.sonui.editor;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import com.artifex.solib.SOBitmap;
import com.artifex.solib.SODoc;
import com.artifex.solib.SOLib;
import com.artifex.solib.SOPage;
import com.artifex.solib.o;
import java.util.ArrayList;

public class SlideShowPageLayout extends RelativeLayout implements AnimatableView, SlideShowConductorViewManager {
    private SODoc a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public SlideShowPageView f3904b;
    /* access modifiers changed from: private */
    public SOBitmap c;
    private boolean d = false;
    private SlideShowConductor e;
    private LayerBitmapManager f = null;
    private SlideAnimationsListener g = null;
    private ArrayList<AnimationLayerView> h = new ArrayList<>();
    private int i = 0;
    private int j = 0;
    private SOLib k;

    public SlideShowPageLayout(SODoc sODoc, LayerBitmapManager layerBitmapManager, Context context, SOLib sOLib) {
        super(context);
        this.k = sOLib;
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.a = sODoc;
        Point realScreenSize = Utilities.getRealScreenSize(getContext());
        int max = Math.max(realScreenSize.x, realScreenSize.y);
        int i2 = (max * R.styleable.AppCompatTheme_windowNoTitle) / 100;
        NUIDocView.OVERSIZE_MARGIN = (i2 - max) / 2;
        this.c = new SOBitmap(i2, i2);
        SlideShowPageView slideShowPageView = new SlideShowPageView(getContext(), this.a);
        this.f3904b = slideShowPageView;
        addView(slideShowPageView);
        this.f = layerBitmapManager;
    }

    public static /* synthetic */ int c(SlideShowPageLayout slideShowPageLayout) {
        int i2 = slideShowPageLayout.j - 1;
        slideShowPageLayout.j = i2;
        return i2;
    }

    public void add(SlideShowConductorView slideShowConductorView) {
        AnimationLayerView animationLayerView = (AnimationLayerView) slideShowConductorView;
        if (animationLayerView.getParent() == null) {
            addView(animationLayerView);
            invalidate();
        }
    }

    public void animationsCompleted() {
        SlideAnimationsListener slideAnimationsListener = this.g;
        if (slideAnimationsListener != null) {
            slideAnimationsListener.animationsCompleted(getPageNumber());
        }
    }

    public void animationsRunning() {
        SlideAnimationsListener slideAnimationsListener = this.g;
        if (slideAnimationsListener != null) {
            slideAnimationsListener.animating(getPageNumber());
        }
    }

    public void animationsStarted() {
        SlideAnimationsListener slideAnimationsListener = this.g;
        if (slideAnimationsListener != null) {
            slideAnimationsListener.animationsStarted(getPageNumber());
        }
    }

    public void animationsWaiting() {
        SlideAnimationsListener slideAnimationsListener = this.g;
        if (slideAnimationsListener != null) {
            slideAnimationsListener.animationsWaiting(getPageNumber());
        }
    }

    public void clearUpAnimTiles(boolean z) {
        synchronized (this) {
            try {
                if (!this.h.isEmpty()) {
                    for (int size = this.h.size() - 1; size >= 0; size--) {
                        AnimationLayerView animationLayerView = this.h.get(size);
                        removeView(animationLayerView);
                        animationLayerView.dispose(z);
                        this.h.remove(animationLayerView);
                    }
                    invalidate();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void destroyLayer(SlideShowConductorView slideShowConductorView) {
        AnimationLayerView animationLayerView = (AnimationLayerView) slideShowConductorView;
        removeView(animationLayerView);
        animationLayerView.dispose(true);
        this.h.remove(animationLayerView);
    }

    public void endRenderPass() {
        SlideShowPageView slideShowPageView;
        if (!this.d && (slideShowPageView = this.f3904b) != null) {
            slideShowPageView.endRenderPass();
            if (!this.h.isEmpty()) {
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    AnimationLayerView animationLayerView = this.h.get(i2);
                    if (animationLayerView.getParent() != null) {
                        animationLayerView.endRenderPass();
                    }
                }
            }
        }
    }

    public void finish() {
        SlideShowConductor slideShowConductor = this.e;
        if (slideShowConductor != null) {
            slideShowConductor.stop();
        }
        this.e = null;
        SOBitmap sOBitmap = this.c;
        if (!(sOBitmap == null || sOBitmap.a() == null)) {
            this.c.a().recycle();
        }
        this.c = null;
        Runtime.getRuntime().gc();
        SlideShowPageView slideShowPageView = this.f3904b;
        if (slideShowPageView != null) {
            slideShowPageView.finish();
        }
        removeView(this.f3904b);
        this.f3904b = null;
        clearUpAnimTiles(false);
        this.h = null;
        this.f = null;
        this.a = null;
        this.k = null;
        this.g = null;
        this.d = true;
    }

    public Path getClipPath() {
        SlideShowPageView slideShowPageView;
        if (this.d || (slideShowPageView = this.f3904b) == null) {
            return null;
        }
        Path clipPath = slideShowPageView.getClipPath();
        if (clipPath != null) {
            clipPath.offset(this.f3904b.getX(), this.f3904b.getY());
        }
        return clipPath;
    }

    public SOPage getPage() {
        SlideShowPageView slideShowPageView;
        if (this.d || (slideShowPageView = this.f3904b) == null) {
            return null;
        }
        return slideShowPageView.getPage();
    }

    public int getPageNumber() {
        SlideShowPageView slideShowPageView;
        if (this.d || (slideShowPageView = this.f3904b) == null) {
            return 0;
        }
        return slideShowPageView.getPageNumber();
    }

    public double getZoomScale() {
        SlideShowPageView slideShowPageView;
        if (this.d || (slideShowPageView = this.f3904b) == null) {
            return 1.0d;
        }
        return slideShowPageView.getZoomScale();
    }

    public void invalidate() {
        super.invalidate();
        SlideShowPageView slideShowPageView = this.f3904b;
        if (slideShowPageView != null) {
            slideShowPageView.invalidate();
        }
        ArrayList<AnimationLayerView> arrayList = this.h;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int i2 = 0; i2 < this.h.size(); i2++) {
                AnimationLayerView animationLayerView = this.h.get(i2);
                if (animationLayerView.getParent() != null) {
                    animationLayerView.invalidate();
                }
            }
        }
    }

    public SlideShowConductorView newLayer(SODoc sODoc, SOPage sOPage, int i2, PointF pointF, RectF rectF) {
        AnimationLayerView animationLayerView = new AnimationLayerView(getContext(), sODoc, sOPage, i2, pointF, rectF, this.f);
        animationLayerView.resize(this.f3904b.getWidth(), this.f3904b.getHeight());
        this.h.add(animationLayerView);
        return animationLayerView;
    }

    public boolean nextAnim() {
        SlideShowConductor slideShowConductor = this.e;
        return slideShowConductor != null && slideShowConductor.sendEvent(0);
    }

    public boolean prevAnim() {
        return false;
    }

    public void remove(SlideShowConductorView slideShowConductorView) {
        removeView((AnimationLayerView) slideShowConductorView);
        invalidate();
    }

    public void render(final o oVar) {
        if (!this.d && this.f3904b != null) {
            if (!this.h.isEmpty()) {
                this.j = this.h.size() + 1;
            } else {
                this.j = 1;
            }
            this.f3904b.render(this.c, new o() {
                public void a(int i) {
                    if (SlideShowPageLayout.c(SlideShowPageLayout.this) == 0) {
                        oVar.a(i);
                    }
                }
            });
            if (!this.h.isEmpty()) {
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    AnimationLayerView animationLayerView = this.h.get(i2);
                    if (animationLayerView.getParent() == null) {
                        int i3 = this.j - 1;
                        this.j = i3;
                        if (i3 == 0) {
                            oVar.a(0);
                        }
                    } else {
                        animationLayerView.render(new o() {
                            public void a(int i) {
                                if (SlideShowPageLayout.c(SlideShowPageLayout.this) == 0) {
                                    oVar.a(i);
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    public void resize(int i2, int i3, boolean z) {
        if (!this.d) {
            a(i2, i3);
            if (z) {
                this.f3904b.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                    public void onGlobalLayout() {
                        SlideShowPageLayout.this.f3904b.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        SlideShowPageLayout.this.f3904b.startRenderPass();
                        SlideShowPageLayout.this.f3904b.render(SlideShowPageLayout.this.c, new o() {
                            public void a(int i) {
                                if (i == 0) {
                                    SlideShowPageLayout.this.f3904b.endRenderPass();
                                    SlideShowPageLayout.this.f3904b.invalidate();
                                }
                            }
                        });
                    }
                });
                if (!this.h.isEmpty()) {
                    for (int i4 = 0; i4 < this.h.size(); i4++) {
                        final AnimationLayerView animationLayerView = this.h.get(i4);
                        if (animationLayerView.getParent() != null) {
                            animationLayerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                                public void onGlobalLayout() {
                                    animationLayerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                    animationLayerView.startRenderPass();
                                    animationLayerView.render(new o() {
                                        public void a(int i) {
                                            if (i == 0) {
                                                animationLayerView.endRenderPass();
                                                animationLayerView.invalidate();
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    }
                }
            }
        }
    }

    public void setClipPath(Path path) {
        Path path2;
        Path path3;
        if (!this.d && this.f3904b != null) {
            if (path != null) {
                path2 = new Path(path);
                path2.offset(-this.f3904b.getX(), -this.f3904b.getY());
            } else {
                path2 = null;
            }
            this.f3904b.setClipPath(path2);
            if (!this.h.isEmpty()) {
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    AnimationLayerView animationLayerView = this.h.get(i2);
                    if (animationLayerView.getParent() != null) {
                        if (path != null) {
                            path3 = new Path(path);
                            path3.offset(-animationLayerView.getX(), -animationLayerView.getY());
                        } else {
                            path3 = null;
                        }
                        animationLayerView.setClipPath(path3);
                    }
                }
            }
        }
    }

    public void setListener(SlideAnimationsListener slideAnimationsListener) {
        this.g = slideAnimationsListener;
    }

    public void setupPage(int i2, int i3, int i4) {
        if (!this.d) {
            clearUpAnimTiles(true);
            SlideShowPageView slideShowPageView = this.f3904b;
            if (slideShowPageView != null) {
                slideShowPageView.changePage(i2);
                a(i3, i4);
                if (this.k.isAnimationEnabled()) {
                    SlideShowConductor slideShowConductor = new SlideShowConductor(this.a, this.f3904b.getPage(), this);
                    this.e = slideShowConductor;
                    slideShowConductor.start();
                    if (this.e.getRunning()) {
                        this.f3904b.setLayer(-1);
                    }
                }
            }
        }
    }

    public void startRenderPass() {
        SlideShowPageView slideShowPageView;
        if (!this.d && (slideShowPageView = this.f3904b) != null) {
            slideShowPageView.startRenderPass();
            if (!this.h.isEmpty()) {
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    AnimationLayerView animationLayerView = this.h.get(i2);
                    if (animationLayerView.getParent() != null) {
                        animationLayerView.startRenderPass();
                    }
                }
            }
        }
    }

    private void a(int i2, int i3) {
        this.f3904b.resize(i2, i3);
        Point size = this.f3904b.getSize();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f3904b.getLayoutParams();
        layoutParams.width = size.x;
        layoutParams.height = size.y;
        layoutParams.addRule(15, -1);
        layoutParams.addRule(14, -1);
        this.f3904b.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.width = size.x;
        layoutParams2.height = size.y;
        layoutParams2.addRule(15, -1);
        layoutParams2.addRule(14, -1);
        setLayoutParams(layoutParams2);
        if (!this.h.isEmpty()) {
            for (int i4 = 0; i4 < this.h.size(); i4++) {
                this.h.get(i4).resize(i2, i3);
            }
        }
    }
}
