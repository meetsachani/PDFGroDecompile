package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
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
/* renamed from: oOOO0O0O.oO00oO0.Ooooo00  reason: case insensitive filesystem */
public final class C7478Ooooo00 {
    @NotNull
    public static final C7465Oooo0o0 Companion = new C7465Oooo0o0((C8263OyIbF7L6XB) null);
    @Nullable
    private final C7453OooOoO0 app;
    @NotNull
    private final o00000OO device;
    @Nullable
    private C7472OoooOO0 ext;
    @Nullable
    private C7474OoooOOo request;
    @Nullable
    private final C7477OoooOoo user;

    @C8197BsUTWEAMAI
    public /* synthetic */ C7478Ooooo00(int i, o00000OO o00000oo, C7453OooOoO0 oooOoO0, C7477OoooOoo ooooOoo, C7472OoooOO0 ooooOO0, C7474OoooOOo ooooOOo, C8698Oooooo oooooo) {
        if (1 == (i & 1)) {
            this.device = o00000oo;
            if ((i & 2) == 0) {
                this.app = null;
            } else {
                this.app = oooOoO0;
            }
            if ((i & 4) == 0) {
                this.user = null;
            } else {
                this.user = ooooOoo;
            }
            if ((i & 8) == 0) {
                this.ext = null;
            } else {
                this.ext = ooooOO0;
            }
            if ((i & 16) == 0) {
                this.request = null;
            } else {
                this.request = ooooOOo;
            }
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 1, C7456OooOoo0.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static /* synthetic */ C7478Ooooo00 copy$default(C7478Ooooo00 ooooo00, o00000OO o00000oo, C7453OooOoO0 oooOoO0, C7477OoooOoo ooooOoo, C7472OoooOO0 ooooOO0, C7474OoooOOo ooooOOo, int i, Object obj) {
        if ((i & 1) != 0) {
            o00000oo = ooooo00.device;
        }
        if ((i & 2) != 0) {
            oooOoO0 = ooooo00.app;
        }
        C7453OooOoO0 oooOoO02 = oooOoO0;
        if ((i & 4) != 0) {
            ooooOoo = ooooo00.user;
        }
        C7477OoooOoo ooooOoo2 = ooooOoo;
        if ((i & 8) != 0) {
            ooooOO0 = ooooo00.ext;
        }
        C7472OoooOO0 ooooOO02 = ooooOO0;
        if ((i & 16) != 0) {
            ooooOOo = ooooo00.request;
        }
        return ooooo00.copy(o00000oo, oooOoO02, ooooOoo2, ooooOO02, ooooOOo);
    }

    public static final void write$Self(@NotNull C7478Ooooo00 ooooo00, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(ooooo00, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.cWbN6pumKk(serialDescriptor, 0, o000000O.INSTANCE, ooooo00.device);
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooo00.app != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, C7451OooOo0o.INSTANCE, ooooo00.app);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooo00.user != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, C7475OoooOo0.INSTANCE, ooooo00.user);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooo00.ext != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 3, C7471OoooO0O.INSTANCE, ooooo00.ext);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooo00.request != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 4, o000oOoO.INSTANCE, ooooo00.request);
        }
    }

    @NotNull
    public final o00000OO component1() {
        return this.device;
    }

    @Nullable
    public final C7453OooOoO0 component2() {
        return this.app;
    }

    @Nullable
    public final C7477OoooOoo component3() {
        return this.user;
    }

    @Nullable
    public final C7472OoooOO0 component4() {
        return this.ext;
    }

    @Nullable
    public final C7474OoooOOo component5() {
        return this.request;
    }

    @NotNull
    public final C7478Ooooo00 copy(@NotNull o00000OO o00000oo, @Nullable C7453OooOoO0 oooOoO0, @Nullable C7477OoooOoo ooooOoo, @Nullable C7472OoooOO0 ooooOO0, @Nullable C7474OoooOOo ooooOOo) {
        C8255OooO0o0.OooOOO0(o00000oo, "device");
        return new C7478Ooooo00(o00000oo, oooOoO0, ooooOoo, ooooOO0, ooooOOo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7478Ooooo00)) {
            return false;
        }
        C7478Ooooo00 ooooo00 = (C7478Ooooo00) obj;
        return C8255OooO0o0.OooO0o(this.device, ooooo00.device) && C8255OooO0o0.OooO0o(this.app, ooooo00.app) && C8255OooO0o0.OooO0o(this.user, ooooo00.user) && C8255OooO0o0.OooO0o(this.ext, ooooo00.ext) && C8255OooO0o0.OooO0o(this.request, ooooo00.request);
    }

    @Nullable
    public final C7453OooOoO0 getApp() {
        return this.app;
    }

    @NotNull
    public final o00000OO getDevice() {
        return this.device;
    }

    @Nullable
    public final C7472OoooOO0 getExt() {
        return this.ext;
    }

    @Nullable
    public final C7474OoooOOo getRequest() {
        return this.request;
    }

    @Nullable
    public final C7477OoooOoo getUser() {
        return this.user;
    }

    public int hashCode() {
        int hashCode = this.device.hashCode() * 31;
        C7453OooOoO0 oooOoO0 = this.app;
        int i = 0;
        int hashCode2 = (hashCode + (oooOoO0 == null ? 0 : oooOoO0.hashCode())) * 31;
        C7477OoooOoo ooooOoo = this.user;
        int hashCode3 = (hashCode2 + (ooooOoo == null ? 0 : ooooOoo.hashCode())) * 31;
        C7472OoooOO0 ooooOO0 = this.ext;
        int hashCode4 = (hashCode3 + (ooooOO0 == null ? 0 : ooooOO0.hashCode())) * 31;
        C7474OoooOOo ooooOOo = this.request;
        if (ooooOOo != null) {
            i = ooooOOo.hashCode();
        }
        return hashCode4 + i;
    }

    public final void setExt(@Nullable C7472OoooOO0 ooooOO0) {
        this.ext = ooooOO0;
    }

    public final void setRequest(@Nullable C7474OoooOOo ooooOOo) {
        this.request = ooooOOo;
    }

    @NotNull
    public String toString() {
        return "CommonRequestBody(device=" + this.device + ", app=" + this.app + ", user=" + this.user + ", ext=" + this.ext + ", request=" + this.request + ')';
    }

    public C7478Ooooo00(@NotNull o00000OO o00000oo, @Nullable C7453OooOoO0 oooOoO0, @Nullable C7477OoooOoo ooooOoo, @Nullable C7472OoooOO0 ooooOO0, @Nullable C7474OoooOOo ooooOOo) {
        C8255OooO0o0.OooOOO0(o00000oo, "device");
        this.device = o00000oo;
        this.app = oooOoO0;
        this.user = ooooOoo;
        this.ext = ooooOO0;
        this.request = ooooOOo;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7478Ooooo00(o00000OO o00000oo, C7453OooOoO0 oooOoO0, C7477OoooOoo ooooOoo, C7472OoooOO0 ooooOO0, C7474OoooOOo ooooOOo, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(o00000oo, (i & 2) != 0 ? null : oooOoO0, (i & 4) != 0 ? null : ooooOoo, (i & 8) != 0 ? null : ooooOO0, (i & 16) != 0 ? null : ooooOOo);
    }
}
