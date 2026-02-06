package oOOO0O0O.oO00OoOo;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import oOOO0O0O.oO00Ooo0.eyd3OXAZgV;
import oOOO0O0O.oOOoOOO0.C9555BsUTWEAMAI;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9565OooO0oO;
import oOOO0O0O.oOOoOOO0.C9566OooO0oo;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;
import okhttp3.internal.ws.WebSocketProtocol;

/* renamed from: oOOO0O0O.oO00OoOo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C7372OyIbF7L6XB {
    private static final int ENTRY_FREE = 0;
    private static final int ENTRY_NORMAL = 1;
    private static final int ENTRY_OBJSTREAM = 2;
    private final Set<Long> objectNumbers;
    private long size = -1;
    private final C9566OooO0oo stream;
    private final Map<Long, Object> streamData;

    public C7372OyIbF7L6XB(C9555BsUTWEAMAI bsUTWEAMAI) {
        this.stream = bsUTWEAMAI.OooOo0o();
        this.streamData = new TreeMap();
        this.objectNumbers = new TreeSet();
    }

    public static void BsUTWEAMAI(C9565OooO0oO oooO0oO, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((int) (255 & j));
            j >>= 8;
        }
        for (int i3 = 0; i3 < i; i3++) {
            oooO0oO.write(bArr[(i - i3) - 1]);
        }
    }

    public final void DxDJysLV5r(long j) {
        this.size = j;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.oO00OoOo.SJowARcXwM] */
    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.oO00OoOo.cWbN6pumKk, java.lang.Object] */
    public final void HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv) {
        this.objectNumbers.add(Long.valueOf(eyd3oxazgv.HISPj7KHQ7().Wja3o2vx62()));
        if (eyd3oxazgv.DxDJysLV5r()) {
            ? obj = new Object();
            obj.HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7().HISPj7KHQ7();
            long Wja3o2vx62 = eyd3oxazgv.HISPj7KHQ7().Wja3o2vx62();
            obj.Wja3o2vx62 = Wja3o2vx62;
            this.streamData.put(Long.valueOf(Wja3o2vx62), obj);
            return;
        }
        ? obj2 = new Object();
        obj2.HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7().HISPj7KHQ7();
        obj2.Wja3o2vx62 = eyd3oxazgv.eyd3OXAZgV();
        this.streamData.put(Long.valueOf(eyd3oxazgv.HISPj7KHQ7().Wja3o2vx62()), obj2);
    }

    public final void Wja3o2vx62(C9556DxDJysLV5r dxDJysLV5r) {
        for (Map.Entry entry : dxDJysLV5r.o0000OO0.entrySet()) {
            C9559OooO00o oooO00o = (C9559OooO00o) entry.getKey();
            if (C9559OooO00o.o000oo0O.equals(oooO00o) || C9559OooO00o.o00O0o00.equals(oooO00o) || C9559OooO00o.o000OooO.equals(oooO00o) || C9559OooO00o.o000o0o.equals(oooO00o) || C9559OooO00o.o00O0OOO.equals(oooO00o)) {
                this.stream.o000OO(oooO00o, (C9574Wja3o2vx62) entry.getValue());
            }
        }
    }

    public final C9566OooO0oo eyd3OXAZgV() {
        this.stream.o000OO(C9559OooO00o.o00OO0, C9559OooO00o.o00OO);
        long j = this.size;
        if (j != -1) {
            this.stream.o0000O(C9559OooO00o.o00O0oO, j);
            LinkedList<Long> linkedList = new LinkedList<>();
            TreeSet treeSet = new TreeSet();
            treeSet.add(0L);
            treeSet.addAll(this.objectNumbers);
            Iterator it2 = treeSet.iterator();
            Long l = null;
            Long l2 = null;
            while (it2.hasNext()) {
                Long l3 = (Long) it2.next();
                if (l == null) {
                    l2 = 1L;
                    l = l3;
                }
                if (l2.longValue() + l.longValue() == l3.longValue()) {
                    l2 = Long.valueOf(l2.longValue() + 1);
                }
                if (l2.longValue() + l.longValue() < l3.longValue()) {
                    linkedList.add(l);
                    linkedList.add(l2);
                    l2 = 1L;
                    l = l3;
                }
            }
            linkedList.add(l);
            linkedList.add(l2);
            C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
            for (Long longValue : linkedList) {
                hISPj7KHQ7.OooOoOO(C9571OyIbF7L6XB.Oooo00O(longValue.longValue()));
            }
            this.stream.o000OO(C9559OooO00o.o000oo0, hISPj7KHQ7);
            long[] jArr = new long[3];
            for (Object next : this.streamData.values()) {
                if (next instanceof C7376cWbN6pumKk) {
                    C7376cWbN6pumKk cwbn6pumkk = (C7376cWbN6pumKk) next;
                    jArr[0] = Math.max(jArr[0], 0);
                    jArr[1] = Math.max(jArr[1], cwbn6pumkk.Wja3o2vx62);
                    jArr[2] = Math.max(jArr[2], (long) cwbn6pumkk.HISPj7KHQ7);
                } else if (next instanceof C7374SJowARcXwM) {
                    C7374SJowARcXwM sJowARcXwM = (C7374SJowARcXwM) next;
                    jArr[0] = Math.max(jArr[0], 1);
                    jArr[1] = Math.max(jArr[1], sJowARcXwM.Wja3o2vx62);
                    jArr[2] = Math.max(jArr[2], (long) sJowARcXwM.HISPj7KHQ7);
                } else {
                    throw new RuntimeException("unexpected reference type");
                }
            }
            int[] iArr = new int[3];
            for (int i = 0; i < 3; i++) {
                while (true) {
                    long j2 = jArr[i];
                    if (j2 <= 0) {
                        break;
                    }
                    iArr[i] = iArr[i] + 1;
                    jArr[i] = j2 >> 8;
                }
            }
            C9557HISPj7KHQ7 hISPj7KHQ72 = new C9557HISPj7KHQ7();
            for (int i2 = 0; i2 < 3; i2++) {
                hISPj7KHQ72.OooOoOO(C9571OyIbF7L6XB.Oooo00O((long) iArr[i2]));
            }
            this.stream.o000OO(C9559OooO00o.o00OO0oO, hISPj7KHQ72);
            C9565OooO0oO o0000OoO = this.stream.o0000OoO(C9559OooO00o.o000o00o);
            BsUTWEAMAI(o0000OoO, 0, iArr[0]);
            BsUTWEAMAI(o0000OoO, 0, iArr[1]);
            BsUTWEAMAI(o0000OoO, WebSocketProtocol.PAYLOAD_SHORT_MAX, iArr[2]);
            for (Object next2 : this.streamData.values()) {
                if (next2 instanceof C7376cWbN6pumKk) {
                    C7376cWbN6pumKk cwbn6pumkk2 = (C7376cWbN6pumKk) next2;
                    BsUTWEAMAI(o0000OoO, 0, iArr[0]);
                    BsUTWEAMAI(o0000OoO, cwbn6pumkk2.Wja3o2vx62, iArr[1]);
                    BsUTWEAMAI(o0000OoO, (long) cwbn6pumkk2.HISPj7KHQ7, iArr[2]);
                } else if (next2 instanceof C7374SJowARcXwM) {
                    C7374SJowARcXwM sJowARcXwM2 = (C7374SJowARcXwM) next2;
                    BsUTWEAMAI(o0000OoO, 1, iArr[0]);
                    BsUTWEAMAI(o0000OoO, sJowARcXwM2.Wja3o2vx62, iArr[1]);
                    BsUTWEAMAI(o0000OoO, (long) sJowARcXwM2.HISPj7KHQ7, iArr[2]);
                } else {
                    throw new RuntimeException("unexpected reference type");
                }
            }
            o0000OoO.flush();
            o0000OoO.close();
            for (C9559OooO00o oooO00o : this.stream.o0000OO0.keySet()) {
                if (!C9559OooO00o.o00O0o00.equals(oooO00o) && !C9559OooO00o.o000oo0O.equals(oooO00o) && !C9559OooO00o.o00O0OOO.equals(oooO00o) && !C9559OooO00o.o000OooO.equals(oooO00o)) {
                    this.stream.o000oOoO(oooO00o).OooOOO();
                }
            }
            return this.stream;
        }
        throw new IllegalArgumentException("size is not set in xrefstream");
    }
}
