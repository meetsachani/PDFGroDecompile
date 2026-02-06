package com.google.firebase.sessions;

import com.google.firebase.inject.Provider;
import com.google.firebase.sessions.dagger.internal.DaggerGenerated;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.QualifierMetadata;
import com.google.firebase.sessions.dagger.internal.ScopeMetadata;
import oOOO0O0O.o0OOOo.C4044OyIbF7L6XB;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

@ScopeMetadata("javax.inject.Singleton")
@DaggerGenerated
@QualifierMetadata
public final class EventGDTLogger_Factory implements Factory<EventGDTLogger> {
    private final C8196HISPj7KHQ7 transportFactoryProvider;

    public EventGDTLogger_Factory(C8196HISPj7KHQ7 hISPj7KHQ7) {
        this.transportFactoryProvider = hISPj7KHQ7;
    }

    public static EventGDTLogger_Factory create(C8196HISPj7KHQ7 hISPj7KHQ7) {
        return new EventGDTLogger_Factory(hISPj7KHQ7);
    }

    public static EventGDTLogger newInstance(Provider<C4044OyIbF7L6XB> provider) {
        return new EventGDTLogger(provider);
    }

    public EventGDTLogger get() {
        return newInstance((Provider) this.transportFactoryProvider.get());
    }
}
