package oOOO0O0O.o0Ooo0oo;

import com.google.common.cache.R7N8DF4OVS;
import java.util.Iterator;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooO  reason: case insensitive filesystem */
public final class C5400OooO extends C5404OooO0Oo {
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ R7N8DF4OVS o0000OOo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5400OooO(R7N8DF4OVS r7n8df4ovs, int i) {
        super(r7n8df4ovs);
        this.o0000OOO = i;
        this.o0000OOo = r7n8df4ovs;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        r4 = (java.util.Map.Entry) r4;
        r0 = r4.getKey();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001b, code lost:
        r2 = r3.o0000OOo;
        r0 = r2.get(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean contains(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.o0000OOO
            switch(r0) {
                case 0: goto L_0x000c;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.common.cache.R7N8DF4OVS r0 = r3.o0000OOo
            boolean r4 = r0.containsKey(r4)
            return r4
        L_0x000c:
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x0012
            goto L_0x0030
        L_0x0012:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            if (r0 != 0) goto L_0x001b
            goto L_0x0030
        L_0x001b:
            com.google.common.cache.R7N8DF4OVS r2 = r3.o0000OOo
            java.lang.Object r0 = r2.get(r0)
            if (r0 == 0) goto L_0x0030
            com.google.common.base.DxDJysLV5r r2 = r2.o0000Oo
            java.lang.Object r4 = r4.getValue()
            boolean r4 = r2.equivalent(r4, r0)
            if (r4 == 0) goto L_0x0030
            r1 = 1
        L_0x0030:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Ooo0oo.C5400OooO.contains(java.lang.Object):boolean");
    }

    public final Iterator iterator() {
        switch (this.o0000OOO) {
            case 0:
                return new C5408OooO0oo(this.o0000OOo, 0);
            default:
                return new C5408OooO0oo(this.o0000OOo, 1);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        r4 = (java.util.Map.Entry) r4;
        r0 = r4.getKey();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean remove(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.o0000OOO
            switch(r0) {
                case 0: goto L_0x0011;
                default: goto L_0x0005;
            }
        L_0x0005:
            com.google.common.cache.R7N8DF4OVS r0 = r3.o0000OOo
            java.lang.Object r4 = r0.remove(r4)
            if (r4 == 0) goto L_0x000f
            r4 = 1
            goto L_0x0010
        L_0x000f:
            r4 = 0
        L_0x0010:
            return r4
        L_0x0011:
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x0017
            goto L_0x002c
        L_0x0017:
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r4.getKey()
            if (r0 == 0) goto L_0x002c
            com.google.common.cache.R7N8DF4OVS r2 = r3.o0000OOo
            java.lang.Object r4 = r4.getValue()
            boolean r4 = r2.remove(r0, r4)
            if (r4 == 0) goto L_0x002c
            r1 = 1
        L_0x002c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Ooo0oo.C5400OooO.remove(java.lang.Object):boolean");
    }
}
