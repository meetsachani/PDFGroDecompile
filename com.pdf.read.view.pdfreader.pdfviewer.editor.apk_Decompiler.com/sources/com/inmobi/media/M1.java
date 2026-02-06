package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.AudioStatus;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import java.lang.ref.WeakReference;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class M1 extends PublisherCallbacks {
    @NotNull
    private WeakReference<InMobiBanner> a;

    public M1(InMobiBanner inMobiBanner) {
        C8255OooO0o0.OooOOO0(inMobiBanner, "banner");
        this.a = new WeakReference<>(inMobiBanner);
    }

    @NotNull
    public final WeakReference<InMobiBanner> a() {
        return this.a;
    }

    public byte getType() {
        return 1;
    }

    public void onAdClicked(@NotNull Map<Object, ? extends Object> map) {
        F1 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(map, "params");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a((Object) inMobiBanner, (Map) map);
        }
    }

    public void onAdDismissed() {
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null) {
            F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
            if (mPubListener$media_release != null) {
                ((G1) mPubListener$media_release).a.onAdDismissed(inMobiBanner);
            }
            inMobiBanner.scheduleRefresh$media_release();
        }
    }

    public void onAdDisplayed(@NotNull AdMetaInfo adMetaInfo) {
        F1 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            ((G1) mPubListener$media_release).a.onAdDisplayed(inMobiBanner);
        }
    }

    public void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
        F1 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            ((G1) mPubListener$media_release).a.onAdFetchFailed(inMobiBanner, inMobiAdRequestStatus);
        }
    }

    public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
        F1 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a((Object) inMobiBanner, adMetaInfo);
        }
    }

    public void onAdImpression(@Nullable C5995rc rcVar) {
        InMobiBanner inMobiBanner = this.a.get();
        F1 mPubListener$media_release = inMobiBanner != null ? inMobiBanner.getMPubListener$media_release() : null;
        if (mPubListener$media_release != null) {
            mPubListener$media_release.a(inMobiBanner);
            if (rcVar != null) {
                rcVar.d();
            }
        } else if (rcVar != null) {
            rcVar.c();
        }
    }

    public void onAdLoadFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null) {
            F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
            if (mPubListener$media_release != null) {
                mPubListener$media_release.a((Object) inMobiBanner, inMobiAdRequestStatus);
            }
            inMobiBanner.scheduleRefresh$media_release();
        }
    }

    public void onAdLoadSucceeded(@NotNull AdMetaInfo adMetaInfo) {
        P1 mAdManager$media_release;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mAdManager$media_release = inMobiBanner.getMAdManager$media_release()) != null) {
            if (!mAdManager$media_release.B() && mAdManager$media_release.x()) {
                inMobiBanner.swapAdUnitsAndDisplayAd$media_release();
                F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
                if (mPubListener$media_release != null) {
                    mPubListener$media_release.b(inMobiBanner, adMetaInfo);
                }
                inMobiBanner.scheduleRefresh$media_release();
            } else if (mAdManager$media_release.B()) {
                Q0 j = mAdManager$media_release.j();
                if (j != null) {
                    j.b(2173);
                }
            } else {
                Q0 j2 = mAdManager$media_release.j();
                if (j2 != null) {
                    j2.b(2174);
                }
            }
        }
    }

    public void onAudioStatusChanged(@NotNull B1 b1) {
        C8255OooO0o0.OooOOO0(b1, "audioStatusInternal");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null) {
            inMobiBanner.setAudioStatusInternal$media_release(b1);
            AudioListener mAudioListener$media_release = inMobiBanner.getMAudioListener$media_release();
            if (mAudioListener$media_release != null) {
                B1.f4332b.getClass();
                int ordinal = b1.ordinal();
                mAudioListener$media_release.onAudioStatusChanged(inMobiBanner, ordinal != 1 ? ordinal != 2 ? AudioStatus.COMPLETED : AudioStatus.PAUSED : AudioStatus.PLAYING);
            }
        }
    }

    public void onImraidLog(@NotNull String str) {
        F1 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(str, "log");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            mPubListener$media_release.a((Object) inMobiBanner, str);
        }
    }

    public void onRequestPayloadCreated(@NotNull byte[] bArr) {
        F1 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(bArr, "request");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            ((G1) mPubListener$media_release).a.onRequestPayloadCreated(bArr);
        }
    }

    public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        F1 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "reason");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            ((G1) mPubListener$media_release).a.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
        }
    }

    public void onRewardsUnlocked(@NotNull Map<Object, ? extends Object> map) {
        F1 mPubListener$media_release;
        C8255OooO0o0.OooOOO0(map, "rewards");
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            ((G1) mPubListener$media_release).a.onRewardsUnlocked(inMobiBanner, map);
        }
    }

    public void onUserLeftApplication() {
        F1 mPubListener$media_release;
        InMobiBanner inMobiBanner = this.a.get();
        if (inMobiBanner != null && (mPubListener$media_release = inMobiBanner.getMPubListener$media_release()) != null) {
            ((G1) mPubListener$media_release).a.onUserLeftApplication(inMobiBanner);
        }
    }

    public final void a(@NotNull WeakReference<InMobiBanner> weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "<set-?>");
        this.a = weakReference;
    }
}
