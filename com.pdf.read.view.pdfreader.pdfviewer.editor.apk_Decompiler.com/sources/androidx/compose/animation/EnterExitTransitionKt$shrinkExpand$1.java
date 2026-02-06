package androidx.compose.animation;

import androidx.compose.animation.core.cWbN6pumKk;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;

final class EnterExitTransitionKt$shrinkExpand$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ o00000O $expand;
    final /* synthetic */ String $labelPrefix;
    final /* synthetic */ o00000O $shrink;
    final /* synthetic */ cWbN6pumKk $transition;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionKt$shrinkExpand$1(cWbN6pumKk cwbn6pumkk, o00000O o00000o, o00000O o00000o2, String str) {
        super(3);
        this.$transition = cwbn6pumkk;
        this.$expand = o00000o;
        this.$shrink = o00000o2;
        this.$labelPrefix = str;
    }

    /* renamed from: invoke$lambda-1  reason: not valid java name */
    private static final boolean m13invoke$lambda1(C3036Oooo0oO oooo0oO) {
        return ((Boolean) oooo0oO.getValue()).booleanValue();
    }

    /* renamed from: invoke$lambda-2  reason: not valid java name */
    private static final void m14invoke$lambda2(C3036Oooo0oO oooo0oO, boolean z) {
        oooo0oO.setValue(Boolean.valueOf(z));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: androidx.compose.animation.SJowARcXwM} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v7, resolved type: androidx.compose.animation.SJowARcXwM} */
    /* JADX WARNING: type inference failed for: r3v11 */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0157, code lost:
        if (r3 == oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()) goto L_0x0159;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0153  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x017b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o000000o.OooO0O0 invoke(oOOO0O0O.o000000o.OooO0O0 r13, oOOO0O0O.o00oO0o.C3061cWbN6pumKk r14, int r15) {
        /*
            r12 = this;
            java.lang.String r15 = "$this$composed"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r15)
            androidx.compose.runtime.DxDJysLV5r r14 = (androidx.compose.runtime.DxDJysLV5r) r14
            r15 = -140634085(0xfffffffff79e181b, float:-6.413061E33)
            r14.o0ooOO0(r15)
            androidx.compose.animation.core.cWbN6pumKk r15 = r12.$transition
            r0 = 1157296644(0x44faf204, float:2007.563)
            r14.o0ooOO0(r0)
            boolean r15 = r14.OooO0oO(r15)
            java.lang.Object r1 = r14.OooooOo()
            if (r15 != 0) goto L_0x0025
            java.lang.Object r15 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r1 != r15) goto L_0x0030
        L_0x0025:
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            oOOO0O0O.o00oO0o.Oooo00o r1 = oOOO0O0O.o00oO0o.C3031Oooo00o.o0000Oo
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(r15, r1)
            r14.o000000(r1)
        L_0x0030:
            r15 = 0
            r14.OooOo(r15)
            oOOO0O0O.o00oO0o.Oooo0oO r1 = (oOOO0O0O.o00oO0o.C3036Oooo0oO) r1
            androidx.compose.animation.core.cWbN6pumKk r2 = r12.$transition
            java.lang.Object r2 = r2.cWbN6pumKk()
            androidx.compose.animation.core.cWbN6pumKk r3 = r12.$transition
            java.lang.Object r3 = r3.OooO0OO()
            r4 = 1
            if (r2 != r3) goto L_0x0051
            androidx.compose.animation.core.cWbN6pumKk r2 = r12.$transition
            boolean r2 = r2.OooO0o0()
            if (r2 != 0) goto L_0x0051
            m14invoke$lambda2(r1, r15)
            goto L_0x0064
        L_0x0051:
            oOOO0O0O.o00oO0o.o00000O r2 = r12.$expand
            java.lang.Object r2 = r2.getValue()
            if (r2 != 0) goto L_0x0061
            oOOO0O0O.o00oO0o.o00000O r2 = r12.$shrink
            java.lang.Object r2 = r2.getValue()
            if (r2 == 0) goto L_0x0064
        L_0x0061:
            m14invoke$lambda2(r1, r4)
        L_0x0064:
            boolean r1 = m13invoke$lambda1(r1)
            if (r1 == 0) goto L_0x01c0
            androidx.compose.animation.core.cWbN6pumKk r1 = r12.$transition
            oOOO0O0O.Ooooo00.OooOooO r1 = r1.OooO0O0()
            androidx.compose.animation.EnterExitState r2 = androidx.compose.animation.EnterExitState.PreEnter
            androidx.compose.animation.EnterExitState r3 = androidx.compose.animation.EnterExitState.Visible
            boolean r1 = r1.eyd3OXAZgV(r2, r3)
            oOOO0O0O.o00oO0o.o00000O r2 = r12.$expand
            oOOO0O0O.o00oO0o.o00000O r3 = r12.$shrink
            r5 = 0
            if (r1 == 0) goto L_0x009c
            java.lang.Object r1 = r2.getValue()
            oOOO0O0O.OoooOoo.cWbN6pumKk r1 = (oOOO0O0O.OoooOoo.C0829cWbN6pumKk) r1
            if (r1 == 0) goto L_0x008d
            oOOO0O0O.o000000o.DxDJysLV5r r1 = r1.HISPj7KHQ7()
            if (r1 != 0) goto L_0x00b6
        L_0x008d:
            java.lang.Object r1 = r3.getValue()
            oOOO0O0O.OoooOoo.cWbN6pumKk r1 = (oOOO0O0O.OoooOoo.C0829cWbN6pumKk) r1
            if (r1 == 0) goto L_0x009a
            oOOO0O0O.o000000o.DxDJysLV5r r1 = r1.HISPj7KHQ7()
            goto L_0x00b6
        L_0x009a:
            r1 = r5
            goto L_0x00b6
        L_0x009c:
            java.lang.Object r1 = r3.getValue()
            oOOO0O0O.OoooOoo.cWbN6pumKk r1 = (oOOO0O0O.OoooOoo.C0829cWbN6pumKk) r1
            if (r1 == 0) goto L_0x00aa
            oOOO0O0O.o000000o.DxDJysLV5r r1 = r1.HISPj7KHQ7()
            if (r1 != 0) goto L_0x00b6
        L_0x00aa:
            java.lang.Object r1 = r2.getValue()
            oOOO0O0O.OoooOoo.cWbN6pumKk r1 = (oOOO0O0O.OoooOoo.C0829cWbN6pumKk) r1
            if (r1 == 0) goto L_0x009a
            oOOO0O0O.o000000o.DxDJysLV5r r1 = r1.HISPj7KHQ7()
        L_0x00b6:
            oOOO0O0O.o00oO0o.Oooo0oO r1 = androidx.compose.runtime.BsUTWEAMAI.OyIbF7L6XB(r1, r14)
            androidx.compose.animation.core.cWbN6pumKk r2 = r12.$transition
            oOOO0O0O.Ooooo00.Oooo0 r3 = androidx.compose.animation.core.SJowARcXwM.OooO00o()
            java.lang.String r6 = r12.$labelPrefix
            r7 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
            r14.o0ooOO0(r7)
            java.lang.Object r8 = r14.OooooOo()
            java.lang.Object r9 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r8 != r9) goto L_0x00e6
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r6)
            java.lang.String r6 = " shrink/expand"
            r8.append(r6)
            java.lang.String r8 = r8.toString()
            r14.o000000(r8)
        L_0x00e6:
            r14.OooOo(r15)
            java.lang.String r8 = (java.lang.String) r8
            oOOO0O0O.Ooooo00.OooOoo r2 = androidx.compose.animation.core.BsUTWEAMAI.SJowARcXwM(r2, r3, r8, r14, r15)
            androidx.compose.animation.core.cWbN6pumKk r3 = r12.$transition
            java.lang.Object r3 = r3.cWbN6pumKk()
            androidx.compose.animation.core.cWbN6pumKk r6 = r12.$transition
            java.lang.Object r6 = r6.OooO0OO()
            if (r3 != r6) goto L_0x00fe
            goto L_0x00ff
        L_0x00fe:
            r4 = r15
        L_0x00ff:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r4)
            r4 = -1553214637(0xffffffffa36bd353, float:-1.2784125E-17)
            r14.o00Ooo(r4, r3)
            androidx.compose.animation.core.cWbN6pumKk r3 = r12.$transition
            int r4 = oOOO0O0O.o000Ooo.C1492cWbN6pumKk.HISPj7KHQ7
            oOOO0O0O.Ooooo00.Oooo0 r4 = androidx.compose.animation.core.SJowARcXwM.OyIbF7L6XB()
            java.lang.String r6 = r12.$labelPrefix
            r14.o0ooOO0(r7)
            java.lang.Object r7 = r14.OooooOo()
            java.lang.Object r8 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r7 != r8) goto L_0x0134
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r6)
            java.lang.String r6 = " InterruptionHandlingOffset"
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            r14.o000000(r7)
        L_0x0134:
            r14.OooOo(r15)
            java.lang.String r7 = (java.lang.String) r7
            oOOO0O0O.Ooooo00.OooOoo r8 = androidx.compose.animation.core.BsUTWEAMAI.SJowARcXwM(r3, r4, r7, r14, r15)
            r14.OooOo(r15)
            androidx.compose.animation.core.cWbN6pumKk r3 = r12.$transition
            oOOO0O0O.o00oO0o.o00000O r9 = r12.$expand
            oOOO0O0O.o00oO0o.o00000O r10 = r12.$shrink
            r14.o0ooOO0(r0)
            boolean r0 = r14.OooO0oO(r3)
            java.lang.Object r3 = r14.OooooOo()
            if (r0 != 0) goto L_0x0159
            java.lang.Object r0 = oOOO0O0O.o00oO0o.C3058R7N8DF4OVS.HISPj7KHQ7()
            if (r3 != r0) goto L_0x0164
        L_0x0159:
            androidx.compose.animation.SJowARcXwM r3 = new androidx.compose.animation.SJowARcXwM
            r6 = r3
            r7 = r2
            r11 = r1
            r6.<init>(r7, r8, r9, r10, r11)
            r14.o000000(r3)
        L_0x0164:
            r14.OooOo(r15)
            androidx.compose.animation.SJowARcXwM r3 = (androidx.compose.animation.SJowARcXwM) r3
            androidx.compose.animation.core.cWbN6pumKk r0 = r12.$transition
            java.lang.Object r0 = r0.cWbN6pumKk()
            androidx.compose.animation.core.cWbN6pumKk r2 = r12.$transition
            java.lang.Object r2 = r2.OooO0OO()
            if (r0 != r2) goto L_0x017b
            r3.OooO0Oo(r5)
            goto L_0x0190
        L_0x017b:
            oOOO0O0O.o000000o.DxDJysLV5r r0 = r3.R7N8DF4OVS()
            if (r0 != 0) goto L_0x0190
            java.lang.Object r0 = r1.getValue()
            oOOO0O0O.o000000o.DxDJysLV5r r0 = (oOOO0O0O.o000000o.DxDJysLV5r) r0
            if (r0 != 0) goto L_0x018d
            oOOO0O0O.o000000o.DxDJysLV5r r0 = oOOO0O0O.o000000o.C1079HISPj7KHQ7.OooO0o()
        L_0x018d:
            r3.OooO0Oo(r0)
        L_0x0190:
            oOOO0O0O.o00oO0o.o00000O r0 = r12.$expand
            java.lang.Object r0 = r0.getValue()
            oOOO0O0O.OoooOoo.cWbN6pumKk r0 = (oOOO0O0O.OoooOoo.C0829cWbN6pumKk) r0
            oOOO0O0O.o000000o.OyIbF7L6XB r1 = oOOO0O0O.o000000o.OyIbF7L6XB.o0000OO0
            if (r0 == 0) goto L_0x01a3
            boolean r0 = r0.eyd3OXAZgV()
            if (r0 != 0) goto L_0x01a3
            goto L_0x01b8
        L_0x01a3:
            oOOO0O0O.o00oO0o.o00000O r0 = r12.$shrink
            java.lang.Object r0 = r0.getValue()
            oOOO0O0O.OoooOoo.cWbN6pumKk r0 = (oOOO0O0O.OoooOoo.C0829cWbN6pumKk) r0
            if (r0 == 0) goto L_0x01b4
            boolean r0 = r0.eyd3OXAZgV()
            if (r0 != 0) goto L_0x01b4
            goto L_0x01b8
        L_0x01b4:
            oOOO0O0O.o000000o.OooO0O0 r1 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OooOo00(r1)
        L_0x01b8:
            oOOO0O0O.o000000o.OooO0O0 r13 = r13.OoooO0O(r1)
            oOOO0O0O.o000000o.OooO0O0 r13 = r13.OoooO0O(r3)
        L_0x01c0:
            r14.OooOo(r15)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionKt$shrinkExpand$1.invoke(oOOO0O0O.o000000o.OooO0O0, oOOO0O0O.o00oO0o.cWbN6pumKk, int):oOOO0O0O.o000000o.OooO0O0");
    }
}
