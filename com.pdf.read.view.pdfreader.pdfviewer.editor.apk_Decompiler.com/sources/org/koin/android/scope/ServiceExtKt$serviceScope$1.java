package org.koin.android.scope;

import android.app.Service;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0oO.C9233HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.HISPj7KHQ7;

final class ServiceExtKt$serviceScope$1 extends Lambda implements Function0<HISPj7KHQ7> {
    final /* synthetic */ Service $this_serviceScope;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ServiceExtKt$serviceScope$1(Service service) {
        super(0);
        this.$this_serviceScope = service;
    }

    @NotNull
    public final HISPj7KHQ7 invoke() {
        Service service = this.$this_serviceScope;
        C8255OooO0o0.OooOOO0(service, "<this>");
        if (service instanceof C9233HISPj7KHQ7) {
            oOOO0O0O.oOOOO0OO.HISPj7KHQ7 OooOO0o = C8252OooO0OO.OooOO0o(service);
            HISPj7KHQ7 cWbN6pumKk = OooOO0o.cWbN6pumKk(C8255OooO0o0.Oooo0OO(service));
            return cWbN6pumKk == null ? OooOO0o.Wja3o2vx62(C8255OooO0o0.Oooo0OO(service), C8255OooO0o0.Oooo0o0(service), service) : cWbN6pumKk;
        }
        throw new IllegalStateException("Service should implement AndroidScopeComponent".toString());
    }
}
