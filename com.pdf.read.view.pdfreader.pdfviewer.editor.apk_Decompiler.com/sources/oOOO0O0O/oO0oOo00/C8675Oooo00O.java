package oOOO0O0O.oO0ooO00;

import java.util.List;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.Oooo00O  reason: case insensitive filesystem */
public final class C8675Oooo00O implements KType {
    @NotNull
    private final KType origin;

    public C8675Oooo00O(KType kType) {
        C8255OooO0o0.OooOOO0(kType, "origin");
        this.origin = kType;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        KType kType = this.origin;
        KClassifier kClassifier = null;
        C8675Oooo00O oooo00O = obj instanceof C8675Oooo00O ? (C8675Oooo00O) obj : null;
        if (!C8255OooO0o0.OooO0o(kType, oooo00O != null ? oooo00O.origin : null)) {
            return false;
        }
        KClassifier classifier = this.origin.getClassifier();
        if (classifier instanceof KClass) {
            KType kType2 = obj instanceof KType ? (KType) obj : null;
            if (kType2 != null) {
                kClassifier = kType2.getClassifier();
            }
            if (kClassifier != null && (kClassifier instanceof KClass)) {
                return OooO0O0.OooOO0o((KClass) classifier).equals(OooO0O0.OooOO0o((KClass) kClassifier));
            }
        }
        return false;
    }

    public final List getAnnotations() {
        return this.origin.getAnnotations();
    }

    public final List getArguments() {
        return this.origin.getArguments();
    }

    public final KClassifier getClassifier() {
        return this.origin.getClassifier();
    }

    public final int hashCode() {
        return this.origin.hashCode();
    }

    public final boolean isMarkedNullable() {
        return this.origin.isMarkedNullable();
    }

    public final String toString() {
        return "KTypeWrapper: " + this.origin;
    }
}
