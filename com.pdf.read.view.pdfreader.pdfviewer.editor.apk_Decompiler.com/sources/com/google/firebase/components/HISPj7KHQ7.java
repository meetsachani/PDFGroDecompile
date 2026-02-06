package com.google.firebase.components;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.inject.Provider;
import java.util.Map;

public final /* synthetic */ class HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ HISPj7KHQ7(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = obj2;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ((OptionalProvider) this.o0000OOO).set((Provider) this.o0000OO);
                return;
            case 1:
                ((LazySet) this.o0000OOO).add((Provider) this.o0000OO);
                return;
            default:
                ((EventHandler) ((Map.Entry) this.o0000OOO).getKey()).handle((Event) this.o0000OO);
                return;
        }
    }
}
