package oOOO0O0O.o0ooOoo;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o0ooO0OO.C6719OooOoO0;

/* renamed from: oOOO0O0O.o0ooOoo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6805eyd3OXAZgV {
    private static final String[] CHARCTERS_TO_BE_SHIFTED_LEFT_BY_1 = {"ি", "ে", "ৈ"};
    private final Map<Integer, int[]> cmap31;
    private final Map<String, C6719OooOoO0> glyphSubstitutionMap;

    public C6805eyd3OXAZgV(Map map, Map map2) {
        this.cmap31 = map;
        this.glyphSubstitutionMap = map2;
    }

    public final List HISPj7KHQ7() {
        return Arrays.asList(CHARCTERS_TO_BE_SHIFTED_LEFT_BY_1);
    }

    public final C6719OooOoO0 Wja3o2vx62(char c) {
        C6719OooOoO0 oooOoO0 = this.glyphSubstitutionMap.get(String.valueOf(c));
        if (oooOoO0 != null) {
            return oooOoO0;
        }
        int[] iArr = this.cmap31.get(Integer.valueOf(c));
        return new C6719OooOoO0(iArr[0], iArr[1], String.valueOf(c));
    }
}
