package oOOO0O0O.o0OO0Ooo;

import android.graphics.Bitmap;
import android.util.Log;
import com.five_corp.ad.FiveAdNative$LoadImageCallback;

public final /* synthetic */ class OooO0O0 implements Runnable {
    public final /* synthetic */ FiveAdNative$LoadImageCallback o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooO0O0(FiveAdNative$LoadImageCallback fiveAdNative$LoadImageCallback, int i) {
        this.o0000OO0 = i;
        this.o0000OO = fiveAdNative$LoadImageCallback;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                Log.e("com.five_corp.ad.FiveAdNative", "You can use `loadIconImageAsync` after ad is loaded.");
                this.o0000OO.onImageLoad((Bitmap) null);
                return;
            case 1:
                this.o0000OO.onImageLoad((Bitmap) null);
                return;
            case 2:
                Log.e("com.five_corp.ad.FiveAdNative", "You can use `loadInformationIconImageAsync` after ad is loaded.");
                this.o0000OO.onImageLoad((Bitmap) null);
                return;
            default:
                this.o0000OO.onImageLoad((Bitmap) null);
                return;
        }
    }
}
