package androidx.navigation;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.SavedStateViewModelFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class NavBackStackEntry$defaultFactory$2 extends Lambda implements Function0<SavedStateViewModelFactory> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavBackStackEntry$defaultFactory$2(eyd3OXAZgV eyd3oxazgv) {
        super(0);
        this.this$0 = eyd3oxazgv;
    }

    public final SavedStateViewModelFactory invoke() {
        Context HISPj7KHQ7 = this.this$0.context;
        Application application = null;
        Context applicationContext = HISPj7KHQ7 != null ? HISPj7KHQ7.getApplicationContext() : null;
        if (applicationContext instanceof Application) {
            application = (Application) applicationContext;
        }
        eyd3OXAZgV eyd3oxazgv = this.this$0;
        return new SavedStateViewModelFactory(application, eyd3oxazgv, eyd3oxazgv.eyd3OXAZgV());
    }
}
