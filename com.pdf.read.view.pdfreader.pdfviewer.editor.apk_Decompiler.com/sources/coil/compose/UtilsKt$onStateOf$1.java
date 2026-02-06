package coil.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0ooOO.C3467BsUTWEAMAI;
import oOOO0O0O.o0ooOO.C3468DxDJysLV5r;
import oOOO0O0O.o0ooOO.C3469HISPj7KHQ7;
import oOOO0O0O.o0ooOO.C3473Wja3o2vx62;
import oOOO0O0O.o0ooOO.C3475eyd3OXAZgV;

final class UtilsKt$onStateOf$1 extends Lambda implements Function1<C3467BsUTWEAMAI, Unit> {
    final /* synthetic */ Function1<C3473Wja3o2vx62, Unit> $onError;
    final /* synthetic */ Function1<C3475eyd3OXAZgV, Unit> $onLoading;
    final /* synthetic */ Function1<C3468DxDJysLV5r, Unit> $onSuccess;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UtilsKt$onStateOf$1(Function1<? super C3475eyd3OXAZgV, Unit> function1, Function1<? super C3468DxDJysLV5r, Unit> function12, Function1<? super C3473Wja3o2vx62, Unit> function13) {
        super(1);
        this.$onLoading = function1;
        this.$onSuccess = function12;
        this.$onError = function13;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C3467BsUTWEAMAI) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C3467BsUTWEAMAI bsUTWEAMAI) {
        if (bsUTWEAMAI instanceof C3475eyd3OXAZgV) {
            Function1<C3475eyd3OXAZgV, Unit> function1 = this.$onLoading;
            if (function1 != null) {
                function1.invoke(bsUTWEAMAI);
            }
        } else if (bsUTWEAMAI instanceof C3468DxDJysLV5r) {
            Function1<C3468DxDJysLV5r, Unit> function12 = this.$onSuccess;
            if (function12 != null) {
                function12.invoke(bsUTWEAMAI);
            }
        } else if (bsUTWEAMAI instanceof C3473Wja3o2vx62) {
            Function1<C3473Wja3o2vx62, Unit> function13 = this.$onError;
            if (function13 != null) {
                function13.invoke(bsUTWEAMAI);
            }
        } else {
            boolean z = bsUTWEAMAI instanceof C3469HISPj7KHQ7;
        }
    }
}
