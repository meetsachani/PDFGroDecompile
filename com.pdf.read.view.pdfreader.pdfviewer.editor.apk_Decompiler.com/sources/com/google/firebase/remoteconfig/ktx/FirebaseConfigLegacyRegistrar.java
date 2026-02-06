package com.google.firebase.remoteconfig.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.remoteconfig.BuildConfig;
import java.util.List;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;

@Keep
public final class FirebaseConfigLegacyRegistrar implements ComponentRegistrar {
    @NotNull
    public List<Component<?>> getComponents() {
        return C8368OooOo0o.Oooo0o0(LibraryVersionComponent.create(LoggingKt.LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
