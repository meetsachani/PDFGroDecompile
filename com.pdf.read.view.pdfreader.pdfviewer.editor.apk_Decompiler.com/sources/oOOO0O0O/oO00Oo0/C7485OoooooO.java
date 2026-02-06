package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8681Oooo0oO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.Oooo000;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.OoooooO  reason: case insensitive filesystem */
public final class C7485OoooooO {
    @NotNull
    public static final C7483Oooooo Companion = new C7483Oooooo((C8263OyIbF7L6XB) null);
    @Nullable
    private final Integer diskPercentage;
    @Nullable
    private final Long diskSize;
    @Nullable
    private final Boolean enabled;

    public C7485OoooooO() {
        this((Boolean) null, (Long) null, (Integer) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7485OoooooO copy$default(C7485OoooooO ooooooO, Boolean bool, Long l, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = ooooooO.enabled;
        }
        if ((i & 2) != 0) {
            l = ooooooO.diskSize;
        }
        if ((i & 4) != 0) {
            num = ooooooO.diskPercentage;
        }
        return ooooooO.copy(bool, l, num);
    }

    public static /* synthetic */ void getDiskPercentage$annotations() {
    }

    public static /* synthetic */ void getDiskSize$annotations() {
    }

    public static /* synthetic */ void getEnabled$annotations() {
    }

    public static final void write$Self(@NotNull C7485OoooooO ooooooO, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        Integer num;
        Long l;
        C8255OooO0o0.OooOOO0(ooooooO, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || !C8255OooO0o0.OooO0o(ooooooO.enabled, Boolean.FALSE)) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C8706cWbN6pumKk.HISPj7KHQ7, ooooooO.enabled);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || (l = ooooooO.diskSize) == null || l.longValue() != 1000) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, C8681Oooo0oO.HISPj7KHQ7, ooooooO.diskSize);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || (num = ooooooO.diskPercentage) == null || num.intValue() != 3) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, Oooo000.HISPj7KHQ7, ooooooO.diskPercentage);
        }
    }

    @Nullable
    public final Boolean component1() {
        return this.enabled;
    }

    @Nullable
    public final Long component2() {
        return this.diskSize;
    }

    @Nullable
    public final Integer component3() {
        return this.diskPercentage;
    }

    @NotNull
    public final C7485OoooooO copy(@Nullable Boolean bool, @Nullable Long l, @Nullable Integer num) {
        return new C7485OoooooO(bool, l, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7485OoooooO)) {
            return false;
        }
        C7485OoooooO ooooooO = (C7485OoooooO) obj;
        return C8255OooO0o0.OooO0o(this.enabled, ooooooO.enabled) && C8255OooO0o0.OooO0o(this.diskSize, ooooooO.diskSize) && C8255OooO0o0.OooO0o(this.diskPercentage, ooooooO.diskPercentage);
    }

    @Nullable
    public final Integer getDiskPercentage() {
        return this.diskPercentage;
    }

    @Nullable
    public final Long getDiskSize() {
        return this.diskSize;
    }

    @Nullable
    public final Boolean getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        Boolean bool = this.enabled;
        int i = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.diskSize;
        int hashCode2 = (hashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.diskPercentage;
        if (num != null) {
            i = num.hashCode();
        }
        return hashCode2 + i;
    }

    @NotNull
    public String toString() {
        return "CleverCache(enabled=" + this.enabled + ", diskSize=" + this.diskSize + ", diskPercentage=" + this.diskPercentage + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7485OoooooO(int i, Boolean bool, Long l, Integer num, C8698Oooooo oooooo) {
        this.enabled = (i & 1) == 0 ? Boolean.FALSE : bool;
        if ((i & 2) == 0) {
            this.diskSize = 1000L;
        } else {
            this.diskSize = l;
        }
        if ((i & 4) == 0) {
            this.diskPercentage = 3;
        } else {
            this.diskPercentage = num;
        }
    }

    public C7485OoooooO(@Nullable Boolean bool, @Nullable Long l, @Nullable Integer num) {
        this.enabled = bool;
        this.diskSize = l;
        this.diskPercentage = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7485OoooooO(Boolean bool, Long l, Integer num, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? 1000L : l, (i & 4) != 0 ? 3 : num);
    }
}
