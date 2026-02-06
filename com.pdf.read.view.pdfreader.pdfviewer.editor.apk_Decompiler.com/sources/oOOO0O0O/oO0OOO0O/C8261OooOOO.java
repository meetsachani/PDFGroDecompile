package oOOO0O0O.oO0oOO0O;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oO0.OooOO0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOO0O.OooOOO  reason: case insensitive filesystem */
public final class C8261OooOOO implements KType {
    @NotNull
    private final List<KTypeProjection> arguments;
    @NotNull
    private final KClassifier classifier;
    private final int flags;
    @Nullable
    private final KType platformTypeUpperBound;

    public C8261OooOOO(KClassifier kClassifier, List list, KType kType, int i) {
        C8255OooO0o0.OooOOO0(kClassifier, "classifier");
        C8255OooO0o0.OooOOO0(list, "arguments");
        this.classifier = kClassifier;
        this.arguments = list;
        this.platformTypeUpperBound = kType;
        this.flags = i;
    }

    public final String HISPj7KHQ7(boolean z) {
        String str;
        KClassifier kClassifier = this.classifier;
        Class cls = null;
        KClass kClass = kClassifier instanceof KClass ? (KClass) kClassifier : null;
        if (kClass != null) {
            cls = OooO0O0.OooOO0o(kClass);
        }
        if (cls == null) {
            str = this.classifier.toString();
        } else if ((this.flags & 4) != 0) {
            str = "kotlin.Nothing";
        } else if (cls.isArray()) {
            str = cls.equals(boolean[].class) ? "kotlin.BooleanArray" : cls.equals(char[].class) ? "kotlin.CharArray" : cls.equals(byte[].class) ? "kotlin.ByteArray" : cls.equals(short[].class) ? "kotlin.ShortArray" : cls.equals(int[].class) ? "kotlin.IntArray" : cls.equals(float[].class) ? "kotlin.FloatArray" : cls.equals(long[].class) ? "kotlin.LongArray" : cls.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        } else if (!z || !cls.isPrimitive()) {
            str = cls.getName();
        } else {
            KClassifier kClassifier2 = this.classifier;
            C8255OooO0o0.OooOO0O(kClassifier2, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            str = OooO0O0.OooOOO0((KClass) kClassifier2).getName();
        }
        String str2 = "";
        String o0000O0O = this.arguments.isEmpty() ? str2 : OooOO0.o0000O0O(this.arguments, ", ", "<", ">", new C8260OooOO0o(this, 0), 24);
        if (isMarkedNullable()) {
            str2 = "?";
        }
        String OooO0oo = C0810OooO0o.OooO0oo(str, o0000O0O, str2);
        KType kType = this.platformTypeUpperBound;
        if (!(kType instanceof C8261OooOOO)) {
            return OooO0oo;
        }
        String HISPj7KHQ7 = ((C8261OooOOO) kType).HISPj7KHQ7(true);
        if (C8255OooO0o0.OooO0o(HISPj7KHQ7, OooO0oo)) {
            return OooO0oo;
        }
        if (C8255OooO0o0.OooO0o(HISPj7KHQ7, OooO0oo + '?')) {
            return OooO0oo + '!';
        }
        return "(" + OooO0oo + ".." + HISPj7KHQ7 + ')';
    }

    public final int Wja3o2vx62() {
        return this.flags;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8261OooOOO) {
            C8261OooOOO oooOOO = (C8261OooOOO) obj;
            return C8255OooO0o0.OooO0o(this.classifier, oooOOO.classifier) && C8255OooO0o0.OooO0o(this.arguments, oooOOO.arguments) && C8255OooO0o0.OooO0o(this.platformTypeUpperBound, oooOOO.platformTypeUpperBound) && this.flags == oooOOO.flags;
        }
    }

    public final KType eyd3OXAZgV() {
        return this.platformTypeUpperBound;
    }

    public final List getAnnotations() {
        return EmptyList.INSTANCE;
    }

    public final List getArguments() {
        return this.arguments;
    }

    public final KClassifier getClassifier() {
        return this.classifier;
    }

    public final int hashCode() {
        return Integer.hashCode(this.flags) + C0810OooO0o.BsUTWEAMAI(this.classifier.hashCode() * 31, 31, this.arguments);
    }

    public final boolean isMarkedNullable() {
        return (this.flags & 1) != 0;
    }

    public final String toString() {
        return HISPj7KHQ7(false) + " (Kotlin reflection is not available)";
    }
}
