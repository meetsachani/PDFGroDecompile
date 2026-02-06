package oOOO0O0O.o0o00oo0;

import java.util.List;

public abstract class o00O0O {
    private static final o00O0O FULL_INSTANCE = new o0OoOo0();
    private static final o00O0O LITE_INSTANCE = new C6190ooOO();

    private o00O0O() {
    }

    public static o00O0O full() {
        return FULL_INSTANCE;
    }

    public static o00O0O lite() {
        return LITE_INSTANCE;
    }

    public abstract void makeImmutableListAt(Object obj, long j);

    public abstract <L> void mergeListsAt(Object obj, Object obj2, long j);

    public abstract <L> List<L> mutableListAt(Object obj, long j);
}
