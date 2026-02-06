package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.utils.Logger;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class fb extends Handler {

    /* renamed from: b  reason: collision with root package name */
    private static final String f4756b = "DownloadHandler";
    rp a;

    public fb(Looper looper) {
        super(looper);
    }

    public void a() {
        this.a = null;
    }

    public void handleMessage(Message message) {
        rp rpVar = this.a;
        if (rpVar == null) {
            Logger.i(f4756b, "OnPreCacheCompletion listener is null, msg: " + message.toString());
            return;
        }
        try {
            int i = message.what;
            if (i != 1016) {
                this.a.a((vh) message.obj, new nh(i, sw.a(i)));
                return;
            }
            rpVar.a((vh) message.obj);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("handleMessage | Got exception: ", th);
            OyIbF7L6XB.append(th.getMessage());
            Logger.i(f4756b, OyIbF7L6XB.toString());
            IronLog.INTERNAL.error(th.toString());
        }
    }

    public void a(rp rpVar) {
        if (rpVar != null) {
            this.a = rpVar;
            return;
        }
        throw new IllegalArgumentException();
    }
}
