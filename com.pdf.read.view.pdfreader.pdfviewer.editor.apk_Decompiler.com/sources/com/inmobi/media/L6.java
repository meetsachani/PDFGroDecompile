package com.inmobi.media;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0oo0OOO.C6521OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class L6 {
    public static void a(A6 a6, long j, int i) {
        C8255OooO0o0.OooOOO0(a6, "dao");
        if (!M6.d.getAndSet(true)) {
            Xc.a.schedule(new C6521OooO0O0(a6, j, i, 0), 10000, TimeUnit.MILLISECONDS);
        }
    }

    public static final void b(A6 a6, long j, int i) {
        C8255OooO0o0.OooOOO0(a6, "$dao");
        for (C6101z6 z6Var : R1.a(a6, "id NOT IN (SELECT id FROM ( SELECT id FROM logs_v2 WHERE saveTimestamp > " + j + " ORDER BY saveTimestamp DESC LIMIT " + i + ") AS foo);", (String[]) null, (String) null, (String) null, (String) null, (Integer) null, 62)) {
            if (z6Var != null) {
                N6.a(z6Var.a);
                a6.a(z6Var);
            }
        }
        M6.d.set(false);
    }

    public static Object a(Function0 function0) {
        Semaphore semaphore;
        C8255OooO0o0.OooOOO0(function0, "run");
        try {
            semaphore = M6.c;
            semaphore.acquire();
            function0.invoke();
        } catch (Exception e) {
            try {
                C6058w5 w5Var = C6058w5.a;
                C6058w5.d.a(new C5777d2(e));
                semaphore = M6.c;
            } catch (Throwable th) {
                return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
        }
        semaphore.release();
        return Result.m4391constructorimpl(Unit.INSTANCE);
    }
}
