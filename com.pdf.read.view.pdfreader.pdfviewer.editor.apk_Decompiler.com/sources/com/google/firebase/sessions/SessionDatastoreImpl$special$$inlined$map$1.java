package com.google.firebase.sessions;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SessionDatastoreImpl$special$$inlined$map$1 implements C8507R7N8DF4OVS {
    final /* synthetic */ C8507R7N8DF4OVS $this_unsafeTransform$inlined;
    final /* synthetic */ SessionDatastoreImpl this$0;

    public SessionDatastoreImpl$special$$inlined$map$1(C8507R7N8DF4OVS r7n8df4ovs, SessionDatastoreImpl sessionDatastoreImpl) {
        this.$this_unsafeTransform$inlined = r7n8df4ovs;
        this.this$0 = sessionDatastoreImpl;
    }

    @Nullable
    public Object collect(@NotNull final C8510cWbN6pumKk cwbn6pumkk, @NotNull C9872eyd3OXAZgV eyd3oxazgv) {
        C8507R7N8DF4OVS r7n8df4ovs = this.$this_unsafeTransform$inlined;
        final SessionDatastoreImpl sessionDatastoreImpl = this.this$0;
        Object collect = r7n8df4ovs.collect(new C8510cWbN6pumKk() {
            /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
            /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
            @org.jetbrains.annotations.Nullable
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                    if (r0 == 0) goto L_0x0013
                    r0 = r6
                    com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2$1 r0 = (com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L_0x0013
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L_0x0018
                L_0x0013:
                    com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2$1 r0 = new com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1$2$1
                    r0.<init>(r4, r6)
                L_0x0018:
                    java.lang.Object r6 = r0.result
                    kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                    int r2 = r0.label
                    r3 = 1
                    if (r2 == 0) goto L_0x002f
                    if (r2 != r3) goto L_0x0027
                    kotlin.Wja3o2vx62.Wja3o2vx62(r6)
                    goto L_0x0045
                L_0x0027:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L_0x002f:
                    kotlin.Wja3o2vx62.Wja3o2vx62(r6)
                    oOOO0O0O.oO0oOoo0.cWbN6pumKk r6 = r4
                    oOOO0O0O.o000o0oo.DxDJysLV5r r5 = (oOOO0O0O.o000o0oo.C1643DxDJysLV5r) r5
                    com.google.firebase.sessions.SessionDatastoreImpl r2 = r2
                    com.google.firebase.sessions.FirebaseSessionsData r5 = r2.mapSessionsData(r5)
                    r0.label = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L_0x0045
                    return r1
                L_0x0045:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.sessions.SessionDatastoreImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
            }
        }, eyd3oxazgv);
        return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
    }
}
