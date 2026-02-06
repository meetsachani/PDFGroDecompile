package oOOO0O0O.oO0ooO0O;

import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO00.C8711o0ooOO0;
import oOOO0O0O.oO0ooO00.o0OOO0o;
import oOOO0O0O.oO0ooO00.oo000o;
import oOOO0O0O.oO0ooO00.oo0o0Oo;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOoO  reason: case insensitive filesystem */
public abstract class C8739OooOoO {
    @NotNull
    private static final Set<SerialDescriptor> unsignedNumberDescriptors = C8179OooO0oO.o00000O0(new SerialDescriptor[]{C8711o0ooOO0.HISPj7KHQ7.getDescriptor(), o0OOO0o.HISPj7KHQ7.getDescriptor(), oo000o.HISPj7KHQ7.getDescriptor(), oo0o0Oo.HISPj7KHQ7.getDescriptor()});

    public static final boolean HISPj7KHQ7(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "<this>");
        return serialDescriptor.isInline() && unsignedNumberDescriptors.contains(serialDescriptor);
    }
}
