package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.OooOOOo  reason: case insensitive filesystem */
public final class C7445OooOOOo {
    @NotNull
    public static final OooOOOO Companion = new OooOOOO((C8263OyIbF7L6XB) null);
    @Nullable
    private final String extraVast;
    @Nullable
    private final Boolean isEnabled;

    public C7445OooOOOo() {
        this((Boolean) null, (String) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7445OooOOOo copy$default(C7445OooOOOo oooOOOo, Boolean bool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = oooOOOo.isEnabled;
        }
        if ((i & 2) != 0) {
            str = oooOOOo.extraVast;
        }
        return oooOOOo.copy(bool, str);
    }

    public static /* synthetic */ void getExtraVast$annotations() {
    }

    public static /* synthetic */ void isEnabled$annotations() {
    }

    public static final void write$Self(@NotNull C7445OooOOOo oooOOOo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooOOOo, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || oooOOOo.isEnabled != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C8706cWbN6pumKk.HISPj7KHQ7, oooOOOo.isEnabled);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooOOOo.extraVast != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00O0O.HISPj7KHQ7, oooOOOo.extraVast);
        }
    }

    @Nullable
    public final Boolean component1() {
        return this.isEnabled;
    }

    @Nullable
    public final String component2() {
        return this.extraVast;
    }

    @NotNull
    public final C7445OooOOOo copy(@Nullable Boolean bool, @Nullable String str) {
        return new C7445OooOOOo(bool, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7445OooOOOo)) {
            return false;
        }
        C7445OooOOOo oooOOOo = (C7445OooOOOo) obj;
        return C8255OooO0o0.OooO0o(this.isEnabled, oooOOOo.isEnabled) && C8255OooO0o0.OooO0o(this.extraVast, oooOOOo.extraVast);
    }

    @Nullable
    public final String getExtraVast() {
        return this.extraVast;
    }

    public int hashCode() {
        Boolean bool = this.isEnabled;
        int i = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.extraVast;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    @Nullable
    public final Boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ViewAbilityInfo(isEnabled=");
        sb.append(this.isEnabled);
        sb.append(", extraVast=");
        return OooOOO0.OooO0OO(sb, this.extraVast, ')');
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7445OooOOOo(int i, Boolean bool, String str, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.isEnabled = null;
        } else {
            this.isEnabled = bool;
        }
        if ((i & 2) == 0) {
            this.extraVast = null;
        } else {
            this.extraVast = str;
        }
    }

    public C7445OooOOOo(@Nullable Boolean bool, @Nullable String str) {
        this.isEnabled = bool;
        this.extraVast = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7445OooOOOo(Boolean bool, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : str);
    }
}
