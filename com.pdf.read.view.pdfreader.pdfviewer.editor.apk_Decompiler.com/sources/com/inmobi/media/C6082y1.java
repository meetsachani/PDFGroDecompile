package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.AudioStatus;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiAudio;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.listeners.AudioAdEventListener;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.ref.WeakReference;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.inmobi.media.y1  reason: case insensitive filesystem */
public abstract class C6082y1 extends PublisherCallbacks {
    @NotNull
    private WeakReference<InMobiAudio> a;

    public C6082y1(InMobiAudio inMobiAudio) {
        C8255OooO0o0.OooOOO0(inMobiAudio, MimeTypes.BASE_TYPE_AUDIO);
        this.a = new WeakReference<>(inMobiAudio);
    }

    @NotNull
    public final WeakReference<InMobiAudio> a() {
        return this.a;
    }

    public void onAdClicked(@NotNull Map<Object, ? extends Object> map) {
        AudioAdEventListener mPubListener$media_release;
        C8255OooO0o0.OooOOO0(map, "params");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onAdClicked(inMobiAudio, map);
        }
    }

    public void onAdDismissed() {
        AudioAdEventListener mPubListener$media_release;
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onAdDismissed(inMobiAudio);
        }
    }

    public void onAdDisplayFailed() {
        AudioAdEventListener mPubListener$media_release;
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onAdDisplayFailed(inMobiAudio);
        }
    }

    public void onAdDisplayed(@NotNull AdMetaInfo adMetaInfo) {
        AudioAdEventListener mPubListener$media_release;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onAdDisplayed(inMobiAudio);
        }
    }

    public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
        AudioAdEventListener mPubListener$media_release;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onAdFetchSuccessful(inMobiAudio, adMetaInfo);
        }
    }

    public void onAdImpression(@Nullable C5995rc rcVar) {
        InMobiAudio inMobiAudio = this.a.get();
        AudioAdEventListener mPubListener$media_release = inMobiAudio != null ? inMobiAudio.getMPubListener$media_release() : null;
        if (mPubListener$media_release != null) {
            mPubListener$media_release.onAdImpression(inMobiAudio);
            if (rcVar != null) {
                rcVar.d();
            }
        } else if (rcVar != null) {
            rcVar.c();
        }
    }

    public void onAdLoadFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        AudioAdEventListener mPubListener$media_release;
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onAdLoadFailed(inMobiAudio, inMobiAdRequestStatus);
        }
    }

    public void onAdLoadSucceeded(@NotNull AdMetaInfo adMetaInfo) {
        AudioAdEventListener mPubListener$media_release;
        C8255OooO0o0.OooOOO0(adMetaInfo, "info");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onAdLoadSucceeded(inMobiAudio, adMetaInfo);
        }
    }

    public void onAudioStatusChanged(@NotNull B1 b1) {
        AudioAdEventListener mPubListener$media_release;
        C8255OooO0o0.OooOOO0(b1, "audioStatusInternal");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            B1.f4332b.getClass();
            int ordinal = b1.ordinal();
            mPubListener$media_release.onAudioStatusChanged(inMobiAudio, ordinal != 1 ? ordinal != 2 ? AudioStatus.COMPLETED : AudioStatus.PAUSED : AudioStatus.PLAYING);
        }
    }

    public void onRequestPayloadCreated(@NotNull byte[] bArr) {
        AudioAdEventListener mPubListener$media_release;
        C8255OooO0o0.OooOOO0(bArr, "request");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onRequestPayloadCreated(bArr);
        }
    }

    public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        AudioAdEventListener mPubListener$media_release;
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "reason");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
        }
    }

    public void onRewardsUnlocked(@NotNull Map<Object, ? extends Object> map) {
        AudioAdEventListener mPubListener$media_release;
        C8255OooO0o0.OooOOO0(map, "rewards");
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onRewardsUnlocked(inMobiAudio, map);
        }
    }

    public void onUserLeftApplication() {
        AudioAdEventListener mPubListener$media_release;
        InMobiAudio inMobiAudio = this.a.get();
        if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
            mPubListener$media_release.onUserLeftApplication(inMobiAudio);
        }
    }

    public final void a(@NotNull WeakReference<InMobiAudio> weakReference) {
        C8255OooO0o0.OooOOO0(weakReference, "<set-?>");
        this.a = weakReference;
    }
}
