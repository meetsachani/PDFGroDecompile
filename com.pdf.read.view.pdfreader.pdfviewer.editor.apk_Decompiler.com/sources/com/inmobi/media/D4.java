package com.inmobi.media;

import android.app.Activity;
import android.util.SparseArray;
import android.widget.RelativeLayout;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.ironsource.d9;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class D4 extends P {
    public final WeakReference e;
    public final C6066x f;
    public final RelativeLayout g;
    public boolean h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public D4(WeakReference weakReference, C6066x xVar, RelativeLayout relativeLayout) {
        super(relativeLayout);
        C8255OooO0o0.OooOOO0(weakReference, "activityRef");
        C8255OooO0o0.OooOOO0(xVar, "adContainer");
        C8255OooO0o0.OooOOO0(relativeLayout, "adBackgroundView");
        this.e = weakReference;
        this.f = xVar;
        this.g = relativeLayout;
    }

    public final void a(I9 i9) {
        C8255OooO0o0.OooOOO0(i9, d9.h.n);
        this.f4401b = i9;
        C6066x xVar = this.f;
        C8255OooO0o0.OooOO0O(xVar, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
        Ya ya = (Ya) xVar;
        int a = J9.a(i9);
        C5810f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = Ya.P0;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "fireOrientationChange " + ya + ' ' + a);
        }
        ya.b("window.imraid.broadcastEvent('orientationChange','" + a + "');");
    }

    public final void b() {
        Activity activity = (Activity) this.e.get();
        if (!(activity instanceof InMobiAdActivity) ? false : ((InMobiAdActivity) activity).e) {
            try {
                C6052w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.b((Object) null);
                }
            } catch (Exception unused) {
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error while finishing fullscreen view");
            }
        } else {
            C6066x xVar = this.f;
            C8255OooO0o0.OooOO0O(xVar, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            Ya ya = (Ya) xVar;
            ya.setFullScreenActivityContext((Activity) null);
            try {
                ya.a();
            } catch (Exception unused2) {
                I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
            }
            SparseArray sparseArray = InMobiAdActivity.k;
            C6066x xVar2 = this.f;
            C8255OooO0o0.OooOOO0(xVar2, "container");
            InMobiAdActivity.k.remove(xVar2.hashCode());
        }
        this.f.b();
    }

    public final void c() {
        if (!this.h) {
            try {
                this.h = true;
                C6052w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.a((Object) null);
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void d() {
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r5 = this;
            android.widget.RelativeLayout r0 = r5.g
            r1 = 0
            r0.setBackgroundColor(r1)
            android.widget.RelativeLayout$LayoutParams r0 = new android.widget.RelativeLayout$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
            r1 = 10
            r0.addRule(r1)
            com.inmobi.media.x r1 = r5.f
            com.inmobi.media.md r1 = r1.getViewableAd()
            r2 = 0
            if (r1 == 0) goto L_0x001f
            android.view.View r1 = r1.d()
            goto L_0x0020
        L_0x001f:
            r1 = r2
        L_0x0020:
            if (r1 == 0) goto L_0x0037
            android.view.ViewParent r3 = r1.getParent()
            boolean r4 = r3 instanceof android.view.ViewGroup
            if (r4 == 0) goto L_0x002d
            r2 = r3
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
        L_0x002d:
            if (r2 == 0) goto L_0x0032
            r2.removeView(r1)
        L_0x0032:
            android.widget.RelativeLayout r2 = r5.g
            r2.addView(r1, r0)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.D4.f():void");
    }

    public final void g() {
        if (1 == this.f.getPlacementType()) {
            try {
                HashMap hashMap = new HashMap();
                C5923md viewableAd = this.f.getViewableAd();
                if (viewableAd != null) {
                    viewableAd.a(hashMap);
                }
            } catch (Exception unused) {
                C6052w fullScreenEventsListener = this.f.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.a();
                }
            }
        }
    }

    public final void a() {
        C6066x xVar = this.f;
        Ya ya = xVar instanceof Ya ? (Ya) xVar : null;
        if (ya != null) {
            C5810f5 f5Var = ya.i;
            if (f5Var != null) {
                String str = Ya.P0;
                ((C5825g5) f5Var).a(str, Wa.a(ya, str, "TAG", "fireBackButtonPressedEvent "));
            }
            String str2 = ya.C;
            if (str2 != null) {
                ya.a(str2, "broadcastEvent('backButtonPressed')");
            }
            if (!ya.B) {
                try {
                    ya.a();
                } catch (Exception unused) {
                    I6.a((byte) 2, "InMobi", "SDK encountered unexpected error in processing close request");
                }
            }
        }
    }
}
