package oOOO0O0O.o0Ooo0oO;

/* renamed from: oOOO0O0O.o0Ooo0oO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5361DxDJysLV5r extends C5396eyd3OXAZgV {
    private final char endInclusive = 'Z';
    private final char startInclusive = 'A';

    public final boolean eyd3OXAZgV(char c) {
        return this.startInclusive <= c && c <= this.endInclusive;
    }

    public final String toString() {
        return "CharMatcher.inRange('" + C5393SJowARcXwM.HISPj7KHQ7(this.startInclusive) + "', '" + C5393SJowARcXwM.HISPj7KHQ7(this.endInclusive) + "')";
    }
}
