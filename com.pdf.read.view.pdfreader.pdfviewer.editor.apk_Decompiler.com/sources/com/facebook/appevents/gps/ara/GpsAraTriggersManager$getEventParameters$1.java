package com.facebook.appevents.gps.ara;

import com.ironsource.dc;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.net.URLEncoder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

final class GpsAraTriggersManager$getEventParameters$1 extends Lambda implements Function1<String, String> {
    final /* synthetic */ JSONObject $params;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GpsAraTriggersManager$getEventParameters$1(JSONObject jSONObject) {
        super(1);
        this.$params = jSONObject;
    }

    @Nullable
    public final String invoke(String str) {
        Object opt = this.$params.opt(str);
        if (opt == null) {
            return null;
        }
        try {
            String encode = URLEncoder.encode(str, C.UTF8_NAME);
            String encode2 = URLEncoder.encode(opt.toString(), C.UTF8_NAME);
            return encode + dc.T + encode2;
        } catch (Exception unused) {
            return null;
        }
    }
}
