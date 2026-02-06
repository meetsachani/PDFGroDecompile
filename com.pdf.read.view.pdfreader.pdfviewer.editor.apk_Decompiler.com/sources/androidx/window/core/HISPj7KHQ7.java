package androidx.window.core;

import com.ironsource.mediationsdk.logger.IronSourceError;
import java.math.BigInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;

public final class HISPj7KHQ7 implements Comparable {
    private static final HISPj7KHQ7 CURRENT;
    private static final HISPj7KHQ7 UNKNOWN = new HISPj7KHQ7(0, 0);
    private static final HISPj7KHQ7 VERSION_0_1 = new HISPj7KHQ7(0, 1);
    private static final HISPj7KHQ7 VERSION_1_0;
    private static final String VERSION_PATTERN_STRING = "(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?";
    private final C8218SJowARcXwM bigInteger$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new Version$bigInteger$2(this));
    private final String description = "";
    private final int major;
    private final int minor;
    private final int patch = 0;

    static {
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(1, 0);
        VERSION_1_0 = hISPj7KHQ7;
        CURRENT = hISPj7KHQ7;
    }

    public HISPj7KHQ7(int i, int i2) {
        this.major = i;
        this.minor = i2;
    }

    public final int HISPj7KHQ7() {
        return this.major;
    }

    public final int Wja3o2vx62() {
        return this.minor;
    }

    public final int compareTo(Object obj) {
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "other");
        Object value = this.bigInteger$delegate.getValue();
        C8255OooO0o0.OooOO0o(value, "<get-bigInteger>(...)");
        Object value2 = hISPj7KHQ7.bigInteger$delegate.getValue();
        C8255OooO0o0.OooOO0o(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        return this.major == hISPj7KHQ7.major && this.minor == hISPj7KHQ7.minor && this.patch == hISPj7KHQ7.patch;
    }

    public final int eyd3OXAZgV() {
        return this.patch;
    }

    public final int hashCode() {
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.major) * 31) + this.minor) * 31) + this.patch;
    }

    public final String toString() {
        String str;
        if (!OooOO0.o0000Ooo(this.description)) {
            str = "-" + this.description;
        } else {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.major);
        sb.append('.');
        sb.append(this.minor);
        sb.append('.');
        return C2371HISPj7KHQ7.OooO0o0(sb, this.patch, str);
    }
}
