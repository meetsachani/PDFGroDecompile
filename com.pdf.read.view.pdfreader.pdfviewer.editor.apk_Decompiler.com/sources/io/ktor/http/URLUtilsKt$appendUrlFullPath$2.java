package io.ktor.http;

import com.ironsource.dc;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class URLUtilsKt$appendUrlFullPath$2 extends Lambda implements Function1<Pair<? extends String, ? extends String>, CharSequence> {
    public static final URLUtilsKt$appendUrlFullPath$2 INSTANCE = new URLUtilsKt$appendUrlFullPath$2();

    public URLUtilsKt$appendUrlFullPath$2() {
        super(1);
    }

    @NotNull
    public final CharSequence invoke(@NotNull Pair<String, String> pair) {
        C8255OooO0o0.OooOOO0(pair, "it");
        String first = pair.getFirst();
        if (pair.getSecond() == null) {
            return first;
        }
        String valueOf = String.valueOf(pair.getSecond());
        return first + dc.T + valueOf;
    }
}
