package io.ktor.client.plugins;

import io.ktor.client.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class DefaultResponseValidationKt$addDefaultResponseValidation$1 extends Lambda implements Function1<OyIbF7L6XB, Unit> {
    final /* synthetic */ Wja3o2vx62 $this_addDefaultResponseValidation;

    @C8241eyd3OXAZgV(c = "io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1", f = "DefaultResponseValidation.kt", l = {42, 48}, m = "invokeSuspend")
    /* renamed from: io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
        int I$0;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            AnonymousClass1 r0 = new AnonymousClass1(eyd3oxazgv);
            r0.L$0 = obj;
            return r0;
        }

        /* JADX WARNING: Removed duplicated region for block: B:36:0x00e7 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x00f4 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:45:0x0103  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x0109  */
        @org.jetbrains.annotations.Nullable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
            /*
                r10 = this;
                kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 300(0x12c, float:4.2E-43)
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L_0x0030
                if (r1 == r4) goto L_0x0025
                if (r1 != r3) goto L_0x001d
                int r0 = r10.I$0
                java.lang.Object r1 = r10.L$1
                oOOO0O0O.ooOOOoo0.eyd3OXAZgV r1 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r1
                java.lang.Object r3 = r10.L$0
                oOOO0O0O.ooOOOoo0.eyd3OXAZgV r3 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r3
                kotlin.Wja3o2vx62.Wja3o2vx62(r11)     // Catch:{ MalformedInputException -> 0x00e1 }
                goto L_0x00db
            L_0x001d:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L_0x0025:
                int r1 = r10.I$0
                java.lang.Object r4 = r10.L$0
                oOOO0O0O.ooOOOoo0.eyd3OXAZgV r4 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r4
                kotlin.Wja3o2vx62.Wja3o2vx62(r11)
                goto L_0x00b1
            L_0x0030:
                kotlin.Wja3o2vx62.Wja3o2vx62(r11)
                java.lang.Object r11 = r10.L$0
                oOOO0O0O.ooOOOoo0.eyd3OXAZgV r11 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r11
                io.ktor.client.call.HISPj7KHQ7 r1 = r11.o0OOO0o()
                oOOO0O0O.oO0O0o0O.Wja3o2vx62 r1 = r1.eyd3OXAZgV()
                oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r5 = oOOO0O0O.oO0O00o0.OooO0O0.Wja3o2vx62()
                oOOO0O0O.oO0O0o0O.BsUTWEAMAI r1 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r1
                java.lang.Object r1 = r1.Wja3o2vx62(r5)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L_0x0075
                oOOO0O0O.oOOOOo00.HISPj7KHQ7 r0 = io.ktor.client.plugins.eyd3OXAZgV.LOGGER
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Skipping default response validation for "
                r1.<init>(r2)
                io.ktor.client.call.HISPj7KHQ7 r11 = r11.o0OOO0o()
                oOOO0O0O.oO0O0O0.Wja3o2vx62 r11 = r11.BsUTWEAMAI()
                io.ktor.http.SJowARcXwM r11 = r11.getUrl()
                r1.append(r11)
                java.lang.String r11 = r1.toString()
                r0.trace(r11)
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            L_0x0075:
                oOOO0O0O.oO0O0O.OooOOOO r1 = r11.R7N8DF4OVS()
                int r1 = r1.OooO0oo()
                io.ktor.client.call.HISPj7KHQ7 r5 = r11.o0OOO0o()
                if (r1 < r2) goto L_0x0138
                oOOO0O0O.oO0O0o0O.Wja3o2vx62 r6 = r5.eyd3OXAZgV()
                oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r7 = io.ktor.client.plugins.eyd3OXAZgV.ValidateMark
                oOOO0O0O.oO0O0o0O.BsUTWEAMAI r6 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r6
                r6.getClass()
                java.lang.String r8 = "key"
                oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r8)
                java.util.Map r6 = r6.eyd3OXAZgV()
                boolean r6 = r6.containsKey(r7)
                if (r6 == 0) goto L_0x00a1
                goto L_0x0138
            L_0x00a1:
                r10.L$0 = r11
                r10.I$0 = r1
                r10.label = r4
                java.lang.Object r4 = io.ktor.client.call.Wja3o2vx62.HISPj7KHQ7(r5, r10)
                if (r4 != r0) goto L_0x00ae
                return r0
            L_0x00ae:
                r9 = r4
                r4 = r11
                r11 = r9
            L_0x00b1:
                io.ktor.client.call.HISPj7KHQ7 r11 = (io.ktor.client.call.HISPj7KHQ7) r11
                oOOO0O0O.oO0O0o0O.Wja3o2vx62 r5 = r11.eyd3OXAZgV()
                oOOO0O0O.oO0O0o0O.HISPj7KHQ7 r6 = io.ktor.client.plugins.eyd3OXAZgV.ValidateMark
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                oOOO0O0O.oO0O0o0O.BsUTWEAMAI r5 = (oOOO0O0O.oO0O0o0O.BsUTWEAMAI) r5
                r5.BsUTWEAMAI(r6, r7)
                oOOO0O0O.ooOOOoo0.eyd3OXAZgV r11 = r11.R7N8DF4OVS()
                r10.L$0 = r4     // Catch:{ MalformedInputException -> 0x00de }
                r10.L$1 = r11     // Catch:{ MalformedInputException -> 0x00de }
                r10.I$0 = r1     // Catch:{ MalformedInputException -> 0x00de }
                r10.label = r3     // Catch:{ MalformedInputException -> 0x00de }
                java.nio.charset.Charset r3 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7     // Catch:{ MalformedInputException -> 0x00de }
                java.lang.Object r3 = io.ktor.client.statement.HISPj7KHQ7.Wja3o2vx62(r11, r3, r10)     // Catch:{ MalformedInputException -> 0x00de }
                if (r3 != r0) goto L_0x00d7
                return r0
            L_0x00d7:
                r0 = r1
                r1 = r11
                r11 = r3
                r3 = r4
            L_0x00db:
                java.lang.String r11 = (java.lang.String) r11     // Catch:{ MalformedInputException -> 0x00e1 }
                goto L_0x00e3
            L_0x00de:
                r0 = r1
                r3 = r4
                r1 = r11
            L_0x00e1:
                java.lang.String r11 = "<body failed decoding>"
            L_0x00e3:
                r4 = 400(0x190, float:5.6E-43)
                if (r2 > r0) goto L_0x00f0
                if (r0 < r4) goto L_0x00ea
                goto L_0x00f0
            L_0x00ea:
                io.ktor.client.plugins.RedirectResponseException r0 = new io.ktor.client.plugins.RedirectResponseException
                r0.<init>(r1, r11)
                goto L_0x010e
            L_0x00f0:
                r2 = 500(0x1f4, float:7.0E-43)
                if (r4 > r0) goto L_0x00fd
                if (r0 < r2) goto L_0x00f7
                goto L_0x00fd
            L_0x00f7:
                io.ktor.client.plugins.ClientRequestException r0 = new io.ktor.client.plugins.ClientRequestException
                r0.<init>(r1, r11)
                goto L_0x010e
            L_0x00fd:
                if (r2 > r0) goto L_0x0109
                r2 = 600(0x258, float:8.41E-43)
                if (r0 >= r2) goto L_0x0109
                io.ktor.client.plugins.ServerResponseException r0 = new io.ktor.client.plugins.ServerResponseException
                r0.<init>(r1, r11)
                goto L_0x010e
            L_0x0109:
                io.ktor.client.plugins.ResponseException r0 = new io.ktor.client.plugins.ResponseException
                r0.<init>(r1, r11)
            L_0x010e:
                oOOO0O0O.oOOOOo00.HISPj7KHQ7 r11 = io.ktor.client.plugins.eyd3OXAZgV.LOGGER
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Default response validation for "
                r1.<init>(r2)
                io.ktor.client.call.HISPj7KHQ7 r2 = r3.o0OOO0o()
                oOOO0O0O.oO0O0O0.Wja3o2vx62 r2 = r2.BsUTWEAMAI()
                io.ktor.http.SJowARcXwM r2 = r2.getUrl()
                r1.append(r2)
                java.lang.String r2 = " failed with "
                r1.append(r2)
                r1.append(r0)
                java.lang.String r1 = r1.toString()
                r11.trace(r1)
                throw r0
            L_0x0138:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull C9972eyd3OXAZgV eyd3oxazgv, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
            return ((AnonymousClass1) create(eyd3oxazgv, eyd3oxazgv2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultResponseValidationKt$addDefaultResponseValidation$1(Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.$this_addDefaultResponseValidation = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OyIbF7L6XB) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "$this$HttpResponseValidator");
        oyIbF7L6XB.DxDJysLV5r(this.$this_addDefaultResponseValidation.DxDJysLV5r());
        oyIbF7L6XB.BsUTWEAMAI(new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null));
    }
}
