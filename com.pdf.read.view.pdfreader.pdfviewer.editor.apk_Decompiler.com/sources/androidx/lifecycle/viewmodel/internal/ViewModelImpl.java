package androidx.lifecycle.viewmodel.internal;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

public final class ViewModelImpl {
    /* access modifiers changed from: private */
    public final Set<AutoCloseable> closeables;
    private volatile boolean isCleared;
    /* access modifiers changed from: private */
    public final Map<String, AutoCloseable> keyToCloseables;
    private final SynchronizedObject lock;

    public ViewModelImpl() {
        this.lock = new SynchronizedObject();
        this.keyToCloseables = new LinkedHashMap();
        this.closeables = new LinkedHashSet();
    }

    /* access modifiers changed from: private */
    public final void closeWithRuntimeException(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                autoCloseable.close();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(autoCloseable, "closeable");
        if (this.isCleared) {
            closeWithRuntimeException(autoCloseable);
            return;
        }
        synchronized (this.lock) {
            autoCloseable2 = (AutoCloseable) this.keyToCloseables.put(str, autoCloseable);
        }
        closeWithRuntimeException(autoCloseable2);
    }

    public final void clear() {
        if (!this.isCleared) {
            this.isCleared = true;
            synchronized (this.lock) {
                try {
                    for (AutoCloseable access$closeWithRuntimeException : this.keyToCloseables.values()) {
                        closeWithRuntimeException(access$closeWithRuntimeException);
                    }
                    for (AutoCloseable access$closeWithRuntimeException2 : this.closeables) {
                        closeWithRuntimeException(access$closeWithRuntimeException2);
                    }
                    this.closeables.clear();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final <T extends AutoCloseable> T getCloseable(String str) {
        T t;
        C8255OooO0o0.OooOOO0(str, "key");
        synchronized (this.lock) {
            t = (AutoCloseable) this.keyToCloseables.get(str);
        }
        return t;
    }

    public ViewModelImpl(C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "viewModelScope");
        this.lock = new SynchronizedObject();
        this.keyToCloseables = new LinkedHashMap();
        this.closeables = new LinkedHashSet();
        addCloseable(CloseableCoroutineScopeKt.VIEW_MODEL_SCOPE_KEY, CloseableCoroutineScopeKt.asCloseable(oooOo0));
    }

    public final void addCloseable(AutoCloseable autoCloseable) {
        C8255OooO0o0.OooOOO0(autoCloseable, "closeable");
        if (this.isCleared) {
            closeWithRuntimeException(autoCloseable);
            return;
        }
        synchronized (this.lock) {
            this.closeables.add(autoCloseable);
            Unit unit = Unit.INSTANCE;
        }
    }

    public ViewModelImpl(AutoCloseable... autoCloseableArr) {
        C8255OooO0o0.OooOOO0(autoCloseableArr, "closeables");
        this.lock = new SynchronizedObject();
        this.keyToCloseables = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.closeables = linkedHashSet;
        C8182OooOOOo.o0Oo0oo(linkedHashSet, autoCloseableArr);
    }

    public ViewModelImpl(C8365OooOo0 oooOo0, AutoCloseable... autoCloseableArr) {
        C8255OooO0o0.OooOOO0(oooOo0, "viewModelScope");
        C8255OooO0o0.OooOOO0(autoCloseableArr, "closeables");
        this.lock = new SynchronizedObject();
        this.keyToCloseables = new LinkedHashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.closeables = linkedHashSet;
        addCloseable(CloseableCoroutineScopeKt.VIEW_MODEL_SCOPE_KEY, CloseableCoroutineScopeKt.asCloseable(oooOo0));
        C8182OooOOOo.o0Oo0oo(linkedHashSet, autoCloseableArr);
    }
}
