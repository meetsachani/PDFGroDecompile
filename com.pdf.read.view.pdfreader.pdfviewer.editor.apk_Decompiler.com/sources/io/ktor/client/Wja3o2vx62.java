package io.ktor.client;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O00.DxDJysLV5r;
import oOOO0O0O.oO0O00o0.OooO0OO;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 {
    @NotNull
    private final Map<String, Function1<HISPj7KHQ7, Unit>> customInterceptors = new LinkedHashMap();
    private boolean developmentMode = OooO0O0.Wja3o2vx62();
    @NotNull
    private Function1<DxDJysLV5r, Unit> engineConfig = HttpClientConfig$engineConfig$1.INSTANCE;
    private boolean expectSuccess;
    private boolean followRedirects = true;
    /* access modifiers changed from: private */
    @NotNull
    public final Map<C7721HISPj7KHQ7, Function1<Object, Unit>> pluginConfigurations = new LinkedHashMap();
    @NotNull
    private final Map<C7721HISPj7KHQ7, Function1<HISPj7KHQ7, Unit>> plugins = new LinkedHashMap();
    private boolean useDefaultTransformers = true;

    public final boolean BsUTWEAMAI() {
        return this.followRedirects;
    }

    public final boolean DxDJysLV5r() {
        return this.expectSuccess;
    }

    public final void OooO0O0(Wja3o2vx62 wja3o2vx62) {
        this.followRedirects = wja3o2vx62.followRedirects;
        this.useDefaultTransformers = wja3o2vx62.useDefaultTransformers;
        this.expectSuccess = wja3o2vx62.expectSuccess;
        this.plugins.putAll(wja3o2vx62.plugins);
        this.pluginConfigurations.putAll(wja3o2vx62.pluginConfigurations);
        this.customInterceptors.putAll(wja3o2vx62.customInterceptors);
    }

    public final void OyIbF7L6XB(OooO0OO oooO0OO, Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "configure");
        this.pluginConfigurations.put(oooO0OO.getKey(), new HttpClientConfig$install$2(this.pluginConfigurations.get(oooO0OO.getKey()), function1));
        if (!this.plugins.containsKey(oooO0OO.getKey())) {
            this.plugins.put(oooO0OO.getKey(), new HttpClientConfig$install$3(oooO0OO));
        }
    }

    public final boolean R7N8DF4OVS() {
        return this.useDefaultTransformers;
    }

    public final void SJowARcXwM(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "block");
        this.customInterceptors.put("DefaultTransformers", function1);
    }

    public final boolean Wja3o2vx62() {
        return this.developmentMode;
    }

    public final void cWbN6pumKk(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "client");
        for (Function1 invoke : this.plugins.values()) {
            invoke.invoke(hISPj7KHQ7);
        }
        for (Function1 invoke2 : this.customInterceptors.values()) {
            invoke2.invoke(hISPj7KHQ7);
        }
    }

    public final Function1 eyd3OXAZgV() {
        return this.engineConfig;
    }
}
