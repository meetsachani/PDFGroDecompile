package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import com.facebook.share.internal.ShareConstants;
import com.ironsource.d9;
import com.ironsource.mh;
import com.ironsource.s3;
import com.ironsource.sdk.utils.Logger;
import java.util.concurrent.Executors;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9866OooO00o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class q3 {
    @NotNull
    public static final b a = new b((C8263OyIbF7L6XB) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f5071b = b.class.getName();

    public static final class a {
        @NotNull
        private final String a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final mh.e f5072b;
        @NotNull
        private final String c;
        @NotNull
        private final JSONObject d;

        public a(@NotNull String str, @NotNull mh.e eVar, @NotNull String str2, @NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(eVar, d9.h.m);
            C8255OooO0o0.OooOOO0(str2, "demandSourceName");
            C8255OooO0o0.OooOOO0(jSONObject, "params");
            this.a = str;
            this.f5072b = eVar;
            this.c = str2;
            this.d = jSONObject;
        }

        public static /* synthetic */ a a(a aVar, String str, mh.e eVar, String str2, JSONObject jSONObject, int i, Object obj) {
            if ((i & 1) != 0) {
                str = aVar.a;
            }
            if ((i & 2) != 0) {
                eVar = aVar.f5072b;
            }
            if ((i & 4) != 0) {
                str2 = aVar.c;
            }
            if ((i & 8) != 0) {
                jSONObject = aVar.d;
            }
            return aVar.a(str, eVar, str2, jSONObject);
        }

        @NotNull
        public final mh.e b() {
            return this.f5072b;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        @NotNull
        public final JSONObject d() {
            return this.d;
        }

        @NotNull
        public final String e() {
            return this.c;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            a aVar = (a) obj;
            return C8255OooO0o0.OooO0o(this.a, aVar.a) && this.f5072b == aVar.f5072b && C8255OooO0o0.OooO0o(this.c, aVar.c) && C8255OooO0o0.OooO0o(this.d.toString(), aVar.d.toString());
        }

        @NotNull
        public final String f() {
            return this.a;
        }

        @NotNull
        public final JSONObject g() {
            return this.d;
        }

        @NotNull
        public final mh.e h() {
            return this.f5072b;
        }

        public int hashCode() {
            return super.hashCode();
        }

        @NotNull
        public final JSONObject i() {
            JSONObject put = new JSONObject(this.d.toString()).put(d9.h.m, this.f5072b).put("demandSourceName", this.c);
            C8255OooO0o0.OooOO0o(put, "JSONObject(params.toStri…eName\", demandSourceName)");
            return put;
        }

        @NotNull
        public String toString() {
            return "CallbackResult(name=" + this.a + ", productType=" + this.f5072b + ", demandSourceName=" + this.c + ", params=" + this.d + ')';
        }

        @NotNull
        public final a a(@NotNull String str, @NotNull mh.e eVar, @NotNull String str2, @NotNull JSONObject jSONObject) {
            C8255OooO0o0.OooOOO0(str, "name");
            C8255OooO0o0.OooOOO0(eVar, d9.h.m);
            C8255OooO0o0.OooOOO0(str2, "demandSourceName");
            C8255OooO0o0.OooOOO0(jSONObject, "params");
            return new a(str, eVar, str2, jSONObject);
        }

        @NotNull
        public final String a() {
            return this.a;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    @C8241eyd3OXAZgV(c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionClick$1", f = "AndroidSandboxJSHandler.kt", l = {80}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q3 f5073b;
        final /* synthetic */ MeasurementManager c;
        final /* synthetic */ Uri d;
        final /* synthetic */ MotionEvent e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(q3 q3Var, MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, C9872eyd3OXAZgV<? super c> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f5073b = q3Var;
            this.c = measurementManager;
            this.d = uri;
            this.e = motionEvent;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((c) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new c(this.f5073b, this.c, this.d, this.e, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                q3 q3Var = this.f5073b;
                MeasurementManager measurementManager = this.c;
                Uri uri = this.d;
                C8255OooO0o0.OooOO0o(uri, ShareConstants.MEDIA_URI);
                MotionEvent motionEvent = this.e;
                this.a = 1;
                if (q3Var.a(measurementManager, uri, motionEvent, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    @C8241eyd3OXAZgV(c = "com.ironsource.sdk.controller.androidSandbox.AndroidSandboxJSHandler$handleAttributionImpression$1", f = "AndroidSandboxJSHandler.kt", l = {60}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q3 f5074b;
        final /* synthetic */ MeasurementManager c;
        final /* synthetic */ Uri d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(q3 q3Var, MeasurementManager measurementManager, Uri uri, C9872eyd3OXAZgV<? super d> eyd3oxazgv) {
            super(2, eyd3oxazgv);
            this.f5074b = q3Var;
            this.c = measurementManager;
            this.d = uri;
        }

        @Nullable
        /* renamed from: a */
        public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((d) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new d(this.f5074b, this.c, this.d, eyd3oxazgv);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                q3 q3Var = this.f5074b;
                MeasurementManager measurementManager = this.c;
                Uri uri = this.d;
                C8255OooO0o0.OooOO0o(uri, ShareConstants.MEDIA_URI);
                this.a = 1;
                if (q3Var.a(measurementManager, uri, (MotionEvent) null, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    private final a a(Context context, s3.a aVar) {
        MeasurementManager a2 = i1.a(context);
        if (a2 == null) {
            Logger.i(f5071b, "could not obtain measurement manager");
            return a((s3) aVar, "could not obtain measurement manager");
        }
        try {
            if (aVar instanceof s3.a.b) {
                return a(aVar, a2);
            }
            if (aVar instanceof s3.a.C0140a) {
                return a((s3.a.C0140a) aVar, a2);
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e) {
            return a((s3) aVar, C3038OoooO.OooO0Oo(e, C5436HISPj7KHQ7.SJowARcXwM(e, "failed to handle attribution, message: ")));
        }
    }

    @NotNull
    public final a a(@NotNull Context context, @NotNull s3 s3Var) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(s3Var, "message");
        if (s3Var instanceof s3.a) {
            return a(context, (s3.a) s3Var);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final a a(s3.a.C0140a aVar, MeasurementManager measurementManager) {
        Uri parse = Uri.parse(aVar.getUrl());
        long uptimeMillis = SystemClock.uptimeMillis();
        MeasurementManager measurementManager2 = measurementManager;
        Object unused = HISPj7KHQ7.OyIbF7L6XB(EmptyCoroutineContext.INSTANCE, new c(this, measurementManager2, parse, MotionEvent.obtain(uptimeMillis, uptimeMillis, aVar.m(), (float) aVar.n().c(), (float) aVar.n().d(), aVar.o()), (C9872eyd3OXAZgV<? super c>) null));
        return a(aVar);
    }

    private final a a(s3.a aVar) {
        JSONObject put = new JSONObject().put("params", new JSONObject().put("type", aVar instanceof s3.a.C0140a ? "click" : "impression"));
        String c2 = aVar.c();
        mh.e b2 = aVar.b();
        String d2 = aVar.d();
        C8255OooO0o0.OooOO0o(put, "params");
        return new a(c2, b2, d2, put);
    }

    private final a a(s3.a aVar, MeasurementManager measurementManager) {
        Object unused = HISPj7KHQ7.OyIbF7L6XB(EmptyCoroutineContext.INSTANCE, new d(this, measurementManager, Uri.parse(aVar.getUrl()), (C9872eyd3OXAZgV<? super d>) null));
        return a(aVar);
    }

    private final a a(s3 s3Var, String str) {
        JSONObject put = new JSONObject().put("reason", str).put("type", s3Var instanceof s3.a.C0140a ? "click" : "impression");
        String a2 = s3Var.a();
        mh.e b2 = s3Var.b();
        String d2 = s3Var.d();
        JSONObject put2 = new JSONObject().put("params", put);
        C8255OooO0o0.OooOO0o(put2, "JSONObject().put(\"params\", payload)");
        return new a(a2, b2, d2, put2);
    }

    /* access modifiers changed from: private */
    public final Object a(MeasurementManager measurementManager, Uri uri, MotionEvent motionEvent, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        C9866OooO00o oooO00o = new C9866OooO00o(C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        measurementManager.registerSource(uri, motionEvent, Executors.newSingleThreadExecutor(), r3.a(oooO00o));
        Object HISPj7KHQ7 = oooO00o.HISPj7KHQ7();
        if (HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED) {
            return HISPj7KHQ7;
        }
        return Unit.INSTANCE;
    }
}
