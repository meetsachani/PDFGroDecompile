package oOOO0O0O.oO0ooO0;

import kotlinx.serialization.json.ClassDiscriminatorMode;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0ooO0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C8640cWbN6pumKk {
    private final boolean allowSpecialFloatingPointValues;
    private final boolean allowStructuredMapKeys;
    private final boolean allowTrailingComma;
    @NotNull
    private final String classDiscriminator;
    @NotNull
    private ClassDiscriminatorMode classDiscriminatorMode;
    private final boolean coerceInputValues;
    private final boolean decodeEnumsCaseInsensitive;
    private final boolean encodeDefaults;
    private final boolean explicitNulls;
    private final boolean ignoreUnknownKeys;
    private final boolean isLenient;
    @Nullable
    private final C8630OooO0oo namingStrategy;
    private final boolean prettyPrint;
    @NotNull
    private final String prettyPrintIndent;
    private final boolean useAlternativeNames;
    private final boolean useArrayPolymorphism;

    public C8640cWbN6pumKk(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, boolean z7, boolean z8, String str2, boolean z9, boolean z10, boolean z11, boolean z12, ClassDiscriminatorMode classDiscriminatorMode2) {
        ClassDiscriminatorMode classDiscriminatorMode3 = classDiscriminatorMode2;
        C8255OooO0o0.OooOOO0(str, "prettyPrintIndent");
        C8255OooO0o0.OooOOO0(str2, "classDiscriminator");
        C8255OooO0o0.OooOOO0(classDiscriminatorMode3, "classDiscriminatorMode");
        this.encodeDefaults = z;
        this.ignoreUnknownKeys = z2;
        this.isLenient = z3;
        this.allowStructuredMapKeys = z4;
        this.prettyPrint = z5;
        this.explicitNulls = z6;
        this.prettyPrintIndent = str;
        this.coerceInputValues = z7;
        this.useArrayPolymorphism = z8;
        this.classDiscriminator = str2;
        this.allowSpecialFloatingPointValues = z9;
        this.useAlternativeNames = z10;
        this.decodeEnumsCaseInsensitive = z11;
        this.allowTrailingComma = z12;
        this.classDiscriminatorMode = classDiscriminatorMode3;
    }

    public final ClassDiscriminatorMode BsUTWEAMAI() {
        return this.classDiscriminatorMode;
    }

    public final String DxDJysLV5r() {
        return this.classDiscriminator;
    }

    public final boolean HISPj7KHQ7() {
        return this.allowSpecialFloatingPointValues;
    }

    public final boolean OooO00o() {
        return this.ignoreUnknownKeys;
    }

    public final boolean OooO0O0() {
        return this.prettyPrint;
    }

    public final String OooO0OO() {
        return this.prettyPrintIndent;
    }

    public final boolean OooO0Oo() {
        return this.useAlternativeNames;
    }

    public final boolean OooO0o() {
        return this.isLenient;
    }

    public final boolean OooO0o0() {
        return this.useArrayPolymorphism;
    }

    public final boolean OyIbF7L6XB() {
        return this.explicitNulls;
    }

    public final boolean R7N8DF4OVS() {
        return this.coerceInputValues;
    }

    public final boolean SJowARcXwM() {
        return this.encodeDefaults;
    }

    public final boolean Wja3o2vx62() {
        return this.allowStructuredMapKeys;
    }

    public final boolean cWbN6pumKk() {
        return this.decodeEnumsCaseInsensitive;
    }

    public final boolean eyd3OXAZgV() {
        return this.allowTrailingComma;
    }

    public final String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.encodeDefaults + ", ignoreUnknownKeys=" + this.ignoreUnknownKeys + ", isLenient=" + this.isLenient + ", allowStructuredMapKeys=" + this.allowStructuredMapKeys + ", prettyPrint=" + this.prettyPrint + ", explicitNulls=" + this.explicitNulls + ", prettyPrintIndent='" + this.prettyPrintIndent + "', coerceInputValues=" + this.coerceInputValues + ", useArrayPolymorphism=" + this.useArrayPolymorphism + ", classDiscriminator='" + this.classDiscriminator + "', allowSpecialFloatingPointValues=" + this.allowSpecialFloatingPointValues + ", useAlternativeNames=" + this.useAlternativeNames + ", namingStrategy=null, decodeEnumsCaseInsensitive=" + this.decodeEnumsCaseInsensitive + ", allowTrailingComma=" + this.allowTrailingComma + ", classDiscriminatorMode=" + this.classDiscriminatorMode + ')';
    }
}
