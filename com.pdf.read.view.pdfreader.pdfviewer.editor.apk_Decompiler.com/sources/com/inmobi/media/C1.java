package com.inmobi.media;

import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.ironsource.d9;
import com.ironsource.sv;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.HashMap;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0oo0OOO.C6572Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class C1 extends Mc {
    public C6068x1 o;
    public C6068x1 p;
    public C6068x1 q;
    public C6068x1 r;

    public C1(InMobiAudio.a aVar) {
        C8255OooO0o0.OooOOO0(aVar, "callbacks");
        b((PublisherCallbacks) aVar);
    }

    public final void a(byte[] bArr, PublisherCallbacks publisherCallbacks) {
        C8255OooO0o0.OooOOO0(publisherCallbacks, "callbacks");
    }

    public final void b(AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).c(str, "onAdFetchSuccess " + this);
        }
        C6068x1 x1Var = this.r;
        if ((x1Var != null ? x1Var.m() : null) == null) {
            C5810f5 p3 = p();
            if (p3 != null) {
                String str2 = D1.a;
                C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
                ((C5825g5) p3).b(str2, "adObject is null, fetch failed");
            }
            a((Q0) null, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        C5810f5 p4 = p();
        if (p4 != null) {
            String str3 = D1.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) p4).a(str3, "Ad fetch successful, calling loadIntoView()");
        }
        super.b(adMetaInfo);
        s().post(new C6572Wja3o2vx62(this, adMetaInfo, 1));
    }

    public final void c(AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).c(str, "onAdLoadSucceeded " + this);
        }
        super.c(adMetaInfo);
        a((byte) 0);
        C5810f5 p3 = p();
        if (p3 != null) {
            String str2 = D1.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) p3).d(str2, "AdManager state - CREATED");
        }
        C5810f5 p4 = p();
        if (p4 != null) {
            String str3 = D1.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) p4).a(str3, "Ad load successful, providing callback");
        }
        s().post(new C6572Wja3o2vx62(this, adMetaInfo, 0));
    }

    public final void d() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).a(str, "onAdShowFailed " + this);
        }
        s().post(new C4299cWbN6pumKk(this, 27));
    }

    public final Q0 j() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).c(str, "shouldUseForegroundUnit " + this);
        }
        C6068x1 x1Var = this.q;
        Byte valueOf = x1Var != null ? Byte.valueOf(x1Var.Q()) : null;
        C5810f5 p3 = p();
        if (p3 != null) {
            String str2 = D1.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) p3).d(str2, "State - " + valueOf);
        }
        return ((valueOf == null || valueOf.byteValue() != 4) && (valueOf == null || valueOf.byteValue() != 7) && (valueOf == null || valueOf.byteValue() != 6)) ? this.r : this.q;
    }

    public final void w() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).a(str, "submitAdLoadCalled " + this);
        }
        C6068x1 x1Var = this.r;
        if (x1Var != null) {
            x1Var.t0();
        }
    }

    public final void x() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).c(str, "registerLifeCycleCallbacks " + this);
        }
        C6068x1 x1Var = this.o;
        if (x1Var != null) {
            x1Var.H0();
        }
        C6068x1 x1Var2 = this.p;
        if (x1Var2 != null) {
            x1Var2.H0();
        }
    }

    public final void y() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).a(str, "loadIntoView " + this);
        }
        C6068x1 x1Var = this.r;
        if (x1Var == null) {
            throw new IllegalStateException(Mc.m);
        } else if (a("InMobi", x1Var.I().toString())) {
            a((byte) 8);
            C5810f5 p3 = p();
            if (p3 != null) {
                String str2 = D1.a;
                C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
                ((C5825g5) p3).d(str2, "AdManager state - LOADING_INTO_VIEW");
            }
            x1Var.j0();
        }
    }

    public static final void a(C1 c1, AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(c1, "this$0");
        C8255OooO0o0.OooOOO0(adMetaInfo, "$info");
        PublisherCallbacks l = c1.l();
        if (l != null) {
            l.onAdFetchSuccessful(adMetaInfo);
        }
    }

    public final void a(Q0 q0, InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).b(str, sv.f5225b);
        }
        C5810f5 p3 = p();
        if (p3 != null) {
            ((C5825g5) p3).a();
        }
    }

    public static final void a(C1 c1) {
        C8255OooO0o0.OooOOO0(c1, "this$0");
        C5810f5 p2 = c1.p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).a(str, "callback - onAdDisplayFailed");
        }
        PublisherCallbacks l = c1.l();
        if (l != null) {
            l.onAdDisplayFailed();
        }
        C5810f5 p3 = c1.p();
        if (p3 != null) {
            ((C5825g5) p3).a();
        }
    }

    public final void a(AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).a(str, "onAdDisplayed");
        }
        super.a(adMetaInfo);
        Q0 j = j();
        if (j != null) {
            j.x0();
        }
    }

    public static final void b(C1 c1, AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(c1, "this$0");
        C8255OooO0o0.OooOOO0(adMetaInfo, "$info");
        PublisherCallbacks l = c1.l();
        if (l != null) {
            l.onAdLoadSucceeded(adMetaInfo);
        }
    }

    public final void b() {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).a(str, "onAdDismissed " + this);
        }
        a((byte) 0);
        C5810f5 p3 = p();
        if (p3 != null) {
            String str2 = D1.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) p3).d(str2, "AdManager state - CREATED");
        }
        C5810f5 p4 = p();
        if (p4 != null) {
            ((C5825g5) p4).a();
        }
        super.b();
    }

    public final void a(InMobiAudio inMobiAudio) {
        C8255OooO0o0.OooOOO0(inMobiAudio, MimeTypes.BASE_TYPE_AUDIO);
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).a(str, "show called");
        }
        try {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                a((RelativeLayout) inMobiAudio);
            } else {
                s().post(new C4504eyd3OXAZgV(18, this, inMobiAudio));
            }
        } catch (Exception e) {
            C6068x1 x1Var = this.r;
            if (x1Var != null) {
                x1Var.d(26);
            }
            String str2 = D1.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            I6.a((byte) 1, str2, "Unable to show ad; SDK encountered an unexpected error");
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).b(str2, Ed.a(e, C5871j6.a(str2, "access$getTAG$p(...)", "Show failed with unexpected error: ")));
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void b(String str) {
        C8255OooO0o0.OooOOO0(str, d9.h.O);
        C5810f5 p2 = p();
        if (p2 != null) {
            String str2 = D1.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) p2).a(str2, "load 1 " + this);
        }
        C6068x1 x1Var = this.r;
        if (x1Var != null && a("InMobi", x1Var.I().toString(), l()) && x1Var.e((byte) 1)) {
            a((byte) 1);
            C5810f5 p3 = p();
            if (p3 != null) {
                String str3 = D1.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) p3).d(str3, "AdManager state - LOADING");
            }
            d((AdMetaInfo) null);
            x1Var.e(str);
            x1Var.e(false);
        }
    }

    public static final void a(C1 c1, RelativeLayout relativeLayout) {
        C8255OooO0o0.OooOOO0(c1, "this$0");
        C8255OooO0o0.OooOOO0(relativeLayout, "$audio");
        c1.a(relativeLayout);
    }

    public final void a(RelativeLayout relativeLayout) {
        C6066x k;
        Y I;
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).a(str, "showAudioAd");
        }
        C6068x1 x1Var = this.q;
        if (x1Var != null ? x1Var.E0() : false) {
            String str2 = D1.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            I6.a((byte) 1, str2, "An ad is currently being viewed by the user. Please wait for the user to close the ad before showing another ad.");
            C5810f5 p3 = p();
            if (p3 != null) {
                ((C5825g5) p3).b(str2, "ad is active");
            }
            C6068x1 x1Var2 = this.r;
            if (x1Var2 != null) {
                x1Var2.d(15);
                return;
            }
            return;
        }
        C6068x1 x1Var3 = this.r;
        if (x1Var3 != null) {
            C5810f5 f5Var = x1Var3.j;
            if (f5Var != null) {
                String e = Q0.e();
                C8255OooO0o0.OooOO0o(e, "<get-TAG>(...)");
                ((C5825g5) f5Var).c(e, "canProceedToShow");
            }
            if (x1Var3.W()) {
                String e2 = Q0.e();
                C8255OooO0o0.OooOO0o(e2, "<get-TAG>(...)");
                I6.a((byte) 1, e2, "Ad Show has failed because current ad is expired. Please call load() again.");
                C5810f5 f5Var2 = x1Var3.j;
                if (f5Var2 != null) {
                    String e3 = Q0.e();
                    C8255OooO0o0.OooOO0o(e3, "<get-TAG>(...)");
                    ((C5825g5) f5Var2).b(e3, "ad is expired");
                }
                C5810f5 f5Var3 = x1Var3.j;
                if (f5Var3 != null) {
                    String e4 = Q0.e();
                    C8255OooO0o0.OooOO0o(e4, "<get-TAG>(...)");
                    ((C5825g5) f5Var3).d(e4, "AdUnit " + x1Var3 + " state - CREATED");
                }
                x1Var3.d((byte) 0);
                x1Var3.d(2153);
                return;
            }
            byte Q = x1Var3.Q();
            if (Q == 1 || Q == 2) {
                I6.a((byte) 1, "InMobi", "Ad Load is not complete. Please wait for the Ad to be in a ready state before calling show.");
                C5810f5 f5Var4 = x1Var3.j;
                if (f5Var4 != null) {
                    String e5 = Q0.e();
                    C8255OooO0o0.OooOO0o(e5, "<get-TAG>(...)");
                    ((C5825g5) f5Var4).b(e5, "ad is not ready");
                }
                C5810f5 f5Var5 = x1Var3.j;
                if (f5Var5 != null) {
                    String e6 = Q0.e();
                    C8255OooO0o0.OooOO0o(e6, "<get-TAG>(...)");
                    ((C5825g5) f5Var5).a(e6, "callback - onShowFailure");
                }
                x1Var3.d(2152);
            } else if (Q == 3) {
                I6.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                x1Var3.d(0);
                C5810f5 f5Var6 = x1Var3.j;
                if (f5Var6 != null) {
                    String e7 = Q0.e();
                    C8255OooO0o0.OooOO0o(e7, "<get-TAG>(...)");
                    ((C5825g5) f5Var6).a(e7, "callback - onShowFailure");
                }
                C5810f5 f5Var7 = x1Var3.j;
                if (f5Var7 != null) {
                    String e8 = Q0.e();
                    C8255OooO0o0.OooOO0o(e8, "<get-TAG>(...)");
                    ((C5825g5) f5Var7).b(e8, "ad is failed");
                }
            } else if (Q == 8) {
                I6.a((byte) 1, "InMobi", "Ad Load has Failed. Please call load() again.");
                x1Var3.d(0);
                C5810f5 f5Var8 = x1Var3.j;
                if (f5Var8 != null) {
                    String e9 = Q0.e();
                    C8255OooO0o0.OooOO0o(e9, "<get-TAG>(...)");
                    ((C5825g5) f5Var8).a(e9, "callback - onShowFailure");
                }
                C5810f5 f5Var9 = x1Var3.j;
                if (f5Var9 != null) {
                    String e10 = Q0.e();
                    C8255OooO0o0.OooOO0o(e10, "<get-TAG>(...)");
                    ((C5825g5) f5Var9).b(e10, "ad is unloaded");
                }
            } else if (Q == 0) {
                I6.a((byte) 1, "InMobi", "Ad Show has Failed. Please call load() before calling show().");
                x1Var3.d(0);
                C5810f5 f5Var10 = x1Var3.j;
                if (f5Var10 != null) {
                    String e11 = Q0.e();
                    C8255OooO0o0.OooOO0o(e11, "<get-TAG>(...)");
                    ((C5825g5) f5Var10).a(e11, "callback - onShowFailure");
                }
                C5810f5 f5Var11 = x1Var3.j;
                if (f5Var11 != null) {
                    String e12 = Q0.e();
                    C8255OooO0o0.OooOO0o(e12, "<get-TAG>(...)");
                    ((C5825g5) f5Var11).b(e12, "show called before load");
                }
            } else {
                C5810f5 p4 = p();
                if (p4 != null) {
                    String str3 = D1.a;
                    C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                    ((C5825g5) p4).a(str3, "swapAdUnits " + this);
                }
                C6068x1 x1Var4 = this.q;
                if (C8255OooO0o0.OooO0o(x1Var4, this.o)) {
                    this.q = this.p;
                    this.r = this.o;
                } else if (C8255OooO0o0.OooO0o(x1Var4, this.p) || x1Var4 == null) {
                    this.q = this.o;
                    this.r = this.p;
                }
                C5810f5 p5 = p();
                if (p5 != null) {
                    String str4 = D1.a;
                    C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                    ((C5825g5) p5).a(str4, "displayAd " + this);
                }
                C6068x1 x1Var5 = this.q;
                if (x1Var5 != null && (k = x1Var5.k()) != null) {
                    Ya ya = (Ya) k;
                    C5923md viewableAd = ya.getViewableAd();
                    C6068x1 x1Var6 = this.q;
                    if (!(x1Var6 == null || (I = x1Var6.I()) == null || !I.p())) {
                        ya.e();
                    }
                    ViewParent parent = ya.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    View d = viewableAd.d();
                    viewableAd.a((HashMap) null);
                    C6068x1 x1Var7 = this.r;
                    if (x1Var7 != null) {
                        x1Var7.F0();
                    }
                    if (viewGroup == null) {
                        relativeLayout.addView(d, layoutParams);
                    } else {
                        viewGroup.removeAllViews();
                        viewGroup.addView(d, layoutParams);
                    }
                    C6068x1 x1Var8 = this.r;
                    if (x1Var8 != null) {
                        x1Var8.g();
                    }
                }
            }
        }
    }

    public final void a(short s) {
        C5810f5 p2 = p();
        if (p2 != null) {
            String str = D1.a;
            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
            ((C5825g5) p2).b(str, "submitAdLoadDroppedAtSDK " + this);
        }
        C6068x1 x1Var = this.r;
        if (x1Var != null) {
            x1Var.a(s);
        }
    }
}
