package com.inmobi.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.view.WindowInsets;
import android.widget.RelativeLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.AudioAdEventListener;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.media.C1;
import com.inmobi.media.C5810f5;
import com.inmobi.media.C5817fc;
import com.inmobi.media.C5825g5;
import com.inmobi.media.C6068x1;
import com.inmobi.media.C6082y1;
import com.inmobi.media.C6083y2;
import com.inmobi.media.D1;
import com.inmobi.media.E0;
import com.inmobi.media.E3;
import com.inmobi.media.Ea;
import com.inmobi.media.I2;
import com.inmobi.media.I6;
import com.inmobi.media.J2;
import com.inmobi.media.K2;
import com.inmobi.media.Kb;
import com.inmobi.media.Lb;
import com.inmobi.media.N3;
import com.inmobi.media.O3;
import com.inmobi.media.Q0;
import com.inmobi.media.V4;
import com.inmobi.media.W;
import com.inmobi.media.W4;
import com.inmobi.media.Y;
import com.inmobi.media.Y9;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OOo0o.C4299cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InMobiAudio extends RelativeLayout {
    public AudioAdEventListener a;

    /* renamed from: b  reason: collision with root package name */
    public C1 f4316b;
    public final WeakReference c;
    public final Y9 d;
    public long e;
    public int f;
    public int g;

    public static final class a extends C6082y1 {
        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(@NotNull InMobiAudio inMobiAudio) {
            super(inMobiAudio);
            C8255OooO0o0.OooOOO0(inMobiAudio, MimeTypes.BASE_TYPE_AUDIO);
        }

        public byte getType() {
            return 0;
        }

        public void onAdFetchFailed(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
            AudioAdEventListener mPubListener$media_release;
            C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
            InMobiAudio inMobiAudio = a().get();
            if (inMobiAudio != null && (mPubListener$media_release = inMobiAudio.getMPubListener$media_release()) != null) {
                mPubListener$media_release.onAdLoadFailed(inMobiAudio, inMobiAdRequestStatus);
            }
        }

        public void onAdFetchSuccessful(@NotNull AdMetaInfo adMetaInfo) {
            C8255OooO0o0.OooOOO0(adMetaInfo, "info");
            super.onAdFetchSuccessful(adMetaInfo);
            InMobiAudio inMobiAudio = a().get();
            if (inMobiAudio != null) {
                try {
                    C1 mAdManager$media_release = inMobiAudio.getMAdManager$media_release();
                    if (mAdManager$media_release != null) {
                        mAdManager$media_release.y();
                    }
                } catch (IllegalStateException e) {
                    I6.a((byte) 1, "InMobiAudio", e.getMessage());
                    AudioAdEventListener mPubListener$media_release = inMobiAudio.getMPubListener$media_release();
                    if (mPubListener$media_release != null) {
                        mPubListener$media_release.onAdLoadFailed(inMobiAudio, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                }
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0106  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public InMobiAudio(@org.jetbrains.annotations.NotNull android.content.Context r13, @org.jetbrains.annotations.NotNull android.util.AttributeSet r14) {
        /*
            r12 = this;
            java.lang.String r0 = "Placement id value supplied in XML layout is not valid. Please make sure placement id is in plid-0123456789 format."
            java.lang.String r1 = "Invalid Placement id: "
            java.lang.String r2 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r2)
            java.lang.String r2 = "attributeSet"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r2)
            r12.<init>(r13, r14)
            com.inmobi.ads.InMobiAudio$a r2 = new com.inmobi.ads.InMobiAudio$a
            r2.<init>(r12)
            com.inmobi.media.Y9 r3 = new com.inmobi.media.Y9
            r3.<init>()
            r12.d = r3
            boolean r3 = com.inmobi.media.Kb.q()
            java.lang.String r4 = "InMobiAudio"
            if (r3 == 0) goto L_0x0119
            boolean r3 = r13 instanceof android.app.Activity
            if (r3 == 0) goto L_0x0030
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r13)
            r12.c = r3
        L_0x0030:
            com.inmobi.media.C1 r13 = new com.inmobi.media.C1
            r13.<init>(r2)
            r12.f4316b = r13
            java.lang.String r13 = "http://schemas.android.com/apk/lib/com.inmobi.ads"
            java.lang.String r2 = "placementId"
            java.lang.String r13 = r14.getAttributeValue(r13, r2)
            if (r13 == 0) goto L_0x010c
            r2 = -9223372036854775808
            r14 = 1
            int r5 = r13.length()     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            int r5 = r5 - r14
            r6 = 0
            r7 = r6
            r8 = r7
        L_0x004c:
            r9 = 32
            if (r7 > r5) goto L_0x0071
            if (r8 != 0) goto L_0x0054
            r10 = r7
            goto L_0x0055
        L_0x0054:
            r10 = r5
        L_0x0055:
            char r10 = r13.charAt(r10)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            int r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r10, r9)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            if (r10 > 0) goto L_0x0061
            r10 = r14
            goto L_0x0062
        L_0x0061:
            r10 = r6
        L_0x0062:
            if (r8 != 0) goto L_0x006b
            if (r10 != 0) goto L_0x0068
            r8 = r14
            goto L_0x004c
        L_0x0068:
            int r7 = r7 + 1
            goto L_0x004c
        L_0x006b:
            if (r10 != 0) goto L_0x006e
            goto L_0x0071
        L_0x006e:
            int r5 = r5 + -1
            goto L_0x004c
        L_0x0071:
            int r5 = r5 + r14
            java.lang.CharSequence r5 = r13.subSequence(r7, r5)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            java.lang.String r5 = r5.toString()     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            r7.<init>(r5)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            r5 = 5
            java.lang.String r8 = r7.substring(r6, r5)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            java.lang.String r10 = "plid-"
            boolean r8 = r10.equalsIgnoreCase(r8)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            if (r8 == 0) goto L_0x00cf
            int r8 = r7.length()     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            java.lang.String r5 = r7.substring(r5, r8)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            int r7 = r5.length()     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            int r7 = r7 - r14
            r8 = r6
            r10 = r8
        L_0x009e:
            if (r8 > r7) goto L_0x00c1
            if (r10 != 0) goto L_0x00a4
            r11 = r8
            goto L_0x00a5
        L_0x00a4:
            r11 = r7
        L_0x00a5:
            char r11 = r5.charAt(r11)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            int r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo(r11, r9)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            if (r11 > 0) goto L_0x00b1
            r11 = r14
            goto L_0x00b2
        L_0x00b1:
            r11 = r6
        L_0x00b2:
            if (r10 != 0) goto L_0x00bb
            if (r11 != 0) goto L_0x00b8
            r10 = r14
            goto L_0x009e
        L_0x00b8:
            int r8 = r8 + 1
            goto L_0x009e
        L_0x00bb:
            if (r11 != 0) goto L_0x00be
            goto L_0x00c1
        L_0x00be:
            int r7 = r7 + -1
            goto L_0x009e
        L_0x00c1:
            int r7 = r7 + r14
            java.lang.CharSequence r5 = r5.subSequence(r8, r7)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            java.lang.String r5 = r5.toString()     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            long r13 = java.lang.Long.parseLong(r5)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            goto L_0x00fd
        L_0x00cf:
            com.inmobi.media.I6.a((byte) r14, (java.lang.String) r4, (java.lang.String) r0)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            r5.<init>()     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            r5.append(r1)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            r5.append(r13)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            java.lang.String r5 = r5.toString()     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            com.inmobi.media.I6.a((byte) r14, (java.lang.String) r4, (java.lang.String) r5)     // Catch:{ NumberFormatException -> 0x00f0, StringIndexOutOfBoundsException -> 0x00e5 }
            goto L_0x00fc
        L_0x00e5:
            com.inmobi.media.I6.a((byte) r14, (java.lang.String) r4, (java.lang.String) r0)
            java.lang.String r13 = r1.concat(r13)
            com.inmobi.media.I6.a((byte) r14, (java.lang.String) r4, (java.lang.String) r13)
            goto L_0x00fc
        L_0x00f0:
            java.lang.String r0 = "Placement id value supplied in XML layout is not valid. Audio creation failed."
            com.inmobi.media.I6.a((byte) r14, (java.lang.String) r4, (java.lang.String) r0)
            java.lang.String r13 = r1.concat(r13)
            com.inmobi.media.I6.a((byte) r14, (java.lang.String) r4, (java.lang.String) r13)
        L_0x00fc:
            r13 = r2
        L_0x00fd:
            int r0 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x0106
            com.inmobi.media.Y9 r0 = r12.d
            r0.a = r13
            goto L_0x010c
        L_0x0106:
            com.inmobi.ads.exceptions.InvalidPlacementIdException r13 = new com.inmobi.ads.exceptions.InvalidPlacementIdException
            r13.<init>()
            throw r13
        L_0x010c:
            android.content.Context r13 = r12.getContext()
            java.lang.String r14 = "getContext(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r13, r14)
            r12.a((android.content.Context) r13)
            return
        L_0x0119:
            com.inmobi.ads.exceptions.SdkNotInitializedException r13 = new com.inmobi.ads.exceptions.SdkNotInitializedException
            r13.<init>(r4)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.ads.InMobiAudio.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public static final void a(InMobiAudio inMobiAudio) {
        C1 c1;
        C8255OooO0o0.OooOOO0(inMobiAudio, "this$0");
        try {
            if (!inMobiAudio.b()) {
                I6.a((byte) 1, "InMobiAudio", "The height or width of the audio ad can not be determined");
                C1 c12 = inMobiAudio.f4316b;
                if (c12 != null) {
                    c12.a(108);
                }
                C1 c13 = inMobiAudio.f4316b;
                if (c13 != null) {
                    c13.a(c13.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                }
            } else if (inMobiAudio.a() && (c1 = inMobiAudio.f4316b) != null) {
                c1.b(inMobiAudio.getFrameSizeString());
            }
        } catch (Exception unused) {
            C1 c14 = inMobiAudio.f4316b;
            if (c14 != null) {
                c14.a(105);
            }
            I6.a((byte) 1, "InMobiAudio", "SDK encountered unexpected error while loading an ad");
        }
    }

    private final String getFrameSizeString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f);
        sb.append('x');
        sb.append(this.g);
        return sb.toString();
    }

    public final boolean b() {
        return this.f > 0 && this.g > 0;
    }

    public final boolean c() {
        if (!b()) {
            if (getLayoutParams() == null) {
                I6.a((byte) 1, "InMobiAudio", "The layout params of the audio ad view must be set before calling load or call setAudioSize(int widthInDp, int heightInDp) before load");
                return false;
            } else if (getLayoutParams().width == -2 || getLayoutParams().height == -2) {
                I6.a((byte) 1, "InMobiAudio", "The height or width of a Audio ad can't be WRAP_CONTENT or call setAudioSize(int widthInDp, int heightInDp) before load");
                return false;
            } else if (getLayoutParams() != null) {
                this.f = C6083y2.b(((float) getLayoutParams().width) / N3.b());
                this.g = C6083y2.b(((float) getLayoutParams().height) / N3.b());
            }
        }
        return true;
    }

    public final void d() {
        C1 c1;
        try {
            LinkedHashMap linkedHashMap = K2.a;
            Config a2 = I2.a(b.JSON_KEY_ADS, Kb.b(), (J2) null);
            C8255OooO0o0.OooOO0O(a2, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            if (!((AdConfig) a2).getAudio().isAudioEnabled()) {
                C1 c12 = this.f4316b;
                if (c12 != null) {
                    c12.a(107);
                }
                C1 c13 = this.f4316b;
                if (c13 != null) {
                    c13.a(c13.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.FEATURE_DISABLED));
                }
                I6.a((byte) 1, "InMobi", "");
                return;
            }
            this.d.e = "NonAB";
            Context context = getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            a(context);
            C1 c14 = this.f4316b;
            if (c14 != null) {
                C6068x1 x1Var = c14.q;
                if (x1Var != null ? x1Var.E0() : false) {
                    C1 c15 = this.f4316b;
                    if (c15 != null) {
                        C5810f5 p = c15.p();
                        if (p != null) {
                            String str = D1.a;
                            C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                            ((C5825g5) p).b(str, "submitAdLoadFailed " + c15);
                        }
                        C6068x1 x1Var2 = c15.r;
                        if (x1Var2 != null) {
                            x1Var2.b(15);
                        }
                    }
                    AudioAdEventListener audioAdEventListener = this.a;
                    if (audioAdEventListener != null) {
                        audioAdEventListener.onAdLoadFailed(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE));
                    }
                    I6.a((byte) 1, "InMobiAudio", "An ad is currently being viewed by the user. Please wait for the user to close the ad before requesting for another ad.");
                    return;
                }
            }
            if (!c()) {
                C1 c16 = this.f4316b;
                if (c16 != null) {
                    c16.a(108);
                }
                C1 c17 = this.f4316b;
                if (c17 != null) {
                    c17.a(c17.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID));
                    return;
                }
                return;
            }
            Config a3 = I2.a(b.JSON_KEY_ADS, Kb.b(), (J2) null);
            C8255OooO0o0.OooOO0O(a3, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig");
            if (((AdConfig) a3).getAudio().getMinDeviceVolume() > E3.a.a(Kb.d(), Kb.o())) {
                C1 c18 = this.f4316b;
                if (c18 != null) {
                    c18.a(106);
                }
                C1 c19 = this.f4316b;
                if (c19 != null) {
                    c19.a(c19.j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.DEVICE_AUDIO_LEVEL_LOW));
                }
            } else if (!b()) {
                C5817fc.a(new C4299cWbN6pumKk(this, 26), 200);
            } else if (a() && (c1 = this.f4316b) != null) {
                c1.b(getFrameSizeString());
            }
        } catch (Exception unused) {
            C1 c110 = this.f4316b;
            if (c110 != null) {
                c110.a(105);
            }
            I6.a((byte) 1, "InMobiAudio", "Unable to load ad; SDK encountered an unexpected error");
        }
    }

    public final void destroy() {
        removeAllViews();
        C1 c1 = this.f4316b;
        if (c1 != null) {
            C5810f5 p = c1.p();
            if (p != null) {
                String str = D1.a;
                C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                ((C5825g5) p).a(str, "clear " + c1);
            }
            C5810f5 p2 = c1.p();
            if (p2 != null) {
                String str2 = D1.a;
                C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
                ((C5825g5) p2).c(str2, "unregisterLifecycleCallbacks " + c1);
            }
            C6068x1 x1Var = c1.o;
            if (x1Var != null) {
                x1Var.J0();
            }
            C6068x1 x1Var2 = c1.p;
            if (x1Var2 != null) {
                x1Var2.J0();
            }
            C6068x1 x1Var3 = c1.o;
            if (x1Var3 != null) {
                x1Var3.g();
            }
            c1.o = null;
            C6068x1 x1Var4 = c1.p;
            if (x1Var4 != null) {
                x1Var4.g();
            }
            c1.p = null;
            c1.q = null;
            c1.r = null;
            c1.a((Boolean) null);
        }
        this.a = null;
    }

    public final void disableHardwareAcceleration() {
        this.d.d = true;
    }

    @Nullable
    public final C1 getMAdManager$media_release() {
        return this.f4316b;
    }

    @Nullable
    public final AudioAdEventListener getMPubListener$media_release() {
        return this.a;
    }

    public final void load() {
        C1 c1 = this.f4316b;
        if (c1 != null) {
            c1.w();
        }
        d();
    }

    public void onAttachedToWindow() {
        try {
            super.onAttachedToWindow();
            C1 c1 = this.f4316b;
            if (c1 != null) {
                c1.x();
            }
            if (getLayoutParams() != null) {
                this.f = C6083y2.b(((float) getLayoutParams().width) / N3.b());
                this.g = C6083y2.b(((float) getLayoutParams().height) / N3.b());
            }
            if (!b()) {
                setupViewSizeObserver();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                O3 o3 = N3.a;
                Context context = getContext();
                WindowInsets rootWindowInsets = getRootWindowInsets();
                C8255OooO0o0.OooOO0o(rootWindowInsets, "getRootWindowInsets(...)");
                N3.a(rootWindowInsets, context);
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobiAudio", "InMobiAudio#onAttachedToWindow() handler threw unexpected error");
        }
    }

    public void onDetachedFromWindow() {
        try {
            super.onDetachedFromWindow();
            C1 c1 = this.f4316b;
            if (c1 != null) {
                C5810f5 p = c1.p();
                if (p != null) {
                    String str = D1.a;
                    C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                    ((C5825g5) p).c(str, "unregisterLifecycleCallbacks " + c1);
                }
                C6068x1 x1Var = c1.o;
                if (x1Var != null) {
                    x1Var.J0();
                }
                C6068x1 x1Var2 = c1.p;
                if (x1Var2 != null) {
                    x1Var2.J0();
                }
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobiAudio", "InMobiAudio.onDetachedFromWindow() handler threw unexpected error");
        }
    }

    public final void pause() {
        C1 c1;
        try {
            if (this.c == null && (c1 = this.f4316b) != null) {
                C5810f5 p = c1.p();
                if (p != null) {
                    String str = D1.a;
                    C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                    ((C5825g5) p).a(str, "pause " + c1);
                }
                C6068x1 x1Var = c1.q;
                if (x1Var != null) {
                    x1Var.F0();
                }
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobi", "Could not pause ad; SDK encountered an unexpected error");
        }
    }

    public final void resume() {
        C1 c1;
        try {
            if (this.c == null && (c1 = this.f4316b) != null) {
                C5810f5 p = c1.p();
                if (p != null) {
                    String str = D1.a;
                    C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                    ((C5825g5) p).a(str, "resume " + c1);
                }
                C6068x1 x1Var = c1.q;
                if (x1Var != null) {
                    x1Var.G0();
                }
            }
        } catch (Exception unused) {
            I6.a((byte) 1, "InMobi", "Could not resume ad; SDK encountered an unexpected error");
        }
    }

    public final void setAudioSize(int i, int i2) {
        this.f = i;
        this.g = i2;
    }

    public final void setContentUrl(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "contentUrl");
        this.d.f = str;
    }

    public final void setExtras(@Nullable Map<String, String> map) {
        if (map != null) {
            String str = map.get("tp");
            if (str != null) {
                Lb.a(str);
            }
            String str2 = map.get("tp-v");
            if (str2 != null) {
                Lb.b(str2);
            }
        }
        this.d.c = map;
    }

    public final void setKeywords(@Nullable String str) {
        this.d.f4446b = str;
    }

    public final void setListener(@NotNull AudioAdEventListener audioAdEventListener) {
        C8255OooO0o0.OooOOO0(audioAdEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a = audioAdEventListener;
    }

    public final void setMAdManager$media_release(@Nullable C1 c1) {
        this.f4316b = c1;
    }

    public final void setMPubListener$media_release(@Nullable AudioAdEventListener audioAdEventListener) {
        this.a = audioAdEventListener;
    }

    public final void setupViewSizeObserver() {
        getViewTreeObserver().addOnGlobalLayoutListener(new W4(this));
    }

    public final void show() {
        C1 c1 = this.f4316b;
        if (c1 != null) {
            C5810f5 p = c1.p();
            if (p != null) {
                String str = D1.a;
                C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                ((C5825g5) p).a(str, "submitAdShowCalled " + c1);
            }
            C6068x1 x1Var = c1.r;
            if (x1Var != null) {
                x1Var.w0();
            }
        }
        C1 c12 = this.f4316b;
        if (c12 != null) {
            c12.a(this);
        }
    }

    public final boolean a() {
        C1 c1;
        long j = this.e;
        if (!(j == 0 || (c1 = this.f4316b) == null)) {
            C5810f5 p = c1.p();
            if (p != null) {
                String str = D1.a;
                C8255OooO0o0.OooOO0o(str, "access$getTAG$p(...)");
                ((C5825g5) p).c(str, "checkForRefreshRate " + c1);
            }
            if (c1.r == null) {
                return false;
            }
            LinkedHashMap linkedHashMap = K2.a;
            Y y = null;
            int minRefreshInterval = ((AdConfig) V4.a(b.JSON_KEY_ADS, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", (J2) null)).getAudio().getMinRefreshInterval();
            if (SystemClock.elapsedRealtime() - j < ((long) (minRefreshInterval * 1000))) {
                c1.a(2175);
                C6068x1 x1Var = c1.r;
                InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.EARLY_REFRESH_REQUEST);
                c1.b((Q0) x1Var, inMobiAdRequestStatus.setCustomMessage("Ad cannot be refreshed before " + minRefreshInterval + " seconds"));
                String str2 = D1.a;
                C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
                StringBuilder sb = new StringBuilder("Ad cannot be refreshed before ");
                sb.append(minRefreshInterval);
                sb.append(" seconds (AdPlacement Id = ");
                C6068x1 x1Var2 = c1.r;
                sb.append(x1Var2 != null ? x1Var2.I() : null);
                sb.append(')');
                I6.a((byte) 1, str2, sb.toString());
                C5810f5 p2 = c1.p();
                if (p2 == null) {
                    return false;
                }
                StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(minRefreshInterval, "Ad cannot be refreshed before ", " seconds (AdPlacement Id = ");
                C6068x1 x1Var3 = c1.r;
                if (x1Var3 != null) {
                    y = x1Var3.I();
                }
                OooOO0.append(y);
                OooOO0.append(')');
                ((C5825g5) p2).b(str2, OooOO0.toString());
                return false;
            }
        }
        this.e = SystemClock.elapsedRealtime();
        return true;
    }

    public final void a(Context context) {
        String str;
        C1 c1 = this.f4316b;
        if (c1 != null) {
            Y9 y9 = this.d;
            String frameSizeString = getFrameSizeString();
            C8255OooO0o0.OooOOO0(context, "context");
            C8255OooO0o0.OooOOO0(y9, "pubSettings");
            C8255OooO0o0.OooOOO0(frameSizeString, d9.h.O);
            String str2 = D1.a;
            C8255OooO0o0.OooOO0o(str2, "access$getTAG$p(...)");
            W w = new W(MimeTypes.BASE_TYPE_AUDIO);
            if (context instanceof Activity) {
                str = "activity";
            } else {
                str = "others";
            }
            Y a2 = w.d(str).a(y9.a).c(y9.f4446b).a((Map<String, String>) y9.c).a(frameSizeString).a(y9.d).e(y9.e).b(y9.f).a();
            C6068x1 x1Var = c1.o;
            if (x1Var == null || c1.p == null) {
                c1.o = new C6068x1(context, a2, c1);
                c1.p = new C6068x1(context, a2, c1);
                c1.r = c1.o;
            } else {
                x1Var.a(context, a2, (E0) c1);
                C6068x1 x1Var2 = c1.p;
                if (x1Var2 != null) {
                    x1Var2.a(context, a2, (E0) c1);
                }
            }
            String str3 = y9.e;
            if (str3 != null) {
                C5810f5 p = c1.p();
                if (p != null) {
                    ((C5825g5) p).a();
                }
                c1.a((C5810f5) Ea.a(MimeTypes.BASE_TYPE_AUDIO, str3, false));
                C5810f5 p2 = c1.p();
                if (p2 != null) {
                    ((C5825g5) p2).a(str2, "adding audioAdUnit1 to reference tracker");
                }
                C6068x1 x1Var3 = c1.o;
                C8255OooO0o0.OooOO0(x1Var3);
                Ea.a(x1Var3, c1.p());
                C5810f5 p3 = c1.p();
                if (p3 != null) {
                    ((C5825g5) p3).a(str2, "adding audioAdUnit2 to reference tracker");
                }
                C6068x1 x1Var4 = c1.p;
                C8255OooO0o0.OooOO0(x1Var4);
                Ea.a(x1Var4, c1.p());
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InMobiAudio(@NotNull Context context, long j) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        a aVar = new a(this);
        Y9 y9 = new Y9();
        this.d = y9;
        if (Kb.q()) {
            if (context instanceof Activity) {
                this.c = new WeakReference(context);
            }
            this.f4316b = new C1(aVar);
            y9.a = j;
            a(context);
            return;
        }
        throw new SdkNotInitializedException("InMobiAudio");
    }
}
