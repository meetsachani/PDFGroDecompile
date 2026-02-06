package coil.network;

import com.ironsource.dc;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.MediaType;

final class CacheResponse$contentType$2 extends Lambda implements Function0<MediaType> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CacheResponse$contentType$2(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final MediaType invoke() {
        String str = this.this$0.DxDJysLV5r().get(dc.K);
        if (str != null) {
            return MediaType.Companion.parse(str);
        }
        return null;
    }
}
