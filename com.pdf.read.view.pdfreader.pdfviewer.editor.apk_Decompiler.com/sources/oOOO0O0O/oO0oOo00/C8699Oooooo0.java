package oOOO0O0O.oO0ooO00;

import java.util.List;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oo0oo.C8607OooO0O0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.Oooooo0  reason: case insensitive filesystem */
public final class C8699Oooooo0 implements SerialDescriptor, C8648OooO0OO {
    @NotNull
    private final SerialDescriptor original;
    @NotNull
    private final String serialName;
    @NotNull
    private final Set<String> serialNames;

    public C8699Oooooo0(SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(serialDescriptor, "original");
        this.original = serialDescriptor;
        this.serialName = serialDescriptor.SJowARcXwM() + '?';
        this.serialNames = C8690OoooOo0.HISPj7KHQ7(serialDescriptor);
    }

    public final String BsUTWEAMAI(int i) {
        return this.original.BsUTWEAMAI(i);
    }

    public final int DxDJysLV5r() {
        return this.original.DxDJysLV5r();
    }

    public final Set HISPj7KHQ7() {
        return this.serialNames;
    }

    public final SerialDescriptor OooO00o() {
        return this.original;
    }

    public final boolean OyIbF7L6XB(int i) {
        return this.original.OyIbF7L6XB(i);
    }

    public final List R7N8DF4OVS(int i) {
        return this.original.R7N8DF4OVS(i);
    }

    public final String SJowARcXwM() {
        return this.serialName;
    }

    public final boolean Wja3o2vx62() {
        return true;
    }

    public final SerialDescriptor cWbN6pumKk(int i) {
        return this.original.cWbN6pumKk(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8699Oooooo0) && C8255OooO0o0.OooO0o(this.original, ((C8699Oooooo0) obj).original);
    }

    public final int eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return this.original.eyd3OXAZgV(str);
    }

    public final List getAnnotations() {
        return this.original.getAnnotations();
    }

    public final C8607OooO0O0 getKind() {
        return this.original.getKind();
    }

    public final int hashCode() {
        return this.original.hashCode() * 31;
    }

    public final boolean isInline() {
        return this.original.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.original);
        sb.append('?');
        return sb.toString();
    }
}
