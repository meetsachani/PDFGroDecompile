package oOOO0O0O.oO0ooO0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.DxDJysLV5r;
import kotlinx.serialization.json.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0.OooOO0  reason: case insensitive filesystem */
public final class C8631OooOO0 {
    @NotNull
    private final Map<String, Wja3o2vx62> content = new LinkedHashMap();

    public final DxDJysLV5r HISPj7KHQ7() {
        return new DxDJysLV5r(this.content);
    }

    public final Wja3o2vx62 Wja3o2vx62(String str, Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "element");
        return this.content.put(str, wja3o2vx62);
    }
}
