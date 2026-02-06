package com.artifex.sonui;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.artifex.sonui.MainApp$initializeDummyFilesAsync$1", f = "MainApp.kt", l = {187}, m = "invokeSuspend")
public final class MainApp$initializeDummyFilesAsync$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ MainApp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MainApp$initializeDummyFilesAsync$1(MainApp mainApp, C9872eyd3OXAZgV<? super MainApp$initializeDummyFilesAsync$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = mainApp;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new MainApp$initializeDummyFilesAsync$1(this.this$0, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0061 A[Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Failed to get storage dir: "
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r6.label
            java.lang.String r3 = "msg"
            r4 = 1
            if (r2 == 0) goto L_0x0022
            if (r2 != r4) goto L_0x001a
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            goto L_0x00ba
        L_0x0012:
            r7 = move-exception
            goto L_0x0079
        L_0x0014:
            r7 = move-exception
            goto L_0x008f
        L_0x0017:
            r7 = move-exception
            goto L_0x00a5
        L_0x001a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0022:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            com.artifex.sonui.MainApp r7 = r6.this$0
            r7.loadFaceBookLibrary()
            com.artifex.sonui.MainApp r7 = r6.this$0     // Catch:{ Exception -> 0x0062 }
            java.io.File r7 = oOOO0O0O.oO000oOo.C7243HISPj7KHQ7.Wja3o2vx62(r7)     // Catch:{ Exception -> 0x0062 }
            java.io.File[] r0 = r7.listFiles()     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            if (r0 == 0) goto L_0x003c
            int r0 = r0.length     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            if (r0 != 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r0 = 0
            goto L_0x003d
        L_0x003c:
            r0 = r4
        L_0x003d:
            boolean r7 = r7.exists()     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            if (r7 == 0) goto L_0x0045
            if (r0 == 0) goto L_0x00ba
        L_0x0045:
            com.artifex.sonui.MainApp r7 = r6.this$0     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            boolean r7 = oOOO0O0O.oO000oOo.C7243HISPj7KHQ7.eyd3OXAZgV(r7)     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            if (r7 != 0) goto L_0x00ba
            int r7 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            oOOO0O0O.oO0oOoO0.o00O0O r7 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            com.artifex.sonui.MainApp$initializeDummyFilesAsync$1$1 r0 = new com.artifex.sonui.MainApp$initializeDummyFilesAsync$1$1     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            com.artifex.sonui.MainApp r2 = r6.this$0     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            r5 = 0
            r0.<init>(r2, r5)     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            r6.label = r4     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            java.lang.Object r7 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r7, r0, r6)     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            if (r7 != r1) goto L_0x00ba
            return r1
        L_0x0062:
            r7 = move-exception
            java.lang.String r7 = r7.getMessage()     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            r1.<init>(r0)     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            r1.append(r7)     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            java.lang.String r7 = r1.toString()     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r3)     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch:{ SecurityException -> 0x0017, IOException -> 0x0014, Exception -> 0x0012 }
            return r7
        L_0x0079:
            java.lang.String r7 = r7.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected error initializing dummy files: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r3)
            goto L_0x00ba
        L_0x008f:
            java.lang.String r7 = r7.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IO error initializing dummy files: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r3)
            goto L_0x00ba
        L_0x00a5:
            java.lang.String r7 = r7.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Security exception accessing files: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r3)
        L_0x00ba:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.MainApp$initializeDummyFilesAsync$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((MainApp$initializeDummyFilesAsync$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
