package oOOO0O0O.o00O0OoO;

import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: oOOO0O0O.o00O0OoO.OooOO0  reason: case insensitive filesystem */
public final class C2179OooOO0 {
    private final C2170OooO constructorSupplier;
    private final AtomicBoolean extensionLoaded = new AtomicBoolean(false);
    private Constructor<? extends C2185OooOOOo> extractorConstructor;

    public C2179OooOO0(C2170OooO oooO) {
        this.constructorSupplier = oooO;
    }

    public final C2185OooOOOo HISPj7KHQ7(Object... objArr) {
        Constructor<? extends C2185OooOOOo> constructor;
        synchronized (this.extensionLoaded) {
            if (this.extensionLoaded.get()) {
                constructor = this.extractorConstructor;
            } else {
                try {
                    constructor = this.constructorSupplier.HISPj7KHQ7();
                } catch (ClassNotFoundException unused) {
                    this.extensionLoaded.set(true);
                    constructor = this.extractorConstructor;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
        }
        if (constructor == null) {
            return null;
        }
        try {
            return (C2185OooOOOo) constructor.newInstance(objArr);
        } catch (Exception e2) {
            throw new IllegalStateException("Unexpected error creating extractor", e2);
        }
    }
}
