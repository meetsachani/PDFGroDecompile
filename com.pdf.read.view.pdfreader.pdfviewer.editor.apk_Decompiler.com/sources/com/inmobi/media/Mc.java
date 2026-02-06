package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.util.Map;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0oo0OOO.C6519OooO;
import oOOO0O0O.o0oo0OOO.C6528OooOO0;
import oOOO0O0O.o0oo0OOO.C6529OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class Mc extends E0 {
    @NotNull
    public static final Lc h = new Lc();
    private static final String i = "Mc";
    @NotNull
    public static final String j = "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad for placement id: ";
    @NotNull
    public static final String k = "Ad show is already called. Please wait for the the ad to be shown.";
    @NotNull
    public static final String l = "preload() and load() cannot be called on the same instance, please use a different instance.";
    @NotNull
    public static final String m = "Please make an ad request first in order to start loading the ad.";
    @NotNull
    public static final String n = "An ad load is already in progress. Please wait for the load to complete before requesting for another ad for placement id: ";
    private byte a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f4386b;
    @Nullable
    private PublisherCallbacks c;
    @NotNull
    private final Handler d = new Handler(Looper.getMainLooper());
    @Nullable
    private AdMetaInfo e;
    @Nullable
    private C5810f5 f;
    @Nullable
    private WatermarkData g;

    public static /* synthetic */ void r() {
    }

    public final void a(byte b2) {
        this.a = b2;
    }

    public final void b(@Nullable PublisherCallbacks publisherCallbacks) {
        this.c = publisherCallbacks;
    }

    public void c(AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdLoadSucceeded " + this);
        }
        this.e = adMetaInfo;
        Q0 j2 = j();
        if (j2 != null) {
            j2.b((byte) 1);
        }
    }

    public final void d(@Nullable AdMetaInfo adMetaInfo) {
        this.e = adMetaInfo;
    }

    public void e() {
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdWillShow " + this);
        }
        byte b2 = this.a;
        if (b2 != 4 && b2 != 5) {
            this.d.post(new C6528OooOO0(this, 0));
            C5810f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                String str2 = i;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).d(str2, "AdManager state - WILL_DISPLAY");
            }
            this.a = 4;
        }
    }

    public void h() {
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onUserLeftApplication " + this);
        }
        this.d.post(new C6528OooOO0(this, 2));
    }

    public abstract Q0 j();

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getBidInfo();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final org.json.JSONObject k() {
        /*
            r1 = this;
            com.inmobi.ads.AdMetaInfo r0 = r1.e
            if (r0 == 0) goto L_0x000a
            org.json.JSONObject r0 = r0.getBidInfo()
            if (r0 != 0) goto L_0x000f
        L_0x000a:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L_0x000f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Mc.k():org.json.JSONObject");
    }

    @Nullable
    public final PublisherCallbacks l() {
        return this.c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getCreativeID();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m() {
        /*
            r1 = this;
            com.inmobi.ads.AdMetaInfo r0 = r1.e
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getCreativeID()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Mc.m():java.lang.String");
    }

    @Nullable
    public final AdMetaInfo n() {
        return this.e;
    }

    public final byte o() {
        return v() ? (byte) 2 : 1;
    }

    @Nullable
    public final C5810f5 p() {
        return this.f;
    }

    public final byte q() {
        return this.a;
    }

    @NotNull
    public final Handler s() {
        return this.d;
    }

    @Nullable
    public final WatermarkData t() {
        return this.g;
    }

    @Nullable
    public final Boolean u() {
        return this.f4386b;
    }

    public final boolean v() {
        PublisherCallbacks publisherCallbacks = this.c;
        return publisherCallbacks != null && publisherCallbacks.getType() == 1;
    }

    public void w() {
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "submitAdLoadCalled " + this);
        }
        Q0 j2 = j();
        if (j2 != null) {
            j2.t0();
        }
    }

    public final void a(@Nullable Boolean bool) {
        this.f4386b = bool;
    }

    public final void b(@Nullable WatermarkData watermarkData) {
        this.g = watermarkData;
    }

    public final void a(@Nullable C5810f5 f5Var) {
        this.f = f5Var;
    }

    public final void b(@Nullable Q0 q0, @NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onLoadFailure " + this);
        }
        C5810f5 f5Var2 = this.f;
        if (f5Var2 != null) {
            String str2 = i;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).d(str2, "AdManager state - LOAD_FAILED");
        }
        this.a = 3;
        this.d.post(new C3429HISPj7KHQ7(q0, 20, this, inMobiAdRequestStatus));
    }

    public static final void a(Q0 q0, Mc mc, InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "$status");
        if (q0 != null) {
            q0.b((byte) 1);
        }
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onAdLoadFailed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdLoadFailed(inMobiAdRequestStatus);
        }
        C5810f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a();
        }
    }

    public static final void c(Mc mc) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onUserLeftApplication");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onUserLeftApplication();
        }
    }

    public void b(AdMetaInfo adMetaInfo) {
        Q0 j2;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdFetchSuccess " + this);
        }
        C5810f5 f5Var2 = this.f;
        if (f5Var2 != null) {
            String str2 = i;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).d(str2, "AdManager state - FETCHED");
        }
        this.a = 7;
        if (v() && (j2 = j()) != null) {
            j2.b((byte) 2);
        }
    }

    public void a(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdFetchFailed " + this);
        }
        this.a = 3;
        this.d.post(new C6519OooO(this, inMobiAdRequestStatus, 0));
    }

    public static final void a(Mc mc, InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "$status");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onAdFetchFailed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdFetchFailed(inMobiAdRequestStatus);
        }
        C5810f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a();
        }
    }

    public static final void b(Mc mc) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onAdWillShow");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdWillDisplay();
        }
    }

    public void a(@NotNull AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdDisplayed " + this);
        }
        if (this.a != 5) {
            this.e = adMetaInfo;
            this.d.post(new C4504eyd3OXAZgV(26, this, adMetaInfo));
            C5810f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                String str2 = i;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).d(str2, "AdManager state - DISPLAYED");
            }
            this.a = 5;
        }
    }

    public void b(@NotNull Map<Object, ? extends Object> map) {
        C8255OooO0o0.OooOOO0(map, "rewards");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdRewardActionCompleted " + this);
        }
        this.d.post(new C6529OooOO0O(this, map, 1));
    }

    public static final void b(Mc mc, Map map) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C8255OooO0o0.OooOOO0(map, "$rewards");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onRewardsUnlocked");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRewardsUnlocked(map);
        }
    }

    public void b(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "reason");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onRequestCreationFailed " + this);
        }
        this.d.post(new C6519OooO(this, inMobiAdRequestStatus, 1));
    }

    public static final void a(Mc mc, AdMetaInfo adMetaInfo) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C8255OooO0o0.OooOOO0(adMetaInfo, "$info");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onAdDisplayed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDisplayed(adMetaInfo);
        }
    }

    public static final void b(Mc mc, InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "$reason");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onRequestPayloadCreationFailed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
        }
        C5810f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a();
        }
    }

    public void a(@Nullable Q0 q0, @NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdLoadFailed " + this);
        }
        b(q0, inMobiAdRequestStatus);
    }

    public void b() {
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdDismissed " + this);
        }
        this.d.post(new C6528OooOO0(this, 1));
        C5810f5 f5Var2 = this.f;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a();
        }
    }

    public void a(@NotNull Map<Object, ? extends Object> map) {
        C8255OooO0o0.OooOOO0(map, "params");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdInteraction " + this);
        }
        this.d.post(new C6529OooOO0O(this, map, 0));
    }

    public static final void a(Mc mc, Map map) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C8255OooO0o0.OooOOO0(map, "$params");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onAdClicked");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdClicked(map);
        }
    }

    public final void a(@NotNull PublisherCallbacks publisherCallbacks) {
        C8255OooO0o0.OooOOO0(publisherCallbacks, "callbacks");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "getSignals " + this);
        }
        if (j() != null) {
            Q0 j2 = j();
            if (j2 != null) {
                j2.y0();
            }
            this.c = publisherCallbacks;
            Q0 j3 = j();
            if (j3 != null) {
                j3.P();
            }
        }
    }

    public void a(@Nullable byte[] bArr, @NotNull PublisherCallbacks publisherCallbacks) {
        Q0 j2;
        Q0 j3;
        C8255OooO0o0.OooOOO0(publisherCallbacks, "callbacks");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "load " + this);
        }
        if (C8255OooO0o0.OooO0o(this.f4386b, Boolean.TRUE)) {
            I6.a((byte) 1, "InMobi", "Cannot call load(byte[]) API after load() API is called");
            C5810f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                String str2 = i;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) f5Var2).a(str2, "Cannot call load(byte[]) API after load() API is called");
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            Q0 j4 = j();
            if (j4 != null) {
                j4.a(2140);
                return;
            }
            return;
        }
        this.f4386b = Boolean.FALSE;
        this.a = 1;
        C5810f5 f5Var3 = this.f;
        if (!(f5Var3 == null || (j3 = j()) == null)) {
            j3.a(f5Var3);
        }
        if (j() != null && (j2 = j()) != null && j2.e((byte) 1)) {
            C5810f5 f5Var4 = this.f;
            if (f5Var4 != null) {
                String str3 = i;
                C8255OooO0o0.OooOO0o(str3, "TAG");
                ((C5825g5) f5Var4).a(str3, "load starting. Started INTERNAL_LOAD_TIMER");
            }
            this.c = publisherCallbacks;
            Q0 j5 = j();
            if (j5 != null) {
                j5.a(bArr);
            }
        }
    }

    public void a(@NotNull byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "request");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onRequestCreated " + this);
        }
        this.d.post(new C4504eyd3OXAZgV(25, this, bArr));
    }

    public static final void a(Mc mc, byte[] bArr) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C8255OooO0o0.OooOOO0(bArr, "$request");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onRequestPayloadCreated");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onRequestPayloadCreated(bArr);
        }
        C5810f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a();
        }
    }

    public void a(@NotNull WatermarkData watermarkData) {
        C8255OooO0o0.OooOOO0(watermarkData, "watermarkData");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            StringBuilder a2 = C5871j6.a(str, "TAG", "setWatermark - ");
            a2.append(watermarkData.getWatermarkBase64EncodedString());
            ((C5825g5) f5Var).c(str, a2.toString());
        }
        this.g = watermarkData;
    }

    public final boolean a(@NotNull String str, @NotNull String str2, @Nullable PublisherCallbacks publisherCallbacks) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "placementString");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            ((C5825g5) f5Var).c(str, "canProceedToLoad " + this);
        }
        PublisherCallbacks publisherCallbacks2 = this.c;
        if (publisherCallbacks2 == null || publisherCallbacks == null || publisherCallbacks2.getType() == publisherCallbacks.getType()) {
            byte b2 = this.a;
            if (b2 == 8) {
                I6.a((byte) 1, str, n.concat(str2));
                C5810f5 f5Var2 = this.f;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).b(str, C5820g0.a(n, str2));
                }
                Q0 j2 = j();
                if (j2 == null) {
                    return false;
                }
                j2.a(2002);
                return false;
            } else if (b2 == 1) {
                I6.a((byte) 1, str, n.concat(str2));
                C5810f5 f5Var3 = this.f;
                if (f5Var3 != null) {
                    ((C5825g5) f5Var3).b(str, C5820g0.a(n, str2));
                }
                Q0 j3 = j();
                if (j3 == null) {
                    return false;
                }
                j3.a(2001);
                return false;
            } else if (b2 != 5) {
                return true;
            } else {
                I6.a((byte) 1, str, j.concat(str2));
                C5810f5 f5Var4 = this.f;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).b(str, C5820g0.a(j, str2));
                }
                b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                Q0 j4 = j();
                if (j4 == null) {
                    return false;
                }
                j4.b(2003);
                return false;
            }
        } else {
            String str3 = i;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            I6.a((byte) 1, str3, l);
            C5810f5 f5Var5 = this.f;
            if (f5Var5 != null) {
                ((C5825g5) f5Var5).b(str, l);
            }
            Q0 j5 = j();
            if (j5 != null) {
                j5.a(2005);
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
            return false;
        }
    }

    public final boolean a(@NotNull String str, @NotNull String str2) throws IllegalStateException {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "placementString");
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str3 = i;
            C8255OooO0o0.OooOO0o(str3, "TAG");
            ((C5825g5) f5Var).c(str3, "canRender " + this);
        }
        byte b2 = this.a;
        if (b2 == 1) {
            I6.a((byte) 1, str, n.concat(str2));
            C5810f5 f5Var2 = this.f;
            if (f5Var2 != null) {
                String str4 = i;
                C8255OooO0o0.OooOO0o(str4, "TAG");
                ((C5825g5) f5Var2).b(str4, "adload in progress");
            }
            Q0 j2 = j();
            if (j2 == null) {
                return false;
            }
            j2.b(2129);
            return false;
        } else if (b2 == 8) {
            I6.a((byte) 1, str, n.concat(str2));
            C5810f5 f5Var3 = this.f;
            if (f5Var3 != null) {
                String str5 = i;
                C8255OooO0o0.OooOO0o(str5, "TAG");
                ((C5825g5) f5Var3).b(str5, "ad loading into view is in progress");
            }
            Q0 j3 = j();
            if (j3 == null) {
                return false;
            }
            j3.b(2164);
            return false;
        } else if (b2 == 5) {
            I6.a((byte) 1, str, j.concat(str2));
            C5810f5 f5Var4 = this.f;
            if (f5Var4 != null) {
                String str6 = i;
                C8255OooO0o0.OooOO0o(str6, "TAG");
                ((C5825g5) f5Var4).b(str6, "ad active before renderAd");
            }
            Q0 j4 = j();
            if (j4 != null) {
                j4.b(2130);
            }
            Q0 j5 = j();
            if (j5 != null) {
                j5.m0();
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
            return false;
        } else if (b2 == 7) {
            return true;
        } else {
            C5810f5 f5Var5 = this.f;
            if (f5Var5 != null) {
                String str7 = i;
                C8255OooO0o0.OooOO0o(str7, "TAG");
                ((C5825g5) f5Var5).b(str7, "ad in illegal state");
            }
            Q0 j6 = j();
            if (j6 != null) {
                j6.b(2165);
            }
            Q0 j7 = j();
            if (j7 != null) {
                j7.m0();
            }
            b(j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            throw new IllegalStateException(m);
        }
    }

    public static final void a(Mc mc) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).a(str, "callback - onAdDismissed");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdDismissed();
            return;
        }
        C5810f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            String str2 = i;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).b(str2, "callback is null");
        }
    }

    public void a(@Nullable C5995rc rcVar) {
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "onAdImpression " + this);
        }
        this.d.post(new C4504eyd3OXAZgV(27, this, rcVar));
    }

    public static final void a(Mc mc, C5995rc rcVar) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        if (mc.c == null) {
            C5810f5 f5Var = mc.f;
            if (f5Var != null) {
                String str = i;
                C8255OooO0o0.OooOO0o(str, "TAG");
                ((C5825g5) f5Var).b(str, "callback is null");
            }
            if (rcVar != null) {
                rcVar.c();
                return;
            }
            return;
        }
        C5810f5 f5Var2 = mc.f;
        if (f5Var2 != null) {
            String str2 = i;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var2).a(str2, "callback - onAdImpression");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAdImpression(rcVar);
        }
    }

    public void a(@NotNull B1 b1) {
        C8255OooO0o0.OooOOO0(b1, "audioStatusInternal");
        this.d.post(new C4504eyd3OXAZgV(24, this, b1));
    }

    public static final void a(Mc mc, B1 b1) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C8255OooO0o0.OooOOO0(b1, "$audioStatusInternal");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str = i;
            StringBuilder a2 = C5871j6.a(str, "TAG", "callback - onAudioStatusChanged - ");
            a2.append(b1.a);
            ((C5825g5) f5Var).a(str, a2.toString());
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onAudioStatusChanged(b1);
        }
    }

    public void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "log");
        this.d.post(new C4504eyd3OXAZgV(23, this, str));
    }

    public static final void a(Mc mc, String str) {
        C8255OooO0o0.OooOOO0(mc, "this$0");
        C8255OooO0o0.OooOOO0(str, "$log");
        C5810f5 f5Var = mc.f;
        if (f5Var != null) {
            String str2 = i;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            ((C5825g5) f5Var).a(str2, "callback - onImraidLog");
        }
        PublisherCallbacks publisherCallbacks = mc.c;
        if (publisherCallbacks != null) {
            publisherCallbacks.onImraidLog(str);
        }
    }

    public void a(short s) {
        C5810f5 f5Var = this.f;
        if (f5Var != null) {
            String str = i;
            C8255OooO0o0.OooOO0o(str, "TAG");
            ((C5825g5) f5Var).c(str, "submitAdLoadDroppedAtSDK " + this);
        }
        Q0 j2 = j();
        if (j2 != null) {
            j2.a(s);
        }
    }
}
