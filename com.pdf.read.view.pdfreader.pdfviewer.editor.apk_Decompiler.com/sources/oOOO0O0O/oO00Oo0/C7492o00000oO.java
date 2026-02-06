package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.o00000oO  reason: case insensitive filesystem */
public final class C7492o00000oO {
    @NotNull
    public static final C7494o0000Ooo Companion = new C7494o0000Ooo((C8263OyIbF7L6XB) null);
    @Nullable
    private final String params;
    @Nullable
    private final String vendorKey;
    @Nullable
    private final String vendorURL;

    public C7492o00000oO() {
        this((String) null, (String) null, (String) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7492o00000oO copy$default(C7492o00000oO o00000oo, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = o00000oo.params;
        }
        if ((i & 2) != 0) {
            str2 = o00000oo.vendorKey;
        }
        if ((i & 4) != 0) {
            str3 = o00000oo.vendorURL;
        }
        return o00000oo.copy(str, str2, str3);
    }

    public static final void write$Self(@NotNull C7492o00000oO o00000oo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o00000oo, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || o00000oo.params != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, o00O0O.HISPj7KHQ7, o00000oo.params);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000oo.vendorKey != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00O0O.HISPj7KHQ7, o00000oo.vendorKey);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o00000oo.vendorURL != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, o00O0O.HISPj7KHQ7, o00000oo.vendorURL);
        }
    }

    @Nullable
    public final String component1() {
        return this.params;
    }

    @Nullable
    public final String component2() {
        return this.vendorKey;
    }

    @Nullable
    public final String component3() {
        return this.vendorURL;
    }

    @NotNull
    public final C7492o00000oO copy(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        return new C7492o00000oO(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7492o00000oO)) {
            return false;
        }
        C7492o00000oO o00000oo = (C7492o00000oO) obj;
        return C8255OooO0o0.OooO0o(this.params, o00000oo.params) && C8255OooO0o0.OooO0o(this.vendorKey, o00000oo.vendorKey) && C8255OooO0o0.OooO0o(this.vendorURL, o00000oo.vendorURL);
    }

    @Nullable
    public final String getParams() {
        return this.params;
    }

    @Nullable
    public final String getVendorKey() {
        return this.vendorKey;
    }

    @Nullable
    public final String getVendorURL() {
        return this.vendorURL;
    }

    public int hashCode() {
        String str = this.params;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.vendorKey;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.vendorURL;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("OmSdkData(params=");
        sb.append(this.params);
        sb.append(", vendorKey=");
        sb.append(this.vendorKey);
        sb.append(", vendorURL=");
        return OooOOO0.OooO0OO(sb, this.vendorURL, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7492o00000oO(int i, String str, String str2, String str3, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.params = null;
        } else {
            this.params = str;
        }
        if ((i & 2) == 0) {
            this.vendorKey = null;
        } else {
            this.vendorKey = str2;
        }
        if ((i & 4) == 0) {
            this.vendorURL = null;
        } else {
            this.vendorURL = str3;
        }
    }

    public C7492o00000oO(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.params = str;
        this.vendorKey = str2;
        this.vendorURL = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7492o00000oO(String str, String str2, String str3, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
