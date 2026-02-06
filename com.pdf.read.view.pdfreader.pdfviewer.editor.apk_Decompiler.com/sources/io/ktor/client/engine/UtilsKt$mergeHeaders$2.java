package io.ktor.client.engine;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class UtilsKt$mergeHeaders$2 extends Lambda implements Function2<String, List<? extends String>, Unit> {
    final /* synthetic */ Function2<String, String, Unit> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UtilsKt$mergeHeaders$2(Function2<? super String, ? super String, Unit> function2) {
        super(2);
        this.$block = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (List<String>) (List) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull String str, @NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(list, "values");
        if (C8255OooO0o0.OooO0o(OooOO0.cWbN6pumKk(), str) || C8255OooO0o0.OooO0o(OooOO0.OyIbF7L6XB(), str)) {
            return;
        }
        if (eyd3OXAZgV.DATE_HEADERS.contains(str)) {
            Function2<String, String, Unit> function2 = this.$block;
            for (String invoke : list) {
                function2.invoke(str, invoke);
            }
            return;
        }
        this.$block.invoke(str, oOOO0O0O.oO0oO0.OooOO0.o0000O0O(list, C8255OooO0o0.OooO0o(OooOO0.OooO00o(), str) ? "; " : ",", (String) null, (String) null, (Function1) null, 62));
    }
}
