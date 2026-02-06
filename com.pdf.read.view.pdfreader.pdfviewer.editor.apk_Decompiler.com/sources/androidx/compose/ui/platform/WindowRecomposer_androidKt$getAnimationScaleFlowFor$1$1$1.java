package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000Oo0.o0O0O00;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", l = {116, 122}, m = "invokeSuspend")
final class WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 extends SuspendLambda implements Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Uri $animationScaleUri;
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ C8515BsUTWEAMAI $channel;
    final /* synthetic */ o0O0O00 $contentObserver;
    final /* synthetic */ ContentResolver $resolver;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(ContentResolver contentResolver, Uri uri, o0O0O00 o0o0o00, C8515BsUTWEAMAI bsUTWEAMAI, Context context, C9872eyd3OXAZgV<? super WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$resolver = contentResolver;
        this.$animationScaleUri = uri;
        this.$contentObserver = o0o0o00;
        this.$channel = bsUTWEAMAI;
        this.$applicationContext = context;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 = new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(this.$resolver, this.$animationScaleUri, this.$contentObserver, this.$channel, this.$applicationContext, eyd3oxazgv);
        windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1.L$0 = obj;
        return windowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0053 A[Catch:{ all -> 0x0019 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005e A[Catch:{ all -> 0x0019 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x002f
            if (r1 == r3) goto L_0x0023
            if (r1 != r2) goto L_0x001b
            java.lang.Object r1 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r8.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r4 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x0019 }
        L_0x0017:
            r9 = r4
            goto L_0x0046
        L_0x0019:
            r9 = move-exception
            goto L_0x008b
        L_0x001b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0023:
            java.lang.Object r1 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r8.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r4 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ all -> 0x0019 }
            goto L_0x0056
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r9 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r9
            android.content.ContentResolver r1 = r8.$resolver
            android.net.Uri r4 = r8.$animationScaleUri
            r5 = 0
            oOOO0O0O.o0000Oo0.o0O0O00 r6 = r8.$contentObserver
            r1.registerContentObserver(r4, r5, r6)
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r1 = r8.$channel     // Catch:{ all -> 0x0019 }
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()     // Catch:{ all -> 0x0019 }
        L_0x0046:
            r8.L$0 = r9     // Catch:{ all -> 0x0019 }
            r8.L$1 = r1     // Catch:{ all -> 0x0019 }
            r8.label = r3     // Catch:{ all -> 0x0019 }
            java.lang.Object r4 = r1.Wja3o2vx62(r8)     // Catch:{ all -> 0x0019 }
            if (r4 != r0) goto L_0x0053
            return r0
        L_0x0053:
            r7 = r4
            r4 = r9
            r9 = r7
        L_0x0056:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ all -> 0x0019 }
            boolean r9 = r9.booleanValue()     // Catch:{ all -> 0x0019 }
            if (r9 == 0) goto L_0x0081
            r1.eyd3OXAZgV()     // Catch:{ all -> 0x0019 }
            android.content.Context r9 = r8.$applicationContext     // Catch:{ all -> 0x0019 }
            android.content.ContentResolver r9 = r9.getContentResolver()     // Catch:{ all -> 0x0019 }
            java.lang.String r5 = "animator_duration_scale"
            r6 = 1065353216(0x3f800000, float:1.0)
            float r9 = android.provider.Settings.Global.getFloat(r9, r5, r6)     // Catch:{ all -> 0x0019 }
            java.lang.Float r5 = new java.lang.Float     // Catch:{ all -> 0x0019 }
            r5.<init>(r9)     // Catch:{ all -> 0x0019 }
            r8.L$0 = r4     // Catch:{ all -> 0x0019 }
            r8.L$1 = r1     // Catch:{ all -> 0x0019 }
            r8.label = r2     // Catch:{ all -> 0x0019 }
            java.lang.Object r9 = r4.emit(r5, r8)     // Catch:{ all -> 0x0019 }
            if (r9 != r0) goto L_0x0017
            return r0
        L_0x0081:
            android.content.ContentResolver r9 = r8.$resolver
            oOOO0O0O.o0000Oo0.o0O0O00 r0 = r8.$contentObserver
            r9.unregisterContentObserver(r0)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x008b:
            android.content.ContentResolver r0 = r8.$resolver
            oOOO0O0O.o0000Oo0.o0O0O00 r1 = r8.$contentObserver
            r0.unregisterContentObserver(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
