package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.C8706cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.OooOOoo  reason: case insensitive filesystem */
public final class C7448OooOOoo {
    @NotNull
    public static final C7446OooOOo Companion = new C7446OooOOo((C8263OyIbF7L6XB) null);
    @Nullable
    private final Boolean allowFileAccessFromFileUrls;
    @Nullable
    private final Boolean allowUniversalAccessFromFileUrls;

    public C7448OooOOoo() {
        this((Boolean) null, (Boolean) null, 3, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7448OooOOoo copy$default(C7448OooOOoo oooOOoo, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = oooOOoo.allowFileAccessFromFileUrls;
        }
        if ((i & 2) != 0) {
            bool2 = oooOOoo.allowUniversalAccessFromFileUrls;
        }
        return oooOOoo.copy(bool, bool2);
    }

    public static /* synthetic */ void getAllowFileAccessFromFileUrls$annotations() {
    }

    public static /* synthetic */ void getAllowUniversalAccessFromFileUrls$annotations() {
    }

    public static final void write$Self(@NotNull C7448OooOOoo oooOOoo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooOOoo, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || oooOOoo.allowFileAccessFromFileUrls != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, C8706cWbN6pumKk.HISPj7KHQ7, oooOOoo.allowFileAccessFromFileUrls);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooOOoo.allowUniversalAccessFromFileUrls != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, C8706cWbN6pumKk.HISPj7KHQ7, oooOOoo.allowUniversalAccessFromFileUrls);
        }
    }

    @Nullable
    public final Boolean component1() {
        return this.allowFileAccessFromFileUrls;
    }

    @Nullable
    public final Boolean component2() {
        return this.allowUniversalAccessFromFileUrls;
    }

    @NotNull
    public final C7448OooOOoo copy(@Nullable Boolean bool, @Nullable Boolean bool2) {
        return new C7448OooOOoo(bool, bool2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7448OooOOoo)) {
            return false;
        }
        C7448OooOOoo oooOOoo = (C7448OooOOoo) obj;
        return C8255OooO0o0.OooO0o(this.allowFileAccessFromFileUrls, oooOOoo.allowFileAccessFromFileUrls) && C8255OooO0o0.OooO0o(this.allowUniversalAccessFromFileUrls, oooOOoo.allowUniversalAccessFromFileUrls);
    }

    @Nullable
    public final Boolean getAllowFileAccessFromFileUrls() {
        return this.allowFileAccessFromFileUrls;
    }

    @Nullable
    public final Boolean getAllowUniversalAccessFromFileUrls() {
        return this.allowUniversalAccessFromFileUrls;
    }

    public int hashCode() {
        Boolean bool = this.allowFileAccessFromFileUrls;
        int i = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.allowUniversalAccessFromFileUrls;
        if (bool2 != null) {
            i = bool2.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        return "WebViewSettings(allowFileAccessFromFileUrls=" + this.allowFileAccessFromFileUrls + ", allowUniversalAccessFromFileUrls=" + this.allowUniversalAccessFromFileUrls + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7448OooOOoo(int i, Boolean bool, Boolean bool2, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.allowFileAccessFromFileUrls = null;
        } else {
            this.allowFileAccessFromFileUrls = bool;
        }
        if ((i & 2) == 0) {
            this.allowUniversalAccessFromFileUrls = null;
        } else {
            this.allowUniversalAccessFromFileUrls = bool2;
        }
    }

    public C7448OooOOoo(@Nullable Boolean bool, @Nullable Boolean bool2) {
        this.allowFileAccessFromFileUrls = bool;
        this.allowUniversalAccessFromFileUrls = bool2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7448OooOOoo(Boolean bool, Boolean bool2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : bool2);
    }
}
