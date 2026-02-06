package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.Oooo0OO  reason: case insensitive filesystem */
public final class C7463Oooo0OO {
    @NotNull
    public static final C7462Oooo0O0 Companion = new C7462Oooo0O0((C8263OyIbF7L6XB) null);
    @Nullable
    private final Boolean isCoppa;

    @C8197BsUTWEAMAI
    public /* synthetic */ C7463Oooo0OO(int i, Boolean bool, C8698Oooooo oooooo) {
        if (1 == (i & 1)) {
            this.isCoppa = bool;
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 1, Oooo0.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static /* synthetic */ C7463Oooo0OO copy$default(C7463Oooo0OO oooo0OO, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = oooo0OO.isCoppa;
        }
        return oooo0OO.copy(bool);
    }

    public static /* synthetic */ void isCoppa$annotations() {
    }

    public static final void write$Self(@NotNull C7463Oooo0OO oooo0OO, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooo0OO, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C8706cWbN6pumKk.HISPj7KHQ7, oooo0OO.isCoppa);
    }

    @Nullable
    public final Boolean component1() {
        return this.isCoppa;
    }

    @NotNull
    public final C7463Oooo0OO copy(@Nullable Boolean bool) {
        return new C7463Oooo0OO(bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7463Oooo0OO) && C8255OooO0o0.OooO0o(this.isCoppa, ((C7463Oooo0OO) obj).isCoppa);
    }

    public int hashCode() {
        Boolean bool = this.isCoppa;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    @Nullable
    public final Boolean isCoppa() {
        return this.isCoppa;
    }

    @NotNull
    public String toString() {
        return "COPPA(isCoppa=" + this.isCoppa + ')';
    }

    public C7463Oooo0OO(@Nullable Boolean bool) {
        this.isCoppa = bool;
    }
}
