package oOOO0O0O.oO0O00oo;

import com.facebook.internal.ServerProtocol;
import io.ktor.http.SJowARcXwM;
import java.util.Map;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.OooOOO;
import oOOO0O0O.oO0O0O.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0O00oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7697Wja3o2vx62 {
    @NotNull
    private final byte[] body;
    @NotNull
    private final C9927Wja3o2vx62 expires;
    @NotNull
    private final C7701OooO0oO headers;
    @NotNull
    private final C9927Wja3o2vx62 requestTime;
    @NotNull
    private final C9927Wja3o2vx62 responseTime;
    @NotNull
    private final OooOOOO statusCode;
    @NotNull
    private final SJowARcXwM url;
    @NotNull
    private final Map<String, String> varyKeys;
    @NotNull
    private final OooOOO version;

    public C7697Wja3o2vx62(SJowARcXwM sJowARcXwM, OooOOOO oooOOOO, C9927Wja3o2vx62 wja3o2vx62, C9927Wja3o2vx62 wja3o2vx622, OooOOO oooOOO, C9927Wja3o2vx62 wja3o2vx623, C7701OooO0oO oooO0oO, Map map, byte[] bArr) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "url");
        C8255OooO0o0.OooOOO0(oooOOOO, "statusCode");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "requestTime");
        C8255OooO0o0.OooOOO0(wja3o2vx622, "responseTime");
        C8255OooO0o0.OooOOO0(oooOOO, ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
        C8255OooO0o0.OooOOO0(wja3o2vx623, "expires");
        C8255OooO0o0.OooOOO0(oooO0oO, "headers");
        C8255OooO0o0.OooOOO0(map, "varyKeys");
        C8255OooO0o0.OooOOO0(bArr, "body");
        this.url = sJowARcXwM;
        this.statusCode = oooOOOO;
        this.requestTime = wja3o2vx62;
        this.responseTime = wja3o2vx622;
        this.version = oooOOO;
        this.expires = wja3o2vx623;
        this.headers = oooO0oO;
        this.varyKeys = map;
        this.body = bArr;
    }

    public final C9927Wja3o2vx62 BsUTWEAMAI() {
        return this.requestTime;
    }

    public final C7701OooO0oO DxDJysLV5r() {
        return this.headers;
    }

    public final C7697Wja3o2vx62 HISPj7KHQ7(Map map, C9927Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(map, "varyKeys");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "expires");
        return new C7697Wja3o2vx62(this.url, this.statusCode, this.requestTime, this.responseTime, this.version, wja3o2vx62, this.headers, map, this.body);
    }

    public final OooOOO OyIbF7L6XB() {
        return this.version;
    }

    public final C9927Wja3o2vx62 R7N8DF4OVS() {
        return this.responseTime;
    }

    public final Map SJowARcXwM() {
        return this.varyKeys;
    }

    public final byte[] Wja3o2vx62() {
        return this.body;
    }

    public final OooOOOO cWbN6pumKk() {
        return this.statusCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7697Wja3o2vx62)) {
            return false;
        }
        C7697Wja3o2vx62 wja3o2vx62 = (C7697Wja3o2vx62) obj;
        return C8255OooO0o0.OooO0o(this.url, wja3o2vx62.url) && C8255OooO0o0.OooO0o(this.varyKeys, wja3o2vx62.varyKeys);
    }

    public final C9927Wja3o2vx62 eyd3OXAZgV() {
        return this.expires;
    }

    public final int hashCode() {
        return this.varyKeys.hashCode() + (this.url.hashCode() * 31);
    }
}
