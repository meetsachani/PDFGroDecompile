package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class SessionLifecycleServiceBinderImpl_Factory implements Factory<SessionLifecycleServiceBinderImpl> {
    private final C8196HISPj7KHQ7 appContextProvider;

    public SessionLifecycleServiceBinderImpl_Factory(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.appContextProvider = hISPj7KHQ7;
    }

    public static SessionLifecycleServiceBinderImpl_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7) {
        return new SessionLifecycleServiceBinderImpl_Factory(hISPj7KHQ7);
    }

    public static SessionLifecycleServiceBinderImpl newInstance(Context context) {
        return new SessionLifecycleServiceBinderImpl(context);
    }

    public SessionLifecycleServiceBinderImpl get() {
        return newInstance((Context) this.appContextProvider.get());
    }
}
