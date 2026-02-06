package io.ktor.http;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class CookieDateParser$parse$4 extends Lambda implements Function0<String> {
    public static final CookieDateParser$parse$4 INSTANCE = new CookieDateParser$parse$4();

    public CookieDateParser$parse$4() {
        super(0);
    }

    @NotNull
    public final String invoke() {
        return "day-of-month not in [1,31]";
    }
}
