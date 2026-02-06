package com.google.firebase.inappmessaging.display.internal.injection.modules;

import android.app.Application;
import com.bumptech.glide.HISPj7KHQ7;
import com.google.firebase.inappmessaging.display.dagger.Module;
import com.google.firebase.inappmessaging.display.dagger.Provides;
import com.google.firebase.inappmessaging.display.internal.injection.scopes.FirebaseAppScope;
import oOOO0O0O.o0O000oo.C3601OooO0o0;

@Module
public class GlideModule {
    @Provides
    @FirebaseAppScope
    public C3601OooO0o0 providesGlideRequestManager(Application application) {
        return HISPj7KHQ7.OooO0OO(application);
    }
}
