package com.mbridge.msdk.mbbanner.common.manager;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.report.metrics.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbbanner.common.listener.d;
import com.mbridge.msdk.out.MBridgeIds;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class a {
    /* access modifiers changed from: private */
    public static final String g = "a";
    private static volatile a h;
    private Context a = c.m().d();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public com.mbridge.msdk.mbbanner.common.util.a f5678b = new com.mbridge.msdk.mbbanner.common.util.a();
    private Map<String, com.mbridge.msdk.mbbanner.common.data.b> c = new ConcurrentHashMap();
    /* access modifiers changed from: private */
    public Map<String, Boolean> d = new ConcurrentHashMap();
    private Map<String, Handler> e = new ConcurrentHashMap();
    /* access modifiers changed from: private */
    public Map<String, Integer> f = new ConcurrentHashMap();

    /* renamed from: com.mbridge.msdk.mbbanner.common.manager.a$a  reason: collision with other inner class name */
    public class C0186a implements d {
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.data.a a;

        public C0186a(com.mbridge.msdk.mbbanner.common.data.a aVar) {
            this.a = aVar;
        }

        public void a(String str) {
            synchronized (a.b()) {
                this.a.a("");
                a.this.d.put(str, Boolean.FALSE);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MBridgeIds f5680b;
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.listener.b c;
        final /* synthetic */ String d;
        final /* synthetic */ com.mbridge.msdk.mbbanner.common.data.a e;

        public b(String str, MBridgeIds mBridgeIds, com.mbridge.msdk.mbbanner.common.listener.b bVar, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar) {
            this.a = str;
            this.f5680b = mBridgeIds;
            this.c = bVar;
            this.d = str2;
            this.e = aVar;
        }

        public void run() {
            Boolean bool;
            if (a.this.d == null || !a.this.d.containsKey(this.a) || (bool = (Boolean) a.this.d.get(this.a)) == null || !bool.booleanValue()) {
                if (a.this.f.containsKey(this.a)) {
                    Integer num = (Integer) a.this.f.get(this.a);
                    int intValue = num != null ? num.intValue() : 0;
                    if (intValue == 2 || intValue == 4) {
                        String a2 = a.g;
                        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(intValue, "doUnitRotation: autoRotationStatus=", " && unitId=");
                        OooOO0.append(this.a);
                        o0.b(a2, OooOO0.toString());
                        if (a.this.f5678b != null) {
                            com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(880026);
                            bVar.a(this.f5680b);
                            a.this.f5678b.a(this.c, bVar);
                            return;
                        }
                        return;
                    }
                }
                a.this.b(this.d, this.a, this.e, this.c);
            }
        }
    }

    private a() {
    }

    public static a b() {
        if (h == null) {
            synchronized (a.class) {
                try {
                    if (h == null) {
                        h = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return h;
    }

    public void c() {
        Map<String, com.mbridge.msdk.mbbanner.common.data.b> map = this.c;
        if (map != null) {
            map.clear();
        }
        Map<String, Boolean> map2 = this.d;
        if (map2 != null) {
            map2.clear();
        }
        Map<String, Handler> map3 = this.e;
        if (map3 != null) {
            for (Map.Entry next : map3.entrySet()) {
                if (next.getValue() != null) {
                    ((Handler) next.getValue()).removeCallbacksAndMessages((Object) null);
                }
            }
            this.e.clear();
        }
        Map<String, Integer> map4 = this.f;
        if (map4 != null) {
            map4.clear();
        }
    }

    private com.mbridge.msdk.mbbanner.common.data.b a(String str) {
        if (this.c.containsKey(str)) {
            return this.c.get(str);
        }
        l e2 = h.b().e(c.m().b(), str);
        if (e2 == null) {
            e2 = l.i(str);
        }
        com.mbridge.msdk.mbbanner.common.data.b bVar = new com.mbridge.msdk.mbbanner.common.data.b(str, "", 0, e2.y());
        this.c.put(str, bVar);
        return bVar;
    }

    public void b(String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.b bVar) {
        Boolean bool;
        MBridgeIds mBridgeIds = new MBridgeIds(str, str2);
        String b2 = aVar.b();
        com.mbridge.msdk.foundation.same.report.metrics.c a2 = com.mbridge.msdk.mbbanner.common.report.a.a(str2, b2);
        String str3 = "1";
        a2.g(!TextUtils.isEmpty(aVar.a()) ? str3 : "0");
        a2.f(aVar.a());
        if (!aVar.f()) {
            str3 = "2";
        }
        a2.e(str3);
        a2.b(aVar.f() ? 1 : 2);
        a2.c(aVar.d());
        com.mbridge.msdk.mbbanner.common.report.a.a("2000123", a2, (e) null);
        if (this.a == null) {
            com.mbridge.msdk.foundation.error.b bVar2 = new com.mbridge.msdk.foundation.error.b(880025);
            bVar2.a(mBridgeIds);
            bVar2.b(b2);
            this.f5678b.a(bVar, bVar2);
        } else if (bVar == null) {
            com.mbridge.msdk.foundation.error.b bVar3 = new com.mbridge.msdk.foundation.error.b(880001);
            bVar3.a(mBridgeIds);
            bVar3.b(b2);
            this.f5678b.a(bVar, bVar3);
        } else {
            Map<String, Boolean> map = this.d;
            if (map == null || !map.containsKey(str2) || (bool = this.d.get(str2)) == null || !bool.booleanValue()) {
                this.d.put(str2, Boolean.TRUE);
                com.mbridge.msdk.mbbanner.common.data.b a3 = a(str2);
                a3.a(b2);
                new b(this.a, a3, bVar, this.f5678b).a(str, str2, aVar, (d) new C0186a(aVar));
                com.mbridge.msdk.mbbanner.common.report.a.a("2000125", a2, (e) null);
                return;
            }
            com.mbridge.msdk.foundation.error.b bVar4 = new com.mbridge.msdk.foundation.error.b(880016, "Current unit is loading!");
            bVar4.a(mBridgeIds);
            bVar4.b(b2);
            this.f5678b.a(bVar, bVar4);
        }
    }

    public void a(String str, String str2, com.mbridge.msdk.mbbanner.common.data.a aVar, com.mbridge.msdk.mbbanner.common.listener.b bVar) {
        Handler handler;
        MBridgeIds mBridgeIds = new MBridgeIds(str, str2);
        if (aVar == null || aVar.d() <= 0) {
            C5436HISPj7KHQ7.OooOOo("doUnitRotation: Illegal banner request parameters! && unitId=", str2, g);
            return;
        }
        if (TextUtils.isEmpty(aVar.b())) {
            aVar.b(com.mbridge.msdk.mbbanner.common.report.a.b(""));
        }
        if (this.e.containsKey(str2)) {
            handler = this.e.get(str2);
        } else {
            handler = new Handler();
            this.e.put(str2, handler);
        }
        Handler handler2 = handler;
        b bVar2 = new b(str2, mBridgeIds, bVar, str, aVar);
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
            handler2.postDelayed(bVar2, (long) aVar.d());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r0 = r7.f.get(r10);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(int r8, java.lang.String r9, java.lang.String r10, com.mbridge.msdk.mbbanner.common.data.a r11, com.mbridge.msdk.mbbanner.common.listener.b r12) {
        /*
            r7 = this;
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r7.f
            boolean r0 = r0.containsKey(r10)
            r1 = 0
            if (r0 == 0) goto L_0x0018
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r7.f
            java.lang.Object r0 = r0.get(r10)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L_0x0018
            int r0 = r0.intValue()
            goto L_0x0019
        L_0x0018:
            r0 = r1
        L_0x0019:
            r2 = 0
            r3 = 1
            if (r8 == r3) goto L_0x0086
            r4 = 2
            if (r8 == r4) goto L_0x0065
            r5 = 3
            r6 = 4
            if (r8 == r5) goto L_0x0054
            if (r8 == r6) goto L_0x0028
            goto L_0x00a4
        L_0x0028:
            if (r0 != 0) goto L_0x0035
            java.util.Map<java.lang.String, java.lang.Integer> r8 = r7.f
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)
            r8.put(r10, r9)
            goto L_0x00a4
        L_0x0035:
            java.util.Map<java.lang.String, android.os.Handler> r9 = r7.e
            boolean r9 = r9.containsKey(r10)
            if (r9 == 0) goto L_0x004a
            java.util.Map<java.lang.String, android.os.Handler> r9 = r7.e
            java.lang.Object r9 = r9.get(r10)
            android.os.Handler r9 = (android.os.Handler) r9
            if (r9 == 0) goto L_0x004a
            r9.removeCallbacksAndMessages(r2)
        L_0x004a:
            java.util.Map<java.lang.String, java.lang.Integer> r9 = r7.f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9.put(r10, r8)
            goto L_0x00a4
        L_0x0054:
            if (r0 == r4) goto L_0x0058
            if (r0 != r6) goto L_0x00a4
        L_0x0058:
            java.util.Map<java.lang.String, java.lang.Integer> r8 = r7.f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r8.put(r10, r0)
            r7.a(r9, r10, r11, r12)
            goto L_0x00a4
        L_0x0065:
            if (r0 != r3) goto L_0x00a4
            java.util.Map<java.lang.String, android.os.Handler> r9 = r7.e
            boolean r9 = r9.containsKey(r10)
            if (r9 == 0) goto L_0x007c
            java.util.Map<java.lang.String, android.os.Handler> r9 = r7.e
            java.lang.Object r9 = r9.get(r10)
            android.os.Handler r9 = (android.os.Handler) r9
            if (r9 == 0) goto L_0x007c
            r9.removeCallbacksAndMessages(r2)
        L_0x007c:
            java.util.Map<java.lang.String, java.lang.Integer> r9 = r7.f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9.put(r10, r8)
            goto L_0x00a4
        L_0x0086:
            java.util.Map<java.lang.String, android.os.Handler> r9 = r7.e
            boolean r9 = r9.containsKey(r10)
            if (r9 == 0) goto L_0x009b
            java.util.Map<java.lang.String, android.os.Handler> r9 = r7.e
            java.lang.Object r9 = r9.get(r10)
            android.os.Handler r9 = (android.os.Handler) r9
            if (r9 == 0) goto L_0x009b
            r9.removeCallbacksAndMessages(r2)
        L_0x009b:
            java.util.Map<java.lang.String, java.lang.Integer> r9 = r7.f
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r9.put(r10, r8)
        L_0x00a4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbanner.common.manager.a.a(int, java.lang.String, java.lang.String, com.mbridge.msdk.mbbanner.common.data.a, com.mbridge.msdk.mbbanner.common.listener.b):void");
    }

    public void b(String str) {
        if (this.e.containsKey(str)) {
            Handler handler = this.e.get(str);
            if (handler != null) {
                handler.removeCallbacksAndMessages((Object) null);
            }
            this.e.remove(str);
        }
    }
}
