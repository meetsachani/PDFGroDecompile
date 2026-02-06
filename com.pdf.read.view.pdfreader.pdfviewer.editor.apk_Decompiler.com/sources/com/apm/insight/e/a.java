package com.apm.insight.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.e;
import com.apm.insight.e.a.b;

public class a {
    private static volatile a a;

    /* renamed from: b  reason: collision with root package name */
    private b f3176b;
    private SQLiteDatabase c;

    private a() {
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private void b() {
        if (this.f3176b == null) {
            a(e.g());
        }
    }

    public final synchronized void a(Context context) {
        try {
            this.c = new b(context).getWritableDatabase();
        } catch (Throwable th) {
            com.apm.insight.a.b(th);
        }
        this.f3176b = new b();
    }

    public final synchronized void a(com.apm.insight.d.a aVar) {
        b();
        b bVar = this.f3176b;
        if (bVar != null) {
            bVar.a(this.c, aVar);
        }
    }

    public final synchronized boolean a(String str) {
        b();
        b bVar = this.f3176b;
        if (bVar == null) {
            return false;
        }
        return bVar.a(this.c, str);
    }
}
