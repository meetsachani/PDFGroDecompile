package oOOO0O0O.oO00oO0o;

import com.vungle.ads.VungleError;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oO0o.Wja3o2vx62  reason: case insensitive filesystem */
public class C7512Wja3o2vx62 {
    @NotNull
    public static final C7510HISPj7KHQ7 Companion = new C7510HISPj7KHQ7((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "AdEventListener";
    private boolean adRewarded;
    @Nullable
    private o0000O00 placement;
    @Nullable
    private final C7513eyd3OXAZgV playAdCallback;

    public C7512Wja3o2vx62(@Nullable C7513eyd3OXAZgV eyd3oxazgv, @Nullable o0000O00 o0000o00) {
        this.playAdCallback = eyd3oxazgv;
        this.placement = o0000o00;
    }

    public final void onError(@NotNull VungleError vungleError, @Nullable String str) {
        C8255OooO0o0.OooOOO0(vungleError, "error");
        C7513eyd3OXAZgV eyd3oxazgv = this.playAdCallback;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.onFailure(vungleError);
            C7754OooO0oo oooO0oo = OooO.Companion;
            oooO0oo.e(TAG, "AdEventListener#PlayAdCallback " + str, vungleError);
        }
    }

    public final void onNext(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        o0000O00 o0000o00;
        C7513eyd3OXAZgV eyd3oxazgv;
        C7513eyd3OXAZgV eyd3oxazgv2;
        C7513eyd3OXAZgV eyd3oxazgv3;
        C7513eyd3OXAZgV eyd3oxazgv4;
        C8255OooO0o0.OooOOO0(str, "s");
        C7754OooO0oo oooO0oo = OooO.Companion;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("s=", str, ", value=", str2, ", id=");
        OooO0oo.append(str3);
        oooO0oo.d(TAG, OooO0oo.toString());
        switch (str.hashCode()) {
            case -1912374177:
                if (str.equals(MRAIDPresenter.SUCCESSFUL_VIEW) && (o0000o00 = this.placement) != null && o0000o00.isRewardedVideo() && !this.adRewarded) {
                    this.adRewarded = true;
                    C7513eyd3OXAZgV eyd3oxazgv5 = this.playAdCallback;
                    if (eyd3oxazgv5 != null) {
                        eyd3oxazgv5.onAdRewarded(str3);
                        return;
                    }
                    return;
                }
                return;
            case -1627831289:
                if (str.equals("adViewed") && (eyd3oxazgv = this.playAdCallback) != null) {
                    eyd3oxazgv.onAdImpression(str3);
                    return;
                }
                return;
            case 100571:
                if (str.equals(TtmlNode.END) && (eyd3oxazgv2 = this.playAdCallback) != null) {
                    eyd3oxazgv2.onAdEnd(str3);
                    return;
                }
                return;
            case 3417674:
                if (str.equals(MRAIDPresenter.OPEN)) {
                    if (C8255OooO0o0.OooO0o(str2, "adClick")) {
                        C7513eyd3OXAZgV eyd3oxazgv6 = this.playAdCallback;
                        if (eyd3oxazgv6 != null) {
                            eyd3oxazgv6.onAdClick(str3);
                            return;
                        }
                        return;
                    } else if (C8255OooO0o0.OooO0o(str2, "adLeftApplication") && (eyd3oxazgv3 = this.playAdCallback) != null) {
                        eyd3oxazgv3.onAdLeftApplication(str3);
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            case 109757538:
                if (str.equals("start") && (eyd3oxazgv4 = this.playAdCallback) != null) {
                    eyd3oxazgv4.onAdStart(str3);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
