package androidx.lifecycle;

import androidx.lifecycle.viewmodel.internal.ViewModelImpl;
import java.io.Closeable;
import java.util.Arrays;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;

public abstract class ViewModel {
    private final ViewModelImpl impl;

    public ViewModel() {
        this.impl = new ViewModelImpl();
    }

    public final void addCloseable(String str, AutoCloseable autoCloseable) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(autoCloseable, "closeable");
        ViewModelImpl viewModelImpl = this.impl;
        if (viewModelImpl != null) {
            viewModelImpl.addCloseable(str, autoCloseable);
        }
    }

    public final void clear$lifecycle_viewmodel_release() {
        ViewModelImpl viewModelImpl = this.impl;
        if (viewModelImpl != null) {
            viewModelImpl.clear();
        }
        onCleared();
    }

    public final <T extends AutoCloseable> T getCloseable(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        ViewModelImpl viewModelImpl = this.impl;
        if (viewModelImpl != null) {
            return viewModelImpl.getCloseable(str);
        }
        return null;
    }

    public void onCleared() {
    }

    public void addCloseable(AutoCloseable autoCloseable) {
        C8255OooO0o0.OooOOO0(autoCloseable, "closeable");
        ViewModelImpl viewModelImpl = this.impl;
        if (viewModelImpl != null) {
            viewModelImpl.addCloseable(autoCloseable);
        }
    }

    public ViewModel(C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "viewModelScope");
        this.impl = new ViewModelImpl(oooOo0);
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ void addCloseable(Closeable closeable) {
        C8255OooO0o0.OooOOO0(closeable, "closeable");
        ViewModelImpl viewModelImpl = this.impl;
        if (viewModelImpl != null) {
            viewModelImpl.addCloseable(closeable);
        }
    }

    public ViewModel(AutoCloseable... autoCloseableArr) {
        C8255OooO0o0.OooOOO0(autoCloseableArr, "closeables");
        this.impl = new ViewModelImpl((AutoCloseable[]) Arrays.copyOf(autoCloseableArr, autoCloseableArr.length));
    }

    public ViewModel(C8365OooOo0 oooOo0, AutoCloseable... autoCloseableArr) {
        C8255OooO0o0.OooOOO0(oooOo0, "viewModelScope");
        C8255OooO0o0.OooOOO0(autoCloseableArr, "closeables");
        this.impl = new ViewModelImpl(oooOo0, (AutoCloseable[]) Arrays.copyOf(autoCloseableArr, autoCloseableArr.length));
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ ViewModel(Closeable... closeableArr) {
        C8255OooO0o0.OooOOO0(closeableArr, "closeables");
        this.impl = new ViewModelImpl((AutoCloseable[]) Arrays.copyOf(closeableArr, closeableArr.length));
    }
}
