package oOOO0O0O.oO0oOoO0;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutinesInternalError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0.C8541OooO0OO;
import oOOO0O0O.oO0oo0.C8544OyIbF7L6XB;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oOoO0.OooOoo0  reason: case insensitive filesystem */
public abstract class C8373OooOoo0 extends C8544OyIbF7L6XB {
    public int o0000OOO;

    public C8373OooOoo0(int i) {
        super(0, C8541OooO0OO.cWbN6pumKk);
        this.o0000OOO = i;
    }

    public Throwable BsUTWEAMAI(Object obj) {
        C8358OooOOO0 oooOOO0 = obj instanceof C8358OooOOO0 ? (C8358OooOOO0) obj : null;
        if (oooOOO0 != null) {
            return oooOOO0.HISPj7KHQ7;
        }
        return null;
    }

    public abstract Object OyIbF7L6XB();

    public Object R7N8DF4OVS(Object obj) {
        return obj;
    }

    public final void SJowARcXwM(Throwable th, Throwable th2) {
        if (th != null || th2 != null) {
            if (!(th == null || th2 == null)) {
                C6887OooO0oo.OooO0O0(th, th2);
            }
            if (th == null) {
                th = th2;
            }
            C8255OooO0o0.OooOO0(th);
            C9591OooOO0o.OooOo0o(eyd3OXAZgV().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
        }
    }

    public abstract void Wja3o2vx62(Object obj, CancellationException cancellationException);

    public abstract C9872eyd3OXAZgV eyd3OXAZgV();

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0085, code lost:
        if (r4.ooOO() != false) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ab, code lost:
        if (r4.ooOO() != false) goto L_0x00ad;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r10 = this;
            oOOO0O0O.oO0oo0.OooO00o r0 = r10.o0000OO
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r1 = r10.eyd3OXAZgV()     // Catch:{ all -> 0x0023 }
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r1, r2)     // Catch:{ all -> 0x0023 }
            oOOO0O0O.oO0oo00O.SJowARcXwM r1 = (oOOO0O0O.oO0oo00O.C8578SJowARcXwM) r1     // Catch:{ all -> 0x0023 }
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r2 = r1.o0000Oo0     // Catch:{ all -> 0x0023 }
            java.lang.Object r1 = r1.o0000OoO     // Catch:{ all -> 0x0023 }
            oOOO0O0O.oOo00OoO.SJowARcXwM r3 = r2.getContext()     // Catch:{ all -> 0x0023 }
            java.lang.Object r1 = kotlinx.coroutines.internal.eyd3OXAZgV.eyd3OXAZgV(r3, r1)     // Catch:{ all -> 0x0023 }
            oOOO0O0O.oO0oo00O.OooOOOo r4 = kotlinx.coroutines.internal.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ all -> 0x0023 }
            r5 = 0
            if (r1 == r4) goto L_0x0026
            oOOO0O0O.oO0oOoO0.o0O0O00 r4 = kotlinx.coroutines.Wja3o2vx62.DxDJysLV5r(r2, r3, r1)     // Catch:{ all -> 0x0023 }
            goto L_0x0027
        L_0x0023:
            r1 = move-exception
            goto L_0x00b1
        L_0x0026:
            r4 = r5
        L_0x0027:
            oOOO0O0O.oOo00OoO.SJowARcXwM r6 = r2.getContext()     // Catch:{ all -> 0x0046 }
            java.lang.Object r7 = r10.OyIbF7L6XB()     // Catch:{ all -> 0x0046 }
            java.lang.Throwable r8 = r10.BsUTWEAMAI(r7)     // Catch:{ all -> 0x0046 }
            if (r8 != 0) goto L_0x0048
            int r9 = r10.o0000OOO     // Catch:{ all -> 0x0046 }
            boolean r9 = oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Oooo0O0(r9)     // Catch:{ all -> 0x0046 }
            if (r9 == 0) goto L_0x0048
            oOOO0O0O.oO0oOoO0.OooOOo0 r9 = oOOO0O0O.oO0oOoO0.C8362OooOOo0.o0000OO     // Catch:{ all -> 0x0046 }
            oOOO0O0O.oOo00OoO.R7N8DF4OVS r6 = r6.get(r9)     // Catch:{ all -> 0x0046 }
            oOOO0O0O.oO0oOoO0.OoooOoO r6 = (oOOO0O0O.oO0oOoO0.C8395OoooOoO) r6     // Catch:{ all -> 0x0046 }
            goto L_0x0049
        L_0x0046:
            r2 = move-exception
            goto L_0x00a5
        L_0x0048:
            r6 = r5
        L_0x0049:
            if (r6 == 0) goto L_0x0064
            boolean r9 = r6.isActive()     // Catch:{ all -> 0x0046 }
            if (r9 != 0) goto L_0x0064
            java.util.concurrent.CancellationException r6 = r6.OooOOoo()     // Catch:{ all -> 0x0046 }
            r10.Wja3o2vx62(r7, r6)     // Catch:{ all -> 0x0046 }
            kotlin.Result$Failure r6 = kotlin.Wja3o2vx62.HISPj7KHQ7(r6)     // Catch:{ all -> 0x0046 }
            java.lang.Object r6 = kotlin.Result.m4391constructorimpl(r6)     // Catch:{ all -> 0x0046 }
            r2.resumeWith(r6)     // Catch:{ all -> 0x0046 }
            goto L_0x007d
        L_0x0064:
            if (r8 == 0) goto L_0x0072
            kotlin.Result$Failure r6 = kotlin.Wja3o2vx62.HISPj7KHQ7(r8)     // Catch:{ all -> 0x0046 }
            java.lang.Object r6 = kotlin.Result.m4391constructorimpl(r6)     // Catch:{ all -> 0x0046 }
            r2.resumeWith(r6)     // Catch:{ all -> 0x0046 }
            goto L_0x007d
        L_0x0072:
            java.lang.Object r6 = r10.R7N8DF4OVS(r7)     // Catch:{ all -> 0x0046 }
            java.lang.Object r6 = kotlin.Result.m4391constructorimpl(r6)     // Catch:{ all -> 0x0046 }
            r2.resumeWith(r6)     // Catch:{ all -> 0x0046 }
        L_0x007d:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0046 }
            if (r4 == 0) goto L_0x0087
            boolean r2 = r4.ooOO()     // Catch:{ all -> 0x0023 }
            if (r2 == 0) goto L_0x008a
        L_0x0087:
            kotlinx.coroutines.internal.eyd3OXAZgV.HISPj7KHQ7(r3, r1)     // Catch:{ all -> 0x0023 }
        L_0x008a:
            r0.getClass()     // Catch:{ all -> 0x0094 }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0094 }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x0094 }
            goto L_0x009d
        L_0x0094:
            r0 = move-exception
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x009d:
            java.lang.Throwable r0 = kotlin.Result.m4394exceptionOrNullimpl(r0)
            r10.SJowARcXwM(r5, r0)
            goto L_0x00cb
        L_0x00a5:
            if (r4 == 0) goto L_0x00ad
            boolean r4 = r4.ooOO()     // Catch:{ all -> 0x0023 }
            if (r4 == 0) goto L_0x00b0
        L_0x00ad:
            kotlinx.coroutines.internal.eyd3OXAZgV.HISPj7KHQ7(r3, r1)     // Catch:{ all -> 0x0023 }
        L_0x00b0:
            throw r2     // Catch:{ all -> 0x0023 }
        L_0x00b1:
            r0.getClass()     // Catch:{ all -> 0x00bb }
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00bb }
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)     // Catch:{ all -> 0x00bb }
            goto L_0x00c4
        L_0x00bb:
            r0 = move-exception
            kotlin.Result$Failure r0 = kotlin.Wja3o2vx62.HISPj7KHQ7(r0)
            java.lang.Object r0 = kotlin.Result.m4391constructorimpl(r0)
        L_0x00c4:
            java.lang.Throwable r0 = kotlin.Result.m4394exceptionOrNullimpl(r0)
            r10.SJowARcXwM(r1, r0)
        L_0x00cb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oOoO0.C8373OooOoo0.run():void");
    }
}
