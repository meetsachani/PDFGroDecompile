package oOOO0O0O.oO0O00oO;

import com.ironsource.qt;
import java.util.Map;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.C7702OooO0oo;
import oOOO0O0O.oO0O0O.OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo0o0oO.C9927Wja3o2vx62;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import oOOO0O0O.ooOOoOo0.C9988HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class eyd3OXAZgV {
    @NotNull
    private final byte[] body;
    @NotNull
    private final C9927Wja3o2vx62 expires;
    @NotNull
    private final C9972eyd3OXAZgV response;
    @NotNull
    private final C7701OooO0oO responseHeaders;
    @NotNull
    private final Map<String, String> varyKeys;

    public eyd3OXAZgV(C9927Wja3o2vx62 wja3o2vx62, Map map, C9972eyd3OXAZgV eyd3oxazgv, byte[] bArr) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "expires");
        C8255OooO0o0.OooOOO0(map, "varyKeys");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, qt.n);
        C8255OooO0o0.OooOOO0(bArr, "body");
        this.expires = wja3o2vx62;
        this.varyKeys = map;
        this.response = eyd3oxazgv;
        this.body = bArr;
        OooO0o oooO0o = C7701OooO0oO.HISPj7KHQ7;
        C7702OooO0oo oooO0oo = new C7702OooO0oo();
        oooO0oo.BsUTWEAMAI(eyd3oxazgv.HISPj7KHQ7());
        this.responseHeaders = oooO0oo.OooO0o0();
    }

    public final Map BsUTWEAMAI() {
        return this.varyKeys;
    }

    public final C7701OooO0oO DxDJysLV5r() {
        return this.responseHeaders;
    }

    public final byte[] HISPj7KHQ7() {
        return this.body;
    }

    public final C9972eyd3OXAZgV R7N8DF4OVS() {
        return new C9988HISPj7KHQ7(this.response.o0OOO0o().DxDJysLV5r(), this.response.o0OOO0o().BsUTWEAMAI(), this.response, this.body).R7N8DF4OVS();
    }

    public final C9927Wja3o2vx62 Wja3o2vx62() {
        return this.expires;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof eyd3OXAZgV)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return C8255OooO0o0.OooO0o(this.varyKeys, ((eyd3OXAZgV) obj).varyKeys);
    }

    public final C9972eyd3OXAZgV eyd3OXAZgV() {
        return this.response;
    }

    public final int hashCode() {
        return this.varyKeys.hashCode();
    }
}
