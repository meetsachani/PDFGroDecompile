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
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.OoooOO0  reason: case insensitive filesystem */
public final class C7472OoooOO0 {
    @NotNull
    public static final C7468OoooO Companion = new C7468OoooO((C8263OyIbF7L6XB) null);
    @Nullable
    private final String configExtension;
    @Nullable
    private final Long configLastValidatedTimestamp;
    @Nullable
    private String signals;

    public C7472OoooOO0() {
        this((String) null, (String) null, (Long) null, 7, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7472OoooOO0 copy$default(C7472OoooOO0 ooooOO0, String str, String str2, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ooooOO0.configExtension;
        }
        if ((i & 2) != 0) {
            str2 = ooooOO0.signals;
        }
        if ((i & 4) != 0) {
            l = ooooOO0.configLastValidatedTimestamp;
        }
        return ooooOO0.copy(str, str2, l);
    }

    public static /* synthetic */ void getConfigExtension$annotations() {
    }

    public static /* synthetic */ void getConfigLastValidatedTimestamp$annotations() {
    }

    public static /* synthetic */ void getSignals$annotations() {
    }

    public static final void write$Self(@NotNull C7472OoooOO0 ooooOO0, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(ooooOO0, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || ooooOO0.configExtension != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, o00O0O.HISPj7KHQ7, ooooOO0.configExtension);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOO0.signals != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00O0O.HISPj7KHQ7, ooooOO0.signals);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || ooooOO0.configLastValidatedTimestamp != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, C8681Oooo0oO.HISPj7KHQ7, ooooOO0.configLastValidatedTimestamp);
        }
    }

    @Nullable
    public final String component1() {
        return this.configExtension;
    }

    @Nullable
    public final String component2() {
        return this.signals;
    }

    @Nullable
    public final Long component3() {
        return this.configLastValidatedTimestamp;
    }

    @NotNull
    public final C7472OoooOO0 copy(@Nullable String str, @Nullable String str2, @Nullable Long l) {
        return new C7472OoooOO0(str, str2, l);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7472OoooOO0)) {
            return false;
        }
        C7472OoooOO0 ooooOO0 = (C7472OoooOO0) obj;
        return C8255OooO0o0.OooO0o(this.configExtension, ooooOO0.configExtension) && C8255OooO0o0.OooO0o(this.signals, ooooOO0.signals) && C8255OooO0o0.OooO0o(this.configLastValidatedTimestamp, ooooOO0.configLastValidatedTimestamp);
    }

    @Nullable
    public final String getConfigExtension() {
        return this.configExtension;
    }

    @Nullable
    public final Long getConfigLastValidatedTimestamp() {
        return this.configLastValidatedTimestamp;
    }

    @Nullable
    public final String getSignals() {
        return this.signals;
    }

    public int hashCode() {
        String str = this.configExtension;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.signals;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.configLastValidatedTimestamp;
        if (l != null) {
            i = l.hashCode();
        }
        return hashCode2 + i;
    }

    public final void setSignals(@Nullable String str) {
        this.signals = str;
    }

    @NotNull
    public String toString() {
        return "RequestExt(configExtension=" + this.configExtension + ", signals=" + this.signals + ", configLastValidatedTimestamp=" + this.configLastValidatedTimestamp + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7472OoooOO0(int i, String str, String str2, Long l, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.configExtension = null;
        } else {
            this.configExtension = str;
        }
        if ((i & 2) == 0) {
            this.signals = null;
        } else {
            this.signals = str2;
        }
        if ((i & 4) == 0) {
            this.configLastValidatedTimestamp = null;
        } else {
            this.configLastValidatedTimestamp = l;
        }
    }

    public C7472OoooOO0(@Nullable String str, @Nullable String str2, @Nullable Long l) {
        this.configExtension = str;
        this.signals = str2;
        this.configLastValidatedTimestamp = l;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7472OoooOO0(String str, String str2, Long l, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : l);
    }
}
