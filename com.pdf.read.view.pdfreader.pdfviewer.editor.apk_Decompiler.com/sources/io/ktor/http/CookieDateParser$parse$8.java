package io.ktor.http;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class CookieDateParser$parse$8 extends Lambda implements Function0<String> {
    public static final CookieDateParser$parse$8 INSTANCE = new CookieDateParser$parse$8();

    public CookieDateParser$parse$8() {
        super(0);
    }

    @NotNull
    public final String invoke() {
        return "seconds > 59";
    }
}
