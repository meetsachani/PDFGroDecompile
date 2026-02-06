package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.ironsource.d9;
import com.ironsource.x4;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OOoO.OooO0OO;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0oo0OOO.C6545OooOoOO;
import oOOO0O0O.o0oo0OOO.C6546OooOoo;
import oOOO0O0O.o0oo0OOO.C6547OooOoo0;
import oOOO0O0O.o0oo0OOO.C6548OooOooO;
import oOOO0O0O.o0oo0OOO.C6549OooOooo;
import oOOO0O0O.oO0OooOO.C8024DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class X5 {
    public final Ya a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4439b;
    public K9 c;
    public C5810f5 d;

    public X5(int i, Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "mRenderView");
        this.a = ya;
        this.f4439b = i;
    }

    public static final void a(X5 x5, String str, String str2) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        C5946o6.a(x5.a.getLandingPageHandler(), MRAIDPresenter.OPEN, str, str2, (C6017t6) null, false, 24);
    }

    public static final void b(X5 x5, String str, String str2) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        try {
            x5.a.getLandingPageHandler().d("openEmbedded", str, str2, (C6017t6) null);
        } catch (Exception e) {
            x5.a.a(str, "Unexpected error", "openEmbedded");
            I6.a((byte) 1, "InMobi", "Failed to open URL; SDK encountered unexpected error");
            C5810f5 f5Var = x5.d;
            if (f5Var != null) {
                String str3 = Y5.a;
                ((C5825g5) f5Var).b(str3, Ed.a(e, C5871j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling openEmbedded() request from creative; ")));
            }
        }
    }

    public static final void c(X5 x5, String str, String str2) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        C5946o6.a(x5.a.getLandingPageHandler(), "openWithoutTracker", str, str2, (C6017t6) null, true, 8);
    }

    public static final void d(X5 x5, String str, String str2) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        try {
            Ya ya = x5.a;
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (true) {
                if (i > length) {
                    break;
                }
                boolean z2 = C8255OooO0o0.OooOOo(str2.charAt(!z ? i : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            ya.b(str, str2.subSequence(i, length + 1).toString());
        } catch (Exception e) {
            x5.a.a(str, "Unexpected error", "playVideo");
            I6.a((byte) 1, "InMobi", "Error playing video; SDK encountered an unexpected error");
            C5810f5 f5Var = x5.d;
            if (f5Var != null) {
                String str3 = Y5.a;
                ((C5825g5) f5Var).b(str3, Ed.a(e, C5871j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling playVideo() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void asyncPing(@Nullable String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str2, "url");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            ((C5825g5) f5Var).a(str3, C5886k6.a(str3, "access$getTAG$p(...)", "asyncPing called: ", str2));
        }
        if (!URLUtil.isValidUrl(str2)) {
            this.a.a(str, "Invalid url", "asyncPing");
            return;
        }
        try {
            C5904l9 l9Var = new C5904l9(str2, this.d);
            l9Var.x = false;
            l9Var.t = false;
            l9Var.u = false;
            l9Var.a((Function1) new C6012t1(new C6026u1(l9Var, new W5(this))));
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "asyncPing");
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                ((C5825g5) f5Var2).b(str4, Ed.a(e, C5871j6.a(str4, "access$getTAG$p(...)", "SDK encountered internal error in handling asyncPing() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void cancelSaveContent(@Nullable String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str2, "mediaId");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            ((C5825g5) f5Var).a(str3, C5886k6.a(str3, "access$getTAG$p(...)", "cancelSaveContent called. mediaId:", str2));
        }
    }

    @JavascriptInterface
    public final void close(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "close called");
        }
        if (this.a.z0) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "close called on unloaded ad");
                return;
            }
            return;
        }
        new Handler(this.a.getContainerContext().getMainLooper()).post(new C6545OooOoOO(this, str, 0));
    }

    @JavascriptInterface
    public final void closeAll(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "closeAll is called");
        }
        Ya ya = this.a;
        C5810f5 f5Var2 = ya.i;
        if (f5Var2 != null) {
            String str3 = Ya.P0;
            ((C5825g5) f5Var2).a(str3, Wa.a(ya, str3, "TAG", "closeAll "));
        }
        Z z = ya.V;
        if (z != null) {
            z.b();
        }
        Activity activity = (Activity) ya.k.get();
        if (activity != null) {
            activity.finish();
        }
    }

    @JavascriptInterface
    public final void closeCustomExpand(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "closeCustomExpand called.");
        }
        if (this.f4439b != 1) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                StringBuilder a2 = C5871j6.a(str3, "access$getTAG$p(...)", "closeCustomExpand called in incorrect Ad type: ");
                a2.append(this.f4439b);
                ((C5825g5) f5Var2).b(str3, a2.toString());
            }
        } else if (this.a == null) {
            C5810f5 f5Var3 = this.d;
            if (f5Var3 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var3).b(str4, "Found a null instance of render view!");
            }
        } else {
            new Handler(this.a.getContainerContext().getMainLooper()).post(new C6549OooOooo(this, 0));
        }
    }

    @JavascriptInterface
    public final void customExpand(@Nullable String str, @Nullable String str2, int i, float f, boolean z, boolean z2) {
        C6017t6 t6Var;
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "customExpand called");
        }
        if (this.a.z0) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "customExpand called on unloaded ad");
            }
        } else if (this.f4439b != 1) {
            C5810f5 f5Var3 = this.d;
            if (f5Var3 != null) {
                String str5 = Y5.a;
                StringBuilder a2 = C5871j6.a(str5, "access$getTAG$p(...)", "customExpand called in incorrect Ad type: ");
                a2.append(this.f4439b);
                ((C5825g5) f5Var3).b(str5, a2.toString());
            }
        } else {
            if (str2 != null) {
                int length = str2.length() - 1;
                int i2 = 0;
                boolean z3 = false;
                while (i2 <= length) {
                    boolean z4 = C8255OooO0o0.OooOOo(str2.charAt(!z3 ? i2 : length), 32) <= 0;
                    if (!z3) {
                        if (!z4) {
                            z3 = true;
                        } else {
                            i2++;
                        }
                    } else if (!z4) {
                        break;
                    } else {
                        length--;
                    }
                }
                if (str2.subSequence(i2, length + 1).toString().length() != 0) {
                    if (i < 0 || i >= R3.values().length) {
                        this.a.a(str, "Invalid inputType", "customExpand");
                        return;
                    } else if (f < 0.0f || f > 1.0f) {
                        this.a.a(str, "Invalid screenPercentage", "customExpand");
                        return;
                    } else {
                        C6031u6 u6Var = this.a.getLandingPageHandler().f;
                        if (u6Var != null) {
                            String a3 = C5901l6.a(str2);
                            C5946o6 landingPageHandler = this.a.getLandingPageHandler();
                            int i3 = landingPageHandler.h + 1;
                            landingPageHandler.h = i3;
                            t6Var = new C6017t6(u6Var, a3, i3, 8);
                        } else {
                            t6Var = null;
                        }
                        C6017t6 t6Var2 = t6Var;
                        if (t6Var2 != null) {
                            t6Var2.g = "IN_CUSTOM";
                        }
                        C5946o6 landingPageHandler2 = this.a.getLandingPageHandler();
                        C5841h6 h6Var = C5841h6.LPClickStart;
                        landingPageHandler2.getClass();
                        C8255OooO0o0.OooOOO0(h6Var, "funnelState");
                        C5901l6.a(h6Var, t6Var2, (Integer) 8008, (Function2) new C5931n6(landingPageHandler2));
                        a(str, str2, i, f, z2, t6Var2);
                        return;
                    }
                }
            }
            this.a.a(str, "Invalid " + i, "customExpand");
        }
    }

    @JavascriptInterface
    public final void customExpandInNative(@Nullable String str, @NotNull String str2, float f, boolean z) {
        C6017t6 t6Var;
        C8255OooO0o0.OooOOO0(str2, "url");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "customExpandInNative called");
        }
        Ya ya = this.a;
        if (ya.z0) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "customExpandInNative called on unloaded ad");
            }
        } else if (this.f4439b != 1) {
            C5810f5 f5Var3 = this.d;
            if (f5Var3 != null) {
                String str5 = Y5.a;
                StringBuilder a2 = C5871j6.a(str5, "access$getTAG$p(...)", "customExpandInNative called in incorrect Ad type: ");
                a2.append(this.f4439b);
                ((C5825g5) f5Var3).b(str5, a2.toString());
            }
        } else if (f < 0.0f || f > 1.0f) {
            ya.a(str, "Invalid screenPercentage", "customExpandInNative");
        } else {
            C6031u6 u6Var = ya.getLandingPageHandler().f;
            if (u6Var != null) {
                String a3 = C5901l6.a(str2);
                C5946o6 landingPageHandler = this.a.getLandingPageHandler();
                int i = landingPageHandler.h + 1;
                landingPageHandler.h = i;
                t6Var = new C6017t6(u6Var, a3, i, 8);
            } else {
                t6Var = null;
            }
            C6017t6 t6Var2 = t6Var;
            if (t6Var2 != null) {
                t6Var2.g = "IN_NATIVE";
            }
            C5946o6 landingPageHandler2 = this.a.getLandingPageHandler();
            C5841h6 h6Var = C5841h6.LPClickStart;
            landingPageHandler2.getClass();
            C8255OooO0o0.OooOOO0(h6Var, "funnelState");
            C5901l6.a(h6Var, t6Var2, (Integer) 8010, (Function2) new C5931n6(landingPageHandler2));
            int a4 = this.a.getLandingPageHandler().a("customExpandInNative", str, str2, t6Var2, new C5822g2(f, z));
            C5810f5 f5Var4 = this.d;
            if (f5Var4 != null) {
                String str6 = Y5.a;
                ((C5825g5) f5Var4).a(str6, C6075x8.a(str6, "access$getTAG$p(...)", "customExpandInNativeRequest: ", a4));
            }
            if (a4 == 3) {
                R3 r3 = R3.URL;
                a(str, str2, 0, f, !z, t6Var2);
            }
        }
    }

    @JavascriptInterface
    public final void disableBackButton(@Nullable String str, boolean z) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "disableBackButton called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        ya.setDisableBackButton(z);
    }

    @JavascriptInterface
    public final void disableCloseRegion(@Nullable String str, boolean z) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "disableCloseRegion called");
        }
        if (this.a == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        new Handler(this.a.getContainerContext().getMainLooper()).post(new C6546OooOoo(this, z, str, 1));
    }

    @JavascriptInterface
    public final void fireAdFailed(@Nullable String str) {
        try {
            C5810f5 f5Var = this.d;
            if (f5Var != null) {
                String str2 = Y5.a;
                C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
                ((C5825g5) f5Var).a(str2, "fireAdFailed called.");
            }
            this.a.g();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "fireAdFailed");
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                ((C5825g5) f5Var2).b(str3, Ed.a(e, C5871j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling fireAdFailed() signal from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void fireAdReady(@Nullable String str) {
        try {
            C5810f5 f5Var = this.d;
            if (f5Var != null) {
                String str2 = Y5.a;
                C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
                ((C5825g5) f5Var).a(str2, "fireAdReady called.");
            }
            this.a.h();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "fireAdReady");
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                ((C5825g5) f5Var2).b(str3, Ed.a(e, C5871j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling fireAdReady() signal from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void fireComplete(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "fireComplete is called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        C5810f5 f5Var3 = ya.i;
        if (f5Var3 != null) {
            String str4 = Ya.P0;
            ((C5825g5) f5Var3).c(str4, Wa.a(ya, str4, "TAG", "completeFromInterActive "));
        }
        Z2 z2 = ya.I0;
        if (z2 != null && !z2.g.get()) {
            z2.d.i = 1;
            C8255OooO0o0.OooOO0(z2.c);
        }
        C5810f5 f5Var4 = ya.i;
        if (f5Var4 != null) {
            String str5 = Ya.P0;
            C8255OooO0o0.OooOO0o(str5, "TAG");
            ((C5825g5) f5Var4).a(str5, "completeFromInterActive");
        }
    }

    @JavascriptInterface
    public final void fireSkip(@Nullable String str) {
        C5810f5 f5Var;
        C5810f5 f5Var2 = this.d;
        if (f5Var2 != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var2).a(str2, "fireSkip is called");
        }
        if (this.a == null && (f5Var = this.d) != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).b(str3, "Found a null instance of render view!");
        }
        Ya ya = this.a;
        C5810f5 f5Var3 = ya.i;
        if (f5Var3 != null) {
            String str4 = Ya.P0;
            ((C5825g5) f5Var3).c(str4, Wa.a(ya, str4, "TAG", "skipFromInterActive "));
        }
        Z2 z2 = ya.I0;
        if (z2 != null && !z2.g.get()) {
            z2.d.h = 1;
            C8255OooO0o0.OooOO0(z2.c);
        }
        C5810f5 f5Var4 = ya.i;
        if (f5Var4 != null) {
            String str5 = Ya.P0;
            C8255OooO0o0.OooOO0o(str5, "TAG");
            ((C5825g5) f5Var4).a(str5, "skipFromInterActive");
        }
    }

    @JavascriptInterface
    @Nullable
    public final String getAdContext(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getAdContext is called");
        }
        Z adPodHandler = this.a.getAdPodHandler();
        if (adPodHandler != null) {
            return ((Q0) adPodHandler).K();
        }
        return null;
    }

    @JavascriptInterface
    public final void getBlob(@Nullable String str, @Nullable String str2) {
        Z1 z1;
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "getBlob is called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        C5810f5 f5Var3 = ya.i;
        if (f5Var3 != null) {
            String str5 = Ya.P0;
            C8255OooO0o0.OooOO0o(str5, "TAG");
            ((C5825g5) f5Var3).a(str5, "getBlob");
        }
        if (str != null && str2 != null && (z1 = ya.R) != null) {
            ((Q0) z1).a(str, str2, ya, ya.getImpressionId());
        }
    }

    @JavascriptInterface
    @NotNull
    public final String getCurrentPosition(@Nullable String str) {
        Ya ya;
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getCurrentPosition called");
        }
        Ya ya2 = this.a;
        if (ya2 == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 == null) {
                return "";
            }
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
            return "";
        }
        synchronized (ya2.getCurrentPositionMonitor()) {
            this.a.w = true;
            new Handler(this.a.getContainerContext().getMainLooper()).post(new C6549OooOooo(this, 1));
            while (true) {
                ya = this.a;
                if (ya.w) {
                    try {
                        ya.getCurrentPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return ya.getCurrentPosition();
    }

    @JavascriptInterface
    public final int getCurrentRenderingIndex(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getCurrentRenderingIndex is called");
        }
        return this.a.getCurrentRenderingPodAdIndex();
    }

    @JavascriptInterface
    @NotNull
    public final String getDefaultPosition(@Nullable String str) {
        Ya ya;
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getDefaultPosition called");
        }
        Ya ya2 = this.a;
        if (ya2 == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
            }
            String jSONObject = new JSONObject().toString();
            C8255OooO0o0.OooOO0o(jSONObject, "toString(...)");
            return jSONObject;
        }
        synchronized (ya2.getDefaultPositionMonitor()) {
            this.a.v = true;
            new Handler(this.a.getContainerContext().getMainLooper()).post(new C6549OooOooo(this, 2));
            while (true) {
                ya = this.a;
                if (ya.v) {
                    try {
                        ya.getDefaultPositionMonitor().wait();
                    } catch (InterruptedException unused) {
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                }
            }
        }
        return ya.getDefaultPosition();
    }

    @JavascriptInterface
    public final int getDeviceVolume(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getDeviceVolume called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
            }
            return -1;
        }
        try {
            C5812f7 mediaProcessor = ya.getMediaProcessor();
            if (mediaProcessor != null) {
                return mediaProcessor.a();
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getDeviceVolume");
            C5810f5 f5Var3 = this.d;
            if (f5Var3 != null) {
                String str4 = Y5.a;
                ((C5825g5) f5Var3).b(str4, Ed.a(e, C5871j6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getDeviceVolume() request from creative; ")));
            }
        }
        return -1;
    }

    @JavascriptInterface
    public final int getMaxDeviceVolume(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getMaxDeviceVolume called");
        }
        try {
            return E3.a.m();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getMaxDeviceVolume");
            C5810f5 f5Var2 = this.d;
            if (f5Var2 == null) {
                return 0;
            }
            String str3 = Y5.a;
            ((C5825g5) f5Var2).b(str3, Ed.a(e, C5871j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getMaxDeviceVolume() request from creative; ")));
            return 0;
        }
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:26:0x008e */
    @android.webkit.JavascriptInterface
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getMaxSize(@org.jetbrains.annotations.Nullable java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "getMaxSize called:"
            com.inmobi.media.f5 r1 = r7.d
            if (r1 == 0) goto L_0x0014
            java.lang.String r2 = com.inmobi.media.Y5.a
            java.lang.String r3 = "access$getTAG$p(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r3)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            java.lang.String r3 = "getMaxSize called"
            r1.a(r2, r3)
        L_0x0014:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            com.inmobi.media.Ya r2 = r7.a     // Catch:{ Exception -> 0x002e }
            android.app.Activity r2 = r2.getFullScreenActivity()     // Catch:{ Exception -> 0x002e }
            if (r2 != 0) goto L_0x0046
            com.inmobi.media.Ya r2 = r7.a     // Catch:{ Exception -> 0x002e }
            android.content.Context r2 = r2.getContainerContext()     // Catch:{ Exception -> 0x002e }
            boolean r3 = r2 instanceof android.app.Activity     // Catch:{ Exception -> 0x002e }
            if (r3 == 0) goto L_0x0031
            android.app.Activity r2 = (android.app.Activity) r2     // Catch:{ Exception -> 0x002e }
            goto L_0x0032
        L_0x002e:
            r0 = move-exception
            goto L_0x00d6
        L_0x0031:
            r2 = 0
        L_0x0032:
            if (r2 != 0) goto L_0x0039
            java.lang.String r8 = r7.getScreenSize(r8)     // Catch:{ Exception -> 0x002e }
            return r8
        L_0x0039:
            com.inmobi.media.Ya r2 = r7.a     // Catch:{ Exception -> 0x002e }
            android.content.Context r2 = r2.getContainerContext()     // Catch:{ Exception -> 0x002e }
            java.lang.String r3 = "null cannot be cast to non-null type android.app.Activity"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r2, r3)     // Catch:{ Exception -> 0x002e }
            android.app.Activity r2 = (android.app.Activity) r2     // Catch:{ Exception -> 0x002e }
        L_0x0046:
            r3 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r2 = r2.findViewById(r3)     // Catch:{ Exception -> 0x002e }
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2     // Catch:{ Exception -> 0x002e }
            int r3 = r2.getWidth()     // Catch:{ Exception -> 0x002e }
            float r3 = (float) r3     // Catch:{ Exception -> 0x002e }
            float r4 = com.inmobi.media.N3.b()     // Catch:{ Exception -> 0x002e }
            float r3 = r3 / r4
            int r3 = com.inmobi.media.C6083y2.b(r3)     // Catch:{ Exception -> 0x002e }
            int r4 = r2.getHeight()     // Catch:{ Exception -> 0x002e }
            float r4 = (float) r4     // Catch:{ Exception -> 0x002e }
            float r5 = com.inmobi.media.N3.b()     // Catch:{ Exception -> 0x002e }
            float r4 = r4 / r5
            int r4 = com.inmobi.media.C6083y2.b(r4)     // Catch:{ Exception -> 0x002e }
            com.inmobi.media.Ya r5 = r7.a     // Catch:{ Exception -> 0x002e }
            android.app.Activity r5 = r5.getFullScreenActivity()     // Catch:{ Exception -> 0x002e }
            if (r5 == 0) goto L_0x009b
            if (r3 == 0) goto L_0x0077
            if (r4 != 0) goto L_0x009b
        L_0x0077:
            com.inmobi.media.V5 r3 = new com.inmobi.media.V5     // Catch:{ Exception -> 0x002e }
            com.inmobi.media.f5 r4 = r7.d     // Catch:{ Exception -> 0x002e }
            r3.<init>(r2, r4)     // Catch:{ Exception -> 0x002e }
            android.view.ViewTreeObserver r2 = r2.getViewTreeObserver()     // Catch:{ Exception -> 0x002e }
            r2.addOnGlobalLayoutListener(r3)     // Catch:{ Exception -> 0x002e }
            java.lang.Boolean r2 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x002e }
            monitor-enter(r2)     // Catch:{ Exception -> 0x002e }
            r2.wait()     // Catch:{ InterruptedException -> 0x008e }
            goto L_0x008e
        L_0x008c:
            r0 = move-exception
            goto L_0x0099
        L_0x008e:
            int r4 = r3.c     // Catch:{ all -> 0x008c }
            int r3 = r3.d     // Catch:{ all -> 0x008c }
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x008c }
            monitor-exit(r2)     // Catch:{ Exception -> 0x002e }
            r6 = r4
            r4 = r3
            r3 = r6
            goto L_0x009b
        L_0x0099:
            monitor-exit(r2)     // Catch:{ Exception -> 0x002e }
            throw r0     // Catch:{ Exception -> 0x002e }
        L_0x009b:
            java.lang.String r2 = "width"
            r1.put(r2, r3)     // Catch:{ JSONException -> 0x00a6 }
            java.lang.String r2 = "height"
            r1.put(r2, r4)     // Catch:{ JSONException -> 0x00a6 }
            goto L_0x00b9
        L_0x00a6:
            r2 = move-exception
            com.inmobi.media.f5 r3 = r7.d     // Catch:{ Exception -> 0x002e }
            if (r3 == 0) goto L_0x00b9
            java.lang.String r4 = com.inmobi.media.Y5.a     // Catch:{ Exception -> 0x002e }
            java.lang.String r5 = "access$getTAG$p(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r4, r5)     // Catch:{ Exception -> 0x002e }
            java.lang.String r5 = "Error while creating max size Json."
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3     // Catch:{ Exception -> 0x002e }
            r3.a(r4, r5, r2)     // Catch:{ Exception -> 0x002e }
        L_0x00b9:
            com.inmobi.media.f5 r2 = r7.d     // Catch:{ Exception -> 0x002e }
            if (r2 == 0) goto L_0x00f6
            java.lang.String r3 = com.inmobi.media.Y5.a     // Catch:{ Exception -> 0x002e }
            java.lang.String r4 = "access$getTAG$p(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r4)     // Catch:{ Exception -> 0x002e }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x002e }
            r4.<init>(r0)     // Catch:{ Exception -> 0x002e }
            r4.append(r1)     // Catch:{ Exception -> 0x002e }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x002e }
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2     // Catch:{ Exception -> 0x002e }
            r2.a(r3, r0)     // Catch:{ Exception -> 0x002e }
            goto L_0x00f6
        L_0x00d6:
            com.inmobi.media.Ya r2 = r7.a
            java.lang.String r3 = "Unexpected error"
            java.lang.String r4 = "getMaxSize"
            r2.a((java.lang.String) r8, (java.lang.String) r3, (java.lang.String) r4)
            com.inmobi.media.f5 r8 = r7.d
            if (r8 == 0) goto L_0x00f6
            java.lang.String r2 = com.inmobi.media.Y5.a
            java.lang.String r3 = "access$getTAG$p(...)"
            java.lang.String r4 = "SDK encountered unexpected error in handling getMaxSize() request from creative; "
            java.lang.StringBuilder r3 = com.inmobi.media.C5871j6.a(r2, r3, r4)
            java.lang.String r0 = com.inmobi.media.Ed.a(r0, r3)
            com.inmobi.media.g5 r8 = (com.inmobi.media.C5825g5) r8
            r8.b(r2, r0)
        L_0x00f6:
            java.lang.String r8 = r1.toString()
            java.lang.String r0 = "toString(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.X5.getMaxSize(java.lang.String):java.lang.String");
    }

    @JavascriptInterface
    @NotNull
    public final String getOrientation(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getOrientation called");
        }
        byte g = N3.g();
        return g == 1 ? "0" : g == 3 ? C8024DxDJysLV5r.oooo00o : g == 2 ? C8024DxDJysLV5r.o000o0O0 : g == 4 ? C8024DxDJysLV5r.o000o0O : x4.f;
    }

    @JavascriptInterface
    @NotNull
    public final String getOrientationProperties(@Nullable String str) {
        K9 k9 = this.c;
        String str2 = k9 != null ? k9.d : null;
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            ((C5825g5) f5Var).a(str3, C5886k6.a(str3, "access$getTAG$p(...)", "getOrientationProperties called: ", str2));
        }
        C8255OooO0o0.OooOO0(str2);
        return str2;
    }

    @JavascriptInterface
    @NotNull
    public final String getPlacementType(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getPlacementType called");
        }
        return 1 == this.f4439b ? "interstitial" : "inline";
    }

    @JavascriptInterface
    @NotNull
    public final String getPlatform(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var == null) {
            return "android";
        }
        String str2 = Y5.a;
        C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
        ((C5825g5) f5Var).a(str2, "getPlatform. Platform:android");
        return "android";
    }

    @JavascriptInterface
    @NotNull
    public final String getPlatformVersion(@Nullable String str) {
        String valueOf = String.valueOf(Build.VERSION.SDK_INT);
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            ((C5825g5) f5Var).a(str2, C5886k6.a(str2, "access$getTAG$p(...)", "getPlatformVersion. Version:", valueOf));
        }
        return valueOf;
    }

    @JavascriptInterface
    @NotNull
    public final String getRenderableAdIndexes(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getRenderableAdIndexes is called");
        }
        JSONArray renderableAdIndexes = this.a.getRenderableAdIndexes();
        C5810f5 f5Var2 = this.d;
        if (f5Var2 != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var2).a(str3, "renderableAdIndexes called:" + renderableAdIndexes);
        }
        String jSONArray = renderableAdIndexes.toString();
        C8255OooO0o0.OooOO0o(jSONArray, "toString(...)");
        return jSONArray;
    }

    @JavascriptInterface
    @Nullable
    public final String getSafeArea(@Nullable String str) {
        JSONObject safeArea = this.a.getSafeArea();
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getSafeArea called:" + safeArea);
        }
        if (safeArea != null) {
            return safeArea.toString();
        }
        return null;
    }

    @JavascriptInterface
    @NotNull
    public final String getScreenSize(@Nullable String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("width", N3.h().a);
            jSONObject.put("height", N3.h().f4397b);
            C5810f5 f5Var = this.d;
            if (f5Var != null) {
                String str2 = Y5.a;
                C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
                ((C5825g5) f5Var).c(str2, "Message:Width x Height : " + N3.h().a + 'x' + N3.h().f4397b);
            }
        } catch (JSONException unused) {
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getScreenSize");
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                ((C5825g5) f5Var2).b(str3, Ed.a(e, C5871j6.a(str3, "access$getTAG$p(...)", "SDK encountered unexpected error while getting screen dimensions; ")));
            }
        }
        String jSONObject2 = jSONObject.toString();
        C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
        C5810f5 f5Var3 = this.d;
        if (f5Var3 != null) {
            String str4 = Y5.a;
            ((C5825g5) f5Var3).a(str4, C5886k6.a(str4, "access$getTAG$p(...)", "getScreenSize called:", jSONObject2));
        }
        return jSONObject2;
    }

    @JavascriptInterface
    @NotNull
    public final String getSdkVersion(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var == null) {
            return "10.8.3";
        }
        String str2 = Y5.a;
        C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
        ((C5825g5) f5Var).a(str2, "getSdkVersion called. Version:10.8.3");
        return "10.8.3";
    }

    @JavascriptInterface
    public final long getShowTimeStamp(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "getShowTimeStamp is called");
        }
        long showTimeStamp = this.a.getShowTimeStamp();
        C5810f5 f5Var2 = this.d;
        if (f5Var2 != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var2).a(str3, "getShowTimeStamp is " + showTimeStamp);
        }
        return showTimeStamp;
    }

    @JavascriptInterface
    @NotNull
    public final String getState(@Nullable String str) {
        String viewState = this.a.getViewState();
        Locale locale = Locale.ENGLISH;
        String OooO0o = OooOOO0.OooO0o(locale, ViewHierarchyConstants.ENGLISH, viewState, locale, "this as java.lang.String).toLowerCase(locale)");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            ((C5825g5) f5Var).c(str2, C5886k6.a(str2, "access$getTAG$p(...)", "getState called:", OooO0o));
        }
        return OooO0o;
    }

    @JavascriptInterface
    @NotNull
    public final String getVersion(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var == null) {
            return "2.0";
        }
        String str2 = Y5.a;
        C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
        ((C5825g5) f5Var).a(str2, "getVersion called. Version:2.0");
        return "2.0";
    }

    @JavascriptInterface
    public final void impressionFired(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "impressionFired is called");
        }
        Ya ya = this.a;
        C5810f5 f5Var2 = ya.i;
        if (f5Var2 != null) {
            String str3 = Ya.P0;
            ((C5825g5) f5Var2).a(str3, Wa.a(ya, str3, "TAG", "onImpressionFired "));
        }
        C5810f5 f5Var3 = ya.i;
        if (f5Var3 != null) {
            String str4 = Ya.P0;
            ((C5825g5) f5Var3).a(str4, Wa.a(ya, str4, "TAG", "recordContextualData "));
        }
        Z2 z2 = ya.I0;
        if (z2 != null) {
            z2.a();
        }
        ya.getListener().a(ya.getTelemetryOnAdImpression());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r8.a.getListener().b(new java.util.HashMap());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b4, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x00b5, code lost:
        r8.a.a(r9, "Unexpected error", "incentCompleted");
        r9 = r8.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00bc, code lost:
        if (r9 != null) goto L_0x00be;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00be, code lost:
        r2 = com.inmobi.media.Y5.a;
        ((com.inmobi.media.C5825g5) r9).b(r2, com.inmobi.media.Ed.a(r10, com.inmobi.media.C5871j6.a(r2, "access$getTAG$p(...)", "SDK encountered unexpected error in handling onUserInteraction() signal from creative; ")));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x00a5 */
    @android.webkit.JavascriptInterface
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void incentCompleted(@org.jetbrains.annotations.Nullable java.lang.String r9, @org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            r8 = this;
            com.inmobi.media.f5 r0 = r8.d
            java.lang.String r1 = "access$getTAG$p(...)"
            if (r0 == 0) goto L_0x0013
            java.lang.String r2 = com.inmobi.media.Y5.a
            java.lang.String r3 = "incentCompleted called. IncentData:"
            java.lang.String r3 = com.inmobi.media.C5886k6.a(r2, r1, r3, r10)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.a(r2, r3)
        L_0x0013:
            java.lang.String r0 = "SDK encountered unexpected error in handling onUserInteraction() signal from creative; "
            java.lang.String r2 = "incentCompleted"
            java.lang.String r3 = "Unexpected error"
            if (r10 != 0) goto L_0x0044
            com.inmobi.media.Ya r10 = r8.a     // Catch:{ Exception -> 0x002a }
            com.inmobi.media.ab r10 = r10.getListener()     // Catch:{ Exception -> 0x002a }
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ Exception -> 0x002a }
            r4.<init>()     // Catch:{ Exception -> 0x002a }
            r10.b((java.util.HashMap) r4)     // Catch:{ Exception -> 0x002a }
            goto L_0x0043
        L_0x002a:
            r10 = move-exception
            com.inmobi.media.Ya r4 = r8.a
            r4.a((java.lang.String) r9, (java.lang.String) r3, (java.lang.String) r2)
            com.inmobi.media.f5 r9 = r8.d
            if (r9 == 0) goto L_0x0043
            java.lang.String r2 = com.inmobi.media.Y5.a
            java.lang.StringBuilder r0 = com.inmobi.media.C5871j6.a(r2, r1, r0)
            java.lang.String r10 = com.inmobi.media.Ed.a(r10, r0)
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9
            r9.b(r2, r10)
        L_0x0043:
            return
        L_0x0044:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00a5 }
            r4.<init>(r10)     // Catch:{ JSONException -> 0x00a5 }
            java.util.HashMap r10 = new java.util.HashMap     // Catch:{ JSONException -> 0x00a5 }
            r10.<init>()     // Catch:{ JSONException -> 0x00a5 }
            java.util.Iterator r5 = r4.keys()     // Catch:{ JSONException -> 0x00a5 }
            java.lang.String r6 = "keys(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)     // Catch:{ JSONException -> 0x00a5 }
        L_0x0057:
            boolean r6 = r5.hasNext()     // Catch:{ JSONException -> 0x00a5 }
            if (r6 == 0) goto L_0x0073
            java.lang.Object r6 = r5.next()     // Catch:{ JSONException -> 0x00a5 }
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.String"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r7)     // Catch:{ JSONException -> 0x00a5 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ JSONException -> 0x00a5 }
            java.lang.Object r7 = r4.get(r6)     // Catch:{ JSONException -> 0x00a5 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ JSONException -> 0x00a5 }
            r10.put(r6, r7)     // Catch:{ JSONException -> 0x00a5 }
            goto L_0x0057
        L_0x0073:
            com.inmobi.media.Ya r4 = r8.a     // Catch:{ Exception -> 0x007d }
            com.inmobi.media.ab r4 = r4.getListener()     // Catch:{ Exception -> 0x007d }
            r4.b((java.util.HashMap) r10)     // Catch:{ Exception -> 0x007d }
            goto L_0x00cd
        L_0x007d:
            r10 = move-exception
            com.inmobi.media.Ya r4 = r8.a     // Catch:{ JSONException -> 0x00a5 }
            r4.a((java.lang.String) r9, (java.lang.String) r3, (java.lang.String) r2)     // Catch:{ JSONException -> 0x00a5 }
            com.inmobi.media.f5 r4 = r8.d     // Catch:{ JSONException -> 0x00a5 }
            if (r4 == 0) goto L_0x00cd
            java.lang.String r5 = com.inmobi.media.Y5.a     // Catch:{ JSONException -> 0x00a5 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r1)     // Catch:{ JSONException -> 0x00a5 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x00a5 }
            r6.<init>()     // Catch:{ JSONException -> 0x00a5 }
            r6.append(r0)     // Catch:{ JSONException -> 0x00a5 }
            java.lang.String r10 = r10.getMessage()     // Catch:{ JSONException -> 0x00a5 }
            r6.append(r10)     // Catch:{ JSONException -> 0x00a5 }
            java.lang.String r10 = r6.toString()     // Catch:{ JSONException -> 0x00a5 }
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4     // Catch:{ JSONException -> 0x00a5 }
            r4.b(r5, r10)     // Catch:{ JSONException -> 0x00a5 }
            goto L_0x00cd
        L_0x00a5:
            com.inmobi.media.Ya r10 = r8.a     // Catch:{ Exception -> 0x00b4 }
            com.inmobi.media.ab r10 = r10.getListener()     // Catch:{ Exception -> 0x00b4 }
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ Exception -> 0x00b4 }
            r4.<init>()     // Catch:{ Exception -> 0x00b4 }
            r10.b((java.util.HashMap) r4)     // Catch:{ Exception -> 0x00b4 }
            goto L_0x00cd
        L_0x00b4:
            r10 = move-exception
            com.inmobi.media.Ya r4 = r8.a
            r4.a((java.lang.String) r9, (java.lang.String) r3, (java.lang.String) r2)
            com.inmobi.media.f5 r9 = r8.d
            if (r9 == 0) goto L_0x00cd
            java.lang.String r2 = com.inmobi.media.Y5.a
            java.lang.StringBuilder r0 = com.inmobi.media.C5871j6.a(r2, r1, r0)
            java.lang.String r10 = com.inmobi.media.Ed.a(r10, r0)
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9
            r9.b(r2, r10)
        L_0x00cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.X5.incentCompleted(java.lang.String, java.lang.String):void");
    }

    @JavascriptInterface
    public final boolean isBackButtonDisabled(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "isBackButtonDisabled called");
        }
        Ya ya = this.a;
        if (ya != null) {
            return ya.B;
        }
        C5810f5 f5Var2 = this.d;
        if (f5Var2 == null) {
            return false;
        }
        String str3 = Y5.a;
        C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
        ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
        return false;
    }

    @JavascriptInterface
    @NotNull
    public final String isDeviceMuted(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "isDeviceMuted called");
        }
        if (this.a == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 == null) {
                return PdfBoolean.FALSE;
            }
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
            return PdfBoolean.FALSE;
        }
        C5810f5 f5Var3 = this.d;
        if (f5Var3 != null) {
            String str4 = Y5.a;
            C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
            ((C5825g5) f5Var3).a(str4, "JavaScript called: isDeviceMuted()");
        }
        boolean z = false;
        try {
            C5812f7 mediaProcessor = this.a.getMediaProcessor();
            C8255OooO0o0.OooOO0(mediaProcessor);
            C5810f5 f5Var4 = mediaProcessor.f4492b;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).c("MraidMediaProcessor", "isVolumeMuted");
            }
            Context d2 = Kb.d();
            if (d2 != null) {
                Object systemService = d2.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (!(audioManager == null || 2 == audioManager.getRingerMode())) {
                    z = true;
                }
            }
        } catch (Exception e) {
            C5810f5 f5Var5 = this.d;
            if (f5Var5 != null) {
                String str5 = Y5.a;
                ((C5825g5) f5Var5).b(str5, Ed.a(e, C5871j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in checking if device is muted; ")));
            }
        }
        return String.valueOf(z);
    }

    @JavascriptInterface
    @NotNull
    public final String isHeadphonePlugged(@Nullable String str) {
        boolean z;
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "isHeadphonePlugged called");
        }
        if (this.a == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 == null) {
                return PdfBoolean.FALSE;
            }
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
            return PdfBoolean.FALSE;
        }
        C5810f5 f5Var3 = this.d;
        if (f5Var3 != null) {
            String str4 = Y5.a;
            C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
            ((C5825g5) f5Var3).a(str4, "JavaScript called: isHeadphonePlugged()");
        }
        try {
            C8255OooO0o0.OooOO0(this.a.getMediaProcessor());
            z = C5812f7.b();
        } catch (Exception e) {
            C5810f5 f5Var4 = this.d;
            if (f5Var4 != null) {
                String str5 = Y5.a;
                ((C5825g5) f5Var4).b(str5, Ed.a(e, C5871j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in checking if headphones are plugged-in; ")));
            }
            z = false;
        }
        return String.valueOf(z);
    }

    @JavascriptInterface
    public final boolean isViewable(@Nullable String str) {
        String str2 = Y5.a;
        C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
        Ya ya = this.a;
        if (ya != null) {
            return ya.z == qd.VISIBLE;
        }
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            ((C5825g5) f5Var).b(str2, "Found a null instance of render view!");
        }
        return false;
    }

    @JavascriptInterface
    public final void loadAd(@Nullable String str, int i) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            ((C5825g5) f5Var).a(str2, C6075x8.a(str2, "access$getTAG$p(...)", "loadAd is called with index - ", i));
        }
        Ya ya = this.a;
        C5810f5 f5Var2 = ya.i;
        if (f5Var2 != null) {
            String str3 = Ya.P0;
            ((C5825g5) f5Var2).a(str3, Wa.a(ya, str3, "TAG", "loadPodAd "));
        }
        if (ya.z != qd.VISIBLE || ya.V == null || ya.D.get()) {
            C5810f5 f5Var3 = ya.i;
            if (f5Var3 != null) {
                String str4 = Ya.P0;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var3).b(str4, "Cannot load index pod ad as the current ad is not viewable");
            }
            ya.a(false);
            return;
        }
        Z z = ya.V;
        if (z != null) {
            z.a(i, ya);
        }
    }

    @JavascriptInterface
    public final void log(@Nullable String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str2, "message");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            ((C5825g5) f5Var).c(str3, C5886k6.a(str3, "access$getTAG$p(...)", "Log called. Message:", str2));
        }
        Ya ya = this.a;
        ya.getClass();
        Ia ia = Ya.N0;
        ia.getClass();
        if (((Boolean) Ya.Q0.getValue(ia, Ia.a[0])).booleanValue()) {
            ya.getListener().a(str2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0077, code lost:
        if (new org.json.JSONObject(r8).length() == 0) goto L_0x0079;
     */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00d2  */
    @android.webkit.JavascriptInterface
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void logTelemetryEvent(@org.jetbrains.annotations.Nullable java.lang.String r6, @org.jetbrains.annotations.Nullable java.lang.String r7, @org.jetbrains.annotations.Nullable java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r6 = "access$getTAG$p(...)"
            if (r7 != 0) goto L_0x0015
            com.inmobi.media.f5 r7 = r5.d
            if (r7 == 0) goto L_0x0014
            java.lang.String r8 = com.inmobi.media.Y5.a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r6)
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7
            java.lang.String r6 = "eventType is null"
            r7.b(r8, r6)
        L_0x0014:
            return
        L_0x0015:
            com.inmobi.media.f5 r0 = r5.d
            if (r0 == 0) goto L_0x0029
            java.lang.String r1 = com.inmobi.media.Y5.a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r6)
            java.lang.String r6 = "logTelemetryEvent is called: "
            java.lang.String r6 = r6.concat(r7)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.a(r1, r6)
        L_0x0029:
            com.inmobi.media.Ya r6 = r5.a
            r6.getClass()
            com.inmobi.media.fb r6 = r6.O
            if (r6 == 0) goto L_0x00e0
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.f
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x003c
            goto L_0x00e0
        L_0x003c:
            java.util.concurrent.atomic.AtomicInteger r0 = r6.e
            int r0 = r0.decrementAndGet()
            if (r0 > 0) goto L_0x006b
            java.util.concurrent.atomic.AtomicBoolean r7 = r6.f
            r8 = 1
            r7.set(r8)
            java.util.Map r7 = r6.a()
            long r0 = r6.f4494b
            java.util.concurrent.ScheduledExecutorService r6 = com.inmobi.media.Xc.a
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 - r0
            java.lang.Long r6 = java.lang.Long.valueOf(r2)
            java.lang.String r8 = "latency"
            r7.put(r8, r6)
            com.inmobi.media.ic r6 = com.inmobi.media.C5862ic.a
            com.inmobi.media.mc r6 = com.inmobi.media.C5922mc.SDK
            java.lang.String r8 = "TemplateEventDropped"
            com.inmobi.media.C5862ic.b(r8, r7, r6)
            goto L_0x00e0
        L_0x006b:
            if (r8 == 0) goto L_0x0090
            r0 = 0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x007b }
            r1.<init>(r8)     // Catch:{ JSONException -> 0x007b }
            int r1 = r1.length()     // Catch:{ JSONException -> 0x007b }
            if (r1 != 0) goto L_0x0090
        L_0x0079:
            r8 = r0
            goto L_0x0090
        L_0x007b:
            r8 = move-exception
            java.lang.String r1 = com.inmobi.media.C5862ic.f4514b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Error parsing JSON: "
            r2.<init>(r3)
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            android.util.Log.e(r1, r8)
            goto L_0x0079
        L_0x0090:
            com.inmobi.media.bb r0 = r6.a
            com.inmobi.media.Y r0 = r0.a
            java.lang.String r0 = r0.m()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "plType"
            r1.<init>(r2, r0)
            com.inmobi.media.bb r0 = r6.a
            java.lang.String r0 = r0.f4466b
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "markupType"
            r2.<init>(r3, r0)
            java.lang.String r0 = com.inmobi.media.E3.q()
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "networkType"
            r3.<init>(r4, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r2, r3}
            java.util.LinkedHashMap r0 = kotlin.collections.HISPj7KHQ7.OyIbF7L6XB(r0)
            if (r8 == 0) goto L_0x00c8
            java.lang.String r1 = "payload"
            r0.put(r1, r8)
        L_0x00c8:
            com.inmobi.media.bb r8 = r6.a
            java.lang.String r8 = r8.c
            int r8 = r8.length()
            if (r8 <= 0) goto L_0x00db
            com.inmobi.media.bb r6 = r6.a
            java.lang.String r6 = r6.c
            java.lang.String r8 = "metadataBlob"
            r0.put(r8, r6)
        L_0x00db:
            com.inmobi.media.mc r6 = com.inmobi.media.C5922mc.TEMPLATE
            com.inmobi.media.C5862ic.b(r7, r0, r6)
        L_0x00e0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.X5.logTelemetryEvent(java.lang.String, java.lang.String, java.lang.String):void");
    }

    @JavascriptInterface
    public final void onAudioStateChanged(@Nullable String str, int i) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            ((C5825g5) f5Var).a(str2, C6075x8.a(str2, "access$getTAG$p(...)", "onAudioStateChanged is called: ", i));
        }
        B1.f4332b.getClass();
        B1 b1 = (B1) B1.c.get(i);
        if (b1 == null) {
            b1 = B1.d;
        }
        if (b1 != B1.d) {
            this.a.getListener().a(b1);
        }
    }

    @JavascriptInterface
    public final void onOrientationChange(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, ">>> onOrientationChange() >>> This API is deprecated!");
        }
    }

    @JavascriptInterface
    public final void onUserAudioMuteInteraction(@Nullable String str, boolean z) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "onAudioMuteInteraction is called: " + z);
        }
        this.a.getListener().a(z);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r8.a.getListener().a(new java.util.HashMap());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00d4, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00d5, code lost:
        r8.a.a(r9, "Unexpected error", "onUserInteraction");
        r9 = r8.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00dc, code lost:
        if (r9 != null) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00de, code lost:
        r2 = com.inmobi.media.Y5.a;
        ((com.inmobi.media.C5825g5) r9).b(r2, com.inmobi.media.Ed.a(r10, com.inmobi.media.C5871j6.a(r2, "access$getTAG$p(...)", "SDK encountered unexpected error in handling onUserInteraction() signal from creative; ")));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x00c5 */
    @android.webkit.JavascriptInterface
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onUserInteraction(@org.jetbrains.annotations.Nullable java.lang.String r9, @org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            r8 = this;
            com.inmobi.media.f5 r0 = r8.d
            java.lang.String r1 = "access$getTAG$p(...)"
            if (r0 == 0) goto L_0x0012
            java.lang.String r2 = com.inmobi.media.Y5.a
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r1)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r3 = "onUserInteraction called"
            r0.a(r2, r3)
        L_0x0012:
            com.inmobi.media.Ya r0 = r8.a
            java.lang.String r2 = "onUserInteraction"
            if (r0 == 0) goto L_0x0024
            boolean r0 = r0.k()
            if (r0 != 0) goto L_0x0024
            com.inmobi.media.Ya r9 = r8.a
            r9.a((java.lang.String) r2)
            return
        L_0x0024:
            com.inmobi.media.f5 r0 = r8.d
            if (r0 == 0) goto L_0x0035
            java.lang.String r3 = com.inmobi.media.Y5.a
            java.lang.String r4 = "onUserInteraction called. Params:"
            java.lang.String r4 = com.inmobi.media.C5886k6.a(r3, r1, r4, r10)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.a(r3, r4)
        L_0x0035:
            java.lang.String r0 = "SDK encountered unexpected error in handling onUserInteraction() signal from creative; "
            java.lang.String r3 = "Unexpected error"
            if (r10 != 0) goto L_0x0064
            com.inmobi.media.Ya r10 = r8.a     // Catch:{ Exception -> 0x004a }
            com.inmobi.media.ab r10 = r10.getListener()     // Catch:{ Exception -> 0x004a }
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ Exception -> 0x004a }
            r4.<init>()     // Catch:{ Exception -> 0x004a }
            r10.a((java.util.HashMap) r4)     // Catch:{ Exception -> 0x004a }
            goto L_0x0063
        L_0x004a:
            r10 = move-exception
            com.inmobi.media.Ya r4 = r8.a
            r4.a((java.lang.String) r9, (java.lang.String) r3, (java.lang.String) r2)
            com.inmobi.media.f5 r9 = r8.d
            if (r9 == 0) goto L_0x0063
            java.lang.String r2 = com.inmobi.media.Y5.a
            java.lang.StringBuilder r0 = com.inmobi.media.C5871j6.a(r2, r1, r0)
            java.lang.String r10 = com.inmobi.media.Ed.a(r10, r0)
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9
            r9.b(r2, r10)
        L_0x0063:
            return
        L_0x0064:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00c5 }
            r4.<init>(r10)     // Catch:{ JSONException -> 0x00c5 }
            java.util.HashMap r10 = new java.util.HashMap     // Catch:{ JSONException -> 0x00c5 }
            r10.<init>()     // Catch:{ JSONException -> 0x00c5 }
            java.util.Iterator r5 = r4.keys()     // Catch:{ JSONException -> 0x00c5 }
            java.lang.String r6 = "keys(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)     // Catch:{ JSONException -> 0x00c5 }
        L_0x0077:
            boolean r6 = r5.hasNext()     // Catch:{ JSONException -> 0x00c5 }
            if (r6 == 0) goto L_0x0093
            java.lang.Object r6 = r5.next()     // Catch:{ JSONException -> 0x00c5 }
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.String"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r6, r7)     // Catch:{ JSONException -> 0x00c5 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ JSONException -> 0x00c5 }
            java.lang.Object r7 = r4.get(r6)     // Catch:{ JSONException -> 0x00c5 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ JSONException -> 0x00c5 }
            r10.put(r6, r7)     // Catch:{ JSONException -> 0x00c5 }
            goto L_0x0077
        L_0x0093:
            com.inmobi.media.Ya r4 = r8.a     // Catch:{ Exception -> 0x009d }
            com.inmobi.media.ab r4 = r4.getListener()     // Catch:{ Exception -> 0x009d }
            r4.a((java.util.HashMap) r10)     // Catch:{ Exception -> 0x009d }
            goto L_0x00ed
        L_0x009d:
            r10 = move-exception
            com.inmobi.media.Ya r4 = r8.a     // Catch:{ JSONException -> 0x00c5 }
            r4.a((java.lang.String) r9, (java.lang.String) r3, (java.lang.String) r2)     // Catch:{ JSONException -> 0x00c5 }
            com.inmobi.media.f5 r4 = r8.d     // Catch:{ JSONException -> 0x00c5 }
            if (r4 == 0) goto L_0x00ed
            java.lang.String r5 = com.inmobi.media.Y5.a     // Catch:{ JSONException -> 0x00c5 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r1)     // Catch:{ JSONException -> 0x00c5 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x00c5 }
            r6.<init>()     // Catch:{ JSONException -> 0x00c5 }
            r6.append(r0)     // Catch:{ JSONException -> 0x00c5 }
            java.lang.String r10 = r10.getMessage()     // Catch:{ JSONException -> 0x00c5 }
            r6.append(r10)     // Catch:{ JSONException -> 0x00c5 }
            java.lang.String r10 = r6.toString()     // Catch:{ JSONException -> 0x00c5 }
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4     // Catch:{ JSONException -> 0x00c5 }
            r4.b(r5, r10)     // Catch:{ JSONException -> 0x00c5 }
            goto L_0x00ed
        L_0x00c5:
            com.inmobi.media.Ya r10 = r8.a     // Catch:{ Exception -> 0x00d4 }
            com.inmobi.media.ab r10 = r10.getListener()     // Catch:{ Exception -> 0x00d4 }
            java.util.HashMap r4 = new java.util.HashMap     // Catch:{ Exception -> 0x00d4 }
            r4.<init>()     // Catch:{ Exception -> 0x00d4 }
            r10.a((java.util.HashMap) r4)     // Catch:{ Exception -> 0x00d4 }
            goto L_0x00ed
        L_0x00d4:
            r10 = move-exception
            com.inmobi.media.Ya r4 = r8.a
            r4.a((java.lang.String) r9, (java.lang.String) r3, (java.lang.String) r2)
            com.inmobi.media.f5 r9 = r8.d
            if (r9 == 0) goto L_0x00ed
            java.lang.String r2 = com.inmobi.media.Y5.a
            java.lang.StringBuilder r0 = com.inmobi.media.C5871j6.a(r2, r1, r0)
            java.lang.String r10 = com.inmobi.media.Ed.a(r10, r0)
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9
            r9.b(r2, r10)
        L_0x00ed:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.X5.onUserInteraction(java.lang.String, java.lang.String):void");
    }

    @JavascriptInterface
    public final void open(@Nullable String str, @Nullable String str2) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "open called");
        }
        if (!this.a.k()) {
            this.a.a(MRAIDPresenter.OPEN);
            return;
        }
        Ya ya = this.a;
        if (ya.z0) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "open called on unloaded ad");
                return;
            }
            return;
        }
        ya.i();
        C5817fc.a(new C6547OooOoo0(this, str, str2, 1));
    }

    @JavascriptInterface
    public final void openEmbedded(@Nullable String str, @Nullable String str2) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "openEmbedded called");
        }
        if (!this.a.k()) {
            this.a.a("openEmbedded");
            return;
        }
        Ya ya = this.a;
        if (ya.z0) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "openEmbedded called on unloaded ad");
                return;
            }
            return;
        }
        ya.i();
        C5817fc.a(new C6547OooOoo0(this, str, str2, 0));
    }

    @JavascriptInterface
    public final void openExternal(@Nullable String str, @NotNull String str2, @Nullable String str3) {
        C6017t6 t6Var;
        C8255OooO0o0.OooOOO0(str2, "url");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str4 = Y5.a;
            C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str4, "open External");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str5 = Y5.a;
                C8255OooO0o0.OooOO0o(str5, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str5, "Found a null instance of render view!");
            }
        } else if (!ya.k()) {
            this.a.a("openExternal");
        } else {
            this.a.i();
            C5810f5 f5Var3 = this.d;
            if (f5Var3 != null) {
                String str6 = Y5.a;
                ((C5825g5) f5Var3).a(str6, C5886k6.a(str6, "access$getTAG$p(...)", "openExternal called with url: ", str2));
            }
            C6031u6 u6Var = this.a.getLandingPageHandler().f;
            if (u6Var != null) {
                String a2 = C5901l6.a(str2);
                C5946o6 landingPageHandler = this.a.getLandingPageHandler();
                int i = landingPageHandler.h + 1;
                landingPageHandler.h = i;
                t6Var = new C6017t6(u6Var, a2, i, 8);
            } else {
                t6Var = null;
            }
            if (t6Var != null) {
                t6Var.g = "EX_NATIVE";
            }
            C5946o6 landingPageHandler2 = this.a.getLandingPageHandler();
            C5841h6 h6Var = C5841h6.LPClickStart;
            landingPageHandler2.getClass();
            C8255OooO0o0.OooOOO0(h6Var, "funnelState");
            C5901l6.a(h6Var, t6Var, (Integer) null, (Function2) new C5931n6(landingPageHandler2));
            C5946o6 landingPageHandler3 = this.a.getLandingPageHandler();
            landingPageHandler3.getClass();
            landingPageHandler3.e(str, str2, str3, t6Var);
        }
    }

    @JavascriptInterface
    public final void openWithoutTracker(@Nullable String str, @Nullable String str2) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "openWithoutTracker called");
        }
        if (!this.a.k()) {
            this.a.a("openWithoutTracker");
        } else if (this.a.z0) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "openWithoutTracker called on unloaded ad");
            }
        } else {
            C5817fc.a(new C6547OooOoo0(this, str, str2, 2));
        }
    }

    @JavascriptInterface
    public final void ping(@Nullable String str, @Nullable String str2, boolean z) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "ping called");
        }
        if (this.a == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = C8255OooO0o0.OooOOo(str2.charAt(!z2 ? i : length), 32) <= 0;
                if (!z2) {
                    if (!z3) {
                        z2 = true;
                    } else {
                        i++;
                    }
                } else if (!z3) {
                    break;
                } else {
                    length--;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && URLUtil.isValidUrl(str2)) {
                C5810f5 f5Var3 = this.d;
                if (f5Var3 != null) {
                    String str5 = Y5.a;
                    C8255OooO0o0.OooOO0o(str5, "access$getTAG$p(...)");
                    ((C5825g5) f5Var3).a(str5, "JavaScript called ping() URL: >>> " + str2 + " <<<");
                }
                try {
                    C6027u2.a.a(str2, z, this.d);
                    return;
                } catch (Exception e) {
                    this.a.a(str, "Unexpected error", "ping");
                    I6.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    C5810f5 f5Var4 = this.d;
                    if (f5Var4 != null) {
                        String str6 = Y5.a;
                        ((C5825g5) f5Var4).b(str6, Ed.a(e, C5871j6.a(str6, "access$getTAG$p(...)", "SDK encountered unexpected error in handling ping() request from creative; ")));
                        return;
                    }
                    return;
                }
            }
        }
        this.a.a(str, "Invalid URL:" + str2, "ping");
    }

    @JavascriptInterface
    public final void pingInWebView(@Nullable String str, @Nullable String str2, boolean z) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "openInWebView called");
        }
        if (this.a == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = C8255OooO0o0.OooOOo(str2.charAt(!z2 ? i : length), 32) <= 0;
                if (!z2) {
                    if (!z3) {
                        z2 = true;
                    } else {
                        i++;
                    }
                } else if (!z3) {
                    break;
                } else {
                    length--;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && URLUtil.isValidUrl(str2)) {
                C5810f5 f5Var3 = this.d;
                if (f5Var3 != null) {
                    String str5 = Y5.a;
                    C8255OooO0o0.OooOO0o(str5, "access$getTAG$p(...)");
                    ((C5825g5) f5Var3).a(str5, "JavaScript called pingInWebView() URL: >>> " + str2 + " <<<");
                }
                try {
                    C6027u2.a.b(str2, z, this.d);
                    return;
                } catch (Exception e) {
                    this.a.a(str, "Unexpected error", "pingInWebView");
                    I6.a((byte) 1, "InMobi", "Failed to fire ping; SDK encountered unexpected error");
                    C5810f5 f5Var4 = this.d;
                    if (f5Var4 != null) {
                        String str6 = Y5.a;
                        ((C5825g5) f5Var4).b(str6, Ed.a(e, C5871j6.a(str6, "access$getTAG$p(...)", "SDK encountered unexpected error in handling pingInWebView() request from creative; ")));
                        return;
                    }
                    return;
                }
            }
        }
        this.a.a(str, "Invalid URL:" + str2, "pingInWebView");
    }

    @JavascriptInterface
    public final void playVideo(@Nullable String str, @Nullable String str2) {
        if (this.a == null) {
            C5810f5 f5Var = this.d;
            if (f5Var != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        if (str2 != null) {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = C8255OooO0o0.OooOOo(str2.charAt(!z ? i : length), 32) <= 0;
                if (!z) {
                    if (!z2) {
                        z = true;
                    } else {
                        i++;
                    }
                } else if (!z2) {
                    break;
                } else {
                    length--;
                }
            }
            if (str2.subSequence(i, length + 1).toString().length() != 0 && C8337OooOOo0.o0ooOOo(str2, "http", false) && (C8337OooOOo0.o00O0O(str2, "mp4", false) || C8337OooOOo0.o00O0O(str2, "avi", false) || C8337OooOOo0.o00O0O(str2, "m4v", false))) {
                C5810f5 f5Var2 = this.d;
                if (f5Var2 != null) {
                    String str4 = Y5.a;
                    C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                    ((C5825g5) f5Var2).a(str4, "JavaScript called: playVideo (" + str2 + ')');
                }
                new Handler(this.a.getContainerContext().getMainLooper()).post(new C6547OooOoo0(this, str, str2, 3));
                return;
            }
        }
        this.a.a(str, "Null or empty or invalid media playback URL supplied", "playVideo");
    }

    @JavascriptInterface
    public final void registerBackButtonPressedEventListener(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "registerBackButtonPressedEventListener called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            C5810f5 f5Var3 = ya.i;
            if (f5Var3 != null) {
                String str4 = Ya.P0;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var3).a(str4, "registerBackButtonPressedEventListener " + ya);
            }
            ya.C = str;
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "registerBackButtonPressedEventListener");
            C5810f5 f5Var4 = this.d;
            if (f5Var4 != null) {
                String str5 = Y5.a;
                ((C5825g5) f5Var4).b(str5, Ed.a(e, C5871j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerBackButtonPressedEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceMuteEventListener(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "registerDeviceMuteEventListener called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
            }
        } else if (str != null) {
            try {
                C5812f7 mediaProcessor = ya.getMediaProcessor();
                if (mediaProcessor != null && mediaProcessor.d == null) {
                    S6 s6 = new S6(new C5767c7(mediaProcessor, str));
                    mediaProcessor.d = s6;
                    s6.b();
                }
            } catch (Exception e) {
                this.a.a(str, "Unexpected error", "registerDeviceMuteEventListener");
                C5810f5 f5Var3 = this.d;
                if (f5Var3 != null) {
                    String str4 = Y5.a;
                    ((C5825g5) f5Var3).b(str4, Ed.a(e, C5871j6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerDeviceMuteEventListener() request from creative; ")));
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerDeviceVolumeChangeEventListener(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "registerDeviceVolumeChangeEventListener called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
            }
        } else if (str != null) {
            try {
                C5812f7 mediaProcessor = ya.getMediaProcessor();
                if (mediaProcessor != null) {
                    Context d2 = Kb.d();
                    if (d2 != null) {
                        if (mediaProcessor.e == null) {
                            S6 s6 = new S6(new C5782d7(mediaProcessor, str, d2, new Handler(Looper.getMainLooper())));
                            mediaProcessor.e = s6;
                            s6.b();
                        }
                    }
                }
            } catch (Exception e) {
                this.a.a(str, "Unexpected error", "registerDeviceVolumeChangeEventListener");
                C5810f5 f5Var3 = this.d;
                if (f5Var3 != null) {
                    String str4 = Y5.a;
                    ((C5825g5) f5Var3).b(str4, Ed.a(e, C5871j6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerDeviceVolumeChangeEventListener() request from creative; ")));
                }
            }
        }
    }

    @JavascriptInterface
    public final void registerHeadphonePluggedEventListener(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "registerHeadphonePluggedEventListener called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
            }
        } else if (str != null) {
            try {
                C5812f7 mediaProcessor = ya.getMediaProcessor();
                if (mediaProcessor != null && mediaProcessor.f == null) {
                    S6 s6 = new S6(new C5752b7(mediaProcessor, str));
                    mediaProcessor.f = s6;
                    s6.b();
                }
            } catch (Exception e) {
                this.a.a(str, "Unexpected error", "registerHeadphonePluggedEventListener");
                C5810f5 f5Var3 = this.d;
                if (f5Var3 != null) {
                    String str4 = Y5.a;
                    ((C5825g5) f5Var3).b(str4, Ed.a(e, C5871j6.a(str4, "access$getTAG$p(...)", "SDK encountered unexpected error in handling registerHeadphonePluggedEventListener() request from creative; ")));
                }
            }
        }
    }

    @JavascriptInterface
    public final void saveBlob(@Nullable String str, @Nullable String str2) {
        Z1 z1;
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "saveBlob is called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        C5810f5 f5Var3 = ya.i;
        if (f5Var3 != null) {
            String str5 = Ya.P0;
            C8255OooO0o0.OooOO0o(str5, "TAG");
            ((C5825g5) f5Var3).a(str5, "saveBlob");
        }
        if (str2 != null && (z1 = ya.R) != null) {
            ((Q0) z1).a(str2, ya.getImpressionId());
        }
    }

    @JavascriptInterface
    public final void saveContent(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
            C5810f5 f5Var = this.d;
            if (f5Var != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var).a(str4, "saveContent called with invalid parameters");
            }
            JSONObject jSONObject = new JSONObject();
            if (str3 == null) {
                str3 = "";
            }
            try {
                jSONObject.put("url", str3);
                jSONObject.put("reason", 8);
            } catch (JSONException unused) {
            }
            String jSONObject2 = jSONObject.toString();
            C8255OooO0o0.OooOO0o(jSONObject2, "toString(...)");
            String o00oO0o = C8337OooOOo0.o00oO0o(jSONObject2, "\"", "\\\"", false);
            StringBuilder sb = new StringBuilder("sendSaveContentResult(\"saveContent_");
            if (str2 == null) {
                str2 = "";
            }
            this.a.a(str, OooOOO0.OooO0Oo(sb, str2, "\", 'failed', \"", o00oO0o, "\");"));
            return;
        }
        try {
            this.a.b(str, str2, str3);
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "saveContent");
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str5 = Y5.a;
                ((C5825g5) f5Var2).b(str5, Ed.a(e, C5871j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling saveContent() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void setAdContext(@Nullable String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str2, "podAdContext");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            ((C5825g5) f5Var).a(str3, C5886k6.a(str3, "access$getTAG$p(...)", "setAdContext is called ", str2));
        }
        Z adPodHandler = this.a.getAdPodHandler();
        if (adPodHandler != null) {
            ((Q0) adPodHandler).d(str2);
        }
    }

    @JavascriptInterface
    public final void setCloseEndCardTracker(@Nullable String str, @Nullable String str2) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "setCloseEndCardTracker is called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            ya.setCloseEndCardTracker(str2);
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "getDownloadStatus");
            C5810f5 f5Var3 = this.d;
            if (f5Var3 != null) {
                String str5 = Y5.a;
                ((C5825g5) f5Var3).b(str5, Ed.a(e, C5871j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling getDownloadStatus() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void setOrientationProperties(@Nullable String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str2, "orientationPropertiesString");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            ((C5825g5) f5Var).a(str3, C5886k6.a(str3, "access$getTAG$p(...)", "setOrientationProperties called: ", str2));
        }
        if (this.a.z0) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str4 = Y5.a;
                C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str4, "setOrientationProperties called on unloaded ad");
                return;
            }
            return;
        }
        new Handler(this.a.getContainerContext().getMainLooper()).post(new C6545OooOoOO(this, str2, 1));
    }

    @JavascriptInterface
    public final void showAd(@Nullable String str, int i) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            ((C5825g5) f5Var).a(str2, C6075x8.a(str2, "access$getTAG$p(...)", "showAd is called with index ", i));
        }
        Ya ya = this.a;
        C5810f5 f5Var2 = ya.i;
        if (f5Var2 != null) {
            String str3 = Ya.P0;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            ((C5825g5) f5Var2).a(str3, "showPodAdAtIndex " + ya + ' ' + i);
        }
        if (ya.z != qd.VISIBLE || ya.V == null || ya.D.get()) {
            C5810f5 f5Var3 = ya.i;
            if (f5Var3 != null) {
                String str4 = Ya.P0;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var3).b(str4, "Cannot show index pod ad as the current ad is not viewable");
            }
            ya.b(false);
            return;
        }
        Z z = ya.V;
        if (z != null) {
            z.a(i, ya, ya.getFullScreenActivity());
        }
    }

    @JavascriptInterface
    public final void showAlert(@Nullable String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str2, "alert");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            ((C5825g5) f5Var).a(str3, C5886k6.a(str3, "access$getTAG$p(...)", "showAlert: ", str2));
        }
    }

    @JavascriptInterface
    public final void showEndCard(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "showEndCard is called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        C5810f5 f5Var3 = ya.i;
        if (f5Var3 != null) {
            String str4 = Ya.P0;
            C8255OooO0o0.OooOO0o(str4, "TAG");
            ((C5825g5) f5Var3).a(str4, "showEndCardFromInterActive");
        }
        C6066x referenceContainer = ya.getReferenceContainer();
        if (referenceContainer instanceof C6018t7) {
            ((C6018t7) referenceContainer).o();
        }
    }

    @JavascriptInterface
    public final void storePicture(@Nullable String str, @Nullable String str2) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str3, "storePicture is deprecated and no-op. ");
        }
    }

    @JavascriptInterface
    public final void submitAdReport(@Nullable String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        C8255OooO0o0.OooOOO0(str2, "adQualityUrl");
        C8255OooO0o0.OooOOO0(str3, "enableUserAdReportScreenshot");
        C8255OooO0o0.OooOOO0(str4, "templateInfo");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str5 = Y5.a;
            C8255OooO0o0.OooOO0o(str5, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str5, "submitAdReport called");
        }
        this.a.a(str2, str4, str3.equals("1"));
    }

    @JavascriptInterface
    @NotNull
    public final String supports(@Nullable String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str2, "feature");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str3 = Y5.a;
            ((C5825g5) f5Var).a(str3, C5886k6.a(str3, "access$getTAG$p(...)", "Checking support for: ", str2));
        }
        String valueOf = String.valueOf(this.a.e(str2));
        C5810f5 f5Var2 = this.d;
        if (f5Var2 != null) {
            String str4 = Y5.a;
            C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
            ((C5825g5) f5Var2).c(str4, "Message:" + str2 + " support: " + valueOf);
        }
        return valueOf;
    }

    @JavascriptInterface
    public final long timeSinceShow(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "timeSinceShow is called");
        }
        Ya ya = this.a;
        C5810f5 f5Var2 = ya.i;
        if (f5Var2 != null) {
            String str3 = Ya.P0;
            ((C5825g5) f5Var2).c(str3, Wa.a(ya, str3, "TAG", "timeSincePodShow "));
        }
        Z z = ya.V;
        if (z != null) {
            return ((Q0) z).A0();
        }
        return 0;
    }

    @JavascriptInterface
    public final void unload(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "unload called");
        }
        try {
            this.a.n();
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unload");
            I6.a((byte) 1, "InMobi", "Failed to unload ad; SDK encountered an unexpected error");
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                ((C5825g5) f5Var2).b(str3, Ed.a(e, C5871j6.a(str3, "access$getTAG$p(...)", "SDK encountered an expected error in handling the unload() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterBackButtonPressedEventListener(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "unregisterBackButtonPressedEventListener called");
        }
        Ya ya = this.a;
        if (ya == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        try {
            C5810f5 f5Var3 = ya.i;
            if (f5Var3 != null) {
                String str4 = Ya.P0;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var3).a(str4, "unregisterBackButtonPressedEventListener " + ya);
            }
            ya.C = null;
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unregisterBackButtonPressedEventListener");
            C5810f5 f5Var4 = this.d;
            if (f5Var4 != null) {
                String str5 = Y5.a;
                ((C5825g5) f5Var4).b(str5, Ed.a(e, C5871j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterBackButtonPressedEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceMuteEventListener(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "unregisterDeviceMuteEventListener called");
        }
        if (this.a == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        C5810f5 f5Var3 = this.d;
        if (f5Var3 != null) {
            String str4 = Y5.a;
            C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
            ((C5825g5) f5Var3).a(str4, "Unregister device mute event listener ...");
        }
        try {
            C5812f7 mediaProcessor = this.a.getMediaProcessor();
            if (mediaProcessor != null) {
                S6 s6 = mediaProcessor.d;
                if (s6 != null) {
                    s6.a();
                }
                mediaProcessor.d = null;
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unRegisterDeviceMuteEventListener");
            C5810f5 f5Var4 = this.d;
            if (f5Var4 != null) {
                String str5 = Y5.a;
                ((C5825g5) f5Var4).b(str5, Ed.a(e, C5871j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterDeviceMuteEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterDeviceVolumeChangeEventListener(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "unregisterDeviceVolumeChangeEventListener called");
        }
        if (this.a == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        C5810f5 f5Var3 = this.d;
        if (f5Var3 != null) {
            String str4 = Y5.a;
            C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
            ((C5825g5) f5Var3).a(str4, "Unregister device volume change listener ...");
        }
        try {
            C5812f7 mediaProcessor = this.a.getMediaProcessor();
            if (mediaProcessor != null) {
                S6 s6 = mediaProcessor.e;
                if (s6 != null) {
                    s6.a();
                }
                mediaProcessor.e = null;
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unregisterDeviceVolumeChangeEventListener");
            C5810f5 f5Var4 = this.d;
            if (f5Var4 != null) {
                String str5 = Y5.a;
                ((C5825g5) f5Var4).b(str5, Ed.a(e, C5871j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterDeviceVolumeChangeEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void unregisterHeadphonePluggedEventListener(@Nullable String str) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "unregisterHeadphonePluggedEventListener called");
        }
        if (this.a == null) {
            C5810f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                String str3 = Y5.a;
                C8255OooO0o0.OooOO0o(str3, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).b(str3, "Found a null instance of render view!");
                return;
            }
            return;
        }
        C5810f5 f5Var3 = this.d;
        if (f5Var3 != null) {
            String str4 = Y5.a;
            C8255OooO0o0.OooOO0o(str4, "access$getTAG$p(...)");
            ((C5825g5) f5Var3).a(str4, "Unregister headphone plugged event listener ...");
        }
        try {
            C5812f7 mediaProcessor = this.a.getMediaProcessor();
            if (mediaProcessor != null) {
                S6 s6 = mediaProcessor.f;
                if (s6 != null) {
                    s6.a();
                }
                mediaProcessor.f = null;
            }
        } catch (Exception e) {
            this.a.a(str, "Unexpected error", "unregisterHeadphonePluggedEventListener");
            C5810f5 f5Var4 = this.d;
            if (f5Var4 != null) {
                String str5 = Y5.a;
                ((C5825g5) f5Var4).b(str5, Ed.a(e, C5871j6.a(str5, "access$getTAG$p(...)", "SDK encountered unexpected error in handling unregisterHeadphonePluggedEventListener() request from creative; ")));
            }
        }
    }

    @JavascriptInterface
    public final void useCustomClose(@Nullable String str, boolean z) {
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "useCustomClose called:" + z);
        }
        new Handler(this.a.getContainerContext().getMainLooper()).post(new C6546OooOoo(this, z, str, 0));
    }

    @JavascriptInterface
    public final void zoom(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "jsCallbackNamespace");
        C5810f5 f5Var = this.d;
        if (f5Var != null) {
            String str2 = Y5.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            ((C5825g5) f5Var).a(str2, "zoom is called " + str + ' ' + i);
        }
        C5817fc.a(new OooO0OO(this, i, 12));
    }

    public static final void c(X5 x5) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        try {
            x5.a.p();
        } catch (Exception e) {
            C5810f5 f5Var = x5.d;
            if (f5Var != null) {
                String str = Y5.a;
                ((C5825g5) f5Var).b(str, Ed.a(e, C5871j6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in getting/setting default position; ")));
            }
        }
    }

    public final void a(String str, String str2, int i, float f, boolean z, C6017t6 t6Var) {
        C6017t6 t6Var2 = t6Var;
        if (t6Var2 != null) {
            t6Var2.g = "IN_CUSTOM";
        }
        new Handler(this.a.getContainerContext().getMainLooper()).post(new C6548OooOooO(this, t6Var, str2, i, str, f, z));
    }

    public static final void a(X5 x5, C6017t6 t6Var, String str, int i, String str2, float f, boolean z) {
        X5 x52 = x5;
        C6017t6 t6Var2 = t6Var;
        String str3 = str;
        String str4 = str2;
        C8255OooO0o0.OooOOO0(x52, "this$0");
        C8255OooO0o0.OooOOO0(str3, "$expandInput");
        try {
            if (x52.a.getEmbeddedBrowserJSCallbacks() == null) {
                C5810f5 f5Var = x52.d;
                if (f5Var != null) {
                    String str5 = Y5.a;
                    C8255OooO0o0.OooOO0o(str5, "access$getTAG$p(...)");
                    ((C5825g5) f5Var).b(str5, "Found a null instance of EmbeddedBrowserJSCallback instance to customExpand");
                }
                C5946o6 landingPageHandler = x52.a.getLandingPageHandler();
                C5841h6 h6Var = C5841h6.LPStartFailed;
                landingPageHandler.getClass();
                C8255OooO0o0.OooOOO0(h6Var, "funnelState");
                C5901l6.a(h6Var, t6Var2, (Integer) 8002, (Function2) new C5931n6(landingPageHandler));
                return;
            }
            C5810f5 f5Var2 = x52.d;
            if (f5Var2 != null) {
                String str6 = Y5.a;
                C8255OooO0o0.OooOO0o(str6, "access$getTAG$p(...)");
                ((C5825g5) f5Var2).a(str6, "Custom expand called. Url: ".concat(str3));
            }
            R3 r3 = R3.values()[i];
            if (r3 == R3.URL) {
                int a2 = x52.a.getLandingPageHandler().a("customExpand", str2, str, t6Var, (C5822g2) null);
                C5810f5 f5Var3 = x52.d;
                if (f5Var3 != null) {
                    String str7 = Y5.a;
                    C8255OooO0o0.OooOO0o(str7, "access$getTAG$p(...)");
                    ((C5825g5) f5Var3).a(str7, "processCustomExpandRequest: " + a2);
                }
                if (a2 == 3) {
                    S3 embeddedBrowserJSCallbacks = x52.a.getEmbeddedBrowserJSCallbacks();
                    if (embeddedBrowserJSCallbacks != null) {
                        ((N4) embeddedBrowserJSCallbacks).a(str, r3, f, z, x52.a.getViewTouchTimestamp(), t6Var);
                    }
                    C5946o6 landingPageHandler2 = x52.a.getLandingPageHandler();
                    C5841h6 h6Var2 = C5841h6.LPStartSuccess;
                    landingPageHandler2.getClass();
                    C8255OooO0o0.OooOOO0(h6Var2, "funnelState");
                    C5901l6.a(h6Var2, t6Var2, (Integer) null, (Function2) new C5931n6(landingPageHandler2));
                    Ra ra = x52.a.getLandingPageHandler().d;
                    if (ra != null) {
                        Ya.a(ra.a, "customExpand", str4, str3);
                        return;
                    }
                    return;
                }
                S3 embeddedBrowserJSCallbacks2 = x52.a.getEmbeddedBrowserJSCallbacks();
                if (embeddedBrowserJSCallbacks2 != null) {
                    P4.a(((N4) embeddedBrowserJSCallbacks2).a);
                    return;
                }
                return;
            }
            S3 embeddedBrowserJSCallbacks3 = x52.a.getEmbeddedBrowserJSCallbacks();
            if (embeddedBrowserJSCallbacks3 != null) {
                ((N4) embeddedBrowserJSCallbacks3).a(str, r3, f, z, x52.a.getViewTouchTimestamp(), t6Var);
            }
            C5946o6 landingPageHandler3 = x52.a.getLandingPageHandler();
            C5841h6 h6Var3 = C5841h6.LPStartSuccess;
            landingPageHandler3.getClass();
            C8255OooO0o0.OooOOO0(h6Var3, "funnelState");
            C5901l6.a(h6Var3, t6Var2, (Integer) null, (Function2) new C5931n6(landingPageHandler3));
            Ra ra2 = x52.a.getLandingPageHandler().d;
            if (ra2 != null) {
                Ya.a(ra2.a, "customExpand", str4, str3);
            }
        } catch (Exception e) {
            x52.a.a(str4, "Unexpected error", "customExpand");
            C5946o6 landingPageHandler4 = x52.a.getLandingPageHandler();
            C5841h6 h6Var4 = C5841h6.LPStartFailed;
            landingPageHandler4.getClass();
            C8255OooO0o0.OooOOO0(h6Var4, "funnelState");
            C5901l6.a(h6Var4, t6Var2, (Integer) 9, (Function2) new C5931n6(landingPageHandler4));
            I6.a((byte) 1, "InMobi", "Failed to custom expand ad; SDK encountered an unexpected error");
            C5810f5 f5Var4 = x52.d;
            if (f5Var4 != null) {
                String str8 = Y5.a;
                ((C5825g5) f5Var4).b(str8, Ed.a(e, C5871j6.a(str8, "access$getTAG$p(...)", "SDK encountered unexpected error in handling customExpand() request; ")));
            }
        }
    }

    public static final void b(X5 x5) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        try {
            x5.a.o();
        } catch (Exception e) {
            C5810f5 f5Var = x5.d;
            if (f5Var != null) {
                String str = Y5.a;
                ((C5825g5) f5Var).b(str, Ed.a(e, C5871j6.a(str, "access$getTAG$p(...)", "SDK encountered unexpected error in getting/setting current position; ")));
            }
        }
    }

    public static final void b(X5 x5, String str) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        C8255OooO0o0.OooOOO0(str, "$orientationPropertiesString");
        K9 orientationProperties = x5.a.getOrientationProperties();
        if (orientationProperties != null) {
            K9 k9 = new K9();
            k9.d = str;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("forceOrientation", orientationProperties.f4374b);
                C8255OooO0o0.OooOO0o(optString, "optString(...)");
                k9.f4374b = optString;
                k9.a = jSONObject.optBoolean("allowOrientationChange", orientationProperties.a);
                String optString2 = jSONObject.optString("direction", orientationProperties.c);
                C8255OooO0o0.OooOO0o(optString2, "optString(...)");
                k9.c = optString2;
                if (!C8255OooO0o0.OooO0o(k9.f4374b, d9.h.D) && !C8255OooO0o0.OooO0o(k9.f4374b, d9.h.C)) {
                    k9.f4374b = "none";
                }
                if (!C8255OooO0o0.OooO0o(k9.c, "left") && !C8255OooO0o0.OooO0o(k9.c, TtmlNode.RIGHT)) {
                    k9.c = TtmlNode.RIGHT;
                }
            } catch (JSONException unused) {
                k9 = null;
            }
            x5.c = k9;
        }
        K9 k92 = x5.c;
        if (k92 != null) {
            x5.a.setOrientationProperties(k92);
        }
    }

    public static final void b(X5 x5, boolean z, String str) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        try {
            x5.a.e(z);
        } catch (Exception e) {
            x5.a.a(str, "Unexpected error", "useCustomClose");
            C5810f5 f5Var = x5.d;
            if (f5Var != null) {
                String str2 = Y5.a;
                ((C5825g5) f5Var).b(str2, Ed.a(e, C5871j6.a(str2, "access$getTAG$p(...)", "SDK encountered internal error in handling useCustomClose() request from creative; ")));
            }
        }
    }

    public static final void a(X5 x5) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        if (x5.a.getEmbeddedBrowserJSCallbacks() == null) {
            C5810f5 f5Var = x5.d;
            if (f5Var != null) {
                String str = Y5.a;
                C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                ((C5825g5) f5Var).b(str, "Found a null instance of EmbeddedBrowserJSCallback instance to closeCustomExpand");
                return;
            }
            return;
        }
        S3 embeddedBrowserJSCallbacks = x5.a.getEmbeddedBrowserJSCallbacks();
        if (embeddedBrowserJSCallbacks != null) {
            P4.a(((N4) embeddedBrowserJSCallbacks).a);
        }
    }

    public static final void a(X5 x5, String str) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        try {
            C6066x referenceContainer = x5.a.getReferenceContainer();
            if (referenceContainer != null) {
                referenceContainer.a();
            }
        } catch (Exception e) {
            x5.a.a(str, "Unexpected error", "close");
            I6.a((byte) 1, "InMobi", "Failed to close ad; SDK encountered an unexpected error");
            C5810f5 f5Var = x5.d;
            if (f5Var != null) {
                String str2 = Y5.a;
                ((C5825g5) f5Var).b(str2, Ed.a(e, C5871j6.a(str2, "access$getTAG$p(...)", "SDK encountered an expected error in handling the close() request from creative; ")));
            }
        }
    }

    public static final void a(X5 x5, boolean z, String str) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        try {
            x5.a.d(z);
        } catch (Exception e) {
            x5.a.a(str, "Unexpected error", "disableCloseRegion");
            C5810f5 f5Var = x5.d;
            if (f5Var != null) {
                String str2 = Y5.a;
                ((C5825g5) f5Var).b(str2, Ed.a(e, C5871j6.a(str2, "access$getTAG$p(...)", "SDK encountered unexpected error in handling disableCloseRegion() request from creative; ")));
            }
        }
    }

    public static final void a(X5 x5, int i) {
        C8255OooO0o0.OooOOO0(x5, "this$0");
        x5.a.setInitialScale(i);
    }
}
