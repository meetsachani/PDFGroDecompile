package oOOO0O0O.oO00oO0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.DxDJysLV5r;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0ooO0.C8634OooOOO;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import oOOO0O0O.oO0ooO00.C8643DxDJysLV5r;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;

public final class OooOO0 extends C8634OooOOO {
    @NotNull
    public static final OooOO0 INSTANCE = new OooOO0();

    private OooOO0() {
        super(C8259OooOO0O.HISPj7KHQ7(new C8643DxDJysLV5r(o00O0O.HISPj7KHQ7)));
    }

    @NotNull
    public Wja3o2vx62 transformDeserialize(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        int i = C8636OyIbF7L6XB.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = wja3o2vx62 instanceof DxDJysLV5r ? (DxDJysLV5r) wja3o2vx62 : null;
        if (dxDJysLV5r != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : dxDJysLV5r.entrySet()) {
                if (!C8255OooO0o0.OooO0o((String) entry.getKey(), "moat")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return new DxDJysLV5r(linkedHashMap);
        }
        C8636OyIbF7L6XB.eyd3OXAZgV("JsonObject", wja3o2vx62);
        throw null;
    }
}
