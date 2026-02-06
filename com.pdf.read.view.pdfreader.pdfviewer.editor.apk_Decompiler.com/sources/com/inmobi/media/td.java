package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class td implements Runnable {
    public final AtomicBoolean a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f4572b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final WeakReference d;

    public td(yd ydVar, AtomicBoolean atomicBoolean) {
        C8255OooO0o0.OooOOO0(ydVar, "visibilityTracker");
        C8255OooO0o0.OooOOO0(atomicBoolean, "isPaused");
        this.a = atomicBoolean;
        this.d = new WeakReference(ydVar);
    }

    public final void run() {
        if (!this.a.get()) {
            yd ydVar = (yd) this.d.get();
            if (ydVar != null) {
                ydVar.m = false;
                for (Map.Entry entry : ydVar.a.entrySet()) {
                    View view = (View) entry.getKey();
                    vd vdVar = (vd) entry.getValue();
                    int i = vdVar.a;
                    View view2 = vdVar.c;
                    Object obj = vdVar.d;
                    byte b2 = ydVar.d;
                    boolean z = true;
                    if (b2 == 1) {
                        sd sdVar = ydVar.f4596b;
                        if (!sdVar.a(view2, view, i, obj) || !sdVar.a(view, view, i)) {
                            this.c.add(view);
                        } else {
                            this.f4572b.add(view);
                        }
                    } else if (b2 == 2) {
                        sd sdVar2 = ydVar.f4596b;
                        C8255OooO0o0.OooOO0O(sdVar2, "null cannot be cast to non-null type com.inmobi.ads.viewability.inmobi.HtmlPollingVisibilityTracker.HtmlVisibilityChecker");
                        C6099z4 z4Var = (C6099z4) ((E4) sdVar2);
                        boolean a2 = z4Var.a(view2, view, i, obj);
                        boolean a3 = z4Var.a(view, view, i);
                        C8255OooO0o0.OooOOO0(view, "view");
                        if (view instanceof Ya) {
                            Rect rect = new Rect();
                            if (view.getGlobalVisibleRect(rect)) {
                                Ya ya = (Ya) view;
                                int[] iArr = new int[2];
                                ya.getLocationInWindow(iArr);
                                int[] viewableFrameArray = ya.getViewableFrameArray();
                                int i2 = iArr[0] + (viewableFrameArray != null ? viewableFrameArray[0] : 0);
                                int i3 = iArr[1] + (viewableFrameArray != null ? viewableFrameArray[1] : 0);
                                if (rect.intersect(new Rect(i2, i3, i2 + (viewableFrameArray != null ? viewableFrameArray[2] : 0), (viewableFrameArray != null ? viewableFrameArray[3] : 0) + i3))) {
                                    Bitmap createBitmap = Bitmap.createBitmap(ya.getWidth(), ya.getHeight(), Bitmap.Config.ARGB_8888);
                                    C8255OooO0o0.OooOO0o(createBitmap, "createBitmap(...)");
                                    Canvas canvas = new Canvas(createBitmap);
                                    canvas.drawBitmap(createBitmap, 0.0f, 0.0f, new Paint());
                                    ya.draw(canvas);
                                    Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, C6083y2.b(((float) ya.getWidth()) / N3.b()), C6083y2.b(((float) ya.getHeight()) / N3.b()), true);
                                    C8255OooO0o0.OooOO0o(createScaledBitmap, "createScaledBitmap(...)");
                                    int[] viewableFrameArray2 = ya.getViewableFrameArray();
                                    int min = Math.min(createScaledBitmap.getWidth(), viewableFrameArray2 != null ? viewableFrameArray2[0] : 0);
                                    int min2 = Math.min(createScaledBitmap.getHeight(), viewableFrameArray2 != null ? viewableFrameArray2[1] : 0);
                                    int min3 = Math.min(viewableFrameArray2 != null ? viewableFrameArray2[2] : 0, createScaledBitmap.getWidth() - min);
                                    int min4 = Math.min(viewableFrameArray2 != null ? viewableFrameArray2[3] : 0, createScaledBitmap.getHeight() - min2);
                                    Bitmap createBitmap2 = (min3 <= 0 || min4 <= 0) ? null : Bitmap.createBitmap(createScaledBitmap, min, min2, min3, min4);
                                    if (createBitmap2 != null) {
                                        int height = createBitmap2.getHeight() * createBitmap2.getWidth();
                                        int[] iArr2 = new int[height];
                                        createBitmap2.getPixels(iArr2, 0, createBitmap2.getWidth(), 0, 0, createBitmap2.getWidth(), createBitmap2.getHeight());
                                        int i4 = 0;
                                        int i5 = 0;
                                        while (true) {
                                            if (i4 < height) {
                                                int i6 = iArr2[i4];
                                                if (i6 > -16777216 && i6 < 0 && (i5 = i5 + 1) >= ya.getMinimumPixelsPainted()) {
                                                    break;
                                                }
                                                i4++;
                                            } else {
                                                break;
                                            }
                                        }
                                        if (a2 || !a3 || !z) {
                                            this.c.add(view);
                                        } else {
                                            this.f4572b.add(view);
                                        }
                                    }
                                }
                            }
                        }
                        z = false;
                        if (a2) {
                        }
                        this.c.add(view);
                    } else {
                        sd sdVar3 = ydVar.f4596b;
                        if (!sdVar3.a(view2, view, i, obj) || !sdVar3.a(view, view, i)) {
                            this.c.add(view);
                        } else {
                            this.f4572b.add(view);
                        }
                    }
                }
            }
            ud udVar = ydVar != null ? ydVar.j : null;
            if (udVar != null) {
                udVar.a(this.f4572b, this.c);
            }
            this.f4572b.clear();
            this.c.clear();
            if (ydVar != null) {
                ydVar.d();
            }
        }
    }
}
