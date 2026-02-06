package oOOO0O0O.oO00oO0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00oO0.o00000Oo  reason: case insensitive filesystem */
public final class C7490o00000Oo {
    @NotNull
    private final String description;
    private final boolean errorIsTerminal;
    private final boolean isRetryCode;

    public C7490o00000Oo(@NotNull String str, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(str, "description");
        this.description = str;
        this.errorIsTerminal = z;
        this.isRetryCode = z2;
    }

    public static /* synthetic */ C7490o00000Oo copy$default(C7490o00000Oo o00000oo, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = o00000oo.description;
        }
        if ((i & 2) != 0) {
            z = o00000oo.errorIsTerminal;
        }
        if ((i & 4) != 0) {
            z2 = o00000oo.isRetryCode;
        }
        return o00000oo.copy(str, z, z2);
    }

    @NotNull
    public final String component1() {
        return this.description;
    }

    public final boolean component2() {
        return this.errorIsTerminal;
    }

    public final boolean component3() {
        return this.isRetryCode;
    }

    @NotNull
    public final C7490o00000Oo copy(@NotNull String str, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(str, "description");
        return new C7490o00000Oo(str, z, z2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7490o00000Oo)) {
            return false;
        }
        C7490o00000Oo o00000oo = (C7490o00000Oo) obj;
        return C8255OooO0o0.OooO0o(this.description, o00000oo.description) && this.errorIsTerminal == o00000oo.errorIsTerminal && this.isRetryCode == o00000oo.isRetryCode;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final boolean getErrorIsTerminal() {
        return this.errorIsTerminal;
    }

    public int hashCode() {
        int hashCode = this.description.hashCode() * 31;
        boolean z = this.errorIsTerminal;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i = (hashCode + (z ? 1 : 0)) * 31;
        boolean z3 = this.isRetryCode;
        if (!z3) {
            z2 = z3;
        }
        return i + (z2 ? 1 : 0);
    }

    public final boolean isRetryCode() {
        return this.isRetryCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ErrorInfo(description=");
        sb.append(this.description);
        sb.append(", errorIsTerminal=");
        sb.append(this.errorIsTerminal);
        sb.append(", isRetryCode=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.isRetryCode, ')');
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7490o00000Oo(String str, boolean z, boolean z2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }
}
