package kotlin.enums;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.Serializable;
import java.lang.Enum;
import oOOO0O0O.oO0oO0o0.C8243Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class EnumEntriesSerializationProxy<E extends Enum<E>> implements Serializable {
    @NotNull
    private static final C8243Wja3o2vx62 Companion = new Object();
    private static final long serialVersionUID = 0;
    @NotNull
    private final Class<E> c;

    public EnumEntriesSerializationProxy(@NotNull E[] eArr) {
        C8255OooO0o0.OooOOO0(eArr, RemoteConfigConstants.ResponseFieldKey.ENTRIES);
        Class<?> componentType = eArr.getClass().getComponentType();
        C8255OooO0o0.OooOO0(componentType);
        this.c = componentType;
    }

    private final Object readResolve() {
        Object[] enumConstants = this.c.getEnumConstants();
        C8255OooO0o0.OooOO0o(enumConstants, "getEnumConstants(...)");
        return HISPj7KHQ7.HISPj7KHQ7((Enum[]) enumConstants);
    }
}
