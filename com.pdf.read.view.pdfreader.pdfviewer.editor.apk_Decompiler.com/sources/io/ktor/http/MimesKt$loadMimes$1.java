package io.ktor.http;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MimesKt$loadMimes$1 extends Lambda implements Function1<String, Pair<? extends String, ? extends DxDJysLV5r>> {
    public static final MimesKt$loadMimes$1 INSTANCE = new MimesKt$loadMimes$1();

    public MimesKt$loadMimes$1() {
        super(1);
    }

    @Nullable
    public final Pair<String, DxDJysLV5r> invoke(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "it");
        String obj = OooOO0.o0000ooO(str).toString();
        if (obj.length() == 0) {
            return null;
        }
        int o00000OO = OooOO0.o00000OO(obj, ',', 0, false, 6);
        String substring = obj.substring(0, o00000OO);
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String substring2 = obj.substring(o00000OO + 1);
        C8255OooO0o0.OooOO0o(substring2, "this as java.lang.String).substring(startIndex)");
        String OooOo0O = eyd3OXAZgV.OooOo0O(OooOO0.o0000oO(substring, "."));
        int i = DxDJysLV5r.HISPj7KHQ7;
        try {
            int i2 = DxDJysLV5r.HISPj7KHQ7;
            return new Pair<>(OooOo0O, C3595DxDJysLV5r.Oooo0o0(substring2));
        } catch (Throwable th) {
            throw new IllegalArgumentException("Failed to parse ".concat(substring2), th);
        }
    }
}
