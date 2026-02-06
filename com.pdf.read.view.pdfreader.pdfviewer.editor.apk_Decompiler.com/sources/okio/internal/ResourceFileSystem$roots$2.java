package okio.internal;

import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oooOO.C8768OooO;
import oOOO0O0O.oO0oooOO.C8787OooOo;

final class ResourceFileSystem$roots$2 extends Lambda implements Function0<List<? extends Pair<? extends C8768OooO, ? extends C8787OooOo>>> {
    final /* synthetic */ ClassLoader $classLoader;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ResourceFileSystem$roots$2(ClassLoader classLoader) {
        super(0);
        this.$classLoader = classLoader;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x027a, code lost:
        r13 = r13 + 1;
        r16 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0287, code lost:
        throw new java.io.IOException("bad zip: local file header offset >= central directory offset");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0288, code lost:
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, (java.lang.Throwable) null);
        r7 = new oOOO0O0O.oO0oooOO.C8802Oooo0OO(r3, r5, okio.internal.eyd3OXAZgV.HISPj7KHQ7(r6), r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0297, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r10, (java.lang.Throwable) null);
        r6 = new kotlin.Pair(r7, okio.internal.Wja3o2vx62.ROOT);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:?, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x02b2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x02b3, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x02b7, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x02bf, code lost:
        throw new java.io.IOException("unsupported zip: spanned");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x011d, code lost:
        r6 = r9.eyd3OXAZgV() & 65535;
        r13 = r9.eyd3OXAZgV() & 65535;
        r14 = (long) (r9.eyd3OXAZgV() & 65535);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0134, code lost:
        r26 = r0;
        r16 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x013f, code lost:
        if (r14 != ((long) (r9.eyd3OXAZgV() & 65535))) goto L_0x02ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0141, code lost:
        if (r6 != 0) goto L_0x02ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0143, code lost:
        if (r13 != 0) goto L_0x02ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r9.skip(4);
        r20 = new oOOO0O0O.oOo00oo0.C9908DxDJysLV5r(r14, ((long) r9.oo0o0Oo()) & 4294967295L, r9.eyd3OXAZgV() & 65535);
        r1 = r9.DxDJysLV5r((long) r20.Wja3o2vx62());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r9.close();
        r11 = r11 - ((long) 20);
        r13 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x017c, code lost:
        if (r11 <= 0) goto L_0x023c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x017e, code lost:
        r6 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r10.Oooo000(r11));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x018d, code lost:
        if (r6.oo0o0Oo() != 117853008) goto L_0x022a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x018f, code lost:
        r8 = r6.oo0o0Oo();
        r11 = r6.Oooo0oO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x019c, code lost:
        if (r6.oo0o0Oo() != 1) goto L_0x0224;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x019e, code lost:
        if (r8 != 0) goto L_0x0224;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x01a0, code lost:
        r8 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r10.Oooo000(r11));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        r9 = r8.oo0o0Oo();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01af, code lost:
        if (r9 != 101075792) goto L_0x01f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01b1, code lost:
        r8.skip(12);
        r9 = r8.oo0o0Oo();
        r11 = r8.oo0o0Oo();
        r19 = r8.Oooo0oO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x01c8, code lost:
        if (r19 != r8.Oooo0oO()) goto L_0x01f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01ca, code lost:
        if (r9 != 0) goto L_0x01f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x01cc, code lost:
        if (r11 != 0) goto L_0x01f0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x01ce, code lost:
        r8.skip(8);
        r18 = new oOOO0O0O.oOo00oo0.C9908DxDJysLV5r(r19, r8.Oooo0oO(), r20.Wja3o2vx62());
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r8, (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01e8, code lost:
        r0 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01ea, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x01eb, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x01ed, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x01f5, code lost:
        throw new java.io.IOException("unsupported zip: spanned");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x021c, code lost:
        throw new java.io.IOException("bad zip: expected " + okio.internal.eyd3OXAZgV.Wja3o2vx62(101075792) + " but was " + okio.internal.eyd3OXAZgV.Wja3o2vx62(r9));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:?, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x021e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x021f, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r8, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0223, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0229, code lost:
        throw new java.io.IOException("unsupported zip: spanned");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x022a, code lost:
        r7 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, (java.lang.Throwable) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:?, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0236, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x023b, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x023c, code lost:
        r6 = new java.util.ArrayList();
        r7 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r10.Oooo000(r0.HISPj7KHQ7()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:?, code lost:
        r8 = r0.eyd3OXAZgV();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0253, code lost:
        if (r13 >= r8) goto L_0x0288;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0255, code lost:
        r11 = okio.internal.eyd3OXAZgV.eyd3OXAZgV(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0263, code lost:
        if (r11.R7N8DF4OVS() >= r0.HISPj7KHQ7()) goto L_0x0280;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0265, code lost:
        r15 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0271, code lost:
        if (((java.lang.Boolean) r15.invoke(r11)).booleanValue() == false) goto L_0x027a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0273, code lost:
        r6.add(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0277, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0278, code lost:
        r1 = r0;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<kotlin.Pair<oOOO0O0O.oO0oooOO.C8768OooO, oOOO0O0O.oO0oooOO.C8787OooOo>> invoke() {
        /*
            r27 = this;
            oOOO0O0O.oOo00oo0.R7N8DF4OVS r0 = okio.internal.Wja3o2vx62.Companion
            r1 = r27
            java.lang.ClassLoader r2 = r1.$classLoader
            r0.getClass()
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = ""
            java.util.Enumeration r0 = r2.getResources(r0)
            java.lang.String r3 = "getResources(\"\")"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)
            java.util.ArrayList r0 = java.util.Collections.list(r0)
            java.lang.String r3 = "list(this)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x002d:
            boolean r5 = r0.hasNext()
            java.lang.String r7 = "it"
            if (r5 == 0) goto L_0x0070
            java.lang.Object r5 = r0.next()
            java.net.URL r5 = (java.net.URL) r5
            oOOO0O0O.oOo00oo0.R7N8DF4OVS r8 = okio.internal.Wja3o2vx62.Companion
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r7)
            r8.getClass()
            java.lang.String r7 = r5.getProtocol()
            java.lang.String r8 = "file"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 != 0) goto L_0x0053
            r6 = 0
            goto L_0x006a
        L_0x0053:
            oOOO0O0O.oO0oooOO.OooOOoo r6 = oOOO0O0O.oO0oooOO.C8768OooO.HISPj7KHQ7
            java.lang.String r7 = oOOO0O0O.oO0oooOO.C8787OooOo.o0000OO0
            java.io.File r7 = new java.io.File
            java.net.URI r5 = r5.toURI()
            r7.<init>(r5)
            oOOO0O0O.oO0oooOO.OooOo r5 = oOOO0O0O.oO0O00o.C7678HISPj7KHQ7.DxDJysLV5r(r7)
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r6, r5)
            r6 = r7
        L_0x006a:
            if (r6 == 0) goto L_0x002d
            r4.add(r6)
            goto L_0x002d
        L_0x0070:
            java.lang.String r0 = "META-INF/MANIFEST.MF"
            java.util.Enumeration r0 = r2.getResources(r0)
            java.lang.String r2 = "getResources(\"META-INF/MANIFEST.MF\")"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r2)
            java.util.ArrayList r0 = java.util.Collections.list(r0)
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r3)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x008b:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0300
            java.lang.Object r3 = r0.next()
            java.net.URL r3 = (java.net.URL) r3
            oOOO0O0O.oOo00oo0.R7N8DF4OVS r5 = okio.internal.Wja3o2vx62.Companion
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r7)
            r5.getClass()
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "toString()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r5)
            r5 = 0
            java.lang.String r8 = "jar:file:"
            boolean r5 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o0ooOOo(r3, r8, r5)
            if (r5 != 0) goto L_0x00bb
        L_0x00b3:
            r26 = r0
            r17 = r7
            r0 = 0
            r6 = 0
            goto L_0x02a4
        L_0x00bb:
            r5 = 6
            java.lang.String r8 = "!"
            int r5 = oOOO0O0O.oO0oOo00.OooOO0.o0000(r3, r8, r5)
            r8 = -1
            if (r5 != r8) goto L_0x00c6
            goto L_0x00b3
        L_0x00c6:
            java.lang.String r8 = oOOO0O0O.oO0oooOO.C8787OooOo.o0000OO0
            java.io.File r8 = new java.io.File
            r9 = 4
            java.lang.String r3 = r3.substring(r9, r5)
            java.lang.String r5 = "this as java.lang.String…ing(startIndex, endIndex)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r5)
            java.net.URI r3 = java.net.URI.create(r3)
            r8.<init>(r3)
            oOOO0O0O.oO0oooOO.OooOo r3 = oOOO0O0O.oO0O00o.C7678HISPj7KHQ7.DxDJysLV5r(r8)
            oOOO0O0O.oO0oooOO.OooOOoo r5 = oOOO0O0O.oO0oooOO.C8768OooO.HISPj7KHQ7
            okio.internal.ResourceFileSystem$Companion$toJarRoot$zip$1 r8 = okio.internal.ResourceFileSystem$Companion$toJarRoot$zip$1.INSTANCE
            java.lang.String r9 = "not a zip: size="
            java.lang.String r10 = "fileSystem"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r10)
            java.lang.String r10 = "predicate"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r10)
            oOOO0O0O.oO0oooOO.OooO0oO r10 = r5.OooO0OO(r3)
            long r11 = r10.OooOoOO()     // Catch:{ all -> 0x0231 }
            r13 = 22
            long r13 = (long) r13     // Catch:{ all -> 0x0231 }
            long r11 = r11 - r13
            r13 = 0
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 < 0) goto L_0x02e3
            r15 = 65536(0x10000, double:3.2379E-319)
            r17 = r7
            long r6 = r11 - r15
            long r6 = java.lang.Math.max(r6, r13)     // Catch:{ all -> 0x0231 }
        L_0x010c:
            oOOO0O0O.oO0oooOO.OooO0o r9 = r10.Oooo000(r11)     // Catch:{ all -> 0x0231 }
            oOOO0O0O.oO0oooOO.OooOoOO r9 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r9)     // Catch:{ all -> 0x0231 }
            int r15 = r9.oo0o0Oo()     // Catch:{ all -> 0x02b8 }
            r13 = 101010256(0x6054b50, float:2.506985E-35)
            if (r15 != r13) goto L_0x02c0
            short r6 = r9.eyd3OXAZgV()     // Catch:{ all -> 0x02b8 }
            r7 = 65535(0xffff, float:9.1834E-41)
            r6 = r6 & r7
            short r13 = r9.eyd3OXAZgV()     // Catch:{ all -> 0x02b8 }
            r13 = r13 & r7
            short r14 = r9.eyd3OXAZgV()     // Catch:{ all -> 0x02b8 }
            r14 = r14 & r7
            long r14 = (long) r14     // Catch:{ all -> 0x02b8 }
            short r16 = r9.eyd3OXAZgV()     // Catch:{ all -> 0x02b8 }
            r26 = r0
            r0 = r16 & r7
            r16 = r8
            long r7 = (long) r0
            int r0 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            java.lang.String r7 = "unsupported zip: spanned"
            if (r0 != 0) goto L_0x02ba
            if (r6 != 0) goto L_0x02ba
            if (r13 != 0) goto L_0x02ba
            r0 = 4
            r9.skip(r0)     // Catch:{ all -> 0x02b8 }
            int r0 = r9.oo0o0Oo()     // Catch:{ all -> 0x02b8 }
            long r0 = (long) r0     // Catch:{ all -> 0x02b8 }
            r21 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r23 = r0 & r21
            short r0 = r9.eyd3OXAZgV()     // Catch:{ all -> 0x02b8 }
            r1 = 65535(0xffff, float:9.1834E-41)
            r25 = r0 & r1
            oOOO0O0O.oOo00oo0.DxDJysLV5r r0 = new oOOO0O0O.oOo00oo0.DxDJysLV5r     // Catch:{ all -> 0x02b8 }
            r20 = r0
            r21 = r14
            r20.<init>(r21, r23, r25)     // Catch:{ all -> 0x02b8 }
            int r1 = r0.Wja3o2vx62()     // Catch:{ all -> 0x02b8 }
            long r13 = (long) r1     // Catch:{ all -> 0x02b8 }
            java.lang.String r1 = r9.DxDJysLV5r(r13)     // Catch:{ all -> 0x02b8 }
            r9.close()     // Catch:{ all -> 0x0231 }
            r6 = 20
            long r8 = (long) r6     // Catch:{ all -> 0x0231 }
            long r11 = r11 - r8
            r13 = 0
            int r6 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r6 <= 0) goto L_0x023c
            oOOO0O0O.oO0oooOO.OooO0o r6 = r10.Oooo000(r11)     // Catch:{ all -> 0x0231 }
            oOOO0O0O.oO0oooOO.OooOoOO r6 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r6)     // Catch:{ all -> 0x0231 }
            int r8 = r6.oo0o0Oo()     // Catch:{ all -> 0x01ea }
            r9 = 117853008(0x7064b50, float:1.0103172E-34)
            if (r8 != r9) goto L_0x022a
            int r8 = r6.oo0o0Oo()     // Catch:{ all -> 0x01ea }
            long r11 = r6.Oooo0oO()     // Catch:{ all -> 0x01ea }
            int r9 = r6.oo0o0Oo()     // Catch:{ all -> 0x01ea }
            r15 = 1
            if (r9 != r15) goto L_0x0224
            if (r8 != 0) goto L_0x0224
            oOOO0O0O.oO0oooOO.OooO0o r8 = r10.Oooo000(r11)     // Catch:{ all -> 0x01ea }
            oOOO0O0O.oO0oooOO.OooOoOO r8 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r8)     // Catch:{ all -> 0x01ea }
            int r9 = r8.oo0o0Oo()     // Catch:{ all -> 0x01ed }
            r11 = 101075792(0x6064b50, float:2.525793E-35)
            if (r9 != r11) goto L_0x01f6
            r11 = 12
            r8.skip(r11)     // Catch:{ all -> 0x01ed }
            int r9 = r8.oo0o0Oo()     // Catch:{ all -> 0x01ed }
            int r11 = r8.oo0o0Oo()     // Catch:{ all -> 0x01ed }
            long r19 = r8.Oooo0oO()     // Catch:{ all -> 0x01ed }
            long r21 = r8.Oooo0oO()     // Catch:{ all -> 0x01ed }
            int r12 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
            if (r12 != 0) goto L_0x01f0
            if (r9 != 0) goto L_0x01f0
            if (r11 != 0) goto L_0x01f0
            r11 = 8
            r8.skip(r11)     // Catch:{ all -> 0x01ed }
            long r21 = r8.Oooo0oO()     // Catch:{ all -> 0x01ed }
            oOOO0O0O.oOo00oo0.DxDJysLV5r r7 = new oOOO0O0O.oOo00oo0.DxDJysLV5r     // Catch:{ all -> 0x01ed }
            int r23 = r0.Wja3o2vx62()     // Catch:{ all -> 0x01ed }
            r18 = r7
            r18.<init>(r19, r21, r23)     // Catch:{ all -> 0x01ed }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x01ed }
            r0 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r8, r0)     // Catch:{ all -> 0x01ea }
            r0 = r7
            goto L_0x022a
        L_0x01ea:
            r0 = move-exception
            r1 = r0
            goto L_0x0235
        L_0x01ed:
            r0 = move-exception
            r1 = r0
            goto L_0x021d
        L_0x01f0:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x01ed }
            r0.<init>(r7)     // Catch:{ all -> 0x01ed }
            throw r0     // Catch:{ all -> 0x01ed }
        L_0x01f6:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x01ed }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x01ed }
            r1.<init>()     // Catch:{ all -> 0x01ed }
            java.lang.String r2 = "bad zip: expected "
            r1.append(r2)     // Catch:{ all -> 0x01ed }
            java.lang.String r2 = okio.internal.eyd3OXAZgV.Wja3o2vx62(r11)     // Catch:{ all -> 0x01ed }
            r1.append(r2)     // Catch:{ all -> 0x01ed }
            java.lang.String r2 = " but was "
            r1.append(r2)     // Catch:{ all -> 0x01ed }
            java.lang.String r2 = okio.internal.eyd3OXAZgV.Wja3o2vx62(r9)     // Catch:{ all -> 0x01ed }
            r1.append(r2)     // Catch:{ all -> 0x01ed }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x01ed }
            r0.<init>(r1)     // Catch:{ all -> 0x01ed }
            throw r0     // Catch:{ all -> 0x01ed }
        L_0x021d:
            throw r1     // Catch:{ all -> 0x021e }
        L_0x021e:
            r0 = move-exception
            r2 = r0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r8, r1)     // Catch:{ all -> 0x01ea }
            throw r2     // Catch:{ all -> 0x01ea }
        L_0x0224:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x01ea }
            r0.<init>(r7)     // Catch:{ all -> 0x01ea }
            throw r0     // Catch:{ all -> 0x01ea }
        L_0x022a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x01ea }
            r7 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r7)     // Catch:{ all -> 0x0231 }
            goto L_0x023c
        L_0x0231:
            r0 = move-exception
            r1 = r0
            goto L_0x02f9
        L_0x0235:
            throw r1     // Catch:{ all -> 0x0236 }
        L_0x0236:
            r0 = move-exception
            r2 = r0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r1)     // Catch:{ all -> 0x0231 }
            throw r2     // Catch:{ all -> 0x0231 }
        L_0x023c:
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x0231 }
            r6.<init>()     // Catch:{ all -> 0x0231 }
            long r7 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x0231 }
            oOOO0O0O.oO0oooOO.OooO0o r7 = r10.Oooo000(r7)     // Catch:{ all -> 0x0231 }
            oOOO0O0O.oO0oooOO.OooOoOO r7 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r7)     // Catch:{ all -> 0x0231 }
            long r8 = r0.eyd3OXAZgV()     // Catch:{ all -> 0x0277 }
        L_0x0251:
            int r11 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r11 >= 0) goto L_0x0288
            oOOO0O0O.oOo00oo0.cWbN6pumKk r11 = okio.internal.eyd3OXAZgV.eyd3OXAZgV(r7)     // Catch:{ all -> 0x0277 }
            long r18 = r11.R7N8DF4OVS()     // Catch:{ all -> 0x0277 }
            long r20 = r0.HISPj7KHQ7()     // Catch:{ all -> 0x0277 }
            int r12 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r12 >= 0) goto L_0x0280
            r15 = r16
            java.lang.Object r12 = r15.invoke(r11)     // Catch:{ all -> 0x0277 }
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0277 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0277 }
            if (r12 == 0) goto L_0x027a
            r6.add(r11)     // Catch:{ all -> 0x0277 }
            goto L_0x027a
        L_0x0277:
            r0 = move-exception
            r1 = r0
            goto L_0x02b1
        L_0x027a:
            r11 = 1
            long r13 = r13 + r11
            r16 = r15
            goto L_0x0251
        L_0x0280:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0277 }
            java.lang.String r1 = "bad zip: local file header offset >= central directory offset"
            r0.<init>(r1)     // Catch:{ all -> 0x0277 }
            throw r0     // Catch:{ all -> 0x0277 }
        L_0x0288:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0277 }
            r0 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r0)     // Catch:{ all -> 0x0231 }
            java.util.LinkedHashMap r6 = okio.internal.eyd3OXAZgV.HISPj7KHQ7(r6)     // Catch:{ all -> 0x0231 }
            oOOO0O0O.oO0oooOO.Oooo0OO r7 = new oOOO0O0O.oO0oooOO.Oooo0OO     // Catch:{ all -> 0x0231 }
            r7.<init>(r3, r5, r6, r1)     // Catch:{ all -> 0x0231 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r10, r0)
            oOOO0O0O.oO0oooOO.OooOo r1 = okio.internal.Wja3o2vx62.ROOT
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r7, r1)
            r6 = r3
        L_0x02a4:
            if (r6 == 0) goto L_0x02a9
            r2.add(r6)
        L_0x02a9:
            r1 = r27
            r7 = r17
            r0 = r26
            goto L_0x008b
        L_0x02b1:
            throw r1     // Catch:{ all -> 0x02b2 }
        L_0x02b2:
            r0 = move-exception
            r2 = r0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r7, r1)     // Catch:{ all -> 0x0231 }
            throw r2     // Catch:{ all -> 0x0231 }
        L_0x02b8:
            r0 = move-exception
            goto L_0x02df
        L_0x02ba:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x02b8 }
            r0.<init>(r7)     // Catch:{ all -> 0x02b8 }
            throw r0     // Catch:{ all -> 0x02b8 }
        L_0x02c0:
            r26 = r0
            r15 = r8
            r0 = 0
            r13 = 0
            r9.close()     // Catch:{ all -> 0x0231 }
            r8 = -1
            long r11 = r11 + r8
            int r1 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r1 < 0) goto L_0x02d7
            r1 = r27
            r8 = r15
            r0 = r26
            goto L_0x010c
        L_0x02d7:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0231 }
            java.lang.String r1 = "not a zip: end of central directory signature not found"
            r0.<init>(r1)     // Catch:{ all -> 0x0231 }
            throw r0     // Catch:{ all -> 0x0231 }
        L_0x02df:
            r9.close()     // Catch:{ all -> 0x0231 }
            throw r0     // Catch:{ all -> 0x0231 }
        L_0x02e3:
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0231 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0231 }
            r1.<init>(r9)     // Catch:{ all -> 0x0231 }
            long r2 = r10.OooOoOO()     // Catch:{ all -> 0x0231 }
            r1.append(r2)     // Catch:{ all -> 0x0231 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0231 }
            r0.<init>(r1)     // Catch:{ all -> 0x0231 }
            throw r0     // Catch:{ all -> 0x0231 }
        L_0x02f9:
            throw r1     // Catch:{ all -> 0x02fa }
        L_0x02fa:
            r0 = move-exception
            r2 = r0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r10, r1)
            throw r2
        L_0x0300:
            java.util.ArrayList r0 = oOOO0O0O.oO0oO0.OooOO0.o0000OOo(r2, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.internal.ResourceFileSystem$roots$2.invoke():java.util.List");
    }
}
