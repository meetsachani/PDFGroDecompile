package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata({"com.google.firebase.annotations.concurrent.Background"})
public final class SessionDatastoreImpl_Factory implements Factory<SessionDatastoreImpl> {
    private final C8196HISPj7KHQ7 appContextProvider;
    private final C8196HISPj7KHQ7 backgroundDispatcherProvider;

    public SessionDatastoreImpl_Factory(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72) {
        this.appContextProvider = hISPj7KHQ7;
        this.backgroundDispatcherProvider = hISPj7KHQ72;
    }

    public static SessionDatastoreImpl_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72) {
        return new SessionDatastoreImpl_Factory(hISPj7KHQ7, hISPj7KHQ72);
    }

    public static SessionDatastoreImpl newInstance(Context context, C9869SJowARcXwM sJowARcXwM) {
        return new SessionDatastoreImpl(context, sJowARcXwM);
    }

    public SessionDatastoreImpl get() {
        return newInstance((Context) this.appContextProvider.get(), (C9869SJowARcXwM) this.backgroundDispatcherProvider.get());
    }
}
