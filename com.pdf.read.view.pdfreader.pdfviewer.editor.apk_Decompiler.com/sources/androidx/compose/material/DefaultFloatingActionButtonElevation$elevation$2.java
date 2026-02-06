package androidx.compose.material;

import androidx.compose.animation.core.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooOO.C0931OooO00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2", f = "FloatingActionButton.kt", l = {318}, m = "invokeSuspend")
final class DefaultFloatingActionButtonElevation$elevation$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ HISPj7KHQ7 $animatable;
    final /* synthetic */ C0931OooO00o $interaction;
    final /* synthetic */ float $target;
    int label;
    final /* synthetic */ OooOOO0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultFloatingActionButtonElevation$elevation$2(HISPj7KHQ7 hISPj7KHQ7, OooOOO0 oooOOO0, float f, C0931OooO00o oooO00o, C9872eyd3OXAZgV<? super DefaultFloatingActionButtonElevation$elevation$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$animatable = hISPj7KHQ7;
        this.this$0 = oooOOO0;
        this.$target = f;
        this.$interaction = oooO00o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DefaultFloatingActionButtonElevation$elevation$2(this.$animatable, this.this$0, this.$target, this.$interaction, eyd3oxazgv);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: oOOO0O0O.OooooOO.OooO0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: oOOO0O0O.OooooOO.OooO0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v14, resolved type: oOOO0O0O.OooooOO.OooO0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v15, resolved type: oOOO0O0O.OooooOO.OooO0o} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v16, resolved type: oOOO0O0O.OooooOO.OooO0o} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L_0x0015
            if (r1 != r2) goto L_0x000d
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x006e
        L_0x000d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0015:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            androidx.compose.animation.core.HISPj7KHQ7 r6 = r5.$animatable
            java.lang.Object r6 = r6.SJowARcXwM()
            oOOO0O0O.o000Ooo.DxDJysLV5r r6 = (oOOO0O0O.o000Ooo.C1482DxDJysLV5r) r6
            float r6 = r6.BsUTWEAMAI()
            androidx.compose.material.OooOOO0 r1 = r5.this$0
            float r1 = r1.pressedElevation
            boolean r1 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.eyd3OXAZgV(r6, r1)
            if (r1 == 0) goto L_0x003a
            oOOO0O0O.OooooOO.OooO0o r6 = new oOOO0O0O.OooooOO.OooO0o
            long r3 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero
            r6.<init>(r3)
            goto L_0x005f
        L_0x003a:
            androidx.compose.material.OooOOO0 r1 = r5.this$0
            float r1 = r1.hoveredElevation
            boolean r1 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.eyd3OXAZgV(r6, r1)
            if (r1 == 0) goto L_0x004c
            oOOO0O0O.OooooOO.SJowARcXwM r6 = new oOOO0O0O.OooooOO.SJowARcXwM
            r6.<init>()
            goto L_0x005f
        L_0x004c:
            androidx.compose.material.OooOOO0 r1 = r5.this$0
            float r1 = r1.focusedElevation
            boolean r6 = oOOO0O0O.o000Ooo.C1482DxDJysLV5r.eyd3OXAZgV(r6, r1)
            if (r6 == 0) goto L_0x005e
            oOOO0O0O.OooooOO.R7N8DF4OVS r6 = new oOOO0O0O.OooooOO.R7N8DF4OVS
            r6.<init>()
            goto L_0x005f
        L_0x005e:
            r6 = 0
        L_0x005f:
            androidx.compose.animation.core.HISPj7KHQ7 r1 = r5.$animatable
            float r3 = r5.$target
            oOOO0O0O.OooooOO.OooO00o r4 = r5.$interaction
            r5.label = r2
            java.lang.Object r6 = oOOO0O0O.o00Ooo.C2568OooOoOO.HISPj7KHQ7(r1, r3, r6, r4, r5)
            if (r6 != r0) goto L_0x006e
            return r0
        L_0x006e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DefaultFloatingActionButtonElevation$elevation$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
