package androidx.compose.material;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: androidx.compose.material.OooOoo0  reason: case insensitive filesystem */
public final class C0319OooOoo0 implements OooOOO0 {
    /* access modifiers changed from: private */
    public final float animationProgress;
    private final Function1<R7N8DF4OVS, Unit> onLabelMeasured;
    /* access modifiers changed from: private */
    public final C0971OooOoO paddingValues;
    /* access modifiers changed from: private */
    public final boolean singleLine;

    public C0319OooOoo0(Function1 function1, boolean z, float f, C0971OooOoO oooOoO) {
        C8255OooO0o0.OooOOO0(function1, "onLabelMeasured");
        C8255OooO0o0.OooOOO0(oooOoO, "paddingValues");
        this.onLabelMeasured = function1;
        this.singleLine = z;
        this.animationProgress = f;
        this.paddingValues = oooOoO;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: oOOO0O0O.o0000OO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: oOOO0O0O.o0000OO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: oOOO0O0O.o0000OO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: oOOO0O0O.o0000OO.OooO0O0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int OooO00o(java.util.List r9, int r10, kotlin.jvm.functions.Function2 r11) {
        /*
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.Iterator r0 = r9.iterator()
        L_0x0006:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0111
            java.lang.Object r1 = r0.next()
            r2 = r1
            oOOO0O0O.o0000OO.OooO0O0 r2 = (oOOO0O0O.o0000OO.OooO0O0) r2
            java.lang.Object r2 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r2)
            java.lang.String r3 = "TextField"
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r3)
            if (r2 == 0) goto L_0x0006
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            java.lang.Object r0 = r11.invoke(r1, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.util.Iterator r1 = r9.iterator()
        L_0x0031:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L_0x004c
            java.lang.Object r2 = r1.next()
            r4 = r2
            oOOO0O0O.o0000OO.OooO0O0 r4 = (oOOO0O0O.o0000OO.OooO0O0) r4
            java.lang.Object r4 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r4)
            java.lang.String r5 = "Label"
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x0031
            goto L_0x004d
        L_0x004c:
            r2 = r3
        L_0x004d:
            oOOO0O0O.o0000OO.OooO0O0 r2 = (oOOO0O0O.o0000OO.OooO0O0) r2
            r1 = 0
            if (r2 == 0) goto L_0x0061
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            java.lang.Object r2 = r11.invoke(r2, r4)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            goto L_0x0062
        L_0x0061:
            r2 = r1
        L_0x0062:
            java.util.Iterator r4 = r9.iterator()
        L_0x0066:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0080
            java.lang.Object r5 = r4.next()
            r6 = r5
            oOOO0O0O.o0000OO.OooO0O0 r6 = (oOOO0O0O.o0000OO.OooO0O0) r6
            java.lang.Object r6 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r6)
            java.lang.String r7 = "Trailing"
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            if (r6 == 0) goto L_0x0066
            goto L_0x0081
        L_0x0080:
            r5 = r3
        L_0x0081:
            oOOO0O0O.o0000OO.OooO0O0 r5 = (oOOO0O0O.o0000OO.OooO0O0) r5
            if (r5 == 0) goto L_0x0094
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r11.invoke(r5, r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            goto L_0x0095
        L_0x0094:
            r4 = r1
        L_0x0095:
            java.util.Iterator r5 = r9.iterator()
        L_0x0099:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x00b3
            java.lang.Object r6 = r5.next()
            r7 = r6
            oOOO0O0O.o0000OO.OooO0O0 r7 = (oOOO0O0O.o0000OO.OooO0O0) r7
            java.lang.Object r7 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r7)
            java.lang.String r8 = "Leading"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x0099
            goto L_0x00b4
        L_0x00b3:
            r6 = r3
        L_0x00b4:
            oOOO0O0O.o0000OO.OooO0O0 r6 = (oOOO0O0O.o0000OO.OooO0O0) r6
            if (r6 == 0) goto L_0x00c7
            java.lang.Integer r5 = java.lang.Integer.valueOf(r10)
            java.lang.Object r5 = r11.invoke(r6, r5)
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            goto L_0x00c8
        L_0x00c7:
            r5 = r1
        L_0x00c8:
            java.util.Iterator r9 = r9.iterator()
        L_0x00cc:
            boolean r6 = r9.hasNext()
            if (r6 == 0) goto L_0x00e6
            java.lang.Object r6 = r9.next()
            r7 = r6
            oOOO0O0O.o0000OO.OooO0O0 r7 = (oOOO0O0O.o0000OO.OooO0O0) r7
            java.lang.Object r7 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r7)
            java.lang.String r8 = "Hint"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x00cc
            r3 = r6
        L_0x00e6:
            oOOO0O0O.o0000OO.OooO0O0 r3 = (oOOO0O0O.o0000OO.OooO0O0) r3
            if (r3 == 0) goto L_0x00f8
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            java.lang.Object r9 = r11.invoke(r3, r9)
            java.lang.Number r9 = (java.lang.Number) r9
            int r1 = r9.intValue()
        L_0x00f8:
            long r9 = androidx.compose.material.C0336OoooOOO.cWbN6pumKk()
            int r11 = androidx.compose.material.C0317OooOoOO.HISPj7KHQ7
            int r11 = java.lang.Math.max(r2, r1)
            int r11 = java.lang.Math.max(r0, r11)
            int r11 = r11 + r5
            int r11 = r11 + r4
            int r9 = oOOO0O0O.o000Ooo.C1483HISPj7KHQ7.OooO0O0(r9)
            int r9 = java.lang.Math.max(r11, r9)
            return r9
        L_0x0111:
            java.util.NoSuchElementException r9 = new java.util.NoSuchElementException
            java.lang.String r10 = "Collection contains no element matching the predicate."
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0319OooOoo0.OooO00o(java.util.List, int, kotlin.jvm.functions.Function2):int");
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        C1179OooOOOo oooOOOo2 = oooOOOo;
        C8255OooO0o0.OooOOO0(oooOOOo2, "$this$measure");
        int OooOo00 = oooOOOo2.OooOo00(((C0973OooOoOO) this.paddingValues).HISPj7KHQ7());
        long Wja3o2vx62 = C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 10);
        Iterable<C1178OooOO0o> iterable = list;
        Iterator it2 = iterable.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0((C1178OooOO0o) obj), "Leading")) {
                break;
            }
        }
        C1178OooOO0o oooOO0o = (C1178OooOO0o) obj;
        C1186OooOoO cWbN6pumKk = oooOO0o != null ? oooOO0o.cWbN6pumKk(Wja3o2vx62) : null;
        int OyIbF7L6XB = C0336OoooOOO.OyIbF7L6XB(cWbN6pumKk);
        Iterator it3 = iterable.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it3.next();
            if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0((C1178OooOO0o) obj2), "Trailing")) {
                break;
            }
        }
        C1178OooOO0o oooOO0o2 = (C1178OooOO0o) obj2;
        C1186OooOoO cWbN6pumKk2 = oooOO0o2 != null ? oooOO0o2.cWbN6pumKk(C8275HISPj7KHQ7.OoooO00(-OyIbF7L6XB, 0, 2, Wja3o2vx62)) : null;
        int i = -(C0336OoooOOO.OyIbF7L6XB(cWbN6pumKk2) + OyIbF7L6XB);
        int i2 = -OooOo00;
        long Oooo = C8275HISPj7KHQ7.Oooo((i - oooOOOo2.OooOo00(((C0973OooOoOO) this.paddingValues).Wja3o2vx62(oooOOOo.getLayoutDirection()))) - oooOOOo2.OooOo00(((C0973OooOoOO) this.paddingValues).eyd3OXAZgV(oooOOOo.getLayoutDirection())), i2, Wja3o2vx62);
        Iterator it4 = iterable.iterator();
        while (true) {
            if (!it4.hasNext()) {
                obj3 = null;
                break;
            }
            obj3 = it4.next();
            if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0((C1178OooOO0o) obj3), "Label")) {
                break;
            }
        }
        C1178OooOO0o oooOO0o3 = (C1178OooOO0o) obj3;
        C1186OooOoO cWbN6pumKk3 = oooOO0o3 != null ? oooOO0o3.cWbN6pumKk(Oooo) : null;
        if (cWbN6pumKk3 != null) {
            this.onLabelMeasured.invoke(new R7N8DF4OVS(HISPj7KHQ7.SJowARcXwM((float) cWbN6pumKk3.OooOoOO(), (float) cWbN6pumKk3.OooO0oO())));
        }
        long Wja3o2vx622 = C1483HISPj7KHQ7.Wja3o2vx62(C8275HISPj7KHQ7.Oooo(i, i2 - Math.max(C0336OoooOOO.SJowARcXwM(cWbN6pumKk3) / 2, oooOOOo2.OooOo00(((C0973OooOoOO) this.paddingValues).DxDJysLV5r())), j), 0, 0, 0, 0, 11);
        for (C1178OooOO0o oooOO0o4 : iterable) {
            if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0(oooOO0o4), "TextField")) {
                C1186OooOoO cWbN6pumKk4 = oooOO0o4.cWbN6pumKk(Wja3o2vx622);
                long Wja3o2vx623 = C1483HISPj7KHQ7.Wja3o2vx62(Wja3o2vx622, 0, 0, 0, 0, 14);
                Iterator it5 = iterable.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        obj4 = null;
                        break;
                    }
                    obj4 = it5.next();
                    if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0((C1178OooOO0o) obj4), "Hint")) {
                        break;
                    }
                }
                C1178OooOO0o oooOO0o5 = (C1178OooOO0o) obj4;
                C1186OooOoO cWbN6pumKk5 = oooOO0o5 != null ? oooOO0o5.cWbN6pumKk(Wja3o2vx623) : null;
                int max = Math.max(Math.max(cWbN6pumKk4.OooOoOO(), Math.max(C0336OoooOOO.OyIbF7L6XB(cWbN6pumKk3), C0336OoooOOO.OyIbF7L6XB(cWbN6pumKk5))) + C0336OoooOOO.OyIbF7L6XB(cWbN6pumKk) + C0336OoooOOO.OyIbF7L6XB(cWbN6pumKk2), C1483HISPj7KHQ7.OooO0O0(j));
                int DxDJysLV5r = C0317OooOoOO.DxDJysLV5r(C0336OoooOOO.SJowARcXwM(cWbN6pumKk), C0336OoooOOO.SJowARcXwM(cWbN6pumKk2), cWbN6pumKk4.OooO0oO(), C0336OoooOOO.SJowARcXwM(cWbN6pumKk3), C0336OoooOOO.SJowARcXwM(cWbN6pumKk5), j, oooOOOo.R7N8DF4OVS(), this.paddingValues);
                for (C1178OooOO0o oooOO0o6 : iterable) {
                    if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0(oooOO0o6), "border")) {
                        return oooOOOo2.OooOooo(max, DxDJysLV5r, kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new OutlinedTextFieldMeasurePolicy$measure$2(DxDJysLV5r, max, cWbN6pumKk, cWbN6pumKk2, cWbN6pumKk4, cWbN6pumKk3, cWbN6pumKk5, oooOO0o6.cWbN6pumKk(C8275HISPj7KHQ7.HISPj7KHQ7(max != Integer.MAX_VALUE ? max : 0, max, DxDJysLV5r != Integer.MAX_VALUE ? DxDJysLV5r : 0, DxDJysLV5r)), this, oooOOOo));
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int DxDJysLV5r(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return OooO00o(list, i, OutlinedTextFieldMeasurePolicy$maxIntrinsicWidth$1.INSTANCE);
    }

    public final int HISPj7KHQ7(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return OooO00o(list, i, OutlinedTextFieldMeasurePolicy$minIntrinsicWidth$1.INSTANCE);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: oOOO0O0O.o0000OO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: oOOO0O0O.o0000OO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: oOOO0O0O.o0000OO.OooO0O0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: oOOO0O0O.o0000OO.OooO0O0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int OyIbF7L6XB(oOOO0O0O.o0000OO.C1179OooOOOo r11, java.util.List r12, int r13, kotlin.jvm.functions.Function2 r14) {
        /*
            r10 = this;
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.Iterator r0 = r12.iterator()
        L_0x0006:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x010d
            java.lang.Object r1 = r0.next()
            r2 = r1
            oOOO0O0O.o0000OO.OooO0O0 r2 = (oOOO0O0O.o0000OO.OooO0O0) r2
            java.lang.Object r2 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r2)
            java.lang.String r3 = "TextField"
            boolean r2 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r3)
            if (r2 == 0) goto L_0x0006
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.lang.Object r0 = r14.invoke(r1, r0)
            java.lang.Number r0 = (java.lang.Number) r0
            int r3 = r0.intValue()
            java.util.Iterator r0 = r12.iterator()
        L_0x0031:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L_0x004c
            java.lang.Object r1 = r0.next()
            r4 = r1
            oOOO0O0O.o0000OO.OooO0O0 r4 = (oOOO0O0O.o0000OO.OooO0O0) r4
            java.lang.Object r4 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r4)
            java.lang.String r5 = "Label"
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x0031
            goto L_0x004d
        L_0x004c:
            r1 = r2
        L_0x004d:
            oOOO0O0O.o0000OO.OooO0O0 r1 = (oOOO0O0O.o0000OO.OooO0O0) r1
            r0 = 0
            if (r1 == 0) goto L_0x0062
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            java.lang.Object r1 = r14.invoke(r1, r4)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r4 = r1
            goto L_0x0063
        L_0x0062:
            r4 = r0
        L_0x0063:
            java.util.Iterator r1 = r12.iterator()
        L_0x0067:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x0081
            java.lang.Object r5 = r1.next()
            r6 = r5
            oOOO0O0O.o0000OO.OooO0O0 r6 = (oOOO0O0O.o0000OO.OooO0O0) r6
            java.lang.Object r6 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r6)
            java.lang.String r7 = "Trailing"
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)
            if (r6 == 0) goto L_0x0067
            goto L_0x0082
        L_0x0081:
            r5 = r2
        L_0x0082:
            oOOO0O0O.o0000OO.OooO0O0 r5 = (oOOO0O0O.o0000OO.OooO0O0) r5
            if (r5 == 0) goto L_0x0096
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            java.lang.Object r1 = r14.invoke(r5, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r5 = r1
            goto L_0x0097
        L_0x0096:
            r5 = r0
        L_0x0097:
            java.util.Iterator r1 = r12.iterator()
        L_0x009b:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x00b5
            java.lang.Object r6 = r1.next()
            r7 = r6
            oOOO0O0O.o0000OO.OooO0O0 r7 = (oOOO0O0O.o0000OO.OooO0O0) r7
            java.lang.Object r7 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r7)
            java.lang.String r8 = "Leading"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x009b
            goto L_0x00b6
        L_0x00b5:
            r6 = r2
        L_0x00b6:
            oOOO0O0O.o0000OO.OooO0O0 r6 = (oOOO0O0O.o0000OO.OooO0O0) r6
            if (r6 == 0) goto L_0x00c9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r13)
            java.lang.Object r1 = r14.invoke(r6, r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            goto L_0x00ca
        L_0x00c9:
            r1 = r0
        L_0x00ca:
            java.util.Iterator r12 = r12.iterator()
        L_0x00ce:
            boolean r6 = r12.hasNext()
            if (r6 == 0) goto L_0x00e8
            java.lang.Object r6 = r12.next()
            r7 = r6
            oOOO0O0O.o0000OO.OooO0O0 r7 = (oOOO0O0O.o0000OO.OooO0O0) r7
            java.lang.Object r7 = androidx.compose.material.C0336OoooOOO.BsUTWEAMAI(r7)
            java.lang.String r8 = "Hint"
            boolean r7 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r7, r8)
            if (r7 == 0) goto L_0x00ce
            r2 = r6
        L_0x00e8:
            oOOO0O0O.o0000OO.OooO0O0 r2 = (oOOO0O0O.o0000OO.OooO0O0) r2
            if (r2 == 0) goto L_0x00fb
            java.lang.Integer r12 = java.lang.Integer.valueOf(r13)
            java.lang.Object r12 = r14.invoke(r2, r12)
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            goto L_0x00fc
        L_0x00fb:
            r12 = r0
        L_0x00fc:
            long r6 = androidx.compose.material.C0336OoooOOO.cWbN6pumKk()
            float r8 = r11.R7N8DF4OVS()
            oOOO0O0O.OooooOo.OooOoO r9 = r10.paddingValues
            r2 = r5
            r5 = r12
            int r11 = androidx.compose.material.C0317OooOoOO.DxDJysLV5r(r1, r2, r3, r4, r5, r6, r8, r9)
            return r11
        L_0x010d:
            java.util.NoSuchElementException r11 = new java.util.NoSuchElementException
            java.lang.String r12 = "Collection contains no element matching the predicate."
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0319OooOoo0.OyIbF7L6XB(oOOO0O0O.o0000OO.OooOOOo, java.util.List, int, kotlin.jvm.functions.Function2):int");
    }

    public final int Wja3o2vx62(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return OyIbF7L6XB(oooOOOo, list, i, OutlinedTextFieldMeasurePolicy$minIntrinsicHeight$1.INSTANCE);
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        return OyIbF7L6XB(oooOOOo, list, i, OutlinedTextFieldMeasurePolicy$maxIntrinsicHeight$1.INSTANCE);
    }
}
