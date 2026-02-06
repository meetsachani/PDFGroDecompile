package com.mbridge.msdk.video.bt.module.orglistener;

import com.mbridge.msdk.foundation.same.report.metrics.c;
import com.mbridge.msdk.video.bt.module.MBTempContainer;

public class e extends MBTempContainer.k.a {

    /* renamed from: b  reason: collision with root package name */
    private h f6058b;
    private c c;

    public e(c cVar, h hVar) {
        this.f6058b = hVar;
        this.c = cVar;
    }

    public void onError(String str) {
        super.onError(str);
        h hVar = this.f6058b;
        if (hVar != null) {
            hVar.a(this.c, str);
        }
    }
}
