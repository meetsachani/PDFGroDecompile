package oOOO0O0O.oO0OO00O;

import com.mbridge.msdk.foundation.controller.a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class OooOOO extends ObjectInputStream {
    @Nullable
    private final List<Class<?>> allowed;

    public OooOOO(@Nullable InputStream inputStream, @Nullable List<? extends Class<?>> list) {
        super(inputStream);
        this.allowed = list;
    }

    @NotNull
    public Class<?> resolveClass(@NotNull ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
        C8255OooO0o0.OooOOO0(objectStreamClass, CampaignEx.JSON_KEY_DESC);
        Class<?> resolveClass = super.resolveClass(objectStreamClass);
        if (this.allowed == null || Number.class.isAssignableFrom(resolveClass) || String.class.equals(resolveClass) || Boolean.class.equals(resolveClass) || resolveClass.isArray() || this.allowed.contains(resolveClass)) {
            C8255OooO0o0.OooOO0o(resolveClass, a.q);
            return resolveClass;
        }
        throw new IOException("Deserialization is not allowed for " + objectStreamClass.getName());
    }
}
