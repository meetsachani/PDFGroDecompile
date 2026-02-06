package oOOO0O0O.oO0ooO00;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import oOOO0O0O.oO0oo0oo.OooO0OO;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.Oooo  reason: case insensitive filesystem */
public abstract class C8674Oooo implements SerialDescriptor {
    private final int elementsCount = 2;
    @NotNull
    private final SerialDescriptor keyDescriptor;
    @NotNull
    private final String serialName;
    @NotNull
    private final SerialDescriptor valueDescriptor;

    public C8674Oooo(String str, SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2) {
        this.serialName = str;
        this.keyDescriptor = serialDescriptor;
        this.valueDescriptor = serialDescriptor2;
    }

    public final String BsUTWEAMAI(int i) {
        return String.valueOf(i);
    }

    public final int DxDJysLV5r() {
        return this.elementsCount;
    }

    public final boolean OyIbF7L6XB(int i) {
        if (i >= 0) {
            return false;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0(i, "Illegal index ", ", "), this.serialName, " expects only non-negative indices").toString());
    }

    public final List R7N8DF4OVS(int i) {
        if (i >= 0) {
            return EmptyList.INSTANCE;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0(i, "Illegal index ", ", "), this.serialName, " expects only non-negative indices").toString());
    }

    public final String SJowARcXwM() {
        return this.serialName;
    }

    public final boolean Wja3o2vx62() {
        return false;
    }

    public final SerialDescriptor cWbN6pumKk(int i) {
        if (i >= 0) {
            int i2 = i % 2;
            if (i2 == 0) {
                return this.keyDescriptor;
            }
            if (i2 == 1) {
                return this.valueDescriptor;
            }
            throw new IllegalStateException("Unreached".toString());
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOO0(i, "Illegal index ", ", "), this.serialName, " expects only non-negative indices").toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8674Oooo)) {
            return false;
        }
        C8674Oooo oooo = (C8674Oooo) obj;
        return C8255OooO0o0.OooO0o(this.serialName, oooo.serialName) && C8255OooO0o0.OooO0o(this.keyDescriptor, oooo.keyDescriptor) && C8255OooO0o0.OooO0o(this.valueDescriptor, oooo.valueDescriptor);
    }

    public final int eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        Integer o0ooOoO = C8337OooOOo0.o0ooOoO(str);
        if (o0ooOoO != null) {
            return o0ooOoO.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid map index"));
    }

    public final List getAnnotations() {
        return EmptyList.INSTANCE;
    }

    public final C8607OooO0O0 getKind() {
        return OooO0OO.eyd3OXAZgV;
    }

    public final int hashCode() {
        int hashCode = this.keyDescriptor.hashCode();
        return this.valueDescriptor.hashCode() + ((hashCode + (this.serialName.hashCode() * 31)) * 31);
    }

    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return this.serialName + '(' + this.keyDescriptor + ", " + this.valueDescriptor + ')';
    }
}
