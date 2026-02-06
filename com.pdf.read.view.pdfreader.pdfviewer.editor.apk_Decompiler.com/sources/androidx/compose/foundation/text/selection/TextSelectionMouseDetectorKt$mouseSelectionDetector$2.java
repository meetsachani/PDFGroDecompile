package androidx.compose.foundation.text.selection;

import androidx.compose.ui.input.pointer.DxDJysLV5r;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OO.OooOOOO;
import oOOO0O0O.o00Oo0.C2361R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt$mouseSelectionDetector$2", f = "TextSelectionMouseDetector.kt", l = {87}, m = "invokeSuspend")
final class TextSelectionMouseDetectorKt$mouseSelectionDetector$2 extends SuspendLambda implements Function2<OooOOOO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C2361R7N8DF4OVS $observer;
    private /* synthetic */ Object L$0;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt$mouseSelectionDetector$2$1", f = "TextSelectionMouseDetector.kt", l = {90, 97, 112}, m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt$mouseSelectionDetector$2$1  reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<oOOO0O0O.o000OO.Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(r7n8df4ovs, eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: oOOO0O0O.o000OO.Wja3o2vx62} */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x0052 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0069  */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x0075  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x0085  */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0030
                if (r1 == r4) goto L_0x0024
                if (r1 == r3) goto L_0x0018
                if (r1 != r2) goto L_0x0010
                goto L_0x0018
            L_0x0010:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L_0x0018:
                java.lang.Object r1 = r10.L$1
                oOOO0O0O.o00Oo0.Wja3o2vx62 r1 = (oOOO0O0O.o00Oo0.C2363Wja3o2vx62) r1
                java.lang.Object r5 = r10.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r5 = (oOOO0O0O.o000OO.Wja3o2vx62) r5
                kotlin.Wja3o2vx62.Wja3o2vx62(r11)
                goto L_0x0046
            L_0x0024:
                java.lang.Object r1 = r10.L$1
                oOOO0O0O.o00Oo0.Wja3o2vx62 r1 = (oOOO0O0O.o00Oo0.C2363Wja3o2vx62) r1
                java.lang.Object r5 = r10.L$0
                oOOO0O0O.o000OO.Wja3o2vx62 r5 = (oOOO0O0O.o000OO.Wja3o2vx62) r5
                kotlin.Wja3o2vx62.Wja3o2vx62(r11)
                goto L_0x0053
            L_0x0030:
                kotlin.Wja3o2vx62.Wja3o2vx62(r11)
                java.lang.Object r11 = r10.L$0
                r5 = r11
                oOOO0O0O.o000OO.Wja3o2vx62 r5 = (oOOO0O0O.o000OO.Wja3o2vx62) r5
                oOOO0O0O.o00Oo0.Wja3o2vx62 r1 = new oOOO0O0O.o00Oo0.Wja3o2vx62
                r11 = r5
                androidx.compose.ui.input.pointer.eyd3OXAZgV r11 = (androidx.compose.ui.input.pointer.eyd3OXAZgV) r11
                androidx.compose.ui.input.pointer.DxDJysLV5r r11 = r11.o0000OO0
                oOOO0O0O.o0000Oo0.o00O0O r11 = r11.oo000o()
                r1.<init>(r11)
            L_0x0046:
                r10.L$0 = r5
                r10.L$1 = r1
                r10.label = r4
                java.lang.Object r11 = androidx.compose.foundation.text.selection.HISPj7KHQ7.cWbN6pumKk(r5, r10)
                if (r11 != r0) goto L_0x0053
                return r0
            L_0x0053:
                oOOO0O0O.o000OO.OooO0O0 r11 = (oOOO0O0O.o000OO.OooO0O0) r11
                r1.Wja3o2vx62(r11)
                java.util.List r11 = r11.Wja3o2vx62()
                r6 = 0
                java.lang.Object r11 = r11.get(r6)
                oOOO0O0O.o000OO.OooO0oO r11 = (oOOO0O0O.o000OO.C1415OooO0oO) r11
                int r6 = r1.HISPj7KHQ7()
                if (r6 == r4) goto L_0x0075
                if (r6 == r3) goto L_0x0070
                oOOO0O0O.o00Oo0.OooO0Oo r6 = oOOO0O0O.o00Oo0.OooO0OO.BsUTWEAMAI()
                goto L_0x0079
            L_0x0070:
                oOOO0O0O.o00Oo0.OooO0Oo r6 = oOOO0O0O.o00Oo0.OooO0OO.R7N8DF4OVS()
                goto L_0x0079
            L_0x0075:
                oOOO0O0O.o00Oo0.OooO0Oo r6 = oOOO0O0O.o00Oo0.OooO0OO.DxDJysLV5r()
            L_0x0079:
                oOOO0O0O.o00Oo0.R7N8DF4OVS r7 = r3
                long r8 = r11.BsUTWEAMAI()
                boolean r7 = r7.HISPj7KHQ7(r8, r6)
                if (r7 == 0) goto L_0x0046
                r11.HISPj7KHQ7()
                long r7 = r11.DxDJysLV5r()
                androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt$mouseSelectionDetector$2$1$2 r11 = new androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt$mouseSelectionDetector$2$1$2
                oOOO0O0O.o00Oo0.R7N8DF4OVS r9 = r3
                r11.<init>(r9, r6)
                r10.L$0 = r5
                r10.L$1 = r1
                r10.label = r2
                java.lang.Object r11 = androidx.compose.foundation.gestures.BsUTWEAMAI.SJowARcXwM(r5, r7, r11, r10)
                if (r11 != r0) goto L_0x0046
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt$mouseSelectionDetector$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(oOOO0O0O.o000OO.Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextSelectionMouseDetectorKt$mouseSelectionDetector$2(C2361R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super TextSelectionMouseDetectorKt$mouseSelectionDetector$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$observer = r7n8df4ovs;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TextSelectionMouseDetectorKt$mouseSelectionDetector$2 textSelectionMouseDetectorKt$mouseSelectionDetector$2 = new TextSelectionMouseDetectorKt$mouseSelectionDetector$2(this.$observer, eyd3oxazgv);
        textSelectionMouseDetectorKt$mouseSelectionDetector$2.L$0 = obj;
        return textSelectionMouseDetectorKt$mouseSelectionDetector$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C2361R7N8DF4OVS r7n8df4ovs = this.$observer;
            AnonymousClass1 r1 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            if (((DxDJysLV5r) ((OooOOOO) this.L$0)).o00Oo0(r1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(OooOOOO oooOOOO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TextSelectionMouseDetectorKt$mouseSelectionDetector$2) create(oooOOOO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
