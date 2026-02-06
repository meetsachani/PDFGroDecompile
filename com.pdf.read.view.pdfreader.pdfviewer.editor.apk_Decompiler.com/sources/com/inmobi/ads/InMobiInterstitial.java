package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.media.C5765c5;
import com.inmobi.media.C5780d5;
import com.inmobi.media.C6058w5;
import com.inmobi.media.I6;
import com.inmobi.media.Kb;
import com.inmobi.media.L5;
import com.inmobi.media.Lb;
import com.inmobi.media.M5;
import com.inmobi.media.N3;
import com.inmobi.media.R5;
import com.inmobi.media.S5;
import com.inmobi.media.Y9;
import java.lang.ref.WeakReference;
import java.util.Map;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InMobiInterstitial {
    @NotNull
    public static final C5780d5 Companion = new C5780d5();
    public final Context a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4318b;
    public final WeakReference c;
    public final Y9 d;
    public final a e = new a(this);
    public final f f = new f(this);
    public S5 mAdManager;
    public L5 mPubListener;

    public static final class a extends R5 {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull InMobiInterstitial inMobiInterstitial) {
            super(inMobiInterstitial);
            C8255OooO0o0.OooOOO0(inMobiInterstitial, "interstitial");
        }

        public byte getType() {
            return 0;
        }

        public void onAdFetchFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
            L5 mPubListener$media_release;
            C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
            InMobiInterstitial inMobiInterstitial = this.a.get();
            if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
                mPubListener$media_release.a((Object) inMobiInterstitial, inMobiAdRequestStatus);
            }
        }

        public void onAdFetchSuccessful(@NotNull AdMetaInfo adMetaInfo) {
            C8255OooO0o0.OooOOO0(adMetaInfo, "info");
            super.onAdFetchSuccessful(adMetaInfo);
            InMobiInterstitial inMobiInterstitial = this.a.get();
            if (inMobiInterstitial != null) {
                try {
                    inMobiInterstitial.getMAdManager$media_release().D();
                } catch (IllegalStateException e) {
                    String access$getTAG$cp = InMobiInterstitial.access$getTAG$cp();
                    C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                    I6.a((byte) 1, access$getTAG$cp, e.getMessage());
                    inMobiInterstitial.getMPubListener$media_release().a((Object) inMobiInterstitial, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                }
            }
        }
    }

    public InMobiInterstitial(@NotNull Context context, long j, @NotNull InterstitialAdEventListener interstitialAdEventListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(interstitialAdEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Y9 y9 = new Y9();
        this.d = y9;
        if (Kb.q()) {
            Context applicationContext = context.getApplicationContext();
            C8255OooO0o0.OooOO0o(applicationContext, "getApplicationContext(...)");
            this.a = applicationContext;
            y9.a = j;
            this.c = new WeakReference(context);
            setMPubListener$media_release(new M5(interstitialAdEventListener));
            setMAdManager$media_release(new S5());
            return;
        }
        throw new SdkNotInitializedException("InMobiInterstitial");
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiInterstitial";
    }

    @C8197BsUTWEAMAI
    public static /* synthetic */ void getPreloadManager$annotations() {
    }

    public final void disableHardwareAcceleration() {
        this.d.d = true;
    }

    @NotNull
    public final S5 getMAdManager$media_release() {
        S5 s5 = this.mAdManager;
        if (s5 != null) {
            return s5;
        }
        C8255OooO0o0.Ooooo00("mAdManager");
        throw null;
    }

    @NotNull
    public final L5 getMPubListener$media_release() {
        L5 l5 = this.mPubListener;
        if (l5 != null) {
            return l5;
        }
        C8255OooO0o0.Ooooo00("mPubListener");
        throw null;
    }

    @NotNull
    public final PreloadManager getPreloadManager() {
        return this.f;
    }

    @C8197BsUTWEAMAI
    public final void getSignals() {
        this.d.e = "AB";
        S5 mAdManager$media_release = getMAdManager$media_release();
        Y9 y9 = this.d;
        Context context = this.a;
        if (context != null) {
            mAdManager$media_release.a(y9, context, false, "getToken");
            getMAdManager$media_release().a((PublisherCallbacks) this.e);
            return;
        }
        C8255OooO0o0.Ooooo00("mContext");
        throw null;
    }

    public final boolean isReady() {
        boolean B = getMAdManager$media_release().B();
        if (!B) {
            getMAdManager$media_release().E();
        }
        return B;
    }

    public final void load(@Nullable byte[] bArr) {
        this.f4318b = true;
        this.d.e = "AB";
        S5 mAdManager$media_release = getMAdManager$media_release();
        Y9 y9 = this.d;
        Context context = this.a;
        if (context != null) {
            S5.a(mAdManager$media_release, y9, context, false, (String) null, 12, (Object) null);
            if (Build.VERSION.SDK_INT >= 29) {
                N3.b((Context) this.c.get());
            }
            getMAdManager$media_release().a(bArr, (PublisherCallbacks) this.e);
            return;
        }
        C8255OooO0o0.Ooooo00("mContext");
        throw null;
    }

    public final void loadAdUnit() {
        getMAdManager$media_release().c((PublisherCallbacks) this.e);
    }

    public final void setContentUrl(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "contentUrl");
        this.d.f = str;
    }

    public final void setExtras(@Nullable Map<String, String> map) {
        if (map != null) {
            Lb.a(map.get("tp"));
            Lb.b(map.get("tp-v"));
        }
        this.d.c = map;
    }

    public final void setKeywords(@Nullable String str) {
        this.d.f4446b = str;
    }

    public final void setListener(@NotNull InterstitialAdEventListener interstitialAdEventListener) {
        C8255OooO0o0.OooOOO0(interstitialAdEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        setMPubListener$media_release(new M5(interstitialAdEventListener));
    }

    public final void setMAdManager$media_release(@NotNull S5 s5) {
        C8255OooO0o0.OooOOO0(s5, "<set-?>");
        this.mAdManager = s5;
    }

    public final void setMPubListener$media_release(@NotNull L5 l5) {
        C8255OooO0o0.OooOOO0(l5, "<set-?>");
        this.mPubListener = l5;
    }

    public final void setWatermarkData(@NotNull WatermarkData watermarkData) {
        C8255OooO0o0.OooOOO0(watermarkData, "watermarkData");
        getMAdManager$media_release().a(watermarkData);
    }

    public final void show() {
        try {
            if (!this.f4318b) {
                I6.a((byte) 1, "InMobiInterstitial", "load() must be called before trying to show the ad");
            } else {
                getMAdManager$media_release().F();
            }
        } catch (Exception e2) {
            I6.a((byte) 1, "InMobiInterstitial", "Unable to show ad; SDK encountered an unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void load() {
        try {
            this.f4318b = true;
            this.d.e = "NonAB";
            S5 mAdManager$media_release = getMAdManager$media_release();
            Y9 y9 = this.d;
            Context context = this.a;
            if (context != null) {
                S5.a(mAdManager$media_release, y9, context, false, (String) null, 12, (Object) null);
                if (Build.VERSION.SDK_INT >= 29) {
                    N3.b((Context) this.c.get());
                }
                loadAdUnit();
                return;
            }
            C8255OooO0o0.Ooooo00("mContext");
            throw null;
        } catch (Exception e2) {
            I6.a((byte) 1, "InMobiInterstitial", "Unable to load ad; SDK encountered an unexpected error");
            getMAdManager$media_release().a(2000);
            getMAdManager$media_release().a(getMAdManager$media_release().j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }
}
