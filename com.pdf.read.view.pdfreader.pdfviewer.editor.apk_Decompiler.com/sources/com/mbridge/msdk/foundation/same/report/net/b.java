package com.mbridge.msdk.foundation.same.report.net;

import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.exception.a;
import com.mbridge.msdk.foundation.tools.o0;

public abstract class b extends c<String> {
    private static final String a = "b";

    public abstract void a(String str);

    public abstract void b(String str);

    public void onError(a aVar) {
        String str = a;
        o0.b(str, "errorCode = " + aVar.a);
        a(com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    public void onSuccess(e<String> eVar) {
        if (eVar != null) {
            b((String) eVar.c);
        }
    }
}
