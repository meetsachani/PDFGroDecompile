package io.ktor.http;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class CookieDateParser$parse$7 extends Lambda implements Function0<String> {
    public static final CookieDateParser$parse$7 INSTANCE = new CookieDateParser$parse$7();

    public CookieDateParser$parse$7() {
        super(0);
    }

    @NotNull
    public final String invoke() {
        return "minutes > 59";
    }
}
