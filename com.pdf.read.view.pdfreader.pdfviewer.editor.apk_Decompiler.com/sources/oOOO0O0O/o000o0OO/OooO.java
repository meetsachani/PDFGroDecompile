package oOOO0O0O.o000o0OO;

import android.os.FileObserver;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public final class OooO extends FileObserver {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    public static final Object LOCK = new Object();
    /* access modifiers changed from: private */
    public static final Map<String, OooO> fileObservers = new LinkedHashMap();
    /* access modifiers changed from: private */
    public final CopyOnWriteArrayList<Function1<String, Unit>> delegates = new CopyOnWriteArrayList<>();
    private final String path;

    public OooO(String str) {
        super(str, 128);
        this.path = str;
    }

    public final void onEvent(int i, String str) {
        for (Function1 invoke : this.delegates) {
            invoke.invoke(str);
        }
    }
}
