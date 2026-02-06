package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.vc;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class c implements hb<JSONObject> {
    @NotNull
    private final yc a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4656b;
    @NotNull
    private final wf c;
    @NotNull
    private final Function1<Result<? extends JSONObject>, Unit> d;
    @NotNull
    private vh e = new vh(b(), d9.h);

    public c(@NotNull yc ycVar, @NotNull String str, @NotNull wf wfVar, @NotNull Function1<? super Result<? extends JSONObject>, Unit> function1) {
        C8255OooO0o0.OooOOO0(ycVar, vc.c.a);
        C8255OooO0o0.OooOOO0(str, "destinationPath");
        C8255OooO0o0.OooOOO0(wfVar, "downloadManager");
        C8255OooO0o0.OooOOO0(function1, "onFinish");
        this.a = ycVar;
        this.f4656b = str;
        this.c = wfVar;
        this.d = function1;
    }

    public void a(@NotNull vh vhVar) {
        C8255OooO0o0.OooOOO0(vhVar, "file");
        if (C8255OooO0o0.OooO0o(vhVar.getName(), d9.h)) {
            try {
                i().invoke(Result.m4390boximpl(Result.m4391constructorimpl(c(vhVar))));
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                i().invoke(Result.m4390boximpl(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(e2))));
            }
        }
    }

    @NotNull
    public String b() {
        return this.f4656b;
    }

    @NotNull
    public yc c() {
        return this.a;
    }

    @NotNull
    public Function1<Result<? extends JSONObject>, Unit> i() {
        return this.d;
    }

    @NotNull
    public vh j() {
        return this.e;
    }

    @NotNull
    public wf k() {
        return this.c;
    }

    private final JSONObject c(vh vhVar) {
        return new JSONObject(IronSourceStorageUtils.readFile(vhVar));
    }

    public void a(@Nullable vh vhVar, @NotNull nh nhVar) {
        C8255OooO0o0.OooOOO0(nhVar, "error");
        Function1<Result<? extends JSONObject>, Unit> i = i();
        i.invoke(Result.m4390boximpl(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new Exception("Unable to download abTestMap.json: " + nhVar.b())))));
    }

    public void b(@NotNull vh vhVar) {
        C8255OooO0o0.OooOOO0(vhVar, "<set-?>");
        this.e = vhVar;
    }
}
