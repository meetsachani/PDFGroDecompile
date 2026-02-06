package com.google.common.collect;

import java.util.Objects;
import oOOO0O0O.o0Ooo.C5216Oooooo0;
import oOOO0O0O.o0Ooo.C5218Ooooooo;

/* renamed from: com.google.common.collect.OoooO00  reason: case insensitive filesystem */
public class C4918OoooO00 extends C5218Ooooooo {
    public Object[] DxDJysLV5r;
    private int hashCode;

    /* renamed from: OoooooO */
    public C4918OoooO00 OooO00o(Object obj) {
        obj.getClass();
        if (this.DxDJysLV5r != null) {
            int chooseTableSize = ImmutableSet.chooseTableSize(this.Wja3o2vx62);
            Object[] objArr = this.DxDJysLV5r;
            if (chooseTableSize <= objArr.length) {
                int length = objArr.length - 1;
                int hashCode2 = obj.hashCode();
                int Wja3o2vx62 = C5216Oooooo0.Wja3o2vx62(hashCode2);
                while (true) {
                    int i = Wja3o2vx62 & length;
                    Object[] objArr2 = this.DxDJysLV5r;
                    Object obj2 = objArr2[i];
                    if (obj2 == null) {
                        objArr2[i] = obj;
                        this.hashCode += hashCode2;
                        Ooooo0o(obj);
                        break;
                    } else if (obj2.equals(obj)) {
                        break;
                    } else {
                        Wja3o2vx62 = i + 1;
                    }
                }
                return this;
            }
        }
        this.DxDJysLV5r = null;
        Ooooo0o(obj);
        return this;
    }

    public C4918OoooO00 Ooooooo(Object... objArr) {
        if (this.DxDJysLV5r != null) {
            for (Object OoooooO : objArr) {
                OooO00o(OoooooO);
            }
        } else {
            OooooOO(objArr.length, objArr);
        }
        return this;
    }

    public C4918OoooO00 o00O0O(C4918OoooO00 ooooO00) {
        if (this.DxDJysLV5r != null) {
            for (int i = 0; i < ooooO00.Wja3o2vx62; i++) {
                Object obj = ooooO00.HISPj7KHQ7[i];
                Objects.requireNonNull(obj);
                OooO00o(obj);
            }
        } else {
            OooooOO(ooooO00.Wja3o2vx62, ooooO00.HISPj7KHQ7);
        }
        return this;
    }

    public C4918OoooO00 o0OoOo0(Iterable iterable) {
        iterable.getClass();
        if (this.DxDJysLV5r != null) {
            for (Object OoooooO : iterable) {
                OooO00o(OoooooO);
            }
        } else {
            OooooOo(iterable);
        }
        return this;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: com.google.common.collect.RegularImmutableSet} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: com.google.common.collect.ImmutableSet} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v16, resolved type: com.google.common.collect.RegularImmutableSet} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: com.google.common.collect.RegularImmutableSet} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.common.collect.ImmutableSet ooOO() {
        /*
            r8 = this;
            int r0 = r8.Wja3o2vx62
            if (r0 == 0) goto L_0x005d
            r1 = 1
            if (r0 == r1) goto L_0x0050
            java.lang.Object[] r2 = r8.DxDJysLV5r
            if (r2 == 0) goto L_0x003c
            int r0 = com.google.common.collect.ImmutableSet.chooseTableSize(r0)
            java.lang.Object[] r2 = r8.DxDJysLV5r
            int r2 = r2.length
            if (r0 != r2) goto L_0x003c
            int r0 = r8.Wja3o2vx62
            java.lang.Object[] r2 = r8.HISPj7KHQ7
            int r2 = r2.length
            boolean r0 = com.google.common.collect.ImmutableSet.shouldTrim(r0, r2)
            if (r0 == 0) goto L_0x0029
            java.lang.Object[] r0 = r8.HISPj7KHQ7
            int r2 = r8.Wja3o2vx62
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
        L_0x0027:
            r3 = r0
            goto L_0x002c
        L_0x0029:
            java.lang.Object[] r0 = r8.HISPj7KHQ7
            goto L_0x0027
        L_0x002c:
            com.google.common.collect.RegularImmutableSet r0 = new com.google.common.collect.RegularImmutableSet
            int r4 = r8.hashCode
            java.lang.Object[] r5 = r8.DxDJysLV5r
            int r2 = r5.length
            int r6 = r2 + -1
            int r7 = r8.Wja3o2vx62
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            goto L_0x004a
        L_0x003c:
            int r0 = r8.Wja3o2vx62
            java.lang.Object[] r2 = r8.HISPj7KHQ7
            com.google.common.collect.ImmutableSet r0 = com.google.common.collect.ImmutableSet.construct(r0, r2)
            int r2 = r0.size()
            r8.Wja3o2vx62 = r2
        L_0x004a:
            r8.eyd3OXAZgV = r1
            r1 = 0
            r8.DxDJysLV5r = r1
            return r0
        L_0x0050:
            java.lang.Object[] r0 = r8.HISPj7KHQ7
            r1 = 0
            r0 = r0[r1]
            java.util.Objects.requireNonNull(r0)
            com.google.common.collect.ImmutableSet r0 = com.google.common.collect.ImmutableSet.of(r0)
            return r0
        L_0x005d:
            com.google.common.collect.ImmutableSet r0 = com.google.common.collect.ImmutableSet.of()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.collect.C4918OoooO00.ooOO():com.google.common.collect.ImmutableSet");
    }
}
