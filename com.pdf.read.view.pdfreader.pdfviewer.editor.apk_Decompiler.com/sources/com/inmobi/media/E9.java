package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdEvents;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class E9 extends C5908ld {
    public final C5908ld e;
    public C6104z9 f;
    public final C5810f5 g;
    public final String h = "E9";

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public E9(C6018t7 t7Var, C5908ld ldVar, C6104z9 z9Var, C5810f5 f5Var) {
        super(t7Var);
        C8255OooO0o0.OooOOO0(t7Var, "adContainer");
        C8255OooO0o0.OooOOO0(ldVar, "mViewableAd");
        this.e = ldVar;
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
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "inflateView");
        }
        return this.e.d();
    }

    public final void e() {
        try {
            C5810f5 f5Var = this.g;
            if (f5Var != null) {
                String str = this.h;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "stopTrackingForImpression");
            }
            C6104z9 z9Var = this.f;
            if (z9Var != null) {
                z9Var.a();
            }
        } catch (Exception e2) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                String str2 = this.h;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).b(str2, "Exception in stopTrackingForImpression with message : " + e2.getMessage());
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
        this.e.a(view, friendlyObstructionPurpose);
    }

    public final void b(HashMap hashMap) {
        View g2;
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "registerView");
        }
        C6066x xVar = this.a;
        if ((xVar instanceof C6018t7) && (g2 = ((C6018t7) xVar).g()) != null) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                String str2 = this.h;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).a(str2, "creating AD session");
            }
            C6104z9 z9Var = this.f;
            if (z9Var != null) {
                z9Var.a(g2, (Map) hashMap, this.e.b());
            }
        }
    }

    public final void a(View view) {
        C8255OooO0o0.OooOOO0(view, "childView");
        this.e.a(view);
    }

    public final void a(HashMap hashMap) {
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "startTrackingForImpression");
        }
        try {
            if (this.d.getViewability().getOmidConfig().isOmidEnabled()) {
                G9.a.getClass();
                if (Omid.isActive()) {
                    C5810f5 f5Var2 = this.g;
                    if (f5Var2 != null) {
                        String str2 = this.h;
                        C8255OooO0o0.OooOO0o(str2, "TAG");
                        ((C5825g5) f5Var2).a(str2, "OMID enabled and initialised");
                    }
                    b(hashMap);
                    a((byte) 19);
                }
            }
        } catch (Exception e2) {
            C5810f5 f5Var3 = this.g;
            if (f5Var3 != null) {
                String str3 = this.h;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var3).b(str3, "Exception in startTrackingForImpression with message : " + e2.getMessage());
            }
        } catch (Throwable th) {
            this.e.a(hashMap);
            throw th;
        }
        this.e.a(hashMap);
    }

    public final void a(byte b2) {
        C6080y yVar;
        AdEvents adEvents;
        AdEvents adEvents2;
        try {
            C5810f5 f5Var = this.g;
            if (f5Var != null) {
                String str = this.h;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).c(str, "onAdEvent - event - " + b2);
            }
            C6104z9 z9Var = this.f;
            if (z9Var != null && C6104z9.a(z9Var.e, (byte) 2)) {
                byte b3 = (byte) b2;
                if (b3 == 0) {
                    C6080y yVar2 = z9Var.g;
                    if (!(yVar2 == null || (adEvents2 = yVar2.a) == null)) {
                        adEvents2.impressionOccurred();
                    }
                } else if (!(b3 != 19 || (yVar = z9Var.g) == null || (adEvents = yVar.a) == null)) {
                    adEvents.loaded();
                }
            }
        } catch (Exception e2) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                String str2 = this.h;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).b(str2, "Exception in onAdEvent with message : " + e2.getMessage());
            }
        } catch (Throwable th) {
            this.e.a(b2);
            throw th;
        }
        this.e.a(b2);
    }

    public final void a(Context context, byte b2) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.e.a(context, b2);
    }

    public final void a() {
        super.a();
        C5810f5 f5Var = this.g;
        if (f5Var != null) {
            String str = this.h;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "destroy");
        }
        try {
            this.f = null;
        } catch (Exception e2) {
            C5810f5 f5Var2 = this.g;
            if (f5Var2 != null) {
                String str2 = this.h;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).b(str2, "Exception in destroy with message : " + e2.getMessage());
            }
        } finally {
            this.e.a();
        }
    }
}
