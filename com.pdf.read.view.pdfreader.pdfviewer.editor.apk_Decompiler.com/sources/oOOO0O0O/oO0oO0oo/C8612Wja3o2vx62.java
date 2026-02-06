package oOOO0O0O.oO0oo0oo;

import java.util.List;
import kotlin.reflect.KClass;
import kotlinx.serialization.descriptors.HISPj7KHQ7;
import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo0oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8612Wja3o2vx62 implements SerialDescriptor {
    public final KClass HISPj7KHQ7;
    @NotNull
    private final SerialDescriptor original;
    @NotNull
    private final String serialName;

    public C8612Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, KClass kClass) {
        C8255OooO0o0.OooOOO0(kClass, "kClass");
        this.original = hISPj7KHQ7;
        this.HISPj7KHQ7 = kClass;
        this.serialName = hISPj7KHQ7.SJowARcXwM() + '<' + kClass.getSimpleName() + '>';
    }

    public final String BsUTWEAMAI(int i) {
        return this.original.BsUTWEAMAI(i);
    }

    public final int DxDJysLV5r() {
        return this.original.DxDJysLV5r();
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
        return this.original.Wja3o2vx62();
    }

    public final SerialDescriptor cWbN6pumKk(int i) {
        return this.original.cWbN6pumKk(i);
    }

    public final boolean equals(Object obj) {
        C8612Wja3o2vx62 wja3o2vx62 = obj instanceof C8612Wja3o2vx62 ? (C8612Wja3o2vx62) obj : null;
        return wja3o2vx62 != null && C8255OooO0o0.OooO0o(this.original, wja3o2vx62.original) && C8255OooO0o0.OooO0o(wja3o2vx62.HISPj7KHQ7, this.HISPj7KHQ7);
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
        return this.serialName.hashCode() + (this.HISPj7KHQ7.hashCode() * 31);
    }

    public final boolean isInline() {
        return this.original.isInline();
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.HISPj7KHQ7 + ", original: " + this.original + ')';
    }
}
