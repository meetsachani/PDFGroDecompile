package oOOO0O0O.oO0OO00O;

import kotlinx.serialization.json.BsUTWEAMAI;
import kotlinx.serialization.json.DxDJysLV5r;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0.C8636OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooO0o {
    @NotNull
    public static final OooO0o INSTANCE = new OooO0o();

    private OooO0o() {
    }

    @Nullable
    public final String getContentStringValue(@NotNull DxDJysLV5r dxDJysLV5r, @NotNull String str) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "json");
        C8255OooO0o0.OooOOO0(str, "key");
        try {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) C8190OooOoO0.HISPj7KHQ7(str, dxDJysLV5r);
            int i = C8636OyIbF7L6XB.HISPj7KHQ7;
            C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
            BsUTWEAMAI bsUTWEAMAI = wja3o2vx62 instanceof BsUTWEAMAI ? (BsUTWEAMAI) wja3o2vx62 : null;
            if (bsUTWEAMAI != null) {
                return bsUTWEAMAI.HISPj7KHQ7();
            }
            C8636OyIbF7L6XB.eyd3OXAZgV("JsonPrimitive", wja3o2vx62);
            throw null;
        } catch (Exception unused) {
            return null;
        }
    }
}
