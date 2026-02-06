package kotlin.reflect;

import java.util.List;
import org.jetbrains.annotations.NotNull;

public interface KTypeParameter extends KClassifier {
    @NotNull
    String getName();

    @NotNull
    List<KType> getUpperBounds();

    @NotNull
    KVariance getVariance();

    boolean isReified();
}
