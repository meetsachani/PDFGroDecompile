package com.ironsource;

import android.util.Log;
import com.ironsource.l9;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class n9 implements rf {
    @NotNull
    private final k9 a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<vh, Object> f5019b;
    @NotNull
    private final wf c;
    @NotNull
    private final s9 d;
    private final String e = "n9";
    @NotNull
    private vh f;
    private long g;
    @NotNull
    private final gq h;
    @NotNull
    private String i;

    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Result<? extends vh>, Unit> {
        public a(Object obj) {
            super(1, obj, n9.class, "onHtmlDownloadFinished", "onHtmlDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        public final void a(@NotNull Object obj) {
            ((n9) this.receiver).b(obj);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Result) obj).m4400unboximpl());
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Result<? extends JSONObject>, Unit> {
        public b(Object obj) {
            super(1, obj, n9.class, "onAbTestDownloadFinished", "onAbTestDownloadFinished(Ljava/lang/Object;)V", 0);
        }

        public final void a(@NotNull Object obj) {
            ((n9) this.receiver).a(obj);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a(((Result) obj).m4400unboximpl());
            return Unit.INSTANCE;
        }
    }

    public n9(@NotNull k9 k9Var, @NotNull Function1<? super vh, ? extends Object> function1, @NotNull wf wfVar, @NotNull s9 s9Var) {
        C8255OooO0o0.OooOOO0(k9Var, "config");
        C8255OooO0o0.OooOOO0(function1, "onFinish");
        C8255OooO0o0.OooOOO0(wfVar, "downloadManager");
        C8255OooO0o0.OooOOO0(s9Var, "currentTimeProvider");
        this.a = k9Var;
        this.f5019b = function1;
        this.c = wfVar;
        this.d = s9Var;
        this.f = new vh(k9Var.b(), "mobileController_0.html");
        this.g = s9Var.a();
        this.h = new gq(k9Var.c());
        this.i = "";
    }

    private final m9 a(String str) {
        return new m9(new vw(this.h, str), this.a.b() + "/mobileController_" + str + ".html", this.c, new a(this));
    }

    @NotNull
    public vh b() {
        return this.f;
    }

    @NotNull
    public final s9 c() {
        return this.d;
    }

    @NotNull
    public final Function1<vh, Object> d() {
        return this.f5019b;
    }

    public void a() {
        this.g = this.d.a();
        d dVar = new d(this.h);
        new c(dVar, this.a.b() + "/temp", this.c, new b(this)).l();
    }

    /* access modifiers changed from: private */
    public final void b(Object obj) {
        if (Result.m4398isSuccessimpl(obj)) {
            vh vhVar = (vh) (Result.m4397isFailureimpl(obj) ? null : obj);
            if (!C8255OooO0o0.OooO0o(vhVar != null ? vhVar.getAbsolutePath() : null, this.f.getAbsolutePath())) {
                try {
                    IronSourceStorageUtils.deleteFile(this.f);
                    C8255OooO0o0.OooOO0(vhVar);
                    OyIbF7L6XB.Oooo00O(vhVar, this.f);
                } catch (Exception e2) {
                    q9.d().a((Throwable) e2);
                    Log.e(this.e, "Unable to copy downloaded mobileController.html to cache folder: " + e2.getMessage());
                }
                C8255OooO0o0.OooOO0(vhVar);
                this.f = vhVar;
            }
            new l9.b(this.a.d(), this.g, this.d).a();
        } else {
            new l9.a(this.a.d()).a();
        }
        Function1<vh, Object> function1 = this.f5019b;
        if (Result.m4397isFailureimpl(obj)) {
            obj = null;
        }
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void a(Object obj) {
        m9 a2;
        if (Result.m4397isFailureimpl(obj)) {
            obj = null;
        }
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject == null || C8255OooO0o0.OooO0o(jSONObject.optString("htmlBuildNumber"), "")) {
            a2 = a("0");
        } else {
            SDKUtils.updateControllerConfig("abTestMap", jSONObject);
            String string = jSONObject.getString("htmlBuildNumber");
            C8255OooO0o0.OooOO0o(string, "abTestMapAsJson.getString(\"htmlBuildNumber\")");
            this.i = string;
            a2 = a(string);
            if (a2.h()) {
                vh j = a2.j();
                this.f = j;
                this.f5019b.invoke(j);
                return;
            }
        }
        a2.l();
    }

    public boolean a(@NotNull vh vhVar) {
        C8255OooO0o0.OooOOO0(vhVar, "file");
        String name = vhVar.getName();
        C8255OooO0o0.OooOO0o(name, "file.name");
        return new Regex("mobileController(_\\d+)?\\.html").matches(name);
    }
}
