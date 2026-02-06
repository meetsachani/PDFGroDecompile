package androidx.window.embedding;

import android.os.Build;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00o0O0.OooO0o;
import oOOO0O0O.o00o0O0.OooOOOO;

final class ExtensionEmbeddingBackend$splitSupportStatus$2 extends Lambda implements Function0<OooOOOO> {
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExtensionEmbeddingBackend$splitSupportStatus$2(DxDJysLV5r dxDJysLV5r) {
        super(0);
        this.this$0 = dxDJysLV5r;
    }

    public final OooOOOO invoke() {
        if (!DxDJysLV5r.HISPj7KHQ7(this.this$0)) {
            return OooOOOO.Wja3o2vx62;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return OooO0o.HISPj7KHQ7.HISPj7KHQ7(this.this$0.applicationContext);
        }
        return OooOOOO.HISPj7KHQ7;
    }
}
