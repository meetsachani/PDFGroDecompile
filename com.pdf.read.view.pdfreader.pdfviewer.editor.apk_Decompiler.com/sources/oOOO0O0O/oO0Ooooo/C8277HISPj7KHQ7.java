package oOOO0O0O.oO0oOOOO;

import kotlin.reflect.KProperty;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8277HISPj7KHQ7 implements C8279eyd3OXAZgV {
    private Object value;

    public C8277HISPj7KHQ7(Object obj) {
        this.value = obj;
    }

    public abstract void afterChange(KProperty kProperty, Object obj, Object obj2);

    public boolean beforeChange(@NotNull KProperty<?> kProperty, Object obj, Object obj2) {
        C8255OooO0o0.OooOOO0(kProperty, "property");
        return true;
    }

    public Object getValue(@Nullable Object obj, @NotNull KProperty<?> kProperty) {
        C8255OooO0o0.OooOOO0(kProperty, "property");
        return this.value;
    }

    public void setValue(@Nullable Object obj, @NotNull KProperty<?> kProperty, Object obj2) {
        C8255OooO0o0.OooOOO0(kProperty, "property");
        Object obj3 = this.value;
        if (beforeChange(kProperty, obj3, obj2)) {
            this.value = obj2;
            afterChange(kProperty, obj3, obj2);
        }
    }

    @NotNull
    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
