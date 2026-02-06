package kotlin.text;

import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOo00.R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public enum RegexOption implements R7N8DF4OVS {
    IGNORE_CASE(2, 0, 2, (int) null),
    MULTILINE(8, 0, 2, (int) null),
    LITERAL(16, 0, 2, (int) null),
    UNIX_LINES(1, 0, 2, (int) null),
    COMMENTS(4, 0, 2, (int) null),
    DOT_MATCHES_ALL(32, 0, 2, (int) null),
    CANON_EQ(128, 0, 2, (int) null);
    
    private final int mask;
    private final int value;

    static {
        RegexOption[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
    }

    private RegexOption(int i, int i2) {
        this.value = i;
        this.mask = i2;
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }

    public int getMask() {
        return this.mask;
    }

    public int getValue() {
        return this.value;
    }
}
