package oOOO0O0O.oO00oooo;

import com.google.protobuf.C5705OooOooO;
import java.lang.ref.Reference;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.oO00ooOo.o0O0O00;

/* renamed from: oOOO0O0O.oO00oooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7662Wja3o2vx62 implements o0O0O00 {
    private static final ThreadLocal<Reference<byte[]>> bufs = new ThreadLocal<>();
    private final oOOO0O0O.o0o00oo0.o0O0O00 defaultInstance;
    private final o00000O parser;
    private final int recursionLimit = -1;

    public C7662Wja3o2vx62(C5705OooOooO oooOooO) {
        C5505OooOOO0.OoooO0O(oooOooO, "defaultInstance cannot be null");
        this.defaultInstance = oooOooO;
        this.parser = oooOooO.getParserForType();
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0018 */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x001d A[Catch:{ IOException -> 0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x004d A[Catch:{ IOException -> 0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x005b A[Catch:{ IOException -> 0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0060 A[Catch:{ IOException -> 0x003d }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0059 A[EDGE_INSN: B:56:0x0059->B:30:0x0059 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0o00oo0.o0O0O00 HISPj7KHQ7(java.io.InputStream r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof oOOO0O0O.oO00oooo.C7661HISPj7KHQ7
            if (r0 == 0) goto L_0x0018
            r0 = r7
            oOOO0O0O.oO00oooo.HISPj7KHQ7 r0 = (oOOO0O0O.oO00oooo.C7661HISPj7KHQ7) r0
            oOOO0O0O.o0o00oo0.o00000O r0 = r0.DxDJysLV5r()
            oOOO0O0O.o0o00oo0.o00000O r1 = r6.parser
            if (r0 != r1) goto L_0x0018
            r0 = r7
            oOOO0O0O.oO00oooo.HISPj7KHQ7 r0 = (oOOO0O0O.oO00oooo.C7661HISPj7KHQ7) r0     // Catch:{ IllegalStateException -> 0x0018 }
            oOOO0O0O.o0o00oo0.o0O0O00 r7 = r0.eyd3OXAZgV()     // Catch:{ IllegalStateException -> 0x0018 }
            goto L_0x00a9
        L_0x0018:
            boolean r0 = r7 instanceof oOOO0O0O.oO00ooOo.C7598OoooOOo     // Catch:{ IOException -> 0x003d }
            r1 = 0
            if (r0 == 0) goto L_0x0086
            int r0 = r7.available()     // Catch:{ IOException -> 0x003d }
            if (r0 <= 0) goto L_0x0081
            r2 = 4194304(0x400000, float:5.877472E-39)
            if (r0 > r2) goto L_0x0081
            java.lang.ThreadLocal<java.lang.ref.Reference<byte[]>> r2 = bufs     // Catch:{ IOException -> 0x003d }
            java.lang.Object r3 = r2.get()     // Catch:{ IOException -> 0x003d }
            java.lang.ref.Reference r3 = (java.lang.ref.Reference) r3     // Catch:{ IOException -> 0x003d }
            if (r3 == 0) goto L_0x0040
            java.lang.Object r3 = r3.get()     // Catch:{ IOException -> 0x003d }
            byte[] r3 = (byte[]) r3     // Catch:{ IOException -> 0x003d }
            if (r3 == 0) goto L_0x0040
            int r4 = r3.length     // Catch:{ IOException -> 0x003d }
            if (r4 >= r0) goto L_0x004a
            goto L_0x0040
        L_0x003d:
            r7 = move-exception
            goto L_0x00c2
        L_0x0040:
            byte[] r3 = new byte[r0]     // Catch:{ IOException -> 0x003d }
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference     // Catch:{ IOException -> 0x003d }
            r4.<init>(r3)     // Catch:{ IOException -> 0x003d }
            r2.set(r4)     // Catch:{ IOException -> 0x003d }
        L_0x004a:
            r2 = r0
        L_0x004b:
            if (r2 <= 0) goto L_0x0059
            int r4 = r0 - r2
            int r4 = r7.read(r3, r4, r2)     // Catch:{ IOException -> 0x003d }
            r5 = -1
            if (r4 != r5) goto L_0x0057
            goto L_0x0059
        L_0x0057:
            int r2 = r2 - r4
            goto L_0x004b
        L_0x0059:
            if (r2 != 0) goto L_0x0060
            com.google.protobuf.OyIbF7L6XB r0 = com.google.protobuf.OyIbF7L6XB.newInstance(r3, r1, r0)     // Catch:{ IOException -> 0x003d }
            goto L_0x0087
        L_0x0060:
            int r7 = r0 - r2
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ IOException -> 0x003d }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x003d }
            r2.<init>()     // Catch:{ IOException -> 0x003d }
            java.lang.String r3 = "size inaccurate: "
            r2.append(r3)     // Catch:{ IOException -> 0x003d }
            r2.append(r0)     // Catch:{ IOException -> 0x003d }
            java.lang.String r0 = " != "
            r2.append(r0)     // Catch:{ IOException -> 0x003d }
            r2.append(r7)     // Catch:{ IOException -> 0x003d }
            java.lang.String r7 = r2.toString()     // Catch:{ IOException -> 0x003d }
            r1.<init>(r7)     // Catch:{ IOException -> 0x003d }
            throw r1     // Catch:{ IOException -> 0x003d }
        L_0x0081:
            if (r0 != 0) goto L_0x0086
            oOOO0O0O.o0o00oo0.o0O0O00 r7 = r6.defaultInstance     // Catch:{ IOException -> 0x003d }
            goto L_0x00a9
        L_0x0086:
            r0 = 0
        L_0x0087:
            if (r0 != 0) goto L_0x008d
            com.google.protobuf.OyIbF7L6XB r0 = com.google.protobuf.OyIbF7L6XB.newInstance((java.io.InputStream) r7)
        L_0x008d:
            r7 = 2147483647(0x7fffffff, float:NaN)
            r0.setSizeLimit(r7)
            int r7 = r6.recursionLimit
            if (r7 < 0) goto L_0x009a
            r0.setRecursionLimit(r7)
        L_0x009a:
            oOOO0O0O.o0o00oo0.o00000O r7 = r6.parser     // Catch:{ InvalidProtocolBufferException -> 0x00af }
            oOOO0O0O.o0o00oo0.OooOo r2 = oOOO0O0O.oO00oooo.C7663eyd3OXAZgV.HISPj7KHQ7     // Catch:{ InvalidProtocolBufferException -> 0x00af }
            oOOO0O0O.o0o00oo0.DxDJysLV5r r7 = (oOOO0O0O.o0o00oo0.C6111DxDJysLV5r) r7     // Catch:{ InvalidProtocolBufferException -> 0x00af }
            java.lang.Object r7 = r7.parseFrom((com.google.protobuf.OyIbF7L6XB) r0, (oOOO0O0O.o0o00oo0.OooOo) r2)     // Catch:{ InvalidProtocolBufferException -> 0x00af }
            oOOO0O0O.o0o00oo0.o0O0O00 r7 = (oOOO0O0O.o0o00oo0.o0O0O00) r7     // Catch:{ InvalidProtocolBufferException -> 0x00af }
            r0.checkLastTagWas(r1)     // Catch:{ InvalidProtocolBufferException -> 0x00aa }
        L_0x00a9:
            return r7
        L_0x00aa:
            r0 = move-exception
            r0.setUnfinishedMessage(r7)     // Catch:{ InvalidProtocolBufferException -> 0x00af }
            throw r0     // Catch:{ InvalidProtocolBufferException -> 0x00af }
        L_0x00af:
            r7 = move-exception
            oOOO0O0O.oO00ooOo.o0000oO r0 = oOOO0O0O.oO00ooOo.C7622o0000oO.OyIbF7L6XB
            java.lang.String r1 = "Invalid protobuf byte sequence"
            oOOO0O0O.oO00ooOo.o0000oO r0 = r0.OooO0OO(r1)
            oOOO0O0O.oO00ooOo.o0000oO r7 = r0.OooO0O0(r7)
            io.grpc.StatusRuntimeException r0 = new io.grpc.StatusRuntimeException
            r0.<init>(r7)
            throw r0
        L_0x00c2:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00oooo.C7662Wja3o2vx62.HISPj7KHQ7(java.io.InputStream):oOOO0O0O.o0o00oo0.o0O0O00");
    }

    public final C7661HISPj7KHQ7 Wja3o2vx62(Object obj) {
        return new C7661HISPj7KHQ7((oOOO0O0O.o0o00oo0.o0O0O00) obj, this.parser);
    }
}
