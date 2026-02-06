package oOOO0O0O.o00o0O0;

import java.util.HashMap;
import oOOO0O0O.OoooOo0.C0769DxDJysLV5r;

/* renamed from: oOOO0O0O.o00o0O0.OooO0oo  reason: case insensitive filesystem */
public final class C2776OooO0oo {
    private final C0769DxDJysLV5r splitRules = new C0769DxDJysLV5r(0);
    private final HashMap<String, C2774OooO0o0> tagRuleMap = new HashMap<>();

    public static void HISPj7KHQ7(C2776OooO0oo oooO0oo, C2782eyd3OXAZgV eyd3oxazgv) {
        oooO0oo.getClass();
        if (!oooO0oo.splitRules.contains(eyd3oxazgv)) {
            String HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
            if (HISPj7KHQ7 == null) {
                oooO0oo.splitRules.add(eyd3oxazgv);
            } else if (oooO0oo.tagRuleMap.containsKey(HISPj7KHQ7)) {
                oooO0oo.splitRules.remove(oooO0oo.tagRuleMap.get(HISPj7KHQ7));
                oooO0oo.tagRuleMap.put(HISPj7KHQ7, eyd3oxazgv);
                oooO0oo.splitRules.add(eyd3oxazgv);
            } else {
                oooO0oo.tagRuleMap.put(HISPj7KHQ7, eyd3oxazgv);
                oooO0oo.splitRules.add(eyd3oxazgv);
            }
        }
    }

    public final boolean Wja3o2vx62(C2782eyd3OXAZgV eyd3oxazgv) {
        return this.splitRules.contains(eyd3oxazgv);
    }

    public final C0769DxDJysLV5r eyd3OXAZgV() {
        return this.splitRules;
    }
}
