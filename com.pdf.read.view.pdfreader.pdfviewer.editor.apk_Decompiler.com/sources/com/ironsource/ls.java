package com.ironsource;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ls extends ScheduledThreadPoolExecutor {
    @NotNull
    private final Function1<Throwable, Unit> a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Function1<String, Unit> f4903b;

    public static final class a extends Lambda implements Function1<Throwable, Unit> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        public final void a(@Nullable Throwable th) {
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Throwable) obj);
            return Unit.INSTANCE;
        }
    }

    public static final class b extends Lambda implements Function1<String, Unit> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        public final void a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "it");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    public ls() {
        this(0, (Function1) null, (Function1) null, 7, (C8263OyIbF7L6XB) null);
    }

    private final String a(String str) {
        return ls.class.getName() + " RuntimeException caught: " + str;
    }

    public void afterExecute(@Nullable Runnable runnable, @Nullable Throwable th) {
        Function1<Throwable, Unit> function1;
        super.afterExecute(runnable, th);
        if (th != null) {
            this.f4903b.invoke(a(th.toString()));
            this.a.invoke(th);
            return;
        } else if ((runnable instanceof Future) && ((Future) runnable).isDone()) {
            try {
                ((Future) runnable).get();
                return;
            } catch (CancellationException e) {
                e = e;
                q9.d().a(e);
                this.f4903b.invoke(a(e.toString()));
                function1 = this.a;
            } catch (ExecutionException e2) {
                q9.d().a((Throwable) e2);
                this.f4903b.invoke(a(e2.toString()));
                function1 = this.a;
                e = e2.getCause();
            } catch (InterruptedException e3) {
                q9.d().a((Throwable) e3);
                this.f4903b.invoke(a(e3.toString()));
                Thread.currentThread().interrupt();
                return;
            }
        } else {
            return;
        }
        function1.invoke(e);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ls(int i, @NotNull Function1<? super Throwable, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        super(i, new qk());
        C8255OooO0o0.OooOOO0(function1, "report");
        C8255OooO0o0.OooOOO0(function12, "log");
        this.a = function1;
        this.f4903b = function12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ls(int i, Function1 function1, Function1 function12, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? ms.a() : i, (i2 & 2) != 0 ? a.a : function1, (i2 & 4) != 0 ? b.a : function12);
    }
}
