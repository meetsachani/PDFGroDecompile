package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o0OOOo.C4044OyIbF7L6XB;
import oOOO0O0O.o0o000.C4759Wja3o2vx62;

@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    @NonNull
    public List<Component<?>> getComponents() {
        Class<C4044OyIbF7L6XB> cls = C4044OyIbF7L6XB.class;
        Class<Context> cls2 = Context.class;
        return Arrays.asList(new Component[]{Component.builder(cls).name(LIBRARY_NAME).add(Dependency.required((Class<?>) cls2)).factory(new C4759Wja3o2vx62(4)).build(), Component.builder(Qualified.qualified(LegacyTransportBackend.class, cls)).add(Dependency.required((Class<?>) cls2)).factory(new C4759Wja3o2vx62(5)).build(), Component.builder(Qualified.qualified(TransportBackend.class, cls)).add(Dependency.required((Class<?>) cls2)).factory(new C4759Wja3o2vx62(6)).build(), LibraryVersionComponent.create(LIBRARY_NAME, BuildConfig.VERSION_NAME)});
    }
}
