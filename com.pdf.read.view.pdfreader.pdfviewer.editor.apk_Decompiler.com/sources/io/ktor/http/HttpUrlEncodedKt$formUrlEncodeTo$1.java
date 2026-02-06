package io.ktor.http;

import com.ironsource.dc;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class HttpUrlEncodedKt$formUrlEncodeTo$1 extends Lambda implements Function1<Pair<? extends String, ? extends String>, CharSequence> {
    public static final HttpUrlEncodedKt$formUrlEncodeTo$1 INSTANCE = new HttpUrlEncodedKt$formUrlEncodeTo$1();

    public HttpUrlEncodedKt$formUrlEncodeTo$1() {
        super(1);
    }

    @NotNull
    public final CharSequence invoke(@NotNull Pair<String, String> pair) {
        C8255OooO0o0.OooOOO0(pair, "it");
        String OyIbF7L6XB = HISPj7KHQ7.OyIbF7L6XB(pair.getFirst(), true);
        if (pair.getSecond() == null) {
            return OyIbF7L6XB;
        }
        String OyIbF7L6XB2 = HISPj7KHQ7.OyIbF7L6XB(String.valueOf(pair.getSecond()), true);
        return OyIbF7L6XB + dc.T + OyIbF7L6XB2;
    }
}
