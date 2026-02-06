package androidx.compose.runtime;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3013OooOOOo;
import oOOO0O0O.o00oO0o.C3035Oooo0o0;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", l = {574, 585}, m = "invokeSuspend")
final class Recomposer$runRecomposeAndApplyChanges$2 extends SuspendLambda implements Function3<C8365OooOo0, Oooo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ C0347OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeAndApplyChanges$2(C0347OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Recomposer$runRecomposeAndApplyChanges$2> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.this$0 = oooO0o0;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$clearRecompositionState(C0347OooO0o0 oooO0o0, List<C3013OooOOOo> list, List<C3035Oooo0o0> list2, List<C3013OooOOOo> list3, C0781OooOO0O oooOO0O, C0781OooOO0O oooOO0O2, C0781OooOO0O oooOO0O3, C0781OooOO0O oooOO0O4) {
        C0347OooO0o0 oooO0o02 = oooO0o0;
        C0781OooOO0O oooOO0O5 = oooOO0O;
        C0781OooOO0O oooOO0O6 = oooOO0O2;
        C0781OooOO0O oooOO0O7 = oooOO0O4;
        synchronized (oooO0o0.stateLock) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i = 0; i < size; i++) {
                    C3005OooO0oO oooO0oO = (C3005OooO0oO) list3.get(i);
                    oooO0oO.R7N8DF4OVS();
                    oooO0o02.Ooooo00(oooO0oO);
                }
                List<C3013OooOOOo> list4 = list3;
                list3.clear();
                Object[] objArr = oooOO0O5.Wja3o2vx62;
                long[] jArr = oooOO0O5.HISPj7KHQ7;
                int length = jArr.length - 2;
                long j = -9187201950435737472L;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        long[] jArr2 = jArr;
                        if ((((~j2) << 7) & j2 & j) != j) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j2 & 255) < 128) {
                                    C3005OooO0oO oooO0oO2 = (C3005OooO0oO) ((C3013OooOOOo) objArr[(i2 << 3) + i4]);
                                    oooO0oO2.R7N8DF4OVS();
                                    oooO0o02.Ooooo00(oooO0oO2);
                                }
                                j2 >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        }
                        i2++;
                        jArr = jArr2;
                        j = -9187201950435737472L;
                    }
                }
                oooOO0O.BsUTWEAMAI();
                Object[] objArr2 = oooOO0O6.Wja3o2vx62;
                long[] jArr3 = oooOO0O6.HISPj7KHQ7;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i5 = 0;
                    while (true) {
                        long j3 = jArr3[i5];
                        if ((((~j3) << 7) & j3 & -9187201950435737472L) != -9187201950435737472L) {
                            int i6 = 8 - ((~(i5 - length2)) >>> 31);
                            for (int i7 = 0; i7 < i6; i7++) {
                                if ((j3 & 255) < 128) {
                                    ((C3005OooO0oO) ((C3013OooOOOo) objArr2[(i5 << 3) + i7])).OooO0OO();
                                }
                                j3 >>= 8;
                            }
                            if (i6 != 8) {
                                break;
                            }
                        }
                        if (i5 == length2) {
                            break;
                        }
                        i5++;
                    }
                }
                oooOO0O2.BsUTWEAMAI();
                oooOO0O3.BsUTWEAMAI();
                Object[] objArr3 = oooOO0O7.Wja3o2vx62;
                long[] jArr4 = oooOO0O7.HISPj7KHQ7;
                int length3 = jArr4.length - 2;
                if (length3 >= 0) {
                    int i8 = 0;
                    while (true) {
                        long j4 = jArr4[i8];
                        if ((((~j4) << 7) & j4 & -9187201950435737472L) != -9187201950435737472L) {
                            int i9 = 8 - ((~(i8 - length3)) >>> 31);
                            for (int i10 = 0; i10 < i9; i10++) {
                                if ((j4 & 255) < 128) {
                                    C3005OooO0oO oooO0oO3 = (C3005OooO0oO) ((C3013OooOOOo) objArr3[(i8 << 3) + i10]);
                                    oooO0oO3.R7N8DF4OVS();
                                    oooO0o02.Ooooo00(oooO0oO3);
                                }
                                j4 >>= 8;
                            }
                            if (i9 != 8) {
                                break;
                            }
                        }
                        if (i8 == length3) {
                            break;
                        }
                        i8++;
                    }
                }
                oooOO0O4.BsUTWEAMAI();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$fillToInsert(List<C3035Oooo0o0> list, C0347OooO0o0 oooO0o0) {
        list.clear();
        synchronized (oooO0o0.stateLock) {
            try {
                List OooOOO = oooO0o0.compositionValuesAwaitingInsert;
                int size = OooOOO.size();
                for (int i = 0; i < size; i++) {
                    list.add((C3035Oooo0o0) OooOOO.get(i));
                }
                oooO0o0.compositionValuesAwaitingInsert.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x013b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            r25 = this;
            r0 = r25
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0087
            if (r2 == r4) goto L_0x0056
            if (r2 != r3) goto L_0x004e
            java.lang.Object r2 = r0.L$8
            oOOO0O0O.OoooOo0.OooOO0O r2 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r2
            java.lang.Object r5 = r0.L$7
            java.util.Set r5 = (java.util.Set) r5
            java.lang.Object r6 = r0.L$6
            oOOO0O0O.OoooOo0.OooOO0O r6 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r6
            java.lang.Object r7 = r0.L$5
            oOOO0O0O.OoooOo0.OooOO0O r7 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r7
            java.lang.Object r8 = r0.L$4
            oOOO0O0O.OoooOo0.OooOO0O r8 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r8
            java.lang.Object r9 = r0.L$3
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r0.L$2
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r0.L$1
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r0.L$0
            oOOO0O0O.o00oO0o.Oooo0 r12 = (oOOO0O0O.o00oO0o.Oooo0) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r26)
            r21 = r10
            r10 = r1
            r1 = r8
            r8 = r3
            r3 = r6
            r6 = r21
            r22 = r12
            r12 = r2
            r2 = r22
            r23 = r11
            r11 = r5
            r5 = r23
            r24 = r9
            r9 = r7
            r7 = r24
            goto L_0x0144
        L_0x004e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0056:
            java.lang.Object r2 = r0.L$8
            oOOO0O0O.OoooOo0.OooOO0O r2 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r2
            java.lang.Object r5 = r0.L$7
            java.util.Set r5 = (java.util.Set) r5
            java.lang.Object r6 = r0.L$6
            oOOO0O0O.OoooOo0.OooOO0O r6 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r6
            java.lang.Object r7 = r0.L$5
            oOOO0O0O.OoooOo0.OooOO0O r7 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r7
            java.lang.Object r8 = r0.L$4
            oOOO0O0O.OoooOo0.OooOO0O r8 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r8
            java.lang.Object r9 = r0.L$3
            java.util.List r9 = (java.util.List) r9
            java.lang.Object r10 = r0.L$2
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r0.L$1
            java.util.List r11 = (java.util.List) r11
            java.lang.Object r12 = r0.L$0
            oOOO0O0O.o00oO0o.Oooo0 r12 = (oOOO0O0O.o00oO0o.Oooo0) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r26)
            r13 = r9
            r14 = r10
            r15 = r11
            r9 = r5
            r10 = r6
            r11 = r7
            r7 = r2
            r2 = r12
            r12 = r8
            goto L_0x00e7
        L_0x0087:
            kotlin.Wja3o2vx62.Wja3o2vx62(r26)
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.o00oO0o.Oooo0 r2 = (oOOO0O0O.o00oO0o.Oooo0) r2
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r8 = oOOO0O0O.OoooOo0.C0788OooOOo0.HISPj7KHQ7
            oOOO0O0O.OoooOo0.OooOO0O r8 = new oOOO0O0O.OoooOo0.OooOO0O
            r8.<init>()
            oOOO0O0O.OoooOo0.OooOO0O r9 = new oOOO0O0O.OoooOo0.OooOO0O
            r9.<init>()
            oOOO0O0O.OoooOo0.OooOO0O r10 = new oOOO0O0O.OoooOo0.OooOO0O
            r10.<init>()
            androidx.compose.runtime.collection.HISPj7KHQ7 r11 = new androidx.compose.runtime.collection.HISPj7KHQ7
            r11.<init>(r10)
            oOOO0O0O.OoooOo0.OooOO0O r12 = new oOOO0O0O.OoooOo0.OooOO0O
            r12.<init>()
        L_0x00b8:
            androidx.compose.runtime.OooO0o0 r13 = r0.this$0
            boolean r13 = androidx.compose.runtime.C0347OooO0o0.OooOo0(r13)
            if (r13 == 0) goto L_0x0168
            androidx.compose.runtime.OooO0o0 r13 = r0.this$0
            r0.L$0 = r2
            r0.L$1 = r5
            r0.L$2 = r6
            r0.L$3 = r7
            r0.L$4 = r8
            r0.L$5 = r9
            r0.L$6 = r10
            r0.L$7 = r11
            r0.L$8 = r12
            r0.label = r4
            java.lang.Object r13 = androidx.compose.runtime.C0347OooO0o0.OooO(r13, r0)
            if (r13 != r1) goto L_0x00dd
            return r1
        L_0x00dd:
            r15 = r5
            r14 = r6
            r13 = r7
            r7 = r12
            r12 = r8
            r21 = r11
            r11 = r9
            r9 = r21
        L_0x00e7:
            androidx.compose.runtime.OooO0o0 r5 = r0.this$0
            boolean r5 = androidx.compose.runtime.C0347OooO0o0.OooOoo(r5)
            if (r5 == 0) goto L_0x0153
            androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2$1 r8 = new androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2$1
            androidx.compose.runtime.OooO0o0 r6 = r0.this$0
            r5 = r8
            r26 = r7
            r7 = r10
            r4 = r8
            r8 = r26
            r16 = r9
            r9 = r15
            r3 = r10
            r10 = r14
            r17 = r11
            r11 = r12
            r18 = r1
            r1 = r12
            r12 = r13
            r19 = r4
            r4 = r13
            r13 = r17
            r20 = r3
            r3 = r14
            r14 = r16
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0.L$0 = r2
            r0.L$1 = r15
            r0.L$2 = r3
            r0.L$3 = r4
            r0.L$4 = r1
            r7 = r17
            r0.L$5 = r7
            r6 = r20
            r0.L$6 = r6
            r5 = r16
            r0.L$7 = r5
            r12 = r26
            r0.L$8 = r12
            r8 = 2
            r0.label = r8
            r9 = r19
            java.lang.Object r9 = r2.o0Oo0oo(r9, r0)
            r10 = r18
            if (r9 != r10) goto L_0x013b
            return r10
        L_0x013b:
            r11 = r5
            r9 = r7
            r5 = r15
            r7 = r4
            r21 = r6
            r6 = r3
            r3 = r21
        L_0x0144:
            androidx.compose.runtime.OooO0o0 r4 = r0.this$0
            androidx.compose.runtime.C0347OooO0o0.OooOO0(r4)
            r4 = 1
            r21 = r8
            r8 = r1
            r1 = r10
            r10 = r3
        L_0x014f:
            r3 = r21
            goto L_0x00b8
        L_0x0153:
            r8 = r3
            r5 = r9
            r6 = r10
            r4 = r13
            r3 = r14
            r10 = r1
            r1 = r12
            r12 = r7
            r7 = r11
            r11 = r5
            r9 = r7
            r5 = r15
            r7 = r4
            r4 = 1
            r21 = r8
            r8 = r1
            r1 = r10
            r10 = r6
            r6 = r3
            goto L_0x014f
        L_0x0168:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, Oooo0 oooo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(this.this$0, eyd3oxazgv);
        recomposer$runRecomposeAndApplyChanges$2.L$0 = oooo0;
        return recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(Unit.INSTANCE);
    }
}
