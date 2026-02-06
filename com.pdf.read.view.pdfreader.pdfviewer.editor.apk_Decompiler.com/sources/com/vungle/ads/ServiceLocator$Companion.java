package com.vungle.ads;

import android.content.Context;
import androidx.annotation.Keep;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class ServiceLocator$Companion {
    private ServiceLocator$Companion() {
    }

    public static /* synthetic */ void getINSTANCE$vungle_ads_release$annotations() {
    }

    public final synchronized void deInit() {
        setINSTANCE$vungle_ads_release((C7846OoooO0O) null);
    }

    @Nullable
    public final C7846OoooO0O getINSTANCE$vungle_ads_release() {
        return C7846OoooO0O.INSTANCE;
    }

    @NotNull
    public final C7846OoooO0O getInstance(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        C7846OoooO0O iNSTANCE$vungle_ads_release = getINSTANCE$vungle_ads_release();
        if (iNSTANCE$vungle_ads_release == null) {
            synchronized (this) {
                ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
                C7846OoooO0O iNSTANCE$vungle_ads_release2 = serviceLocator$Companion.getINSTANCE$vungle_ads_release();
                if (iNSTANCE$vungle_ads_release2 == null) {
                    iNSTANCE$vungle_ads_release2 = new C7846OoooO0O(context, (C8263OyIbF7L6XB) null);
                    serviceLocator$Companion.setINSTANCE$vungle_ads_release(iNSTANCE$vungle_ads_release2);
                }
                iNSTANCE$vungle_ads_release = iNSTANCE$vungle_ads_release2;
            }
        }
        return iNSTANCE$vungle_ads_release;
    }

    public final <T> C8218SJowARcXwM inject(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        C8255OooO0o0.OoooOoo();
        throw null;
    }

    public final void setINSTANCE$vungle_ads_release(@Nullable C7846OoooO0O ooooO0O) {
        C7846OoooO0O.INSTANCE = ooooO0O;
    }

    public /* synthetic */ ServiceLocator$Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
