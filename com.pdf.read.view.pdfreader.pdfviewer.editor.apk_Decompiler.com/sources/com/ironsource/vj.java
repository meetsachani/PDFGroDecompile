package com.ironsource;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public interface vj extends nn<Integer, Integer> {

    public static final class a {
        @NotNull
        public static final a a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final int f5296b = 2201;
        public static final int c = 2203;
        public static final int d = 2005;
        public static final int e = 2210;
        public static final int f = 2006;
        public static final int g = 2204;
        public static final int h = 2507;
        public static final int i = 2211;
        public static final int j = 2212;

        private a() {
        }
    }

    public static final class b {
        @NotNull
        public static final b a = new b();

        /* renamed from: b  reason: collision with root package name */
        public static final int f5297b = 2002;
        public static final int c = 2003;
        public static final int d = 2200;
        public static final int e = 2503;
        public static final int f = 2504;
        public static final int g = 2300;

        private b() {
        }
    }

    public static final class d {
        @NotNull
        public static final d a = new d();

        /* renamed from: b  reason: collision with root package name */
        public static final int f5298b = 82500;
        public static final int c = 82510;
        public static final int d = 82300;
        public static final int e = 82002;
        public static final int f = 83004;
        public static final int g = 88002;
        public static final int h = 82301;
        public static final int i = 82302;
        public static final int j = 82076;

        private d() {
        }
    }

    public static final class c implements vj {
        @NotNull
        public Integer a(int i) throws IllegalArgumentException {
            int i2;
            if (i == 206) {
                i2 = b.e;
            } else if (i == 207) {
                i2 = b.f;
            } else if (i == 401) {
                i2 = a.f5296b;
            } else if (i == 410) {
                i2 = a.i;
            } else if (i != 411) {
                switch (i) {
                    case 101:
                        i2 = d.f5298b;
                        break;
                    case 102:
                        i2 = d.c;
                        break;
                    case 103:
                        i2 = d.h;
                        break;
                    case 104:
                        i2 = d.d;
                        break;
                    case 105:
                        i2 = d.e;
                        break;
                    default:
                        switch (i) {
                            case 109:
                                i2 = 88002;
                                break;
                            case 110:
                                i2 = 83004;
                                break;
                            case 111:
                                i2 = d.i;
                                break;
                            case 112:
                                i2 = d.j;
                                break;
                            default:
                                switch (i) {
                                    case 201:
                                        i2 = 2002;
                                        break;
                                    case 202:
                                        i2 = 2003;
                                        break;
                                    case 203:
                                        i2 = b.d;
                                        break;
                                    case 204:
                                        i2 = b.g;
                                        break;
                                    default:
                                        switch (i) {
                                            case 403:
                                                i2 = a.c;
                                                break;
                                            case 404:
                                                i2 = 2005;
                                                break;
                                            case 405:
                                                i2 = a.e;
                                                break;
                                            case 406:
                                                i2 = 2006;
                                                break;
                                            case 407:
                                                i2 = a.g;
                                                break;
                                            case 408:
                                                i2 = a.h;
                                                break;
                                            default:
                                                throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Unknown event code: "));
                                        }
                                }
                        }
                }
            } else {
                i2 = a.j;
            }
            return Integer.valueOf(i2);
        }

        public /* bridge */ /* synthetic */ Object a(Object obj) {
            return a(((Number) obj).intValue());
        }
    }
}
