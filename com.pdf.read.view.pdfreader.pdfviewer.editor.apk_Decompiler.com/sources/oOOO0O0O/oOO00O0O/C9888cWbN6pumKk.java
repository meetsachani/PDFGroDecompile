package oOOO0O0O.oOo00o0o;

import android.content.Context;
import com.vungle.ads.AdRetryActiveError;
import com.vungle.ads.NetworkTimeoutError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.load.AdRequest;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.network.VungleApiClient;
import java.net.SocketTimeoutException;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0O.C7506Wja3o2vx62;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0OoooO.C8038HISPj7KHQ7;
import oOOO0O0O.oO0OoooO.C8042OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oOo00o0o.cWbN6pumKk  reason: case insensitive filesystem */
public final class C9888cWbN6pumKk extends BaseAdLoader {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C9888cWbN6pumKk(@NotNull Context context, @NotNull VungleApiClient vungleApiClient, @NotNull C7768HISPj7KHQ7 hISPj7KHQ7, @NotNull C7506Wja3o2vx62 wja3o2vx62, @NotNull C7406OooO0o0 oooO0o0, @NotNull OooOO0O oooOO0O, @NotNull AdRequest adRequest) {
        super(context, vungleApiClient, hISPj7KHQ7, wja3o2vx62, oooO0o0, oooOO0O, adRequest);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(vungleApiClient, "vungleApiClient");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "sdkExecutors");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "omInjector");
        C8255OooO0o0.OooOOO0(oooO0o0, "downloader");
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        C8255OooO0o0.OooOOO0(adRequest, "adRequest");
    }

    private final void fetchAdMetadata(C7848OoooOOO ooooOOO, o0000O00 o0000o00) {
        if (getVungleApiClient().checkIsRetryAfterActive(o0000o00.getReferenceId())) {
            onAdLoadFailed(new AdRetryActiveError().setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            return;
        }
        C8038HISPj7KHQ7 requestAd = getVungleApiClient().requestAd(o0000o00.getReferenceId(), ooooOOO);
        if (requestAd == null) {
            onAdLoadFailed(new NetworkUnreachable("adsCall is null").setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            return;
        }
        ((C8042OooO0Oo) requestAd).enqueue(new C9886R7N8DF4OVS(this, o0000o00));
    }

    /* access modifiers changed from: private */
    public final VungleError retrofitToVungleError(Throwable th) {
        if (th instanceof SocketTimeoutException) {
            return new NetworkTimeoutError();
        }
        StringBuilder sb = new StringBuilder("ads request fail: ");
        sb.append(th != null ? th.getMessage() : null);
        return new NetworkUnreachable(sb.toString());
    }

    public void onAdLoadReady() {
    }

    public void requestAd() {
        fetchAdMetadata(getAdRequest().getRequestAdSize(), getAdRequest().getPlacement());
    }
}
