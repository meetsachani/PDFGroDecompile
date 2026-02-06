package oOOO0O0O.o0O00O0o;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.InputStream;

public final class OooO0OO extends Wja3o2vx62 {
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooO0OO(AssetManager assetManager, String str, int i) {
        super(assetManager, str);
        this.o0000OO0 = i;
    }

    public final void DxDJysLV5r(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                ((AssetFileDescriptor) obj).close();
                return;
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    public final Class HISPj7KHQ7() {
        switch (this.o0000OO0) {
            case 0:
                return AssetFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    public final Object R7N8DF4OVS(AssetManager assetManager, String str) {
        switch (this.o0000OO0) {
            case 0:
                return assetManager.openFd(str);
            default:
                return assetManager.open(str);
        }
    }
}
