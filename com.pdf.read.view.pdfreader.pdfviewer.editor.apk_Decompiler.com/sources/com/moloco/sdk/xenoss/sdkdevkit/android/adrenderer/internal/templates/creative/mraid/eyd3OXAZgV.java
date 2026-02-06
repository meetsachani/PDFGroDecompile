package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid;

import android.content.Context;
import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OooO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.t;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class eyd3OXAZgV {
    public final Context HISPj7KHQ7;
    public final HISPj7KHQ7 Wja3o2vx62;

    public eyd3OXAZgV(Context context, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "mraidCommunicationHub");
        this.HISPj7KHQ7 = context;
        this.Wja3o2vx62 = hISPj7KHQ7;
    }

    @JavascriptInterface
    public final void close() {
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.Wja3o2vx62;
        if (wja3o2vx62.cWbN6pumKk == t.Expanded) {
            wja3o2vx62.cWbN6pumKk = t.Default;
        }
    }

    @JavascriptInterface
    public final void expand(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
    }

    @JavascriptInterface
    public final void open(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "jsonParams");
        String string = new JSONObject(str).getString("url");
        C8255OooO0o0.OooOO0o(string, "url");
        Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.Wja3o2vx62;
        DxDJysLV5r dxDJysLV5r = wja3o2vx62.BsUTWEAMAI;
        JSONObject jSONObject = new JSONObject();
        if (C8337OooOOo0.o0ooOOo(string, "itms-apps://", false)) {
            string = C8337OooOOo0.o00oO0o(string, "itms-apps://", "https://", false);
        }
        jSONObject.put(NotificationCompat.CATEGORY_EVENT, "clickthrough");
        jSONObject.put("contentType", CampaignEx.JSON_KEY_MRAID);
        jSONObject.put("url", string);
        try {
            wja3o2vx62.eyd3OXAZgV.a(jSONObject);
            dxDJysLV5r.getClass();
            String quote = JSONObject.quote(MRAIDPresenter.OPEN);
            dxDJysLV5r.DxDJysLV5r("mraidbridge.nativeCallComplete(" + quote + ')');
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "TAG", "Ad clicked: ".concat(string), false, 4, (Object) null);
        } catch (Exception unused) {
            dxDJysLV5r.getClass();
            dxDJysLV5r.DxDJysLV5r("mraidbridge.notifyErrorEvent(" + JSONObject.quote(MRAIDPresenter.OPEN) + ", " + JSONObject.quote("Can't open links when mraid container is not visible to the user") + ')');
        }
    }

    @JavascriptInterface
    public final void resize(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
    }

    @JavascriptInterface
    public final void setOrientationProperties(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "jsonParams");
        try {
            JSONObject jSONObject = new JSONObject(str);
            boolean optBoolean = jSONObject.optBoolean("allowOrientationChange", true);
            String optString = jSONObject.optString("forceOrientation", "none");
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.debug$default(molocoLogger, "MraidJsEventReceiver", "Orientation Set from JSON: " + optBoolean + ", " + optString, false, 4, (Object) null);
            p.a.getClass();
            p HISPj7KHQ72 = OooO.HISPj7KHQ7(optString);
            if (HISPj7KHQ72 != null) {
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.Wja3o2vx62;
                wja3o2vx62.getClass();
                HISPj7KHQ7.SJowARcXwM(wja3o2vx62.DxDJysLV5r, (C9869SJowARcXwM) null, (CoroutineStart) null, new b$a(wja3o2vx62, optBoolean, HISPj7KHQ72, (C9872eyd3OXAZgV<? super b$a>) null), 3);
            }
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidJsEventReceiver", "Error parsing orientation properties JSON", e, false, 8, (Object) null);
        }
    }
}
