package oOOO0O0O.oOOOO0OO;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;
import oOOO0O0O.oOOOO0O0.Wja3o2vx62;
import oOOO0O0O.oOOOO0O0.eyd3OXAZgV;
import oOOO0O0O.oOOOO0o.C9246HISPj7KHQ7;
import oOOO0O0O.oOOOO0o.C9247Wja3o2vx62;
import oOOO0O0O.oOOOO0o.C9248eyd3OXAZgV;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9251eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.koin.core.logger.Level;

public final class HISPj7KHQ7 {
    @NotNull
    private final oOOO0O0O.oOOOO00O.HISPj7KHQ7 extensionManager = new oOOO0O0O.oOOOO00O.HISPj7KHQ7(this);
    @NotNull
    private final C9246HISPj7KHQ7 instanceRegistry = new C9246HISPj7KHQ7(this);
    @NotNull
    private Wja3o2vx62 logger = new Wja3o2vx62(Level.NONE);
    @NotNull
    private final C9247Wja3o2vx62 propertyRegistry = new C9247Wja3o2vx62(this);
    @NotNull
    private final C9248eyd3OXAZgV scopeRegistry = new C9248eyd3OXAZgV(this);

    public final Wja3o2vx62 BsUTWEAMAI() {
        return this.logger;
    }

    public final C9246HISPj7KHQ7 DxDJysLV5r() {
        return this.instanceRegistry;
    }

    public final void HISPj7KHQ7() {
        this.logger.HISPj7KHQ7("Create eager instances ...");
        long nanoTime = System.nanoTime();
        this.instanceRegistry.HISPj7KHQ7();
        double doubleValue = ((Number) new Pair(Unit.INSTANCE, Double.valueOf(((double) (System.nanoTime() - nanoTime)) / 1000000.0d)).getSecond()).doubleValue();
        Wja3o2vx62 wja3o2vx62 = this.logger;
        wja3o2vx62.HISPj7KHQ7("Created eager instances in " + doubleValue + " ms");
    }

    public final void OooO00o(eyd3OXAZgV eyd3oxazgv) {
        this.logger = eyd3oxazgv;
    }

    public final void OyIbF7L6XB(List list, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(list, "modules");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C8258OooOO0.OooOo0(list, linkedHashSet);
        this.instanceRegistry.eyd3OXAZgV(linkedHashSet, z);
        this.scopeRegistry.R7N8DF4OVS(linkedHashSet);
        if (z2) {
            HISPj7KHQ7();
        }
    }

    public final Object R7N8DF4OVS(C8267cWbN6pumKk cwbn6pumkk, C9249HISPj7KHQ7 hISPj7KHQ7, Function0 function0) {
        return this.scopeRegistry.DxDJysLV5r().cWbN6pumKk(function0, cwbn6pumkk, hISPj7KHQ7);
    }

    public final C9248eyd3OXAZgV SJowARcXwM() {
        return this.scopeRegistry;
    }

    public final org.koin.core.scope.HISPj7KHQ7 Wja3o2vx62(String str, C9251eyd3OXAZgV eyd3oxazgv, Object obj) {
        C8255OooO0o0.OooOOO0(str, "scopeId");
        return this.scopeRegistry.Wja3o2vx62(str, eyd3oxazgv, obj);
    }

    public final org.koin.core.scope.HISPj7KHQ7 cWbN6pumKk(String str) {
        C8255OooO0o0.OooOOO0(str, "scopeId");
        return this.scopeRegistry.BsUTWEAMAI(str);
    }

    public final Object eyd3OXAZgV(C8267cWbN6pumKk cwbn6pumkk, C9249HISPj7KHQ7 hISPj7KHQ7, Function0 function0) {
        return this.scopeRegistry.DxDJysLV5r().DxDJysLV5r(function0, cwbn6pumkk, hISPj7KHQ7);
    }
}
