package com.facebook.internal;

import com.facebook.GraphRequest;
import com.facebook.GraphResponse;
import java.util.concurrent.CountDownLatch;

public final /* synthetic */ class OooOo00 implements GraphRequest.Callback {
    public final /* synthetic */ CountDownLatch DxDJysLV5r;
    public final /* synthetic */ String[] HISPj7KHQ7;
    public final /* synthetic */ int Wja3o2vx62;
    public final /* synthetic */ C3572OooOo0 eyd3OXAZgV;

    public /* synthetic */ OooOo00(String[] strArr, int i, C3572OooOo0 oooOo0, CountDownLatch countDownLatch) {
        this.HISPj7KHQ7 = strArr;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = oooOo0;
        this.DxDJysLV5r = countDownLatch;
    }

    public final void onCompleted(GraphResponse graphResponse) {
        C3572OooOo0.HISPj7KHQ7(this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, graphResponse);
    }
}
