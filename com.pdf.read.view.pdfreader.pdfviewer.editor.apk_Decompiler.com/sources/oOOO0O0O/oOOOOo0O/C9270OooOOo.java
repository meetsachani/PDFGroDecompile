package oOOO0O0O.oOOOOo0o;

import java.util.Objects;

/* renamed from: oOOO0O0O.oOOOOo0o.OooOOo  reason: case insensitive filesystem */
public final class C9270OooOOo extends Oooo000 {
    private final boolean encoded;
    private final String name;
    private final C9265OooO0o0 valueConverter;

    public C9270OooOOo(String str, boolean z) {
        C9263HISPj7KHQ7 hISPj7KHQ7 = C9263HISPj7KHQ7.o0000Oo0;
        Objects.requireNonNull(str, "name == null");
        this.name = str;
        this.valueConverter = hISPj7KHQ7;
        this.encoded = z;
    }

    public final void HISPj7KHQ7(C9287Oooo0OO oooo0OO, Object obj) {
        String str;
        if (obj != null && (str = (String) this.valueConverter.convert(obj)) != null) {
            oooo0OO.HISPj7KHQ7(this.name, str, this.encoded);
        }
    }
}
