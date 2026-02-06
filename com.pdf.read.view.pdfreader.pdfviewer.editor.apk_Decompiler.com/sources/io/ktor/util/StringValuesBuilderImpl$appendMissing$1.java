package io.ktor.util;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class StringValuesBuilderImpl$appendMissing$1 extends Lambda implements Function2<String, List<? extends String>, Unit> {
    final /* synthetic */ cWbN6pumKk this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StringValuesBuilderImpl$appendMissing$1(cWbN6pumKk cwbn6pumkk) {
        super(2);
        this.this$0 = cwbn6pumkk;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((String) obj, (List<String>) (List) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull String str, @NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(list, "values");
        this.this$0.R7N8DF4OVS(list, str);
    }
}
