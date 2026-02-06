package oOOO0O0O.o000000;

import androidx.compose.runtime.SJowARcXwM;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOo0.C0771OooO;
import oOOO0O0O.OoooOo0.C0778OooO0oO;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.OoooOo0.C0782OooOO0o;
import oOOO0O0O.o00oO0o.C3014OooOOo;
import oOOO0O0O.o00oO0o.C3015OooOOo0;
import oOOO0O0O.o00oO0o.o0O0O00;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.o0ooOO0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000000.OooOO0o  reason: case insensitive filesystem */
public final class C1071OooOO0o {
    private Object currentScope;
    private C0778OooO0oO currentScopeReads;
    private int currentToken = -1;
    private final R7N8DF4OVS dependencyToDerivedStates = new R7N8DF4OVS();
    /* access modifiers changed from: private */
    public int deriveStateScopeCount;
    private final C3014OooOOo derivedStateObserver = new OooOO0O(this);
    private final C0781OooOO0O invalidated = new C0781OooOO0O();
    private final Function1<Object, Unit> onChanged;
    private final HashMap<SJowARcXwM, Object> recordedDerivedStateValues = new HashMap<>();
    private final C0771OooO scopeToValues = new C0771OooO();
    private final BsUTWEAMAI statesToReread = new BsUTWEAMAI(new SJowARcXwM[16]);
    private final R7N8DF4OVS valueToScopes = new R7N8DF4OVS();

    public C1071OooOO0o(Function1 function1) {
        this.onChanged = function1;
    }

    public final Function1 BsUTWEAMAI() {
        return this.onChanged;
    }

    public final void DxDJysLV5r(Object obj) {
        Object obj2 = obj;
        C0778OooO0oO oooO0oO = (C0778OooO0oO) this.scopeToValues.cWbN6pumKk(obj2);
        if (oooO0oO != null) {
            Object[] objArr = oooO0oO.Wja3o2vx62;
            int[] iArr = oooO0oO.eyd3OXAZgV;
            long[] jArr = oooO0oO.HISPj7KHQ7;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                Object obj3 = objArr[i4];
                                int i5 = iArr[i4];
                                OooO0OO(obj2, obj3);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            return;
                        }
                    }
                    if (i != length) {
                        i++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void OooO00o(Object obj) {
        Object obj2 = this.currentScope;
        C8255OooO0o0.OooOO0(obj2);
        int i = this.currentToken;
        C0778OooO0oO oooO0oO = this.currentScopeReads;
        if (oooO0oO == null) {
            oooO0oO = new C0778OooO0oO();
            this.currentScopeReads = oooO0oO;
            this.scopeToValues.OooO00o(obj2, oooO0oO);
            Unit unit = Unit.INSTANCE;
        }
        OooO0O0(obj, i, obj2, oooO0oO);
    }

    public final void OooO0O0(Object obj, int i, Object obj2, C0778OooO0oO oooO0oO) {
        int i2;
        Object obj3 = obj;
        int i3 = i;
        C0778OooO0oO oooO0oO2 = oooO0oO;
        if (this.deriveStateScopeCount <= 0) {
            int eyd3OXAZgV = oooO0oO2.eyd3OXAZgV(obj3);
            if (eyd3OXAZgV < 0) {
                eyd3OXAZgV = ~eyd3OXAZgV;
                i2 = -1;
            } else {
                i2 = oooO0oO2.eyd3OXAZgV[eyd3OXAZgV];
            }
            oooO0oO2.Wja3o2vx62[eyd3OXAZgV] = obj3;
            oooO0oO2.eyd3OXAZgV[eyd3OXAZgV] = i3;
            if ((obj3 instanceof SJowARcXwM) && i2 != i3) {
                C3015OooOOo0 OooO0Oo = ((SJowARcXwM) obj3).OooO0Oo();
                this.recordedDerivedStateValues.put(obj3, OooO0Oo.SJowARcXwM());
                C0782OooOO0o OyIbF7L6XB = OooO0Oo.OyIbF7L6XB();
                R7N8DF4OVS r7n8df4ovs = this.dependencyToDerivedStates;
                r7n8df4ovs.cWbN6pumKk(obj3);
                Object[] objArr = OyIbF7L6XB.Wja3o2vx62;
                long[] jArr = OyIbF7L6XB.HISPj7KHQ7;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((j & 255) < 128) {
                                    C1073OooOOo oooOOo = (C1073OooOOo) objArr[(i4 << 3) + i6];
                                    if (oooOOo instanceof C1075OooOOoo) {
                                        ((C1075OooOOoo) oooOOo).OyIbF7L6XB(2);
                                    }
                                    r7n8df4ovs.HISPj7KHQ7(oooOOo, obj3);
                                }
                                j >>= 8;
                            }
                            if (i5 != 8) {
                                break;
                            }
                        }
                        if (i4 == length) {
                            break;
                        }
                        i4++;
                    }
                }
            }
            if (i2 == -1) {
                if (obj3 instanceof C1075OooOOoo) {
                    ((C1075OooOOoo) obj3).OyIbF7L6XB(2);
                }
                this.valueToScopes.HISPj7KHQ7(obj3, obj2);
            }
        }
    }

    public final void OooO0OO(Object obj, Object obj2) {
        this.valueToScopes.R7N8DF4OVS(obj2, obj);
        if ((obj2 instanceof SJowARcXwM) && !this.valueToScopes.eyd3OXAZgV(obj2)) {
            this.dependencyToDerivedStates.cWbN6pumKk(obj2);
            this.recordedDerivedStateValues.remove(obj2);
        }
    }

    public final void OooO0Oo(Function1 function1) {
        long[] jArr;
        int i;
        long j;
        int i2;
        int i3;
        long[] jArr2;
        long j2;
        int i4;
        C0771OooO oooO = this.scopeToValues;
        long[] jArr3 = oooO.HISPj7KHQ7;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j3 = jArr3[i5];
                long j4 = -9187201950435737472L;
                if ((((~j3) << 7) & j3 & -9187201950435737472L) != -9187201950435737472L) {
                    int i6 = 8;
                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j3 & 255) < 128) {
                            int i9 = (i5 << 3) + i8;
                            Object obj = oooO.Wja3o2vx62[i9];
                            C0778OooO0oO oooO0oO = (C0778OooO0oO) oooO.eyd3OXAZgV[i9];
                            Boolean bool = (Boolean) function1.invoke(obj);
                            if (bool.booleanValue()) {
                                Object[] objArr = oooO0oO.Wja3o2vx62;
                                int[] iArr = oooO0oO.eyd3OXAZgV;
                                long[] jArr4 = oooO0oO.HISPj7KHQ7;
                                int length2 = jArr4.length - 2;
                                jArr2 = jArr3;
                                if (length2 >= 0) {
                                    i3 = i7;
                                    int i10 = 0;
                                    while (true) {
                                        long j5 = jArr4[i10];
                                        i2 = i5;
                                        j = j3;
                                        j2 = -9187201950435737472L;
                                        if ((((~j5) << 7) & j5 & -9187201950435737472L) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((j5 & 255) < 128) {
                                                    int i13 = (i10 << 3) + i12;
                                                    Object obj2 = objArr[i13];
                                                    int i14 = iArr[i13];
                                                    OooO0OO(obj, obj2);
                                                }
                                                j5 >>= 8;
                                            }
                                            if (i11 != 8) {
                                                break;
                                            }
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        i5 = i2;
                                        j3 = j;
                                    }
                                } else {
                                    i2 = i5;
                                    j = j3;
                                    i3 = i7;
                                    j2 = -9187201950435737472L;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                j = j3;
                                i3 = i7;
                                j2 = j4;
                            }
                            if (bool.booleanValue()) {
                                oooO.SJowARcXwM(i9);
                            }
                            i4 = 8;
                        } else {
                            jArr2 = jArr3;
                            i2 = i5;
                            j = j3;
                            i3 = i7;
                            j2 = j4;
                            i4 = i6;
                        }
                        j3 = j >> i4;
                        i8++;
                        i6 = i4;
                        j4 = j2;
                        jArr3 = jArr2;
                        i7 = i3;
                        i5 = i2;
                    }
                    jArr = jArr3;
                    int i15 = i5;
                    if (i7 == i6) {
                        i = i15;
                    } else {
                        return;
                    }
                } else {
                    jArr = jArr3;
                    i = i5;
                }
                if (i != length) {
                    i5 = i + 1;
                    jArr3 = jArr;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0066, code lost:
        if (((oOOO0O0O.o000000.C1075OooOOoo) r15).eyd3OXAZgV(2) == false) goto L_0x032a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x075c A[LOOP:19: B:255:0x0683->B:289:0x075c, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:336:0x0760 A[EDGE_INSN: B:336:0x0760->B:290:0x0760 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean OyIbF7L6XB(java.util.Set r45) {
        /*
            r44 = this;
            r0 = r44
            r1 = r45
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r2 = r0.dependencyToDerivedStates
            java.util.HashMap<androidx.compose.runtime.SJowARcXwM, java.lang.Object> r3 = r0.recordedDerivedStateValues
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r4 = r0.valueToScopes
            oOOO0O0O.OoooOo0.OooOO0O r5 = r0.invalidated
            boolean r6 = r1 instanceof androidx.compose.runtime.collection.HISPj7KHQ7
            oOOO0O0O.o00oO0o.Oooo00o r7 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>"
            r13 = 7
            r14 = 2
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r19 = 0
            if (r6 == 0) goto L_0x03a3
            androidx.compose.runtime.collection.HISPj7KHQ7 r1 = (androidx.compose.runtime.collection.HISPj7KHQ7) r1
            androidx.collection.Wja3o2vx62 r1 = r1.HISPj7KHQ7()
            java.lang.Object[] r6 = r1.Wja3o2vx62
            long[] r1 = r1.HISPj7KHQ7
            int r10 = r1.length
            int r10 = r10 - r14
            if (r10 < 0) goto L_0x039f
            r14 = r19
            r22 = r14
        L_0x002f:
            r11 = r1[r14]
            r45 = r10
            long r9 = ~r11
            long r9 = r9 << r13
            long r9 = r9 & r11
            long r9 = r9 & r15
            int r9 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r9 == 0) goto L_0x0375
            int r9 = r14 - r45
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r10 = r19
        L_0x0046:
            if (r10 >= r9) goto L_0x035c
            r23 = 255(0xff, double:1.26E-321)
            long r25 = r11 & r23
            r17 = 128(0x80, double:6.32E-322)
            int r25 = (r25 > r17 ? 1 : (r25 == r17 ? 0 : -1))
            if (r25 >= 0) goto L_0x0328
            int r25 = r14 << 3
            int r25 = r25 + r10
            r15 = r6[r25]
            boolean r13 = r15 instanceof oOOO0O0O.o000000.C1075OooOOoo
            if (r13 == 0) goto L_0x006a
            r13 = r15
            oOOO0O0O.o000000.OooOOoo r13 = (oOOO0O0O.o000000.C1075OooOOoo) r13
            r25 = r1
            r1 = 2
            boolean r13 = r13.eyd3OXAZgV(r1)
            if (r13 != 0) goto L_0x006c
            goto L_0x032a
        L_0x006a:
            r25 = r1
        L_0x006c:
            boolean r1 = r2.eyd3OXAZgV(r15)
            if (r1 == 0) goto L_0x02a9
            oOOO0O0O.OoooOo0.OooO r1 = r2.DxDJysLV5r()
            java.lang.Object r1 = r1.Wja3o2vx62(r15)
            if (r1 == 0) goto L_0x02a9
            boolean r13 = r1 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O
            if (r13 == 0) goto L_0x0209
            oOOO0O0O.OoooOo0.OooOO0O r1 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r1
            java.lang.Object[] r13 = r1.Wja3o2vx62
            long[] r1 = r1.HISPj7KHQ7
            r28 = r6
            int r6 = r1.length
            r21 = 2
            int r6 = r6 + -2
            if (r6 < 0) goto L_0x01f1
            r29 = r7
            r30 = r9
            r31 = r10
            r7 = r19
        L_0x0097:
            r9 = r1[r7]
            r33 = r1
            r32 = r2
            long r1 = ~r9
            r16 = 7
            long r1 = r1 << r16
            long r1 = r1 & r9
            r26 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r1 = r1 & r26
            int r1 = (r1 > r26 ? 1 : (r1 == r26 ? 0 : -1))
            if (r1 == 0) goto L_0x01cb
            int r1 = r7 - r6
            int r1 = ~r1
            int r1 = r1 >>> 31
            r2 = 8
            int r1 = 8 - r1
            r2 = r19
        L_0x00b9:
            if (r2 >= r1) goto L_0x01b7
            r23 = 255(0xff, double:1.26E-321)
            long r34 = r9 & r23
            r17 = 128(0x80, double:6.32E-322)
            int r34 = (r34 > r17 ? 1 : (r34 == r17 ? 0 : -1))
            if (r34 >= 0) goto L_0x0195
            int r34 = r7 << 3
            int r34 = r34 + r2
            r34 = r13[r34]
            r35 = r13
            r13 = r34
            androidx.compose.runtime.SJowARcXwM r13 = (androidx.compose.runtime.SJowARcXwM) r13
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r13, r8)
            r34 = r8
            java.lang.Object r8 = r3.get(r13)
            oOOO0O0O.o00oO0o.oo0o0Oo r36 = r13.SJowARcXwM()
            r37 = r14
            if (r36 != 0) goto L_0x00e5
            r14 = r29
            goto L_0x00e7
        L_0x00e5:
            r14 = r36
        L_0x00e7:
            oOOO0O0O.o00oO0o.OooOOo0 r36 = r13.OooO0Oo()
            r38 = r11
            java.lang.Object r11 = r36.SJowARcXwM()
            boolean r8 = r14.HISPj7KHQ7(r11, r8)
            if (r8 != 0) goto L_0x0187
            oOOO0O0O.OoooOo0.OooO r8 = r4.DxDJysLV5r()
            java.lang.Object r8 = r8.Wja3o2vx62(r13)
            if (r8 == 0) goto L_0x0176
            boolean r11 = r8 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O
            if (r11 == 0) goto L_0x017b
            oOOO0O0O.OoooOo0.OooOO0O r8 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r8
            java.lang.Object[] r11 = r8.Wja3o2vx62
            long[] r8 = r8.HISPj7KHQ7
            int r12 = r8.length
            r13 = 2
            int r12 = r12 - r13
            if (r12 < 0) goto L_0x0176
            r36 = r15
            r13 = r19
        L_0x0114:
            r14 = r8[r13]
            r40 = r3
            r41 = r4
            long r3 = ~r14
            r16 = 7
            long r3 = r3 << r16
            long r3 = r3 & r14
            r26 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r3 = r3 & r26
            int r3 = (r3 > r26 ? 1 : (r3 == r26 ? 0 : -1))
            if (r3 == 0) goto L_0x0167
            int r3 = r13 - r12
            int r3 = ~r3
            int r3 = r3 >>> 31
            r4 = 8
            int r3 = 8 - r3
            r4 = r19
        L_0x0136:
            if (r4 >= r3) goto L_0x015e
            r23 = 255(0xff, double:1.26E-321)
            long r42 = r14 & r23
            r17 = 128(0x80, double:6.32E-322)
            int r42 = (r42 > r17 ? 1 : (r42 == r17 ? 0 : -1))
            if (r42 >= 0) goto L_0x0152
            int r22 = r13 << 3
            int r22 = r22 + r4
            r42 = r8
            r8 = r11[r22]
            r5.DxDJysLV5r(r8)
            r8 = 8
            r22 = 1
            goto L_0x0156
        L_0x0152:
            r42 = r8
            r8 = 8
        L_0x0156:
            long r14 = r14 >> r8
            r20 = 1
            int r4 = r4 + 1
            r8 = r42
            goto L_0x0136
        L_0x015e:
            r42 = r8
            r8 = 8
            r20 = 1
            if (r3 != r8) goto L_0x0192
            goto L_0x016b
        L_0x0167:
            r42 = r8
            r20 = 1
        L_0x016b:
            if (r13 == r12) goto L_0x0192
            int r13 = r13 + 1
            r3 = r40
            r4 = r41
            r8 = r42
            goto L_0x0114
        L_0x0176:
            r40 = r3
            r41 = r4
            goto L_0x01a1
        L_0x017b:
            r40 = r3
            r41 = r4
            r36 = r15
            r5.DxDJysLV5r(r8)
            r22 = 1
            goto L_0x0192
        L_0x0187:
            r40 = r3
            r41 = r4
            r36 = r15
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r3 = r0.statesToReread
            r3.Wja3o2vx62(r13)
        L_0x0192:
            r3 = 8
            goto L_0x01a4
        L_0x0195:
            r40 = r3
            r41 = r4
            r34 = r8
            r38 = r11
            r35 = r13
            r37 = r14
        L_0x01a1:
            r36 = r15
            goto L_0x0192
        L_0x01a4:
            long r9 = r9 >> r3
            r4 = 1
            int r2 = r2 + r4
            r8 = r34
            r13 = r35
            r15 = r36
            r14 = r37
            r11 = r38
            r3 = r40
            r4 = r41
            goto L_0x00b9
        L_0x01b7:
            r40 = r3
            r41 = r4
            r34 = r8
            r38 = r11
            r35 = r13
            r37 = r14
            r36 = r15
            r3 = 8
            r4 = 1
            if (r1 != r3) goto L_0x0205
            goto L_0x01da
        L_0x01cb:
            r40 = r3
            r41 = r4
            r34 = r8
            r38 = r11
            r35 = r13
            r37 = r14
            r36 = r15
            r4 = 1
        L_0x01da:
            if (r7 == r6) goto L_0x0205
            int r7 = r7 + r4
            r2 = r32
            r1 = r33
            r8 = r34
            r13 = r35
            r15 = r36
            r14 = r37
            r11 = r38
            r3 = r40
            r4 = r41
            goto L_0x0097
        L_0x01f1:
            r32 = r2
            r40 = r3
            r41 = r4
            r29 = r7
            r34 = r8
            r30 = r9
            r31 = r10
            r38 = r11
            r37 = r14
            r36 = r15
        L_0x0205:
            r2 = r40
            goto L_0x02be
        L_0x0209:
            r32 = r2
            r40 = r3
            r41 = r4
            r28 = r6
            r29 = r7
            r34 = r8
            r30 = r9
            r31 = r10
            r38 = r11
            r37 = r14
            r36 = r15
            androidx.compose.runtime.SJowARcXwM r1 = (androidx.compose.runtime.SJowARcXwM) r1
            r2 = r40
            java.lang.Object r3 = r2.get(r1)
            oOOO0O0O.o00oO0o.oo0o0Oo r4 = r1.SJowARcXwM()
            if (r4 != 0) goto L_0x022f
            r4 = r29
        L_0x022f:
            oOOO0O0O.o00oO0o.OooOOo0 r6 = r1.OooO0Oo()
            java.lang.Object r6 = r6.SJowARcXwM()
            boolean r3 = r4.HISPj7KHQ7(r6, r3)
            if (r3 != 0) goto L_0x02a3
            oOOO0O0O.OoooOo0.OooO r3 = r41.DxDJysLV5r()
            java.lang.Object r1 = r3.Wja3o2vx62(r1)
            if (r1 == 0) goto L_0x02be
            boolean r3 = r1 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O
            if (r3 == 0) goto L_0x029d
            oOOO0O0O.OoooOo0.OooOO0O r1 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r1
            java.lang.Object[] r3 = r1.Wja3o2vx62
            long[] r1 = r1.HISPj7KHQ7
            int r4 = r1.length
            r6 = 2
            int r4 = r4 - r6
            if (r4 < 0) goto L_0x02be
            r6 = r19
        L_0x0258:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L_0x0298
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r10 = r19
        L_0x0273:
            if (r10 >= r9) goto L_0x0292
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L_0x028c
            int r11 = r6 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r5.DxDJysLV5r(r11)
            r11 = 8
            r22 = 1
            goto L_0x028e
        L_0x028c:
            r11 = 8
        L_0x028e:
            long r7 = r7 >> r11
            r12 = 1
            int r10 = r10 + r12
            goto L_0x0273
        L_0x0292:
            r11 = 8
            r12 = 1
            if (r9 != r11) goto L_0x02be
            goto L_0x0299
        L_0x0298:
            r12 = 1
        L_0x0299:
            if (r6 == r4) goto L_0x02be
            int r6 = r6 + r12
            goto L_0x0258
        L_0x029d:
            r5.DxDJysLV5r(r1)
            r22 = 1
            goto L_0x02be
        L_0x02a3:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r3 = r0.statesToReread
            r3.Wja3o2vx62(r1)
            goto L_0x02be
        L_0x02a9:
            r32 = r2
            r2 = r3
            r41 = r4
            r28 = r6
            r29 = r7
            r34 = r8
            r30 = r9
            r31 = r10
            r38 = r11
            r37 = r14
            r36 = r15
        L_0x02be:
            oOOO0O0O.OoooOo0.OooO r1 = r41.DxDJysLV5r()
            r3 = r36
            java.lang.Object r1 = r1.Wja3o2vx62(r3)
            if (r1 == 0) goto L_0x0325
            boolean r3 = r1 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O
            if (r3 == 0) goto L_0x0320
            oOOO0O0O.OoooOo0.OooOO0O r1 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r1
            java.lang.Object[] r3 = r1.Wja3o2vx62
            long[] r1 = r1.HISPj7KHQ7
            int r4 = r1.length
            r6 = 2
            int r4 = r4 - r6
            if (r4 < 0) goto L_0x0325
            r6 = r19
        L_0x02db:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L_0x031b
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r10 = r19
        L_0x02f6:
            if (r10 >= r9) goto L_0x0315
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L_0x030f
            int r11 = r6 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r5.DxDJysLV5r(r11)
            r11 = 8
            r22 = 1
            goto L_0x0311
        L_0x030f:
            r11 = 8
        L_0x0311:
            long r7 = r7 >> r11
            r12 = 1
            int r10 = r10 + r12
            goto L_0x02f6
        L_0x0315:
            r11 = 8
            r12 = 1
            if (r9 != r11) goto L_0x0325
            goto L_0x031c
        L_0x031b:
            r12 = 1
        L_0x031c:
            if (r6 == r4) goto L_0x0325
            int r6 = r6 + r12
            goto L_0x02db
        L_0x0320:
            r5.DxDJysLV5r(r1)
            r22 = 1
        L_0x0325:
            r1 = 8
            goto L_0x033e
        L_0x0328:
            r25 = r1
        L_0x032a:
            r32 = r2
            r2 = r3
            r41 = r4
            r28 = r6
            r29 = r7
            r34 = r8
            r30 = r9
            r31 = r10
            r38 = r11
            r37 = r14
            goto L_0x0325
        L_0x033e:
            long r11 = r38 >> r1
            r3 = 1
            int r10 = r31 + 1
            r3 = r2
            r1 = r25
            r6 = r28
            r7 = r29
            r9 = r30
            r2 = r32
            r8 = r34
            r14 = r37
            r4 = r41
            r13 = 7
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L_0x0046
        L_0x035c:
            r25 = r1
            r32 = r2
            r2 = r3
            r41 = r4
            r28 = r6
            r29 = r7
            r34 = r8
            r37 = r14
            r1 = 8
            r3 = 1
            if (r9 != r1) goto L_0x066d
            r10 = r45
            r1 = r37
            goto L_0x0386
        L_0x0375:
            r25 = r1
            r32 = r2
            r2 = r3
            r41 = r4
            r28 = r6
            r29 = r7
            r34 = r8
            r3 = 1
            r10 = r45
            r1 = r14
        L_0x0386:
            if (r1 == r10) goto L_0x066d
            int r14 = r1 + 1
            r3 = r2
            r1 = r25
            r6 = r28
            r7 = r29
            r2 = r32
            r8 = r34
            r4 = r41
            r13 = 7
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L_0x002f
        L_0x039f:
            r22 = r19
            goto L_0x066d
        L_0x03a3:
            r32 = r2
            r2 = r3
            r41 = r4
            r29 = r7
            r34 = r8
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r22 = r19
        L_0x03b4:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x066d
            java.lang.Object r3 = r1.next()
            boolean r4 = r3 instanceof oOOO0O0O.o000000.C1075OooOOoo
            if (r4 == 0) goto L_0x03d3
            r4 = r3
            oOOO0O0O.o000000.OooOOoo r4 = (oOOO0O0O.o000000.C1075OooOOoo) r4
            r6 = 2
            boolean r4 = r4.eyd3OXAZgV(r6)
            if (r4 != 0) goto L_0x03d3
            r45 = r1
            r1 = r2
            r15 = r34
            goto L_0x0666
        L_0x03d3:
            r4 = r32
            boolean r6 = r4.eyd3OXAZgV(r3)
            if (r6 == 0) goto L_0x05f6
            oOOO0O0O.OoooOo0.OooO r6 = r4.DxDJysLV5r()
            java.lang.Object r6 = r6.Wja3o2vx62(r3)
            if (r6 == 0) goto L_0x05f6
            boolean r7 = r6 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O
            if (r7 == 0) goto L_0x0562
            oOOO0O0O.OoooOo0.OooOO0O r6 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r6
            java.lang.Object[] r7 = r6.Wja3o2vx62
            long[] r6 = r6.HISPj7KHQ7
            int r8 = r6.length
            r9 = 2
            int r8 = r8 - r9
            if (r8 < 0) goto L_0x0554
            r9 = r19
        L_0x03f6:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L_0x0532
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r13 = r19
        L_0x0411:
            if (r13 >= r12) goto L_0x051a
            r14 = 255(0xff, double:1.26E-321)
            long r30 = r10 & r14
            r14 = 128(0x80, double:6.32E-322)
            int r25 = (r30 > r14 ? 1 : (r30 == r14 ? 0 : -1))
            if (r25 >= 0) goto L_0x04f4
            int r14 = r9 << 3
            int r14 = r14 + r13
            r14 = r7[r14]
            androidx.compose.runtime.SJowARcXwM r14 = (androidx.compose.runtime.SJowARcXwM) r14
            r15 = r34
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r14, r15)
            r45 = r1
            java.lang.Object r1 = r2.get(r14)
            oOOO0O0O.o00oO0o.oo0o0Oo r25 = r14.SJowARcXwM()
            r32 = r4
            if (r25 != 0) goto L_0x043a
            r4 = r29
            goto L_0x043c
        L_0x043a:
            r4 = r25
        L_0x043c:
            oOOO0O0O.o00oO0o.OooOOo0 r25 = r14.OooO0Oo()
            r28 = r6
            java.lang.Object r6 = r25.SJowARcXwM()
            boolean r1 = r4.HISPj7KHQ7(r6, r1)
            if (r1 != 0) goto L_0x04e4
            oOOO0O0O.OoooOo0.OooO r1 = r41.DxDJysLV5r()
            java.lang.Object r1 = r1.Wja3o2vx62(r14)
            if (r1 == 0) goto L_0x04cd
            boolean r4 = r1 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O
            if (r4 == 0) goto L_0x04d6
            oOOO0O0O.OoooOo0.OooOO0O r1 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r1
            java.lang.Object[] r4 = r1.Wja3o2vx62
            long[] r1 = r1.HISPj7KHQ7
            int r6 = r1.length
            r14 = 2
            int r6 = r6 - r14
            if (r6 < 0) goto L_0x04cd
            r40 = r2
            r25 = r3
            r14 = r19
        L_0x046b:
            r2 = r1[r14]
            r30 = r7
            r31 = r8
            long r7 = ~r2
            r16 = 7
            long r7 = r7 << r16
            long r7 = r7 & r2
            r26 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r26
            int r7 = (r7 > r26 ? 1 : (r7 == r26 ? 0 : -1))
            if (r7 == 0) goto L_0x04be
            int r7 = r14 - r6
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r8 = r19
        L_0x048d:
            if (r8 >= r7) goto L_0x04b5
            r23 = 255(0xff, double:1.26E-321)
            long r33 = r2 & r23
            r17 = 128(0x80, double:6.32E-322)
            int r33 = (r33 > r17 ? 1 : (r33 == r17 ? 0 : -1))
            if (r33 >= 0) goto L_0x04a9
            int r22 = r14 << 3
            int r22 = r22 + r8
            r33 = r1
            r1 = r4[r22]
            r5.DxDJysLV5r(r1)
            r1 = 8
            r22 = 1
            goto L_0x04ad
        L_0x04a9:
            r33 = r1
            r1 = 8
        L_0x04ad:
            long r2 = r2 >> r1
            r20 = 1
            int r8 = r8 + 1
            r1 = r33
            goto L_0x048d
        L_0x04b5:
            r33 = r1
            r1 = 8
            r20 = 1
            if (r7 != r1) goto L_0x04f1
            goto L_0x04c2
        L_0x04be:
            r33 = r1
            r20 = 1
        L_0x04c2:
            if (r14 == r6) goto L_0x04f1
            int r14 = r14 + 1
            r7 = r30
            r8 = r31
            r1 = r33
            goto L_0x046b
        L_0x04cd:
            r40 = r2
            r25 = r3
            r30 = r7
            r31 = r8
            goto L_0x04f1
        L_0x04d6:
            r40 = r2
            r25 = r3
            r30 = r7
            r31 = r8
            r5.DxDJysLV5r(r1)
            r22 = 1
            goto L_0x04f1
        L_0x04e4:
            r40 = r2
            r25 = r3
            r30 = r7
            r31 = r8
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r1 = r0.statesToReread
            r1.Wja3o2vx62(r14)
        L_0x04f1:
            r1 = 8
            goto L_0x0505
        L_0x04f4:
            r45 = r1
            r40 = r2
            r25 = r3
            r32 = r4
            r28 = r6
            r30 = r7
            r31 = r8
            r15 = r34
            goto L_0x04f1
        L_0x0505:
            long r10 = r10 >> r1
            r2 = 1
            int r13 = r13 + r2
            r1 = r45
            r34 = r15
            r3 = r25
            r6 = r28
            r7 = r30
            r8 = r31
            r4 = r32
            r2 = r40
            goto L_0x0411
        L_0x051a:
            r45 = r1
            r40 = r2
            r25 = r3
            r32 = r4
            r28 = r6
            r30 = r7
            r31 = r8
            r15 = r34
            r1 = 8
            r2 = 1
            if (r12 != r1) goto L_0x055e
            r8 = r31
            goto L_0x0541
        L_0x0532:
            r45 = r1
            r40 = r2
            r25 = r3
            r32 = r4
            r28 = r6
            r30 = r7
            r15 = r34
            r2 = 1
        L_0x0541:
            if (r9 == r8) goto L_0x055e
            int r9 = r9 + r2
            r1 = r45
            r34 = r15
            r3 = r25
            r6 = r28
            r7 = r30
            r4 = r32
            r2 = r40
            goto L_0x03f6
        L_0x0554:
            r45 = r1
            r40 = r2
            r25 = r3
            r32 = r4
            r15 = r34
        L_0x055e:
            r1 = r40
            goto L_0x05ff
        L_0x0562:
            r45 = r1
            r40 = r2
            r25 = r3
            r32 = r4
            r15 = r34
            androidx.compose.runtime.SJowARcXwM r6 = (androidx.compose.runtime.SJowARcXwM) r6
            r1 = r40
            java.lang.Object r2 = r1.get(r6)
            oOOO0O0O.o00oO0o.oo0o0Oo r3 = r6.SJowARcXwM()
            if (r3 != 0) goto L_0x057c
            r3 = r29
        L_0x057c:
            oOOO0O0O.o00oO0o.OooOOo0 r4 = r6.OooO0Oo()
            java.lang.Object r4 = r4.SJowARcXwM()
            boolean r2 = r3.HISPj7KHQ7(r4, r2)
            if (r2 != 0) goto L_0x05f0
            oOOO0O0O.OoooOo0.OooO r2 = r41.DxDJysLV5r()
            java.lang.Object r2 = r2.Wja3o2vx62(r6)
            if (r2 == 0) goto L_0x05ff
            boolean r3 = r2 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O
            if (r3 == 0) goto L_0x05ea
            oOOO0O0O.OoooOo0.OooOO0O r2 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r2
            java.lang.Object[] r3 = r2.Wja3o2vx62
            long[] r2 = r2.HISPj7KHQ7
            int r4 = r2.length
            r6 = 2
            int r4 = r4 - r6
            if (r4 < 0) goto L_0x05ff
            r6 = r19
        L_0x05a5:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L_0x05e5
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r10 = r19
        L_0x05c0:
            if (r10 >= r9) goto L_0x05df
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L_0x05d9
            int r11 = r6 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r5.DxDJysLV5r(r11)
            r11 = 8
            r22 = 1
            goto L_0x05db
        L_0x05d9:
            r11 = 8
        L_0x05db:
            long r7 = r7 >> r11
            r12 = 1
            int r10 = r10 + r12
            goto L_0x05c0
        L_0x05df:
            r11 = 8
            r12 = 1
            if (r9 != r11) goto L_0x05ff
            goto L_0x05e6
        L_0x05e5:
            r12 = 1
        L_0x05e6:
            if (r6 == r4) goto L_0x05ff
            int r6 = r6 + r12
            goto L_0x05a5
        L_0x05ea:
            r5.DxDJysLV5r(r2)
            r22 = 1
            goto L_0x05ff
        L_0x05f0:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r2 = r0.statesToReread
            r2.Wja3o2vx62(r6)
            goto L_0x05ff
        L_0x05f6:
            r45 = r1
            r1 = r2
            r25 = r3
            r32 = r4
            r15 = r34
        L_0x05ff:
            oOOO0O0O.OoooOo0.OooO r2 = r41.DxDJysLV5r()
            r3 = r25
            java.lang.Object r2 = r2.Wja3o2vx62(r3)
            if (r2 == 0) goto L_0x0666
            boolean r3 = r2 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O
            if (r3 == 0) goto L_0x0661
            oOOO0O0O.OoooOo0.OooOO0O r2 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r2
            java.lang.Object[] r3 = r2.Wja3o2vx62
            long[] r2 = r2.HISPj7KHQ7
            int r4 = r2.length
            r6 = 2
            int r4 = r4 - r6
            if (r4 < 0) goto L_0x0666
            r6 = r19
        L_0x061c:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L_0x065c
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r10 = r19
        L_0x0637:
            if (r10 >= r9) goto L_0x0656
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.32E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L_0x0650
            int r11 = r6 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            r5.DxDJysLV5r(r11)
            r11 = 8
            r22 = 1
            goto L_0x0652
        L_0x0650:
            r11 = 8
        L_0x0652:
            long r7 = r7 >> r11
            r12 = 1
            int r10 = r10 + r12
            goto L_0x0637
        L_0x0656:
            r11 = 8
            r12 = 1
            if (r9 != r11) goto L_0x0666
            goto L_0x065d
        L_0x065c:
            r12 = 1
        L_0x065d:
            if (r6 == r4) goto L_0x0666
            int r6 = r6 + r12
            goto L_0x061c
        L_0x0661:
            r5.DxDJysLV5r(r2)
            r22 = 1
        L_0x0666:
            r2 = r1
            r34 = r15
            r1 = r45
            goto L_0x03b4
        L_0x066d:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r1 = r0.statesToReread
            boolean r1 = r1.OooO0oO()
            if (r1 == 0) goto L_0x0765
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r1 = r0.statesToReread
            int r2 = r1.OooO0Oo()
            if (r2 <= 0) goto L_0x0760
            java.lang.Object[] r1 = r1.OooO0OO()
            r3 = r19
        L_0x0683:
            r4 = r1[r3]
            androidx.compose.runtime.SJowARcXwM r4 = (androidx.compose.runtime.SJowARcXwM) r4
            oOOO0O0O.OoooOo0.OooO r5 = r0.scopeToValues
            oOOO0O0O.o000000.SJowARcXwM r6 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO0()
            int r6 = r6.R7N8DF4OVS()
            oOOO0O0O.o0ooOO0.R7N8DF4OVS r7 = r0.valueToScopes
            oOOO0O0O.OoooOo0.OooO r7 = r7.DxDJysLV5r()
            java.lang.Object r7 = r7.Wja3o2vx62(r4)
            if (r7 == 0) goto L_0x0748
            boolean r8 = r7 instanceof oOOO0O0O.OoooOo0.C0781OooOO0O
            if (r8 == 0) goto L_0x0723
            oOOO0O0O.OoooOo0.OooOO0O r7 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r7
            java.lang.Object[] r8 = r7.Wja3o2vx62
            long[] r7 = r7.HISPj7KHQ7
            int r9 = r7.length
            r10 = 2
            int r9 = r9 - r10
            if (r9 < 0) goto L_0x0748
            r11 = r19
        L_0x06ae:
            r12 = r7[r11]
            long r14 = ~r12
            r16 = 7
            long r14 = r14 << r16
            long r14 = r14 & r12
            r25 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r25
            int r14 = (r14 > r25 ? 1 : (r14 == r25 ? 0 : -1))
            if (r14 == 0) goto L_0x0711
            int r14 = r11 - r9
            int r14 = ~r14
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r15 = r19
        L_0x06cc:
            if (r15 >= r14) goto L_0x0705
            r23 = 255(0xff, double:1.26E-321)
            long r27 = r12 & r23
            r17 = 128(0x80, double:6.32E-322)
            int r21 = (r27 > r17 ? 1 : (r27 == r17 ? 0 : -1))
            if (r21 >= 0) goto L_0x06fb
            int r21 = r11 << 3
            int r21 = r21 + r15
            r10 = r8[r21]
            java.lang.Object r21 = r5.Wja3o2vx62(r10)
            oOOO0O0O.OoooOo0.OooO0oO r21 = (oOOO0O0O.OoooOo0.C0778OooO0oO) r21
            r27 = r1
            if (r21 != 0) goto L_0x06f3
            oOOO0O0O.OoooOo0.OooO0oO r1 = new oOOO0O0O.OoooOo0.OooO0oO
            r1.<init>()
            r5.OooO00o(r10, r1)
            kotlin.Unit r21 = kotlin.Unit.INSTANCE
            goto L_0x06f5
        L_0x06f3:
            r1 = r21
        L_0x06f5:
            r0.OooO0O0(r4, r6, r10, r1)
        L_0x06f8:
            r1 = 8
            goto L_0x06fe
        L_0x06fb:
            r27 = r1
            goto L_0x06f8
        L_0x06fe:
            long r12 = r12 >> r1
            r10 = 1
            int r15 = r15 + r10
            r1 = r27
            r10 = 2
            goto L_0x06cc
        L_0x0705:
            r27 = r1
            r1 = 8
            r10 = 1
            r17 = 128(0x80, double:6.32E-322)
            r23 = 255(0xff, double:1.26E-321)
            if (r14 != r1) goto L_0x0721
            goto L_0x071a
        L_0x0711:
            r27 = r1
            r1 = 8
            r10 = 1
            r17 = 128(0x80, double:6.32E-322)
            r23 = 255(0xff, double:1.26E-321)
        L_0x071a:
            if (r11 == r9) goto L_0x0721
            int r11 = r11 + r10
            r1 = r27
            r10 = 2
            goto L_0x06ae
        L_0x0721:
            r4 = 1
            goto L_0x0758
        L_0x0723:
            r27 = r1
            r1 = 8
            r16 = 7
            r17 = 128(0x80, double:6.32E-322)
            r23 = 255(0xff, double:1.26E-321)
            r25 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            java.lang.Object r8 = r5.Wja3o2vx62(r7)
            oOOO0O0O.OoooOo0.OooO0oO r8 = (oOOO0O0O.OoooOo0.C0778OooO0oO) r8
            if (r8 != 0) goto L_0x0744
            oOOO0O0O.OoooOo0.OooO0oO r8 = new oOOO0O0O.OoooOo0.OooO0oO
            r8.<init>()
            r5.OooO00o(r7, r8)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
        L_0x0744:
            r0.OooO0O0(r4, r6, r7, r8)
            goto L_0x0721
        L_0x0748:
            r27 = r1
            r1 = 8
            r16 = 7
            r17 = 128(0x80, double:6.32E-322)
            r23 = 255(0xff, double:1.26E-321)
            r25 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L_0x0721
        L_0x0758:
            int r3 = r3 + r4
            if (r3 < r2) goto L_0x075c
            goto L_0x0760
        L_0x075c:
            r1 = r27
            goto L_0x0683
        L_0x0760:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r1 = r0.statesToReread
            r1.SJowARcXwM()
        L_0x0765:
            return r22
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000000.C1071OooOO0o.OyIbF7L6XB(java.util.Set):boolean");
    }

    public final boolean R7N8DF4OVS() {
        return this.scopeToValues.BsUTWEAMAI != 0;
    }

    public final void SJowARcXwM(Object obj, Function1 function1, Function0 function0) {
        long[] jArr;
        long[] jArr2;
        int i;
        Object obj2 = obj;
        Object obj3 = this.currentScope;
        C0778OooO0oO oooO0oO = this.currentScopeReads;
        int i2 = this.currentToken;
        this.currentScope = obj2;
        this.currentScopeReads = (C0778OooO0oO) this.scopeToValues.Wja3o2vx62(obj2);
        if (this.currentToken == -1) {
            this.currentToken = eyd3OXAZgV.OooOOO0().R7N8DF4OVS();
        }
        C3014OooOOo oooOOo = this.derivedStateObserver;
        BsUTWEAMAI Wja3o2vx62 = o0O0O00.Wja3o2vx62();
        try {
            Wja3o2vx62.Wja3o2vx62(oooOOo);
            C4651Wja3o2vx62.Oooo(function0, function1);
            Wja3o2vx62.OooOO0o(Wja3o2vx62.OooO0Oo() - 1);
            Object obj4 = this.currentScope;
            C8255OooO0o0.OooOO0(obj4);
            int i3 = this.currentToken;
            C0778OooO0oO oooO0oO2 = this.currentScopeReads;
            if (oooO0oO2 != null) {
                long[] jArr3 = oooO0oO2.HISPj7KHQ7;
                int length = jArr3.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr3[i4];
                        if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    int i8 = (i4 << 3) + i7;
                                    Object obj5 = oooO0oO2.Wja3o2vx62[i8];
                                    jArr2 = jArr3;
                                    boolean z = oooO0oO2.eyd3OXAZgV[i8] != i3;
                                    if (z) {
                                        OooO0OO(obj4, obj5);
                                    }
                                    if (z) {
                                        oooO0oO2.BsUTWEAMAI(i8);
                                    }
                                    i = 8;
                                } else {
                                    jArr2 = jArr3;
                                    i = i5;
                                }
                                j >>= i;
                                i7++;
                                i5 = i;
                                jArr3 = jArr2;
                            }
                            jArr = jArr3;
                            if (i6 != i5) {
                                break;
                            }
                        } else {
                            jArr = jArr3;
                        }
                        if (i4 == length) {
                            break;
                        }
                        i4++;
                        jArr3 = jArr;
                    }
                }
            }
            this.currentScope = obj3;
            this.currentScopeReads = oooO0oO;
            this.currentToken = i2;
        } catch (Throwable th) {
            Wja3o2vx62.OooOO0o(Wja3o2vx62.OooO0Oo() - 1);
            throw th;
        }
    }

    public final void cWbN6pumKk() {
        C0781OooOO0O oooOO0O = this.invalidated;
        Function1<Object, Unit> function1 = this.onChanged;
        Object[] objArr = oooOO0O.Wja3o2vx62;
        long[] jArr = oooOO0O.HISPj7KHQ7;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & -9187201950435737472L) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            function1.invoke(objArr[(i << 3) + i3]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        oooOO0O.BsUTWEAMAI();
    }

    public final void eyd3OXAZgV() {
        this.valueToScopes.Wja3o2vx62();
        this.scopeToValues.eyd3OXAZgV();
        this.dependencyToDerivedStates.Wja3o2vx62();
        this.recordedDerivedStateValues.clear();
    }
}
