package com.ironsource;

import android.os.OutcomeReceiver;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class r3 {

    public static final class a implements OutcomeReceiver {
        final /* synthetic */ C9872eyd3OXAZgV<Unit> a;

        public a(C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            this.a = eyd3oxazgv;
        }

        /* renamed from: a */
        public void onError(@NotNull Exception exc) {
            C8255OooO0o0.OooOOO0(exc, "error");
            this.a.resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(exc)));
        }

        public void onResult(@Nullable Object obj) {
            this.a.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
        }
    }

    @NotNull
    public static final OutcomeReceiver a(@NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "<this>");
        return new a(eyd3oxazgv);
    }
}
