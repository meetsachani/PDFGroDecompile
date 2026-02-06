package kotlin;

import java.io.Serializable;
import oOOO0O0O.oO0oO00o.C8202OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Result<T> implements Serializable {
    @NotNull
    public static final C8202OooO0O0 Companion = new Object();
    @Nullable
    private final Object value;

    public static final class Failure implements Serializable {
        @NotNull
        public final Throwable exception;

        public Failure(@NotNull Throwable th) {
            C8255OooO0o0.OooOOO0(th, "exception");
            this.exception = th;
        }

        public boolean equals(@Nullable Object obj) {
            return (obj instanceof Failure) && C8255OooO0o0.OooO0o(this.exception, ((Failure) obj).exception);
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failure(" + this.exception + ')';
        }
    }

    private /* synthetic */ Result(Object obj) {
        this.value = obj;
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ Result m4390boximpl(Object obj) {
        return new Result(obj);
    }

    @NotNull
    /* renamed from: constructor-impl  reason: not valid java name */
    public static <T> Object m4391constructorimpl(@Nullable Object obj) {
        return obj;
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4392equalsimpl(Object obj, Object obj2) {
        return (obj2 instanceof Result) && C8255OooO0o0.OooO0o(obj, ((Result) obj2).m4400unboximpl());
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4393equalsimpl0(Object obj, Object obj2) {
        return C8255OooO0o0.OooO0o(obj, obj2);
    }

    @Nullable
    /* renamed from: exceptionOrNull-impl  reason: not valid java name */
    public static final Throwable m4394exceptionOrNullimpl(Object obj) {
        if (obj instanceof Failure) {
            return ((Failure) obj).exception;
        }
        return null;
    }

    /* renamed from: getOrNull-impl  reason: not valid java name */
    private static final T m4395getOrNullimpl(Object obj) {
        if (m4397isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4396hashCodeimpl(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* renamed from: isFailure-impl  reason: not valid java name */
    public static final boolean m4397isFailureimpl(Object obj) {
        return obj instanceof Failure;
    }

    /* renamed from: isSuccess-impl  reason: not valid java name */
    public static final boolean m4398isSuccessimpl(Object obj) {
        return !(obj instanceof Failure);
    }

    @NotNull
    /* renamed from: toString-impl  reason: not valid java name */
    public static String m4399toStringimpl(Object obj) {
        if (obj instanceof Failure) {
            return ((Failure) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return m4392equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m4396hashCodeimpl(this.value);
    }

    @NotNull
    public String toString() {
        return m4399toStringimpl(this.value);
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ Object m4400unboximpl() {
        return this.value;
    }
}
