package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class R5 extends PublisherCallbacks {
    @NotNull
    public WeakReference<InMobiInterstitial> a;

    public R5(InMobiInterstitial inMobiInterstitial) {
        C8255OooO0o0.OooOOO0(inMobiInterstitial, "interstitial");
        this.a = new WeakReference<>(inMobiInterstitial);
    }

    public byte getType() {
        return 1;
    }

    public void onAdClicked(@NotNull Map<Object, ? extends Object> map) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(map, "params");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a((Object) inMobiInterstitial, (Map) map);
        }
    }

    public void onAdDismissed() {
        L5 mPubListener$media_release;
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).a.onAdDismissed(inMobiInterstitial);
        }
    }

    public void onAdDisplayFailed() {
        L5 mPubListener$media_release;
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).a.onAdDisplayFailed(inMobiInterstitial);
        }
    }

    public void onAdDisplayed(@NotNull AdMetaInfo adMetaInfo) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).a.onAdDisplayed(inMobiInterstitial, adMetaInfo);
        }
    }

    public void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).a.onAdFetchFailed(inMobiInterstitial, inMobiAdRequestStatus);
        }
    }

    public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a((Object) inMobiInterstitial, adMetaInfo);
        }
    }

    public void onAdImpression(@Nullable C5995rc rcVar) {
        InMobiInterstitial inMobiInterstitial = this.a.get();
        L5 mPubListener$media_release = inMobiInterstitial != null ? inMobiInterstitial.getMPubListener$media_release() : null;
        if (mPubListener$media_release != null) {
            mPubListener$media_release.a(inMobiInterstitial);
            if (rcVar != null) {
                rcVar.d();
            }
        } else if (rcVar != null) {
            rcVar.c();
        }
    }

    public void onAdLoadFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a((Object) inMobiInterstitial, inMobiAdRequestStatus);
        }
    }

    public void onAdLoadSucceeded(@NotNull AdMetaInfo adMetaInfo) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            mPubListener$media_release.b(inMobiInterstitial, adMetaInfo);
        }
    }

    public void onAdWillDisplay() {
        L5 mPubListener$media_release;
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).a.onAdWillDisplay(inMobiInterstitial);
        }
    }

    public void onImraidLog(@NotNull String str) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(str, "log");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a((Object) inMobiInterstitial, str);
        }
    }

    public void onRequestPayloadCreated(@NotNull byte[] bArr) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(bArr, "request");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).a.onRequestPayloadCreated(bArr);
        }
    }

    public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "reason");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).a.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
        }
    }

    public void onRewardsUnlocked(@NotNull Map<Object, ? extends Object> map) {
        L5 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(map, "rewards");
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).a.onRewardsUnlocked(inMobiInterstitial, map);
        }
    }

    public void onUserLeftApplication() {
        L5 mPubListener$media_release;
        InMobiInterstitial inMobiInterstitial = this.a.get();
        if (inMobiInterstitial != null && (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) != null) {
            ((M5) mPubListener$media_release).a.onUserLeftApplication(inMobiInterstitial);
        }
    }
}
