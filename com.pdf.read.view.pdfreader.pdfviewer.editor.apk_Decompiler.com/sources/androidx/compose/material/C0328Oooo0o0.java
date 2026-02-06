package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import oOOO0O0O.o00Ooo.C2594Ooooo00;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;

/* renamed from: androidx.compose.material.Oooo0o0  reason: case insensitive filesystem */
public final class C0328Oooo0o0 {
    private final C3036Oooo0oO currentSnackbarData$delegate = BsUTWEAMAI.cWbN6pumKk((Object) null, C3031Oooo00o.o0000Oo);
    private final C8593HISPj7KHQ7 mutex = C8596eyd3OXAZgV.HISPj7KHQ7();

    public final C2594Ooooo00 HISPj7KHQ7() {
        return (C2594Ooooo00) this.currentSnackbarData$delegate.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00ae A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:26:0x00b2=Splitter:B:26:0x00b2, B:32:0x00bf=Splitter:B:32:0x00bf} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof androidx.compose.material.SnackbarHostState$showSnackbar$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            androidx.compose.material.SnackbarHostState$showSnackbar$1 r0 = (androidx.compose.material.SnackbarHostState$showSnackbar$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.material.SnackbarHostState$showSnackbar$1 r0 = new androidx.compose.material.SnackbarHostState$showSnackbar$1
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0068
            if (r2 == r5) goto L_0x004f
            if (r2 != r4) goto L_0x0047
            java.lang.Object r1 = r0.L$5
            androidx.compose.material.SnackbarHostState$showSnackbar$1 r1 = (androidx.compose.material.SnackbarHostState$showSnackbar$1) r1
            java.lang.Object r1 = r0.L$4
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r1 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r1
            java.lang.Object r2 = r0.L$3
            androidx.compose.material.SnackbarDuration r2 = (androidx.compose.material.SnackbarDuration) r2
            java.lang.Object r2 = r0.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r0.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r0.L$0
            androidx.compose.material.Oooo0o0 r0 = (androidx.compose.material.C0328Oooo0o0) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ all -> 0x0044 }
            goto L_0x00b2
        L_0x0044:
            r11 = move-exception
            goto L_0x00bf
        L_0x0047:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x004f:
            java.lang.Object r2 = r0.L$4
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r2 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r2
            java.lang.Object r6 = r0.L$3
            androidx.compose.material.SnackbarDuration r6 = (androidx.compose.material.SnackbarDuration) r6
            java.lang.Object r7 = r0.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.L$0
            androidx.compose.material.Oooo0o0 r9 = (androidx.compose.material.C0328Oooo0o0) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r11 = r2
            goto L_0x0084
        L_0x0068:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r11 = r10.mutex
            r0.L$0 = r10
            r0.L$1 = r3
            r0.L$2 = r3
            r0.L$3 = r3
            r0.L$4 = r11
            r0.label = r5
            java.lang.Object r2 = r11.Wja3o2vx62(r3, r0)
            if (r2 != r1) goto L_0x0080
            return r1
        L_0x0080:
            r9 = r10
            r6 = r3
            r7 = r6
            r8 = r7
        L_0x0084:
            r0.L$0 = r9     // Catch:{ all -> 0x00bb }
            r0.L$1 = r8     // Catch:{ all -> 0x00bb }
            r0.L$2 = r7     // Catch:{ all -> 0x00bb }
            r0.L$3 = r6     // Catch:{ all -> 0x00bb }
            r0.L$4 = r11     // Catch:{ all -> 0x00bb }
            r0.L$5 = r0     // Catch:{ all -> 0x00bb }
            r0.label = r4     // Catch:{ all -> 0x00bb }
            oOOO0O0O.oO0oOoO0.OooO0O0 r2 = new oOOO0O0O.oO0oOoO0.OooO0O0     // Catch:{ all -> 0x00bb }
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r0 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r0)     // Catch:{ all -> 0x00bb }
            r2.<init>(r5, r0)     // Catch:{ all -> 0x00bb }
            r2.OooOO0()     // Catch:{ all -> 0x00bb }
            oOOO0O0O.o00Ooo.OooooO0 r0 = new oOOO0O0O.o00Ooo.OooooO0     // Catch:{ all -> 0x00bb }
            r0.<init>(r8, r7, r6, r2)     // Catch:{ all -> 0x00bb }
            oOOO0O0O.o00oO0o.Oooo0oO r4 = r9.currentSnackbarData$delegate     // Catch:{ all -> 0x00bb }
            r4.setValue(r0)     // Catch:{ all -> 0x00bb }
            java.lang.Object r0 = r2.OooO()     // Catch:{ all -> 0x00bb }
            if (r0 != r1) goto L_0x00af
            return r1
        L_0x00af:
            r1 = r11
            r11 = r0
            r0 = r9
        L_0x00b2:
            oOOO0O0O.o00oO0o.Oooo0oO r0 = r0.currentSnackbarData$delegate     // Catch:{ all -> 0x00c5 }
            r0.setValue(r3)     // Catch:{ all -> 0x00c5 }
            r1.OyIbF7L6XB(r3)
            return r11
        L_0x00bb:
            r0 = move-exception
            r1 = r11
            r11 = r0
            r0 = r9
        L_0x00bf:
            oOOO0O0O.o00oO0o.Oooo0oO r0 = r0.currentSnackbarData$delegate     // Catch:{ all -> 0x00c5 }
            r0.setValue(r3)     // Catch:{ all -> 0x00c5 }
            throw r11     // Catch:{ all -> 0x00c5 }
        L_0x00c5:
            r11 = move-exception
            r1.OyIbF7L6XB(r3)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.C0328Oooo0o0.Wja3o2vx62(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
