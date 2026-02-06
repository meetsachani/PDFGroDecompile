package oOOO0O0O.o0OOOoOo;

import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OyIbF7L6XB {
    private Map<String, String> autoMetadata;
    private Integer code;
    private OooO encodedPayload;
    private Long eventMillis;
    private byte[] experimentIdsClear;
    private byte[] experimentIdsEncrypted;
    private Integer productId;
    private String pseudonymousId;
    private String transportName;
    private Long uptimeMillis;

    public final void BsUTWEAMAI(Integer num) {
        this.code = num;
    }

    public final void DxDJysLV5r(HashMap hashMap) {
        this.autoMetadata = hashMap;
    }

    public final void HISPj7KHQ7(String str, String str2) {
        eyd3OXAZgV().put(str, str2);
    }

    public final void OooO00o(Integer num) {
        this.productId = num;
    }

    public final void OooO0O0(String str) {
        this.pseudonymousId = str;
    }

    public final void OooO0OO(String str) {
        if (str != null) {
            this.transportName = str;
            return;
        }
        throw new NullPointerException("Null transportName");
    }

    public final void OooO0Oo(long j) {
        this.uptimeMillis = Long.valueOf(j);
    }

    public final void OyIbF7L6XB(byte[] bArr) {
        this.experimentIdsEncrypted = bArr;
    }

    public final void R7N8DF4OVS(OooO oooO) {
        if (oooO != null) {
            this.encodedPayload = oooO;
            return;
        }
        throw new NullPointerException("Null encodedPayload");
    }

    public final void SJowARcXwM(byte[] bArr) {
        this.experimentIdsClear = bArr;
    }

    public final OooO00o Wja3o2vx62() {
        String str = this.transportName == null ? " transportName" : "";
        if (this.encodedPayload == null) {
            str = str.concat(" encodedPayload");
        }
        if (this.eventMillis == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " eventMillis");
        }
        if (this.uptimeMillis == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " uptimeMillis");
        }
        if (this.autoMetadata == null) {
            str = C2371HISPj7KHQ7.OyIbF7L6XB(str, " autoMetadata");
        }
        if (str.isEmpty()) {
            return new OooO00o(this.transportName, this.code, this.encodedPayload, this.eventMillis.longValue(), this.uptimeMillis.longValue(), this.autoMetadata, this.productId, this.pseudonymousId, this.experimentIdsClear, this.experimentIdsEncrypted);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public final void cWbN6pumKk(long j) {
        this.eventMillis = Long.valueOf(j);
    }

    public final Map eyd3OXAZgV() {
        Map<String, String> map = this.autoMetadata;
        if (map != null) {
            return map;
        }
        throw new IllegalStateException("Property \"autoMetadata\" has not been set");
    }
}
