package oOOO0O0O.o0oooo0;

import android.app.Application;
import java.util.HashMap;
import oOOO0O0O.o0oooo0O.C7131DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.o0oooo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C7102DxDJysLV5r {
    /* access modifiers changed from: private */
    @Nullable
    public static C7102DxDJysLV5r baseModuleBuilder;
    private boolean isDebugMode;
    @Nullable
    private Application mApplicationContext;
    @NotNull
    private HashMap<String, Class<?>> mClassInstanceMap = new HashMap<>();
    @Nullable
    private C7131DxDJysLV5r mUserClearData;
    @NotNull
    private String stAnimationLink = "";

    public final String DxDJysLV5r() {
        return this.stAnimationLink;
    }

    public final void eyd3OXAZgV(Class cls, String str) {
        if (!this.mClassInstanceMap.containsKey(str) || this.mClassInstanceMap.get(str) == null) {
            this.mClassInstanceMap.put(str, cls);
        }
    }
}
