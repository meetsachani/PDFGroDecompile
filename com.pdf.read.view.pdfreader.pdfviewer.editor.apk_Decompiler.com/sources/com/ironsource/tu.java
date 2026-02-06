package com.ironsource;

import android.os.Handler;
import android.os.Message;
import com.ironsource.sdk.utils.IronSourceStorageUtils;

class tu implements Runnable {
    private final Handler a;

    /* renamed from: b  reason: collision with root package name */
    private final db f5263b;

    public tu(db dbVar, Handler handler) {
        this.f5263b = dbVar;
        this.a = handler;
    }

    public Message a() {
        return new Message();
    }

    public void run() {
        int b2;
        vh vhVar = new vh(this.f5263b.b().getParent(), this.f5263b.b().getName());
        Message a2 = a();
        a2.obj = vhVar;
        String a3 = a(vhVar.getParent());
        if (a3 == null) {
            b2 = 1020;
        } else {
            eb a4 = a(new db(vhVar, this.f5263b.e(), this.f5263b.a(), this.f5263b.c(), this.f5263b.f(), this.f5263b.d()), a3, 3).call();
            b2 = a4.b() == 200 ? f9.l : a4.b();
        }
        a2.what = b2;
        this.a.sendMessage(a2);
    }

    public zc a(db dbVar, String str, long j) {
        return new zc(dbVar, str, j);
    }

    public String a(String str) {
        return IronSourceStorageUtils.makeDir(str);
    }
}
