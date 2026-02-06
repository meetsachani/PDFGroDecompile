package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.facebook.gamingservices.internal.TournamentShareDialogURIBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.jn;
import com.ironsource.ko;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.mbridge.msdk.thrid.okio.c;
import com.mbridge.msdk.thrid.okio.e;
import com.mbridge.msdk.thrid.okio.f;
import com.mbridge.msdk.thrid.okio.l;
import com.mbridge.msdk.thrid.okio.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

final class d {
    static final c[] a;

    /* renamed from: b  reason: collision with root package name */
    static final Map<f, Integer> f5935b = a();

    public static final class a {
        private final List<c> a;

        /* renamed from: b  reason: collision with root package name */
        private final e f5936b;
        private final int c;
        private int d;
        c[] e;
        int f;
        int g;
        int h;

        public a(int i, s sVar) {
            this(i, i, sVar);
        }

        private void a() {
            int i = this.d;
            int i2 = this.h;
            if (i >= i2) {
                return;
            }
            if (i == 0) {
                b();
            } else {
                b(i2 - i);
            }
        }

        private void b() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        private boolean d(int i) {
            return i >= 0 && i <= d.a.length - 1;
        }

        private void e(int i) throws IOException {
            if (d(i)) {
                this.a.add(d.a[i]);
                return;
            }
            int a2 = a(i - d.a.length);
            if (a2 >= 0) {
                c[] cVarArr = this.e;
                if (a2 < cVarArr.length) {
                    this.a.add(cVarArr[a2]);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private void g(int i) throws IOException {
            this.a.add(new c(c(i), e()));
        }

        private void h() throws IOException {
            this.a.add(new c(d.a(e()), e()));
        }

        public List<c> c() {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            return arrayList;
        }

        public void f() throws IOException {
            while (!this.f5936b.f()) {
                byte readByte = this.f5936b.readByte();
                byte b2 = readByte & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                if (b2 == 128) {
                    throw new IOException("index == 0");
                } else if ((readByte & 128) == 128) {
                    e(a((int) b2, 127) - 1);
                } else if (b2 == 64) {
                    g();
                } else if ((readByte & 64) == 64) {
                    f(a((int) b2, 63) - 1);
                } else if ((readByte & 32) == 32) {
                    int a2 = a((int) b2, 31);
                    this.d = a2;
                    if (a2 < 0 || a2 > this.c) {
                        throw new IOException("Invalid dynamic table size update " + this.d);
                    }
                    a();
                } else if (b2 == 16 || b2 == 0) {
                    h();
                } else {
                    g(a((int) b2, 15) - 1);
                }
            }
        }

        public a(int i, int i2, s sVar) {
            this.a = new ArrayList();
            this.e = new c[8];
            this.f = 7;
            this.g = 0;
            this.h = 0;
            this.c = i;
            this.d = i2;
            this.f5936b = l.a(sVar);
        }

        private int d() throws IOException {
            return this.f5936b.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }

        private f c(int i) throws IOException {
            if (d(i)) {
                return d.a[i].a;
            }
            int a2 = a(i - d.a.length);
            if (a2 >= 0) {
                c[] cVarArr = this.e;
                if (a2 < cVarArr.length) {
                    return cVarArr[a2].a;
                }
            }
            throw new IOException("Header index too large " + (i + 1));
        }

        private int a(int i) {
            return this.f + 1 + i;
        }

        private void g() throws IOException {
            a(-1, new c(d.a(e()), e()));
        }

        private void a(int i, c cVar) {
            this.a.add(cVar);
            int i2 = cVar.c;
            if (i != -1) {
                i2 -= this.e[a(i)].c;
            }
            int i3 = this.d;
            if (i2 > i3) {
                b();
                return;
            }
            int b2 = b((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                c[] cVarArr = this.e;
                if (i4 > cVarArr.length) {
                    c[] cVarArr2 = new c[(cVarArr.length * 2)];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f = this.e.length - 1;
                    this.e = cVarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.e[i5] = cVar;
                this.g++;
            } else {
                this.e[a(i) + b2 + i] = cVar;
            }
            this.h += i2;
        }

        private int b(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        c[] cVarArr = this.e;
                        int i4 = i2 + 1;
                        System.arraycopy(cVarArr, i4, cVarArr, i4 + i3, this.g);
                        this.f += i3;
                    } else {
                        int i5 = this.e[length].c;
                        i -= i5;
                        this.h -= i5;
                        this.g--;
                        i3++;
                    }
                }
                c[] cVarArr2 = this.e;
                int i42 = i2 + 1;
                System.arraycopy(cVarArr2, i42, cVarArr2, i42 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        public f e() throws IOException {
            int d2 = d();
            boolean z = (d2 & 128) == 128;
            int a2 = a(d2, 127);
            if (z) {
                return f.a(k.b().a(this.f5936b.c((long) a2)));
            }
            return this.f5936b.b((long) a2);
        }

        private void f(int i) throws IOException {
            a(-1, new c(c(i), e()));
        }

        public int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int d2 = d();
                if ((d2 & 128) == 0) {
                    return i2 + (d2 << i4);
                }
                i2 += (d2 & 127) << i4;
                i4 += 7;
            }
        }
    }

    public static final class b {
        private final c a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f5937b;
        private int c;
        private boolean d;
        int e;
        int f;
        c[] g;
        int h;
        int i;
        int j;

        public b(c cVar) {
            this(4096, true, cVar);
        }

        private int a(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    i3 = this.h;
                    if (length < i3 || i2 <= 0) {
                        c[] cVarArr = this.g;
                        int i5 = i3 + 1;
                        System.arraycopy(cVarArr, i5, cVarArr, i5 + i4, this.i);
                        c[] cVarArr2 = this.g;
                        int i6 = this.h + 1;
                        Arrays.fill(cVarArr2, i6, i6 + i4, (Object) null);
                        this.h += i4;
                    } else {
                        int i7 = this.g[length].c;
                        i2 -= i7;
                        this.j -= i7;
                        this.i--;
                        i4++;
                    }
                }
                c[] cVarArr3 = this.g;
                int i52 = i3 + 1;
                System.arraycopy(cVarArr3, i52, cVarArr3, i52 + i4, this.i);
                c[] cVarArr22 = this.g;
                int i62 = this.h + 1;
                Arrays.fill(cVarArr22, i62, i62 + i4, (Object) null);
                this.h += i4;
            }
            return i4;
        }

        private void b() {
            Arrays.fill(this.g, (Object) null);
            this.h = this.g.length - 1;
            this.i = 0;
            this.j = 0;
        }

        public b(int i2, boolean z, c cVar) {
            this.c = Integer.MAX_VALUE;
            this.g = new c[8];
            this.h = 7;
            this.i = 0;
            this.j = 0;
            this.e = i2;
            this.f = i2;
            this.f5937b = z;
            this.a = cVar;
        }

        public void b(int i2) {
            this.e = i2;
            int min = Math.min(i2, 16384);
            int i3 = this.f;
            if (i3 != min) {
                if (min < i3) {
                    this.c = Math.min(this.c, min);
                }
                this.d = true;
                this.f = min;
                a();
            }
        }

        private void a(c cVar) {
            int i2 = cVar.c;
            int i3 = this.f;
            if (i2 > i3) {
                b();
                return;
            }
            a((this.j + i2) - i3);
            int i4 = this.i + 1;
            c[] cVarArr = this.g;
            if (i4 > cVarArr.length) {
                c[] cVarArr2 = new c[(cVarArr.length * 2)];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.h = this.g.length - 1;
                this.g = cVarArr2;
            }
            int i5 = this.h;
            this.h = i5 - 1;
            this.g[i5] = cVar;
            this.i++;
            this.j += i2;
        }

        public void a(List<c> list) throws IOException {
            int i2;
            int i3;
            if (this.d) {
                int i4 = this.c;
                if (i4 < this.f) {
                    a(i4, 31, 32);
                }
                this.d = false;
                this.c = Integer.MAX_VALUE;
                a(this.f, 31, 32);
            }
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                c cVar = list.get(i5);
                f f2 = cVar.a.f();
                f fVar = cVar.f5934b;
                Integer num = d.f5935b.get(f2);
                if (num != null) {
                    int intValue = num.intValue();
                    i2 = intValue + 1;
                    if (i2 > 1 && i2 < 8) {
                        c[] cVarArr = d.a;
                        if (com.mbridge.msdk.thrid.okhttp.internal.c.a((Object) cVarArr[intValue].f5934b, (Object) fVar)) {
                            i3 = i2;
                        } else if (com.mbridge.msdk.thrid.okhttp.internal.c.a((Object) cVarArr[i2].f5934b, (Object) fVar)) {
                            int i6 = i2;
                            i2 = intValue + 2;
                            i3 = i6;
                        }
                    }
                    i3 = i2;
                    i2 = -1;
                } else {
                    i3 = -1;
                    i2 = -1;
                }
                if (i2 == -1) {
                    int i7 = this.h + 1;
                    int length = this.g.length;
                    while (true) {
                        if (i7 >= length) {
                            break;
                        }
                        if (com.mbridge.msdk.thrid.okhttp.internal.c.a((Object) this.g[i7].a, (Object) f2)) {
                            if (com.mbridge.msdk.thrid.okhttp.internal.c.a((Object) this.g[i7].f5934b, (Object) fVar)) {
                                i2 = (i7 - this.h) + d.a.length;
                                break;
                            } else if (i3 == -1) {
                                i3 = (i7 - this.h) + d.a.length;
                            }
                        }
                        i7++;
                    }
                }
                if (i2 != -1) {
                    a(i2, 127, 128);
                } else if (i3 == -1) {
                    this.a.writeByte(64);
                    a(f2);
                    a(fVar);
                    a(cVar);
                } else if (!f2.b(c.d) || c.i.equals(f2)) {
                    a(i3, 63, 64);
                    a(fVar);
                    a(cVar);
                } else {
                    a(i3, 15, 0);
                    a(fVar);
                }
            }
        }

        public void a(int i2, int i3, int i4) {
            if (i2 < i3) {
                this.a.writeByte(i2 | i4);
                return;
            }
            this.a.writeByte(i4 | i3);
            int i5 = i2 - i3;
            while (i5 >= 128) {
                this.a.writeByte(128 | (i5 & 127));
                i5 >>>= 7;
            }
            this.a.writeByte(i5);
        }

        public void a(f fVar) throws IOException {
            if (!this.f5937b || k.b().a(fVar) >= fVar.e()) {
                a(fVar.e(), 127, 0);
                this.a.a(fVar);
                return;
            }
            c cVar = new c();
            k.b().a(fVar, cVar);
            f o = cVar.o();
            a(o.e(), 127, 128);
            this.a.a(o);
        }

        private void a() {
            int i2 = this.f;
            int i3 = this.j;
            if (i2 >= i3) {
                return;
            }
            if (i2 == 0) {
                b();
            } else {
                a(i3 - i2);
            }
        }
    }

    static {
        c cVar = r1;
        c cVar2 = new c(c.i, "");
        c cVar3 = r2;
        f fVar = c.f;
        c cVar4 = new c(fVar, ko.a);
        c cVar5 = r4;
        c cVar6 = new c(fVar, ko.f4878b);
        c cVar7 = r4;
        f fVar2 = c.g;
        c cVar8 = new c(fVar2, RemoteSettings.FORWARD_SLASH_STRING);
        c cVar9 = r6;
        c cVar10 = new c(fVar2, "/index.html");
        c cVar11 = r6;
        f fVar3 = c.h;
        c cVar12 = new c(fVar3, "http");
        c cVar13 = r8;
        c cVar14 = new c(fVar3, TournamentShareDialogURIBuilder.scheme);
        c cVar15 = r8;
        f fVar4 = c.e;
        c cVar16 = new c(fVar4, "200");
        c cVar17 = r9;
        c cVar18 = new c(fVar4, "204");
        c cVar19 = r10;
        c cVar20 = new c(fVar4, "206");
        c cVar21 = r11;
        c cVar22 = new c(fVar4, "304");
        c cVar23 = r12;
        c cVar24 = new c(fVar4, "400");
        c cVar25 = r13;
        c cVar26 = cVar;
        c cVar27 = new c(fVar4, "404");
        c cVar28 = r0;
        c cVar29 = cVar3;
        c cVar30 = new c(fVar4, "500");
        c cVar31 = r0;
        c cVar32 = new c("accept-charset", "");
        String str = "";
        c cVar33 = r0;
        c cVar34 = new c("accept-encoding", "gzip, deflate");
        c cVar35 = r0;
        c cVar36 = new c("accept-language", str);
        c cVar37 = r0;
        c cVar38 = new c("accept-ranges", str);
        c cVar39 = r0;
        c cVar40 = new c("accept", str);
        c cVar41 = r0;
        c cVar42 = new c("access-control-allow-origin", str);
        c cVar43 = r0;
        c cVar44 = new c(IronSourceSegment.AGE, str);
        c cVar45 = r0;
        c cVar46 = new c("allow", str);
        c cVar47 = r0;
        c cVar48 = new c("authorization", str);
        c cVar49 = r0;
        c cVar50 = new c("cache-control", str);
        c cVar51 = r0;
        c cVar52 = new c("content-disposition", str);
        c cVar53 = r0;
        c cVar54 = new c("content-encoding", str);
        c cVar55 = r0;
        c cVar56 = new c("content-language", str);
        c cVar57 = r0;
        c cVar58 = new c("content-length", str);
        c cVar59 = r0;
        c cVar60 = new c("content-location", str);
        c cVar61 = r0;
        c cVar62 = new c("content-range", str);
        c cVar63 = r0;
        c cVar64 = new c("content-type", str);
        c cVar65 = r0;
        c cVar66 = new c("cookie", str);
        c cVar67 = r0;
        c cVar68 = new c("date", str);
        c cVar69 = r0;
        c cVar70 = new c(DownloadModel.ETAG, str);
        c cVar71 = r0;
        c cVar72 = new c("expect", str);
        c cVar73 = r0;
        c cVar74 = new c("expires", str);
        c cVar75 = r0;
        c cVar76 = new c(Constants.MessagePayloadKeys.FROM, str);
        c cVar77 = r0;
        c cVar78 = new c("host", str);
        c cVar79 = r0;
        c cVar80 = new c("if-match", str);
        c cVar81 = r0;
        c cVar82 = new c("if-modified-since", str);
        c cVar83 = r0;
        c cVar84 = new c("if-none-match", str);
        c cVar85 = r0;
        c cVar86 = new c("if-range", str);
        c cVar87 = r0;
        c cVar88 = new c("if-unmodified-since", str);
        c cVar89 = r0;
        c cVar90 = new c("last-modified", str);
        c cVar91 = r0;
        c cVar92 = new c("link", str);
        c cVar93 = r0;
        c cVar94 = new c(FirebaseAnalytics.Param.LOCATION, str);
        c cVar95 = r0;
        c cVar96 = new c("max-forwards", str);
        c cVar97 = r0;
        c cVar98 = new c("proxy-authenticate", str);
        c cVar99 = r0;
        c cVar100 = new c("proxy-authorization", str);
        c cVar101 = r0;
        c cVar102 = new c("range", str);
        c cVar103 = r0;
        c cVar104 = new c("referer", str);
        c cVar105 = r0;
        c cVar106 = new c(ToolBar.REFRESH, str);
        c cVar107 = r0;
        c cVar108 = new c("retry-after", str);
        c cVar109 = r0;
        c cVar110 = new c(jn.a, str);
        c cVar111 = r0;
        c cVar112 = new c("set-cookie", str);
        c cVar113 = r0;
        c cVar114 = new c("strict-transport-security", str);
        c cVar115 = r0;
        c cVar116 = new c("transfer-encoding", str);
        c cVar117 = r0;
        c cVar118 = new c("user-agent", str);
        c cVar119 = r0;
        c cVar120 = new c("vary", str);
        c cVar121 = r0;
        c cVar122 = new c("via", str);
        c cVar123 = r0;
        c cVar124 = new c("www-authenticate", str);
        a = new c[]{cVar26, cVar29, cVar5, cVar7, cVar9, cVar11, cVar13, cVar15, cVar17, cVar19, cVar21, cVar23, cVar25, cVar28, cVar31, cVar33, cVar35, cVar37, cVar39, cVar41, cVar43, cVar45, cVar47, cVar49, cVar51, cVar53, cVar55, cVar57, cVar59, cVar61, cVar63, cVar65, cVar67, cVar69, cVar71, cVar73, cVar75, cVar77, cVar79, cVar81, cVar83, cVar85, cVar87, cVar89, cVar91, cVar93, cVar95, cVar97, cVar99, cVar101, cVar103, cVar105, cVar107, cVar109, cVar111, cVar113, cVar115, cVar117, cVar119, cVar121, cVar123};
    }

    private static Map<f, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int i = 0;
        while (true) {
            c[] cVarArr = a;
            if (i >= cVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cVarArr[i].a)) {
                linkedHashMap.put(cVarArr[i].a, Integer.valueOf(i));
            }
            i++;
        }
    }

    public static f a(f fVar) throws IOException {
        int e = fVar.e();
        int i = 0;
        while (i < e) {
            byte a2 = fVar.a(i);
            if (a2 < 65 || a2 > 90) {
                i++;
            } else {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + fVar.h());
            }
        }
        return fVar;
    }
}
