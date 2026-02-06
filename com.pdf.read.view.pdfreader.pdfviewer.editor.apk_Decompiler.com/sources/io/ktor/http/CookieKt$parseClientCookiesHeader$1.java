package io.ktor.http;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8331OooO0o0;
import oOOO0O0O.oO0oOo00.OooO00o;
import oOOO0O0O.oO0oOo00.OooO0OO;
import oOOO0O0O.oO0oOo00.OooO0o;
import org.jetbrains.annotations.NotNull;

final class CookieKt$parseClientCookiesHeader$1 extends Lambda implements Function1<OooO0OO, Pair<? extends String, ? extends String>> {
    public static final CookieKt$parseClientCookiesHeader$1 INSTANCE = new CookieKt$parseClientCookiesHeader$1();

    public CookieKt$parseClientCookiesHeader$1() {
        super(1);
    }

    @NotNull
    public final Pair<String, String> invoke(@NotNull OooO0OO oooO0OO) {
        String str;
        String HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(oooO0OO, "it");
        OooO0o oooO0o = (OooO0o) oooO0OO;
        OooO00o HISPj7KHQ72 = ((C8331OooO0o0) oooO0o.eyd3OXAZgV()).HISPj7KHQ7(2);
        String str2 = "";
        if (HISPj7KHQ72 == null || (str = HISPj7KHQ72.HISPj7KHQ7()) == null) {
            str = str2;
        }
        OooO00o HISPj7KHQ73 = ((C8331OooO0o0) oooO0o.eyd3OXAZgV()).HISPj7KHQ7(4);
        if (!(HISPj7KHQ73 == null || (HISPj7KHQ7 = HISPj7KHQ73.HISPj7KHQ7()) == null)) {
            str2 = HISPj7KHQ7;
        }
        return new Pair<>(str, str2);
    }
}
