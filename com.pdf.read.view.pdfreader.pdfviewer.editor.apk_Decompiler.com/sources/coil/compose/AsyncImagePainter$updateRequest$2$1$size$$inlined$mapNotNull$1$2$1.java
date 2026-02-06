package coil.compose;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "coil.compose.AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2", f = "AsyncImagePainter.kt", l = {225}, m = "emit")
public final class AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AsyncImagePainter$updateRequest$2$1$size$$inlined$mapNotNull$1$2$1(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = dxDJysLV5r;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Object) null, this);
    }
}
