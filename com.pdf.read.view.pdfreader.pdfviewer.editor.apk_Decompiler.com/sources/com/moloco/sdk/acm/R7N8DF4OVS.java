package com.moloco.sdk.acm;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class R7N8DF4OVS {
    @NotNull
    private final String appId;
    @NotNull
    private final Map<String, String> clientOptions;
    @NotNull
    private final Context context;
    @NotNull
    private final String postAnalyticsUrl;
    private final long requestPeriodSeconds;

    public R7N8DF4OVS(String str, String str2, Context context2, long j, Map map) {
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        C8255OooO0o0.OooOOO0(str2, "postAnalyticsUrl");
        C8255OooO0o0.OooOOO0(context2, "context");
        this.appId = str;
        this.postAnalyticsUrl = str2;
        this.context = context2;
        this.requestPeriodSeconds = j;
        this.clientOptions = map;
    }

    public final long BsUTWEAMAI() {
        return this.requestPeriodSeconds;
    }

    public final String DxDJysLV5r() {
        return this.postAnalyticsUrl;
    }

    public final String HISPj7KHQ7() {
        return this.appId;
    }

    public final Map Wja3o2vx62() {
        return this.clientOptions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return C8255OooO0o0.OooO0o(this.appId, r7n8df4ovs.appId) && C8255OooO0o0.OooO0o(this.postAnalyticsUrl, r7n8df4ovs.postAnalyticsUrl) && C8255OooO0o0.OooO0o(this.context, r7n8df4ovs.context) && this.requestPeriodSeconds == r7n8df4ovs.requestPeriodSeconds && C8255OooO0o0.OooO0o(this.clientOptions, r7n8df4ovs.clientOptions);
    }

    public final Context eyd3OXAZgV() {
        return this.context;
    }

    public final int hashCode() {
        return this.clientOptions.hashCode() + C0810OooO0o.DxDJysLV5r((this.context.hashCode() + OooOOO0.HISPj7KHQ7(this.appId.hashCode() * 31, 31, this.postAnalyticsUrl)) * 31, 31, this.requestPeriodSeconds);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InitConfig(appId=");
        sb.append(this.appId);
        sb.append(", postAnalyticsUrl=");
        sb.append(this.postAnalyticsUrl);
        sb.append(", context=");
        sb.append(this.context);
        sb.append(", requestPeriodSeconds=");
        sb.append(this.requestPeriodSeconds);
        sb.append(", clientOptions=");
        return C3038OoooO.OooO0oO(sb, this.clientOptions, ')');
    }
}
