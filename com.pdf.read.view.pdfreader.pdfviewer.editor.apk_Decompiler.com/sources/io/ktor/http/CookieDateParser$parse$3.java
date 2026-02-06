package io.ktor.http;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import org.jetbrains.annotations.NotNull;

final class CookieDateParser$parse$3 extends Lambda implements Function1<Character, Boolean> {
    public static final CookieDateParser$parse$3 INSTANCE = new CookieDateParser$parse$3();

    public CookieDateParser$parse$3() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(char c) {
        return Boolean.valueOf(C5505OooOOO0.o00oO0o(c));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Character) obj).charValue());
    }
}
