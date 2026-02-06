package oOOO0O0O.oO00OoOO;

import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO00Oo.C7336DxDJysLV5r;

/* renamed from: oOOO0O0O.oO00OoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7348HISPj7KHQ7 extends C7352OooO0Oo {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C7348HISPj7KHQ7(int i) {
        this.HISPj7KHQ7 = i;
    }

    public static void OyIbF7L6XB(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[2048];
        inputStream.read();
        inputStream.read();
        int read = inputStream.read(bArr);
        if (read > 0) {
            Inflater inflater = new Inflater(true);
            inflater.setInput(bArr, 0, read);
            byte[] bArr2 = new byte[1024];
            boolean z = false;
            while (true) {
                try {
                    int inflate = inflater.inflate(bArr2);
                    if (inflate == 0) {
                        if (inflater.finished() || inflater.needsDictionary()) {
                            break;
                        } else if (inputStream.available() == 0) {
                            break;
                        } else {
                            inflater.setInput(bArr, 0, inputStream.read(bArr));
                        }
                    } else {
                        outputStream.write(bArr2, 0, inflate);
                        z = true;
                    }
                } catch (DataFormatException e) {
                    if (z) {
                        Log.w("PdfBox-Android", "FlateFilter: premature end of stream due to a DataFormatException");
                    } else {
                        throw e;
                    }
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            }
            inflater.end();
        }
        outputStream.flush();
    }

    public static int R7N8DF4OVS(int i, int i2) {
        if (i >= 2048 - i2) {
            return 12;
        }
        if (i >= 1024 - i2) {
            return 11;
        }
        return i >= 512 - i2 ? 10 : 9;
    }

    public static ArrayList SJowARcXwM() {
        ArrayList arrayList = new ArrayList(4096);
        for (int i = 0; i < 256; i++) {
            arrayList.add(new byte[]{(byte) (i & 255)});
        }
        arrayList.add((Object) null);
        arrayList.add((Object) null);
        return arrayList;
    }

    public static void cWbN6pumKk(ArrayList arrayList, long j, C7336DxDJysLV5r dxDJysLV5r) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder("negative array index: ");
            sb.append(j);
            sb.append(" near offset ");
            dxDJysLV5r.HISPj7KHQ7();
            sb.append(dxDJysLV5r.o0000OO);
            throw new IOException(sb.toString());
        } else if (j >= ((long) arrayList.size())) {
            StringBuilder OooOO0o = C0810OooO0o.OooOO0o("array index overflow: ", " >= ", j);
            OooOO0o.append(arrayList.size());
            OooOO0o.append(" near offset ");
            dxDJysLV5r.HISPj7KHQ7();
            OooOO0o.append(dxDJysLV5r.o0000OO);
            throw new IOException(OooOO0o.toString());
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: byte} */
    /* JADX WARNING: type inference failed for: r4v9, types: [oOOO0O0O.oO00Oo.eyd3OXAZgV, oOOO0O0O.oO00Oo.Wja3o2vx62, oOOO0O0O.oO00Oo.BsUTWEAMAI] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r(java.io.InputStream r17, java.io.OutputStream r18, oOOO0O0O.oOOoOOO0.C9570OooOOO0 r19) {
        /*
            r16 = this;
            r1 = r17
            r2 = r18
            r3 = r16
            r0 = r19
            int r4 = r3.HISPj7KHQ7
            switch(r4) {
                case 0: goto L_0x0161;
                case 1: goto L_0x014a;
                case 2: goto L_0x0118;
                case 3: goto L_0x00de;
                default: goto L_0x000d;
            }
        L_0x000d:
            java.util.ArrayList r0 = SJowARcXwM()
            oOOO0O0O.oO00Oo.BsUTWEAMAI r4 = new oOOO0O0O.oO00Oo.BsUTWEAMAI
            r4.<init>()
            oOOO0O0O.oO00Oo.R7N8DF4OVS r5 = new oOOO0O0O.oO00Oo.R7N8DF4OVS
            r5.<init>()
            r4.o0000Oo = r5
            if (r2 == 0) goto L_0x00d6
            r4.o0000Oo0 = r2
            r2 = 9
            r5 = 256(0x100, double:1.265E-321)
            r4.BsUTWEAMAI(r2, r5)
            r2 = -1
            r7 = 0
            r8 = r2
        L_0x002b:
            int r9 = r17.read()
            r10 = 257(0x101, double:1.27E-321)
            r12 = 1
            if (r9 == r2) goto L_0x00aa
            byte r9 = (byte) r9
            r13 = 0
            if (r7 != 0) goto L_0x0041
            byte[] r7 = new byte[r12]
            r7[r13] = r9
            r8 = r9 & 255(0xff, float:3.57E-43)
            r13 = r5
            goto L_0x00a8
        L_0x0041:
            int r14 = r7.length
            int r14 = r14 + r12
            byte[] r7 = java.util.Arrays.copyOf(r7, r14)
            int r14 = r7.length
            int r14 = r14 - r12
            r7[r14] = r9
            int r14 = r0.size()
            int r14 = r14 - r12
            r15 = r2
        L_0x0051:
            if (r14 < 0) goto L_0x0078
            long r5 = (long) r14
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 > 0) goto L_0x0060
            if (r15 == r2) goto L_0x005b
            goto L_0x0078
        L_0x005b:
            int r5 = r7.length
            if (r5 <= r12) goto L_0x0060
            r15 = r2
            goto L_0x0078
        L_0x0060:
            java.lang.Object r5 = r0.get(r14)
            byte[] r5 = (byte[]) r5
            if (r15 != r2) goto L_0x006b
            int r6 = r5.length
            if (r6 <= r13) goto L_0x0073
        L_0x006b:
            boolean r6 = java.util.Arrays.equals(r5, r7)
            if (r6 == 0) goto L_0x0073
            int r13 = r5.length
            r15 = r14
        L_0x0073:
            int r14 = r14 + -1
            r5 = 256(0x100, double:1.265E-321)
            goto L_0x0051
        L_0x0078:
            if (r15 != r2) goto L_0x00a5
            int r5 = r0.size()
            int r5 = r5 - r12
            int r5 = R7N8DF4OVS(r5, r12)
            long r10 = (long) r8
            r4.BsUTWEAMAI(r5, r10)
            r0.add(r7)
            int r6 = r0.size()
            r7 = 4096(0x1000, float:5.74E-42)
            r13 = 256(0x100, double:1.265E-321)
            if (r6 != r7) goto L_0x009b
            r4.BsUTWEAMAI(r5, r13)
            java.util.ArrayList r0 = SJowARcXwM()
        L_0x009b:
            byte[] r5 = new byte[r12]
            r6 = 0
            r5[r6] = r9
            r6 = r9 & 255(0xff, float:3.57E-43)
            r7 = r5
            r8 = r6
            goto L_0x00a8
        L_0x00a5:
            r13 = 256(0x100, double:1.265E-321)
            r8 = r15
        L_0x00a8:
            r5 = r13
            goto L_0x002b
        L_0x00aa:
            if (r8 == r2) goto L_0x00b9
            int r1 = r0.size()
            int r1 = r1 - r12
            int r1 = R7N8DF4OVS(r1, r12)
            long r5 = (long) r8
            r4.BsUTWEAMAI(r1, r5)
        L_0x00b9:
            int r0 = r0.size()
            int r0 = R7N8DF4OVS(r0, r12)
            r4.BsUTWEAMAI(r0, r10)
            r0 = 0
            r2 = 7
            r4.BsUTWEAMAI(r2, r0)
            r4.HISPj7KHQ7()
            long r0 = r4.o0000OO
            r4.Wja3o2vx62(r0)
            r4.close()
            return
        L_0x00d6:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "stream == null!"
            r0.<init>(r1)
            throw r0
        L_0x00de:
            r4 = -1
            java.lang.String r0 = "com.tom_roush.pdfbox.filter.deflatelevel"
            java.lang.String r5 = "-1"
            java.lang.String r0 = java.lang.System.getProperty(r0, r5)     // Catch:{ NumberFormatException -> 0x00ec }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x00ec }
            goto L_0x00f7
        L_0x00ec:
            r0 = move-exception
            java.lang.String r5 = "PdfBox-Android"
            java.lang.String r6 = r0.getMessage()
            android.util.Log.w(r5, r6, r0)
            r0 = r4
        L_0x00f7:
            r5 = 9
            int r0 = java.lang.Math.min(r5, r0)
            int r0 = java.lang.Math.max(r4, r0)
            java.util.zip.Deflater r4 = new java.util.zip.Deflater
            r4.<init>(r0)
            java.util.zip.DeflaterOutputStream r0 = new java.util.zip.DeflaterOutputStream
            r0.<init>(r2, r4)
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOOO(r1, r0)
            r0.close()
            r18.flush()
            r4.end()
            return
        L_0x0118:
            oOOO0O0O.oOOoOOO0.OooO00o r4 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00O000
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r0 = r0.o000oOoO(r4)
            oOOO0O0O.oOOoOOO0.OooO00o r0 = (oOOO0O0O.oOOoOOO0.C9559OooO00o) r0
            if (r0 == 0) goto L_0x0143
            oOOO0O0O.oOOoOOO0.OooO00o r4 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000o0oo
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x012b
            goto L_0x0143
        L_0x012b:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Unsupported crypt filter "
            r2.<init>(r4)
            java.lang.String r0 = r0.OooOOOo()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0143:
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOOO(r17, r18)
            r18.flush()
            return
        L_0x014a:
            oOOO0O0O.oOOoOOO0.OooO00o r4 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000O0
            r5 = 0
            r6 = -1
            int r4 = r0.o0OOO0o(r4, r5, r6)
            oOOO0O0O.oOOoOOO0.OooO00o r7 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00oOOo
            int r0 = r0.o0OOO0o(r7, r5, r6)
            oOOO0O0O.oO00OoOO.SJowARcXwM r5 = new oOOO0O0O.oO00OoOO.SJowARcXwM
            r5.<init>(r2, r4, r0)
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOOO(r1, r5)
            return
        L_0x0161:
            oOOO0O0O.oO00OoOO.eyd3OXAZgV r0 = new oOOO0O0O.oO00OoOO.eyd3OXAZgV
            r0.<init>(r2)
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOOO(r1, r0)
            r0.close()
            r18.flush()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOO.C7348HISPj7KHQ7.DxDJysLV5r(java.io.InputStream, java.io.OutputStream, oOOO0O0O.oOOoOOO0.OooOOO0):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ec, code lost:
        throw new java.lang.IllegalArgumentException();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01ab, code lost:
        if (r12 != 1) goto L_0x01b0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0204  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO00OoOO.C7351OooO0OO HISPj7KHQ7(java.io.InputStream r20, java.io.OutputStream r21, oOOO0O0O.oOOoOOO0.C9566OooO0oo r22, int r23) {
        /*
            r19 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r19
            int r4 = r3.HISPj7KHQ7
            switch(r4) {
                case 0: goto L_0x021b;
                case 1: goto L_0x0155;
                case 2: goto L_0x011c;
                case 3: goto L_0x00fd;
                default: goto L_0x000d;
            }
        L_0x000d:
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r4 = oOOO0O0O.oO00OoOO.C7352OooO0Oo.BsUTWEAMAI(r22, r23)
            oOOO0O0O.oOOoOOO0.OooO00o r5 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000OoOo
            r6 = 0
            r7 = 1
            int r5 = r4.o0OOO0o(r5, r6, r7)
            if (r5 == 0) goto L_0x001e
            if (r5 == r7) goto L_0x001e
            r5 = r7
        L_0x001e:
            java.io.OutputStream r1 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0oO(r1, r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            oOOO0O0O.oO00Oo.DxDJysLV5r r6 = new oOOO0O0O.oO00Oo.DxDJysLV5r
            r6.<init>(r0)
        L_0x002c:
            r10 = 9
            r11 = -1
        L_0x0030:
            r6.HISPj7KHQ7()     // Catch:{ EOFException -> 0x00ed }
            if (r10 < 0) goto L_0x00e7
            r13 = 64
            if (r10 > r13) goto L_0x00e7
            r14 = 0
            r0 = 0
        L_0x003c:
            if (r0 >= r10) goto L_0x0074
            long r14 = r14 << r7
            r6.HISPj7KHQ7()     // Catch:{ EOFException -> 0x00ed }
            int r8 = r6.o0000OOo     // Catch:{ EOFException -> 0x00ed }
            int r9 = r6.read()     // Catch:{ EOFException -> 0x00ed }
            r13 = -1
            if (r9 == r13) goto L_0x006e
            int r8 = r8 + r7
            r8 = r8 & 7
            if (r8 == 0) goto L_0x0062
            int r13 = 8 - r8
            int r9 = r9 >> r13
            r6.HISPj7KHQ7()     // Catch:{ EOFException -> 0x00ed }
            r13 = r8
            long r7 = r6.o0000OO     // Catch:{ EOFException -> 0x00ed }
            r16 = 1
            long r7 = r7 - r16
            r6.eyd3OXAZgV(r7)     // Catch:{ EOFException -> 0x00ed }
            r7 = r13
            goto L_0x0063
        L_0x0062:
            r7 = r8
        L_0x0063:
            r6.o0000OOo = r7     // Catch:{ EOFException -> 0x00ed }
            r7 = 1
            r8 = r9 & 1
            long r7 = (long) r8     // Catch:{ EOFException -> 0x00ed }
            long r14 = r14 | r7
            int r0 = r0 + 1
            r7 = 1
            goto L_0x003c
        L_0x006e:
            java.io.EOFException r0 = new java.io.EOFException     // Catch:{ EOFException -> 0x00ed }
            r0.<init>()     // Catch:{ EOFException -> 0x00ed }
            throw r0     // Catch:{ EOFException -> 0x00ed }
        L_0x0074:
            r7 = 257(0x101, double:1.27E-321)
            int r0 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r0 == 0) goto L_0x00f4
            r7 = 256(0x100, double:1.265E-321)
            int r0 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r0 != 0) goto L_0x0086
            java.util.ArrayList r4 = SJowARcXwM()     // Catch:{ EOFException -> 0x00ed }
            r7 = 1
            goto L_0x002c
        L_0x0086:
            int r0 = r4.size()     // Catch:{ EOFException -> 0x00ed }
            long r7 = (long) r0     // Catch:{ EOFException -> 0x00ed }
            int r0 = (r14 > r7 ? 1 : (r14 == r7 ? 0 : -1))
            if (r0 >= 0) goto L_0x00bb
            int r0 = (int) r14     // Catch:{ EOFException -> 0x00ed }
            java.lang.Object r0 = r4.get(r0)     // Catch:{ EOFException -> 0x00ed }
            byte[] r0 = (byte[]) r0     // Catch:{ EOFException -> 0x00ed }
            r7 = 0
            byte r7 = r0[r7]     // Catch:{ EOFException -> 0x00ed }
            r1.write(r0)     // Catch:{ EOFException -> 0x00ed }
            r8 = -1
            int r0 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r0 == 0) goto L_0x00b9
            cWbN6pumKk(r4, r11, r6)     // Catch:{ EOFException -> 0x00ed }
            int r0 = (int) r11     // Catch:{ EOFException -> 0x00ed }
            java.lang.Object r0 = r4.get(r0)     // Catch:{ EOFException -> 0x00ed }
            byte[] r0 = (byte[]) r0     // Catch:{ EOFException -> 0x00ed }
            int r10 = r0.length     // Catch:{ EOFException -> 0x00ed }
            r11 = 1
            int r10 = r10 + r11
            byte[] r10 = java.util.Arrays.copyOf(r0, r10)     // Catch:{ EOFException -> 0x00ed }
            int r0 = r0.length     // Catch:{ EOFException -> 0x00ed }
            r10[r0] = r7     // Catch:{ EOFException -> 0x00ed }
            r4.add(r10)     // Catch:{ EOFException -> 0x00ed }
        L_0x00b9:
            r10 = 1
            goto L_0x00da
        L_0x00bb:
            r8 = -1
            cWbN6pumKk(r4, r11, r6)     // Catch:{ EOFException -> 0x00ed }
            int r0 = (int) r11     // Catch:{ EOFException -> 0x00ed }
            java.lang.Object r0 = r4.get(r0)     // Catch:{ EOFException -> 0x00ed }
            byte[] r0 = (byte[]) r0     // Catch:{ EOFException -> 0x00ed }
            int r7 = r0.length     // Catch:{ EOFException -> 0x00ed }
            r10 = 1
            int r7 = r7 + r10
            byte[] r7 = java.util.Arrays.copyOf(r0, r7)     // Catch:{ EOFException -> 0x00ed }
            int r11 = r0.length     // Catch:{ EOFException -> 0x00ed }
            r12 = 0
            byte r0 = r0[r12]     // Catch:{ EOFException -> 0x00ed }
            r7[r11] = r0     // Catch:{ EOFException -> 0x00ed }
            r1.write(r7)     // Catch:{ EOFException -> 0x00ed }
            r4.add(r7)     // Catch:{ EOFException -> 0x00ed }
        L_0x00da:
            int r0 = r4.size()     // Catch:{ EOFException -> 0x00ed }
            int r0 = R7N8DF4OVS(r0, r5)     // Catch:{ EOFException -> 0x00ed }
            r7 = r10
            r11 = r14
            r10 = r0
            goto L_0x0030
        L_0x00e7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch:{ EOFException -> 0x00ed }
            r0.<init>()     // Catch:{ EOFException -> 0x00ed }
            throw r0     // Catch:{ EOFException -> 0x00ed }
        L_0x00ed:
            java.lang.String r0 = "PdfBox-Android"
            java.lang.String r4 = "Premature EOF in LZW stream, EOD code missing"
            android.util.Log.w(r0, r4)
        L_0x00f4:
            r1.flush()
            oOOO0O0O.oO00OoOO.OooO0OO r0 = new oOOO0O0O.oO00OoOO.OooO0OO
            r0.<init>(r2)
            return r0
        L_0x00fd:
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r4 = oOOO0O0O.oO00OoOO.C7352OooO0Oo.BsUTWEAMAI(r22, r23)
            java.io.OutputStream r1 = oOOO0O0O.o00O0O.SJowARcXwM.Oooo0oO(r1, r4)     // Catch:{ DataFormatException -> 0x010e }
            OyIbF7L6XB(r0, r1)     // Catch:{ DataFormatException -> 0x010e }
            oOOO0O0O.oO00OoOO.OooO0OO r0 = new oOOO0O0O.oO00OoOO.OooO0OO
            r0.<init>(r2)
            return r0
        L_0x010e:
            r0 = move-exception
            java.lang.String r1 = "PdfBox-Android"
            java.lang.String r2 = "FlateFilter: stop reading corrupt stream due to a DataFormatException"
            android.util.Log.e(r1, r2)
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r0)
            throw r1
        L_0x011c:
            oOOO0O0O.oOOoOOO0.OooO00o r4 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00O000
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r4 = r2.o000oOoO(r4)
            oOOO0O0O.oOOoOOO0.OooO00o r4 = (oOOO0O0O.oOOoOOO0.C9559OooO00o) r4
            if (r4 == 0) goto L_0x0147
            oOOO0O0O.oOOoOOO0.OooO00o r5 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000o0oo
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L_0x012f
            goto L_0x0147
        L_0x012f:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported crypt filter "
            r1.<init>(r2)
            java.lang.String r2 = r4.OooOOOo()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0147:
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOOO(r20, r21)
            r21.flush()
            oOOO0O0O.oO00OoOO.OooO0OO r0 = new oOOO0O0O.oO00OoOO.OooO0OO
            oOOO0O0O.oO00OoOO.OooO0OO r0 = new oOOO0O0O.oO00OoOO.OooO0OO
            r0.<init>(r2)
            return r0
        L_0x0155:
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r4 = oOOO0O0O.oO00OoOO.C7352OooO0Oo.BsUTWEAMAI(r22, r23)
            oOOO0O0O.oOOoOOO0.OooO00o r5 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000O0
            r6 = 1728(0x6c0, float:2.421E-42)
            r7 = 0
            int r10 = r4.o0OOO0o(r5, r7, r6)
            oOOO0O0O.oOOoOOO0.OooO00o r5 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00oOOo
            r6 = 0
            int r5 = r4.o0OOO0o(r5, r7, r6)
            oOOO0O0O.oOOoOOO0.OooO00o r8 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000o0o0
            oOOO0O0O.oOOoOOO0.OooO00o r9 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000o0Oo
            int r8 = r2.o0OOO0o(r8, r9, r6)
            if (r5 <= 0) goto L_0x0176
            if (r8 <= 0) goto L_0x0176
            goto L_0x017a
        L_0x0176:
            int r8 = java.lang.Math.max(r5, r8)
        L_0x017a:
            oOOO0O0O.oOOoOOO0.OooO00o r5 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000oo
            int r5 = r4.o0OOO0o(r5, r7, r6)
            oOOO0O0O.oOOoOOO0.OooO00o r7 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000Ooo0
            boolean r14 = r4.OooOoOO(r7)
            int r7 = r10 + 7
            int r7 = r7 / 8
            int r7 = r7 * r8
            byte[] r15 = new byte[r7]
            r8 = 4
            if (r5 != 0) goto L_0x01dd
            r5 = 20
            byte[] r13 = new byte[r5]
            int r9 = r0.read(r13)
            java.io.PushbackInputStream r11 = new java.io.PushbackInputStream
            r11.<init>(r0, r5)
            r11.unread(r13, r6, r9)
            byte r0 = r13[r6]
            r5 = 1
            if (r0 != 0) goto L_0x01b0
            byte r12 = r13[r5]
            int r6 = r12 >> 4
            if (r6 == r5) goto L_0x01ae
            if (r12 == r5) goto L_0x01ae
            goto L_0x01b0
        L_0x01ae:
            r9 = 3
            goto L_0x01d5
        L_0x01b0:
            int r0 = r0 << 8
            byte r6 = r13[r5]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r0 = r0 + r6
            int r0 = r0 >> r8
            short r0 = (short) r0
            r6 = 12
        L_0x01bb:
            int r8 = r9 * 8
            if (r6 >= r8) goto L_0x01d4
            int r0 = r0 << r5
            int r8 = r6 / 8
            byte r8 = r13[r8]
            int r12 = r6 % 8
            int r12 = 7 - r12
            int r8 = r8 >> r12
            r8 = r8 & r5
            int r0 = r0 + r8
            short r0 = (short) r0
            r8 = r0 & 4095(0xfff, float:5.738E-42)
            if (r8 != r5) goto L_0x01d1
            goto L_0x01ae
        L_0x01d1:
            int r6 = r6 + 1
            goto L_0x01bb
        L_0x01d4:
            r9 = 2
        L_0x01d5:
            r12 = 0
            r18 = r11
            r11 = r9
            r9 = r18
            goto L_0x01e9
        L_0x01dd:
            if (r5 <= 0) goto L_0x01e5
            r5 = 1
            r9 = r0
            r12 = r5
            r11 = 3
            goto L_0x01e9
        L_0x01e5:
            r9 = r0
            r11 = r8
            r12 = 0
        L_0x01e9:
            oOOO0O0O.oO00OoOO.R7N8DF4OVS r0 = new oOOO0O0O.oO00OoOO.R7N8DF4OVS
            r8 = r0
            r8.<init>(r9, r10, r11, r12, r14)
            r5 = 0
        L_0x01f0:
            int r6 = r7 - r5
            int r6 = r0.read(r15, r5, r6)
            r8 = -1
            if (r6 <= r8) goto L_0x01fc
            int r5 = r5 + r6
            if (r5 < r7) goto L_0x01f0
        L_0x01fc:
            oOOO0O0O.oOOoOOO0.OooO00o r0 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o0000ooO
            boolean r0 = r4.OooOoOO(r0)
            if (r0 != 0) goto L_0x0212
            r6 = 0
        L_0x0205:
            if (r6 >= r7) goto L_0x0212
            byte r0 = r15[r6]
            int r0 = ~r0
            r0 = r0 & 255(0xff, float:3.57E-43)
            byte r0 = (byte) r0
            r15[r6] = r0
            int r6 = r6 + 1
            goto L_0x0205
        L_0x0212:
            r1.write(r15)
            oOOO0O0O.oO00OoOO.OooO0OO r0 = new oOOO0O0O.oO00OoOO.OooO0OO
            r0.<init>(r2)
            return r0
        L_0x021b:
            r4 = 0
            oOOO0O0O.oO00OoOO.Wja3o2vx62 r5 = new oOOO0O0O.oO00OoOO.Wja3o2vx62     // Catch:{ all -> 0x0233 }
            r5.<init>(r0)     // Catch:{ all -> 0x0233 }
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOOO(r5, r1)     // Catch:{ all -> 0x0230 }
            r21.flush()     // Catch:{ all -> 0x0230 }
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOO0(r5)
            oOOO0O0O.oO00OoOO.OooO0OO r0 = new oOOO0O0O.oO00OoOO.OooO0OO
            r0.<init>(r2)
            return r0
        L_0x0230:
            r0 = move-exception
            r4 = r5
            goto L_0x0234
        L_0x0233:
            r0 = move-exception
        L_0x0234:
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooOOO0(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOO.C7348HISPj7KHQ7.HISPj7KHQ7(java.io.InputStream, java.io.OutputStream, oOOO0O0O.oOOoOOO0.OooO0oo, int):oOOO0O0O.oO00OoOO.OooO0OO");
    }
}
