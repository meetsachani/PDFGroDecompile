package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class o000OOo {
    @NotNull
    public static final o0O0O00 Companion = new o0O0O00((C8263OyIbF7L6XB) null);
    @Nullable
    private final C7498o00oO0o gdpr;
    @Nullable
    private final C7501o0ooOoO iab;

    public o000OOo() {
        this((C7498o00oO0o) null, (C7501o0ooOoO) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ o000OOo copy$default(o000OOo o000ooo, C7498o00oO0o o00oo0o, C7501o0ooOoO o0ooooo, int i, Object obj) {
        if ((i & 1) != 0) {
            o00oo0o = o000ooo.gdpr;
        }
        if ((i & 2) != 0) {
            o0ooooo = o000ooo.iab;
        }
        return o000ooo.copy(o00oo0o, o0ooooo);
    }

    public static /* synthetic */ void getGdpr$annotations() {
    }

    public static /* synthetic */ void getIab$annotations() {
    }

    public static final void write$Self(@NotNull o000OOo o000ooo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o000ooo, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || o000ooo.gdpr != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C7499o00ooo.INSTANCE, o000ooo.gdpr);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || o000ooo.iab != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00oO0O.INSTANCE, o000ooo.iab);
        }
    }

    @Nullable
    public final C7498o00oO0o component1() {
        return this.gdpr;
    }

    @Nullable
    public final C7501o0ooOoO component2() {
        return this.iab;
    }

    @NotNull
    public final o000OOo copy(@Nullable C7498o00oO0o o00oo0o, @Nullable C7501o0ooOoO o0ooooo) {
        return new o000OOo(o00oo0o, o0ooooo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o000OOo)) {
            return false;
        }
        o000OOo o000ooo = (o000OOo) obj;
        return C8255OooO0o0.OooO0o(this.gdpr, o000ooo.gdpr) && C8255OooO0o0.OooO0o(this.iab, o000ooo.iab);
    }

    @Nullable
    public final C7498o00oO0o getGdpr() {
        return this.gdpr;
    }

    @Nullable
    public final C7501o0ooOoO getIab() {
        return this.iab;
    }

    public int hashCode() {
        C7498o00oO0o o00oo0o = this.gdpr;
        int i = 0;
        int hashCode = (o00oo0o == null ? 0 : o00oo0o.hashCode()) * 31;
        C7501o0ooOoO o0ooooo = this.iab;
        if (o0ooooo != null) {
            i = o0ooooo.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "UserPrivacy(gdpr=" + this.gdpr + ", iab=" + this.iab + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ o000OOo(int i, C7498o00oO0o o00oo0o, C7501o0ooOoO o0ooooo, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.gdpr = null;
        } else {
            this.gdpr = o00oo0o;
        }
        if ((i & 2) == 0) {
            this.iab = null;
        } else {
            this.iab = o0ooooo;
        }
    }

    public o000OOo(@Nullable C7498o00oO0o o00oo0o, @Nullable C7501o0ooOoO o0ooooo) {
        this.gdpr = o00oo0o;
        this.iab = o0ooooo;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o000OOo(C7498o00oO0o o00oo0o, C7501o0ooOoO o0ooooo, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : o00oo0o, (i & 2) != 0 ? null : o0ooooo);
    }
}
