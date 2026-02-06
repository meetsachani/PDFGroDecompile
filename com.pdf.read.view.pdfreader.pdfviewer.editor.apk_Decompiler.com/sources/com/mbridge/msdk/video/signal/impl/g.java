package com.mbridge.msdk.video.signal.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.video.signal.i;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class g implements i {
    public void a(String str) {
        C5436HISPj7KHQ7.OooO("setOrientation,landscape=", str, "js");
    }

    public String b() {
        o0.a("js", "getEndScreenInfo");
        return JsonUtils.EMPTY_JSON;
    }

    public void handlerPlayableException(String str) {
        C5436HISPj7KHQ7.OooO("handlerPlayableException，msg=", str, "js");
    }

    public void notifyCloseBtn(int i) {
        o0.a("js", "notifyCloseBtn,state=" + i);
    }

    public void toggleCloseBtn(int i) {
        o0.a("js", "toggleCloseBtn,state=" + i);
    }

    public void triggerCloseBtn(String str) {
        C5436HISPj7KHQ7.OooO("triggerCloseBtn,state=", str, "js");
    }
}
