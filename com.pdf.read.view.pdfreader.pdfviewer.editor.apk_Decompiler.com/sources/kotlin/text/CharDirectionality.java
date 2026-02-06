package kotlin.text;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.HISPj7KHQ7;
import oOOO0O0O.o0ooooO0.C7139DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oO0o0.C8242HISPj7KHQ7;
import oOOO0O0O.oO0oOo00.C8338Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public enum CharDirectionality {
    UNDEFINED(-1),
    LEFT_TO_RIGHT(0),
    RIGHT_TO_LEFT(1),
    RIGHT_TO_LEFT_ARABIC(2),
    EUROPEAN_NUMBER(3),
    EUROPEAN_NUMBER_SEPARATOR(4),
    EUROPEAN_NUMBER_TERMINATOR(5),
    ARABIC_NUMBER(6),
    COMMON_NUMBER_SEPARATOR(7),
    NONSPACING_MARK(8),
    BOUNDARY_NEUTRAL(9),
    PARAGRAPH_SEPARATOR(10),
    SEGMENT_SEPARATOR(11),
    WHITESPACE(12),
    OTHER_NEUTRALS(13),
    LEFT_TO_RIGHT_EMBEDDING(14),
    LEFT_TO_RIGHT_OVERRIDE(15),
    RIGHT_TO_LEFT_EMBEDDING(16),
    RIGHT_TO_LEFT_OVERRIDE(17),
    POP_DIRECTIONAL_FORMAT(18);
    
    @NotNull
    public static final C8338Wja3o2vx62 Companion = null;
    /* access modifiers changed from: private */
    @NotNull
    public static final C8218SJowARcXwM directionalityMap$delegate = null;
    private final int value;

    /* JADX WARNING: type inference failed for: r0v22, types: [oOOO0O0O.oO0oOo00.Wja3o2vx62, java.lang.Object] */
    static {
        CharDirectionality[] $values;
        $ENTRIES = HISPj7KHQ7.HISPj7KHQ7($values);
        Companion = new Object();
        directionalityMap$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new C7139DxDJysLV5r(24));
    }

    private CharDirectionality(int i) {
        this.value = i;
    }

    /* access modifiers changed from: private */
    public static final Map directionalityMap_delegate$lambda$1() {
        C8242HISPj7KHQ7 entries = getEntries();
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(entries, 10));
        if (Wja3o2vx62 < 16) {
            Wja3o2vx62 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62);
        for (Object next : entries) {
            linkedHashMap.put(Integer.valueOf(((CharDirectionality) next).value), next);
        }
        return linkedHashMap;
    }

    @NotNull
    public static C8242HISPj7KHQ7 getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
