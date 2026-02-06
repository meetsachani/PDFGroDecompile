package io.ktor.util;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0o0O.DxDJysLV5r;
import oOOO0O0O.oO0O0o0O.OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class CaseInsensitiveMap$entries$1 extends Lambda implements Function1<Map.Entry<DxDJysLV5r, Object>, Map.Entry<String, Object>> {
    public static final CaseInsensitiveMap$entries$1 INSTANCE = new CaseInsensitiveMap$entries$1();

    public CaseInsensitiveMap$entries$1() {
        super(1);
    }

    @NotNull
    public final Map.Entry<String, Object> invoke(@NotNull Map.Entry<DxDJysLV5r, Object> entry) {
        C8255OooO0o0.OooOOO0(entry, "$this$$receiver");
        return new OooO00o(entry.getKey().HISPj7KHQ7(), entry.getValue());
    }
}
