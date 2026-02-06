package com.ironsource;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public interface cs extends nn<Integer, Integer> {

    public static final class a {
        @NotNull
        public static final a a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f4676b = 1201;
        public static final int c = 1202;
        public static final int d = 1005;
        public static final int e = 1206;
        public static final int f = 1006;
        public static final int g = 1203;
        public static final int h = 1507;
        public static final int i = 1010;
        public static final int j = 1210;
        public static final int k = 1211;

        private a() {
        }
    }

    public static final class b {
        @NotNull
        public static final b a = new b();

        private b() {
        }
    }

    public static final class c {
        @NotNull
        public static final c a = new c();

        /* renamed from: b  reason: collision with root package name */
        public static final int f4677b = 1001;
        public static final int c = 1002;
        public static final int d = 1200;
        public static final int e = 1301;
        public static final int f = 1503;
        public static final int g = 1504;

        private c() {
        }
    }

    public static final class e {
        @NotNull
        public static final e a = new e();

        /* renamed from: b  reason: collision with root package name */
        public static final int f4678b = 81500;
        public static final int c = 81510;
        public static final int d = 81301;
        public static final int e = 81300;
        public static final int f = 81002;
        public static final int g = 88002;
        public static final int h = 83003;
        public static final int i = 81302;
        public static final int j = 81077;

        private e() {
        }
    }

    public static final class d implements cs {
        @NotNull
        public Integer a(int i) throws IllegalArgumentException {
            int i2;
            if (i == 206) {
                i2 = c.f;
            } else if (i == 207) {
                i2 = c.g;
            } else if (i != 401) {
                switch (i) {
                    case 101:
                        i2 = e.f4678b;
                        break;
                    case 102:
                        i2 = e.c;
                        break;
                    case 103:
                        i2 = e.d;
                        break;
                    case 104:
                        i2 = e.e;
                        break;
                    case 105:
                        i2 = e.f;
                        break;
                    default:
                        switch (i) {
                            case 109:
                                i2 = 88002;
                                break;
                            case 110:
                                i2 = e.h;
                                break;
                            case 111:
                                i2 = e.i;
                                break;
                            case 112:
                                i2 = e.j;
                                break;
                            default:
                                switch (i) {
                                    case 201:
                                        i2 = 1001;
                                        break;
                                    case 202:
                                        i2 = 1002;
                                        break;
                                    case 203:
                                        i2 = c.d;
                                        break;
                                    case 204:
                                        i2 = c.e;
                                        break;
                                    default:
                                        switch (i) {
                                            case 403:
                                                i2 = a.c;
                                                break;
                                            case 404:
                                                i2 = 1005;
                                                break;
                                            case 405:
                                                i2 = a.e;
                                                break;
                                            case 406:
                                                i2 = 1006;
                                                break;
                                            case 407:
                                                i2 = a.g;
                                                break;
                                            case 408:
                                                i2 = a.h;
                                                break;
                                            case 409:
                                                i2 = 1010;
                                                break;
                                            case 410:
                                                i2 = a.j;
                                                break;
                                            case 411:
                                                i2 = a.k;
                                                break;
                                            default:
                                                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Unknown event code: "));
                                        }
                                }
                        }
                }
            } else {
                i2 = a.f4676b;
            }
            return Integer.valueOf(i2);
        }

        public /* bridge */ /* synthetic */ Object a(Object obj) {
            return a(((Number) obj).intValue());
        }
    }
}
