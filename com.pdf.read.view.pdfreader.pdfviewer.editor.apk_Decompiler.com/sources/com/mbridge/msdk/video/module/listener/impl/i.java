package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.video.module.listener.a;

public class i extends f {
    protected a a;

    public i(a aVar) {
        this.a = aVar;
    }

    public void a(int i, Object obj) {
        super.a(i, obj);
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(i, obj);
        }
    }
}
