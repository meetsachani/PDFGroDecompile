package oOOO0O0O.oO0oooOO;

import java.util.RandomAccess;
import oOOO0O0O.oO0oO0.cWbN6pumKk;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOo0O  reason: case insensitive filesystem */
public final class C8790OooOo0O extends cWbN6pumKk implements RandomAccess {
    @NotNull
    private final ByteString[] byteStrings;
    @NotNull
    private final int[] trie;

    public C8790OooOo0O(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    public final int[] DxDJysLV5r() {
        return this.trie;
    }

    public final ByteString[] HISPj7KHQ7() {
        return this.byteStrings;
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof ByteString)) {
            return false;
        }
        return super.contains((ByteString) obj);
    }

    public final Object get(int i) {
        return this.byteStrings[i];
    }

    public final int getSize() {
        return this.byteStrings.length;
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof ByteString)) {
            return -1;
        }
        return super.indexOf((ByteString) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof ByteString)) {
            return -1;
        }
        return super.lastIndexOf((ByteString) obj);
    }
}
