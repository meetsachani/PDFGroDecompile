package com.d.a;

import java.io.Reader;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class HISPj7KHQ7 {
    private final Reader a;

    /* renamed from: b  reason: collision with root package name */
    private final char[] f4055b;
    private int c;
    private int d;
    private int e;
    private int f = 1;
    private int g;
    private int h;
    private StringBuilder i;
    private int j = -1;

    public HISPj7KHQ7(Reader reader, int i2) {
        this.a = reader;
        this.f4055b = new char[i2];
    }

    public final i BsUTWEAMAI(String str) {
        int i2 = this.c + this.d;
        return new i(str, this.h == -1 ? i2 : i2 - 1, this.f, (i2 - this.g) - 1);
    }

    public final g DxDJysLV5r() {
        int i2 = this.h;
        if (i2 == 34) {
            return new f(cWbN6pumKk());
        }
        if (i2 != 45) {
            if (i2 == 91) {
                OooO00o();
                a aVar = new a();
                OyIbF7L6XB();
                if (!R7N8DF4OVS(']')) {
                    do {
                        OyIbF7L6XB();
                        aVar.a(DxDJysLV5r());
                        OyIbF7L6XB();
                    } while (R7N8DF4OVS(','));
                    if (!R7N8DF4OVS(']')) {
                        throw Wja3o2vx62("',' or ']'");
                    }
                }
                return aVar;
            } else if (i2 == 102) {
                OooO00o();
                eyd3OXAZgV('a');
                eyd3OXAZgV('l');
                eyd3OXAZgV('s');
                eyd3OXAZgV('e');
                return g.f4056b;
            } else if (i2 == 110) {
                OooO00o();
                eyd3OXAZgV('u');
                eyd3OXAZgV('l');
                eyd3OXAZgV('l');
                return g.c;
            } else if (i2 == 116) {
                OooO00o();
                eyd3OXAZgV('r');
                eyd3OXAZgV('u');
                eyd3OXAZgV('e');
                return g.a;
            } else if (i2 != 123) {
                switch (i2) {
                    case 48:
                    case 49:
                    case 50:
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                        break;
                    default:
                        throw Wja3o2vx62("value");
                }
            } else {
                OooO00o();
                d dVar = new d();
                OyIbF7L6XB();
                if (!R7N8DF4OVS('}')) {
                    do {
                        OyIbF7L6XB();
                        if (this.h == 34) {
                            String cWbN6pumKk = cWbN6pumKk();
                            OyIbF7L6XB();
                            if (R7N8DF4OVS(':')) {
                                OyIbF7L6XB();
                                dVar.a(cWbN6pumKk, DxDJysLV5r());
                                OyIbF7L6XB();
                            } else {
                                throw Wja3o2vx62("':'");
                            }
                        } else {
                            throw Wja3o2vx62("name");
                        }
                    } while (R7N8DF4OVS(','));
                    if (!R7N8DF4OVS('}')) {
                        throw Wja3o2vx62("',' or '}'");
                    }
                }
                return dVar;
            }
        }
        if (this.i == null) {
            this.i = new StringBuilder();
        }
        this.j = this.d - 1;
        R7N8DF4OVS('-');
        int i3 = this.h;
        if (SJowARcXwM()) {
            if (i3 != 48) {
                do {
                } while (SJowARcXwM());
            }
            if (R7N8DF4OVS('.')) {
                if (SJowARcXwM()) {
                    do {
                    } while (SJowARcXwM());
                } else {
                    throw Wja3o2vx62("digit");
                }
            }
            if (!R7N8DF4OVS('e') && !R7N8DF4OVS('E')) {
                return new c(OooO0O0());
            }
            if (!R7N8DF4OVS('+')) {
                R7N8DF4OVS('-');
            }
            if (SJowARcXwM()) {
                do {
                } while (SJowARcXwM());
                return new c(OooO0O0());
            }
            throw Wja3o2vx62("digit");
        }
        throw Wja3o2vx62("digit");
    }

    public final g HISPj7KHQ7() {
        OooO00o();
        OyIbF7L6XB();
        g DxDJysLV5r = DxDJysLV5r();
        OyIbF7L6XB();
        if (this.h == -1) {
            return DxDJysLV5r;
        }
        throw BsUTWEAMAI("Unexpected character");
    }

    public final void OooO00o() {
        if (this.h != -1) {
            int i2 = this.d;
            int i3 = this.e;
            if (i2 == i3) {
                int i4 = this.j;
                if (i4 != -1) {
                    this.i.append(this.f4055b, i4, i3 - i4);
                    this.j = 0;
                }
                this.c += this.e;
                Reader reader = this.a;
                char[] cArr = this.f4055b;
                int read = reader.read(cArr, 0, cArr.length);
                this.e = read;
                this.d = 0;
                if (read == -1) {
                    this.h = -1;
                    return;
                }
            }
            if (this.h == 10) {
                this.f++;
                this.g = this.c + this.d;
            }
            char[] cArr2 = this.f4055b;
            int i5 = this.d;
            this.d = i5 + 1;
            this.h = cArr2[i5];
            return;
        }
        throw BsUTWEAMAI("Unexpected end of input");
    }

    public final String OooO0O0() {
        String str;
        int i2 = this.h == -1 ? this.d : this.d - 1;
        if (this.i.length() > 0) {
            StringBuilder sb = this.i;
            char[] cArr = this.f4055b;
            int i3 = this.j;
            sb.append(cArr, i3, i2 - i3);
            str = this.i.toString();
            this.i.setLength(0);
        } else {
            char[] cArr2 = this.f4055b;
            int i4 = this.j;
            str = new String(cArr2, i4, i2 - i4);
        }
        this.j = -1;
        return str;
    }

    public final void OyIbF7L6XB() {
        while (true) {
            int i2 = this.h;
            if (i2 == 32 || i2 == 9 || i2 == 10 || i2 == 13) {
                OooO00o();
            } else {
                return;
            }
        }
    }

    public final boolean R7N8DF4OVS(char c2) {
        if (this.h != c2) {
            return false;
        }
        OooO00o();
        return true;
    }

    public final boolean SJowARcXwM() {
        int i2 = this.h;
        if (i2 < 48 || i2 > 57) {
            return false;
        }
        OooO00o();
        return true;
    }

    public final i Wja3o2vx62(String str) {
        return BsUTWEAMAI(this.h == -1 ? "Unexpected end of input" : C0810OooO0o.OooO0o("Expected ", str));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001f, code lost:
        if (r0 != -1) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0021, code lost:
        r0 = r7.d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        r0 = r7.d - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0028, code lost:
        r4 = r7.i;
        r5 = r7.f4055b;
        r6 = r7.j;
        r4.append(r5, r6, r0 - r6);
        r7.j = -1;
        OooO00o();
        r0 = r7.h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0039, code lost:
        if (r0 == 34) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003d, code lost:
        if (r0 == 47) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003f, code lost:
        if (r0 == 92) goto L_0x00bc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0043, code lost:
        if (r0 == 98) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0047, code lost:
        if (r0 == 102) goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x004b, code lost:
        if (r0 == 110) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x004f, code lost:
        if (r0 == 114) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0053, code lost:
        if (r0 == 116) goto L_0x00a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0057, code lost:
        if (r0 != 117) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0059, code lost:
        r2 = new char[4];
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005d, code lost:
        if (r3 >= 4) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x005f, code lost:
        OooO00o();
        r4 = r7.h;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0066, code lost:
        if (r4 < 48) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x006a, code lost:
        if (r4 <= 57) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x006e, code lost:
        if (r4 < 97) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0070, code lost:
        if (r4 <= 102) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0074, code lost:
        if (r4 < 65) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0078, code lost:
        if (r4 > 70) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x007a, code lost:
        r2[r3] = (char) ((char) ((char) ((char) ((char) r4))));
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x008b, code lost:
        r0 = r7.i;
        r1 = (char) java.lang.Integer.parseInt(java.lang.String.valueOf(r2), 16);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x009f, code lost:
        throw Wja3o2vx62("valid escape sequence");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00a0, code lost:
        r0 = r7.i;
        r1 = 9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00a5, code lost:
        r0 = r7.i;
        r1 = 13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00aa, code lost:
        r0 = r7.i;
        r1 = 10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00af, code lost:
        r0 = r7.i;
        r1 = 12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00b4, code lost:
        r0 = r7.i;
        r1 = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00b8, code lost:
        r0.append(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00bc, code lost:
        r7.i.append((char) r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String cWbN6pumKk() {
        /*
            r7 = this;
            r7.OooO00o()
        L_0x0003:
            java.lang.StringBuilder r0 = r7.i
            if (r0 != 0) goto L_0x000e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r7.i = r0
        L_0x000e:
            int r0 = r7.d
            int r0 = r0 + -1
            r7.j = r0
        L_0x0014:
            int r0 = r7.h
            r1 = 34
            if (r0 == r1) goto L_0x00d7
            r2 = 92
            if (r0 != r2) goto L_0x00c7
            r3 = -1
            if (r0 != r3) goto L_0x0024
            int r0 = r7.d
            goto L_0x0028
        L_0x0024:
            int r0 = r7.d
            int r0 = r0 + -1
        L_0x0028:
            java.lang.StringBuilder r4 = r7.i
            char[] r5 = r7.f4055b
            int r6 = r7.j
            int r0 = r0 - r6
            r4.append(r5, r6, r0)
            r7.j = r3
            r7.OooO00o()
            int r0 = r7.h
            if (r0 == r1) goto L_0x00bc
            r1 = 47
            if (r0 == r1) goto L_0x00bc
            if (r0 == r2) goto L_0x00bc
            r1 = 98
            if (r0 == r1) goto L_0x00b4
            r1 = 102(0x66, float:1.43E-43)
            if (r0 == r1) goto L_0x00af
            r2 = 110(0x6e, float:1.54E-43)
            if (r0 == r2) goto L_0x00aa
            r2 = 114(0x72, float:1.6E-43)
            if (r0 == r2) goto L_0x00a5
            r2 = 116(0x74, float:1.63E-43)
            if (r0 == r2) goto L_0x00a0
            r2 = 117(0x75, float:1.64E-43)
            if (r0 != r2) goto L_0x0099
            r0 = 4
            char[] r2 = new char[r0]
            r3 = 0
        L_0x005d:
            if (r3 >= r0) goto L_0x008b
            r7.OooO00o()
            int r4 = r7.h
            r5 = 48
            if (r4 < r5) goto L_0x006c
            r5 = 57
            if (r4 <= r5) goto L_0x007a
        L_0x006c:
            r5 = 97
            if (r4 < r5) goto L_0x0072
            if (r4 <= r1) goto L_0x007a
        L_0x0072:
            r5 = 65
            if (r4 < r5) goto L_0x0084
            r5 = 70
            if (r4 > r5) goto L_0x0084
        L_0x007a:
            char r4 = (char) r4
            char r4 = (char) r4
            char r4 = (char) r4
            char r4 = (char) r4
            char r4 = (char) r4
            r2[r3] = r4
            int r3 = r3 + 1
            goto L_0x005d
        L_0x0084:
            java.lang.String r0 = "hexadecimal digit"
            com.d.a.i r0 = r7.Wja3o2vx62(r0)
            throw r0
        L_0x008b:
            java.lang.StringBuilder r0 = r7.i
            java.lang.String r1 = java.lang.String.valueOf(r2)
            r2 = 16
            int r1 = java.lang.Integer.parseInt(r1, r2)
            char r1 = (char) r1
            goto L_0x00b8
        L_0x0099:
            java.lang.String r0 = "valid escape sequence"
            com.d.a.i r0 = r7.Wja3o2vx62(r0)
            throw r0
        L_0x00a0:
            java.lang.StringBuilder r0 = r7.i
            r1 = 9
            goto L_0x00b8
        L_0x00a5:
            java.lang.StringBuilder r0 = r7.i
            r1 = 13
            goto L_0x00b8
        L_0x00aa:
            java.lang.StringBuilder r0 = r7.i
            r1 = 10
            goto L_0x00b8
        L_0x00af:
            java.lang.StringBuilder r0 = r7.i
            r1 = 12
            goto L_0x00b8
        L_0x00b4:
            java.lang.StringBuilder r0 = r7.i
            r1 = 8
        L_0x00b8:
            r0.append(r1)
            goto L_0x00c2
        L_0x00bc:
            java.lang.StringBuilder r1 = r7.i
            char r0 = (char) r0
            r1.append(r0)
        L_0x00c2:
            r7.OooO00o()
            goto L_0x0003
        L_0x00c7:
            r1 = 32
            if (r0 < r1) goto L_0x00d0
            r7.OooO00o()
            goto L_0x0014
        L_0x00d0:
            java.lang.String r0 = "valid string character"
            com.d.a.i r0 = r7.Wja3o2vx62(r0)
            throw r0
        L_0x00d7:
            java.lang.String r0 = r7.OooO0O0()
            r7.OooO00o()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.d.a.HISPj7KHQ7.cWbN6pumKk():java.lang.String");
    }

    public final void eyd3OXAZgV(char c2) {
        if (!R7N8DF4OVS(c2)) {
            throw Wja3o2vx62("'" + c2 + "'");
        }
    }
}
