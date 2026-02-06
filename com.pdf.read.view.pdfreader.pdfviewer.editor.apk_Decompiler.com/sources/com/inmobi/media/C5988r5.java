package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.r5  reason: case insensitive filesystem */
public final class C5988r5 extends C5908ld {
    public final C6018t7 e;
    public final C5953od f;
    public final C5810f5 g;
    public final String h = "r5";
    public final WeakReference i;
    public final C6102z7 j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5988r5(Context context, C6018t7 t7Var, C5953od odVar, C5810f5 f5Var) {
        super(t7Var);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(t7Var, "mAdContainer");
        C8255OooO0o0.OooOOO0(odVar, "mViewableAd");
        this.e = t7Var;
        this.f = odVar;
        this.g = f5Var;
        this.i = new WeakReference(context);
        this.j = new C6102z7((byte) 1, f5Var);
    }

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "inflate view - deferred - " + z);
        }
        View b2 = this.f.b();
        Context context = (Context) this.e.x.get();
        if (!(b2 == null || context == null)) {
            this.j.a(context, b2, this.e);
        }
        return this.f.a(view, viewGroup, z);
    }

    public final View b() {
        return this.f.b();
    }

    public final X7 c() {
        return this.f.f4537b;
    }

    public final void e() {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "stopTrackingForImpression");
        }
        try {
            Context context = (Context) this.i.get();
            if (context != null) {
                C5810f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String str2 = this.h;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).a(str2, "stop tracking");
                }
                this.j.a(context, this.e);
            }
            this.f.getClass();
        } catch (Exception e2) {
            C5810f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                String str3 = this.h;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).b(str3, "Exception in stopTrackingForImpression with message : " + e2.getMessage());
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            this.f.getClass();
        } catch (Throwable th) {
            this.f.getClass();
            throw th;
        }
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C8255OooO0o0.OooOOO0(friendlyObstructionPurpose, "obstructionCode");
        this.f.getClass();
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "childView");
        this.f.getClass();
    }

    public final void a(HashMap hashMap) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            StringBuilder a = C5871j6.a(str, "TAG", "start tracking impression with ");
            a.append(hashMap != null ? Integer.valueOf(hashMap.size()) : null);
            a.append(" friendlyViews");
            ((C5825g5) f5Var).a(str, a.toString());
        }
        try {
            Context context = (Context) this.i.get();
            View b2 = this.f.b();
            if (!(context == null || b2 == null || this.e.t)) {
                C5810f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String str2 = this.h;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).a(str2, "start tracking");
                }
                this.j.a(context, b2, this.e, this.d.getViewability());
                C6102z7 z7Var = this.j;
                C6018t7 t7Var = this.e;
                z7Var.a(context, b2, t7Var, t7Var.i(), this.d.getViewability());
            }
            this.f.getClass();
        } catch (Exception e2) {
            C5810f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                String str3 = this.h;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).b(str3, "Exception in startTrackingForImpression with message : " + e2.getMessage());
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            this.f.getClass();
        } catch (Throwable th) {
            this.f.getClass();
            throw th;
        }
    }

    public final void a(byte b2) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            ((C5825g5) f5Var).a(str, C6075x8.a(str, "TAG", "onAdEvent - ", b2));
        }
        this.f.getClass();
    }

    public final void a(Context context, byte b2) {
        C5953od odVar;
        C8255OooO0o0.OooOOO0(context, "context");
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            ((C5825g5) f5Var).a(str, C6075x8.a(str, "TAG", "onActivityStateChanged - ", b2));
        }
        if (b2 == 0) {
            try {
                C6102z7 z7Var = this.j;
                z7Var.getClass();
                M4 m4 = (M4) z7Var.d.get(context);
                if (m4 != null) {
                    C8255OooO0o0.OooOO0o(m4.d, "TAG");
                    for (Map.Entry entry : m4.a.entrySet()) {
                        K4 k4 = (K4) entry.getValue();
                        m4.c.a((View) entry.getKey(), k4.a, k4.f4372b);
                    }
                    if (!m4.e.hasMessages(0)) {
                        m4.e.postDelayed(m4.f, m4.g);
                    }
                    m4.c.f();
                }
            } catch (Exception e2) {
                C5810f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String str2 = this.h;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).b(str2, "Exception in onActivityStateChanged with message : " + e2.getMessage());
                }
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(new C5777d2(e2));
                odVar = this.f;
            } catch (Throwable th) {
                this.f.getClass();
                throw th;
            }
        } else if (b2 == 1) {
            C6102z7 z7Var2 = this.j;
            z7Var2.getClass();
            M4 m42 = (M4) z7Var2.d.get(context);
            if (m42 != null) {
                C8255OooO0o0.OooOO0o(m42.d, "TAG");
                m42.c.a();
                m42.e.removeCallbacksAndMessages((Object) null);
                m42.f4383b.clear();
            }
        } else if (b2 == 2) {
            C6102z7 z7Var3 = this.j;
            z7Var3.getClass();
            C5810f5 f5Var3 = z7Var3.f4598b;
            if (f5Var3 != null) {
                String str3 = z7Var3.c;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).a(str3, "Activity destroyed, removing impression tracker");
            }
            M4 m43 = (M4) z7Var3.d.remove(context);
            if (m43 != null) {
                m43.a.clear();
                m43.f4383b.clear();
                m43.c.a();
                m43.e.removeMessages(0);
                m43.c.b();
            }
            if (context instanceof Activity) {
                z7Var3.d.isEmpty();
            }
        } else {
            C5810f5 f5Var4 = this.g;
            if (f5Var4 != null) {
                String str4 = this.h;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var4).b(str4, "UnHandled sate ( " + b2 + " ) received in onActivityStateChanged()");
            }
        }
        odVar = this.f;
        odVar.getClass();
    }

    public final void a() {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "destroy");
        }
        Context context = (Context) this.e.x.get();
        View b2 = this.f.b();
        if (!(context == null || b2 == null)) {
            this.j.a(context, b2, this.e);
        }
        super.a();
        this.i.clear();
        this.f.a();
    }
}
