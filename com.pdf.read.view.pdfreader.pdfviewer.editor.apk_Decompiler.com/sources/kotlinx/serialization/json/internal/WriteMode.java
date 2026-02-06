package kotlinx.serialization.json.internal;

import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public enum WriteMode {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');
    
    public final char begin;
    public final char end;

    static {
        WriteMode[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
    }

    private WriteMode(char c, char c2) {
        this.begin = c;
        this.end = c2;
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }
}
