package com.inmobi.media;

import android.app.Activity;
import android.content.Intent;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.ironsource.d9;
import java.lang.ref.WeakReference;
import java.util.Objects;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o000Oooo.o00000;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class P4 implements L9 {
    public final WeakReference a;

    /* renamed from: b  reason: collision with root package name */
    public C6066x f4403b;
    public P c;
    public RelativeLayout d;
    public Q3 e;
    public I9 f = J9.a(N3.g());
    public float g = 1.0f;
    public C5810f5 h;
    public final O4 i = new O4(this);
    public final N4 j = new N4(this);

    public P4(InMobiAdActivity inMobiAdActivity) {
        C8255OooO0o0.OooOOO0(inMobiAdActivity, "activity");
        this.a = new WeakReference(inMobiAdActivity);
    }

    public final void a(Intent intent, SparseArray sparseArray) {
        boolean z;
        Window window;
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        C8255OooO0o0.OooOOO0(sparseArray, "adContainers");
        if (intent.hasExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX")) {
            C6066x xVar = (C6066x) sparseArray.get(intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", -1));
            if (xVar == null) {
                b();
                return;
            }
            int intExtra = intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 0);
            if (intExtra == 0) {
                C6052w fullScreenEventsListener = xVar.getFullScreenEventsListener();
                if (fullScreenEventsListener != null) {
                    fullScreenEventsListener.a();
                }
                b();
                return;
            }
            if (intent.getBooleanExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", false) && (this.a.get() instanceof InMobiAdActivity)) {
                Object obj = this.a.get();
                C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                if (!((InMobiAdActivity) obj).g) {
                    Object obj2 = this.a.get();
                    C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                    ((InMobiAdActivity) obj2).g = true;
                    if (!(xVar instanceof Ya)) {
                        z = false;
                    } else {
                        z = ((Ya) xVar).H0;
                    }
                    if (z) {
                        C5810f5 f5Var = this.h;
                        if (f5Var != null) {
                            ((C5825g5) f5Var).a("InMobiActivityViewHandler", "showInImmersiveMode");
                        }
                        Object obj3 = this.a.get();
                        InMobiAdActivity inMobiAdActivity = obj3 instanceof InMobiAdActivity ? (InMobiAdActivity) obj3 : null;
                        if (!(inMobiAdActivity == null || (window = inMobiAdActivity.getWindow()) == null)) {
                            E3 e3 = E3.a;
                            if (e3.z()) {
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                attributes.layoutInDisplayCutoutMode = 3;
                                window.setAttributes(attributes);
                                DxDJysLV5r.OooOoOO(window, false);
                            } else if (e3.x()) {
                                WindowManager.LayoutParams attributes2 = window.getAttributes();
                                attributes2.layoutInDisplayCutoutMode = 1;
                                window.setAttributes(attributes2);
                                DxDJysLV5r.OooOoOO(window, false);
                            }
                            if (e3.z()) {
                                o00000 o00000 = new o00000(window.getDecorView(), window);
                                o00000.BsUTWEAMAI();
                                o00000.HISPj7KHQ7(7);
                                o00000.HISPj7KHQ7(128);
                            } else if (e3.F()) {
                                window.getDecorView().setSystemUiVisibility(5638);
                            }
                        }
                    } else {
                        Activity activity = (Activity) this.a.get();
                        if (activity != null) {
                            try {
                                activity.requestWindowFeature(1);
                                activity.getWindow().setFlags(1024, 1024);
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            if ((200 != intExtra || "html".equals(xVar.getMarkupType())) && ((202 != intExtra || "htmlUrl".equals(xVar.getMarkupType())) && (201 != intExtra || "inmobiJson".equals(xVar.getMarkupType())))) {
                try {
                    this.f4403b = xVar;
                    xVar.setFullScreenActivityContext((Activity) this.a.get());
                    a();
                    Activity activity2 = (Activity) this.a.get();
                    if (activity2 != null) {
                        RelativeLayout relativeLayout = new RelativeLayout(activity2);
                        relativeLayout.setId(65534);
                        this.d = relativeLayout;
                    }
                    a(xVar);
                    P p = this.c;
                    if (p != null) {
                        p.f();
                    }
                    Activity activity3 = (Activity) this.a.get();
                    if (activity3 != null) {
                        FrameLayout frameLayout = (FrameLayout) activity3.findViewById(16908290);
                        RelativeLayout relativeLayout2 = frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null;
                        RelativeLayout relativeLayout3 = this.d;
                        if (relativeLayout3 != null) {
                            if (relativeLayout2 != null) {
                                RelativeLayout relativeLayout4 = (RelativeLayout) relativeLayout2.findViewById(65534);
                                if (relativeLayout4 != null) {
                                    relativeLayout2.removeView(relativeLayout4);
                                }
                                relativeLayout2.addView(relativeLayout3);
                                P p2 = this.c;
                                if (p2 != null) {
                                    p2.e();
                                }
                            }
                        }
                    }
                    if (xVar instanceof Ya) {
                        ((Ya) xVar).setEmbeddedBrowserJSCallbacks(this.j);
                    }
                    if (xVar instanceof Ya) {
                        Q3 q3 = this.e;
                        if (q3 != null) {
                            q3.setUserLeftApplicationListener(((Ya) xVar).getListener());
                        }
                    }
                } catch (Exception e2) {
                    xVar.setFullScreenActivityContext((Activity) null);
                    C6052w fullScreenEventsListener2 = xVar.getFullScreenEventsListener();
                    if (fullScreenEventsListener2 != null) {
                        fullScreenEventsListener2.a();
                    }
                    b();
                    C6058w5 w5Var = C6058w5.a;
                    C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
                }
            } else {
                C6052w fullScreenEventsListener3 = xVar.getFullScreenEventsListener();
                if (fullScreenEventsListener3 != null) {
                    fullScreenEventsListener3.a();
                }
                b();
            }
        } else {
            b();
        }
    }

    public final void b() {
        Activity activity = (Activity) this.a.get();
        if (activity instanceof InMobiAdActivity) {
            ((InMobiAdActivity) activity).finish();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r5 = this;
            com.inmobi.media.Q3 r0 = r5.e
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            com.inmobi.media.x r0 = r5.f4403b
            r1 = 1
            if (r0 == 0) goto L_0x002b
            boolean r2 = r0 instanceof com.inmobi.media.Ya
            if (r2 != 0) goto L_0x0010
            r0 = 0
            goto L_0x0014
        L_0x0010:
            com.inmobi.media.Ya r0 = (com.inmobi.media.Ya) r0
            boolean r0 = r0.H0
        L_0x0014:
            if (r0 != 0) goto L_0x0026
            java.lang.ref.WeakReference r0 = r5.a
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 == 0) goto L_0x002b
            boolean r0 = com.inmobi.media.C6083y2.a((android.content.Context) r0)
            if (r0 != r1) goto L_0x002b
        L_0x0026:
            com.inmobi.media.O3 r0 = com.inmobi.media.N3.h()
            goto L_0x002f
        L_0x002b:
            com.inmobi.media.O3 r0 = com.inmobi.media.N3.d()
        L_0x002f:
            int r2 = r0.a
            float r2 = (float) r2
            float r3 = r0.c
            float r2 = r2 * r3
            int r0 = r0.f4397b
            float r0 = (float) r0
            float r0 = r0 * r3
            com.inmobi.media.I9 r3 = r5.f
            boolean r3 = com.inmobi.media.J9.b(r3)
            r4 = -1
            if (r3 == 0) goto L_0x004f
            float r0 = (float) r1
            float r1 = r5.g
            float r0 = r0 - r1
            float r0 = r0 * r2
            int r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r0)
            r5.a((int) r0, (int) r4)
            goto L_0x005b
        L_0x004f:
            float r1 = (float) r1
            float r2 = r5.g
            float r1 = r1 - r2
            float r1 = r1 * r0
            int r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.OoooOO0(r1)
            r5.a((int) r4, (int) r0)
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.P4.c():void");
    }

    public final void d() {
        try {
            Q3 q3 = this.e;
            if (q3 != null) {
                ViewParent parent = q3.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(q3);
                }
                ViewParent parent2 = q3.getParent();
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.post(new C6573cWbN6pumKk(q3, 1));
                }
            }
            Q3 q32 = this.e;
            if (q32 != null) {
                Y3 y3 = q32.c;
                if (y3 != null) {
                    y3.destroy();
                }
                q32.c = null;
                q32.d = null;
                q32.e = null;
                Pd pd = q32.g;
                if (pd != null) {
                    pd.a();
                }
                q32.removeAllViews();
            }
            this.e = null;
        } catch (Exception unused) {
        }
    }

    public final void a() {
        Activity activity = (Activity) this.a.get();
        if (activity != null) {
            FrameLayout frameLayout = (FrameLayout) activity.findViewById(16908290);
            if ((frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null) == null) {
                RelativeLayout relativeLayout = new RelativeLayout(activity);
                relativeLayout.setId(65519);
                relativeLayout.setBackgroundColor(0);
                frameLayout.removeAllViews();
                frameLayout.addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
            }
        }
    }

    public final void a(C6066x xVar) {
        RelativeLayout relativeLayout;
        P p;
        boolean z;
        if (((Activity) this.a.get()) != null && (relativeLayout = this.d) != null) {
            String markupType = xVar.getMarkupType();
            int hashCode = markupType.hashCode();
            if (hashCode != -1084172778) {
                if (hashCode == 3213227 ? markupType.equals("html") : !(hashCode != 1236050372 || !markupType.equals("htmlUrl"))) {
                    p = new D4(this.a, xVar, relativeLayout);
                }
                throw new IllegalArgumentException("InMobiActivityViewHandler: Unknown Markup type");
            }
            if (markupType.equals("inmobiJson")) {
                p = new C5751b6(this.a, xVar, relativeLayout);
            }
            throw new IllegalArgumentException("InMobiActivityViewHandler: Unknown Markup type");
            this.c = p;
            p.a(this.f);
            p.c = this.g;
            if (!(xVar instanceof Ya)) {
                z = false;
            } else {
                z = ((Ya) xVar).H0;
            }
            p.d = z;
        }
    }

    public final void a(I9 i9) {
        C8255OooO0o0.OooOOO0(i9, d9.h.n);
        if (((Activity) this.a.get()) != null) {
            P p = this.c;
            if (p != null) {
                p.a(i9);
            }
            I9 i92 = this.f;
            if (i92 == i9 || J9.b(i92) == J9.b(i9)) {
                Objects.toString(i9);
                this.f = i9;
                return;
            }
            Objects.toString(i9);
            this.f = i9;
            P p2 = this.c;
            if (p2 != null) {
                p2.e();
            }
            c();
        }
    }

    public static final void a(P4 p4) {
        p4.g = 1.0f;
        P p = p4.c;
        if (p != null) {
            p.c = 1.0f;
            p.e();
        }
        Q3 q3 = p4.e;
        if (q3 != null) {
            q3.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        }
        p4.d();
    }

    public static final void a(Q3 q3) {
        C8255OooO0o0.OooOOO0(q3, "$this_run");
        q3.getParent().requestLayout();
    }

    public final void a(int i2, int i3) {
        RelativeLayout.LayoutParams layoutParams;
        Activity activity = (Activity) this.a.get();
        if (activity != null) {
            J9.b(this.f);
            if (J9.b(this.f)) {
                layoutParams = C3038OoooO.BsUTWEAMAI(i2, i3, 11);
            } else {
                layoutParams = C3038OoooO.BsUTWEAMAI(i2, i3, 12);
            }
            RelativeLayout relativeLayout = (RelativeLayout) ((FrameLayout) activity.findViewById(16908290)).findViewById(65519);
            C8255OooO0o0.OooOO0(relativeLayout);
            if (((RelativeLayout) relativeLayout.findViewById(65518)) != null) {
                Q3 q3 = this.e;
                if (q3 != null) {
                    q3.setLayoutParams(layoutParams);
                    return;
                }
                return;
            }
            Q3 q32 = this.e;
            if (q32 != null) {
                relativeLayout.addView(q32, layoutParams);
            }
        }
    }
}
