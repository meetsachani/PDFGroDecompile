package io.ktor.client.request.forms;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0ooO.C7738DxDJysLV5r;
import oOOO0O0O.oO0O0ooO.C7745cWbN6pumKk;
import org.jetbrains.annotations.NotNull;

public final class FormDslKt$append$2 extends Lambda implements Function0<C7745cWbN6pumKk> {
    final /* synthetic */ Function1<C7738DxDJysLV5r, Unit> $bodyBuilder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FormDslKt$append$2(Function1<? super C7738DxDJysLV5r, Unit> function1) {
        super(0);
        this.$bodyBuilder = function1;
    }

    @NotNull
    public final C7745cWbN6pumKk invoke() {
        Function1<C7738DxDJysLV5r, Unit> function1 = this.$bodyBuilder;
        C7738DxDJysLV5r dxDJysLV5r = new C7738DxDJysLV5r();
        try {
            function1.invoke(dxDJysLV5r);
            return dxDJysLV5r.o000000();
        } catch (Throwable th) {
            dxDJysLV5r.close();
            throw th;
        }
    }
}
