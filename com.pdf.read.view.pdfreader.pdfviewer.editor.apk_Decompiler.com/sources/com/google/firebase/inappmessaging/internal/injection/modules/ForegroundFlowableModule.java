package com.google.firebase.inappmessaging.internal.injection.modules;

import android.app.Application;
import com.google.firebase.inappmessaging.dagger.Module;
import com.google.firebase.inappmessaging.dagger.Provides;
import com.google.firebase.inappmessaging.internal.ForegroundNotifier;
import com.google.firebase.inappmessaging.internal.injection.qualifiers.AppForeground;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0OOOo.C7812HISPj7KHQ7;

@Module
public class ForegroundFlowableModule {
    @AppForeground
    @Provides
    public C7812HISPj7KHQ7 providesAppForegroundEventStream(Application application) {
        ForegroundNotifier foregroundNotifier = new ForegroundNotifier();
        C7812HISPj7KHQ7 foregroundFlowable = foregroundNotifier.foregroundFlowable();
        foregroundFlowable.BsUTWEAMAI(new C7678HISPj7KHQ7(11));
        application.registerActivityLifecycleCallbacks(foregroundNotifier);
        return foregroundFlowable;
    }
}
