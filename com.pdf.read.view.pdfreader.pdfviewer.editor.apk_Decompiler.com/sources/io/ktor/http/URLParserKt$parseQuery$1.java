package io.ktor.http;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class URLParserKt$parseQuery$1 extends Lambda implements Function2<String, List<? extends String>, Unit> {
    final /* synthetic */ R7N8DF4OVS $this_parseQuery;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public URLParserKt$parseQuery$1(R7N8DF4OVS r7n8df4ovs) {
        super(2);
        this.$this_parseQuery = r7n8df4ovs;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (List<String>) (List) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull String str, @NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(list, "values");
        this.$this_parseQuery.DxDJysLV5r().eyd3OXAZgV(list, str);
    }
}
