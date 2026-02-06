package coil.network;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.CacheControl;

final class CacheResponse$cacheControl$2 extends Lambda implements Function0<CacheControl> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CacheResponse$cacheControl$2(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final CacheControl invoke() {
        return CacheControl.Companion.parse(this.this$0.DxDJysLV5r());
    }
}
