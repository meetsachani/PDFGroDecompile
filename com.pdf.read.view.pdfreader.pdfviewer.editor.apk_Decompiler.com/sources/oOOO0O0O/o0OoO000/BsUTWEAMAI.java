package oOOO0O0O.o0OOo000;

import android.content.Context;
import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.o0OOo00.DxDJysLV5r;
import oOOO0O0O.o0OOo00.R7N8DF4OVS;
import oOOO0O0O.o0OOo0O0.C4212BsUTWEAMAI;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class BsUTWEAMAI implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 clockProvider;
    private final C8196HISPj7KHQ7 configProvider;
    private final C8196HISPj7KHQ7 contextProvider;
    private final C8196HISPj7KHQ7 eventStoreProvider;

    public BsUTWEAMAI(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, DxDJysLV5r dxDJysLV5r, C4212BsUTWEAMAI bsUTWEAMAI) {
        this.contextProvider = hISPj7KHQ7;
        this.eventStoreProvider = hISPj7KHQ72;
        this.configProvider = dxDJysLV5r;
        this.clockProvider = bsUTWEAMAI;
    }

    public final Object get() {
        C4214HISPj7KHQ7 hISPj7KHQ7 = (C4214HISPj7KHQ7) this.clockProvider.get();
        return new DxDJysLV5r((Context) this.contextProvider.get(), (oOOO0O0O.o0OOo00O.BsUTWEAMAI) this.eventStoreProvider.get(), (R7N8DF4OVS) this.configProvider.get());
    }
}
