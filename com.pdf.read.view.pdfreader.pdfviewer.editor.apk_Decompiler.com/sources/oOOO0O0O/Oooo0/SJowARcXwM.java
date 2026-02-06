package oOOO0O0O.Oooo0;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import java.util.ArrayList;
import java.util.List;

public final class SJowARcXwM {
    private final Lifecycle lifecycle;
    private final List<LifecycleEventObserver> observers = new ArrayList();

    public SJowARcXwM(Lifecycle lifecycle2) {
        this.lifecycle = lifecycle2;
    }

    public final void HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI) {
        this.lifecycle.addObserver(bsUTWEAMAI);
        this.observers.add(bsUTWEAMAI);
    }

    public final void Wja3o2vx62() {
        for (LifecycleEventObserver removeObserver : this.observers) {
            this.lifecycle.removeObserver(removeObserver);
        }
        this.observers.clear();
    }
}
