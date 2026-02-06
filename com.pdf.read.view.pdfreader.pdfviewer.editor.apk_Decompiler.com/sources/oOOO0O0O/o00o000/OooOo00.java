package oOOO0O0O.o00O000;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.UUID;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooOo00 {
    private static final String FIELD_FORCED_SESSION_TRACK_TYPES = Integer.toString(6, 36);
    private static final String FIELD_FORCE_DEFAULT_LICENSE_URI = Integer.toString(5, 36);
    private static final String FIELD_KEY_SET_ID = Integer.toString(7, 36);
    private static final String FIELD_LICENSE_REQUEST_HEADERS = Integer.toString(2, 36);
    private static final String FIELD_LICENSE_URI = Integer.toString(1, 36);
    private static final String FIELD_MULTI_SESSION = Integer.toString(3, 36);
    private static final String FIELD_SCHEME = Integer.toString(0, 36);
    public final boolean BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final UUID HISPj7KHQ7;
    public final boolean R7N8DF4OVS;
    public final Uri Wja3o2vx62;
    public final ImmutableList cWbN6pumKk;
    public final ImmutableMap eyd3OXAZgV;
    /* access modifiers changed from: private */
    public final byte[] keySetId;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1919OooOo0o.OooOOo(4);
    }

    public OooOo00(C1874OooOOoo oooOOoo) {
        C8253OooO0Oo.OooOOO0(!oooOOoo.forceDefaultLicenseUri || oooOOoo.licenseUri != null);
        UUID R7N8DF4OVS2 = oooOOoo.scheme;
        R7N8DF4OVS2.getClass();
        this.HISPj7KHQ7 = R7N8DF4OVS2;
        this.Wja3o2vx62 = oooOOoo.licenseUri;
        ImmutableMap unused = oooOOoo.licenseRequestHeaders;
        this.eyd3OXAZgV = oooOOoo.licenseRequestHeaders;
        this.DxDJysLV5r = oooOOoo.multiSession;
        this.R7N8DF4OVS = oooOOoo.forceDefaultLicenseUri;
        this.BsUTWEAMAI = oooOOoo.playClearContentWithoutKey;
        ImmutableList unused2 = oooOOoo.forcedSessionTrackTypes;
        this.cWbN6pumKk = oooOOoo.forcedSessionTrackTypes;
        this.keySetId = oooOOoo.keySetId != null ? Arrays.copyOf(oooOOoo.keySetId, oooOOoo.keySetId.length) : null;
    }

    public final byte[] Wja3o2vx62() {
        byte[] bArr = this.keySetId;
        if (bArr != null) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOo00)) {
            return false;
        }
        OooOo00 oooOo00 = (OooOo00) obj;
        return this.HISPj7KHQ7.equals(oooOo00.HISPj7KHQ7) && C1919OooOo0o.HISPj7KHQ7(this.Wja3o2vx62, oooOo00.Wja3o2vx62) && C1919OooOo0o.HISPj7KHQ7(this.eyd3OXAZgV, oooOo00.eyd3OXAZgV) && this.DxDJysLV5r == oooOo00.DxDJysLV5r && this.R7N8DF4OVS == oooOo00.R7N8DF4OVS && this.BsUTWEAMAI == oooOo00.BsUTWEAMAI && this.cWbN6pumKk.equals(oooOo00.cWbN6pumKk) && Arrays.equals(this.keySetId, oooOo00.keySetId);
    }

    public final int hashCode() {
        int hashCode = this.HISPj7KHQ7.hashCode() * 31;
        Uri uri = this.Wja3o2vx62;
        int hashCode2 = uri != null ? uri.hashCode() : 0;
        int hashCode3 = this.eyd3OXAZgV.hashCode();
        return Arrays.hashCode(this.keySetId) + ((this.cWbN6pumKk.hashCode() + ((((((((hashCode3 + ((hashCode + hashCode2) * 31)) * 31) + (this.DxDJysLV5r ? 1 : 0)) * 31) + (this.R7N8DF4OVS ? 1 : 0)) * 31) + (this.BsUTWEAMAI ? 1 : 0)) * 31)) * 31);
    }
}
