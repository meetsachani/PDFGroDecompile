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

/* renamed from: oOOO0O0O.oO0ooO00.Oooo0OO  reason: case insensitive filesystem */
public abstract class C8678Oooo0OO implements SerialDescriptor {
    @NotNull
    private final SerialDescriptor elementDescriptor;
    private final int elementsCount = 1;

    public C8678Oooo0OO(SerialDescriptor serialDescriptor) {
        this.elementDescriptor = serialDescriptor;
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
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Illegal index ", ", ");
        OooOO0.append(SJowARcXwM());
        OooOO0.append(" expects only non-negative indices");
        throw new IllegalArgumentException(OooOO0.toString().toString());
    }

    public final List R7N8DF4OVS(int i) {
        if (i >= 0) {
            return EmptyList.INSTANCE;
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Illegal index ", ", ");
        OooOO0.append(SJowARcXwM());
        OooOO0.append(" expects only non-negative indices");
        throw new IllegalArgumentException(OooOO0.toString().toString());
    }

    public final boolean Wja3o2vx62() {
        return false;
    }

    public final SerialDescriptor cWbN6pumKk(int i) {
        if (i >= 0) {
            return this.elementDescriptor;
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Illegal index ", ", ");
        OooOO0.append(SJowARcXwM());
        OooOO0.append(" expects only non-negative indices");
        throw new IllegalArgumentException(OooOO0.toString().toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8678Oooo0OO)) {
            return false;
        }
        C8678Oooo0OO oooo0OO = (C8678Oooo0OO) obj;
        return C8255OooO0o0.OooO0o(this.elementDescriptor, oooo0OO.elementDescriptor) && C8255OooO0o0.OooO0o(SJowARcXwM(), oooo0OO.SJowARcXwM());
    }

    public final int eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        Integer o0ooOoO = C8337OooOOo0.o0ooOoO(str);
        if (o0ooOoO != null) {
            return o0ooOoO.intValue();
        }
        throw new IllegalArgumentException(str.concat(" is not a valid list index"));
    }

    public final List getAnnotations() {
        return EmptyList.INSTANCE;
    }

    public final C8607OooO0O0 getKind() {
        return OooO0OO.Wja3o2vx62;
    }

    public final int hashCode() {
        return SJowARcXwM().hashCode() + (this.elementDescriptor.hashCode() * 31);
    }

    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return SJowARcXwM() + '(' + this.elementDescriptor + ')';
    }
}
