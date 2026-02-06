package androidx.room;

import java.util.Set;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;

public final class DxDJysLV5r {
    private final C8491OoooOO0 versions;

    public DxDJysLV5r(int i) {
        this.versions = C8503Oooooo0.HISPj7KHQ7(new int[i]);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.coroutines.intrinsics.CoroutineSingletons HISPj7KHQ7(androidx.room.SJowARcXwM r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.room.ObservedTableVersions$collect$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            androidx.room.ObservedTableVersions$collect$1 r0 = (androidx.room.ObservedTableVersions$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.room.ObservedTableVersions$collect$1 r0 = new androidx.room.ObservedTableVersions$collect$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 == r3) goto L_0x002b
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x003f
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            oOOO0O0O.oO0oOoo0.OoooOO0 r6 = r4.versions
            r0.label = r3
            kotlinx.coroutines.flow.OooOo0o r6 = (kotlinx.coroutines.flow.C7031OooOo0o) r6
            java.lang.Object r5 = r6.collect(r5, r0)
            if (r5 != r1) goto L_0x003f
            return r1
        L_0x003f:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.DxDJysLV5r.HISPj7KHQ7(androidx.room.SJowARcXwM, oOOO0O0O.oOo00OoO.eyd3OXAZgV):kotlin.coroutines.intrinsics.CoroutineSingletons");
    }

    public final void Wja3o2vx62(Set set) {
        C7031OooOo0o oooOo0o;
        Object value;
        int[] iArr;
        C8255OooO0o0.OooOOO0(set, "tableIds");
        if (!set.isEmpty()) {
            C8491OoooOO0 ooooOO0 = this.versions;
            do {
                oooOo0o = (C7031OooOo0o) ooooOO0;
                value = oooOo0o.getValue();
                int[] iArr2 = (int[]) value;
                int length = iArr2.length;
                iArr = new int[length];
                for (int i = 0; i < length; i++) {
                    iArr[i] = set.contains(Integer.valueOf(i)) ? iArr2[i] + 1 : iArr2[i];
                }
                C8569OooOOOo oooOOOo = C8440Wja3o2vx62.Wja3o2vx62;
                if (value == null) {
                    value = oooOOOo;
                }
            } while (!oooOo0o.OooO0o0(value, iArr));
        }
    }
}
