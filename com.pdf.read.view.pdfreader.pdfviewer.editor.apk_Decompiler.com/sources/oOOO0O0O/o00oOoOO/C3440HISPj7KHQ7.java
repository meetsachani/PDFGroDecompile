package oOOO0O0O.o00oooOO;

import android.net.Uri;
import android.widget.ImageView;
import com.applovin.impl.sdk.utils.ImageViewUtils;

/* renamed from: oOOO0O0O.o00oooOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3440HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ Uri o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ImageView o0000OOO;

    public /* synthetic */ C3440HISPj7KHQ7(Uri uri, ImageView imageView) {
        this.o0000OO0 = 1;
        this.o0000OO = uri;
        this.o0000OOO = imageView;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ImageViewUtils.b(this.o0000OOO, this.o0000OO);
                return;
            case 1:
                ImageViewUtils.a(this.o0000OO, this.o0000OOO);
                return;
            default:
                ImageViewUtils.setAndDownscaleBitmap(this.o0000OOO, this.o0000OO);
                return;
        }
    }

    public /* synthetic */ C3440HISPj7KHQ7(ImageView imageView, Uri uri, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = imageView;
        this.o0000OO = uri;
    }
}
