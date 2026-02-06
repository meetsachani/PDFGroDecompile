package io.ktor.util;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0O0o0O.DxDJysLV5r;
import oOOO0O0O.oO0O0o0O.OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class CaseInsensitiveMap$entries$2 extends Lambda implements Function1<Map.Entry<String, Object>, Map.Entry<DxDJysLV5r, Object>> {
    public static final CaseInsensitiveMap$entries$2 INSTANCE = new CaseInsensitiveMap$entries$2();

    public CaseInsensitiveMap$entries$2() {
        super(1);
    }

    @NotNull
    public final Map.Entry<DxDJysLV5r, Object> invoke(@NotNull Map.Entry<String, Object> entry) {
        C8255OooO0o0.OooOOO0(entry, "$this$$receiver");
        return new OooO00o(eyd3OXAZgV.OyIbF7L6XB(entry.getKey()), entry.getValue());
    }
}
