package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.q5  reason: case insensitive filesystem */
public final class C5975q5 extends C5923md {
    public final C5938nd e;
    public final C4 f;
    public final C5810f5 g;
    public final String h = "q5";

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5975q5(Ya ya, C5938nd ndVar, C4 c4, C5810f5 f5Var) {
        super(ya);
        C8255OooO0o0.OooOOO0(ya, "container");
        C8255OooO0o0.OooOOO0(ndVar, "mViewableAd");
        C8255OooO0o0.OooOOO0(c4, "htmlAdTracker");
        this.e = ndVar;
        this.f = c4;
        this.g = f5Var;
    }

    public final void a(byte b2) {
    }

    public final View b() {
        return this.e.b();
    }

    public final X7 c() {
        return this.e.f4537b;
    }

    public final View d() {
        return this.e.d();
    }

    public final void e() {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "stopTrackingForImpression");
        }
        View b2 = this.e.b();
        if (b2 != null) {
            this.f.a(b2);
            this.e.getClass();
        }
    }

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        View b2 = this.e.b();
        if (b2 != null) {
            this.f.a(b2);
            this.f.b(b2);
        }
        C5938nd ndVar = this.e;
        ndVar.getClass();
        return ndVar.d();
    }

    public final void a(HashMap hashMap) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            StringBuilder a = C5871j6.a(str, "TAG", "startTrackingForImpression with ");
            a.append(hashMap != null ? Integer.valueOf(hashMap.size()) : null);
            a.append(" friendly views");
            ((C5825g5) f5Var).a(str, a.toString());
        }
        View b2 = this.e.b();
        if (b2 != null) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                String str2 = this.h;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).a(str2, "start tracking");
            }
            AdConfig.ViewabilityConfig viewability = this.d.getViewability();
            C6066x xVar = this.a;
            C8255OooO0o0.OooOO0O(xVar, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            Ya ya = (Ya) xVar;
            ya.setFriendlyViews(hashMap);
            C4 c4 = this.f;
            c4.getClass();
            C8255OooO0o0.OooOOO0(viewability, "viewabilityConfig");
            C5810f5 f5Var3 = c4.f;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).c("HtmlAdTracker", "startTrackingForImpression");
            }
            if (c4.a == 0) {
                C5810f5 f5Var4 = c4.f;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).b("HtmlAdTracker", "impression type is loaded. return");
                }
            } else if (C8255OooO0o0.OooO0o(c4.f4337b, "video") || C8255OooO0o0.OooO0o(c4.f4337b, MimeTypes.BASE_TYPE_AUDIO)) {
                C5810f5 f5Var5 = c4.f;
                if (f5Var5 != null) {
                    ((C5825g5) f5Var5).b("HtmlAdTracker", "creative type is video and audio. return");
                }
            } else {
                byte b3 = c4.a;
                M4 m4 = c4.g;
                if (m4 == null) {
                    C5810f5 f5Var6 = c4.f;
                    if (f5Var6 != null) {
                        ((C5825g5) f5Var6).c("HtmlAdTracker", C2371HISPj7KHQ7.cWbN6pumKk(b3, "creating Visibility Tracker for "));
                    }
                    F4 f4 = new F4(viewability, b3, c4.f);
                    C5810f5 f5Var7 = c4.f;
                    if (f5Var7 != null) {
                        ((C5825g5) f5Var7).c("HtmlAdTracker", C2371HISPj7KHQ7.cWbN6pumKk(b3, "creating Impression Tracker for "));
                    }
                    M4 m42 = new M4(viewability, f4, c4.j);
                    c4.g = m42;
                    m4 = m42;
                }
                C5810f5 f5Var8 = c4.f;
                if (f5Var8 != null) {
                    ((C5825g5) f5Var8).c("HtmlAdTracker", "impression tracker add view");
                }
                m4.a(b2, b2, c4.d, c4.c);
            }
            C4 c42 = this.f;
            rd visibility_change_listener = ya.getVISIBILITY_CHANGE_LISTENER();
            c42.getClass();
            C8255OooO0o0.OooOOO0(visibility_change_listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            C5810f5 f5Var9 = c42.f;
            if (f5Var9 != null) {
                ((C5825g5) f5Var9).c("HtmlAdTracker", "startTrackingForVisibility");
            }
            F4 f42 = c42.h;
            if (f42 == null) {
                f42 = new F4(viewability, (byte) 1, c42.f);
                B4 b4 = new B4(c42);
                C5810f5 f5Var10 = f42.e;
                if (f5Var10 != null) {
                    ((C5825g5) f5Var10).c("VisibilityTracker", "setVisibilityTrackerListener logger");
                }
                f42.j = b4;
                c42.h = f42;
            }
            c42.i.put(b2, visibility_change_listener);
            f42.a(b2, b2, c42.e);
            this.e.getClass();
        }
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C8255OooO0o0.OooOOO0(friendlyObstructionPurpose, "obstructionCode");
        this.e.getClass();
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "childView");
        this.e.getClass();
    }

    public final void a(Context context, byte b2) {
        C5938nd ndVar;
        C8255OooO0o0.OooOOO0(context, "context");
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            ((C5825g5) f5Var).a(str, C6075x8.a(str, "TAG", "onActivityStateChanged - state - ", b2));
        }
        if (b2 == 0) {
            try {
                this.f.a();
            } catch (Exception e2) {
                C5810f5 f5Var2 = this.g;
                if (f5Var2 != null) {
                    String str2 = this.h;
                    C8255OooO0o0.OooOO0o(str2, "TAG");
                    ((C5825g5) f5Var2).b(str2, "Exception in onActivityStateChanged with message : " + e2.getMessage());
                }
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(new C5777d2(e2));
                ndVar = this.e;
            } catch (Throwable th) {
                this.e.getClass();
                throw th;
            }
        } else if (b2 == 1) {
            this.f.b();
        } else if (b2 == 2) {
            C4 c4 = this.f;
            C5810f5 f5Var3 = c4.f;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).c("HtmlAdTracker", "onActivityDestroyed");
            }
            M4 m4 = c4.g;
            if (m4 != null) {
                m4.a.clear();
                m4.f4383b.clear();
                m4.c.a();
                m4.e.removeMessages(0);
                m4.c.b();
            }
            c4.g = null;
            F4 f4 = c4.h;
            if (f4 != null) {
                f4.b();
            }
            c4.h = null;
        } else {
            C8255OooO0o0.OooOO0o(this.h, "TAG");
        }
        ndVar = this.e;
        ndVar.getClass();
    }

    public final void a() {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "destroy");
        }
        View b2 = this.e.b();
        if (b2 != null) {
            this.f.a(b2);
            this.f.b(b2);
        }
        super.a();
        this.e.a();
    }
}
