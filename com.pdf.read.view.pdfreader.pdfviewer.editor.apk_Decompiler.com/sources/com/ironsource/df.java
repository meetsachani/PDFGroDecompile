package com.ironsource;

import java.lang.ref.WeakReference;
import kotlin.reflect.KProperty;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOOO.C8279eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class df {

    public static final class a implements C8279eyd3OXAZgV {
        @NotNull
        private WeakReference<T> a;

        public a(T t) {
            this.a = new WeakReference<>(t);
        }

        @NotNull
        public final WeakReference<T> a() {
            return this.a;
        }

        @Nullable
        public T getValue(@NotNull Object obj, @NotNull KProperty<?> kProperty) {
            C8255OooO0o0.OooOOO0(obj, "thisRef");
            C8255OooO0o0.OooOOO0(kProperty, "property");
            return this.a.get();
        }

        public void setValue(@NotNull Object obj, @NotNull KProperty<?> kProperty, @Nullable T t) {
            C8255OooO0o0.OooOOO0(obj, "thisRef");
            C8255OooO0o0.OooOOO0(kProperty, "property");
            this.a = new WeakReference<>(t);
        }

        public final void a(@NotNull WeakReference<T> weakReference) {
            C8255OooO0o0.OooOOO0(weakReference, "<set-?>");
            this.a = weakReference;
        }
    }

    @NotNull
    public static final <T> C8279eyd3OXAZgV a(@Nullable T t) {
        return new a(t);
    }

    public static /* synthetic */ C8279eyd3OXAZgV a(Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        return a(obj);
    }
}
