package oOOO0O0O.oO00oOo0;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.ui.AdActivity;
import com.vungle.ads.internal.ui.VungleActivity;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0o.C7512Wja3o2vx62;
import oOOO0O0O.oO00oO0o.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7538HISPj7KHQ7 {
    private C7538HISPj7KHQ7() {
    }

    /* access modifiers changed from: private */
    public final String getEventId(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                return extras.getString(AdActivity.REQUEST_KEY_EVENT_ID_EXTRA);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* access modifiers changed from: private */
    public final String getPlacement(Intent intent) {
        try {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                return extras.getString("request");
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ void getREQUEST_KEY_EVENT_ID_EXTRA$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getREQUEST_KEY_EXTRA$vungle_ads_release$annotations() {
    }

    @NotNull
    public final Intent createIntent(@Nullable Context context, @NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "placement");
        Intent intent = new Intent(context, VungleActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        Bundle bundle = new Bundle();
        bundle.putString("request", str);
        bundle.putString(AdActivity.REQUEST_KEY_EVENT_ID_EXTRA, str2);
        intent.putExtras(bundle);
        return intent;
    }

    @Nullable
    public final C7449OooOo0 getAdvertisement$vungle_ads_release() {
        return AdActivity.advertisement;
    }

    @Nullable
    public final BidPayload getBidPayload$vungle_ads_release() {
        return AdActivity.bidPayload;
    }

    @Nullable
    public final C7512Wja3o2vx62 getEventListener$vungle_ads_release() {
        return AdActivity.eventListener;
    }

    @Nullable
    public final OooO0OO getPresenterDelegate$vungle_ads_release() {
        return AdActivity.presenterDelegate;
    }

    public final void setAdvertisement$vungle_ads_release(@Nullable C7449OooOo0 oooOo0) {
        AdActivity.advertisement = oooOo0;
    }

    public final void setBidPayload$vungle_ads_release(@Nullable BidPayload bidPayload) {
        AdActivity.bidPayload = bidPayload;
    }

    public final void setEventListener$vungle_ads_release(@Nullable C7512Wja3o2vx62 wja3o2vx62) {
        AdActivity.eventListener = wja3o2vx62;
    }

    public final void setPresenterDelegate$vungle_ads_release(@Nullable OooO0OO oooO0OO) {
        AdActivity.presenterDelegate = oooO0OO;
    }

    public /* synthetic */ C7538HISPj7KHQ7(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
