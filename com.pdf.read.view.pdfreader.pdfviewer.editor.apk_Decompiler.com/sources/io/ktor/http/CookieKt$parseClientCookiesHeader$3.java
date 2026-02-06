package io.ktor.http;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

final class CookieKt$parseClientCookiesHeader$3 extends Lambda implements Function1<Pair<? extends String, ? extends String>, Pair<? extends String, ? extends String>> {
    public static final CookieKt$parseClientCookiesHeader$3 INSTANCE = new CookieKt$parseClientCookiesHeader$3();

    public CookieKt$parseClientCookiesHeader$3() {
        super(1);
    }

    @NotNull
    public final Pair<String, String> invoke(@NotNull Pair<String, String> pair) {
        C8255OooO0o0.OooOOO0(pair, "cookie");
        return (!C8337OooOOo0.o0ooOOo(pair.getSecond(), "\"", false) || !C8337OooOOo0.o00O0O(pair.getSecond(), "\"", false)) ? pair : Pair.copy$default(pair, (Object) null, OooOO0.o0000O0O(pair.getSecond()), 1, (Object) null);
    }
}
