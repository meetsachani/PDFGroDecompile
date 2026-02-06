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
public final class o0000O0 {
    @NotNull
    public static final C7495o0000oO Companion = new C7495o0000oO((C8263OyIbF7L6XB) null);
    @Nullable
    private final String sdkUserAgent;

    public o0000O0() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ o0000O0 copy$default(o0000O0 o0000o0, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = o0000o0.sdkUserAgent;
        }
        return o0000o0.copy(str);
    }

    public static /* synthetic */ void getSdkUserAgent$annotations() {
    }

    public static final void write$Self(@NotNull o0000O0 o0000o0, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o0000o0, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || o0000o0.sdkUserAgent != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, o00O0O.HISPj7KHQ7, o0000o0.sdkUserAgent);
        }
    }

    @Nullable
    public final String component1() {
        return this.sdkUserAgent;
    }

    @NotNull
    public final o0000O0 copy(@Nullable String str) {
        return new o0000O0(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o0000O0) && C8255OooO0o0.OooO0o(this.sdkUserAgent, ((o0000O0) obj).sdkUserAgent);
    }

    @Nullable
    public final String getSdkUserAgent() {
        return this.sdkUserAgent;
    }

    public int hashCode() {
        String str = this.sdkUserAgent;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("RtbRequest(sdkUserAgent="), this.sdkUserAgent, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ o0000O0(int i, String str, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.sdkUserAgent = null;
        } else {
            this.sdkUserAgent = str;
        }
    }

    public o0000O0(@Nullable String str) {
        this.sdkUserAgent = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0000O0(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str);
    }
}
