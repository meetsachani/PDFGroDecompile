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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.OooooOo  reason: case insensitive filesystem */
public final class C7482OooooOo {
    @NotNull
    public static final C7481OooooOO Companion = new C7481OooooOO((C8263OyIbF7L6XB) null);
    @Nullable
    private final Long afterClickDuration;
    @Nullable
    private final Boolean allowAutoRedirect;

    public C7482OooooOo() {
        this((Boolean) null, (Long) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7482OooooOo copy$default(C7482OooooOo oooooOo, Boolean bool, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = oooooOo.allowAutoRedirect;
        }
        if ((i & 2) != 0) {
            l = oooooOo.afterClickDuration;
        }
        return oooooOo.copy(bool, l);
    }

    public static /* synthetic */ void getAfterClickDuration$annotations() {
    }

    public static /* synthetic */ void getAllowAutoRedirect$annotations() {
    }

    public static final void write$Self(@NotNull C7482OooooOo oooooOo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        Long l;
        C8255OooO0o0.OooOOO0(oooooOo, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || !C8255OooO0o0.OooO0o(oooooOo.allowAutoRedirect, Boolean.FALSE)) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C8706cWbN6pumKk.HISPj7KHQ7, oooooOo.allowAutoRedirect);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || (l = oooooOo.afterClickDuration) == null || l.longValue() != Long.MAX_VALUE) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, C8681Oooo0oO.HISPj7KHQ7, oooooOo.afterClickDuration);
        }
    }

    @Nullable
    public final Boolean component1() {
        return this.allowAutoRedirect;
    }

    @Nullable
    public final Long component2() {
        return this.afterClickDuration;
    }

    @NotNull
    public final C7482OooooOo copy(@Nullable Boolean bool, @Nullable Long l) {
        return new C7482OooooOo(bool, l);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7482OooooOo)) {
            return false;
        }
        C7482OooooOo oooooOo = (C7482OooooOo) obj;
        return C8255OooO0o0.OooO0o(this.allowAutoRedirect, oooooOo.allowAutoRedirect) && C8255OooO0o0.OooO0o(this.afterClickDuration, oooooOo.afterClickDuration);
    }

    @Nullable
    public final Long getAfterClickDuration() {
        return this.afterClickDuration;
    }

    @Nullable
    public final Boolean getAllowAutoRedirect() {
        return this.allowAutoRedirect;
    }

    public int hashCode() {
        Boolean bool = this.allowAutoRedirect;
        int i = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.afterClickDuration;
        if (l != null) {
            i = l.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "AutoRedirect(allowAutoRedirect=" + this.allowAutoRedirect + ", afterClickDuration=" + this.afterClickDuration + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7482OooooOo(int i, Boolean bool, Long l, C8698Oooooo oooooo) {
        this.allowAutoRedirect = (i & 1) == 0 ? Boolean.FALSE : bool;
        if ((i & 2) == 0) {
            this.afterClickDuration = Long.MAX_VALUE;
        } else {
            this.afterClickDuration = l;
        }
    }

    public C7482OooooOo(@Nullable Boolean bool, @Nullable Long l) {
        this.allowAutoRedirect = bool;
        this.afterClickDuration = l;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7482OooooOo(Boolean bool, Long l, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? Long.MAX_VALUE : l);
    }
}
