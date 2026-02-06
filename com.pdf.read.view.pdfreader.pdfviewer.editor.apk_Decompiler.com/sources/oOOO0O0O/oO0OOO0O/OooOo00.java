package oOOO0O0O.oO0ooO0O;

import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8604DxDJysLV5r;
import oOOO0O0O.oO0oo0oo.C8606OooO00o;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.C8609OyIbF7L6XB;
import oOOO0O0O.oO0oo0oo.C8610R7N8DF4OVS;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import org.jetbrains.annotations.NotNull;

public final class OooOo00 {
    @NotNull
    private final String discriminator;
    private final boolean useArrayPolymorphism;

    public OooOo00(boolean z, String str) {
        C8255OooO0o0.OooOOO0(str, "discriminator");
        this.useArrayPolymorphism = z;
        this.discriminator = str;
    }

    public final void HISPj7KHQ7(KClass kClass, KClass kClass2, KSerializer kSerializer) {
        SerialDescriptor descriptor = kSerializer.getDescriptor();
        C8607OooO0O0 kind = descriptor.getKind();
        if ((kind instanceof C8604DxDJysLV5r) || C8255OooO0o0.OooO0o(kind, C8609OyIbF7L6XB.HISPj7KHQ7)) {
            throw new IllegalArgumentException("Serializer for " + kClass2.getSimpleName() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
        } else if (!this.useArrayPolymorphism && (C8255OooO0o0.OooO0o(kind, OooO0OO.Wja3o2vx62) || C8255OooO0o0.OooO0o(kind, OooO0OO.eyd3OXAZgV) || (kind instanceof C8610R7N8DF4OVS) || (kind instanceof C8606OooO00o))) {
            throw new IllegalArgumentException("Serializer for " + kClass2.getSimpleName() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
        } else if (!this.useArrayPolymorphism) {
            int DxDJysLV5r = descriptor.DxDJysLV5r();
            int i = 0;
            while (i < DxDJysLV5r) {
                String BsUTWEAMAI = descriptor.BsUTWEAMAI(i);
                if (!C8255OooO0o0.OooO0o(BsUTWEAMAI, this.discriminator)) {
                    i++;
                } else {
                    throw new IllegalArgumentException("Polymorphic serializer for " + kClass2 + " has property '" + BsUTWEAMAI + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
                }
            }
        }
    }
}
