package androidx.test.core.app;

import android.app.UiAutomation;
import android.graphics.Bitmap;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOo0.C8326HISPj7KHQ7;
import oOOO0O0O.oO0oOo0.C8328eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.test.core.app.DeviceCapture$takeScreenshotNoSync$1", f = "DeviceCapture.kt", l = {113}, m = "invokeSuspend")
final class DeviceCapture$takeScreenshotNoSync$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Bitmap>, Object> {
    final /* synthetic */ Ref$ObjectRef<Bitmap> $bitmap;
    final /* synthetic */ Ref$ObjectRef<Exception> $exception;
    final /* synthetic */ boolean $hardwareDrawingEnabled;
    final /* synthetic */ UiAutomation $uiAutomation;
    int label;

    @C8241eyd3OXAZgV(c = "androidx.test.core.app.DeviceCapture$takeScreenshotNoSync$1$1", f = "DeviceCapture.kt", l = {114, 115}, m = "invokeSuspend")
    /* renamed from: androidx.test.core.app.DeviceCapture$takeScreenshotNoSync$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Bitmap>, Object> {
        Object L$0;
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(ref$ObjectRef, uiAutomation, z, ref$ObjectRef2, eyd3oxazgv);
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x0066  */
        /* JADX WARNING: Removed duplicated region for block: B:19:0x006e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(T r7) {
            /*
                r6 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0020
                if (r1 == r3) goto L_0x001c
                if (r1 != r2) goto L_0x0014
                java.lang.Object r0 = r6.L$0
                kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref$ObjectRef) r0
                kotlin.Wja3o2vx62.Wja3o2vx62(r7)
                goto L_0x005c
            L_0x0014:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x001c:
                kotlin.Wja3o2vx62.Wja3o2vx62(r7)
                goto L_0x002c
            L_0x0020:
                kotlin.Wja3o2vx62.Wja3o2vx62(r7)
                r6.label = r3
                java.lang.Object r7 = androidx.test.core.app.DeviceCapture.HISPj7KHQ7(r6)
                if (r7 != r0) goto L_0x002c
                return r0
            L_0x002c:
                kotlin.jvm.internal.Ref$ObjectRef<android.graphics.Bitmap> r7 = r6
                android.app.UiAutomation r1 = r7
                java.lang.String r4 = "uiAutomation"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r1, r4)
                boolean r4 = r8
                r6.L$0 = r7
                r6.label = r2
                oOOO0O0O.oO0oOoO0.OooO0O0 r2 = new oOOO0O0O.oO0oOoO0.OooO0O0
                oOOO0O0O.oOo00OoO.eyd3OXAZgV r5 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r6)
                r2.<init>(r3, r5)
                r2.OooOO0()
                android.view.Choreographer r3 = android.view.Choreographer.getInstance()
                androidx.test.core.app.DeviceCapture$takeScreenshotOnNextFrame$2$1 r5 = new androidx.test.core.app.DeviceCapture$takeScreenshotOnNextFrame$2$1
                r5.<init>(r1, r4, r2)
                r3.postFrameCallback(r5)
                java.lang.Object r1 = r2.OooO()
                if (r1 != r0) goto L_0x005a
                return r0
            L_0x005a:
                r0 = r7
                r7 = r1
            L_0x005c:
                r0.element = r7
                kotlin.jvm.internal.Ref$ObjectRef<java.lang.Exception> r7 = r9
                T r7 = r7.element
                java.lang.Exception r7 = (java.lang.Exception) r7
                if (r7 != 0) goto L_0x006e
                kotlin.jvm.internal.Ref$ObjectRef<android.graphics.Bitmap> r7 = r6
                T r7 = r7.element
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)
                return r7
            L_0x006e:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.test.core.app.DeviceCapture$takeScreenshotNoSync$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Bitmap> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DeviceCapture$takeScreenshotNoSync$1(Ref$ObjectRef<Bitmap> ref$ObjectRef, UiAutomation uiAutomation, boolean z, Ref$ObjectRef<Exception> ref$ObjectRef2, C9872eyd3OXAZgV<? super DeviceCapture$takeScreenshotNoSync$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$bitmap = ref$ObjectRef;
        this.$uiAutomation = uiAutomation;
        this.$hardwareDrawingEnabled = z;
        this.$exception = ref$ObjectRef2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DeviceCapture$takeScreenshotNoSync$1(this.$bitmap, this.$uiAutomation, this.$hardwareDrawingEnabled, this.$exception, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            int i2 = C8326HISPj7KHQ7.o0000OO0;
            long cWbN6pumKk = C8328eyd3OXAZgV.cWbN6pumKk(5, DurationUnit.SECONDS);
            final Ref$ObjectRef<Bitmap> ref$ObjectRef = this.$bitmap;
            final UiAutomation uiAutomation = this.$uiAutomation;
            final boolean z = this.$hardwareDrawingEnabled;
            final Ref$ObjectRef<Exception> ref$ObjectRef2 = this.$exception;
            AnonymousClass1 r5 = new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null);
            this.label = 1;
            obj = HISPj7KHQ7.OooO0o0(HISPj7KHQ7.OooO0OO(cWbN6pumKk), r5, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Bitmap> eyd3oxazgv) {
        return ((DeviceCapture$takeScreenshotNoSync$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
