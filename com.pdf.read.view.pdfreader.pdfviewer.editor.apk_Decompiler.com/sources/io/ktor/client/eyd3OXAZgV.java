package io.ktor.client;

import io.ktor.client.engine.android.HISPj7KHQ7;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O00.BsUTWEAMAI;
import oOOO0O0O.oO0Oo00O.C7900HISPj7KHQ7;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public abstract class eyd3OXAZgV {
    @NotNull
    private static final BsUTWEAMAI FACTORY;
    @NotNull
    private static final List<C7900HISPj7KHQ7> engines;

    static {
        BsUTWEAMAI HISPj7KHQ7;
        Class<C7900HISPj7KHQ7> cls = C7900HISPj7KHQ7.class;
        ServiceLoader<S> load = ServiceLoader.load(cls, cls.getClassLoader());
        C8255OooO0o0.OooOO0o(load, "load(it, it.classLoader)");
        List<C7900HISPj7KHQ7> o0000oo0 = OooOO0.o0000oo0(load);
        engines = o0000oo0;
        C7900HISPj7KHQ7 hISPj7KHQ7 = (C7900HISPj7KHQ7) OooOO0.o0000(o0000oo0);
        if (hISPj7KHQ7 == null || (HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7()) == null) {
            throw new IllegalStateException("Failed to find HTTP client engine implementation in the classpath: consider adding client engine dependency. See https://ktor.io/docs/http-client-engines.html".toString());
        }
        FACTORY = HISPj7KHQ7;
    }

    public static final HISPj7KHQ7 HISPj7KHQ7(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "block");
        C8255OooO0o0.OooOOO0(FACTORY, "engineFactory");
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62();
        function1.invoke(wja3o2vx62);
        Function1 eyd3OXAZgV = wja3o2vx62.eyd3OXAZgV();
        C8255OooO0o0.OooOOO0(eyd3OXAZgV, "block");
        io.ktor.client.engine.android.eyd3OXAZgV eyd3oxazgv = new io.ktor.client.engine.android.eyd3OXAZgV();
        eyd3OXAZgV.invoke(eyd3oxazgv);
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(eyd3oxazgv);
        HISPj7KHQ7 hISPj7KHQ72 = new HISPj7KHQ7(hISPj7KHQ7, wja3o2vx62);
        C9868R7N8DF4OVS r7n8df4ovs = hISPj7KHQ72.getCoroutineContext().get(C8362OooOOo0.o0000OO);
        C8255OooO0o0.OooOO0(r7n8df4ovs);
        ((C8395OoooOoO) r7n8df4ovs).Oooo000(new HttpClientKt$HttpClient$2(hISPj7KHQ7));
        return hISPj7KHQ72;
    }
}
