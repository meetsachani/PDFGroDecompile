package com.mbridge.msdk.foundation.same.directory;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.r0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class e {
    private static volatile e c;
    private final b a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<a> f5569b = new ArrayList<>();

    public static final class a {
        public File a;

        /* renamed from: b  reason: collision with root package name */
        public c f5570b;

        public a(c cVar, File file) {
            this.f5570b = cVar;
            this.a = file;
        }
    }

    private e(b bVar) {
        this.a = bVar;
    }

    public static File a(c cVar) {
        try {
            if (b() == null || b().f5569b == null || b().f5569b.isEmpty()) {
                return null;
            }
            Iterator<a> it2 = b().f5569b.iterator();
            while (it2.hasNext()) {
                a next = it2.next();
                if (next.f5570b.equals(cVar)) {
                    return next.a;
                }
            }
            return null;
        } catch (Throwable th) {
            o0.b("MBridgeDirManager", th.getMessage(), th);
            return null;
        }
    }

    public static String b(c cVar) {
        File a2 = a(cVar);
        if (a2 != null) {
            return a2.getAbsolutePath();
        }
        return null;
    }

    public static synchronized e b() {
        e eVar;
        synchronized (e.class) {
            try {
                if (c == null && c.m().d() != null) {
                    r0.a(c.m().d());
                }
                eVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public static synchronized void a(b bVar) {
        synchronized (e.class) {
            if (c == null) {
                c = new e(bVar);
            }
        }
    }

    public boolean a() {
        return a(this.a.a());
    }

    private boolean a(a aVar) {
        String str;
        a c2 = aVar.c();
        if (c2 == null) {
            str = aVar.b();
        } else {
            File a2 = a(c2.d());
            if (a2 == null) {
                return false;
            }
            str = a2.getAbsolutePath() + File.separator + aVar.b();
        }
        File file = new File(str);
        if (!(!file.exists() ? file.mkdirs() : true)) {
            return false;
        }
        this.f5569b.add(new a(aVar.d(), file));
        List<a> a3 = aVar.a();
        if (a3 != null) {
            for (a a4 : a3) {
                if (!a(a4)) {
                    return false;
                }
            }
        }
        return true;
    }
}
