package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.video.module.listener.a;

public class f implements a {
    public void a(int i, Object obj) {
        o0.b("NotifyListener", "onNotify,type=" + i + ",pt=" + obj);
    }
}
