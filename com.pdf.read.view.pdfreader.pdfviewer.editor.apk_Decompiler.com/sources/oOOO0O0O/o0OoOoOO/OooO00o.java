package oOOO0O0O.o0OOOoOo;

import java.util.Arrays;
import java.util.Map;

public final class OooO00o extends OooOO0 {
    private final Map<String, String> autoMetadata;
    private final Integer code;
    private final OooO encodedPayload;
    private final long eventMillis;
    private final byte[] experimentIdsClear;
    private final byte[] experimentIdsEncrypted;
    private final Integer productId;
    private final String pseudonymousId;
    private final String transportName;
    private final long uptimeMillis;

    public OooO00o(String str, Integer num, OooO oooO, long j, long j2, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.transportName = str;
        this.code = num;
        this.encodedPayload = oooO;
        this.eventMillis = j;
        this.uptimeMillis = j2;
        this.autoMetadata = map;
        this.productId = num2;
        this.pseudonymousId = str2;
        this.experimentIdsClear = bArr;
        this.experimentIdsEncrypted = bArr2;
    }

    public final long BsUTWEAMAI() {
        return this.eventMillis;
    }

    public final OooO DxDJysLV5r() {
        return this.encodedPayload;
    }

    public final String OooO00o() {
        return this.pseudonymousId;
    }

    public final String OooO0O0() {
        return this.transportName;
    }

    public final long OooO0OO() {
        return this.uptimeMillis;
    }

    public final Integer OyIbF7L6XB() {
        return this.productId;
    }

    public final byte[] R7N8DF4OVS() {
        return this.experimentIdsClear;
    }

    public final Map Wja3o2vx62() {
        return this.autoMetadata;
    }

    public final byte[] cWbN6pumKk() {
        return this.experimentIdsEncrypted;
    }

    public final boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OooOO0)) {
            return false;
        }
        OooOO0 oooOO0 = (OooOO0) obj;
        if (this.transportName.equals(((OooO00o) oooOO0).transportName) && ((num = this.code) != null ? num.equals(((OooO00o) oooOO0).code) : ((OooO00o) oooOO0).code == null)) {
            OooO00o oooO00o = (OooO00o) oooOO0;
            if (this.encodedPayload.equals(oooO00o.encodedPayload) && this.eventMillis == oooO00o.eventMillis && this.uptimeMillis == oooO00o.uptimeMillis && this.autoMetadata.equals(oooO00o.autoMetadata) && ((num2 = this.productId) != null ? num2.equals(oooO00o.productId) : oooO00o.productId == null) && ((str = this.pseudonymousId) != null ? str.equals(oooO00o.pseudonymousId) : oooO00o.pseudonymousId == null)) {
                boolean z = oooOO0 instanceof OooO00o;
                if (Arrays.equals(this.experimentIdsClear, z ? ((OooO00o) oooOO0).experimentIdsClear : oooO00o.experimentIdsClear)) {
                    if (Arrays.equals(this.experimentIdsEncrypted, z ? ((OooO00o) oooOO0).experimentIdsEncrypted : oooO00o.experimentIdsEncrypted)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final Integer eyd3OXAZgV() {
        return this.code;
    }

    public final int hashCode() {
        int hashCode = (this.transportName.hashCode() ^ 1000003) * 1000003;
        Integer num = this.code;
        int i = 0;
        int hashCode2 = num == null ? 0 : num.hashCode();
        long j = this.eventMillis;
        long j2 = this.uptimeMillis;
        int hashCode3 = (((((((((hashCode ^ hashCode2) * 1000003) ^ this.encodedPayload.hashCode()) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.autoMetadata.hashCode()) * 1000003;
        Integer num2 = this.productId;
        int hashCode4 = (hashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.pseudonymousId;
        if (str != null) {
            i = str.hashCode();
        }
        return ((((hashCode4 ^ i) * 1000003) ^ Arrays.hashCode(this.experimentIdsClear)) * 1000003) ^ Arrays.hashCode(this.experimentIdsEncrypted);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.transportName + ", code=" + this.code + ", encodedPayload=" + this.encodedPayload + ", eventMillis=" + this.eventMillis + ", uptimeMillis=" + this.uptimeMillis + ", autoMetadata=" + this.autoMetadata + ", productId=" + this.productId + ", pseudonymousId=" + this.pseudonymousId + ", experimentIdsClear=" + Arrays.toString(this.experimentIdsClear) + ", experimentIdsEncrypted=" + Arrays.toString(this.experimentIdsEncrypted) + "}";
    }
}
