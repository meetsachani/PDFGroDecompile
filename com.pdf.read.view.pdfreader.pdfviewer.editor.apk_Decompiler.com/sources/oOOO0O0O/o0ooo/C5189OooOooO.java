package oOOO0O0O.o0Ooo;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableRangeSet;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Range;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* renamed from: oOOO0O0O.o0Ooo.OooOooO  reason: case insensitive filesystem */
public abstract class C5189OooOooO {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Collector<Object, ?, ImmutableList<Object>> TO_IMMUTABLE_LIST = Collector.of(new OooOo00(1), new C5183OooOo0o(0), new C5181OooOo0(2), new C5182OooOo0O(2), new Collector.Characteristics[0]);
    private static final Collector<Range<Comparable<?>>, ?, ImmutableRangeSet<Comparable<?>>> TO_IMMUTABLE_RANGE_SET = Collector.of(new OooOo00(3), new C5183OooOo0o(2), new C5181OooOo0(1), new C5182OooOo0O(1), new Collector.Characteristics[0]);
    private static final Collector<Object, ?, ImmutableSet<Object>> TO_IMMUTABLE_SET = Collector.of(new OooOo00(2), new C5183OooOo0o(1), new C5181OooOo0(3), new C5182OooOo0O(3), new Collector.Characteristics[0]);

    public static Collector DxDJysLV5r() {
        return TO_IMMUTABLE_SET;
    }

    public static Collector HISPj7KHQ7() {
        return TO_IMMUTABLE_LIST;
    }

    public static Collector Wja3o2vx62(Function function, ToIntFunction toIntFunction) {
        function.getClass();
        toIntFunction.getClass();
        return Collector.of(new OooOo00(4), new C5184OooOoO(function, toIntFunction, 0), new C5181OooOo0(5), new C5182OooOo0O(5), new Collector.Characteristics[0]);
    }

    public static Collector eyd3OXAZgV() {
        return TO_IMMUTABLE_RANGE_SET;
    }
}
