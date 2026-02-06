package com.ironsource;

import android.os.Handler;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class gb implements wf {
    private static final int e = 5;
    private static gb f;
    private fb a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f4793b;
    private Thread c;
    private final String d;

    private gb(String str, pg pgVar, JSONObject jSONObject) {
        this.d = str;
        this.a = new fb(pgVar.a());
        this.f4793b = jSONObject;
        IronSourceStorageUtils.deleteFolder(b());
        IronSourceStorageUtils.makeDir(b());
    }

    public static synchronized gb a(String str, pg pgVar, JSONObject jSONObject) {
        gb gbVar;
        synchronized (gb.class) {
            try {
                if (f == null) {
                    f = new gb(str, pgVar, jSONObject);
                }
                gbVar = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gbVar;
    }

    private String b() {
        return IronSourceStorageUtils.buildAbsolutePathToDirInCache(this.d, f9.D);
    }

    public boolean c() {
        Thread thread = this.c;
        return thread != null && thread.isAlive();
    }

    public synchronized void d() {
        f = null;
        fb fbVar = this.a;
        if (fbVar != null) {
            fbVar.a();
            this.a = null;
        }
    }

    private Thread b(vh vhVar, String str, int i, int i2, Handler handler) {
        if (i <= 0) {
            i = this.f4793b.optInt("connectionTimeout", 5);
        }
        if (i2 <= 0) {
            i2 = this.f4793b.optInt("readTimeout", 5);
        }
        boolean optBoolean = this.f4793b.optBoolean(f9.H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return a(new db(vhVar, str, (int) timeUnit.toMillis((long) i), (int) timeUnit.toMillis((long) i2), optBoolean, b()), handler);
    }

    public String a() {
        return this.d;
    }

    private Thread a(db dbVar, Handler handler) {
        return new Thread(new tu(dbVar, handler));
    }

    public void a(rp rpVar) {
        this.a.a(rpVar);
    }

    public void a(vh vhVar, String str) {
        int optInt = this.f4793b.optInt("connectionTimeout", 5);
        int optInt2 = this.f4793b.optInt("readTimeout", 5);
        boolean optBoolean = this.f4793b.optBoolean(f9.H, false);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Thread a2 = a(new db(vhVar, str, (int) timeUnit.toMillis((long) optInt), (int) timeUnit.toMillis((long) optInt2), optBoolean, b()), (Handler) this.a);
        this.c = a2;
        a2.start();
    }

    public void a(vh vhVar, String str, int i, int i2) {
        b(vhVar, str, i, i2, this.a).start();
    }

    public void a(vh vhVar, String str, int i, int i2, Handler handler) {
        b(vhVar, str, i, i2, handler).start();
    }
}
