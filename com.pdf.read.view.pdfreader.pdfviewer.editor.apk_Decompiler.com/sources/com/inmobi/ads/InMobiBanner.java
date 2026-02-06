package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.banner.AudioListener;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.BannerAdEventListener;
import com.inmobi.media.B1;
import com.inmobi.media.C5735a5;
import com.inmobi.media.C5810f5;
import com.inmobi.media.C5817fc;
import com.inmobi.media.C5825g5;
import com.inmobi.media.C6083y2;
import com.inmobi.media.F1;
import com.inmobi.media.G1;
import com.inmobi.media.I6;
import com.inmobi.media.Kb;
import com.inmobi.media.Lb;
import com.inmobi.media.M1;
import com.inmobi.media.N1;
import com.inmobi.media.N3;
import com.inmobi.media.O3;
import com.inmobi.media.P1;
import com.inmobi.media.Y4;
import com.inmobi.media.Y9;
import com.inmobi.media.Z4;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.enums.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InMobiBanner extends RelativeLayout {
    @NotNull
    public static final Y4 Companion = new Y4();
    public F1 a;

    /* renamed from: b  reason: collision with root package name */
    public AudioListener f4317b;
    public B1 c;
    public P1 d;
    public final a e;
    public int f;
    public boolean g;
    public final N1 h;
    public int i;
    public int j;
    public AnimationType k;
    public long l;
    public WeakReference m;
    public final Y9 n;
    public final e o;

    public enum AnimationType {
        ANIMATION_OFF,
        ROTATE_HORIZONTAL_AXIS,
        ANIMATION_ALPHA,
        ROTATE_VERTICAL_AXIS;

        static {
            AnimationType[] $values;
            $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        }

        @NotNull
        public static C8242HISPj7KHQ7 getEntries() {
            return $ENTRIES;
        }
    }

    public static final class a extends M1 {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull InMobiBanner inMobiBanner) {
            super(inMobiBanner);
            C8255OooO0o0.OooOOO0(inMobiBanner, "banner");
        }

        public byte getType() {
            return 0;
        }

        public void onAdFetchFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
            C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
            InMobiBanner inMobiBanner = a().get();
            if (inMobiBanner != null) {
                F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
                if (mPubListener$media_release != null) {
                    mPubListener$media_release.a((Object) inMobiBanner, inMobiAdRequestStatus);
                }
                inMobiBanner.scheduleRefresh$media_release();
            }
        }

        public void onAdFetchSuccessful(@NotNull AdMetaInfo adMetaInfo) {
            C8255OooO0o0.OooOOO0(adMetaInfo, "info");
            super.onAdFetchSuccessful(adMetaInfo);
            InMobiBanner inMobiBanner = a().get();
            if (inMobiBanner != null) {
                try {
                    P1 mAdManager$media_release = inMobiBanner.getMAdManager$media_release();
                    if (mAdManager$media_release != null) {
                        mAdManager$media_release.G();
                    }
                } catch (IllegalStateException e) {
                    String access$getTAG$cp = InMobiBanner.access$getTAG$cp();
                    C8255OooO0o0.OooOO0o(access$getTAG$cp, "access$getTAG$cp(...)");
                    I6.a((byte) 1, access$getTAG$cp, e.getMessage());
                    F1 mPubListener$media_release = inMobiBanner.getMPubListener$media_release();
                    if (mPubListener$media_release != null) {
                        mPubListener$media_release.a((Object) inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                }
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0131  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0136  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public InMobiBanner(@org.jetbrains.annotations.NotNull android.content.Context r13, @org.jetbrains.annotations.NotNull android.util.AttributeSet r14) {
        /*
            r12 = this;
            java.lang.String r0 = "Invalid Placement id: "
            java.lang.String r1 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r1)
            java.lang.String r1 = "attributeSet"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r1)
            r12.<init>(r13, r14)
            com.inmobi.media.B1 r1 = com.inmobi.media.B1.d
            r12.c = r1
            com.inmobi.ads.InMobiBanner$a r1 = new com.inmobi.ads.InMobiBanner$a
            r1.<init>(r12)
            r12.e = r1
            r1 = 1
            r12.g = r1
            com.inmobi.ads.InMobiBanner$AnimationType r2 = com.inmobi.ads.InMobiBanner.AnimationType.ROTATE_HORIZONTAL_AXIS
            r12.k = r2
            com.inmobi.media.Y9 r2 = new com.inmobi.media.Y9
            r2.<init>()
            r12.n = r2
            com.inmobi.ads.e r2 = new com.inmobi.ads.e
            r2.<init>(r12)
            r12.o = r2
            boolean r2 = com.inmobi.media.Kb.q()
            java.lang.String r3 = "InMobiBanner"
            if (r2 == 0) goto L_0x01a3
            boolean r2 = r13 instanceof android.app.Activity
            if (r2 == 0) goto L_0x0042
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r13)
            r12.m = r2
        L_0x0042:
            com.inmobi.media.P1 r13 = new com.inmobi.media.P1
            r13.<init>()
            r12.d = r13
            java.lang.String r13 = "placementId"
            java.lang.String r2 = "http://schemas.android.com/apk/lib/com.inmobi.ads"
            java.lang.String r13 = r14.getAttributeValue(r2, r13)
            java.lang.String r4 = "refreshInterval"
            java.lang.String r14 = r14.getAttributeValue(r2, r4)
            r2 = 32
            r4 = 0
            if (r13 == 0) goto L_0x013c
            r5 = -9223372036854775808
            int r7 = r13.length()     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            int r7 = r7 - r1
            r8 = r4
            r9 = r8
        L_0x0065:
            if (r8 > r7) goto L_0x0088
            if (r9 != 0) goto L_0x006b
            r10 = r8
            goto L_0x006c
        L_0x006b:
            r10 = r7
        L_0x006c:
            char r10 = r13.charAt(r10)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            int r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r10, r2)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            if (r10 > 0) goto L_0x0078
            r10 = r1
            goto L_0x0079
        L_0x0078:
            r10 = r4
        L_0x0079:
            if (r9 != 0) goto L_0x0082
            if (r10 != 0) goto L_0x007f
            r9 = r1
            goto L_0x0065
        L_0x007f:
            int r8 = r8 + 1
            goto L_0x0065
        L_0x0082:
            if (r10 != 0) goto L_0x0085
            goto L_0x0088
        L_0x0085:
            int r7 = r7 + -1
            goto L_0x0065
        L_0x0088:
            int r7 = r7 + r1
            java.lang.CharSequence r7 = r13.subSequence(r8, r7)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            java.lang.String r7 = r7.toString()     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            r8.<init>(r7)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            r7 = 5
            java.lang.String r9 = r8.substring(r4, r7)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            java.lang.String r10 = "plid-"
            boolean r9 = r10.equalsIgnoreCase(r9)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            if (r9 == 0) goto L_0x00e6
            int r9 = r8.length()     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            java.lang.String r7 = r8.substring(r7, r9)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            int r8 = r7.length()     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            int r8 = r8 - r1
            r9 = r4
            r10 = r9
        L_0x00b5:
            if (r9 > r8) goto L_0x00d8
            if (r10 != 0) goto L_0x00bb
            r11 = r9
            goto L_0x00bc
        L_0x00bb:
            r11 = r8
        L_0x00bc:
            char r11 = r7.charAt(r11)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            int r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r11, r2)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            if (r11 > 0) goto L_0x00c8
            r11 = r1
            goto L_0x00c9
        L_0x00c8:
            r11 = r4
        L_0x00c9:
            if (r10 != 0) goto L_0x00d2
            if (r11 != 0) goto L_0x00cf
            r10 = r1
            goto L_0x00b5
        L_0x00cf:
            int r9 = r9 + 1
            goto L_0x00b5
        L_0x00d2:
            if (r11 != 0) goto L_0x00d5
            goto L_0x00d8
        L_0x00d5:
            int r8 = r8 + -1
            goto L_0x00b5
        L_0x00d8:
            int r8 = r8 + r1
            java.lang.CharSequence r7 = r7.subSequence(r9, r8)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            java.lang.String r7 = r7.toString()     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            long r7 = java.lang.Long.parseLong(r7)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            goto L_0x012d
        L_0x00e6:
            com.inmobi.media.P1 r7 = r12.d     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            if (r7 == 0) goto L_0x012c
            com.inmobi.media.f5 r7 = r7.p()     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            if (r7 == 0) goto L_0x012c
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            r8.<init>()     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            r8.append(r0)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            r8.append(r13)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            java.lang.String r8 = r8.toString()     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            r7.b(r3, r8)     // Catch:{ NumberFormatException -> 0x0119, StringIndexOutOfBoundsException -> 0x0105 }
            goto L_0x012c
        L_0x0105:
            com.inmobi.media.P1 r7 = r12.d
            if (r7 == 0) goto L_0x012c
            com.inmobi.media.f5 r7 = r7.p()
            if (r7 == 0) goto L_0x012c
            java.lang.String r13 = r0.concat(r13)
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7
            r7.b(r3, r13)
            goto L_0x012c
        L_0x0119:
            com.inmobi.media.P1 r7 = r12.d
            if (r7 == 0) goto L_0x012c
            com.inmobi.media.f5 r7 = r7.p()
            if (r7 == 0) goto L_0x012c
            java.lang.String r13 = r0.concat(r13)
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7
            r7.b(r3, r13)
        L_0x012c:
            r7 = r5
        L_0x012d:
            int r13 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r13 == 0) goto L_0x0136
            com.inmobi.media.Y9 r13 = r12.n
            r13.a = r7
            goto L_0x013c
        L_0x0136:
            com.inmobi.ads.exceptions.InvalidPlacementIdException r13 = new com.inmobi.ads.exceptions.InvalidPlacementIdException
            r13.<init>()
            throw r13
        L_0x013c:
            android.content.Context r13 = r12.getContext()
            java.lang.String r0 = "getContext(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r0)
            java.lang.String r0 = "banner"
            r12.a((android.content.Context) r13, (java.lang.String) r0)
            com.inmobi.media.P1 r13 = r12.d
            if (r13 == 0) goto L_0x0153
            int r13 = r13.A()
            goto L_0x0154
        L_0x0153:
            r13 = r4
        L_0x0154:
            r12.f = r13
            com.inmobi.media.N1 r13 = new com.inmobi.media.N1
            r13.<init>(r12)
            r12.h = r13
            if (r14 == 0) goto L_0x01a2
            int r13 = r14.length()     // Catch:{ NumberFormatException -> 0x019d }
            int r13 = r13 - r1
            r0 = r4
            r5 = r0
        L_0x0166:
            if (r0 > r13) goto L_0x0189
            if (r5 != 0) goto L_0x016c
            r6 = r0
            goto L_0x016d
        L_0x016c:
            r6 = r13
        L_0x016d:
            char r6 = r14.charAt(r6)     // Catch:{ NumberFormatException -> 0x019d }
            int r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r6, r2)     // Catch:{ NumberFormatException -> 0x019d }
            if (r6 > 0) goto L_0x0179
            r6 = r1
            goto L_0x017a
        L_0x0179:
            r6 = r4
        L_0x017a:
            if (r5 != 0) goto L_0x0183
            if (r6 != 0) goto L_0x0180
            r5 = r1
            goto L_0x0166
        L_0x0180:
            int r0 = r0 + 1
            goto L_0x0166
        L_0x0183:
            if (r6 != 0) goto L_0x0186
            goto L_0x0189
        L_0x0186:
            int r13 = r13 + -1
            goto L_0x0166
        L_0x0189:
            int r13 = r13 + r1
            java.lang.CharSequence r13 = r14.subSequence(r0, r13)     // Catch:{ NumberFormatException -> 0x019d }
            java.lang.String r13 = r13.toString()     // Catch:{ NumberFormatException -> 0x019d }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r13)     // Catch:{ NumberFormatException -> 0x019d }
            int r13 = java.lang.Integer.parseInt(r13)     // Catch:{ NumberFormatException -> 0x019d }
            r12.setRefreshInterval(r13)     // Catch:{ NumberFormatException -> 0x019d }
            goto L_0x01a2
        L_0x019d:
            java.lang.String r13 = "Refresh interval value supplied in XML layout is not valid. Falling back to default value."
            com.inmobi.media.I6.a((byte) r1, (java.lang.String) r3, (java.lang.String) r13)
        L_0x01a2:
            return
        L_0x01a3:
            com.inmobi.ads.exceptions.SdkNotInitializedException r13 = new com.inmobi.ads.exceptions.SdkNotInitializedException
            r13.<init>(r3)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.InMobiBanner.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static final boolean access$checkForRefreshRate(InMobiBanner inMobiBanner) {
        P1 p1;
        long j2 = inMobiBanner.l;
        if (j2 != 0 && (p1 = inMobiBanner.d) != null && !p1.a(j2)) {
            return false;
        }
        inMobiBanner.l = SystemClock.elapsedRealtime();
        return true;
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiBanner";
    }

    /* access modifiers changed from: private */
    public final String getFrameSizeString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.i);
        sb.append('x');
        sb.append(this.j);
        return sb.toString();
    }

    @C8197BsUTWEAMAI
    public static /* synthetic */ void getPreloadManager$annotations() {
    }

    public final boolean a(boolean z) {
        C5810f5 p;
        C5810f5 p2;
        P1 p1 = this.d;
        if (!(p1 == null || (p2 = p1.p()) == null)) {
            ((C5825g5) p2).c("InMobiBanner", "checkStateAndLogError");
        }
        if (!z || this.a != null) {
            return true;
        }
        P1 p12 = this.d;
        if (!(p12 == null || (p = p12.p()) == null)) {
            ((C5825g5) p).b("InMobiBanner", "Listener supplied is null, Ignoring your call.");
        }
        return false;
    }

    public final boolean b() {
        return this.i > 0 && this.j > 0;
    }

    public final void destroy() {
        a();
        removeAllViews();
        P1 p1 = this.d;
        if (p1 != null) {
            p1.z();
        }
        this.a = null;
    }

    public final void disableHardwareAcceleration() {
        this.n.d = true;
    }

    @NotNull
    public final B1 getAudioStatusInternal$media_release() {
        return this.c;
    }

    @Nullable
    public final P1 getMAdManager$media_release() {
        return this.d;
    }

    @Nullable
    public final AudioListener getMAudioListener$media_release() {
        return this.f4317b;
    }

    @Nullable
    public final F1 getMPubListener$media_release() {
        return this.a;
    }

    @NotNull
    public final Y9 getMPubSettings$media_release() {
        return this.n;
    }

    public final long getPlacementId() {
        return this.n.a;
    }

    @NotNull
    public final PreloadManager getPreloadManager() {
        return this.o;
    }

    @C8197BsUTWEAMAI
    public final void getSignals() {
        C5810f5 p;
        if (!a(true)) {
            return;
        }
        if (a("getSignals()")) {
            P1 p1 = this.d;
            if (p1 == null || !p1.D()) {
                Context context = getContext();
                C8255OooO0o0.OooOO0o(context, "getContext(...)");
                a(context, "getToken");
            }
            P1 p12 = this.d;
            if (!(p12 == null || (p = p12.p()) == null)) {
                ((C5825g5) p).a("InMobiBanner", "getSignals");
            }
            setEnableAutoRefresh(false);
            P1 p13 = this.d;
            if (p13 != null) {
                p13.a((PublisherCallbacks) this.e);
                return;
            }
            return;
        }
        this.e.onRequestPayloadCreationFailed(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
    }

    public final boolean isAudioAd() {
        P1 p1 = this.d;
        if (p1 != null) {
            return p1.C();
        }
        return false;
    }

    public final void load(@Nullable byte[] bArr) {
        P1 p1;
        P1 p12;
        if (a(false)) {
            this.n.e = "AB";
            if (getLayoutParams() != null) {
                this.i = C6083y2.b(((float) getLayoutParams().width) / N3.b());
                this.j = C6083y2.b(((float) getLayoutParams().height) / N3.b());
            }
            P1 p13 = this.d;
            if (p13 == null || !p13.D() || ((p1 = this.d) != null && p1.D() && (p12 = this.d) != null && p12.q() == 0)) {
                Context context = getContext();
                C8255OooO0o0.OooOO0o(context, "getContext(...)");
                a(context, "banner");
            }
            P1 p14 = this.d;
            if (p14 != null) {
                p14.w();
            }
            a("load(byte[])", (Function0) new d(this, bArr));
        }
    }

    public void onAttachedToWindow() {
        C5810f5 p;
        try {
            super.onAttachedToWindow();
            P1 p1 = this.d;
            if (p1 != null) {
                p1.F();
            }
            if (getLayoutParams() != null) {
                this.i = C6083y2.b(((float) getLayoutParams().width) / N3.b());
                this.j = C6083y2.b(((float) getLayoutParams().height) / N3.b());
            }
            if (!b()) {
                setupBannerSizeObserver();
            }
            scheduleRefresh$media_release();
            if (Build.VERSION.SDK_INT >= 29) {
                O3 o3 = N3.a;
                Context context = getContext();
                WindowInsets rootWindowInsets = getRootWindowInsets();
                C8255OooO0o0.OooOO0o(rootWindowInsets, "getRootWindowInsets(...)");
                N3.a(rootWindowInsets, context);
            }
        } catch (Exception e2) {
            P1 p12 = this.d;
            if (p12 != null && (p = p12.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "InMobiBanner#onAttachedToWindow() handler threw unexpected error: ", e2);
            }
        }
    }

    public void onDetachedFromWindow() {
        C5810f5 p;
        try {
            super.onDetachedFromWindow();
            a();
            P1 p1 = this.d;
            if (p1 != null) {
                p1.L();
            }
        } catch (Exception e2) {
            P1 p12 = this.d;
            if (p12 != null && (p = p12.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "InMobiBanner.onDetachedFromWindow() handler threw unexpected error: ", e2);
            }
        }
    }

    public void onVisibilityChanged(@NotNull View view, int i2) {
        C5810f5 p;
        C8255OooO0o0.OooOOO0(view, "changedView");
        try {
            super.onVisibilityChanged(view, i2);
            if (i2 == 0) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e2) {
            P1 p1 = this.d;
            if (p1 != null && (p = p1.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "InMobiBanner$1.onVisibilityChanged() handler threw unexpected error: ", e2);
            }
        }
    }

    public void onWindowFocusChanged(boolean z) {
        C5810f5 p;
        try {
            super.onWindowFocusChanged(z);
            if (z) {
                scheduleRefresh$media_release();
            } else {
                a();
            }
        } catch (Exception e2) {
            P1 p1 = this.d;
            if (p1 != null && (p = p1.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "InMobiBanner$1.onWindowFocusChanged() handler threw unexpected error: ", e2);
            }
        }
    }

    public final void pause() {
        C5810f5 p;
        P1 p1;
        try {
            if (this.m == null && (p1 = this.d) != null) {
                p1.E();
            }
        } catch (Exception e2) {
            P1 p12 = this.d;
            if (p12 != null && (p = p12.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "SDK encountered unexpected error in pausing ad; ", e2);
            }
        }
    }

    public final void refreshBanner$media_release() {
        a(this.e, "NonAB", true);
    }

    public final void resume() {
        C5810f5 p;
        P1 p1;
        try {
            if (this.m == null && (p1 = this.d) != null) {
                p1.H();
            }
        } catch (Exception e2) {
            P1 p12 = this.d;
            if (p12 != null && (p = p12.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "SDK encountered unexpected error in resuming ad; ", e2);
            }
        }
    }

    public final void scheduleRefresh$media_release() {
        N1 n1;
        if (isShown() && hasWindowFocus()) {
            N1 n12 = this.h;
            if (n12 != null) {
                n12.removeMessages(1);
            }
            P1 p1 = this.d;
            if (p1 != null && p1.y() && this.g && (n1 = this.h) != null) {
                n1.sendEmptyMessageDelayed(1, (long) (this.f * 1000));
            }
        }
    }

    public final void setAnimationType(@NotNull AnimationType animationType) {
        C8255OooO0o0.OooOOO0(animationType, "animationType");
        this.k = animationType;
    }

    public final void setAudioListener(@NotNull AudioListener audioListener) {
        C8255OooO0o0.OooOOO0(audioListener, "audioListener");
        this.f4317b = audioListener;
        B1 b1 = this.c;
        if (b1 != B1.d) {
            B1.f4332b.getClass();
            C8255OooO0o0.OooOOO0(b1, "item");
            int ordinal = b1.ordinal();
            audioListener.onAudioStatusChanged(this, ordinal != 1 ? ordinal != 2 ? AudioStatus.COMPLETED : AudioStatus.PAUSED : AudioStatus.PLAYING);
        }
    }

    public final void setAudioStatusInternal$media_release(@NotNull B1 b1) {
        C8255OooO0o0.OooOOO0(b1, "<set-?>");
        this.c = b1;
    }

    public final void setBannerSize(int i2, int i3) {
        this.i = i2;
        this.j = i3;
    }

    public final void setContentUrl(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "contentUrl");
        this.n.f = str;
    }

    public final void setEnableAutoRefresh(boolean z) {
        C5810f5 p;
        try {
            if (this.g != z) {
                this.g = z;
                if (z) {
                    scheduleRefresh$media_release();
                } else {
                    a();
                }
            }
        } catch (Exception e2) {
            P1 p1 = this.d;
            if (p1 != null && (p = p1.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "Setting up auto-refresh failed with unexpected error: ", e2);
            }
        }
    }

    public final void setExtras(@Nullable Map<String, String> map) {
        if (map != null) {
            Lb.a(map.get("tp"));
            Lb.b(map.get("tp-v"));
        }
        this.n.c = map;
    }

    public final void setKeywords(@Nullable String str) {
        this.n.f4446b = str;
    }

    public final void setListener(@NotNull BannerAdEventListener bannerAdEventListener) {
        C8255OooO0o0.OooOOO0(bannerAdEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = new G1(bannerAdEventListener);
    }

    public final void setMAdManager$media_release(@Nullable P1 p1) {
        this.d = p1;
    }

    public final void setMAudioListener$media_release(@Nullable AudioListener audioListener) {
        this.f4317b = audioListener;
    }

    public final void setMPubListener$media_release(@Nullable F1 f1) {
        this.a = f1;
    }

    public final void setRefreshInterval(int i2) {
        C5810f5 p;
        try {
            this.n.e = "NonAB";
            Context context = getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            a(context, "banner");
            P1 p1 = this.d;
            this.f = p1 != null ? p1.a(i2, this.f) : 0;
        } catch (Exception e2) {
            P1 p12 = this.d;
            if (p12 != null && (p = p12.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "Setting refresh interval failed with unexpected error: ", e2);
            }
        }
    }

    public final void setWatermarkData(@NotNull WatermarkData watermarkData) {
        C8255OooO0o0.OooOOO0(watermarkData, "watermarkData");
        P1 p1 = this.d;
        if (p1 != null) {
            p1.a(watermarkData);
        }
    }

    public final void setupBannerSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new C5735a5(this));
    }

    public final void swapAdUnitsAndDisplayAd$media_release() {
        C5810f5 p;
        P1 p1 = this.d;
        if (p1 != null) {
            p1.K();
        }
        try {
            Animation a2 = b.a(this.k, (float) getWidth(), (float) getHeight());
            P1 p12 = this.d;
            if (p12 != null) {
                p12.a((RelativeLayout) this);
            }
            if (a2 != null) {
                startAnimation(a2);
            }
        } catch (Exception e2) {
            P1 p13 = this.d;
            if (p13 != null && (p = p13.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "Unexpected error while displaying Banner Ad : ", e2);
            }
        }
    }

    public final void a(PublisherCallbacks publisherCallbacks, String str, boolean z) {
        C5810f5 p;
        C5810f5 p2;
        C5810f5 p3;
        C5810f5 p4;
        try {
            this.n.e = str;
            P1 p1 = this.d;
            if (p1 != null) {
                if (p1.B()) {
                    P1 p12 = this.d;
                    if (p12 != null) {
                        p12.w();
                    }
                    P1 p13 = this.d;
                    if (!(p13 == null || (p4 = p13.p()) == null)) {
                        ((C5825g5) p4).a("InMobiBanner", "load called - placementType - " + str + ' ' + this);
                    }
                    P1 p14 = this.d;
                    if (!(p14 == null || (p3 = p14.p()) == null)) {
                        ((C5825g5) p3).b("InMobiBanner", "load already in progress");
                    }
                    P1 p15 = this.d;
                    if (p15 != null) {
                        p15.b(2169);
                    }
                    F1 f1 = this.a;
                    if (f1 != null) {
                        f1.a((Object) this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                    }
                    P1 p16 = this.d;
                    if (p16 != null) {
                        C5810f5 p5 = p16.p();
                        if (p5 != null) {
                            ((C5825g5) p5).b("InMobiBanner", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                        }
                    }
                    I6.a((byte) 1, "InMobi", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                    return;
                }
            }
            Context context = getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            a(context, "banner");
            P1 p17 = this.d;
            if (p17 != null) {
                p17.w();
            }
            P1 p18 = this.d;
            if (!(p18 == null || (p2 = p18.p()) == null)) {
                ((C5825g5) p2).a("InMobiBanner", "load called - placementType - " + str + ' ' + this);
            }
            a("load", (Function0) new Z4(this, publisherCallbacks, z));
        } catch (Exception e2) {
            P1 p19 = this.d;
            if (p19 != null) {
                p19.a(2172);
            }
            F1 f12 = this.a;
            if (f12 != null) {
                f12.a((Object) this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            P1 p110 = this.d;
            if (p110 != null && (p = p110.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "Load failed with unexpected error: ", e2);
            }
        }
    }

    public final void load() {
        if (a(false)) {
            a(this.e, "NonAB", false);
        }
    }

    public final void load(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (a(false)) {
            this.m = context instanceof Activity ? new WeakReference(context) : null;
            a(this.e, "NonAB", false);
        }
    }

    public final void a(String str, Function0 function0) {
        C5810f5 p;
        C5810f5 p2;
        P1 p1 = this.d;
        if (!(p1 == null || (p2 = p1.p()) == null)) {
            ((C5825g5) p2).c("InMobiBanner", "validateSizeAndLoad");
        }
        if (!a(str)) {
            P1 p12 = this.d;
            if (!(p12 == null || (p = p12.p()) == null)) {
                ((C5825g5) p).b("InMobiBanner", "invalid banner size. fail.");
            }
            P1 p13 = this.d;
            if (p13 != null) {
                p13.a(2170);
            }
            F1 f1 = this.a;
            if (f1 != null) {
                f1.a((Object) this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
            }
        } else if (!b()) {
            C5817fc.a(new C4504eyd3OXAZgV(17, this, function0), 200);
        } else {
            function0.invoke();
        }
    }

    public static final void a(InMobiBanner inMobiBanner, Function0 function0) {
        C5810f5 p;
        C5810f5 p2;
        C8255OooO0o0.OooOOO0(inMobiBanner, "this$0");
        C8255OooO0o0.OooOOO0(function0, "$onSuccess");
        try {
            if (inMobiBanner.b()) {
                function0.invoke();
                return;
            }
            P1 p1 = inMobiBanner.d;
            if (!(p1 == null || (p2 = p1.p()) == null)) {
                ((C5825g5) p2).b("InMobiBanner", "The height or width of the banner can not be determined");
            }
            P1 p12 = inMobiBanner.d;
            if (p12 != null) {
                p12.a(2171);
            }
            F1 f1 = inMobiBanner.a;
            if (f1 != null) {
                f1.a((Object) inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.CONFIGURATION_ERROR));
            }
        } catch (Exception e2) {
            P1 p13 = inMobiBanner.d;
            if (p13 != null) {
                p13.a(2172);
            }
            F1 f12 = inMobiBanner.a;
            if (f12 != null) {
                f12.a((Object) inMobiBanner, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
            P1 p14 = inMobiBanner.d;
            if (p14 != null && (p = p14.p()) != null) {
                ((C5825g5) p).a("InMobiBanner", "InMobiBanner$4.run() threw unexpected error: ", e2);
            }
        }
    }

    public final boolean a(String str) {
        C5810f5 p;
        C5810f5 p2;
        if (b()) {
            return true;
        }
        if (getLayoutParams() == null) {
            P1 p1 = this.d;
            if (!(p1 == null || (p2 = p1.p()) == null)) {
                ((C5825g5) p2).b("InMobiBanner", OooOOO0.OooO0O0("The layout params of the banner must be set before calling ", str, " or call setBannerSize(int widthInDp, int heightInDp) before ", str));
            }
            return false;
        } else if (getLayoutParams().width == -2 || getLayoutParams().height == -2) {
            P1 p12 = this.d;
            if (!(p12 == null || (p = p12.p()) == null)) {
                ((C5825g5) p).b("InMobiBanner", "The height or width of a Banner ad can't be WRAP_CONTENT or call setBannerSize(int widthInDp, int heightInDp) before ".concat(str));
            }
            return false;
        } else if (getLayoutParams() == null) {
            return true;
        } else {
            this.i = C6083y2.b(((float) getLayoutParams().width) / N3.b());
            this.j = C6083y2.b(((float) getLayoutParams().height) / N3.b());
            return true;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InMobiBanner(@NotNull Context context, long j2) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        this.c = B1.d;
        this.e = new a(this);
        this.g = true;
        this.k = AnimationType.ROTATE_HORIZONTAL_AXIS;
        Y9 y9 = new Y9();
        this.n = y9;
        this.o = new e(this);
        if (Kb.q()) {
            if (context instanceof Activity) {
                this.m = new WeakReference(context);
            }
            this.d = new P1();
            y9.a = j2;
            a(context, "banner");
            P1 p1 = this.d;
            this.f = p1 != null ? p1.A() : 0;
            this.h = new N1(this);
            return;
        }
        throw new SdkNotInitializedException("InMobiBanner");
    }

    public final void a(Context context, String str) {
        int i2;
        P1 p1 = this.d;
        if (p1 != null) {
            p1.a(context, this.n, getFrameSizeString(), str);
        }
        P1 p12 = this.d;
        if (p12 != null) {
            int i3 = this.f;
            i2 = p12.a(i3, i3);
        } else {
            i2 = 0;
        }
        this.f = i2;
    }

    public final void a() {
        N1 n1 = this.h;
        if (n1 != null) {
            n1.removeMessages(1);
        }
    }
}
