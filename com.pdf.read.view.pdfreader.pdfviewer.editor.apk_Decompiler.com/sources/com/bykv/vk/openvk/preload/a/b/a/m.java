package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.f;
import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.g;
import com.bykv.vk.openvk.preload.a.i;
import com.bykv.vk.openvk.preload.a.j;
import com.bykv.vk.openvk.preload.a.k;
import com.bykv.vk.openvk.preload.a.l;
import com.bykv.vk.openvk.preload.a.n;
import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import com.ironsource.d9;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import org.slf4j.Marker;

public final class m {
    public static final r<i> A;
    public static final s B;
    public static final s C = new s() {
        /* JADX WARNING: type inference failed for: r3v0, types: [com.bykv.vk.openvk.preload.a.c.a<T>, com.bykv.vk.openvk.preload.a.c.a] */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final <T> com.bykv.vk.openvk.preload.a.r<T> a(com.bykv.vk.openvk.preload.a.d r2, com.bykv.vk.openvk.preload.a.c.a<T> r3) {
            /*
                r1 = this;
                java.lang.Class r2 = r3.a()
                java.lang.Class<java.lang.Enum> r3 = java.lang.Enum.class
                boolean r0 = r3.isAssignableFrom(r2)
                if (r0 == 0) goto L_0x001f
                if (r2 != r3) goto L_0x000f
                goto L_0x001f
            L_0x000f:
                boolean r3 = r2.isEnum()
                if (r3 != 0) goto L_0x0019
                java.lang.Class r2 = r2.getSuperclass()
            L_0x0019:
                com.bykv.vk.openvk.preload.a.b.a.m$a r3 = new com.bykv.vk.openvk.preload.a.b.a.m$a
                r3.<init>(r2)
                return r3
            L_0x001f:
                r2 = 0
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.b.a.m.AnonymousClass24.a(com.bykv.vk.openvk.preload.a.d, com.bykv.vk.openvk.preload.a.c.a):com.bykv.vk.openvk.preload.a.r");
        }
    };
    private static r<Class> D;
    private static r<BitSet> E;
    private static r<Boolean> F = new r<Boolean>() {
        public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
            cVar.a((Boolean) obj);
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            b f = aVar.f();
            if (f == b.NULL) {
                aVar.j();
                return null;
            } else if (f == b.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(aVar.h()));
            } else {
                return Boolean.valueOf(aVar.i());
            }
        }
    };
    private static r<Number> G;
    private static r<Number> H;
    private static r<Number> I;
    private static r<AtomicInteger> J;
    private static r<AtomicBoolean> K;
    private static r<AtomicIntegerArray> L;
    private static r<Number> M;
    private static r<Character> N;
    private static r<String> O = new r<String>() {
        public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
            cVar.b((String) obj);
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            b f = aVar.f();
            if (f == b.NULL) {
                aVar.j();
                return null;
            } else if (f == b.BOOLEAN) {
                return Boolean.toString(aVar.i());
            } else {
                return aVar.h();
            }
        }
    };
    private static r<StringBuilder> P;
    private static r<StringBuffer> Q;
    private static r<URL> R;
    private static r<URI> S;
    private static r<InetAddress> T;
    private static r<UUID> U;
    private static r<Currency> V;
    private static r<Calendar> W;
    private static r<Locale> X;
    public static final s a;

    /* renamed from: b  reason: collision with root package name */
    public static final s f3997b;
    public static final r<Boolean> c = new r<Boolean>() {
        public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
            Boolean bool = (Boolean) obj;
            cVar.b(bool == null ? "null" : bool.toString());
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() != b.NULL) {
                return Boolean.valueOf(aVar.h());
            }
            aVar.j();
            return null;
        }
    };
    public static final s d = a(Boolean.TYPE, Boolean.class, F);
    public static final s e;
    public static final s f;
    public static final s g;
    public static final s h;
    public static final s i;
    public static final s j;
    public static final r<Number> k = new r<Number>() {
        private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == b.NULL) {
                aVar.j();
                return null;
            }
            try {
                return Long.valueOf(aVar.l());
            } catch (NumberFormatException e) {
                throw new p((Throwable) e);
            }
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            return b(aVar);
        }

        public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
            cVar.a((Number) obj);
        }
    };
    public static final s l;
    public static final s m;
    public static final r<BigDecimal> n = new r<BigDecimal>() {
        private static BigDecimal b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == b.NULL) {
                aVar.j();
                return null;
            }
            try {
                return new BigDecimal(aVar.h());
            } catch (NumberFormatException e) {
                throw new p((Throwable) e);
            }
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            return b(aVar);
        }

        public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
            cVar.a((Number) (BigDecimal) obj);
        }
    };
    public static final r<BigInteger> o = new r<BigInteger>() {
        private static BigInteger b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == b.NULL) {
                aVar.j();
                return null;
            }
            try {
                return new BigInteger(aVar.h());
            } catch (NumberFormatException e) {
                throw new p((Throwable) e);
            }
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            return b(aVar);
        }

        public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
            cVar.a((Number) (BigInteger) obj);
        }
    };
    public static final s p = a(String.class, O);
    public static final s q;
    public static final s r;
    public static final s s;
    public static final s t;
    public static final s u;
    public static final s v;
    public static final s w;
    public static final s x = new s() {
        public final <T> r<T> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
            if (aVar.a() != Timestamp.class) {
                return null;
            }
            final r<Date> a = dVar.a(Date.class);
            return new r<Timestamp>() {
                public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
                    r.this.a(cVar, (Timestamp) obj);
                }

                public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                    Date date = (Date) r.this.a(aVar);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }
            };
        }
    };
    public static final s y;
    public static final s z;

    /* renamed from: com.bykv.vk.openvk.preload.a.b.a.m$30  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass30 {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.bykv.vk.openvk.preload.a.d.b[] r0 = com.bykv.vk.openvk.preload.a.d.b.a()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.NUMBER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.STRING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.NULL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.BEGIN_OBJECT     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.END_DOCUMENT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.NAME     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.END_OBJECT     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.bykv.vk.openvk.preload.a.d.b r1 = com.bykv.vk.openvk.preload.a.d.b.END_ARRAY     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.b.a.m.AnonymousClass30.<clinit>():void");
        }
    }

    static {
        r<Class> a2 = new r<Class>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            }
        }.a();
        D = a2;
        a = a(Class.class, a2);
        r<BitSet> a3 = new r<BitSet>() {
            /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
                if (java.lang.Integer.parseInt(r1) != 0) goto L_0x005b;
             */
            /* JADX WARNING: Code restructure failed: missing block: B:21:0x0059, code lost:
                if (r7.m() != 0) goto L_0x005b;
             */
            /* JADX WARNING: Removed duplicated region for block: B:23:0x005d  */
            /* JADX WARNING: Removed duplicated region for block: B:30:0x0060 A[SYNTHETIC] */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            private static java.util.BitSet b(com.bykv.vk.openvk.preload.a.d.a r7) throws java.io.IOException {
                /*
                    java.util.BitSet r0 = new java.util.BitSet
                    r0.<init>()
                    r7.a()
                    com.bykv.vk.openvk.preload.a.d.b r1 = r7.f()
                    r2 = 0
                    r3 = r2
                L_0x000e:
                    com.bykv.vk.openvk.preload.a.d.b r4 = com.bykv.vk.openvk.preload.a.d.b.END_ARRAY
                    if (r1 == r4) goto L_0x0067
                    int[] r4 = com.bykv.vk.openvk.preload.a.b.a.m.AnonymousClass30.a
                    int r5 = r1.ordinal()
                    r4 = r4[r5]
                    r5 = 1
                    if (r4 == r5) goto L_0x0055
                    r6 = 2
                    if (r4 == r6) goto L_0x0050
                    r6 = 3
                    if (r4 != r6) goto L_0x0040
                    java.lang.String r1 = r7.h()
                    int r1 = java.lang.Integer.parseInt(r1)     // Catch:{ NumberFormatException -> 0x0030 }
                    if (r1 == 0) goto L_0x002e
                    goto L_0x005b
                L_0x002e:
                    r5 = r2
                    goto L_0x005b
                L_0x0030:
                    com.bykv.vk.openvk.preload.a.p r7 = new com.bykv.vk.openvk.preload.a.p
                    java.lang.String r0 = java.lang.String.valueOf(r1)
                    java.lang.String r1 = "Error: Expecting: bitset number value (1, 0), Found: "
                    java.lang.String r0 = r1.concat(r0)
                    r7.<init>((java.lang.String) r0)
                    throw r7
                L_0x0040:
                    com.bykv.vk.openvk.preload.a.p r7 = new com.bykv.vk.openvk.preload.a.p
                    java.lang.String r0 = java.lang.String.valueOf(r1)
                    java.lang.String r1 = "Invalid bitset value type: "
                    java.lang.String r0 = r1.concat(r0)
                    r7.<init>((java.lang.String) r0)
                    throw r7
                L_0x0050:
                    boolean r5 = r7.i()
                    goto L_0x005b
                L_0x0055:
                    int r1 = r7.m()
                    if (r1 == 0) goto L_0x002e
                L_0x005b:
                    if (r5 == 0) goto L_0x0060
                    r0.set(r3)
                L_0x0060:
                    int r3 = r3 + 1
                    com.bykv.vk.openvk.preload.a.d.b r1 = r7.f()
                    goto L_0x000e
                L_0x0067:
                    r7.b()
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.b.a.m.AnonymousClass12.b(com.bykv.vk.openvk.preload.a.d.a):java.util.BitSet");
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                BitSet bitSet = (BitSet) obj;
                cVar.d();
                int length = bitSet.length();
                for (int i = 0; i < length; i++) {
                    cVar.a(bitSet.get(i) ? 1 : 0);
                }
                cVar.e();
            }
        }.a();
        E = a3;
        f3997b = a(BitSet.class, a3);
        AnonymousClass32 r0 = new r<Number>() {
            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Byte.valueOf((byte) aVar.m());
                } catch (NumberFormatException e) {
                    throw new p((Throwable) e);
                }
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }
        };
        G = r0;
        e = a(Byte.TYPE, Byte.class, r0);
        AnonymousClass33 r02 = new r<Number>() {
            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Short.valueOf((short) aVar.m());
                } catch (NumberFormatException e) {
                    throw new p((Throwable) e);
                }
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }
        };
        H = r02;
        f = a(Short.TYPE, Short.class, r02);
        AnonymousClass34 r03 = new r<Number>() {
            private static Number b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    return Integer.valueOf(aVar.m());
                } catch (NumberFormatException e) {
                    throw new p((Throwable) e);
                }
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }
        };
        I = r03;
        g = a(Integer.TYPE, Integer.class, r03);
        r<AtomicInteger> a4 = new r<AtomicInteger>() {
            private static AtomicInteger b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                try {
                    return new AtomicInteger(aVar.m());
                } catch (NumberFormatException e) {
                    throw new p((Throwable) e);
                }
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                cVar.a((long) ((AtomicInteger) obj).get());
            }
        }.a();
        J = a4;
        h = a(AtomicInteger.class, a4);
        r<AtomicBoolean> a5 = new r<AtomicBoolean>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                cVar.d(((AtomicBoolean) obj).get());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return new AtomicBoolean(aVar.i());
            }
        }.a();
        K = a5;
        i = a(AtomicBoolean.class, a5);
        r<AtomicIntegerArray> a6 = new r<AtomicIntegerArray>() {
            private static AtomicIntegerArray b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.e()) {
                    try {
                        arrayList.add(Integer.valueOf(aVar.m()));
                    } catch (NumberFormatException e) {
                        throw new p((Throwable) e);
                    }
                }
                aVar.b();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i = 0; i < size; i++) {
                    atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
                }
                return atomicIntegerArray;
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                cVar.d();
                int length = atomicIntegerArray.length();
                for (int i = 0; i < length; i++) {
                    cVar.a((long) atomicIntegerArray.get(i));
                }
                cVar.e();
            }
        }.a();
        L = a6;
        j = a(AtomicIntegerArray.class, a6);
        new r<Number>() {
            public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() != b.NULL) {
                    return Float.valueOf((float) aVar.k());
                }
                aVar.j();
                return null;
            }
        };
        new r<Number>() {
            public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() != b.NULL) {
                    return Double.valueOf(aVar.k());
                }
                aVar.j();
                return null;
            }
        };
        AnonymousClass6 r04 = new r<Number>() {
            public final /* bridge */ /* synthetic */ void a(c cVar, Object obj) throws IOException {
                cVar.a((Number) obj);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                b f = aVar.f();
                int i = AnonymousClass30.a[f.ordinal()];
                if (i == 1 || i == 3) {
                    return new f(aVar.h());
                }
                if (i == 4) {
                    aVar.j();
                    return null;
                }
                throw new p("Expecting number, got: ".concat(String.valueOf(f)));
            }
        };
        M = r04;
        l = a(Number.class, r04);
        AnonymousClass7 r05 = new r<Character>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                String str;
                Character ch = (Character) obj;
                if (ch == null) {
                    str = null;
                } else {
                    str = String.valueOf(ch);
                }
                cVar.b(str);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == b.NULL) {
                    aVar.j();
                    return null;
                }
                String h = aVar.h();
                if (h.length() == 1) {
                    return Character.valueOf(h.charAt(0));
                }
                throw new p("Expecting character, got: ".concat(h));
            }
        };
        N = r05;
        m = a(Character.TYPE, Character.class, r05);
        AnonymousClass11 r06 = new r<StringBuilder>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                String str;
                StringBuilder sb = (StringBuilder) obj;
                if (sb == null) {
                    str = null;
                } else {
                    str = sb.toString();
                }
                cVar.b(str);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() != b.NULL) {
                    return new StringBuilder(aVar.h());
                }
                aVar.j();
                return null;
            }
        };
        P = r06;
        q = a(StringBuilder.class, r06);
        AnonymousClass13 r07 = new r<StringBuffer>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                String str;
                StringBuffer stringBuffer = (StringBuffer) obj;
                if (stringBuffer == null) {
                    str = null;
                } else {
                    str = stringBuffer.toString();
                }
                cVar.b(str);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() != b.NULL) {
                    return new StringBuffer(aVar.h());
                }
                aVar.j();
                return null;
            }
        };
        Q = r07;
        r = a(StringBuffer.class, r07);
        AnonymousClass14 r08 = new r<URL>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                String str;
                URL url = (URL) obj;
                if (url == null) {
                    str = null;
                } else {
                    str = url.toExternalForm();
                }
                cVar.b(str);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == b.NULL) {
                    aVar.j();
                    return null;
                }
                String h = aVar.h();
                if ("null".equals(h)) {
                    return null;
                }
                return new URL(h);
            }
        };
        R = r08;
        s = a(URL.class, r08);
        AnonymousClass15 r09 = new r<URI>() {
            private static URI b(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == b.NULL) {
                    aVar.j();
                    return null;
                }
                try {
                    String h = aVar.h();
                    if ("null".equals(h)) {
                        return null;
                    }
                    return new URI(h);
                } catch (URISyntaxException e) {
                    throw new j((Throwable) e);
                }
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return b(aVar);
            }

            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                String str;
                URI uri = (URI) obj;
                if (uri == null) {
                    str = null;
                } else {
                    str = uri.toASCIIString();
                }
                cVar.b(str);
            }
        };
        S = r09;
        t = a(URI.class, r09);
        AnonymousClass16 r010 = new r<InetAddress>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                String str;
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress == null) {
                    str = null;
                } else {
                    str = inetAddress.getHostAddress();
                }
                cVar.b(str);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() != b.NULL) {
                    return InetAddress.getByName(aVar.h());
                }
                aVar.j();
                return null;
            }
        };
        T = r010;
        u = b(InetAddress.class, r010);
        AnonymousClass17 r011 = new r<UUID>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                String str;
                UUID uuid = (UUID) obj;
                if (uuid == null) {
                    str = null;
                } else {
                    str = uuid.toString();
                }
                cVar.b(str);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() != b.NULL) {
                    return UUID.fromString(aVar.h());
                }
                aVar.j();
                return null;
            }
        };
        U = r011;
        v = a(UUID.class, r011);
        r<Currency> a7 = new r<Currency>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                cVar.b(((Currency) obj).getCurrencyCode());
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                return Currency.getInstance(aVar.h());
            }
        }.a();
        V = a7;
        w = a(Currency.class, a7);
        final AnonymousClass20 r012 = new r<Calendar>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                Calendar calendar = (Calendar) obj;
                if (calendar == null) {
                    cVar.h();
                    return;
                }
                cVar.f();
                cVar.a("year");
                cVar.a((long) calendar.get(1));
                cVar.a("month");
                cVar.a((long) calendar.get(2));
                cVar.a("dayOfMonth");
                cVar.a((long) calendar.get(5));
                cVar.a("hourOfDay");
                cVar.a((long) calendar.get(11));
                cVar.a("minute");
                cVar.a((long) calendar.get(12));
                cVar.a("second");
                cVar.a((long) calendar.get(13));
                cVar.g();
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (aVar.f() == b.NULL) {
                    aVar.j();
                    return null;
                }
                aVar.c();
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                while (aVar.f() != b.END_OBJECT) {
                    String g = aVar.g();
                    int m = aVar.m();
                    if ("year".equals(g)) {
                        i = m;
                    } else if ("month".equals(g)) {
                        i2 = m;
                    } else if ("dayOfMonth".equals(g)) {
                        i3 = m;
                    } else if ("hourOfDay".equals(g)) {
                        i4 = m;
                    } else if ("minute".equals(g)) {
                        i5 = m;
                    } else if ("second".equals(g)) {
                        i6 = m;
                    }
                }
                aVar.d();
                return new GregorianCalendar(i, i2, i3, i4, i5, i6);
            }
        };
        W = r012;
        final Class<Calendar> cls = Calendar.class;
        final Class<GregorianCalendar> cls2 = GregorianCalendar.class;
        y = new s() {
            public final <T> r<T> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                Class<? super T> a2 = aVar.a();
                if (a2 == cls || a2 == cls2) {
                    return r012;
                }
                return null;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Factory[type=");
                C0810OooO0o.OooOOo0(cls, sb, Marker.ANY_NON_NULL_MARKER);
                C0810OooO0o.OooOOo0(cls2, sb, ",adapter=");
                sb.append(r012);
                sb.append(d9.i.e);
                return sb.toString();
            }
        };
        AnonymousClass21 r013 = new r<Locale>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                String str;
                Locale locale = (Locale) obj;
                if (locale == null) {
                    str = null;
                } else {
                    str = locale.toString();
                }
                cVar.b(str);
            }

            public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                String str = null;
                if (aVar.f() == b.NULL) {
                    aVar.j();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(aVar.h(), "_");
                String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (stringTokenizer.hasMoreElements()) {
                    str = stringTokenizer.nextToken();
                }
                if (nextToken2 == null && str == null) {
                    return new Locale(nextToken);
                }
                if (str == null) {
                    return new Locale(nextToken, nextToken2);
                }
                return new Locale(nextToken, nextToken2, str);
            }
        };
        X = r013;
        z = a(Locale.class, r013);
        AnonymousClass22 r014 = new r<i>() {
            /* access modifiers changed from: private */
            /* renamed from: b */
            public i a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                switch (AnonymousClass30.a[aVar.f().ordinal()]) {
                    case 1:
                        return new n((Number) new f(aVar.h()));
                    case 2:
                        return new n(Boolean.valueOf(aVar.i()));
                    case 3:
                        return new n(aVar.h());
                    case 4:
                        aVar.j();
                        return k.a;
                    case 5:
                        g gVar = new g();
                        aVar.a();
                        while (aVar.e()) {
                            gVar.a(a(aVar));
                        }
                        aVar.b();
                        return gVar;
                    case 6:
                        l lVar = new l();
                        aVar.c();
                        while (aVar.e()) {
                            lVar.a(aVar.g(), a(aVar));
                        }
                        aVar.d();
                        return lVar;
                    default:
                        throw new IllegalArgumentException();
                }
            }

            /* access modifiers changed from: private */
            public void a(c cVar, i iVar) throws IOException {
                if (iVar == null || (iVar instanceof k)) {
                    cVar.h();
                    return;
                }
                boolean z = iVar instanceof n;
                if (!z) {
                    boolean z2 = iVar instanceof g;
                    if (z2) {
                        cVar.d();
                        if (z2) {
                            Iterator<i> it2 = ((g) iVar).iterator();
                            while (it2.hasNext()) {
                                a(cVar, it2.next());
                            }
                            cVar.e();
                            return;
                        }
                        throw new IllegalStateException("Not a JSON Array: ".concat(String.valueOf(iVar)));
                    }
                    boolean z3 = iVar instanceof l;
                    if (z3) {
                        cVar.f();
                        if (z3) {
                            for (Map.Entry next : ((l) iVar).d()) {
                                cVar.a((String) next.getKey());
                                a(cVar, (i) next.getValue());
                            }
                            cVar.g();
                            return;
                        }
                        throw new IllegalStateException("Not a JSON Object: ".concat(String.valueOf(iVar)));
                    }
                    throw new IllegalArgumentException("Couldn't write " + iVar.getClass());
                } else if (z) {
                    n nVar = (n) iVar;
                    if (nVar.e()) {
                        cVar.a(nVar.a());
                    } else if (nVar.d()) {
                        cVar.d(nVar.c());
                    } else {
                        cVar.b(nVar.b());
                    }
                } else {
                    throw new IllegalStateException("Not a JSON Primitive: ".concat(String.valueOf(iVar)));
                }
            }
        };
        A = r014;
        B = b(i.class, r014);
    }

    public static <TT> s a(final com.bykv.vk.openvk.preload.a.c.a<TT> aVar, final r<TT> rVar) {
        return new s() {
            public final <T> r<T> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                if (aVar.equals(aVar)) {
                    return rVar;
                }
                return null;
            }
        };
    }

    private static <T1> s b(final Class<T1> cls, final r<T1> rVar) {
        return new s() {
            public final <T2> r<T2> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<T2> aVar) {
                final Class<? super T2> a2 = aVar.a();
                if (!cls.isAssignableFrom(a2)) {
                    return null;
                }
                return new r<T1>() {
                    public final void a(c cVar, T1 t1) throws IOException {
                        rVar.a(cVar, t1);
                    }

                    public final T1 a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                        T1 a2 = rVar.a(aVar);
                        if (a2 == null || a2.isInstance(a2)) {
                            return a2;
                        }
                        throw new p("Expected a " + a2.getName() + " but was " + a2.getClass().getName());
                    }
                };
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Factory[typeHierarchy=");
                C0810OooO0o.OooOOo0(cls, sb, ",adapter=");
                sb.append(rVar);
                sb.append(d9.i.e);
                return sb.toString();
            }
        };
    }

    public static final class a<T extends Enum<T>> extends r<T> {
        private final Map<String, T> a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private final Map<T, String> f4004b = new HashMap();

        public a(Class<T> cls) {
            try {
                for (Enum enumR : (Enum[]) cls.getEnumConstants()) {
                    String name = enumR.name();
                    com.bykv.vk.openvk.preload.a.a.b bVar = (com.bykv.vk.openvk.preload.a.a.b) cls.getField(name).getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
                    if (bVar != null) {
                        name = bVar.a();
                        for (String put : bVar.b()) {
                            this.a.put(put, enumR);
                        }
                    }
                    this.a.put(name, enumR);
                    this.f4004b.put(enumR, name);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
            String str;
            Enum enumR = (Enum) obj;
            if (enumR == null) {
                str = null;
            } else {
                str = this.f4004b.get(enumR);
            }
            cVar.b(str);
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() != b.NULL) {
                return (Enum) this.a.get(aVar.h());
            }
            aVar.j();
            return null;
        }
    }

    public static <TT> s a(final Class<TT> cls, final r<TT> rVar) {
        return new s() {
            public final <T> r<T> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                if (aVar.a() == cls) {
                    return rVar;
                }
                return null;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Factory[type=");
                C0810OooO0o.OooOOo0(cls, sb, ",adapter=");
                sb.append(rVar);
                sb.append(d9.i.e);
                return sb.toString();
            }
        };
    }

    public static <TT> s a(final Class<TT> cls, final Class<TT> cls2, final r<? super TT> rVar) {
        return new s() {
            public final <T> r<T> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
                Class<? super T> a2 = aVar.a();
                if (a2 == cls || a2 == cls2) {
                    return rVar;
                }
                return null;
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("Factory[type=");
                C0810OooO0o.OooOOo0(cls2, sb, Marker.ANY_NON_NULL_MARKER);
                C0810OooO0o.OooOOo0(cls, sb, ",adapter=");
                sb.append(rVar);
                sb.append(d9.i.e);
                return sb.toString();
            }
        };
    }
}
