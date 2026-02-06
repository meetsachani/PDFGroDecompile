package androidx.compose.foundation.gestures;

import kotlinx.coroutines.sync.Wja3o2vx62;
import oOOO0O0O.OooooO0.C0915OooO0oO;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;

public final class OyIbF7L6XB implements C0915OooO0oO, C1491Wja3o2vx62 {
    private final /* synthetic */ C1491Wja3o2vx62 $$delegate_0;
    private boolean isCanceled;
    private boolean isReleased;
    private final C8593HISPj7KHQ7 mutex = new Wja3o2vx62(false);

    public OyIbF7L6XB(C1491Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        this.$$delegate_0 = wja3o2vx62;
    }

    public final void HISPj7KHQ7() {
        this.isCanceled = true;
        this.mutex.OyIbF7L6XB((Object) null);
    }

    public final long OooO0Oo(long j) {
        return this.$$delegate_0.OooO0Oo(j);
    }

    public final int OooOo00(float f) {
        return this.$$delegate_0.OooOo00(f);
    }

    public final float OooOoO0(long j) {
        return this.$$delegate_0.OooOoO0(j);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOoo(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1 r0 = (androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1 r0 = new androidx.compose.foundation.gestures.PressGestureScopeImpl$tryAwaitRelease$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.gestures.OyIbF7L6XB r0 = (androidx.compose.foundation.gestures.OyIbF7L6XB) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x004d
        L_0x002b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            boolean r5 = r4.isReleased
            if (r5 != 0) goto L_0x004c
            boolean r5 = r4.isCanceled
            if (r5 != 0) goto L_0x004c
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r5 = r4.mutex
            r0.L$0 = r4
            r0.label = r3
            r2 = 0
            java.lang.Object r5 = r5.Wja3o2vx62(r2, r0)
            if (r5 != r1) goto L_0x004c
            return r1
        L_0x004c:
            r0 = r4
        L_0x004d:
            boolean r5 = r0.isReleased
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.OyIbF7L6XB.OooOoo(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final float Oooo(float f) {
        return this.$$delegate_0.Oooo(f);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Oooo000(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1 r0 = (androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1 r0 = new androidx.compose.foundation.gestures.PressGestureScopeImpl$awaitRelease$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            goto L_0x003b
        L_0x0027:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            r0.label = r3
            java.lang.Object r5 = r4.OooOoo(r0)
            if (r5 != r1) goto L_0x003b
            return r1
        L_0x003b:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0046
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x0046:
            androidx.compose.foundation.gestures.GestureCancellationException r5 = new androidx.compose.foundation.gestures.GestureCancellationException
            java.lang.String r0 = "The press gesture was canceled."
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.OyIbF7L6XB.Oooo000(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final float Oooo0o(float f) {
        return this.$$delegate_0.Oooo0o(f);
    }

    public final float Oooo0o0(int i) {
        return this.$$delegate_0.Oooo0o0(i);
    }

    public final float Oooo0oo() {
        return this.$$delegate_0.Oooo0oo();
    }

    public final int OoooO(long j) {
        return this.$$delegate_0.OoooO(j);
    }

    public final long OoooOOo(long j) {
        return this.$$delegate_0.OoooOOo(j);
    }

    public final float R7N8DF4OVS() {
        return this.$$delegate_0.R7N8DF4OVS();
    }

    public final void Wja3o2vx62() {
        this.isReleased = true;
        this.mutex.OyIbF7L6XB((Object) null);
    }

    public final void eyd3OXAZgV() {
        this.mutex.eyd3OXAZgV((Object) null);
        this.isReleased = false;
        this.isCanceled = false;
    }
}
