package io.ktor.http;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class RangesSpecifier$isValid$1 extends Lambda implements Function1<String, Boolean> {
    public static final RangesSpecifier$isValid$1 INSTANCE = new RangesSpecifier$isValid$1();

    public RangesSpecifier$isValid$1() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "it");
        return Boolean.valueOf(str.equals(RangeUnits.Bytes.getUnitToken()));
    }
}
