package io.ktor.http;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class CookieDateParser$parse$5 extends Lambda implements Function0<String> {
    public static final CookieDateParser$parse$5 INSTANCE = new CookieDateParser$parse$5();

    public CookieDateParser$parse$5() {
        super(0);
    }

    @NotNull
    public final String invoke() {
        return "year >= 1601";
    }
}
