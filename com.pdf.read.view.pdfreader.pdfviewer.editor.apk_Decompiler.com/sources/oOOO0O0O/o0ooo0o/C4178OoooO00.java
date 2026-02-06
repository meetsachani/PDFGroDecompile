package oOOO0O0O.o0OOo0O;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.UUID;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0O.OoooO00  reason: case insensitive filesystem */
public final class C4178OoooO00 {
    public final boolean BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final UUID HISPj7KHQ7;
    public final boolean R7N8DF4OVS;
    public final Uri Wja3o2vx62;
    public final ImmutableList cWbN6pumKk;
    public final ImmutableMap eyd3OXAZgV;
    /* access modifiers changed from: private */
    @Nullable
    public final byte[] keySetId;

    public C4178OoooO00(C4167Oooo oooo) {
        C3607eyd3OXAZgV.OooO0Oo(!oooo.forceDefaultLicenseUri || oooo.licenseUri != null);
        UUID R7N8DF4OVS2 = oooo.scheme;
        R7N8DF4OVS2.getClass();
        this.HISPj7KHQ7 = R7N8DF4OVS2;
        this.Wja3o2vx62 = oooo.licenseUri;
        ImmutableMap unused = oooo.licenseRequestHeaders;
        this.eyd3OXAZgV = oooo.licenseRequestHeaders;
        this.DxDJysLV5r = oooo.multiSession;
        this.R7N8DF4OVS = oooo.forceDefaultLicenseUri;
        this.BsUTWEAMAI = oooo.playClearContentWithoutKey;
        ImmutableList unused2 = oooo.forcedSessionTrackTypes;
        this.cWbN6pumKk = oooo.forcedSessionTrackTypes;
        this.keySetId = oooo.keySetId != null ? Arrays.copyOf(oooo.keySetId, oooo.keySetId.length) : null;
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
        if (!(obj instanceof C4178OoooO00)) {
            return false;
        }
        C4178OoooO00 ooooO00 = (C4178OoooO00) obj;
        return this.HISPj7KHQ7.equals(ooooO00.HISPj7KHQ7) && C4650Oooo0o0.HISPj7KHQ7(this.Wja3o2vx62, ooooO00.Wja3o2vx62) && C4650Oooo0o0.HISPj7KHQ7(this.eyd3OXAZgV, ooooO00.eyd3OXAZgV) && this.DxDJysLV5r == ooooO00.DxDJysLV5r && this.R7N8DF4OVS == ooooO00.R7N8DF4OVS && this.BsUTWEAMAI == ooooO00.BsUTWEAMAI && this.cWbN6pumKk.equals(ooooO00.cWbN6pumKk) && Arrays.equals(this.keySetId, ooooO00.keySetId);
    }

    public final int hashCode() {
        int hashCode = this.HISPj7KHQ7.hashCode() * 31;
        Uri uri = this.Wja3o2vx62;
        int hashCode2 = uri != null ? uri.hashCode() : 0;
        int hashCode3 = this.eyd3OXAZgV.hashCode();
        return Arrays.hashCode(this.keySetId) + ((this.cWbN6pumKk.hashCode() + ((((((((hashCode3 + ((hashCode + hashCode2) * 31)) * 31) + (this.DxDJysLV5r ? 1 : 0)) * 31) + (this.R7N8DF4OVS ? 1 : 0)) * 31) + (this.BsUTWEAMAI ? 1 : 0)) * 31)) * 31);
    }
}
