package com.facebook.internal;

import android.graphics.Bitmap;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.impl.t2;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.facebook.internal.ImageRequest;
import com.inmobi.media.C5810f5;
import com.inmobi.media.C6027u2;
import com.inmobi.media.X1;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class OooO0o implements Runnable {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo;
    public final /* synthetic */ Object o0000Oo0;

    public /* synthetic */ OooO0o(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OOo = obj2;
        this.o0000OO = z;
        this.o0000Oo0 = obj3;
        this.o0000Oo = obj4;
    }

    public final void run() {
        boolean z = this.o0000OO;
        Object obj = this.o0000OOo;
        Object obj2 = this.o0000OOO;
        Object obj3 = this.o0000Oo;
        Object obj4 = this.o0000Oo0;
        switch (this.o0000OO0) {
            case 0:
                ImageDownloader imageDownloader = ImageDownloader.INSTANCE;
                ImageRequest imageRequest = (ImageRequest) obj2;
                C8255OooO0o0.OooOOO0(imageRequest, "$request");
                ((ImageRequest.Callback) obj3).onCompleted(new ImageResponse(imageRequest, (Exception) obj, z, (Bitmap) obj4));
                return;
            case 1:
                ((MaxFullscreenAdImpl.b) obj2).a((MaxAd) obj, z, (t2) obj4, (MaxError) obj3);
                return;
            default:
                C6027u2.a((String) obj2, (Map) obj, z, (C5810f5) obj4, (X1) obj3);
                return;
        }
    }
}
