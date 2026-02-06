package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.webkit.WebView;
import java.util.Objects;
import oOOO0O0O.o00o00o0.C2753HISPj7KHQ7;
import oOOO0O0O.o00o00o0.C2755OooO0O0;
import oOOO0O0O.o00o00o0.C2762eyd3OXAZgV;
import org.json.JSONException;
import org.json.JSONObject;

final class zzflv implements C2755OooO0O0 {
    final /* synthetic */ zzflw zza;

    public zzflv(zzflw zzflw) {
        Objects.requireNonNull(zzflw);
        this.zza = zzflw;
    }

    public final void onPostMessage(WebView webView, C2762eyd3OXAZgV eyd3oxazgv, Uri uri, boolean z, C2753HISPj7KHQ7 hISPj7KHQ7) {
        try {
            JSONObject jSONObject = new JSONObject(eyd3oxazgv.HISPj7KHQ7());
            String string = jSONObject.getString("method");
            String string2 = jSONObject.getJSONObject("data").getString("adSessionId");
            if (string.equals("startSession")) {
                zzflw.zze(this.zza, string2);
            } else if (!string.equals("finishSession")) {
                zzfli.zza.getClass();
            } else {
                zzflw.zzc(this.zza, string2);
            }
        } catch (JSONException e) {
            zzfnf.zza("Error parsing JS message in JavaScriptSessionService.", e);
        }
    }
}
