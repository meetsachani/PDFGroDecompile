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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class o00O0O {
    @NotNull
    public static final C7502ooOO Companion = new C7502ooOO((C8263OyIbF7L6XB) null);
    @Nullable
    private final Long refreshTime;

    public o00O0O() {
        this((Long) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ o00O0O copy$default(o00O0O o00o0o, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            l = o00o0o.refreshTime;
        }
        return o00o0o.copy(l);
    }

    public static /* synthetic */ void getRefreshTime$annotations() {
    }

    public static final void write$Self(@NotNull o00O0O o00o0o, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o00o0o, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || o00o0o.refreshTime != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C8681Oooo0oO.HISPj7KHQ7, o00o0o.refreshTime);
        }
    }

    @Nullable
    public final Long component1() {
        return this.refreshTime;
    }

    @NotNull
    public final o00O0O copy(@Nullable Long l) {
        return new o00O0O(l);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o00O0O) && C8255OooO0o0.OooO0o(this.refreshTime, ((o00O0O) obj).refreshTime);
    }

    @Nullable
    public final Long getRefreshTime() {
        return this.refreshTime;
    }

    public int hashCode() {
        Long l = this.refreshTime;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    @NotNull
    public String toString() {
        return "ConfigSettings(refreshTime=" + this.refreshTime + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ o00O0O(int i, Long l, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.refreshTime = null;
        } else {
            this.refreshTime = l;
        }
    }

    public o00O0O(@Nullable Long l) {
        this.refreshTime = l;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o00O0O(Long l, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : l);
    }
}
