package org.koin.android.ext.koin;

import android.app.Application;
import android.content.Context;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oOOOO00o.eyd3OXAZgV;
import oOOO0O0O.oOOOO0O.C9244HISPj7KHQ7;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o.C9248eyd3OXAZgV;
import oOOO0O0O.oOOOO0o0.C9250Wja3o2vx62;
import oOOO0O0O.oOOOoo00.C9554Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.Kind;
import org.koin.core.scope.HISPj7KHQ7;

final class KoinExtKt$androidContext$1 extends Lambda implements Function1<C9244HISPj7KHQ7, Unit> {
    final /* synthetic */ Context $androidContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public KoinExtKt$androidContext$1(Context context) {
        super(1);
        this.$androidContext = context;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C9244HISPj7KHQ7) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [org.koin.core.instance.HISPj7KHQ7, oOOO0O0O.oOOOO00o.eyd3OXAZgV] */
    public final void invoke(@NotNull C9244HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$module");
        final Context context = this.$androidContext;
        AnonymousClass1 r5 = new Function2<HISPj7KHQ7, C9245HISPj7KHQ7, Application>() {
            @NotNull
            public final Application invoke(@NotNull HISPj7KHQ7 hISPj7KHQ7, @NotNull C9245HISPj7KHQ7 hISPj7KHQ72) {
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$single");
                C8255OooO0o0.OooOOO0(hISPj7KHQ72, "it");
                return (Application) context;
            }
        };
        ? eyd3oxazgv = new eyd3OXAZgV(new org.koin.core.definition.HISPj7KHQ7(C9248eyd3OXAZgV.rootScopeQualifier, C8256OooO0oO.Wja3o2vx62(Application.class), (C9250Wja3o2vx62) null, r5, Kind.Singleton, EmptyList.INSTANCE));
        hISPj7KHQ7.R7N8DF4OVS(eyd3oxazgv);
        if (hISPj7KHQ7.BsUTWEAMAI()) {
            hISPj7KHQ7.cWbN6pumKk(eyd3oxazgv);
        }
        C9554Wja3o2vx62 wja3o2vx62 = new C9554Wja3o2vx62(hISPj7KHQ7, eyd3oxazgv);
        C8267cWbN6pumKk Wja3o2vx62 = C8256OooO0oO.Wja3o2vx62(Context.class);
        wja3o2vx62.HISPj7KHQ7().eyd3OXAZgV().R7N8DF4OVS(OooOO0.o0000Oo0(Wja3o2vx62, wja3o2vx62.HISPj7KHQ7().eyd3OXAZgV().BsUTWEAMAI()));
        wja3o2vx62.Wja3o2vx62().SJowARcXwM(C9591OooOO0o.OooOo(Wja3o2vx62, wja3o2vx62.HISPj7KHQ7().eyd3OXAZgV().eyd3OXAZgV(), wja3o2vx62.HISPj7KHQ7().eyd3OXAZgV().DxDJysLV5r()), wja3o2vx62.HISPj7KHQ7());
    }
}
