package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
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
/* renamed from: oOOO0O0O.oO00oO0.OooOooo  reason: case insensitive filesystem */
public final class C7458OooOooo {
    @NotNull
    public static final C7457OooOooO Companion = new C7457OooOooO((C8263OyIbF7L6XB) null);
    private final int height;
    private final int width;

    public C7458OooOooo(int i, int i2) {
        this.width = i;
        this.height = i2;
    }

    public static /* synthetic */ C7458OooOooo copy$default(C7458OooOooo oooOooo, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = oooOooo.width;
        }
        if ((i3 & 2) != 0) {
            i2 = oooOooo.height;
        }
        return oooOooo.copy(i, i2);
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static /* synthetic */ void getWidth$annotations() {
    }

    public static final void write$Self(@NotNull C7458OooOooo oooOooo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooOooo, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.OooOOO0(0, oooOooo.width, serialDescriptor);
        wja3o2vx62.OooOOO0(1, oooOooo.height, serialDescriptor);
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.height;
    }

    @NotNull
    public final C7458OooOooo copy(int i, int i2) {
        return new C7458OooOooo(i, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7458OooOooo)) {
            return false;
        }
        C7458OooOooo oooOooo = (C7458OooOooo) obj;
        return this.width == oooOooo.width && this.height == oooOooo.height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return Integer.hashCode(this.height) + (Integer.hashCode(this.width) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AdSizeParam(width=");
        sb.append(this.width);
        sb.append(", height=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.height, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7458OooOooo(int i, int i2, int i3, C8698Oooooo oooooo) {
        if (3 == (i & 3)) {
            this.width = i2;
            this.height = i3;
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 3, C7455OooOoo.INSTANCE.getDescriptor());
        throw null;
    }
}
