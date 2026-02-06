package com.mbridge.msdk.thrid.okhttp.internal.cache;

import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.thrid.okhttp.c;
import com.mbridge.msdk.thrid.okhttp.internal.http.d;
import com.mbridge.msdk.thrid.okhttp.internal.http.e;
import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public final class b {
    public final w a;

    /* renamed from: b  reason: collision with root package name */
    public final y f5914b;

    public b(w wVar, y yVar) {
        this.a = wVar;
        this.f5914b = yVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0056, code lost:
        if (r3.h().b() == false) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0059, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(com.mbridge.msdk.thrid.okhttp.y r3, com.mbridge.msdk.thrid.okhttp.w r4) {
        /*
            int r0 = r3.k()
            r1 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r0 == r1) goto L_0x005a
            r1 = 410(0x19a, float:5.75E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 414(0x19e, float:5.8E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 501(0x1f5, float:7.02E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 203(0xcb, float:2.84E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 204(0xcc, float:2.86E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 307(0x133, float:4.3E-43)
            if (r0 == r1) goto L_0x0031
            r1 = 308(0x134, float:4.32E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 404(0x194, float:5.66E-43)
            if (r0 == r1) goto L_0x005a
            r1 = 405(0x195, float:5.68E-43)
            if (r0 == r1) goto L_0x005a
            switch(r0) {
                case 300: goto L_0x005a;
                case 301: goto L_0x005a;
                case 302: goto L_0x0031;
                default: goto L_0x0030;
            }
        L_0x0030:
            goto L_0x0059
        L_0x0031:
            java.lang.String r0 = "Expires"
            java.lang.String r0 = r3.b(r0)
            if (r0 != 0) goto L_0x005a
            com.mbridge.msdk.thrid.okhttp.c r0 = r3.h()
            int r0 = r0.d()
            r1 = -1
            if (r0 != r1) goto L_0x005a
            com.mbridge.msdk.thrid.okhttp.c r0 = r3.h()
            boolean r0 = r0.c()
            if (r0 != 0) goto L_0x005a
            com.mbridge.msdk.thrid.okhttp.c r0 = r3.h()
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            return r2
        L_0x005a:
            com.mbridge.msdk.thrid.okhttp.c r3 = r3.h()
            boolean r3 = r3.i()
            if (r3 != 0) goto L_0x006f
            com.mbridge.msdk.thrid.okhttp.c r3 = r4.b()
            boolean r3 = r3.i()
            if (r3 != 0) goto L_0x006f
            r2 = 1
        L_0x006f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.cache.b.a(com.mbridge.msdk.thrid.okhttp.y, com.mbridge.msdk.thrid.okhttp.w):boolean");
    }

    public static class a {
        final long a;

        /* renamed from: b  reason: collision with root package name */
        final w f5915b;
        final y c;
        private Date d;
        private String e;
        private Date f;
        private String g;
        private Date h;
        private long i;
        private long j;
        private String k;
        private int l = -1;

        public a(long j2, w wVar, y yVar) {
            this.a = j2;
            this.f5915b = wVar;
            this.c = yVar;
            if (yVar != null) {
                this.i = yVar.s();
                this.j = yVar.q();
                p m = yVar.m();
                int b2 = m.b();
                for (int i2 = 0; i2 < b2; i2++) {
                    String a2 = m.a(i2);
                    String b3 = m.b(i2);
                    if ("Date".equalsIgnoreCase(a2)) {
                        this.d = d.a(b3);
                        this.e = b3;
                    } else if ("Expires".equalsIgnoreCase(a2)) {
                        this.h = d.a(b3);
                    } else if ("Last-Modified".equalsIgnoreCase(a2)) {
                        this.f = d.a(b3);
                        this.g = b3;
                    } else if (Command.HTTP_HEADER_ETAG.equalsIgnoreCase(a2)) {
                        this.k = b3;
                    } else if ("Age".equalsIgnoreCase(a2)) {
                        this.l = e.a(b3, -1);
                    }
                }
            }
        }

        private long a() {
            Date date = this.d;
            long j2 = 0;
            if (date != null) {
                j2 = Math.max(0, this.j - date.getTime());
            }
            int i2 = this.l;
            if (i2 != -1) {
                j2 = Math.max(j2, TimeUnit.SECONDS.toMillis((long) i2));
            }
            long j3 = this.j;
            return j2 + (j3 - this.i) + (this.a - j3);
        }

        private long b() {
            c h2 = this.c.h();
            if (h2.d() != -1) {
                return TimeUnit.SECONDS.toMillis((long) h2.d());
            }
            if (this.h != null) {
                Date date = this.d;
                long time = this.h.getTime() - (date != null ? date.getTime() : this.j);
                if (time > 0) {
                    return time;
                }
                return 0;
            } else if (this.f == null || this.c.r().g().k() != null) {
                return 0;
            } else {
                Date date2 = this.d;
                long time2 = (date2 != null ? date2.getTime() : this.i) - this.f.getTime();
                if (time2 > 0) {
                    return time2 / 10;
                }
                return 0;
            }
        }

        private b d() {
            String str;
            if (this.c == null) {
                return new b(this.f5915b, (y) null);
            }
            if (this.f5915b.d() && this.c.l() == null) {
                return new b(this.f5915b, (y) null);
            }
            if (!b.a(this.c, this.f5915b)) {
                return new b(this.f5915b, (y) null);
            }
            c b2 = this.f5915b.b();
            if (b2.h() || a(this.f5915b)) {
                return new b(this.f5915b, (y) null);
            }
            c h2 = this.c.h();
            long a2 = a();
            long b3 = b();
            if (b2.d() != -1) {
                b3 = Math.min(b3, TimeUnit.SECONDS.toMillis((long) b2.d()));
            }
            long j2 = 0;
            long millis = b2.f() != -1 ? TimeUnit.SECONDS.toMillis((long) b2.f()) : 0;
            if (!h2.g() && b2.e() != -1) {
                j2 = TimeUnit.SECONDS.toMillis((long) b2.e());
            }
            if (!h2.h()) {
                long j3 = millis + a2;
                if (j3 < j2 + b3) {
                    y.a o = this.c.o();
                    if (j3 >= b3) {
                        o.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (a2 > SignalManager.TWENTY_FOUR_HOURS_MILLIS && e()) {
                        o.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new b((w) null, o.a());
                }
            }
            String str2 = this.k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f != null) {
                    str2 = this.g;
                } else if (this.d == null) {
                    return new b(this.f5915b, (y) null);
                } else {
                    str2 = this.e;
                }
                str = "If-Modified-Since";
            }
            p.a a3 = this.f5915b.c().a();
            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(a3, str, str2);
            return new b(this.f5915b.f().a(a3.a()).a(), this.c);
        }

        private boolean e() {
            return this.c.h().d() == -1 && this.h == null;
        }

        public b c() {
            b d2 = d();
            return (d2.a == null || !this.f5915b.b().j()) ? d2 : new b((w) null, (y) null);
        }

        private static boolean a(w wVar) {
            return (wVar.a("If-Modified-Since") == null && wVar.a("If-None-Match") == null) ? false : true;
        }
    }
}
