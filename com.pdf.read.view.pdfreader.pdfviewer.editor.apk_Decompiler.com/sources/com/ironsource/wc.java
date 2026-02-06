package com.ironsource;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.concurrent.ConcurrentHashMap;

public class wc extends Handler {
    private final ConcurrentHashMap<String, rp> a = new ConcurrentHashMap<>();

    public wc(Looper looper) {
        super(looper);
    }

    public void a(String str, rp rpVar) {
        if (str != null && rpVar != null) {
            this.a.put(str, rpVar);
        }
    }

    public void handleMessage(Message message) {
        try {
            vh vhVar = (vh) message.obj;
            String path = vhVar.getPath();
            rp rpVar = this.a.get(path);
            if (rpVar != null) {
                if (a(message.what)) {
                    rpVar.a(vhVar);
                } else {
                    int i = message.what;
                    rpVar.a(vhVar, new nh(i, sw.a(i)));
                }
                this.a.remove(path);
            }
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog.INTERNAL.error(th.toString());
        }
    }

    private boolean a(int i) {
        return i == 1016 || i == 1015;
    }
}
