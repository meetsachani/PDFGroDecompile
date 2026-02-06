package com.ironsource;

import com.ironsource.sdk.utils.IronSourceStorageUtils;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public interface hb<T> extends rp {
    @NotNull
    String b();

    void b(@NotNull vh vhVar);

    @NotNull
    yc c();

    boolean h() {
        return j().exists();
    }

    @NotNull
    Function1<Result<? extends T>, Unit> i();

    @NotNull
    vh j();

    @NotNull
    wf k();

    void l() {
        k().a(this);
        if (j().exists()) {
            IronSourceStorageUtils.deleteFile(j());
        }
        try {
            k().a(j(), c().value(), 5, 5);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            i().invoke(Result.m4390boximpl(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(e))));
        }
    }
}
