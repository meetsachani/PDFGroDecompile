package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class OooO0O0 {
    @NotNull
    public static final OooO00o Companion = new OooO00o((C8263OyIbF7L6XB) null);
    @Nullable
    private final String extension;
    @Nullable
    private final Boolean required;
    @Nullable
    private final String url;

    public OooO0O0() {
        this((String) null, (String) null, (Boolean) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ OooO0O0 copy$default(OooO0O0 oooO0O0, String str, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oooO0O0.url;
        }
        if ((i & 2) != 0) {
            str2 = oooO0O0.extension;
        }
        if ((i & 4) != 0) {
            bool = oooO0O0.required;
        }
        return oooO0O0.copy(str, str2, bool);
    }

    public static final void write$Self(@NotNull OooO0O0 oooO0O0, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooO0O0, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || oooO0O0.url != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, o00O0O.HISPj7KHQ7, oooO0O0.url);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooO0O0.extension != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00O0O.HISPj7KHQ7, oooO0O0.extension);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooO0O0.required != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, C8706cWbN6pumKk.HISPj7KHQ7, oooO0O0.required);
        }
    }

    @Nullable
    public final String component1() {
        return this.url;
    }

    @Nullable
    public final String component2() {
        return this.extension;
    }

    @Nullable
    public final Boolean component3() {
        return this.required;
    }

    @NotNull
    public final OooO0O0 copy(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        return new OooO0O0(str, str2, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0O0)) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        return C8255OooO0o0.OooO0o(this.url, oooO0O0.url) && C8255OooO0o0.OooO0o(this.extension, oooO0O0.extension) && C8255OooO0o0.OooO0o(this.required, oooO0O0.required);
    }

    @Nullable
    public final String getExtension() {
        return this.extension;
    }

    @Nullable
    public final Boolean getRequired() {
        return this.required;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.extension;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.required;
        if (bool != null) {
            i = bool.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "CacheableReplacement(url=" + this.url + ", extension=" + this.extension + ", required=" + this.required + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ OooO0O0(int i, String str, String str2, Boolean bool, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.url = null;
        } else {
            this.url = str;
        }
        if ((i & 2) == 0) {
            this.extension = null;
        } else {
            this.extension = str2;
        }
        if ((i & 4) == 0) {
            this.required = null;
        } else {
            this.required = bool;
        }
    }

    public OooO0O0(@Nullable String str, @Nullable String str2, @Nullable Boolean bool) {
        this.url = str;
        this.extension = str2;
        this.required = bool;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooO0O0(String str, String str2, Boolean bool, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool);
    }
}
