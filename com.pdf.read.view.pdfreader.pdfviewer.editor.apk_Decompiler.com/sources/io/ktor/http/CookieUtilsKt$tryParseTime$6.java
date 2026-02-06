package io.ktor.http;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

public final class CookieUtilsKt$tryParseTime$6 extends Lambda implements Function1<Character, Boolean> {
    public static final CookieUtilsKt$tryParseTime$6 INSTANCE = new CookieUtilsKt$tryParseTime$6();

    public CookieUtilsKt$tryParseTime$6() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(char c) {
        boolean z = false;
        if (c >= 0 && c < 256) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Character) obj).charValue());
    }
}
