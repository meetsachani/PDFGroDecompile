package com.pgl.ssdk;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class d {

    public static class a {
        private final long a;

        /* renamed from: b  reason: collision with root package name */
        private final q f6825b;

        public a(long j, q qVar) {
            this.a = j;
            this.f6825b = qVar;
        }

        public q a() {
            return this.f6825b;
        }

        public long b() {
            return this.a;
        }
    }

    public static t a(q qVar) throws IOException, s {
        o<ByteBuffer, Long> a2 = p.a(qVar);
        if (a2 != null) {
            ByteBuffer a3 = a2.a();
            long longValue = a2.b().longValue();
            a3.order(ByteOrder.LITTLE_ENDIAN);
            long c = p.c(a3);
            if (c <= longValue) {
                long d = p.d(a3);
                long j = c + d;
                if (j <= longValue) {
                    return new t(c, d, p.e(a3), longValue, a3);
                }
                StringBuilder OooOO0o = C0810OooO0o.OooOO0o("ZIP Central Directory overlaps with End of Central Directory. CD end: ", ", EoCD start: ", j);
                OooOO0o.append(longValue);
                throw new s(OooOO0o.toString());
            }
            StringBuilder OooOO0o2 = C0810OooO0o.OooOO0o("ZIP Central Directory start offset out of range: ", ". ZIP End of Central Directory offset: ", c);
            OooOO0o2.append(longValue);
            throw new s(OooOO0o2.toString());
        }
        throw new s("ZIP End of Central Directory record not found");
    }

    public static a a(q qVar, t tVar) throws IOException, b {
        long a2 = tVar.a();
        long c = tVar.c() + a2;
        long e = tVar.e();
        if (c != e) {
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: ", ", EoCD start: ", c);
            OooOO0o.append(e);
            throw new b(OooOO0o.toString());
        } else if (a2 >= 32) {
            ByteBuffer a3 = qVar.a(a2 - 24, 24);
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            a3.order(byteOrder);
            if (a3.getLong(8) == 2334950737559900225L && a3.getLong(16) == 3617552046287187010L) {
                long j = a3.getLong(0);
                if (j < ((long) a3.capacity()) || j > 2147483639) {
                    throw new b("APK Signing Block size out of range: ".concat(String.valueOf(j)));
                }
                long j2 = (long) ((int) (8 + j));
                long j3 = a2 - j2;
                if (j3 >= 0) {
                    ByteBuffer a4 = qVar.a(j3, 8);
                    a4.order(byteOrder);
                    long j4 = a4.getLong(0);
                    if (j4 == j) {
                        return new a(j3, qVar.a(j3, j2));
                    }
                    StringBuilder OooOO0o2 = C0810OooO0o.OooOO0o("APK Signing Block sizes in header and footer do not match: ", " vs ", j4);
                    OooOO0o2.append(j);
                    throw new b(OooOO0o2.toString());
                }
                throw new b("APK Signing Block offset out of range: ".concat(String.valueOf(j3)));
            }
            throw new b("No APK Signing Block before ZIP Central Directory");
        } else {
            throw new b("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(a2)));
        }
    }
}
