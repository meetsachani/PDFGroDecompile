package io.ktor.websocket;

import com.ironsource.dc;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8302SJowARcXwM;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

final class WebSocketExtensionHeader$parseParameters$1 extends Lambda implements Function1<String, Pair<? extends String, ? extends String>> {
    public static final WebSocketExtensionHeader$parseParameters$1 INSTANCE = new WebSocketExtensionHeader$parseParameters$1();

    public WebSocketExtensionHeader$parseParameters$1() {
        super(1);
    }

    @NotNull
    public final Pair<String, String> invoke(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "it");
        int o00000OO = OooOO0.o00000OO(str, dc.T, 0, false, 6);
        String str2 = "";
        if (o00000OO < 0) {
            return new Pair<>(str, str2);
        }
        C8302SJowARcXwM o0000oo = C6676OooO0o.o0000oo(0, o00000OO);
        C8255OooO0o0.OooOOO0(o0000oo, "range");
        String substring = str.substring(o0000oo.OooO0O0().intValue(), o0000oo.OooO00o().intValue() + 1);
        C8255OooO0o0.OooOO0o(substring, "substring(...)");
        int i = o00000OO + 1;
        if (i < str.length()) {
            str2 = str.substring(i);
            C8255OooO0o0.OooOO0o(str2, "this as java.lang.String).substring(startIndex)");
        }
        return new Pair<>(substring, str2);
    }
}
