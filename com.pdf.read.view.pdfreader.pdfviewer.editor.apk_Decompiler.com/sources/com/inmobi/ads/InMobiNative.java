package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.NativeAdEventListener;
import com.inmobi.ads.listeners.VideoEventListener;
import com.inmobi.media.C5765c5;
import com.inmobi.media.C5810f5;
import com.inmobi.media.C5825g5;
import com.inmobi.media.C5843h8;
import com.inmobi.media.C5995rc;
import com.inmobi.media.C6032u7;
import com.inmobi.media.C6046v7;
import com.inmobi.media.C6047v8;
import com.inmobi.media.C6058w5;
import com.inmobi.media.C7;
import com.inmobi.media.I6;
import com.inmobi.media.Kb;
import com.inmobi.media.Lb;
import com.inmobi.media.N3;
import com.inmobi.media.Y9;
import java.lang.ref.WeakReference;
import java.util.Map;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class InMobiNative {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final String j = "InMobiNative";
    public final C6047v8 a;

    /* renamed from: b  reason: collision with root package name */
    public final NativeCallbacks f4320b;
    public C6032u7 c;
    public VideoEventListener d;
    public WeakReference e;
    public boolean f;
    public final Y9 g;
    public WeakReference h;
    public LockScreenListener i;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }
    }

    public interface LockScreenListener {
        void onActionRequired(@Nullable InMobiNative inMobiNative);
    }

    public static final class NativeCallbacks extends C5843h8 {

        /* renamed from: b  reason: collision with root package name */
        private boolean f4321b = true;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public NativeCallbacks(@NotNull InMobiNative inMobiNative) {
            super(inMobiNative);
            C8255OooO0o0.OooOOO0(inMobiNative, "inMobiNative");
        }

        public byte getType() {
            return 0;
        }

        public void onAdClicked(@NotNull Map<Object, ? extends Object> map) {
            C8255OooO0o0.OooOOO0(map, "params");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            C6032u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                ((C6046v7) mPubListener).a.onAdClicked(inMobiNative);
            }
        }

        public void onAdDismissed() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            C6032u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                ((C6046v7) mPubListener).a.onAdFullScreenDismissed(inMobiNative);
            }
        }

        public void onAdDisplayed(@NotNull AdMetaInfo adMetaInfo) {
            C8255OooO0o0.OooOOO0(adMetaInfo, "info");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            C6032u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                ((C6046v7) mPubListener).a.onAdFullScreenDisplayed(inMobiNative);
            }
        }

        public void onAdFetchFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
            C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
            onAdLoadFailed(inMobiAdRequestStatus);
        }

        public void onAdFetchSuccessful(@NotNull AdMetaInfo adMetaInfo) {
            C8255OooO0o0.OooOOO0(adMetaInfo, "info");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            C6032u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                mPubListener.a((Object) inMobiNative, adMetaInfo);
            }
        }

        public void onAdImpressed() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            C6032u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                ((C6046v7) mPubListener).a.onAdImpressed(inMobiNative);
            }
        }

        public void onAdImpression(@Nullable C5995rc rcVar) {
            InMobiNative inMobiNative = getNativeRef().get();
            C6032u7 mPubListener = inMobiNative != null ? inMobiNative.getMPubListener() : null;
            if (mPubListener == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                if (rcVar != null) {
                    rcVar.c();
                    return;
                }
                return;
            }
            mPubListener.a(inMobiNative);
            if (rcVar != null) {
                rcVar.d();
            }
        }

        public void onAdLoadFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
            C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
            } else if (!this.f4321b) {
                this.f4321b = true;
                C6032u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    mPubListener.a((Object) inMobiNative, inMobiAdRequestStatus);
                }
            }
        }

        public void onAdLoadSucceeded(@NotNull AdMetaInfo adMetaInfo) {
            C8255OooO0o0.OooOOO0(adMetaInfo, "info");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
            } else if (!this.f4321b) {
                this.f4321b = true;
                C6032u7 mPubListener = inMobiNative.getMPubListener();
                if (mPubListener != null) {
                    mPubListener.b(inMobiNative, adMetaInfo);
                }
            }
        }

        public void onAdWillDisplay() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            LockScreenListener access$getMLockScreenListener$p = inMobiNative.i;
            if (access$getMLockScreenListener$p != null) {
                access$getMLockScreenListener$p.onActionRequired(inMobiNative);
            }
            C6032u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                ((C6046v7) mPubListener).a.onAdFullScreenWillDisplay(inMobiNative);
            }
        }

        public void onAudioStateChanged(boolean z) {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            VideoEventListener access$getMVideoEventListener$p = inMobiNative.d;
            if (access$getMVideoEventListener$p != null) {
                access$getMVideoEventListener$p.onAudioStateChanged(inMobiNative, z);
            }
        }

        public void onRequestPayloadCreated(@NotNull byte[] bArr) {
            C8255OooO0o0.OooOOO0(bArr, "request");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            C6032u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                ((C6046v7) mPubListener).a.onRequestPayloadCreated(bArr);
            }
        }

        public void onRequestPayloadCreationFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
            C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "reason");
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            C6032u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                ((C6046v7) mPubListener).a.onRequestPayloadCreationFailed(inMobiAdRequestStatus);
            }
        }

        public void onUserLeftApplication() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            LockScreenListener access$getMLockScreenListener$p = inMobiNative.i;
            if (access$getMLockScreenListener$p != null) {
                access$getMLockScreenListener$p.onActionRequired(inMobiNative);
            }
            C6032u7 mPubListener = inMobiNative.getMPubListener();
            if (mPubListener != null) {
                ((C6046v7) mPubListener).a.onUserWillLeaveApplication(inMobiNative);
            }
        }

        public void onVideoCompleted() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            VideoEventListener access$getMVideoEventListener$p = inMobiNative.d;
            if (access$getMVideoEventListener$p != null) {
                access$getMVideoEventListener$p.onVideoCompleted(inMobiNative);
            }
        }

        public void onVideoSkipped() {
            InMobiNative inMobiNative = getNativeRef().get();
            if (inMobiNative == null) {
                String access$getTAG$cp = InMobiNative.j;
                C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                I6.a((byte) 1, access$getTAG$cp, "Lost reference to InMobiNative! callback cannot be given");
                return;
            }
            VideoEventListener access$getMVideoEventListener$p = inMobiNative.d;
            if (access$getMVideoEventListener$p != null) {
                access$getMVideoEventListener$p.onVideoSkipped(inMobiNative);
            }
        }

        public final void resetHasGivenCallbackFlag() {
            this.f4321b = false;
        }
    }

    public InMobiNative(@NotNull Context context, long j2, @NotNull NativeAdEventListener nativeAdEventListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(nativeAdEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Y9 y9 = new Y9();
        this.g = y9;
        if (Kb.q()) {
            y9.a = j2;
            this.h = new WeakReference(context);
            this.c = new C6046v7(nativeAdEventListener);
            NativeCallbacks nativeCallbacks = new NativeCallbacks(this);
            this.f4320b = nativeCallbacks;
            this.a = new C6047v8(nativeCallbacks);
            return;
        }
        String str = j;
        C8255OooO0o0.OooOO0o(str, "TAG");
        throw new SdkNotInitializedException(str);
    }

    public final boolean a(boolean z) {
        if (!z && this.c == null) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Listener supplied is null, your call is ignored.");
            return false;
        } else if (this.h.get() != null) {
            return true;
        } else {
            String str2 = j;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            I6.a((byte) 1, str2, "Context supplied is null, your call is ignored.");
            return false;
        }
    }

    public final void destroy() {
        try {
            WeakReference weakReference = this.e;
            View view = weakReference == null ? null : (View) weakReference.get();
            if (view != null) {
                ((ViewGroup) view).removeAllViews();
            }
            this.a.x();
            this.c = null;
            this.d = null;
            this.f = false;
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Failed to destroy ad; SDK encountered an unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    @Nullable
    public final String getAdCtaText() {
        try {
            return this.a.y();
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not get the ctaText; SDK encountered unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        }
    }

    @Nullable
    public final String getAdDescription() {
        try {
            return this.a.z();
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not get the description; SDK encountered unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        }
    }

    @Nullable
    public final String getAdIconUrl() {
        try {
            return this.a.A();
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not get the iconUrl; SDK encountered unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        }
    }

    @Nullable
    public final String getAdLandingPageUrl() {
        try {
            return this.a.B();
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not get the adLandingPageUrl; SDK encountered unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        }
    }

    public final float getAdRating() {
        try {
            return this.a.C();
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            I6.a((byte) 1, "InMobi", "Could not get rating; SDK encountered an unexpected error");
            C8255OooO0o0.OooOO0o(j, "TAG");
            return 0.0f;
        }
    }

    @Nullable
    public final String getAdTitle() {
        try {
            return this.a.D();
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not get the ad title; SDK encountered unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        }
    }

    @Nullable
    public final JSONObject getCustomAdContent() {
        try {
            return this.a.E();
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not get the ad customJson ; SDK encountered unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        }
    }

    @Nullable
    public final C6032u7 getMPubListener() {
        return this.c;
    }

    @Nullable
    public final View getPrimaryViewOfWidth(@Nullable Context context, @Nullable View view, @Nullable ViewGroup viewGroup, int i2) {
        if (context == null) {
            try {
                String str = j;
                C8255OooO0o0.OooOO0o(str, "TAG");
                I6.a((byte) 1, str, "View can not be rendered using null context");
                return null;
            } catch (Exception e2) {
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
                I6.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
                C8255OooO0o0.OooOO0o(j, "TAG");
                return null;
            }
        } else {
            C7 c7 = this.a.j() == null ? null : (C7) this.a.j();
            if (c7 == null) {
                String str2 = j;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                I6.a((byte) 1, str2, "InMobiNative is not initialized. Ignoring InMobiNative.getPrimaryView()");
                return null;
            }
            this.h = new WeakReference(context);
            c7.a(context);
            C8255OooO0o0.OooOO0(viewGroup);
            WeakReference weakReference = new WeakReference(c7.a(view, viewGroup, i2));
            this.e = weakReference;
            View view2 = (View) weakReference.get();
            if (view2 == null) {
                C8255OooO0o0.OooOO0o(j, "TAG");
                return null;
            }
            this.f = true;
            return view2;
        }
    }

    @C8197BsUTWEAMAI
    public final void getSignals() {
        if (a(false)) {
            this.f4320b.resetHasGivenCallbackFlag();
            Context context = (Context) this.h.get();
            if (context != null) {
                this.a.a(this.g, context, false, "getToken");
            }
            this.a.a((PublisherCallbacks) this.f4320b);
        }
    }

    public final boolean isAppDownload() {
        try {
            return this.a.G();
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not get isAppDownload; SDK encountered unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return false;
        }
    }

    public final boolean isReady() {
        return this.a.F();
    }

    @Nullable
    public final Boolean isVideo() {
        try {
            return this.a.I();
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not get isVideo; SDK encountered unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
            return null;
        }
    }

    public final void load(@Nullable byte[] bArr) {
        if (a(false)) {
            if (Build.VERSION.SDK_INT >= 29) {
                N3.b((Context) this.h.get());
            }
            this.g.e = "AB";
            Context context = (Context) this.h.get();
            if (context != null) {
                this.a.a(this.g, context, true, "native");
            }
            this.f4320b.resetHasGivenCallbackFlag();
            this.a.a(bArr, (PublisherCallbacks) this.f4320b);
        }
    }

    public final void pause() {
        try {
            this.a.K();
        } catch (Exception unused) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not pause ad; SDK encountered an unexpected error");
        }
    }

    public final void reportAdClickAndOpenLandingPage() {
        try {
            this.a.L();
        } catch (Exception e2) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "reportAdClickAndOpenLandingPage failed; SDK encountered unexpected error");
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void resume() {
        try {
            this.a.M();
        } catch (Exception unused) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "Could not resume ad; SDK encountered an unexpected error");
        }
    }

    public final void setContentUrl(@Nullable String str) {
        this.g.f = str;
    }

    public final void setExtras(@Nullable Map<String, String> map) {
        if (map != null) {
            Lb.a(map.get("tp"));
            Lb.b(map.get("tp-v"));
        }
        this.g.c = map;
    }

    public final void setKeywords(@Nullable String str) {
        this.g.f4446b = str;
    }

    public final void setListener(@NotNull NativeAdEventListener nativeAdEventListener) {
        C8255OooO0o0.OooOOO0(nativeAdEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.c = new C6046v7(nativeAdEventListener);
    }

    public final void setMPubListener(@Nullable C6032u7 u7Var) {
        this.c = u7Var;
    }

    public final void setPrimaryViewReturned(boolean z) {
        this.f = z;
    }

    public final void setVideoEventListener(@NotNull VideoEventListener videoEventListener) {
        C8255OooO0o0.OooOOO0(videoEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.d = videoEventListener;
    }

    public final void showOnLockScreen(@NotNull LockScreenListener lockScreenListener) {
        C8255OooO0o0.OooOOO0(lockScreenListener, "lockScreenListener");
        if (this.h.get() == null) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "InMobiNative is not initialized. Provided context is null. Ignoring showOnLockScreen");
            return;
        }
        try {
            C6047v8 v8Var = this.a;
            Y9 y9 = this.g;
            Object obj = this.h.get();
            C8255OooO0o0.OooOO0(obj);
            v8Var.a(y9, (Context) obj);
            this.i = lockScreenListener;
        } catch (Exception unused) {
            String str2 = j;
            C8255OooO0o0.OooOO0o(str2, "TAG");
            I6.a((byte) 1, str2, "SDK encountered unexpected error in showOnLockScreen");
        }
    }

    public final void takeAction() {
        try {
            this.a.N();
        } catch (Exception unused) {
            String str = j;
            C8255OooO0o0.OooOO0o(str, "TAG");
            I6.a((byte) 1, str, "SDK encountered unexpected error in takeAction");
        }
    }

    public final void load() {
        try {
            if (a(true)) {
                this.f4320b.resetHasGivenCallbackFlag();
                if (this.f) {
                    C6047v8 v8Var = this.a;
                    v8Var.a(v8Var.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REPETITIVE_LOAD));
                    String str = j;
                    C8255OooO0o0.OooOO0o(str, "TAG");
                    I6.a((byte) 1, str, "You can call load() on an instance of InMobiNative only once if the ad request has been successful. Ignoring InMobiNative.load()");
                    return;
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    N3.b((Context) this.h.get());
                }
                this.g.e = "NonAB";
                Context context = (Context) this.h.get();
                if (context != null) {
                    this.a.a(this.g, context, true, "native");
                }
                this.a.J();
            }
        } catch (Exception e2) {
            this.a.a(2192);
            C6032u7 u7Var = this.c;
            if (u7Var != null) {
                u7Var.a((Object) this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            C5810f5 p = this.a.p();
            if (p != null) {
                String str2 = j;
                C8255OooO0o0.OooOO0o(str2, "TAG");
                ((C5825g5) p).a(str2, "Load failed with unexpected error: ", e2);
            }
        }
    }

    public final void load(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (a(true)) {
            this.h = new WeakReference(context);
            load();
        }
    }
}
