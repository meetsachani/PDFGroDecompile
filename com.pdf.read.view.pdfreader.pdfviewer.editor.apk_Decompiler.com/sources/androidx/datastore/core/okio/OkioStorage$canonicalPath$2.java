package androidx.datastore.core.okio;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oooOO.C8787OooOo;
import oOOO0O0O.oOo00oo0.C9913eyd3OXAZgV;

final class OkioStorage$canonicalPath$2 extends Lambda implements Function0<C8787OooOo> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OkioStorage$canonicalPath$2(Wja3o2vx62 wja3o2vx62) {
        super(0);
        this.this$0 = wja3o2vx62;
    }

    public final C8787OooOo invoke() {
        C8787OooOo oooOo = (C8787OooOo) this.this$0.producePath.invoke();
        oooOo.getClass();
        boolean z = C9913eyd3OXAZgV.cWbN6pumKk(oooOo) != -1;
        Wja3o2vx62 wja3o2vx62 = this.this$0;
        if (z) {
            return oooOo.DxDJysLV5r();
        }
        throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + wja3o2vx62.producePath + ", instead got " + oooOo).toString());
    }
}
