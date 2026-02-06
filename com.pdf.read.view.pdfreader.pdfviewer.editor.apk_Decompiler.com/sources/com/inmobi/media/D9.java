package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class D9 extends C5908ld {
    public static final /* synthetic */ int h = 0;
    public final C5923md e;
    public C6104z9 f;
    public final C5810f5 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public D9(C6066x xVar, C5923md mdVar, C6104z9 z9Var, C5810f5 f5Var) {
        super(xVar);
        C8255OooO0o0.OooOOO0(xVar, "adContainer");
        C8255OooO0o0.OooOOO0(mdVar, "mViewableAd");
        this.e = mdVar;
        this.f = z9Var;
        this.g = f5Var;
    }

    public final View a(View view, ViewGroup viewGroup, boolean z) {
        C8255OooO0o0.OooOOO0(viewGroup, "parent");
        return this.e.a(view, viewGroup, z);
    }

    public final View b() {
        return this.e.b();
    }

    public final View d() {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("D9", "inflateView called");
        }
        return this.e.d();
    }

    public final void e() {
        try {
            C5810f5 f5Var = this.g;
            if (f5Var != null) {
                ((C5825g5) f5Var).a("D9", "stopTrackingForImpression");
            }
            C6104z9 z9Var = this.f;
            if (z9Var != null) {
                z9Var.a();
            }
        } catch (Exception e2) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("D9", "Exception in stopTrackingForImpression with message : " + e2.getMessage());
            }
        } catch (Throwable th) {
            this.e.e();
            throw th;
        }
        this.e.e();
    }

    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C8255OooO0o0.OooOOO0(friendlyObstructionPurpose, "obstructionCode");
        C6104z9 z9Var = this.f;
        if (z9Var != null) {
            z9Var.a(view, friendlyObstructionPurpose);
        }
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "childView");
        C6104z9 z9Var = this.f;
        if (z9Var != null) {
            byte b2 = z9Var.e;
            if (b2 > 0) {
                AdSession adSession = z9Var.f;
                if (adSession != null) {
                    adSession.removeFriendlyObstruction(view);
                    return;
                }
                return;
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(new Exception(OooOOO0.SJowARcXwM("Omid AdSession State Error currentState :: ", b2, ", expectedState :: 1"))));
        }
    }

    public final void a(HashMap hashMap) {
        View view;
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("D9", "startTrackingForImpression");
        }
        try {
            if (this.d.getViewability().getOmidConfig().isOmidEnabled()) {
                G9.a.getClass();
                if (Omid.isActive()) {
                    C6066x xVar = this.a;
                    if (xVar instanceof C6018t7) {
                        C6018t7 t7Var = (C6018t7) xVar;
                        view = t7Var.H;
                        if (view == null) {
                            view = t7Var.I;
                        }
                    } else {
                        View b2 = this.e.b();
                        view = b2 instanceof WebView ? (WebView) b2 : null;
                    }
                    if (view != null) {
                        C5810f5 f5Var2 = this.g;
                        if (f5Var2 != null) {
                            ((C5825g5) f5Var2).a("D9", "creating OMSDK session");
                        }
                        C6104z9 z9Var = this.f;
                        if (z9Var != null) {
                            z9Var.a(view, (Map) hashMap, (View) null);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            C5810f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("D9", "Exception in startTrackingForImpression with message : " + e2.getMessage());
            }
        } catch (Throwable th) {
            this.e.a(hashMap);
            throw th;
        }
        this.e.a(hashMap);
    }

    public final void a(byte b2) {
        this.e.a(b2);
    }

    public final void a(Context context, byte b2) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.e.a(context, b2);
    }

    public final void a() {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("D9", "destroy");
        }
        super.a();
        try {
            this.f = null;
        } catch (Exception e2) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("D9", "Exception in destroy with message", e2);
            }
        } finally {
            this.e.a();
        }
    }
}
