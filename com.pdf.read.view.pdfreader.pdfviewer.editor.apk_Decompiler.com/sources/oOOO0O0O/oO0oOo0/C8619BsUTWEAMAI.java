package oOOO0O0O.oO0ooO0;

import kotlinx.serialization.json.ClassDiscriminatorMode;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0ooO0o.C8752eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0ooO0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8619BsUTWEAMAI {
    private boolean allowSpecialFloatingPointValues;
    private boolean allowStructuredMapKeys;
    private boolean allowTrailingComma;
    @NotNull
    private String classDiscriminator;
    @NotNull
    private ClassDiscriminatorMode classDiscriminatorMode;
    private boolean coerceInputValues;
    private boolean decodeEnumsCaseInsensitive;
    private boolean encodeDefaults;
    private boolean explicitNulls;
    private boolean ignoreUnknownKeys;
    private boolean isLenient;
    @Nullable
    private C8630OooO0oo namingStrategy;
    private boolean prettyPrint;
    @NotNull
    private String prettyPrintIndent;
    @NotNull
    private C8752eyd3OXAZgV serializersModule;
    private boolean useAlternativeNames;
    private boolean useArrayPolymorphism;

    public C8619BsUTWEAMAI(C8639Wja3o2vx62 wja3o2vx62) {
        this.encodeDefaults = wja3o2vx62.eyd3OXAZgV().SJowARcXwM();
        this.explicitNulls = wja3o2vx62.eyd3OXAZgV().OyIbF7L6XB();
        this.ignoreUnknownKeys = wja3o2vx62.eyd3OXAZgV().OooO00o();
        this.isLenient = wja3o2vx62.eyd3OXAZgV().OooO0o();
        this.allowStructuredMapKeys = wja3o2vx62.eyd3OXAZgV().Wja3o2vx62();
        this.prettyPrint = wja3o2vx62.eyd3OXAZgV().OooO0O0();
        this.prettyPrintIndent = wja3o2vx62.eyd3OXAZgV().OooO0OO();
        this.coerceInputValues = wja3o2vx62.eyd3OXAZgV().R7N8DF4OVS();
        this.useArrayPolymorphism = wja3o2vx62.eyd3OXAZgV().OooO0o0();
        this.classDiscriminator = wja3o2vx62.eyd3OXAZgV().DxDJysLV5r();
        this.classDiscriminatorMode = wja3o2vx62.eyd3OXAZgV().BsUTWEAMAI();
        this.allowSpecialFloatingPointValues = wja3o2vx62.eyd3OXAZgV().HISPj7KHQ7();
        this.useAlternativeNames = wja3o2vx62.eyd3OXAZgV().OooO0Oo();
        wja3o2vx62.eyd3OXAZgV().getClass();
        this.decodeEnumsCaseInsensitive = wja3o2vx62.eyd3OXAZgV().cWbN6pumKk();
        this.allowTrailingComma = wja3o2vx62.eyd3OXAZgV().eyd3OXAZgV();
        this.serializersModule = wja3o2vx62.DxDJysLV5r();
    }

    public final void BsUTWEAMAI() {
        this.explicitNulls = false;
    }

    public final void DxDJysLV5r() {
        this.encodeDefaults = true;
    }

    public final C8640cWbN6pumKk HISPj7KHQ7() {
        if (this.useArrayPolymorphism) {
            if (!C8255OooO0o0.OooO0o(this.classDiscriminator, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified".toString());
            } else if (this.classDiscriminatorMode != ClassDiscriminatorMode.POLYMORPHIC) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.".toString());
            }
        }
        if (!this.prettyPrint) {
            if (!C8255OooO0o0.OooO0o(this.prettyPrintIndent, "    ")) {
                throw new IllegalArgumentException("Indent should not be specified when default printing mode is used".toString());
            }
        } else if (!C8255OooO0o0.OooO0o(this.prettyPrintIndent, "    ")) {
            String str = this.prettyPrintIndent;
            int i = 0;
            while (i < str.length()) {
                char charAt = str.charAt(i);
                if (charAt == ' ' || charAt == 9 || charAt == 13 || charAt == 10) {
                    i++;
                } else {
                    throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.prettyPrintIndent).toString());
                }
            }
        }
        return new C8640cWbN6pumKk(this.encodeDefaults, this.ignoreUnknownKeys, this.isLenient, this.allowStructuredMapKeys, this.prettyPrint, this.explicitNulls, this.prettyPrintIndent, this.coerceInputValues, this.useArrayPolymorphism, this.classDiscriminator, this.allowSpecialFloatingPointValues, this.useAlternativeNames, this.decodeEnumsCaseInsensitive, this.allowTrailingComma, this.classDiscriminatorMode);
    }

    public final void R7N8DF4OVS() {
        this.ignoreUnknownKeys = true;
    }

    public final C8752eyd3OXAZgV Wja3o2vx62() {
        return this.serializersModule;
    }

    public final void cWbN6pumKk() {
        this.isLenient = true;
    }

    public final void eyd3OXAZgV() {
        this.allowStructuredMapKeys = true;
    }
}
