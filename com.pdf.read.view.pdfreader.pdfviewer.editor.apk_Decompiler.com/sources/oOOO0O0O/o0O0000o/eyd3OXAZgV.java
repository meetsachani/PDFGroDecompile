package oOOO0O0O.o0o0000o;

import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.ComponentRuntime;
import com.google.firebase.inject.Provider;

public final /* synthetic */ class eyd3OXAZgV implements Provider {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ ComponentRegistrar Wja3o2vx62;

    public /* synthetic */ eyd3OXAZgV(ComponentRegistrar componentRegistrar, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = componentRegistrar;
    }

    public final Object get() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return ComponentRuntime.lambda$toProviders$1(this.Wja3o2vx62);
            default:
                return ComponentRuntime.Builder.lambda$addComponentRegistrar$0(this.Wja3o2vx62);
        }
    }
}
