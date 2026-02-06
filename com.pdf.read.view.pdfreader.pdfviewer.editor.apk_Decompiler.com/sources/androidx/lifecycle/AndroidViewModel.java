package androidx.lifecycle;

import android.app.Application;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public class AndroidViewModel extends ViewModel {
    private final Application application;

    public AndroidViewModel(Application application2) {
        C8255OooO0o0.OooOOO0(application2, "application");
        this.application = application2;
    }

    public <T extends Application> T getApplication() {
        T t = this.application;
        C8255OooO0o0.OooOO0O(t, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        return t;
    }
}
