package io.ktor.http;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

public final class CookieUtilsKt$tryParseTime$1 extends Lambda implements Function1<Character, Boolean> {
    public static final CookieUtilsKt$tryParseTime$1 INSTANCE = new CookieUtilsKt$tryParseTime$1();

    public CookieUtilsKt$tryParseTime$1() {
        super(1);
    }

    @NotNull
    public final Boolean invoke(char c) {
        return Boolean.valueOf(c == ':');
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Character) obj).charValue());
    }
}
