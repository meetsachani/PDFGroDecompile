package kotlin.reflect;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface KProperty0<V> extends KProperty<V>, Function0<V> {

    public static final class DefaultImpls {
        public static /* synthetic */ void getGetter$annotations() {
        }
    }

    public interface Getter<V> extends KProperty.Getter<V>, Function0<V> {
    }

    V get();

    @Nullable
    Object getDelegate();

    @NotNull
    Getter<V> getGetter();
}
