package oOOO0O0O.oO0O0Oo0;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.Regex;
import oOOO0O0O.ooOOOoOo.C9966cWbN6pumKk;
import org.jetbrains.annotations.NotNull;

public final class Wja3o2vx62 implements C9966cWbN6pumKk {
    @NotNull
    private final Regex expression;
    @NotNull
    private final Map<String, List<Integer>> indexes;

    public Wja3o2vx62(Regex regex, LinkedHashMap linkedHashMap) {
        this.expression = regex;
        this.indexes = linkedHashMap;
    }

    public final boolean HISPj7KHQ7(String str) {
        return this.expression.matches(str);
    }
}
