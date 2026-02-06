package com.ironsource;

import com.ironsource.vc;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class m9 implements hb<vh> {
    @NotNull
    private final yc a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4910b;
    @NotNull
    private final wf c;
    @NotNull
    private final Function1<Result<? extends vh>, Unit> d;
    @NotNull
    private vh e = new vh(b());

    public m9(@NotNull yc ycVar, @NotNull String str, @NotNull wf wfVar, @NotNull Function1<? super Result<? extends vh>, Unit> function1) {
        C8255OooO0o0.OooOOO0(ycVar, vc.c.a);
        C8255OooO0o0.OooOOO0(str, "destinationPath");
        C8255OooO0o0.OooOOO0(wfVar, "downloadManager");
        C8255OooO0o0.OooOOO0(function1, "onFinish");
        this.a = ycVar;
        this.f4910b = str;
        this.c = wfVar;
        this.d = function1;
    }

    public void a(@NotNull vh vhVar) {
        C8255OooO0o0.OooOOO0(vhVar, "file");
        i().invoke(Result.m4390boximpl(Result.m4391constructorimpl(vhVar)));
    }

    @NotNull
    public String b() {
        return this.f4910b;
    }

    @NotNull
    public yc c() {
        return this.a;
    }

    @NotNull
    public Function1<Result<? extends vh>, Unit> i() {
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

    public void a(@Nullable vh vhVar, @NotNull nh nhVar) {
        C8255OooO0o0.OooOOO0(nhVar, "error");
        Function1<Result<? extends vh>, Unit> i = i();
        i.invoke(Result.m4390boximpl(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new Exception("Unable to download mobileController.html: " + nhVar.b())))));
    }

    public void b(@NotNull vh vhVar) {
        C8255OooO0o0.OooOOO0(vhVar, "<set-?>");
        this.e = vhVar;
    }
}
