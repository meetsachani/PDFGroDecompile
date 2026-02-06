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
public final class o0000O {
    @NotNull
    public static final o000OO Companion = new o000OO((C8263OyIbF7L6XB) null);
    @NotNull
    private final o00000OO device;
    @Nullable
    private final C7472OoooOO0 ext;
    private final int ordinalView;
    @Nullable
    private final o0000O0 request;
    @Nullable
    private final C7477OoooOoo user;

    @C8197BsUTWEAMAI
    public /* synthetic */ o0000O(int i, o00000OO o00000oo, C7477OoooOoo ooooOoo, C7472OoooOO0 ooooOO0, o0000O0 o0000o0, int i2, C8698Oooooo oooooo) {
        if (17 == (i & 17)) {
            this.device = o00000oo;
            if ((i & 2) == 0) {
                this.user = null;
            } else {
                this.user = ooooOoo;
            }
            if ((i & 4) == 0) {
                this.ext = null;
            } else {
                this.ext = ooooOO0;
            }
            if ((i & 8) == 0) {
                this.request = null;
            } else {
                this.request = o0000o0;
            }
            this.ordinalView = i2;
            return;
        }
        C8691OoooOoO.BsUTWEAMAI(i, 17, o0000O0O.INSTANCE.getDescriptor());
        throw null;
    }

    public static /* synthetic */ o0000O copy$default(o0000O o0000o, o00000OO o00000oo, C7477OoooOoo ooooOoo, C7472OoooOO0 ooooOO0, o0000O0 o0000o0, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            o00000oo = o0000o.device;
        }
        if ((i2 & 2) != 0) {
            ooooOoo = o0000o.user;
        }
        C7477OoooOoo ooooOoo2 = ooooOoo;
        if ((i2 & 4) != 0) {
            ooooOO0 = o0000o.ext;
        }
        C7472OoooOO0 ooooOO02 = ooooOO0;
        if ((i2 & 8) != 0) {
            o0000o0 = o0000o.request;
        }
        o0000O0 o0000o02 = o0000o0;
        if ((i2 & 16) != 0) {
            i = o0000o.ordinalView;
        }
        return o0000o.copy(o00000oo, ooooOoo2, ooooOO02, o0000o02, i);
    }

    public static /* synthetic */ void getOrdinalView$annotations() {
    }

    public static final void write$Self(@NotNull o0000O o0000o, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o0000o, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.cWbN6pumKk(serialDescriptor, 0, o000000O.INSTANCE, o0000o.device);
        if (wja3o2vx62.OooO0o(serialDescriptor) || o0000o.user != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, C7475OoooOo0.INSTANCE, o0000o.user);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o0000o.ext != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, C7471OoooO0O.INSTANCE, o0000o.ext);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o0000o.request != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, C7496o0000oo.INSTANCE, o0000o.request);
        }
        wja3o2vx62.OooOOO0(4, o0000o.ordinalView, serialDescriptor);
    }

    @NotNull
    public final o00000OO component1() {
        return this.device;
    }

    @Nullable
    public final C7477OoooOoo component2() {
        return this.user;
    }

    @Nullable
    public final C7472OoooOO0 component3() {
        return this.ext;
    }

    @Nullable
    public final o0000O0 component4() {
        return this.request;
    }

    public final int component5() {
        return this.ordinalView;
    }

    @NotNull
    public final o0000O copy(@NotNull o00000OO o00000oo, @Nullable C7477OoooOoo ooooOoo, @Nullable C7472OoooOO0 ooooOO0, @Nullable o0000O0 o0000o0, int i) {
        C8255OooO0o0.OooOOO0(o00000oo, "device");
        return new o0000O(o00000oo, ooooOoo, ooooOO0, o0000o0, i);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0000O)) {
            return false;
        }
        o0000O o0000o = (o0000O) obj;
        return C8255OooO0o0.OooO0o(this.device, o0000o.device) && C8255OooO0o0.OooO0o(this.user, o0000o.user) && C8255OooO0o0.OooO0o(this.ext, o0000o.ext) && C8255OooO0o0.OooO0o(this.request, o0000o.request) && this.ordinalView == o0000o.ordinalView;
    }

    @NotNull
    public final o00000OO getDevice() {
        return this.device;
    }

    @Nullable
    public final C7472OoooOO0 getExt() {
        return this.ext;
    }

    public final int getOrdinalView() {
        return this.ordinalView;
    }

    @Nullable
    public final o0000O0 getRequest() {
        return this.request;
    }

    @Nullable
    public final C7477OoooOoo getUser() {
        return this.user;
    }

    public int hashCode() {
        int hashCode = this.device.hashCode() * 31;
        C7477OoooOoo ooooOoo = this.user;
        int i = 0;
        int hashCode2 = (hashCode + (ooooOoo == null ? 0 : ooooOoo.hashCode())) * 31;
        C7472OoooOO0 ooooOO0 = this.ext;
        int hashCode3 = (hashCode2 + (ooooOO0 == null ? 0 : ooooOO0.hashCode())) * 31;
        o0000O0 o0000o0 = this.request;
        if (o0000o0 != null) {
            i = o0000o0.hashCode();
        }
        return Integer.hashCode(this.ordinalView) + ((hashCode3 + i) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("RtbToken(device=");
        sb.append(this.device);
        sb.append(", user=");
        sb.append(this.user);
        sb.append(", ext=");
        sb.append(this.ext);
        sb.append(", request=");
        sb.append(this.request);
        sb.append(", ordinalView=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.ordinalView, ')');
    }

    public o0000O(@NotNull o00000OO o00000oo, @Nullable C7477OoooOoo ooooOoo, @Nullable C7472OoooOO0 ooooOO0, @Nullable o0000O0 o0000o0, int i) {
        C8255OooO0o0.OooOOO0(o00000oo, "device");
        this.device = o00000oo;
        this.user = ooooOoo;
        this.ext = ooooOO0;
        this.request = o0000o0;
        this.ordinalView = i;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0000O(o00000OO o00000oo, C7477OoooOoo ooooOoo, C7472OoooOO0 ooooOO0, o0000O0 o0000o0, int i, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(o00000oo, (i2 & 2) != 0 ? null : ooooOoo, (i2 & 4) != 0 ? null : ooooOO0, (i2 & 8) != 0 ? null : o0000o0, i);
    }
}
