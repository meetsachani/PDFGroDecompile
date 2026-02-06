package oOOO0O0O.oO0O0Oo0;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 {
    private final int groupsCount;
    @NotNull
    private final String regex;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HISPj7KHQ7(String str, int i, int i2) {
        this(str, (i2 & 2) != 0 ? 0 : i, false);
    }

    public final int HISPj7KHQ7() {
        return this.groupsCount;
    }

    public final String Wja3o2vx62() {
        return this.regex;
    }

    public HISPj7KHQ7(String str, int i, boolean z) {
        C8255OooO0o0.OooOOO0(str, "regexRaw");
        this.regex = z ? OooOOO0.eyd3OXAZgV(')', "(", str) : str;
        this.groupsCount = z ? i + 1 : i;
    }
}
