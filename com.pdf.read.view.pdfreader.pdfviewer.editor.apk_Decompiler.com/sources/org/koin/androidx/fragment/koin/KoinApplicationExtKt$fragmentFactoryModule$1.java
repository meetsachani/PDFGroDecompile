package org.koin.androidx.fragment.koin;

import androidx.fragment.app.C0362OooO0oO;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOOOO00o.eyd3OXAZgV;
import oOOO0O0O.oOOOO0O.C9244HISPj7KHQ7;
import oOOO0O0O.oOOOO0o.C9248eyd3OXAZgV;
import oOOO0O0O.oOOOO0o0.C9250Wja3o2vx62;
import oOOO0O0O.oOOOoo00.C9554Wja3o2vx62;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.HISPj7KHQ7;
import org.koin.core.definition.Kind;

final class KoinApplicationExtKt$fragmentFactoryModule$1 extends Lambda implements Function1<C9244HISPj7KHQ7, Unit> {
    public static final KoinApplicationExtKt$fragmentFactoryModule$1 INSTANCE = new KoinApplicationExtKt$fragmentFactoryModule$1();

    public KoinApplicationExtKt$fragmentFactoryModule$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C9244HISPj7KHQ7) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [org.koin.core.instance.HISPj7KHQ7, oOOO0O0O.oOOOO00o.eyd3OXAZgV] */
    public final void invoke(@NotNull C9244HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$module");
        AnonymousClass1 r5 = AnonymousClass1.INSTANCE;
        ? eyd3oxazgv = new eyd3OXAZgV(new HISPj7KHQ7(C9248eyd3OXAZgV.rootScopeQualifier, C8256OooO0oO.Wja3o2vx62(C0362OooO0oO.class), (C9250Wja3o2vx62) null, r5, Kind.Singleton, EmptyList.INSTANCE));
        hISPj7KHQ7.R7N8DF4OVS(eyd3oxazgv);
        if (hISPj7KHQ7.BsUTWEAMAI()) {
            hISPj7KHQ7.cWbN6pumKk(eyd3oxazgv);
        }
        new C9554Wja3o2vx62(hISPj7KHQ7, eyd3oxazgv);
    }
}
