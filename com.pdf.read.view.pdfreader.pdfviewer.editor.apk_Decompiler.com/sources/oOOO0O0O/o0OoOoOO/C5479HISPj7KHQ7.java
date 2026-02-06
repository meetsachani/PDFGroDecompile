package oOOO0O0O.o0OoooOO;

import java.util.regex.Pattern;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import org.slf4j.Marker;

/* renamed from: oOOO0O0O.o0OoooOO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5479HISPj7KHQ7 extends C8259OooOO0O {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    static {
        Pattern.compile("[+-]?(?:NaN|Infinity|(?:\\d+#(?:\\.\\d*#)?|\\.\\d+#)(?:[eE][+-]?\\d+#)?[fFdD]?|0[xX](?:[0-9a-fA-F]+#(?:\\.[0-9a-fA-F]*#)?|\\.[0-9a-fA-F]+#)[pP][+-]?\\d+#[fFdD]?)".replace("#", Marker.ANY_NON_NULL_MARKER));
    }

    public static boolean o0ooOOo(double d) {
        return Double.NEGATIVE_INFINITY < d && d < Double.POSITIVE_INFINITY;
    }
}
