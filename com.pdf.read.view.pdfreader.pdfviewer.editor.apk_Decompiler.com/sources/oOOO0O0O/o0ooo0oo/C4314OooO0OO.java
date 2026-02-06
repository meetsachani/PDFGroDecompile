package oOOO0O0O.o0OOo0oO;

import androidx.annotation.Nullable;
import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: oOOO0O0O.o0OOo0oO.OooO0OO  reason: case insensitive filesystem */
public final class C4314OooO0OO {
    private final C4313OooO0O0 constructorSupplier;
    private final AtomicBoolean extensionLoaded = new AtomicBoolean(false);
    @Nullable
    private Constructor<? extends C4316OooO0o> extractorConstructor;

    public C4314OooO0OO(C4313OooO0O0 oooO0O0) {
        this.constructorSupplier = oooO0O0;
    }

    public final C4316OooO0o HISPj7KHQ7(Object... objArr) {
        Constructor<? extends C4316OooO0o> constructor;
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
            return (C4316OooO0o) constructor.newInstance(objArr);
        } catch (Exception e2) {
            throw new IllegalStateException("Unexpected error creating extractor", e2);
        }
    }
}
