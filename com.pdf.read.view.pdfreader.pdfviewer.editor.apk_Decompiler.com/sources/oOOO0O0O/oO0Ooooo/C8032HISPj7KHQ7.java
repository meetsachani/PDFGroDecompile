package oOOO0O0O.oO0OooOo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0OooOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8032HISPj7KHQ7 {
    private C8032HISPj7KHQ7() {
    }

    public static /* synthetic */ C8033Wja3o2vx62 get$default(C8032HISPj7KHQ7 hISPj7KHQ7, Executor executor, OooOO0O oooOO0O, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = C8033Wja3o2vx62.FILENAME;
        }
        return hISPj7KHQ7.get(executor, oooOO0O, str);
    }

    public static /* synthetic */ void getFILENAME$annotations() {
    }

    @NotNull
    public final synchronized C8033Wja3o2vx62 get(@NotNull Executor executor, @NotNull OooOO0O oooOO0O, @NotNull String str) {
        Object obj;
        try {
            C8255OooO0o0.OooOOO0(executor, "ioExecutor");
            C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
            C8255OooO0o0.OooOOO0(str, "filename");
            ConcurrentHashMap access$getFilePreferenceMap$cp = C8033Wja3o2vx62.filePreferenceMap;
            obj = access$getFilePreferenceMap$cp.get(str);
            if (obj == null) {
                obj = new C8033Wja3o2vx62(executor, oooOO0O, str, (C8263OyIbF7L6XB) null);
                Object putIfAbsent = access$getFilePreferenceMap$cp.putIfAbsent(str, obj);
                if (putIfAbsent != null) {
                    obj = putIfAbsent;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C8033Wja3o2vx62) obj;
    }

    public /* synthetic */ C8032HISPj7KHQ7(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
