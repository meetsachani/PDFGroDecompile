package io.ktor.util;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0o0O.C7722OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class StringValuesKt$appendFiltered$1 extends Lambda implements Function2<String, List<? extends String>, Unit> {
    final /* synthetic */ boolean $keepEmpty;
    final /* synthetic */ Function2<String, String, Boolean> $predicate;
    final /* synthetic */ C7722OooO0Oo $this_appendFiltered;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StringValuesKt$appendFiltered$1(boolean z, C7722OooO0Oo oooO0Oo, Function2<? super String, ? super String, Boolean> function2) {
        super(2);
        this.$keepEmpty = z;
        this.$this_appendFiltered = oooO0Oo;
        this.$predicate = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (List<String>) (List) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull String str, @NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(list, "value");
        ArrayList arrayList = new ArrayList(list.size());
        Function2<String, String, Boolean> function2 = this.$predicate;
        for (Object next : list) {
            if (function2.invoke(str, (String) next).booleanValue()) {
                arrayList.add(next);
            }
        }
        if (this.$keepEmpty || (!arrayList.isEmpty())) {
            this.$this_appendFiltered.eyd3OXAZgV(arrayList, str);
        }
    }
}
