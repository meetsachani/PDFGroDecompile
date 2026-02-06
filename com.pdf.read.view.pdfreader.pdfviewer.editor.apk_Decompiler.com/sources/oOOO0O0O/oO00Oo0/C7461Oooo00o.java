package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.Oooo00o  reason: case insensitive filesystem */
public final class C7461Oooo00o {
    @NotNull
    public static final C7460Oooo00O Companion = new C7460Oooo00O((C8263OyIbF7L6XB) null);
    @NotNull
    private final String status;

    @C8197BsUTWEAMAI
    public /* synthetic */ C7461Oooo00o(int i, String str, C8698Oooooo oooooo) {
        if (1 == (i & 1)) {
            this.status = str;
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 1, Oooo000.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static /* synthetic */ C7461Oooo00o copy$default(C7461Oooo00o oooo00o, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oooo00o.status;
        }
        return oooo00o.copy(str);
    }

    public static final void write$Self(@NotNull C7461Oooo00o oooo00o, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooo00o, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.OooOOo0(serialDescriptor, 0, oooo00o.status);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final C7461Oooo00o copy(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "status");
        return new C7461Oooo00o(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7461Oooo00o) && C8255OooO0o0.OooO0o(this.status, ((C7461Oooo00o) obj).status);
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("CCPA(status="), this.status, ')');
    }

    public C7461Oooo00o(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "status");
        this.status = str;
    }
}
