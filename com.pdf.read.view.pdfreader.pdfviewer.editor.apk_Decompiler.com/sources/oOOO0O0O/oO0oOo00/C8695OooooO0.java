package oOOO0O0O.oO0ooO00;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.C8610R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooooO0  reason: case insensitive filesystem */
public final class C8695OooooO0 implements SerialDescriptor {
    @NotNull
    private final C8610R7N8DF4OVS kind;
    @NotNull
    private final String serialName;

    public C8695OooooO0(String str, C8610R7N8DF4OVS r7n8df4ovs) {
        this.serialName = str;
        this.kind = r7n8df4ovs;
    }

    public final String BsUTWEAMAI(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int DxDJysLV5r() {
        return 0;
    }

    public final boolean OyIbF7L6XB(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final List R7N8DF4OVS(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final String SJowARcXwM() {
        return this.serialName;
    }

    public final boolean Wja3o2vx62() {
        return false;
    }

    public final SerialDescriptor cWbN6pumKk(int i) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8695OooooO0)) {
            return false;
        }
        C8695OooooO0 oooooO0 = (C8695OooooO0) obj;
        return C8255OooO0o0.OooO0o(this.serialName, oooooO0.serialName) && C8255OooO0o0.OooO0o(this.kind, oooooO0.kind);
    }

    public final int eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final List getAnnotations() {
        return EmptyList.INSTANCE;
    }

    public final C8607OooO0O0 getKind() {
        return this.kind;
    }

    public final int hashCode() {
        return (this.kind.hashCode() * 31) + this.serialName.hashCode();
    }

    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("PrimitiveDescriptor("), this.serialName, ')');
    }
}
