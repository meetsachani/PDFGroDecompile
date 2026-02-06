package oOOO0O0O.oO00Ooo;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;

/* renamed from: oOOO0O0O.oO00Ooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C7387cWbN6pumKk implements Iterator {
    public final /* synthetic */ C7385SJowARcXwM o0000OO0;
    private final Queue<C9556DxDJysLV5r> queue = new ArrayDeque();
    private Set<C9556DxDJysLV5r> set = new HashSet();

    public C7387cWbN6pumKk(C7385SJowARcXwM sJowARcXwM, C9556DxDJysLV5r dxDJysLV5r) {
        this.o0000OO0 = sJowARcXwM;
        HISPj7KHQ7(dxDJysLV5r);
        this.set = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001b, code lost:
        if (r7.o0000OO0.containsKey(oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooO) != false) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r r7) {
        /*
            r6 = this;
            oOOO0O0O.oO00Ooo.SJowARcXwM r0 = r6.o0000OO0
            r0.getClass()
            java.lang.String r1 = "PdfBox-Android"
            if (r7 == 0) goto L_0x008d
            oOOO0O0O.oOOoOOO0.OooO00o r2 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00OO0
            oOOO0O0O.oOOoOOO0.OooO00o r2 = r7.Oooo0o0(r2)
            oOOO0O0O.oOOoOOO0.OooO00o r3 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00O0O00
            if (r2 == r3) goto L_0x001d
            oOOO0O0O.oOOoOOO0.OooO00o r2 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooO
            java.util.Map r3 = r7.o0000OO0
            boolean r2 = r3.containsKey(r2)
            if (r2 == 0) goto L_0x008d
        L_0x001d:
            r0.getClass()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            oOOO0O0O.oOOoOOO0.OooO00o r2 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooO
            oOOO0O0O.oOOoOOO0.HISPj7KHQ7 r7 = r7.Oooo000(r2)
            if (r7 != 0) goto L_0x002e
            goto L_0x005c
        L_0x002e:
            int r2 = r7.size()
            r3 = 0
        L_0x0033:
            if (r3 >= r2) goto L_0x005c
            oOOO0O0O.oOOoOOO0.Wja3o2vx62 r4 = r7.OoooOoO(r3)
            boolean r5 = r4 instanceof oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r
            if (r5 == 0) goto L_0x0043
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r4 = (oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r) r4
            r0.add(r4)
            goto L_0x0059
        L_0x0043:
            if (r4 != 0) goto L_0x0048
            java.lang.String r4 = "null"
            goto L_0x0050
        L_0x0048:
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getSimpleName()
        L_0x0050:
            java.lang.String r5 = "COSDictionary expected, but got "
            java.lang.String r4 = r5.concat(r4)
            android.util.Log.w(r1, r4)
        L_0x0059:
            int r3 = r3 + 1
            goto L_0x0033
        L_0x005c:
            java.util.Iterator r7 = r0.iterator()
        L_0x0060:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x00b6
            java.lang.Object r0 = r7.next()
            oOOO0O0O.oOOoOOO0.DxDJysLV5r r0 = (oOOO0O0O.oOOoOOO0.C9556DxDJysLV5r) r0
            java.util.Set<oOOO0O0O.oOOoOOO0.DxDJysLV5r> r2 = r6.set
            boolean r2 = r2.contains(r0)
            if (r2 == 0) goto L_0x007a
            java.lang.String r0 = "This page tree node has already been visited"
            android.util.Log.e(r1, r0)
            goto L_0x0060
        L_0x007a:
            oOOO0O0O.oOOoOOO0.OooO00o r2 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o000ooO
            java.util.Map r3 = r0.o0000OO0
            boolean r2 = r3.containsKey(r2)
            if (r2 == 0) goto L_0x0089
            java.util.Set<oOOO0O0O.oOOoOOO0.DxDJysLV5r> r2 = r6.set
            r2.add(r0)
        L_0x0089:
            r6.HISPj7KHQ7(r0)
            goto L_0x0060
        L_0x008d:
            oOOO0O0O.oOOoOOO0.OooO00o r0 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00O0
            oOOO0O0O.oOOoOOO0.OooO00o r2 = oOOO0O0O.oOOoOOO0.C9559OooO00o.o00OO0
            oOOO0O0O.oOOoOOO0.OooO00o r3 = r7.Oooo0o0(r2)
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x00a1
            java.util.Queue<oOOO0O0O.oOOoOOO0.DxDJysLV5r> r0 = r6.queue
            r0.add(r7)
            goto L_0x00b6
        L_0x00a1:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Page skipped due to an invalid or missing type "
            r0.<init>(r3)
            oOOO0O0O.oOOoOOO0.OooO00o r7 = r7.Oooo0o0(r2)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            android.util.Log.e(r1, r7)
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00Ooo.C7387cWbN6pumKk.HISPj7KHQ7(oOOO0O0O.oOOoOOO0.DxDJysLV5r):void");
    }

    public final boolean hasNext() {
        return !this.queue.isEmpty();
    }

    public final Object next() {
        if (hasNext()) {
            C9556DxDJysLV5r poll = this.queue.poll();
            C9559OooO00o oooO00o = C9559OooO00o.o00OO0;
            C9559OooO00o Oooo0o0 = poll.Oooo0o0(oooO00o);
            if (Oooo0o0 == null) {
                poll.o000OO(oooO00o, C9559OooO00o.o00O0);
            } else if (!C9559OooO00o.o00O0.equals(Oooo0o0)) {
                throw new IllegalStateException("Expected 'Page' but found " + Oooo0o0);
            }
            C7385SJowARcXwM sJowARcXwM = this.o0000OO0;
            return new C7378BsUTWEAMAI(poll, sJowARcXwM.document != null ? sJowARcXwM.document.OooO0O0() : null);
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
