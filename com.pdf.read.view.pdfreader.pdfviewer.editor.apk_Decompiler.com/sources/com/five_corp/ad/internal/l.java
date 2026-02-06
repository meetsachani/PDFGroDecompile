package com.five_corp.ad.internal;

import com.five_corp.ad.FiveAdCustomLayoutEventListener;
import com.five_corp.ad.FiveAdNativeEventListener;
import oOOO0O0O.o0OO0Ooo.OooO0OO;
import oOOO0O0O.o0OO0Ooo.OyIbF7L6XB;
import oOOO0O0O.o0OO0o00.R7N8DF4OVS;

public interface l {
    static l a(FiveAdCustomLayoutEventListener fiveAdCustomLayoutEventListener, OyIbF7L6XB oyIbF7L6XB) {
        return new R7N8DF4OVS(fiveAdCustomLayoutEventListener, oyIbF7L6XB, 1);
    }

    void a();

    static l a(FiveAdNativeEventListener fiveAdNativeEventListener, OooO0OO oooO0OO) {
        return new R7N8DF4OVS(fiveAdNativeEventListener, oooO0OO, 0);
    }
}
