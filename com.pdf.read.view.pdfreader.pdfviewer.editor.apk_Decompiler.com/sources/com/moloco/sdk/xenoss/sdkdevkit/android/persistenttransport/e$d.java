package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.a$a;
import io.ktor.client.HISPj7KHQ7;
import io.ktor.client.request.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O00o0.OooOo;
import oOOO0O0O.oO0O0O.C7702OooO0oo;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0O0O.OooOOO0;
import oOOO0O0O.oO0O0O.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8261OooOOO;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9931HISPj7KHQ7;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HttpRequestClientKt$sendPostRequest$2", f = "HttpRequestClient.kt", l = {89}, m = "invokeSuspend")
public final class e$d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Boolean>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6814b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ byte[] e;
    public final /* synthetic */ DxDJysLV5r f;

    public static final class a extends Lambda implements Function1<C7702OooO0oo, Unit> {
        public final /* synthetic */ String a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.a = str;
        }

        public final void a(@NotNull C7702OooO0oo oooO0oo) {
            C8255OooO0o0.OooOOO0(oooO0oo, "$this$headers");
            oooO0oo.DxDJysLV5r(OooOO0.R7N8DF4OVS(), this.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((C7702OooO0oo) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$d(HISPj7KHQ7 hISPj7KHQ7, String str, String str2, byte[] bArr, DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super e$d> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6814b = hISPj7KHQ7;
        this.c = str;
        this.d = str2;
        this.e = bArr;
        this.f = dxDJysLV5r;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((e$d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new e$d(this.f6814b, this.c, this.d, this.e, this.f, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        boolean z = true;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            HISPj7KHQ7 hISPj7KHQ7 = this.f6814b;
            String str = this.c;
            String str2 = this.d;
            byte[] bArr = this.e;
            DxDJysLV5r dxDJysLV5r = this.f;
            io.ktor.client.request.Wja3o2vx62 wja3o2vx62 = new io.ktor.client.request.Wja3o2vx62();
            eyd3OXAZgV.Wja3o2vx62(wja3o2vx62, str);
            if (str2 != null && (!oOOO0O0O.oO0oOo00.OooOO0.o0000Ooo(str2))) {
                eyd3OXAZgV.HISPj7KHQ7(wja3o2vx62, new a(str2));
            }
            Class<byte[]> cls = byte[].class;
            if (bArr == null) {
                wja3o2vx62.OooO00o(C9931HISPj7KHQ7.HISPj7KHQ7);
                C8261OooOOO OooO0Oo = C8256OooO0oO.OooO0Oo(cls);
                wja3o2vx62.OooO0O0(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0o(TypesJVMKt.getJavaType((KType) OooO0Oo), C8256OooO0oO.Wja3o2vx62(cls), OooO0Oo));
            } else if (bArr instanceof C9935R7N8DF4OVS) {
                wja3o2vx62.OooO00o(bArr);
                wja3o2vx62.OooO0O0((C9764HISPj7KHQ7) null);
            } else {
                wja3o2vx62.OooO00o(bArr);
                C8261OooOOO OooO0Oo2 = C8256OooO0oO.OooO0Oo(cls);
                wja3o2vx62.OooO0O0(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOo0o(TypesJVMKt.getJavaType((KType) OooO0Oo2), C8256OooO0oO.Wja3o2vx62(cls), OooO0Oo2));
            }
            C6676OooO0o.OoooOOo(wja3o2vx62, dxDJysLV5r);
            OooOo.eyd3OXAZgV(wja3o2vx62, new a$a(5000));
            wja3o2vx62.OooO0o0(OooOOO0.Post);
            io.ktor.client.statement.Wja3o2vx62 wja3o2vx622 = new io.ktor.client.statement.Wja3o2vx62(wja3o2vx62, hISPj7KHQ7);
            this.a = 1;
            obj = wja3o2vx622.eyd3OXAZgV(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooOOOO R7N8DF4OVS = ((C9972eyd3OXAZgV) obj).R7N8DF4OVS();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debugBuildLog$default(molocoLogger, "HttpClient", "Response status: " + R7N8DF4OVS + " for url: " + this.c, false, 4, (Object) null);
        if (!C8255OooO0o0.OooO0o(R7N8DF4OVS, OooOOOO.OK) && !C8255OooO0o0.OooO0o(R7N8DF4OVS, OooOOOO.NoContent)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
