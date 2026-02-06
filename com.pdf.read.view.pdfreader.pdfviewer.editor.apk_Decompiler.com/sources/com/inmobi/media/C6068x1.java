package com.inmobi.media;

import android.content.Context;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.x1  reason: case insensitive filesystem */
public final class C6068x1 extends K1 {
    public final C6096z1 R = new C6096z1();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C6068x1(Context context, Y y, E0 e0) {
        super(context, y, e0);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(y, "placement");
    }

    public final boolean D0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).c(e, "canProceedToLoad");
        }
        if (f0()) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                ((C5825g5) f5Var2).b(e2, "Some of the dependency libraries for Banner not found");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, 2007);
            return false;
        } else if (1 == Q() || 2 == Q()) {
            String e3 = Q0.e();
            C8255OooO0o0.OooOO0o(e3, "<get-TAG>(...)");
            I6.a((byte) 1, e3, "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                String e4 = Q0.e();
                C8255OooO0o0.OooOO0o(e4, "<get-TAG>(...)");
                ((C5825g5) f5Var3).b(e4, "ad load in progress. ignore load");
            }
            a(53);
            return false;
        } else if (7 == Q()) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, 15);
            I6.a((byte) 1, "InMobi", Mc.j + I().l());
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                String e5 = Q0.e();
                C8255OooO0o0.OooOO0o(e5, "<get-TAG>(...)");
                ((C5825g5) f5Var4).b(e5, "Ad is active. ignore load");
            }
            return false;
        } else {
            if (Q() == 4) {
                if (W()) {
                    C5810f5 f5Var5 = this.j;
                    if (f5Var5 != null) {
                        String e6 = Q0.e();
                        C8255OooO0o0.OooOO0o(e6, "<get-TAG>(...)");
                        ((C5825g5) f5Var5).b(e6, "ad is expired, clearing");
                    }
                    g();
                } else {
                    C5810f5 f5Var6 = this.j;
                    if (f5Var6 != null) {
                        String e7 = Q0.e();
                        C8255OooO0o0.OooOO0o(e7, "<get-TAG>(...)");
                        ((C5825g5) f5Var6).c(e7, "signalCanShowForStateReady");
                    }
                    C5810f5 f5Var7 = this.j;
                    if (f5Var7 != null) {
                        String e8 = Q0.e();
                        C8255OooO0o0.OooOO0o(e8, "<get-TAG>(...)");
                        ((C5825g5) f5Var7).a(e8, "An ad is ready with the ad unit. Signaling ad load success ...");
                    }
                    E0 r = r();
                    if (r == null) {
                        I6.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
                        C5810f5 f5Var8 = this.j;
                        if (f5Var8 != null) {
                            String e9 = Q0.e();
                            C8255OooO0o0.OooOO0o(e9, "<get-TAG>(...)");
                            ((C5825g5) f5Var8).b(e9, "listener is null. load show callback missed");
                        }
                    } else {
                        C5810f5 f5Var9 = this.j;
                        if (f5Var9 != null) {
                            String e10 = Q0.e();
                            C8255OooO0o0.OooOO0o(e10, "<get-TAG>(...)");
                            ((C5825g5) f5Var9).a(e10, "callback - onLoadSuccess");
                        }
                        f(r);
                    }
                    return false;
                }
            }
            e0();
            return true;
        }
    }

    public final void a(B1 b1) {
        C8255OooO0o0.OooOOO0(b1, "audioStatusInternal");
        E0 r = r();
        if (r != null) {
            r.a(b1);
        }
        C6096z1 z1Var = this.R;
        z1Var.getClass();
        if (!z1Var.a && b1 == B1.e) {
            z1Var.a = true;
            X4 x4 = X4.c;
            x4.a = System.currentTimeMillis();
            x4.f4408b++;
        }
    }

    public final void d(short s) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).c(e, "onShowFailure");
        }
        E0 r = r();
        if (r == null) {
            I6.a((byte) 2, "InMobi", "Listener was garbage collected. Unable to give callback");
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                ((C5825g5) f5Var2).b(e2, "listener is null. show fail callback missed. ");
            }
        } else {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                String e3 = Q0.e();
                C8255OooO0o0.OooOO0o(e3, "<get-TAG>(...)");
                ((C5825g5) f5Var3).b(e3, "callback - onAdShowFailed");
            }
            r.d();
        }
        if (s != 0) {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                String e4 = Q0.e();
                ((C5825g5) f5Var4).b(e4, C6075x8.a(e4, "<get-TAG>(...)", "show failed - ", s));
            }
            c(s);
        }
    }

    public final void i(Ya ya) {
        E0 r;
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            String e = Q0.e();
            C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
            ((C5825g5) f5Var).c(e, "onRenderViewVisible");
        }
        if (Q() == 4 && (r = r()) != null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                ((C5825g5) f5Var2).a(e2, "callback - onAdDisplayed");
            }
            d(r);
        }
        super.i(ya);
    }

    public final String q() {
        return MimeTypes.BASE_TYPE_AUDIO;
    }

    public final void a(boolean z) {
        Context d = Kb.d();
        if (d != null) {
            ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
            C5796e6 a = C5781d6.a(d, "audio_pref_file");
            int i = a.a.getInt("user_mute_count", 0);
            C5796e6.a(a, "user_mute_count", z ? Math.max(0, i - 1) : i + 1, false, 4, (Object) null);
        }
    }
}
