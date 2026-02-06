package oOOO0O0O.oO00OoOo;

import android.util.Log;
import com.tom_roush.pdfbox.io.HISPj7KHQ7;
import com.tom_roush.pdfbox.pdfparser.XrefTrailerResolver$XRefType;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7;
import oOOO0O0O.oO0OoOo0.C7966BsUTWEAMAI;
import oOOO0O0O.oO0OoOo0.C7968HISPj7KHQ7;
import oOOO0O0O.oO0OoOo0.C7970OooO0O0;
import oOOO0O0O.oO0OoOo0.C7973OyIbF7L6XB;
import oOOO0O0O.oO0OoOo0.C7978eyd3OXAZgV;
import oOOO0O0O.oO0oOOOo.C8280BsUTWEAMAI;
import oOOO0O0O.oOOoOOO0.C9555BsUTWEAMAI;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9560OooO0O0;
import oOOO0O0O.oOOoOOO0.C9561OooO0OO;
import oOOO0O0O.oOOoOOO0.C9562OooO0Oo;
import oOOO0O0O.oOOoOOO0.C9564OooO0o0;
import oOOO0O0O.oOOoOOO0.C9565OooO0oO;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00OoOo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7375Wja3o2vx62 extends C7365HISPj7KHQ7 {
    private static final int DEFAULT_TRAIL_BYTECOUNT = 2048;
    private static final byte[] ENDOBJ = {101, 110, 100, 111, 98, 106};
    private static final byte[] ENDSTREAM = {101, 110, 100, 115, 116, 114, 101, 97, 109};
    private static final String FDF_DEFAULT_VERSION = "1.0";
    private static final String FDF_HEADER = "%FDF-";
    private static final long MINIMUM_SEARCH_OFFSET = 6;
    private static final char[] OBJ_STREAM = {'/', 'O', 'b', 'j', 'S', 't', 'm'};
    public static final char[] OooO00o = {'o', 'b', 'j'};
    public static final char[] OyIbF7L6XB = {'%', '%', 'E', 'O', 'F'};
    private static final String PDF_DEFAULT_VERSION = "1.4";
    private static final String PDF_HEADER = "%PDF-";
    private static final char[] STARTXREF = {'s', 't', 'a', 'r', 't', 'x', 'r', 'e', 'f'};
    private static final int STREAMCOPYBUFLEN = 8192;
    private static final int STRMBUFLEN = 2048;
    private static final char[] TRAILER_MARKER = {'t', 'r', 'a', 'i', 'l', 'e', 'r'};
    private static final int X = 120;
    private static final char[] XREF_STREAM = {'/', 'X', 'R', 'e', 'f'};
    private static final char[] XREF_TABLE = {'x', 'r', 'e', 'f'};
    public long BsUTWEAMAI;
    public final C8280BsUTWEAMAI DxDJysLV5r;
    public boolean R7N8DF4OVS = false;
    public final C7370OooO0o SJowARcXwM = new C7370OooO0o();
    private C7968HISPj7KHQ7 accessPermission;
    private Map<C9564OooO0o0, Long> bfSearchCOSObjectKeyOffsets = null;
    private List<Long> bfSearchXRefStreamsOffsets = null;
    private List<Long> bfSearchXRefTablesOffsets = null;
    public C7973OyIbF7L6XB cWbN6pumKk = null;
    private C7978eyd3OXAZgV encryption = null;
    private boolean isLenient = true;
    private String keyAlias = null;
    private InputStream keyStoreInputStream = null;
    private Long lastEOFMarker = null;
    private String password = "";
    private int readTrailBytes = 2048;
    private final byte[] streamCopyBuf = new byte[8192];
    private final byte[] strmBuf = new byte[2048];
    private long trailerOffset;
    private boolean trailerWasRebuild = false;

    public C7375Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, String str) {
        super(new C7368OooO0OO(hISPj7KHQ7));
        this.DxDJysLV5r = hISPj7KHQ7;
        this.password = str;
        this.keyAlias = null;
        this.keyStoreInputStream = null;
    }

    public static void OooOOO0(LinkedList linkedList, C9574Wja3o2vx62 wja3o2vx62, HashSet hashSet) {
        if (wja3o2vx62 instanceof C9562OooO0Oo) {
            if (hashSet.add(Long.valueOf(OooOo0O((C9562OooO0Oo) wja3o2vx62)))) {
                linkedList.add(wja3o2vx62);
            }
        } else if ((wja3o2vx62 instanceof C9556DxDJysLV5r) || (wja3o2vx62 instanceof C9557HISPj7KHQ7)) {
            linkedList.add(wja3o2vx62);
        }
    }

    public static int OooOOo0(C9556DxDJysLV5r dxDJysLV5r, HashSet hashSet) {
        C9574Wja3o2vx62 o000oOoO = dxDJysLV5r.o000oOoO(C9559OooO00o.o000ooO);
        int i = 0;
        if (o000oOoO instanceof C9557HISPj7KHQ7) {
            C9557HISPj7KHQ7 hISPj7KHQ7 = (C9557HISPj7KHQ7) o000oOoO;
            Iterator it2 = hISPj7KHQ7.o0000oO().iterator();
            while (it2.hasNext()) {
                C9574Wja3o2vx62 wja3o2vx62 = (C9574Wja3o2vx62) it2.next();
                if (wja3o2vx62 instanceof C9562OooO0Oo) {
                    C9562OooO0Oo oooO0Oo = (C9562OooO0Oo) wja3o2vx62;
                    if (!hashSet.contains(oooO0Oo)) {
                        C9574Wja3o2vx62 Oooo00O = oooO0Oo.Oooo00O();
                        if (Oooo00O == null || Oooo00O.equals(C9560OooO0O0.o0000OO)) {
                            Log.w("PdfBox-Android", "Removed null object " + wja3o2vx62 + " from pages dictionary");
                            hISPj7KHQ7.o0Oo0oo(wja3o2vx62);
                        } else if (Oooo00O instanceof C9556DxDJysLV5r) {
                            C9556DxDJysLV5r dxDJysLV5r2 = (C9556DxDJysLV5r) Oooo00O;
                            C9559OooO00o Oooo0o0 = dxDJysLV5r2.Oooo0o0(C9559OooO00o.o00OO0);
                            if (C9559OooO00o.o00O0O00.equals(Oooo0o0)) {
                                hashSet.add(oooO0Oo);
                                i = OooOOo0(dxDJysLV5r2, hashSet) + i;
                            } else if (C9559OooO00o.o00O0.equals(Oooo0o0)) {
                                i++;
                            }
                        }
                    }
                }
                hISPj7KHQ7.o0Oo0oo(wja3o2vx62);
            }
        }
        dxDJysLV5r.o0000O0(C9559OooO00o.o000OO0O, i);
        return i;
    }

    public static C9562OooO0Oo OooOOoo(C9562OooO0Oo oooO0Oo, Long l, C9562OooO0Oo oooO0Oo2, Long l2) {
        return oooO0Oo2 != null ? oooO0Oo2.Oooo0o0() == oooO0Oo.Oooo0o0() ? oooO0Oo2.Oooo000() < oooO0Oo.Oooo000() ? oooO0Oo : oooO0Oo2 : (l2 == null || l.longValue() <= l2.longValue()) ? oooO0Oo2 : oooO0Oo : oooO0Oo;
    }

    public static boolean OooOo(C9556DxDJysLV5r dxDJysLV5r) {
        if (dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o00O0O0)) {
            return false;
        }
        if (dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o0000OO0)) {
            return false;
        }
        if (dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o000OOo0)) {
            return false;
        }
        if (!dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o0O0ooO)) {
            if (!dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o00OO00O)) {
                if (!dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o0000oOO)) {
                    if (!dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o00O0ooo)) {
                        if (!dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o000ooO0)) {
                            if (!dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o000O0o0)) {
                                if (!dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o00O0OOo)) {
                                    return dxDJysLV5r.o0000OO0.containsKey(C9559OooO00o.o000O0O0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static long OooOo0O(C9562OooO0Oo oooO0Oo) {
        return (oooO0Oo.Oooo0o0() << 32) | ((long) oooO0Oo.Oooo000());
    }

    public static int OooOoOO(char[] cArr, byte[] bArr, int i) {
        int length = cArr.length - 1;
        char c = cArr[length];
        while (true) {
            int i2 = length;
            while (true) {
                i--;
                if (i < 0) {
                    return -1;
                }
                if (bArr[i] == c) {
                    i2--;
                    if (i2 < 0) {
                        return i;
                    }
                    c = cArr[i2];
                } else if (i2 < length) {
                    break;
                }
            }
            c = cArr[length];
        }
    }

    public static long OoooO0(long j, List list) {
        int size = list.size();
        Long l = null;
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = j - ((Long) list.get(i2)).longValue();
            if (l == null || Math.abs(l.longValue()) > Math.abs(longValue)) {
                l = Long.valueOf(longValue);
                i = i2;
            }
        }
        if (i > -1) {
            return ((Long) list.get(i)).longValue();
        }
        return -1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:125:0x023f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x027a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOO() {
        /*
            r27 = this;
            r1 = r27
            java.lang.String r0 = " 0 at offset "
            java.lang.String r2 = "Skipped corrupt stream: ("
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            oOOO0O0O.oO0oOOOo.BsUTWEAMAI r4 = r1.DxDJysLV5r
            long r5 = r4.getPosition()
            r7 = 6
            r4.seek(r7)
            java.lang.String r9 = " obj"
            char[] r9 = r9.toCharArray()
        L_0x001c:
            boolean r10 = r4.R7N8DF4OVS()
            r11 = 0
            java.lang.String r13 = "PdfBox-Android"
            if (r10 != 0) goto L_0x00e6
            char[] r10 = OBJ_STREAM
            boolean r10 = r1.OooOoO(r10)
            if (r10 == 0) goto L_0x00df
            long r15 = r4.getPosition()
            r17 = -1
            r10 = 1
            r20 = 0
        L_0x0037:
            r14 = 40
            if (r10 >= r14) goto L_0x00d7
            if (r20 != 0) goto L_0x00d7
            int r14 = r10 * 10
            long r7 = (long) r14
            long r7 = r15 - r7
            int r14 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r14 <= 0) goto L_0x00cf
            r4.seek(r7)
            r14 = 0
        L_0x004a:
            r11 = 10
            if (r14 >= r11) goto L_0x00cf
            boolean r11 = r1.OooOoO(r9)
            r25 = 1
            if (r11 == 0) goto L_0x00c6
            long r11 = r7 - r25
            r4.seek(r11)
            int r11 = r4.peek()
            boolean r11 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.DxDJysLV5r(r11)
            if (r11 == 0) goto L_0x00ae
            r11 = 2
            long r11 = r7 - r11
            r4.seek(r11)
            oOOO0O0O.oO00OoOo.OooO0Oo r11 = r1.HISPj7KHQ7
            int r11 = r11.peek()
            r12 = 32
            if (r12 != r11) goto L_0x00ae
            r11 = 3
            long r7 = r7 - r11
            r4.seek(r7)
            r11 = 6
            r14 = 0
        L_0x007f:
            int r20 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r20 <= 0) goto L_0x0091
            boolean r20 = r27.eyd3OXAZgV()
            if (r20 == 0) goto L_0x0091
            long r7 = r7 - r25
            r4.seek(r7)
            int r14 = r14 + 1
            goto L_0x007f
        L_0x0091:
            if (r14 <= 0) goto L_0x00ae
            r4.read()
            long r17 = r4.getPosition()
            long r7 = r27.OooO0oo()
            int r14 = r27.OooO0o0()
            oOOO0O0O.oOOoOOO0.OooO0o0 r11 = new oOOO0O0O.oOOoOOO0.OooO0o0
            r11.<init>(r7, r14)
            java.lang.Long r7 = java.lang.Long.valueOf(r17)
            r3.put(r7, r11)
        L_0x00ae:
            r7 = r17
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Dictionary start for object stream -> "
            r11.<init>(r12)
            r11.append(r7)
            java.lang.String r11 = r11.toString()
            android.util.Log.d(r13, r11)
            r17 = r7
            r20 = 1
            goto L_0x00cf
        L_0x00c6:
            long r7 = r7 + r25
            r4.read()
            int r14 = r14 + 1
            goto L_0x004a
        L_0x00cf:
            int r10 = r10 + 1
            r7 = 6
            r11 = 0
            goto L_0x0037
        L_0x00d7:
            char[] r7 = OBJ_STREAM
            int r7 = r7.length
            long r7 = (long) r7
            long r7 = r7 + r15
            r4.seek(r7)
        L_0x00df:
            r4.read()
            r7 = 6
            goto L_0x001c
        L_0x00e6:
            java.util.Set r7 = r3.keySet()
            java.util.Iterator r7 = r7.iterator()
        L_0x00ee:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x028e
            java.lang.Object r8 = r7.next()
            java.lang.Long r8 = (java.lang.Long) r8
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r9 = r1.bfSearchCOSObjectKeyOffsets
            java.lang.Object r10 = r3.get(r8)
            java.lang.Object r9 = r9.get(r10)
            java.lang.Long r9 = (java.lang.Long) r9
            if (r9 != 0) goto L_0x0126
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Skipped incomplete object stream:"
            r9.<init>(r10)
            java.lang.Object r10 = r3.get(r8)
            r9.append(r10)
            java.lang.String r10 = " at "
            r9.append(r10)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            android.util.Log.w(r13, r8)
            goto L_0x00ee
        L_0x0126:
            boolean r9 = r8.equals(r9)
            if (r9 == 0) goto L_0x0284
            long r9 = r8.longValue()
            r4.seek(r9)
            long r9 = r27.OooO0oo()
            int r11 = r27.OooO0o0()
            char[] r12 = OooO00o
            r1.OooO0Oo(r12)
            r12 = 0
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r14 = r27.SJowARcXwM()     // Catch:{ IOException -> 0x025d }
            oOOO0O0O.oOOoOOO0.OooO00o r15 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000o00O     // Catch:{ IOException -> 0x025d }
            r20 = r3
            r3 = -1
            int r15 = r14.o0OOO0o(r15, r12, r3)     // Catch:{ IOException -> 0x0255 }
            r21 = r7
            oOOO0O0O.oOOoOOO0.OooO00o r7 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00oOoo     // Catch:{ IOException -> 0x0247 }
            int r7 = r14.o0OOO0o(r7, r12, r3)     // Catch:{ IOException -> 0x0247 }
            if (r15 == r3) goto L_0x015a
            if (r7 != r3) goto L_0x0163
        L_0x015a:
            r22 = r4
            r23 = r5
        L_0x015e:
            r7 = 0
            r16 = 0
            goto L_0x024b
        L_0x0163:
            oOOO0O0O.oOOoOOO0.OooO0oo r12 = r1.OooOoo0(r14)     // Catch:{ IOException -> 0x0247 }
            oOOO0O0O.oO0OoOo0.OyIbF7L6XB r14 = r1.cWbN6pumKk     // Catch:{ IOException -> 0x0247 }
            if (r14 == 0) goto L_0x0181
            r22 = r4
            long r3 = (long) r11
            r15 = r12
            r16 = r9
            r18 = r3
            r14.eyd3OXAZgV(r15, r16, r18)     // Catch:{ IOException -> 0x017a }
            goto L_0x0183
        L_0x0177:
            r0 = move-exception
            goto L_0x027e
        L_0x017a:
            r23 = r5
        L_0x017c:
            r7 = 0
            r16 = 0
            goto L_0x0260
        L_0x0181:
            r22 = r4
        L_0x0183:
            oOOO0O0O.oO00OoOo.BsUTWEAMAI r3 = new oOOO0O0O.oO00OoOo.BsUTWEAMAI     // Catch:{ IOException -> 0x017a }
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r4 = r1.Wja3o2vx62     // Catch:{ IOException -> 0x017a }
            r3.<init>(r12, r4)     // Catch:{ IOException -> 0x017a }
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ IOException -> 0x017a }
            r4.<init>(r7)     // Catch:{ IOException -> 0x017a }
            r11 = 0
        L_0x0190:
            if (r11 >= r7) goto L_0x01a3
            long r14 = r3.OooO0oo()     // Catch:{ IOException -> 0x017a }
            java.lang.Long r14 = java.lang.Long.valueOf(r14)     // Catch:{ IOException -> 0x017a }
            r4.add(r14)     // Catch:{ IOException -> 0x017a }
            r3.OooO0oO()     // Catch:{ IOException -> 0x017a }
            int r11 = r11 + 1
            goto L_0x0190
        L_0x01a3:
            r12.close()
            int r3 = r4.size()
            if (r3 >= r7) goto L_0x01c9
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            r3.append(r9)
            r3.append(r0)
            r3.append(r8)
            java.lang.String r3 = r3.toString()
            android.util.Log.d(r13, r3)
            r3 = r20
            r7 = r21
            r4 = r22
            goto L_0x00ee
        L_0x01c9:
            oOOO0O0O.oO00OoOo.OooO0o r3 = r1.SJowARcXwM
            java.util.Map r3 = r3.eyd3OXAZgV()
            java.util.Iterator r4 = r4.iterator()
        L_0x01d3:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x0243
            java.lang.Object r7 = r4.next()
            java.lang.Long r7 = (java.lang.Long) r7
            oOOO0O0O.oOOoOOO0.OooO0o0 r11 = new oOOO0O0O.oOOoOOO0.OooO0o0
            long r14 = r7.longValue()
            r7 = 0
            r11.<init>(r14, r7)
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r12 = r1.bfSearchCOSObjectKeyOffsets
            java.lang.Object r12 = r12.get(r11)
            java.lang.Long r12 = (java.lang.Long) r12
            if (r12 == 0) goto L_0x021b
            long r14 = r12.longValue()
            r16 = 0
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L_0x0217
            oOOO0O0O.oOOoOOO0.OooO0o0 r14 = new oOOO0O0O.oOOoOOO0.OooO0o0
            long r18 = r12.longValue()
            r23 = r5
            r6 = r4
            long r4 = java.lang.Math.abs(r18)
            r14.<init>(r4, r7)
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r4 = r1.bfSearchCOSObjectKeyOffsets
            java.lang.Object r4 = r4.get(r14)
            r12 = r4
            java.lang.Long r12 = (java.lang.Long) r12
            goto L_0x0220
        L_0x0217:
            r23 = r5
        L_0x0219:
            r6 = r4
            goto L_0x0220
        L_0x021b:
            r23 = r5
            r16 = 0
            goto L_0x0219
        L_0x0220:
            if (r12 == 0) goto L_0x022e
            long r4 = r8.longValue()
            long r14 = r12.longValue()
            int r4 = (r4 > r14 ? 1 : (r4 == r14 ? 0 : -1))
            if (r4 <= 0) goto L_0x023f
        L_0x022e:
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r4 = r1.bfSearchCOSObjectKeyOffsets
            long r14 = -r9
            java.lang.Long r5 = java.lang.Long.valueOf(r14)
            r4.put(r11, r5)
            java.lang.Long r4 = java.lang.Long.valueOf(r14)
            r3.put(r11, r4)
        L_0x023f:
            r4 = r6
            r5 = r23
            goto L_0x01d3
        L_0x0243:
            r23 = r5
            goto L_0x015e
        L_0x0247:
            r22 = r4
            goto L_0x017a
        L_0x024b:
            r3 = r20
            r7 = r21
            r4 = r22
            r5 = r23
            goto L_0x00ee
        L_0x0255:
            r22 = r4
            r23 = r5
            r21 = r7
            goto L_0x017c
        L_0x025d:
            r20 = r3
            goto L_0x0255
        L_0x0260:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0177 }
            r3.<init>()     // Catch:{ all -> 0x0177 }
            r3.append(r2)     // Catch:{ all -> 0x0177 }
            r3.append(r9)     // Catch:{ all -> 0x0177 }
            r3.append(r0)     // Catch:{ all -> 0x0177 }
            r3.append(r8)     // Catch:{ all -> 0x0177 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0177 }
            android.util.Log.d(r13, r3)     // Catch:{ all -> 0x0177 }
            if (r12 == 0) goto L_0x024b
            r12.close()
            goto L_0x024b
        L_0x027e:
            if (r12 == 0) goto L_0x0283
            r12.close()
        L_0x0283:
            throw r0
        L_0x0284:
            r20 = r3
            r22 = r4
            r23 = r5
            r21 = r7
            goto L_0x015e
        L_0x028e:
            r3 = r4
            r4 = r5
            r3.seek(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7375Wja3o2vx62.OooOOO():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x014e A[LOOP:1: B:21:0x007b->B:63:0x014e, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0152 A[EDGE_INSN: B:76:0x0152->B:64:0x0152 ?: BREAK  
    EDGE_INSN: B:77:0x0152->B:64:0x0152 ?: BREAK  ] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOOOO() {
        /*
            r29 = this;
            r0 = r29
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r1 = r0.bfSearchCOSObjectKeyOffsets
            if (r1 != 0) goto L_0x0178
            java.lang.Long r1 = r0.lastEOFMarker
            r2 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r4 = 6
            oOOO0O0O.oO0oOOOo.BsUTWEAMAI r6 = r0.DxDJysLV5r
            if (r1 != 0) goto L_0x005b
            long r7 = r6.getPosition()
            r6.seek(r4)
        L_0x001a:
            boolean r1 = r6.R7N8DF4OVS()
            if (r1 != 0) goto L_0x004e
            char[] r1 = OyIbF7L6XB
            boolean r1 = r0.OooOoO(r1)
            if (r1 == 0) goto L_0x004a
            long r9 = r6.getPosition()
            r11 = 5
            long r11 = r11 + r9
            r6.seek(r11)
            r29.OooOO0O()     // Catch:{ IOException -> 0x0044 }
            char[] r1 = XREF_TABLE     // Catch:{ IOException -> 0x0044 }
            boolean r1 = r0.OooOoO(r1)     // Catch:{ IOException -> 0x0044 }
            if (r1 != 0) goto L_0x004a
            r29.OooO0oo()     // Catch:{ IOException -> 0x0044 }
            r29.OooO0o0()     // Catch:{ IOException -> 0x0044 }
            goto L_0x004a
        L_0x0044:
            java.lang.Long r1 = java.lang.Long.valueOf(r9)
            r0.lastEOFMarker = r1
        L_0x004a:
            r6.read()
            goto L_0x001a
        L_0x004e:
            r6.seek(r7)
            java.lang.Long r1 = r0.lastEOFMarker
            if (r1 != 0) goto L_0x005b
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            r0.lastEOFMarker = r1
        L_0x005b:
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.bfSearchCOSObjectKeyOffsets = r1
            long r7 = r6.getPosition()
            java.lang.String r1 = "ndo"
            char[] r1 = r1.toCharArray()
            java.lang.String r9 = "bj"
            char[] r9 = r9.toCharArray()
            r10 = -9223372036854775808
            r13 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r4
            r15 = r13
            r16 = 0
            r13 = r10
        L_0x007b:
            r6.seek(r2)
            int r12 = r6.read()
            r17 = 1
            long r19 = r2 + r17
            boolean r21 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.cWbN6pumKk(r12)
            r22 = 0
            r24 = 1
            if (r21 == 0) goto L_0x0117
            char[] r4 = OooO00o
            boolean r4 = r0.OooOoO(r4)
            if (r4 == 0) goto L_0x0114
            r4 = -1
            long r4 = r4 + r2
            r6.seek(r4)
            int r4 = r6.peek()
            boolean r5 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.DxDJysLV5r(r4)
            if (r5 == 0) goto L_0x010f
            int r4 = r4 + -48
            r27 = -2
            long r2 = r2 + r27
            r6.seek(r2)
            oOOO0O0O.oO00OoOo.OooO0Oo r5 = r0.HISPj7KHQ7
            int r12 = r5.peek()
            boolean r12 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.cWbN6pumKk(r12)
            if (r12 == 0) goto L_0x010f
        L_0x00bd:
            r25 = 6
            int r12 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r12 <= 0) goto L_0x00d3
            int r12 = r5.peek()
            boolean r12 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.cWbN6pumKk(r12)
            if (r12 == 0) goto L_0x00d3
            long r2 = r2 - r17
            r6.seek(r2)
            goto L_0x00bd
        L_0x00d3:
            r5 = 0
            r25 = 6
        L_0x00d6:
            int r12 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r12 <= 0) goto L_0x00e8
            boolean r12 = r29.eyd3OXAZgV()
            if (r12 == 0) goto L_0x00e8
            long r2 = r2 - r17
            r6.seek(r2)
            r5 = r24
            goto L_0x00d6
        L_0x00e8:
            if (r5 == 0) goto L_0x0111
            r6.read()
            long r27 = r29.OooO0oo()
            int r5 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r5 <= 0) goto L_0x0103
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r5 = r0.bfSearchCOSObjectKeyOffsets
            oOOO0O0O.oOOoOOO0.OooO0o0 r12 = new oOOO0O0O.oOOoOOO0.OooO0o0
            r12.<init>(r10, r15)
            java.lang.Long r10 = java.lang.Long.valueOf(r13)
            r5.put(r12, r10)
        L_0x0103:
            long r13 = r2 + r17
            r2 = 2
            long r2 = (long) r2
            long r19 = r19 + r2
            r15 = r4
            r10 = r27
            r16 = 0
            goto L_0x0111
        L_0x010f:
            r25 = 6
        L_0x0111:
            r2 = r19
            goto L_0x013d
        L_0x0114:
            r25 = 6
            goto L_0x0119
        L_0x0117:
            r25 = r4
        L_0x0119:
            r2 = 101(0x65, float:1.42E-43)
            if (r12 != r2) goto L_0x0111
            boolean r2 = r0.OooOoO(r1)
            if (r2 == 0) goto L_0x0111
            int r2 = r1.length
            long r2 = (long) r2
            long r2 = r19 + r2
            r6.seek(r2)
            boolean r4 = r6.R7N8DF4OVS()
            if (r4 == 0) goto L_0x0133
        L_0x0130:
            r16 = r24
            goto L_0x013d
        L_0x0133:
            boolean r4 = r0.OooOoO(r9)
            if (r4 == 0) goto L_0x013d
            int r4 = r9.length
            long r4 = (long) r4
            long r2 = r2 + r4
            goto L_0x0130
        L_0x013d:
            java.lang.Long r4 = r0.lastEOFMarker
            long r4 = r4.longValue()
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 >= 0) goto L_0x0152
            boolean r4 = r6.R7N8DF4OVS()
            if (r4 == 0) goto L_0x014e
            goto L_0x0152
        L_0x014e:
            r4 = r25
            goto L_0x007b
        L_0x0152:
            java.lang.Long r1 = r0.lastEOFMarker
            long r1 = r1.longValue()
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L_0x0163
            if (r16 == 0) goto L_0x0175
        L_0x0163:
            int r1 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r1 <= 0) goto L_0x0175
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r1 = r0.bfSearchCOSObjectKeyOffsets
            oOOO0O0O.oOOoOOO0.OooO0o0 r2 = new oOOO0O0O.oOOoOOO0.OooO0o0
            r2.<init>(r10, r15)
            java.lang.Long r3 = java.lang.Long.valueOf(r13)
            r1.put(r2, r3)
        L_0x0175:
            r6.seek(r7)
        L_0x0178:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7375Wja3o2vx62.OooOOOO():void");
    }

    public final void OooOOOo(C9556DxDJysLV5r dxDJysLV5r) {
        if (this.trailerWasRebuild) {
            C9574Wja3o2vx62 o000oOoO = dxDJysLV5r.o000oOoO(C9559OooO00o.o00O0O00);
            if (o000oOoO instanceof C9556DxDJysLV5r) {
                OooOOo0((C9556DxDJysLV5r) o000oOoO, new HashSet());
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0067, code lost:
        if ("XRef".equals(r11.o000000(oOOO0O0O.oOOoOOO0.C9559OooO00o.o00OO0)) != false) goto L_0x0069;
     */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x026d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long OooOOo(long r30) {
        /*
            r29 = this;
            r0 = r29
            r1 = r30
            boolean r3 = r0.isLenient
            if (r3 != 0) goto L_0x0009
            return r1
        L_0x0009:
            oOOO0O0O.oO0oOOOo.BsUTWEAMAI r3 = r0.DxDJysLV5r
            r3.seek(r1)
            r29.OooOO0O()
            int r4 = r3.peek()
            r5 = 120(0x78, float:1.68E-43)
            if (r4 != r5) goto L_0x0022
            char[] r4 = XREF_TABLE
            boolean r4 = r0.OooOoO(r4)
            if (r4 == 0) goto L_0x0022
            return r1
        L_0x0022:
            r4 = 0
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0282
            boolean r9 = r0.isLenient
            if (r9 == 0) goto L_0x0069
            if (r6 != 0) goto L_0x002f
            goto L_0x0069
        L_0x002f:
            r9 = 1
            long r11 = r1 - r9
            r3.seek(r11)
            int r11 = r3.read()
            boolean r11 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.cWbN6pumKk(r11)
            if (r11 == 0) goto L_0x006f
            r29.OooOO0O()
            boolean r11 = r29.eyd3OXAZgV()
            if (r11 == 0) goto L_0x006f
            r29.OooO0oo()     // Catch:{ IOException -> 0x006c }
            r29.OooO0o0()     // Catch:{ IOException -> 0x006c }
            char[] r11 = OooO00o     // Catch:{ IOException -> 0x006c }
            r0.OooO0Oo(r11)     // Catch:{ IOException -> 0x006c }
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r11 = r29.SJowARcXwM()     // Catch:{ IOException -> 0x006c }
            r3.seek(r1)     // Catch:{ IOException -> 0x006c }
            java.lang.String r12 = "XRef"
            oOOO0O0O.oOOoOOO0.OooO00o r13 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00OO0     // Catch:{ IOException -> 0x006c }
            java.lang.String r11 = r11.o000000(r13)     // Catch:{ IOException -> 0x006c }
            boolean r11 = r12.equals(r11)     // Catch:{ IOException -> 0x006c }
            if (r11 == 0) goto L_0x006f
        L_0x0069:
            r2 = r1
            goto L_0x0281
        L_0x006c:
            r3.seek(r1)
        L_0x006f:
            java.lang.String r11 = "PdfBox-Android"
            if (r6 >= 0) goto L_0x008b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "Invalid object offset "
            r3.<init>(r6)
            r3.append(r1)
            java.lang.String r1 = " when searching for a xref table/stream"
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            android.util.Log.e(r11, r1)
            goto L_0x0280
        L_0x008b:
            java.util.List<java.lang.Long> r6 = r0.bfSearchXRefTablesOffsets
            oOOO0O0O.oO00OoOo.OooO0Oo r12 = r0.HISPj7KHQ7
            r13 = 6
            if (r6 != 0) goto L_0x00db
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r0.bfSearchXRefTablesOffsets = r6
            long r7 = r3.getPosition()
            r3.seek(r13)
        L_0x00a1:
            boolean r6 = r3.R7N8DF4OVS()
            if (r6 != 0) goto L_0x00d8
            char[] r6 = XREF_TABLE
            boolean r6 = r0.OooOoO(r6)
            if (r6 == 0) goto L_0x00d2
            long r17 = r3.getPosition()
            long r4 = r17 - r9
            r3.seek(r4)
            int r4 = r12.peek()
            boolean r4 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.cWbN6pumKk(r4)
            if (r4 == 0) goto L_0x00cb
            java.util.List<java.lang.Long> r4 = r0.bfSearchXRefTablesOffsets
            java.lang.Long r5 = java.lang.Long.valueOf(r17)
            r4.add(r5)
        L_0x00cb:
            r4 = 4
            long r4 = r17 + r4
            r3.seek(r4)
        L_0x00d2:
            r3.read()
            r4 = 0
            goto L_0x00a1
        L_0x00d8:
            r3.seek(r7)
        L_0x00db:
            java.util.List<java.lang.Long> r4 = r0.bfSearchXRefStreamsOffsets
            java.lang.String r5 = " -> "
            if (r4 != 0) goto L_0x01e6
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r0.bfSearchXRefStreamsOffsets = r4
            long r6 = r3.getPosition()
            r3.seek(r13)
            java.lang.String r4 = " obj"
            char[] r4 = r4.toCharArray()
        L_0x00f5:
            boolean r8 = r3.R7N8DF4OVS()
            if (r8 != 0) goto L_0x01df
            char[] r8 = XREF_STREAM
            boolean r8 = r0.OooOoO(r8)
            if (r8 == 0) goto L_0x01ce
            long r13 = r3.getPosition()
            r21 = 0
            r24 = r21
            r8 = 1
            r22 = -1
        L_0x010e:
            r15 = 40
            if (r8 >= r15) goto L_0x01b1
            if (r24 != 0) goto L_0x01b1
            int r15 = r8 * 10
            long r9 = (long) r15
            long r9 = r13 - r9
            r19 = 0
            int r15 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r15 <= 0) goto L_0x01a2
            r3.seek(r9)
            r15 = r21
        L_0x0124:
            r1 = 10
            if (r15 >= r1) goto L_0x01a2
            boolean r1 = r0.OooOoO(r4)
            if (r1 == 0) goto L_0x0193
            r27 = r6
            r1 = 1
            long r6 = r9 - r1
            r3.seek(r6)
            int r1 = r3.peek()
            boolean r1 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.DxDJysLV5r(r1)
            if (r1 == 0) goto L_0x0179
            r1 = 2
            long r1 = r9 - r1
            r3.seek(r1)
            int r1 = r12.peek()
            r2 = 32
            if (r2 != r1) goto L_0x0179
            r1 = 3
            long r9 = r9 - r1
            r3.seek(r9)
            r6 = r21
            r1 = 6
        L_0x015a:
            int r7 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r7 <= 0) goto L_0x016d
            boolean r7 = r29.eyd3OXAZgV()
            if (r7 == 0) goto L_0x016d
            r15 = 1
            long r9 = r9 - r15
            r3.seek(r9)
            int r6 = r6 + 1
            goto L_0x015a
        L_0x016d:
            if (r6 <= 0) goto L_0x0176
            r3.read()
            long r22 = r3.getPosition()
        L_0x0176:
            r6 = r22
            goto L_0x017c
        L_0x0179:
            r1 = 6
            goto L_0x0176
        L_0x017c:
            java.lang.String r9 = "Fixed reference for xref stream "
            java.lang.StringBuilder r9 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r9, r5, r13)
            r9.append(r6)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r11, r9)
            r22 = r6
            r6 = 1
            r24 = 1
            goto L_0x01a8
        L_0x0193:
            r27 = r6
            r1 = 6
            r6 = 1
            long r9 = r9 + r6
            r3.read()
            int r15 = r15 + 1
            r6 = r27
            goto L_0x0124
        L_0x01a2:
            r27 = r6
            r1 = 6
            r6 = 1
        L_0x01a8:
            int r8 = r8 + 1
            r1 = r30
            r9 = r6
            r6 = r27
            goto L_0x010e
        L_0x01b1:
            r27 = r6
            r6 = r9
            r1 = 6
            r19 = 0
            r8 = -1
            int r10 = (r22 > r8 ? 1 : (r22 == r8 ? 0 : -1))
            if (r10 <= 0) goto L_0x01c7
            java.util.List<java.lang.Long> r8 = r0.bfSearchXRefStreamsOffsets
            java.lang.Long r9 = java.lang.Long.valueOf(r22)
            r8.add(r9)
        L_0x01c7:
            r8 = 5
            long r13 = r13 + r8
            r3.seek(r13)
            goto L_0x01d4
        L_0x01ce:
            r27 = r6
            r6 = r9
            r1 = r13
            r19 = 0
        L_0x01d4:
            r3.read()
            r13 = r1
            r9 = r6
            r6 = r27
            r1 = r30
            goto L_0x00f5
        L_0x01df:
            r8 = r6
            r19 = 0
            r3.seek(r8)
            goto L_0x01e8
        L_0x01e6:
            r19 = 0
        L_0x01e8:
            java.util.List<java.lang.Long> r1 = r0.bfSearchXRefTablesOffsets
            if (r1 == 0) goto L_0x01f5
            r2 = r30
            long r6 = OoooO0(r2, r1)
            r25 = r6
            goto L_0x01f9
        L_0x01f5:
            r2 = r30
            r25 = -1
        L_0x01f9:
            java.util.List<java.lang.Long> r1 = r0.bfSearchXRefStreamsOffsets
            if (r1 == 0) goto L_0x0204
            long r6 = OoooO0(r2, r1)
        L_0x0201:
            r8 = -1
            goto L_0x0207
        L_0x0204:
            r6 = -1
            goto L_0x0201
        L_0x0207:
            int r1 = (r25 > r8 ? 1 : (r25 == r8 ? 0 : -1))
            if (r1 <= 0) goto L_0x0239
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 <= 0) goto L_0x0239
            long r8 = r2 - r25
            long r12 = r2 - r6
            long r8 = java.lang.Math.abs(r8)
            long r12 = java.lang.Math.abs(r12)
            int r1 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r1 <= 0) goto L_0x022b
            java.util.List<java.lang.Long> r1 = r0.bfSearchXRefStreamsOffsets
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            r1.remove(r4)
            r25 = r6
            goto L_0x0234
        L_0x022b:
            java.util.List<java.lang.Long> r1 = r0.bfSearchXRefTablesOffsets
            java.lang.Long r4 = java.lang.Long.valueOf(r25)
            r1.remove(r4)
        L_0x0234:
            r6 = r25
            r25 = -1
            goto L_0x0257
        L_0x0239:
            if (r1 <= 0) goto L_0x0245
            java.util.List<java.lang.Long> r1 = r0.bfSearchXRefTablesOffsets
            java.lang.Long r4 = java.lang.Long.valueOf(r25)
            r1.remove(r4)
            goto L_0x0234
        L_0x0245:
            r25 = -1
            int r1 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r1 <= 0) goto L_0x0255
            java.util.List<java.lang.Long> r1 = r0.bfSearchXRefStreamsOffsets
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            r1.remove(r4)
            goto L_0x0257
        L_0x0255:
            r6 = r25
        L_0x0257:
            int r1 = (r6 > r25 ? 1 : (r6 == r25 ? 0 : -1))
            if (r1 <= 0) goto L_0x026d
            java.lang.String r1 = "Fixed reference for xref table/stream "
            java.lang.StringBuilder r1 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r1, r5, r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r11, r1)
            r4 = r6
            goto L_0x0280
        L_0x026d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "Can't find the object xref table/stream at offset "
            r1.<init>(r4)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.e(r11, r1)
            r4 = r19
        L_0x0280:
            return r4
        L_0x0281:
            return r2
        L_0x0282:
            r1 = -1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7375Wja3o2vx62.OooOOo(long):long");
    }

    public final C7978eyd3OXAZgV OooOo0() {
        if (this.Wja3o2vx62 != null) {
            return this.encryption;
        }
        throw new IOException("You must parse the document first before calling getEncryption()");
    }

    public final C7968HISPj7KHQ7 OooOo00() {
        if (this.Wja3o2vx62 != null) {
            return this.accessPermission;
        }
        throw new IOException("You must parse the document first before calling getAccessPermission()");
    }

    /* JADX INFO: finally extract failed */
    public final long OooOo0o() {
        C8280BsUTWEAMAI bsUTWEAMAI = this.DxDJysLV5r;
        try {
            long j = this.BsUTWEAMAI;
            int i = this.readTrailBytes;
            if (j < ((long) i)) {
                i = (int) j;
            }
            byte[] bArr = new byte[i];
            long j2 = j - ((long) i);
            bsUTWEAMAI.seek(j2);
            int i2 = 0;
            while (i2 < i) {
                int i3 = i - i2;
                int read = bsUTWEAMAI.read(bArr, i2, i3);
                if (read >= 1) {
                    i2 += read;
                } else {
                    throw new IOException("No more bytes to read for trailing buffer, but expected: " + i3);
                }
            }
            bsUTWEAMAI.seek(0);
            char[] cArr = OyIbF7L6XB;
            int OooOoOO = OooOoOO(cArr, bArr, i);
            if (OooOoOO >= 0) {
                i = OooOoOO;
            } else if (this.isLenient) {
                Log.d("PdfBox-Android", "Missing end of file marker '" + new String(cArr) + "'");
            } else {
                throw new IOException("Missing end of file marker '" + new String(cArr) + "'");
            }
            int OooOoOO2 = OooOoOO(STARTXREF, bArr, i);
            if (OooOoOO2 >= 0) {
                return j2 + ((long) OooOoOO2);
            }
            throw new IOException("Missing 'startxref' marker.");
        } catch (Throwable th) {
            bsUTWEAMAI.seek(0);
            throw th;
        }
    }

    public final boolean OooOoO(char[] cArr) {
        C8280BsUTWEAMAI bsUTWEAMAI = this.DxDJysLV5r;
        long position = bsUTWEAMAI.getPosition();
        int length = cArr.length;
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            }
            if (bsUTWEAMAI.read() != cArr[i]) {
                break;
            }
            i++;
        }
        bsUTWEAMAI.seek(position);
        return z;
    }

    public final boolean OooOoO0() {
        return this.isLenient;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:65:0x01e4, code lost:
        if (r2.isEmpty() == false) goto L_0x01e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x01e7, code lost:
        r5 = ((java.util.List) r2.remove(r2.firstKey())).iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x01f9, code lost:
        if (r5.hasNext() == false) goto L_0x0032;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x01fb, code lost:
        r7 = (oOOO0O0O.oOOoOOO0.C9562OooO0Oo) r5.next();
        r8 = Oooo00O(r7, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0205, code lost:
        if (r8 == null) goto L_0x01f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0207, code lost:
        r7.o000oOoO(r8);
        OooOOO0(r1, r8, r4);
        r3.add(java.lang.Long.valueOf(OooOo0O(r7)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOoo(oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r r18) {
        /*
            r17 = this;
            r0 = r17
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.util.TreeMap r2 = new java.util.TreeMap
            r2.<init>()
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>()
            r5 = r18
            java.util.Map r5 = r5.o0000OO0
            java.util.Collection r5 = r5.values()
            java.util.Iterator r5 = r5.iterator()
        L_0x0022:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0032
            java.lang.Object r6 = r5.next()
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r6 = (oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62) r6
            OooOOO0(r1, r6, r4)
            goto L_0x0022
        L_0x0032:
            boolean r5 = r1.isEmpty()
            if (r5 == 0) goto L_0x003e
            boolean r5 = r2.isEmpty()
            if (r5 != 0) goto L_0x01e6
        L_0x003e:
            java.lang.Object r5 = r1.poll()
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r5 = (oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62) r5
            r6 = 0
            if (r5 == 0) goto L_0x01e0
            boolean r7 = r5 instanceof oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r
            if (r7 == 0) goto L_0x0067
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r5 = (oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r) r5
            java.util.Map r5 = r5.o0000OO0
            java.util.Collection r5 = r5.values()
            java.util.Iterator r5 = r5.iterator()
        L_0x0057:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x003e
            java.lang.Object r6 = r5.next()
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r6 = (oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62) r6
            OooOOO0(r1, r6, r4)
            goto L_0x0057
        L_0x0067:
            boolean r7 = r5 instanceof oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7
            if (r7 == 0) goto L_0x0081
            oOOO0O0O.oOOoOOO0.HISPj7KHQ7 r5 = (oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x0071:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x003e
            java.lang.Object r6 = r5.next()
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r6 = (oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62) r6
            OooOOO0(r1, r6, r4)
            goto L_0x0071
        L_0x0081:
            boolean r7 = r5 instanceof oOOO0O0O.oOOoOOO0.C9562OooO0Oo
            if (r7 == 0) goto L_0x003e
            oOOO0O0O.oOOoOOO0.OooO0Oo r5 = (oOOO0O0O.oOOoOOO0.C9562OooO0Oo) r5
            long r7 = OooOo0O(r5)
            oOOO0O0O.oOOoOOO0.OooO0o0 r9 = new oOOO0O0O.oOOoOOO0.OooO0o0
            long r10 = r5.Oooo0o0()
            int r12 = r5.Oooo000()
            r9.<init>(r10, r12)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            boolean r7 = r3.contains(r7)
            if (r7 != 0) goto L_0x003e
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r7 = r0.Wja3o2vx62
            java.util.Map r7 = r7.o0OOO0o()
            java.lang.Object r7 = r7.get(r9)
            java.lang.Long r7 = (java.lang.Long) r7
            java.lang.String r8 = " for object "
            java.lang.String r10 = "Set missing "
            java.lang.String r11 = "PdfBox-Android"
            if (r7 != 0) goto L_0x00e5
            boolean r12 = r0.isLenient
            if (r12 == 0) goto L_0x00e5
            r17.OooOOOO()
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r7 = r0.bfSearchCOSObjectKeyOffsets
            java.lang.Object r7 = r7.get(r9)
            java.lang.Long r7 = (java.lang.Long) r7
            if (r7 == 0) goto L_0x00e5
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r10)
            r12.append(r7)
            r12.append(r8)
            r12.append(r9)
            java.lang.String r12 = r12.toString()
            android.util.Log.d(r11, r12)
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r12 = r0.Wja3o2vx62
            java.util.Map r12 = r12.o0OOO0o()
            r12.put(r9, r7)
        L_0x00e5:
            if (r7 == 0) goto L_0x01d3
            long r12 = r7.longValue()
            r14 = 0
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L_0x01d3
            long r12 = r7.longValue()
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 <= 0) goto L_0x0102
            java.util.List r5 = java.util.Collections.singletonList(r5)
            r2.put(r7, r5)
            goto L_0x003e
        L_0x0102:
            oOOO0O0O.oOOoOOO0.OooO0o0 r12 = new oOOO0O0O.oOOoOOO0.OooO0o0
            long r14 = r7.longValue()
            long r13 = -r14
            int r7 = (int) r13
            long r13 = (long) r7
            r12.<init>(r13, r6)
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r7 = r0.Wja3o2vx62
            java.util.Map r7 = r7.o0OOO0o()
            java.lang.Object r7 = r7.get(r12)
            java.lang.Long r7 = (java.lang.Long) r7
            if (r7 == 0) goto L_0x0126
            long r13 = r7.longValue()
            r15 = 0
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 > 0) goto L_0x0159
        L_0x0126:
            boolean r13 = r0.isLenient
            java.lang.String r14 = "': "
            java.lang.String r15 = "Invalid object stream xref object reference for key '"
            if (r13 == 0) goto L_0x01b0
            r17.OooOOOO()
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r7 = r0.bfSearchCOSObjectKeyOffsets
            java.lang.Object r7 = r7.get(r12)
            java.lang.Long r7 = (java.lang.Long) r7
            if (r7 == 0) goto L_0x0199
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r10)
            r9.append(r7)
            r9.append(r8)
            r9.append(r12)
            java.lang.String r8 = r9.toString()
            android.util.Log.d(r11, r8)
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r8 = r0.Wja3o2vx62
            java.util.Map r8 = r8.o0OOO0o()
            r8.put(r12, r7)
        L_0x0159:
            java.lang.Object r8 = r2.get(r7)
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L_0x016a
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r2.put(r7, r8)
            goto L_0x016e
        L_0x016a:
            boolean r9 = r8 instanceof java.util.ArrayList
            if (r9 == 0) goto L_0x0173
        L_0x016e:
            r8.add(r5)
            goto L_0x003e
        L_0x0173:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r5)
            java.lang.String r3 = " cannot be assigned to offset "
            r2.append(r3)
            r2.append(r7)
            java.lang.String r3 = ", this belongs to "
            r2.append(r3)
            java.lang.Object r3 = r8.get(r6)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0199:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r15)
            r5.append(r9)
            r5.append(r14)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            android.util.Log.w(r11, r5)
            goto L_0x003e
        L_0x01b0:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r15)
            r5.append(r9)
            r5.append(r14)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            boolean r6 = r0.isLenient
            if (r6 == 0) goto L_0x01cd
            if (r7 != 0) goto L_0x01cd
            android.util.Log.w(r11, r5)
            goto L_0x003e
        L_0x01cd:
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r5)
            throw r1
        L_0x01d3:
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r5 = r0.Wja3o2vx62
            oOOO0O0O.oOOoOOO0.OooO0Oo r5 = r5.OoooO00(r9)
            oOOO0O0O.oOOoOOO0.OooO0O0 r6 = oOOO0O0O.oOOoOOO0.C9560OooO0O0.o0000OO
            r5.o000oOoO(r6)
            goto L_0x003e
        L_0x01e0:
            boolean r5 = r2.isEmpty()
            if (r5 == 0) goto L_0x01e7
        L_0x01e6:
            return
        L_0x01e7:
            java.lang.Object r5 = r2.firstKey()
            java.lang.Object r5 = r2.remove(r5)
            java.util.List r5 = (java.util.List) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x01f5:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0032
            java.lang.Object r7 = r5.next()
            oOOO0O0O.oOOoOOO0.OooO0Oo r7 = (oOOO0O0O.oOOoOOO0.C9562OooO0Oo) r7
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r8 = r0.Oooo00O(r7, r6)
            if (r8 == 0) goto L_0x01f5
            r7.o000oOoO(r8)
            OooOOO0(r1, r8, r4)
            long r7 = OooOo0O(r7)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            r3.add(r7)
            goto L_0x01f5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7375Wja3o2vx62.OooOoo(oOOO0O0O.oOOoOOO0.DxDJysLV5r):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x0175  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0191  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOOoOOO0.C9566OooO0oo OooOoo0(oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r r18) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r2 = r1.Wja3o2vx62
            oOOO0O0O.oOOoOOO0.OooO0oo r2 = r2.OooOoOO(r0)
            r17.OooO()
            r17.OooOO0o()
            oOOO0O0O.oOOoOOO0.OooO00o r3 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooo0
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r3 = r0.o0Oo0oo(r3)
            oOOO0O0O.oOOoOOO0.OooO00o r4 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00OO0
            oOOO0O0O.oOOoOOO0.OooO00o r0 = r0.Oooo0o0(r4)
            java.lang.String r4 = "PdfBox-Android"
            oOOO0O0O.oO0oOOOo.BsUTWEAMAI r5 = r1.DxDJysLV5r
            r6 = 0
            if (r3 != 0) goto L_0x0024
            goto L_0x0080
        L_0x0024:
            boolean r7 = r3 instanceof oOOO0O0O.oOOoOOO0.C9561OooO0OO
            if (r7 == 0) goto L_0x002c
            oOOO0O0O.oOOoOOO0.OooO0OO r3 = (oOOO0O0O.oOOoOOO0.C9561OooO0OO) r3
            r6 = r3
            goto L_0x0080
        L_0x002c:
            boolean r7 = r3 instanceof oOOO0O0O.oOOoOOO0.C9562OooO0Oo
            if (r7 == 0) goto L_0x0224
            oOOO0O0O.oOOoOOO0.OooO0Oo r3 = (oOOO0O0O.oOOoOOO0.C9562OooO0Oo) r3
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r7 = r3.Oooo00O()
            if (r7 != 0) goto L_0x004c
            long r7 = r5.getPosition()
            oOOO0O0O.oOOoOOO0.OooO00o r9 = oOOO0O0O.oOOoOOO0.C9559OooO00o.oOO00O
            boolean r0 = r9.equals(r0)
            r1.Oooo00O(r3, r0)
            r5.seek(r7)
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r7 = r3.Oooo00O()
        L_0x004c:
            if (r7 == 0) goto L_0x021b
            oOOO0O0O.oOOoOOO0.OooO0O0 r0 = oOOO0O0O.oOOoOOO0.C9560OooO0O0.o0000OO
            if (r0 != r7) goto L_0x0079
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "Length object ("
            r0.<init>(r7)
            long r7 = r3.Oooo0o0()
            r0.append(r7)
            java.lang.String r7 = " "
            r0.append(r7)
            int r3 = r3.Oooo000()
            r0.append(r3)
            java.lang.String r3 = ") not found"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r4, r0)
            goto L_0x0080
        L_0x0079:
            boolean r0 = r7 instanceof oOOO0O0O.oOOoOOO0.C9561OooO0OO
            if (r0 == 0) goto L_0x01f6
            oOOO0O0O.oOOoOOO0.OooO0OO r7 = (oOOO0O0O.oOOoOOO0.C9561OooO0OO) r7
            r6 = r7
        L_0x0080:
            if (r6 != 0) goto L_0x00a4
            boolean r0 = r1.isLenient
            if (r0 == 0) goto L_0x009c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "The stream doesn't provide any stream length, using fallback readUntilEnd, at offset "
            r0.<init>(r3)
            long r7 = r5.getPosition()
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r4, r0)
            goto L_0x00a4
        L_0x009c:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "Missing length for stream."
            r0.<init>(r2)
            throw r0
        L_0x00a4:
            if (r6 == 0) goto L_0x014d
            long r7 = r6.Oooo000()
            long r9 = r5.getPosition()
            long r11 = r9 + r7
            long r13 = r1.BsUTWEAMAI
            int r0 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            java.lang.String r3 = ", expected end position: "
            java.lang.String r13 = ", length: "
            r14 = 0
            if (r0 <= 0) goto L_0x00d4
            java.lang.String r0 = "The end of the stream is out of range, using workaround to read the stream, stream start position: "
            java.lang.StringBuilder r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r0, r13, r9)
            r0.append(r7)
            r0.append(r3)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r4, r0)
            r16 = r6
            goto L_0x0127
        L_0x00d4:
            r5.seek(r11)
            r17.OooOO0O()
            byte[] r0 = ENDSTREAM
            int r15 = r5.peek()
            byte r1 = r0[r14]
            if (r15 != r1) goto L_0x0106
            int r1 = r0.length
            byte[] r15 = new byte[r1]
            int r16 = r5.read(r15, r14, r1)
            r14 = r16
        L_0x00ed:
            r16 = r6
            if (r14 >= r1) goto L_0x00fe
            int r6 = r1 - r14
            int r6 = r5.read(r15, r14, r6)
            if (r6 >= 0) goto L_0x00fa
            goto L_0x00fe
        L_0x00fa:
            int r14 = r14 + r6
            r6 = r16
            goto L_0x00ed
        L_0x00fe:
            boolean r0 = java.util.Arrays.equals(r0, r15)
            r5.o00Ooo(r14)
            goto L_0x0109
        L_0x0106:
            r16 = r6
            r0 = 0
        L_0x0109:
            if (r0 != 0) goto L_0x0123
            java.lang.String r0 = "The end of the stream doesn't point to the correct offset, using workaround to read the stream, stream start position: "
            java.lang.StringBuilder r0 = oOOO0O0O.OoooOoo.C0810OooO0o.OooOO0o(r0, r13, r9)
            r0.append(r7)
            r0.append(r3)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r4, r0)
            r14 = 0
            goto L_0x0124
        L_0x0123:
            r14 = 1
        L_0x0124:
            r5.seek(r9)
        L_0x0127:
            if (r14 == 0) goto L_0x0148
            oOOO0O0O.oOOoOOO0.OooO0oO r1 = r2.o0000o0O()
            r6 = r17
            r3 = r16
            r6.Oooo0o(r1, r3)     // Catch:{ all -> 0x013d }
            r1.close()
            oOOO0O0O.oOOoOOO0.OooO00o r0 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooo0
            r2.o000OO(r0, r3)
            goto L_0x0165
        L_0x013d:
            r0 = move-exception
            r4 = r0
            r1.close()
            oOOO0O0O.oOOoOOO0.OooO00o r0 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooo0
            r2.o000OO(r0, r3)
            throw r4
        L_0x0148:
            r6 = r17
            r3 = r16
            goto L_0x014f
        L_0x014d:
            r3 = r6
            r6 = r1
        L_0x014f:
            oOOO0O0O.oOOoOOO0.OooO0oO r1 = r2.o0000o0O()
            oOOO0O0O.oO00OoOo.eyd3OXAZgV r0 = new oOOO0O0O.oO00OoOo.eyd3OXAZgV     // Catch:{ all -> 0x01ea }
            r0.<init>(r1)     // Catch:{ all -> 0x01ea }
            r6.Oooo0o0(r0)     // Catch:{ all -> 0x01ea }
            r1.close()
            if (r3 == 0) goto L_0x0165
            oOOO0O0O.oOOoOOO0.OooO00o r0 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooo0
            r2.o000OO(r0, r3)
        L_0x0165:
            java.lang.String r0 = r17.OooO()
            java.lang.String r1 = "endobj"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x0191
            boolean r1 = r6.isLenient
            if (r1 == 0) goto L_0x0191
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "stream ends with 'endobj' instead of 'endstream' at offset "
            r0.<init>(r1)
            long r7 = r5.getPosition()
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            android.util.Log.w(r4, r0)
            byte[] r0 = ENDOBJ
            int r0 = r0.length
            r5.o00Ooo(r0)
            goto L_0x01d0
        L_0x0191:
            int r1 = r0.length()
            java.lang.String r3 = "endstream"
            r7 = 9
            if (r1 <= r7) goto L_0x01ca
            boolean r1 = r6.isLenient
            if (r1 == 0) goto L_0x01ca
            boolean r1 = r0.startsWith(r3)
            if (r1 == 0) goto L_0x01ca
            java.lang.String r1 = "stream ends with '"
            java.lang.String r3 = "' instead of 'endstream' at offset "
            java.lang.StringBuilder r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r1, r0, r3)
            long r8 = r5.getPosition()
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            android.util.Log.w(r4, r1)
            java.lang.String r0 = r0.substring(r7)
            java.nio.charset.Charset r1 = oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7.DxDJysLV5r
            byte[] r0 = r0.getBytes(r1)
            int r0 = r0.length
            r5.o00Ooo(r0)
            goto L_0x01d0
        L_0x01ca:
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L_0x01d1
        L_0x01d0:
            return r2
        L_0x01d1:
            java.io.IOException r1 = new java.io.IOException
            java.lang.String r2 = "Error reading stream, expected='endstream' actual='"
            java.lang.String r3 = "' at offset "
            java.lang.StringBuilder r0 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r2, r0, r3)
            long r2 = r5.getPosition()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x01ea:
            r0 = move-exception
            r1.close()
            if (r3 == 0) goto L_0x01f5
            oOOO0O0O.oOOoOOO0.OooO00o r1 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooo0
            r2.o000OO(r1, r3)
        L_0x01f5:
            throw r0
        L_0x01f6:
            r6 = r1
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Wrong type of referenced length object "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r2 = ": "
            r1.append(r2)
            java.lang.Class r2 = r7.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x021b:
            r6 = r1
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Length object content was not read."
            r0.<init>(r1)
            throw r0
        L_0x0224:
            r6 = r1
            java.io.IOException r0 = new java.io.IOException
            java.lang.Class r1 = r3.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r2 = "Wrong type of length object: "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7375Wja3o2vx62.OooOoo0(oOOO0O0O.oOOoOOO0.DxDJysLV5r):oOOO0O0O.oOOoOOO0.OooO0oo");
    }

    public final void OooOooO(C9562OooO0Oo oooO0Oo) {
        Oooo00O(oooO0Oo, true);
        if (oooO0Oo.Oooo00O() instanceof C9556DxDJysLV5r) {
            for (C9574Wja3o2vx62 wja3o2vx62 : ((C9556DxDJysLV5r) oooO0Oo.Oooo00O()).o0000OO0.values()) {
                if (wja3o2vx62 instanceof C9562OooO0Oo) {
                    C9562OooO0Oo oooO0Oo2 = (C9562OooO0Oo) wja3o2vx62;
                    if (oooO0Oo2.Oooo00O() == null) {
                        OooOooO(oooO0Oo2);
                    }
                }
            }
            return;
        }
        throw new IOException("Dictionary object expected at offset " + this.DxDJysLV5r.getPosition());
    }

    public final boolean OooOooo(String str, String str2) {
        String OooO0o = OooO0o();
        if (!OooO0o.contains(str)) {
            OooO0o = OooO0o();
            while (!OooO0o.contains(str) && (OooO0o.length() <= 0 || !Character.isDigit(OooO0o.charAt(0)))) {
                OooO0o = OooO0o();
            }
        }
        boolean contains = OooO0o.contains(str);
        C8280BsUTWEAMAI bsUTWEAMAI = this.DxDJysLV5r;
        if (!contains) {
            bsUTWEAMAI.seek(0);
            return false;
        }
        int indexOf = OooO0o.indexOf(str);
        if (indexOf > 0) {
            OooO0o = OooO0o.substring(indexOf);
        }
        if (OooO0o.startsWith(str) && !OooO0o.matches(str.concat("\\d.\\d"))) {
            if (OooO0o.length() < str.length() + 3) {
                OooO0o = str.concat(str2);
                Log.d("PdfBox-Android", "No version found, set to " + str2 + " as default.");
            } else {
                String str3 = OooO0o.substring(str.length() + 3, OooO0o.length()) + "\n";
                OooO0o = OooO0o.substring(0, str.length() + 3);
                bsUTWEAMAI.o00Ooo(str3.getBytes(C7421HISPj7KHQ7.DxDJysLV5r).length);
            }
        }
        float f = -1.0f;
        try {
            String[] split = OooO0o.split("-");
            if (split.length == 2) {
                f = Float.parseFloat(split[1]);
            }
        } catch (NumberFormatException e) {
            Log.d("PdfBox-Android", "Can't parse the header version.", e);
        }
        if (f < 0.0f) {
            if (this.isLenient) {
                f = 1.7f;
            } else {
                throw new IOException(C0810OooO0o.OooO0o("Error getting header version: ", OooO0o));
            }
        }
        this.Wja3o2vx62.o000OO(f);
        bsUTWEAMAI.seek(0);
        return true;
    }

    public final C9556DxDJysLV5r Oooo() {
        boolean z;
        C9556DxDJysLV5r dxDJysLV5r;
        C9556DxDJysLV5r Oooo0oO;
        C9556DxDJysLV5r Oooo0oO2;
        C9556DxDJysLV5r dxDJysLV5r2 = null;
        boolean z2 = false;
        try {
            long OooOo0o = OooOo0o();
            if (OooOo0o > -1) {
                dxDJysLV5r = Oooo0(OooOo0o);
                z = false;
            } else {
                z = this.isLenient;
                dxDJysLV5r = null;
            }
        } catch (IOException e) {
            if (this.isLenient) {
                dxDJysLV5r = null;
                z = true;
            } else {
                throw e;
            }
        }
        if (dxDJysLV5r != null && dxDJysLV5r.o0Oo0oo(C9559OooO00o.o00O0o00) == null) {
            z = this.isLenient;
        }
        if (z) {
            OooOOOO();
            if (this.bfSearchCOSObjectKeyOffsets != null) {
                C7370OooO0o oooO0o = this.SJowARcXwM;
                oooO0o.R7N8DF4OVS();
                oooO0o.BsUTWEAMAI(0, XrefTrailerResolver$XRefType.TABLE);
                for (Map.Entry next : this.bfSearchCOSObjectKeyOffsets.entrySet()) {
                    oooO0o.OyIbF7L6XB((C9564OooO0o0) next.getKey(), ((Long) next.getValue()).longValue());
                }
                oooO0o.cWbN6pumKk(0);
                C9556DxDJysLV5r Wja3o2vx62 = oooO0o.Wja3o2vx62();
                C9555BsUTWEAMAI bsUTWEAMAI = this.Wja3o2vx62;
                if (bsUTWEAMAI != null) {
                    bsUTWEAMAI.o0000O0O(Wja3o2vx62);
                    C8280BsUTWEAMAI bsUTWEAMAI2 = this.DxDJysLV5r;
                    long position = bsUTWEAMAI2.getPosition();
                    bsUTWEAMAI2.seek(MINIMUM_SEARCH_OFFSET);
                    while (true) {
                        if (!bsUTWEAMAI2.R7N8DF4OVS()) {
                            char[] cArr = TRAILER_MARKER;
                            if (OooOoO(cArr)) {
                                bsUTWEAMAI2.seek(bsUTWEAMAI2.getPosition() + ((long) cArr.length));
                                try {
                                    OooOO0O();
                                    C9556DxDJysLV5r SJowARcXwM2 = SJowARcXwM();
                                    C9559OooO00o oooO00o = C9559OooO00o.o00O0o00;
                                    C9574Wja3o2vx62 o0Oo0oo = SJowARcXwM2.o0Oo0oo(oooO00o);
                                    C9562OooO0Oo oooO0Oo = o0Oo0oo instanceof C9562OooO0Oo ? (C9562OooO0Oo) o0Oo0oo : null;
                                    boolean z3 = (oooO0Oo == null || (Oooo0oO2 = Oooo0oO(oooO0Oo)) == null || !C9559OooO00o.o000OoO.equals(Oooo0oO2.Oooo0o0(C9559OooO00o.o00OO0))) ? false : true;
                                    C9559OooO00o oooO00o2 = C9559OooO00o.o000oo0O;
                                    C9574Wja3o2vx62 o0Oo0oo2 = SJowARcXwM2.o0Oo0oo(oooO00o2);
                                    C9562OooO0Oo oooO0Oo2 = o0Oo0oo2 instanceof C9562OooO0Oo ? (C9562OooO0Oo) o0Oo0oo2 : null;
                                    boolean z4 = (oooO0Oo2 == null || (Oooo0oO = Oooo0oO(oooO0Oo2)) == null || !OooOo(Oooo0oO)) ? false : true;
                                    if (z3 && z4) {
                                        Wja3o2vx62.o000OO(oooO00o, oooO0Oo);
                                        Wja3o2vx62.o000OO(oooO00o2, oooO0Oo2);
                                        C9559OooO00o oooO00o3 = C9559OooO00o.o000OooO;
                                        if (SJowARcXwM2.o0000OO0.containsKey(oooO00o3)) {
                                            C9574Wja3o2vx62 o0Oo0oo3 = SJowARcXwM2.o0Oo0oo(oooO00o3);
                                            C9562OooO0Oo oooO0Oo3 = o0Oo0oo3 instanceof C9562OooO0Oo ? (C9562OooO0Oo) o0Oo0oo3 : null;
                                            if (!(oooO0Oo3 == null || Oooo0oO(oooO0Oo3) == null)) {
                                                Wja3o2vx62.o000OO(oooO00o3, oooO0Oo3);
                                            }
                                        }
                                        C9559OooO00o oooO00o4 = C9559OooO00o.o000o0o;
                                        if (SJowARcXwM2.o0000OO0.containsKey(oooO00o4)) {
                                            C9574Wja3o2vx62 o0Oo0oo4 = SJowARcXwM2.o0Oo0oo(oooO00o4);
                                            if (o0Oo0oo4 instanceof C9557HISPj7KHQ7) {
                                                Wja3o2vx62.o000OO(oooO00o4, o0Oo0oo4);
                                            }
                                        }
                                    }
                                } catch (IOException unused) {
                                    continue;
                                }
                            }
                            bsUTWEAMAI2.read();
                        } else {
                            bsUTWEAMAI2.seek(position);
                            if (!OoooO00(Wja3o2vx62)) {
                                OooOOO();
                                OoooO00(Wja3o2vx62);
                                z2 = true;
                            }
                        }
                    }
                    Oooo0OO();
                    if (!z2) {
                        OooOOO();
                    }
                    dxDJysLV5r2 = Wja3o2vx62;
                } else {
                    throw new IOException("You must parse the document first before calling getDocument()");
                }
            }
            this.trailerWasRebuild = true;
            return dxDJysLV5r2;
        }
        Oooo0OO();
        Map<C9564OooO0o0, Long> map = this.bfSearchCOSObjectKeyOffsets;
        if (map == null || map.isEmpty()) {
            return dxDJysLV5r;
        }
        OooOOO();
        return dxDJysLV5r;
    }

    /* JADX WARNING: Removed duplicated region for block: B:182:0x0433 A[Catch:{ IOException -> 0x0413 }] */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x046c A[Catch:{ IOException -> 0x046a }] */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x047f A[Catch:{ IOException -> 0x046a }] */
    /* JADX WARNING: Removed duplicated region for block: B:195:0x0480 A[Catch:{ IOException -> 0x046a }] */
    /* JADX WARNING: Removed duplicated region for block: B:208:0x04d7  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x04a7 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r Oooo0(long r29) {
        /*
            r28 = this;
            r1 = r28
            oOOO0O0O.oO0oOOOo.BsUTWEAMAI r2 = r1.DxDJysLV5r
            r3 = r29
            r2.seek(r3)
            char[] r0 = STARTXREF
            boolean r0 = r1.OooOoO(r0)
            r3 = -1
            if (r0 == 0) goto L_0x001e
            r28.OooO()
            r28.OooOO0O()
            long r5 = r28.OooO0oO()
            goto L_0x001f
        L_0x001e:
            r5 = r3
        L_0x001f:
            r7 = 0
            long r5 = java.lang.Math.max(r7, r5)
            long r9 = r1.OooOOo(r5)
            int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r0 <= 0) goto L_0x002e
            r5 = r9
        L_0x002e:
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r0 = r1.Wja3o2vx62
            r0.o0000O0(r5)
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            r10 = r5
        L_0x0039:
            int r0 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            oOOO0O0O.oO00OoOo.OooO0o r12 = r1.SJowARcXwM
            r3 = 0
            java.lang.String r4 = "PdfBox-Android"
            if (r0 <= 0) goto L_0x02f3
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            r9.add(r0)
            r2.seek(r10)
            r28.OooOO0O()
            long r17 = r2.getPosition()
            java.lang.Long r0 = java.lang.Long.valueOf(r17)
            r9.add(r0)
            int r0 = r2.peek()
            r14 = 120(0x78, float:1.68E-43)
            if (r0 != r14) goto L_0x02ae
            int r0 = r2.peek()
            java.lang.String r15 = "Expected trailer object at offset "
            if (r0 != r14) goto L_0x0298
            java.lang.String r0 = r28.OooO()
            java.lang.String r0 = r0.trim()
            java.lang.String r14 = "xref"
            boolean r0 = r0.equals(r14)
            if (r0 == 0) goto L_0x0298
            java.lang.String r0 = r28.OooO()
            java.nio.charset.Charset r14 = oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7.DxDJysLV5r
            byte[] r14 = r0.getBytes(r14)
            int r14 = r14.length
            r2.o00Ooo(r14)
            com.tom_roush.pdfbox.pdfparser.XrefTrailerResolver$XRefType r14 = com.tom_roush.pdfbox.pdfparser.XrefTrailerResolver$XRefType.TABLE
            r12.BsUTWEAMAI(r10, r14)
            java.lang.String r14 = "trailer"
            boolean r0 = r0.startsWith(r14)
            if (r0 != 0) goto L_0x0292
        L_0x0095:
            java.lang.String r0 = r28.OooO0o()
            java.lang.String r7 = "\\s"
            java.lang.String[] r8 = r0.split(r7)
            int r13 = r8.length
            r21 = r5
            r5 = 2
            if (r13 != r5) goto L_0x0287
            r6 = r8[r3]     // Catch:{ NumberFormatException -> 0x027c }
            long r23 = java.lang.Long.parseLong(r6)     // Catch:{ NumberFormatException -> 0x027c }
            r6 = 1
            r8 = r8[r6]     // Catch:{ NumberFormatException -> 0x0271 }
            int r0 = java.lang.Integer.parseInt(r8)     // Catch:{ NumberFormatException -> 0x0271 }
            r28.OooOO0O()
            r13 = r3
            r5 = r23
        L_0x00b8:
            r8 = 116(0x74, float:1.63E-43)
            if (r13 >= r0) goto L_0x00cd
            boolean r24 = r2.R7N8DF4OVS()
            if (r24 != 0) goto L_0x00cd
            int r3 = r2.peek()
            char r3 = (char) r3
            boolean r3 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.BsUTWEAMAI(r3)
            if (r3 == 0) goto L_0x00d1
        L_0x00cd:
            r27 = r4
            goto L_0x0153
        L_0x00d1:
            int r3 = r2.peek()
            if (r3 != r8) goto L_0x00d8
            goto L_0x00cd
        L_0x00d8:
            java.lang.String r3 = r28.OooO0o()
            java.lang.String[] r8 = r3.split(r7)
            r25 = r0
            int r0 = r8.length
            r26 = r7
            r7 = 3
            if (r0 >= r7) goto L_0x00f2
            java.lang.String r0 = "invalid xref line: "
            java.lang.String r0 = r0.concat(r3)
            android.util.Log.w(r4, r0)
            goto L_0x00cd
        L_0x00f2:
            int r0 = r8.length
            r3 = 1
            int r0 = r0 - r3
            r0 = r8[r0]
            java.lang.String r7 = "n"
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L_0x012a
            r0 = 0
            r7 = r8[r0]     // Catch:{ NumberFormatException -> 0x011e }
            r27 = r4
            long r3 = java.lang.Long.parseLong(r7)     // Catch:{ NumberFormatException -> 0x011e }
            r19 = 0
            int r0 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            if (r0 <= 0) goto L_0x0120
            r0 = 1
            r7 = r8[r0]     // Catch:{ NumberFormatException -> 0x011e }
            int r0 = java.lang.Integer.parseInt(r7)     // Catch:{ NumberFormatException -> 0x011e }
            oOOO0O0O.oOOoOOO0.OooO0o0 r7 = new oOOO0O0O.oOOoOOO0.OooO0o0     // Catch:{ NumberFormatException -> 0x011e }
            r7.<init>(r5, r0)     // Catch:{ NumberFormatException -> 0x011e }
            r12.OyIbF7L6XB(r7, r3)     // Catch:{ NumberFormatException -> 0x011e }
            goto L_0x0120
        L_0x011e:
            r0 = move-exception
            goto L_0x0124
        L_0x0120:
            r0 = 2
        L_0x0121:
            r3 = 1
            goto L_0x0138
        L_0x0124:
            java.io.IOException r2 = new java.io.IOException
            r2.<init>(r0)
            throw r2
        L_0x012a:
            r27 = r4
            r0 = 2
            r3 = r8[r0]
            java.lang.String r4 = "f"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0147
            goto L_0x0121
        L_0x0138:
            long r5 = r5 + r3
            r28.OooOO0O()
            int r13 = r13 + 1
            r0 = r25
            r7 = r26
            r4 = r27
            r3 = 0
            goto L_0x00b8
        L_0x0147:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "Corrupt XRefTable Entry - ObjID:"
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.BsUTWEAMAI(r5, r2)
            r0.<init>(r2)
            throw r0
        L_0x0153:
            r28.OooOO0O()
            boolean r0 = r28.eyd3OXAZgV()
            if (r0 != 0) goto L_0x0268
            long r3 = r2.getPosition()
            r1.trailerOffset = r3
            boolean r0 = r1.isLenient
            if (r0 == 0) goto L_0x01a3
            int r0 = r2.peek()
        L_0x016a:
            r3 = 116(0x74, float:1.63E-43)
            if (r0 == r3) goto L_0x01a3
            boolean r0 = oOOO0O0O.oO00OoOo.C7365HISPj7KHQ7.DxDJysLV5r(r0)
            if (r0 == 0) goto L_0x01a3
            long r3 = r2.getPosition()
            long r5 = r1.trailerOffset
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0197
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r15)
            long r3 = r1.trailerOffset
            r0.append(r3)
            java.lang.String r3 = ", keep trying"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r3 = r27
            android.util.Log.w(r3, r0)
            goto L_0x0199
        L_0x0197:
            r3 = r27
        L_0x0199:
            r28.OooO0o()
            int r0 = r2.peek()
            r27 = r3
            goto L_0x016a
        L_0x01a3:
            r3 = r27
            int r0 = r2.peek()
            r4 = 116(0x74, float:1.63E-43)
            if (r0 != r4) goto L_0x0298
            long r4 = r2.getPosition()
            java.lang.String r0 = r28.OooO0o()
            java.lang.String r6 = r0.trim()
            boolean r6 = r6.equals(r14)
            if (r6 != 0) goto L_0x01cb
            boolean r0 = r0.startsWith(r14)
            if (r0 == 0) goto L_0x0298
            r0 = 7
            long r6 = (long) r0
            long r4 = r4 + r6
            r2.seek(r4)
        L_0x01cb:
            r28.OooOO0O()
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r0 = r28.SJowARcXwM()
            r12.SJowARcXwM(r0)
            r28.OooOO0O()
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r4 = r12.HISPj7KHQ7()
            oOOO0O0O.oOOoOOO0.OooO00o r0 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00OOO00
            java.util.Map r5 = r4.o0000OO0
            boolean r5 = r5.containsKey(r0)
            if (r5 == 0) goto L_0x025f
            r5 = -1
            r6 = 0
            int r5 = r4.o0OOO0o(r0, r6, r5)
            long r6 = (long) r5
            long r12 = r1.OooOOo(r6)
            r14 = -1
            int r8 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r8 <= 0) goto L_0x0218
            int r6 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r6 == 0) goto L_0x0218
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "/XRefStm offset "
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = " is incorrect, corrected to "
            r6.append(r5)
            r6.append(r12)
            java.lang.String r5 = r6.toString()
            android.util.Log.w(r3, r5)
            int r5 = (int) r12
            r4.o0000O0(r0, r5)
        L_0x0218:
            if (r5 <= 0) goto L_0x023f
            long r6 = (long) r5
            r2.seek(r6)
            r28.OooOO0O()
            r7 = 0
            r1.Oooo0O0(r10, r7)     // Catch:{ IOException -> 0x0226 }
            goto L_0x025f
        L_0x0226:
            r0 = move-exception
            r6 = r0
            boolean r0 = r1.isLenient
            if (r0 == 0) goto L_0x023e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "Failed to parse /XRefStm at offset "
            r0.<init>(r7)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r3, r0, r6)
            goto L_0x025f
        L_0x023e:
            throw r6
        L_0x023f:
            boolean r0 = r1.isLenient
            java.lang.String r6 = "Skipped XRef stream due to a corrupt offset:"
            if (r0 == 0) goto L_0x0255
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r3, r0)
            goto L_0x025f
        L_0x0255:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r5, r6)
            r0.<init>(r2)
            throw r0
        L_0x025f:
            oOOO0O0O.oOOoOOO0.OooO00o r0 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00O0OOO
            long r5 = r4.o0O0O00(r0)
        L_0x0265:
            r7 = 0
            goto L_0x02ba
        L_0x0268:
            r5 = r21
            r4 = r27
            r3 = 0
            r7 = 0
            goto L_0x0095
        L_0x0271:
            r3 = r4
            java.lang.String r4 = "XRefTable: invalid number of objects: "
            java.lang.String r0 = r4.concat(r0)
            android.util.Log.w(r3, r0)
            goto L_0x0298
        L_0x027c:
            r3 = r4
            java.lang.String r4 = "XRefTable: invalid ID for the first object: "
            java.lang.String r0 = r4.concat(r0)
            android.util.Log.w(r3, r0)
            goto L_0x0298
        L_0x0287:
            r3 = r4
            java.lang.String r4 = "Unexpected XRefTable Entry: "
            java.lang.String r0 = r4.concat(r0)
            android.util.Log.w(r3, r0)
            goto L_0x0298
        L_0x0292:
            r3 = r4
            java.lang.String r0 = "skipping empty xref table"
            android.util.Log.w(r3, r0)
        L_0x0298:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r15)
            long r4 = r2.getPosition()
            r3.append(r4)
            java.lang.String r2 = r3.toString()
            r0.<init>(r2)
            throw r0
        L_0x02ae:
            r21 = r5
            r0 = 1
            long r5 = r1.Oooo0O0(r10, r0)
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r4 = r12.HISPj7KHQ7()
            goto L_0x0265
        L_0x02ba:
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 <= 0) goto L_0x02d3
            long r7 = r1.OooOOo(r5)
            r10 = -1
            int r0 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r0 <= 0) goto L_0x02d5
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x02d5
            oOOO0O0O.oOOoOOO0.OooO00o r0 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00O0OOO
            r4.o0000O(r0, r7)
            r5 = r7
            goto L_0x02d5
        L_0x02d3:
            r10 = -1
        L_0x02d5:
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            boolean r0 = r9.contains(r0)
            if (r0 != 0) goto L_0x02e7
            r3 = r10
            r7 = 0
            r10 = r5
            r5 = r21
            goto L_0x0039
        L_0x02e7:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r2 = "/Prev loop at offset "
            java.lang.String r2 = oOOO0O0O.o000ooo0.OooOOO0.BsUTWEAMAI(r5, r2)
            r0.<init>(r2)
            throw r0
        L_0x02f3:
            r7 = r3
            r3 = r4
            r9 = r5
            r0 = 1
            r6 = 0
            r12.cWbN6pumKk(r9)
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r4 = r12.Wja3o2vx62()
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r5 = r1.Wja3o2vx62
            r5.o0000O0O(r4)
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r5 = r1.Wja3o2vx62
            com.tom_roush.pdfbox.pdfparser.XrefTrailerResolver$XRefType r8 = com.tom_roush.pdfbox.pdfparser.XrefTrailerResolver$XRefType.STREAM
            com.tom_roush.pdfbox.pdfparser.XrefTrailerResolver$XRefType r9 = r12.DxDJysLV5r()
            if (r8 != r9) goto L_0x0310
            r13 = r0
            goto L_0x0311
        L_0x0310:
            r13 = r7
        L_0x0311:
            r5.o0000oO(r13)
            boolean r0 = r1.isLenient
            if (r0 != 0) goto L_0x031a
            goto L_0x0565
        L_0x031a:
            java.util.Map r5 = r12.eyd3OXAZgV()
            if (r5 != 0) goto L_0x0322
            goto L_0x0565
        L_0x0322:
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.util.HashSet r8 = new java.util.HashSet
            r8.<init>()
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r9 = r0.iterator()
        L_0x0334:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x04f4
            java.lang.Object r0 = r9.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r10 = r0.getKey()
            oOOO0O0O.oOOoOOO0.OooO0o0 r10 = (oOOO0O0O.oOOoOOO0.C9564OooO0o0) r10
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L_0x04e9
            long r13 = r0.longValue()
            r15 = 0
            int r11 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r11 < 0) goto L_0x04e9
            long r13 = r0.longValue()
            java.lang.String r11 = " - ignoring"
            r15 = 6
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 >= 0) goto L_0x036e
            r0 = r6
            r29 = r7
            r30 = r8
            r15 = r9
            r19 = 0
            goto L_0x04a5
        L_0x036e:
            r2.seek(r13)     // Catch:{ IOException -> 0x0495 }
            r28.OooOO0o()     // Catch:{ IOException -> 0x0495 }
            long r15 = r2.getPosition()     // Catch:{ IOException -> 0x0495 }
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 != 0) goto L_0x0423
            r29 = r7
            r15 = 1
            long r6 = r13 - r15
            r2.seek(r6)     // Catch:{ IOException -> 0x0419 }
            long r6 = r2.getPosition()     // Catch:{ IOException -> 0x0419 }
            int r0 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r0 >= 0) goto L_0x0396
            boolean r0 = r28.eyd3OXAZgV()     // Catch:{ IOException -> 0x0419 }
            if (r0 != 0) goto L_0x03a2
            r2.read()     // Catch:{ IOException -> 0x039a }
        L_0x0396:
            r19 = 0
            goto L_0x0427
        L_0x039a:
            r0 = move-exception
        L_0x039b:
            r30 = r8
            r15 = r9
            r19 = 0
            goto L_0x049a
        L_0x03a2:
            long r6 = r2.getPosition()     // Catch:{ IOException -> 0x0419 }
            r15 = 1
            long r6 = r6 - r15
            r2.seek(r6)     // Catch:{ IOException -> 0x0419 }
        L_0x03ac:
            boolean r0 = r28.eyd3OXAZgV()     // Catch:{ IOException -> 0x0419 }
            if (r0 == 0) goto L_0x03b7
            long r6 = r6 - r15
            r2.seek(r6)     // Catch:{ IOException -> 0x039a }
            goto L_0x03ac
        L_0x03b7:
            long r6 = r28.OooO0oo()     // Catch:{ IOException -> 0x0419 }
            int r0 = r28.OooO0o0()     // Catch:{ IOException -> 0x0419 }
            oOOO0O0O.oOOoOOO0.OooO0o0 r15 = new oOOO0O0O.oOOoOOO0.OooO0o0     // Catch:{ IOException -> 0x0419 }
            r15.<init>(r6, r0)     // Catch:{ IOException -> 0x0419 }
            java.lang.Object r0 = r5.get(r15)     // Catch:{ IOException -> 0x0419 }
            java.lang.Long r0 = (java.lang.Long) r0     // Catch:{ IOException -> 0x0419 }
            if (r0 == 0) goto L_0x041d
            long r6 = r0.longValue()     // Catch:{ IOException -> 0x0419 }
            r19 = 0
            int r6 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r6 <= 0) goto L_0x041f
            long r6 = r0.longValue()     // Catch:{ IOException -> 0x0413 }
            long r6 = r13 - r6
            long r6 = java.lang.Math.abs(r6)     // Catch:{ IOException -> 0x0413 }
            r21 = 10
            int r0 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r0 >= 0) goto L_0x041f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0413 }
            r0.<init>()     // Catch:{ IOException -> 0x0413 }
            java.lang.String r6 = "Found the object "
            r0.append(r6)     // Catch:{ IOException -> 0x0413 }
            r0.append(r15)     // Catch:{ IOException -> 0x0413 }
            java.lang.String r6 = " instead of "
            r0.append(r6)     // Catch:{ IOException -> 0x0413 }
            r0.append(r10)     // Catch:{ IOException -> 0x0413 }
            java.lang.String r6 = " at offset "
            r0.append(r6)     // Catch:{ IOException -> 0x0413 }
            r0.append(r13)     // Catch:{ IOException -> 0x0413 }
            r0.append(r11)     // Catch:{ IOException -> 0x0413 }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0413 }
            android.util.Log.d(r3, r0)     // Catch:{ IOException -> 0x0413 }
            r30 = r8
            r15 = r9
        L_0x0410:
            r0 = 0
            goto L_0x04a5
        L_0x0413:
            r0 = move-exception
        L_0x0414:
            r30 = r8
            r15 = r9
            goto L_0x049a
        L_0x0419:
            r0 = move-exception
            r19 = 0
            goto L_0x0414
        L_0x041d:
            r19 = 0
        L_0x041f:
            r2.seek(r13)     // Catch:{ IOException -> 0x0413 }
            goto L_0x0427
        L_0x0423:
            r29 = r7
            goto L_0x0396
        L_0x0427:
            long r6 = r28.OooO0oo()     // Catch:{ IOException -> 0x0413 }
            long r15 = r10.Wja3o2vx62()     // Catch:{ IOException -> 0x0413 }
            int r0 = (r15 > r6 ? 1 : (r15 == r6 ? 0 : -1))
            if (r0 == 0) goto L_0x046c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0413 }
            r0.<init>()     // Catch:{ IOException -> 0x0413 }
            java.lang.String r15 = "found wrong object number. expected ["
            r0.append(r15)     // Catch:{ IOException -> 0x0413 }
            r30 = r8
            r15 = r9
            long r8 = r10.Wja3o2vx62()     // Catch:{ IOException -> 0x046a }
            r0.append(r8)     // Catch:{ IOException -> 0x046a }
            java.lang.String r8 = "] found ["
            r0.append(r8)     // Catch:{ IOException -> 0x046a }
            r0.append(r6)     // Catch:{ IOException -> 0x046a }
            java.lang.String r8 = "]"
            r0.append(r8)     // Catch:{ IOException -> 0x046a }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x046a }
            android.util.Log.w(r3, r0)     // Catch:{ IOException -> 0x046a }
            boolean r0 = r1.isLenient     // Catch:{ IOException -> 0x046a }
            if (r0 != 0) goto L_0x0460
            goto L_0x0410
        L_0x0460:
            oOOO0O0O.oOOoOOO0.OooO0o0 r0 = new oOOO0O0O.oOOoOOO0.OooO0o0     // Catch:{ IOException -> 0x046a }
            int r8 = r10.HISPj7KHQ7()     // Catch:{ IOException -> 0x046a }
            r0.<init>(r6, r8)     // Catch:{ IOException -> 0x046a }
            goto L_0x0470
        L_0x046a:
            r0 = move-exception
            goto L_0x049a
        L_0x046c:
            r30 = r8
            r15 = r9
            r0 = r10
        L_0x0470:
            int r6 = r28.OooO0o0()     // Catch:{ IOException -> 0x046a }
            char[] r7 = OooO00o     // Catch:{ IOException -> 0x046a }
            r1.OooO0Oo(r7)     // Catch:{ IOException -> 0x046a }
            int r7 = r0.HISPj7KHQ7()     // Catch:{ IOException -> 0x046a }
            if (r6 != r7) goto L_0x0480
            goto L_0x04a5
        L_0x0480:
            boolean r7 = r1.isLenient     // Catch:{ IOException -> 0x046a }
            if (r7 == 0) goto L_0x0410
            int r7 = r0.HISPj7KHQ7()     // Catch:{ IOException -> 0x046a }
            if (r6 <= r7) goto L_0x0410
            oOOO0O0O.oOOoOOO0.OooO0o0 r7 = new oOOO0O0O.oOOoOOO0.OooO0o0     // Catch:{ IOException -> 0x046a }
            long r8 = r0.Wja3o2vx62()     // Catch:{ IOException -> 0x046a }
            r7.<init>(r8, r6)     // Catch:{ IOException -> 0x046a }
            r0 = r7
            goto L_0x04a5
        L_0x0495:
            r0 = move-exception
            r29 = r7
            goto L_0x039b
        L_0x049a:
            java.lang.String r6 = "No valid object at given location "
            java.lang.String r6 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0oO(r6, r11, r13)
            android.util.Log.d(r3, r6, r0)
            goto L_0x0410
        L_0x04a5:
            if (r0 != 0) goto L_0x04d7
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Stop checking xref offsets as at least one ("
            r0.<init>(r2)
            r0.append(r10)
            java.lang.String r2 = ") couldn't be dereferenced"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            r28.OooOOOO()
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r0 = r1.bfSearchCOSObjectKeyOffsets
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0565
            java.lang.String r0 = "Replaced read xref table with the results of a brute force search"
            android.util.Log.d(r3, r0)
            r5.clear()
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r0 = r1.bfSearchCOSObjectKeyOffsets
            r5.putAll(r0)
            goto L_0x0565
        L_0x04d7:
            if (r0 == r10) goto L_0x04e1
            r6 = r29
            r6.put(r10, r0)
            r7 = r30
            goto L_0x04ee
        L_0x04e1:
            r6 = r29
            r7 = r30
            r7.add(r10)
            goto L_0x04ee
        L_0x04e9:
            r6 = r7
            r7 = r8
            r15 = r9
            r19 = 0
        L_0x04ee:
            r8 = r7
            r9 = r15
            r7 = r6
            r6 = 0
            goto L_0x0334
        L_0x04f4:
            r6 = r7
            r7 = r8
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r2 = r6.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0503:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0529
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r8 = r3.getValue()
            boolean r8 = r7.contains(r8)
            if (r8 != 0) goto L_0x0503
            java.lang.Object r8 = r3.getValue()
            java.lang.Object r3 = r3.getKey()
            java.lang.Object r3 = r5.get(r3)
            r0.put(r8, r3)
            goto L_0x0503
        L_0x0529:
            java.util.Set r2 = r6.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x0531:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0545
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getKey()
            r5.remove(r3)
            goto L_0x0531
        L_0x0545:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x054d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0565
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            r5.put(r3, r2)
            goto L_0x054d
        L_0x0565:
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r0 = r1.Wja3o2vx62
            java.util.Map r2 = r12.eyd3OXAZgV()
            r0.OooOOOo(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7375Wja3o2vx62.Oooo0(long):oOOO0O0O.oOOoOOO0.DxDJysLV5r");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v15, resolved type: oOOO0O0O.oOOoOOO0.OooO0oo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v24, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: java.lang.Long} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62 Oooo000(long r21, int r23, boolean r24) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r3 = r23
            oOOO0O0O.oOOoOOO0.OooO0o0 r4 = new oOOO0O0O.oOOoOOO0.OooO0o0
            r4.<init>(r1, r3)
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r5 = r0.Wja3o2vx62
            oOOO0O0O.oOOoOOO0.OooO0Oo r5 = r5.OoooO00(r4)
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r6 = r5.Oooo00O()
            if (r6 != 0) goto L_0x0282
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r6 = r0.Wja3o2vx62
            java.util.Map r6 = r6.o0OOO0o()
            java.lang.Object r6 = r6.get(r4)
            java.lang.Long r6 = (java.lang.Long) r6
            java.lang.String r7 = "PdfBox-Android"
            if (r6 != 0) goto L_0x005a
            boolean r8 = r0.isLenient
            if (r8 == 0) goto L_0x005a
            r20.OooOOOO()
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r6 = r0.bfSearchCOSObjectKeyOffsets
            java.lang.Object r6 = r6.get(r4)
            java.lang.Long r6 = (java.lang.Long) r6
            if (r6 == 0) goto L_0x005a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Set missing offset "
            r8.<init>(r9)
            r8.append(r6)
            java.lang.String r9 = " for object "
            r8.append(r9)
            r8.append(r4)
            java.lang.String r8 = r8.toString()
            android.util.Log.d(r7, r8)
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r8 = r0.Wja3o2vx62
            java.util.Map r8 = r8.o0OOO0o()
            r8.put(r4, r6)
        L_0x005a:
            java.lang.String r8 = ":"
            r9 = 0
            if (r24 == 0) goto L_0x008d
            if (r6 == 0) goto L_0x006b
            long r11 = r6.longValue()
            int r11 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r11 <= 0) goto L_0x006b
            goto L_0x008d
        L_0x006b:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Object must be defined and must not be compressed object: "
            r2.<init>(r3)
            long r5 = r4.Wja3o2vx62()
            r2.append(r5)
            r2.append(r8)
            int r3 = r4.HISPj7KHQ7()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x008d:
            boolean r11 = r5.OooOOOo()
            if (r11 != 0) goto L_0x0266
            r5.OooOoOO()
            if (r6 != 0) goto L_0x00e7
            boolean r1 = r0.isLenient
            if (r1 == 0) goto L_0x00e7
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r1 = r0.bfSearchCOSObjectKeyOffsets
            if (r1 != 0) goto L_0x00e7
            r20.OooOOOO()
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r1 = r0.bfSearchCOSObjectKeyOffsets
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x00e7
            java.lang.String r1 = "Add all new read objects from brute force search to the xref table"
            android.util.Log.d(r7, r1)
            oOOO0O0O.oOOoOOO0.BsUTWEAMAI r1 = r0.Wja3o2vx62
            java.util.Map r1 = r1.o0OOO0o()
            java.util.Map<oOOO0O0O.oOOoOOO0.OooO0o0, java.lang.Long> r2 = r0.bfSearchCOSObjectKeyOffsets
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x00c0:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00e0
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r6 = r3.getKey()
            oOOO0O0O.oOOoOOO0.OooO0o0 r6 = (oOOO0O0O.oOOoOOO0.C9564OooO0o0) r6
            boolean r11 = r1.containsKey(r6)
            if (r11 != 0) goto L_0x00c0
            java.lang.Object r3 = r3.getValue()
            r1.put(r6, r3)
            goto L_0x00c0
        L_0x00e0:
            java.lang.Object r1 = r1.get(r4)
            r6 = r1
            java.lang.Long r6 = (java.lang.Long) r6
        L_0x00e7:
            if (r6 != 0) goto L_0x00f0
            oOOO0O0O.oOOoOOO0.OooO0O0 r1 = oOOO0O0O.oOOoOOO0.C9560OooO0O0.o0000OO
            r5.o000oOoO(r1)
            goto L_0x0262
        L_0x00f0:
            long r1 = r6.longValue()
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 <= 0) goto L_0x0259
            long r1 = r6.longValue()
            oOOO0O0O.oO0oOOOo.BsUTWEAMAI r3 = r0.DxDJysLV5r
            r3.seek(r1)
            long r1 = r20.OooO0oo()
            int r9 = r20.OooO0o0()
            char[] r10 = OooO00o
            r0.OooO0Oo(r10)
            long r10 = r4.Wja3o2vx62()
            int r10 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r10 != 0) goto L_0x0221
            int r10 = r4.HISPj7KHQ7()
            if (r9 != r10) goto L_0x0221
            r20.OooOO0O()
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r10 = r20.OooO0O0()
            java.lang.String r15 = r20.OooO()
            java.lang.String r11 = "stream"
            boolean r11 = r15.equals(r11)
            java.lang.String r13 = "endobj"
            if (r11 == 0) goto L_0x019d
            java.nio.charset.Charset r11 = oOOO0O0O.oO00o0Oo.C7421HISPj7KHQ7.DxDJysLV5r
            byte[] r11 = r15.getBytes(r11)
            int r11 = r11.length
            r3.o00Ooo(r11)
            boolean r3 = r10 instanceof oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r
            if (r3 == 0) goto L_0x0184
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r10 = (oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r) r10
            oOOO0O0O.oOOoOOO0.OooO0oo r10 = r0.OooOoo0(r10)
            oOOO0O0O.oO0OoOo0.OyIbF7L6XB r14 = r0.cWbN6pumKk
            if (r14 == 0) goto L_0x0158
            long r16 = r4.Wja3o2vx62()
            int r3 = r4.HISPj7KHQ7()
            long r3 = (long) r3
            r15 = r10
            r18 = r3
            r14.eyd3OXAZgV(r15, r16, r18)
        L_0x0158:
            r20.OooOO0O()
            java.lang.String r15 = r20.OooO0o()
            boolean r3 = r15.startsWith(r13)
            if (r3 != 0) goto L_0x0181
            java.lang.String r3 = "endstream"
            boolean r3 = r15.startsWith(r3)
            if (r3 == 0) goto L_0x0181
            r3 = 9
            java.lang.String r3 = r15.substring(r3)
            java.lang.String r15 = r3.trim()
            int r3 = r15.length()
            if (r3 != 0) goto L_0x0181
            java.lang.String r15 = r20.OooO0o()
        L_0x0181:
            r3 = r10
            r10 = r13
            goto L_0x01c0
        L_0x0184:
            java.io.IOException r1 = new java.io.IOException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Stream not preceded by dictionary (offset: "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r3 = ")."
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x019d:
            oOOO0O0O.oO0OoOo0.OyIbF7L6XB r11 = r0.cWbN6pumKk
            if (r11 == 0) goto L_0x01b7
            long r16 = r4.Wja3o2vx62()
            int r3 = r4.HISPj7KHQ7()
            long r3 = (long) r3
            r12 = r10
            r21 = r10
            r10 = r13
            r13 = r16
            r17 = r15
            r15 = r3
            r11.HISPj7KHQ7(r12, r13, r15)
            goto L_0x01bc
        L_0x01b7:
            r21 = r10
            r10 = r13
            r17 = r15
        L_0x01bc:
            r3 = r21
            r15 = r17
        L_0x01c0:
            r5.o000oOoO(r3)
            boolean r3 = r15.startsWith(r10)
            if (r3 != 0) goto L_0x0262
            boolean r3 = r0.isLenient
            java.lang.String r4 = "'"
            java.lang.String r10 = " does not end with 'endobj' but with '"
            java.lang.String r11 = ") at offset "
            java.lang.String r12 = "Object ("
            if (r3 == 0) goto L_0x01fa
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r12)
            r3.append(r1)
            r3.append(r8)
            r3.append(r9)
            r3.append(r11)
            r3.append(r6)
            r3.append(r10)
            r3.append(r15)
            r3.append(r4)
            java.lang.String r1 = r3.toString()
            android.util.Log.w(r7, r1)
            goto L_0x0262
        L_0x01fa:
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r12)
            r5.append(r1)
            r5.append(r8)
            r5.append(r9)
            r5.append(r11)
            r5.append(r6)
            r5.append(r10)
            r5.append(r15)
            r5.append(r4)
            java.lang.String r1 = r5.toString()
            r3.<init>(r1)
            throw r3
        L_0x0221:
            java.io.IOException r3 = new java.io.IOException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "XREF for "
            r5.<init>(r7)
            long r10 = r4.Wja3o2vx62()
            r5.append(r10)
            r5.append(r8)
            int r4 = r4.HISPj7KHQ7()
            r5.append(r4)
            java.lang.String r4 = " points to wrong object: "
            r5.append(r4)
            r5.append(r1)
            r5.append(r8)
            r5.append(r9)
            java.lang.String r1 = " at offset "
            r5.append(r1)
            r5.append(r6)
            java.lang.String r1 = r5.toString()
            r3.<init>(r1)
            throw r3
        L_0x0259:
            long r1 = r6.longValue()
            long r1 = -r1
            int r1 = (int) r1
            r0.Oooo00o(r1)
        L_0x0262:
            r5.OooOo0o()
            goto L_0x0282
        L_0x0266:
            java.io.IOException r4 = new java.io.IOException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Possible recursion detected when dereferencing object "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r1 = " "
            r5.append(r1)
            r5.append(r3)
            java.lang.String r1 = r5.toString()
            r4.<init>(r1)
            throw r4
        L_0x0282:
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r1 = r5.Oooo00O()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00OoOo.C7375Wja3o2vx62.Oooo000(long, int, boolean):oOOO0O0O.oOOoOOO0.Wja3o2vx62");
    }

    public final C9574Wja3o2vx62 Oooo00O(C9562OooO0Oo oooO0Oo, boolean z) {
        return Oooo000(oooO0Oo.Oooo0o0(), oooO0Oo.Oooo000(), z);
    }

    public final void Oooo00o(int i) {
        C9574Wja3o2vx62 Oooo000 = Oooo000((long) i, 0, true);
        if (Oooo000 instanceof C9566OooO0oo) {
            try {
                C7363BsUTWEAMAI bsUTWEAMAI = new C7363BsUTWEAMAI((C9566OooO0oo) Oooo000, this.Wja3o2vx62);
                try {
                    bsUTWEAMAI.OooOOO();
                    for (C9562OooO0Oo oooO0Oo : bsUTWEAMAI.OooOOO0()) {
                        C9564OooO0o0 oooO0o0 = new C9564OooO0o0(oooO0Oo);
                        Long l = (Long) this.SJowARcXwM.eyd3OXAZgV().get(oooO0o0);
                        if (l != null && l.longValue() == ((long) (-i))) {
                            this.Wja3o2vx62.OoooO00(oooO0o0).o000oOoO(oooO0Oo.Oooo00O());
                        }
                    }
                } catch (IOException e) {
                    if (this.isLenient) {
                        Log.d("PdfBox-Android", "Stop reading object stream " + i + " due to an exception", e);
                        return;
                    }
                    throw e;
                }
            } catch (IOException e2) {
                if (this.isLenient) {
                    Log.e("PdfBox-Android", "object stream " + i + " could not be parsed due to an exception", e2);
                    return;
                }
                throw e2;
            }
        }
    }

    public final long Oooo0O0(long j, boolean z) {
        long OooO0oo = OooO0oo();
        this.Wja3o2vx62.o00000o0(Math.max(this.Wja3o2vx62.Oooo0o0(), OooO0oo));
        OooO0o0();
        OooO0Oo(OooO00o);
        C9556DxDJysLV5r SJowARcXwM2 = SJowARcXwM();
        C9566OooO0oo OooOoo0 = OooOoo0(SJowARcXwM2);
        C7370OooO0o oooO0o = this.SJowARcXwM;
        if (z) {
            oooO0o.BsUTWEAMAI(j, XrefTrailerResolver$XRefType.STREAM);
            oooO0o.SJowARcXwM(OooOoo0);
        }
        new C7367OooO0O0(OooOoo0, this.Wja3o2vx62, oooO0o).OooOOO();
        OooOoo0.close();
        return SJowARcXwM2.o0O0O00(C9559OooO00o.o00O0OOO);
    }

    public final void Oooo0OO() {
        C9574Wja3o2vx62 o0Oo0oo;
        SJowARcXwM sJowARcXwM;
        if (this.encryption == null && (o0Oo0oo = this.Wja3o2vx62.OoooOoO().o0Oo0oo(C9559OooO00o.o000OooO)) != null && !(o0Oo0oo instanceof C9560OooO0O0)) {
            if (o0Oo0oo instanceof C9562OooO0Oo) {
                OooOooO((C9562OooO0Oo) o0Oo0oo);
            }
            try {
                this.encryption = new C7978eyd3OXAZgV(this.Wja3o2vx62.Oooo00O());
                if (this.keyStoreInputStream != null) {
                    KeyStore instance = KeyStore.getInstance("PKCS12");
                    instance.load(this.keyStoreInputStream, this.password.toCharArray());
                    sJowARcXwM = new C7966BsUTWEAMAI(instance, this.keyAlias, this.password);
                } else {
                    sJowARcXwM = new C7970OooO0O0(this.password);
                }
                C7973OyIbF7L6XB OooO00o2 = this.encryption.OooO00o();
                this.cWbN6pumKk = OooO00o2;
                OooO00o2.OooO00o(this.encryption, this.Wja3o2vx62.Oooo000(), sJowARcXwM);
                this.accessPermission = this.cWbN6pumKk.cWbN6pumKk();
                InputStream inputStream = this.keyStoreInputStream;
                if (inputStream != null) {
                    C4651Wja3o2vx62.OooOOO0(inputStream);
                }
            } catch (IOException e) {
                throw e;
            } catch (Exception e2) {
                throw new IOException("Error (" + e2.getClass().getSimpleName() + ") while creating security handler for decryption", e2);
            } catch (Throwable th) {
                InputStream inputStream2 = this.keyStoreInputStream;
                if (inputStream2 != null) {
                    C4651Wja3o2vx62.OooOOO0(inputStream2);
                }
                throw th;
            }
        }
    }

    public final void Oooo0o(C9565OooO0oO oooO0oO, C9561OooO0OO oooO0OO) {
        long Oooo000 = oooO0OO.Oooo000();
        while (Oooo000 > 0) {
            int i = Oooo000 > 8192 ? 8192 : (int) Oooo000;
            byte[] bArr = this.streamCopyBuf;
            C8280BsUTWEAMAI bsUTWEAMAI = this.DxDJysLV5r;
            int read = bsUTWEAMAI.read(bArr, 0, i);
            if (read > 0) {
                oooO0oO.write(this.streamCopyBuf, 0, read);
                Oooo000 -= (long) read;
            } else {
                throw new IOException("read error at offset " + bsUTWEAMAI.getPosition() + ": expected " + i + " bytes, but read() returns " + read);
            }
        }
    }

    public final void Oooo0o0(C7377eyd3OXAZgV eyd3oxazgv) {
        byte b2;
        byte[] bArr = ENDSTREAM;
        int i = 0;
        while (true) {
            C8280BsUTWEAMAI bsUTWEAMAI = this.DxDJysLV5r;
            int read = bsUTWEAMAI.read(this.strmBuf, i, 2048 - i);
            if (read <= 0) {
                break;
            }
            int i2 = read + i;
            int i3 = i2 - 5;
            int i4 = i;
            while (true) {
                if (i >= i2) {
                    break;
                }
                int i5 = i + 5;
                if (i4 != 0 || i5 >= i3 || ((b2 = this.strmBuf[i5]) <= 116 && b2 >= 97)) {
                    byte b3 = this.strmBuf[i];
                    if (b3 == bArr[i4]) {
                        i4++;
                        if (i4 == bArr.length) {
                            i++;
                            break;
                        }
                    } else {
                        if (i4 == 3) {
                            bArr = ENDOBJ;
                            if (b3 == bArr[i4]) {
                                i4++;
                            }
                        }
                        i4 = b3 == 101 ? 1 : (b3 == 110 && i4 == 7) ? 2 : 0;
                        bArr = ENDSTREAM;
                    }
                } else {
                    i = i5;
                }
                i++;
            }
            int max = Math.max(0, i - i4);
            if (max > 0) {
                eyd3oxazgv.write(this.strmBuf, 0, max);
            }
            if (i4 == bArr.length) {
                bsUTWEAMAI.o00Ooo(i2 - max);
                break;
            } else {
                System.arraycopy(bArr, 0, this.strmBuf, 0, i4);
                i = i4;
            }
        }
        eyd3oxazgv.flush();
    }

    public final C9556DxDJysLV5r Oooo0oO(C9562OooO0Oo oooO0Oo) {
        C9564OooO0o0 oooO0o0 = new C9564OooO0o0(oooO0Oo);
        Long l = this.bfSearchCOSObjectKeyOffsets.get(oooO0o0);
        if (l == null) {
            return null;
        }
        C8280BsUTWEAMAI bsUTWEAMAI = this.DxDJysLV5r;
        long position = bsUTWEAMAI.getPosition();
        C9556DxDJysLV5r Oooo0oo = Oooo0oo(oooO0o0, l.longValue());
        bsUTWEAMAI.seek(position);
        return Oooo0oo;
    }

    public final C9556DxDJysLV5r Oooo0oo(C9564OooO0o0 oooO0o0, long j) {
        if (j < 0) {
            C9562OooO0Oo OoooO00 = this.Wja3o2vx62.OoooO00(oooO0o0);
            if (OoooO00.Oooo00O() == null) {
                Oooo00o((int) (-j));
            }
            C9574Wja3o2vx62 Oooo00O = OoooO00.Oooo00O();
            if (Oooo00O instanceof C9556DxDJysLV5r) {
                return (C9556DxDJysLV5r) Oooo00O;
            }
            return null;
        }
        C8280BsUTWEAMAI bsUTWEAMAI = this.DxDJysLV5r;
        bsUTWEAMAI.seek(j);
        OooO0oo();
        OooO0o0();
        OooO0Oo(OooO00o);
        if (bsUTWEAMAI.peek() != 60) {
            return null;
        }
        try {
            return SJowARcXwM();
        } catch (IOException unused) {
            Log.d("PdfBox-Android", "Skipped object " + oooO0o0 + ", either it's corrupt or not a dictionary");
            return null;
        }
    }

    public final boolean OoooO00(C9556DxDJysLV5r dxDJysLV5r) {
        C9562OooO0Oo OoooO00;
        C9562OooO0Oo oooO0Oo = null;
        C9562OooO0Oo oooO0Oo2 = null;
        Long l = null;
        Long l2 = null;
        for (Map.Entry next : this.bfSearchCOSObjectKeyOffsets.entrySet()) {
            C9556DxDJysLV5r Oooo0oo = Oooo0oo((C9564OooO0o0) next.getKey(), ((Long) next.getValue()).longValue());
            if (Oooo0oo != null) {
                if (C9559OooO00o.o000OoO.equals(Oooo0oo.Oooo0o0(C9559OooO00o.o00OO0))) {
                    C9562OooO0Oo OoooO002 = this.Wja3o2vx62.OoooO00((C9564OooO0o0) next.getKey());
                    oooO0Oo = OooOOoo(OoooO002, (Long) next.getValue(), oooO0Oo, l);
                    if (oooO0Oo == OoooO002) {
                        l = (Long) next.getValue();
                    }
                } else if (OooOo(Oooo0oo) && (oooO0Oo2 = OooOOoo(OoooO00, (Long) next.getValue(), oooO0Oo2, l2)) == (OoooO00 = this.Wja3o2vx62.OoooO00((C9564OooO0o0) next.getKey()))) {
                    l2 = (Long) next.getValue();
                }
            }
        }
        if (oooO0Oo != null) {
            dxDJysLV5r.o000OO(C9559OooO00o.o00O0o00, oooO0Oo);
        }
        if (oooO0Oo2 != null) {
            dxDJysLV5r.o000OO(C9559OooO00o.o000oo0O, oooO0Oo2);
        }
        return oooO0Oo != null;
    }

    public final void OoooO0O(int i) {
        if (i > 15) {
            this.readTrailBytes = i;
        }
    }
}
