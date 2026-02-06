package oOOO0O0O.oO0ooO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0O.C8742OooOoo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0ooO0.OooO0o0  reason: case insensitive filesystem */
public final class C8628OooO0o0 extends BsUTWEAMAI {
    @Nullable
    private final SerialDescriptor coerceToInlineType;
    @NotNull
    private final String content;
    private final boolean isString;

    public C8628OooO0o0(Object obj, boolean z, SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(obj, "body");
        this.isString = z;
        this.coerceToInlineType = serialDescriptor;
        this.content = obj.toString();
        if (serialDescriptor != null && !serialDescriptor.isInline()) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final boolean BsUTWEAMAI() {
        return this.isString;
    }

    public final SerialDescriptor DxDJysLV5r() {
        return this.coerceToInlineType;
    }

    public final String HISPj7KHQ7() {
        return this.content;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8628OooO0o0.class != obj.getClass()) {
            return false;
        }
        C8628OooO0o0 oooO0o0 = (C8628OooO0o0) obj;
        return this.isString == oooO0o0.isString && C8255OooO0o0.OooO0o(this.content, oooO0o0.content);
    }

    public final int hashCode() {
        return this.content.hashCode() + (Boolean.hashCode(this.isString) * 31);
    }

    public final String toString() {
        if (!this.isString) {
            return this.content;
        }
        StringBuilder sb = new StringBuilder();
        C8742OooOoo0.eyd3OXAZgV(sb, this.content);
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "toString(...)");
        return sb2;
    }
}
