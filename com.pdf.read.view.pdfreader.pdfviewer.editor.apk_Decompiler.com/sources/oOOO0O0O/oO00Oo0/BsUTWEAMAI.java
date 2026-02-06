package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo000;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class BsUTWEAMAI {
    @NotNull
    public static final DxDJysLV5r Companion = new DxDJysLV5r((C8263OyIbF7L6XB) null);
    @Nullable
    private final Integer height;
    @Nullable
    private final Integer width;

    public BsUTWEAMAI() {
        this((Integer) null, (Integer) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ BsUTWEAMAI copy$default(BsUTWEAMAI bsUTWEAMAI, Integer num, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = bsUTWEAMAI.width;
        }
        if ((i & 2) != 0) {
            num2 = bsUTWEAMAI.height;
        }
        return bsUTWEAMAI.copy(num, num2);
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static /* synthetic */ void getWidth$annotations() {
    }

    public static final void write$Self(@NotNull BsUTWEAMAI bsUTWEAMAI, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        Integer num;
        Integer num2;
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || (num2 = bsUTWEAMAI.width) == null || num2.intValue() != 0) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, Oooo000.HISPj7KHQ7, bsUTWEAMAI.width);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || (num = bsUTWEAMAI.height) == null || num.intValue() != 0) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, Oooo000.HISPj7KHQ7, bsUTWEAMAI.height);
        }
    }

    @Nullable
    public final Integer component1() {
        return this.width;
    }

    @Nullable
    public final Integer component2() {
        return this.height;
    }

    @NotNull
    public final BsUTWEAMAI copy(@Nullable Integer num, @Nullable Integer num2) {
        return new BsUTWEAMAI(num, num2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        return C8255OooO0o0.OooO0o(this.width, bsUTWEAMAI.width) && C8255OooO0o0.OooO0o(this.height, bsUTWEAMAI.height);
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        Integer num = this.width;
        int i = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.height;
        if (num2 != null) {
            i = num2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "AdSizeInfo(width=" + this.width + ", height=" + this.height + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ BsUTWEAMAI(int i, Integer num, Integer num2, C8698Oooooo oooooo) {
        this.width = (i & 1) == 0 ? 0 : num;
        if ((i & 2) == 0) {
            this.height = 0;
        } else {
            this.height = num2;
        }
    }

    public BsUTWEAMAI(@Nullable Integer num, @Nullable Integer num2) {
        this.width = num;
        this.height = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BsUTWEAMAI(Integer num, Integer num2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? 0 : num, (i & 2) != 0 ? 0 : num2);
    }
}
