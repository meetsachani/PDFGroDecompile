package oOOO0O0O.oO0OooOo;

import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0OO00O.BsUTWEAMAI;
import oOOO0O0O.oO0OO00O.OooO00o;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OooOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8033Wja3o2vx62 {
    @NotNull
    public static final C8032HISPj7KHQ7 Companion = new C8032HISPj7KHQ7((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String FILENAME = "settings_vungle";
    @NotNull
    public static final String TPAT_FAILED_FILENAME = "vngFailedTpats";
    /* access modifiers changed from: private */
    @NotNull
    public static final ConcurrentHashMap<String, C8033Wja3o2vx62> filePreferenceMap = new ConcurrentHashMap<>();
    @NotNull
    private final File file;
    @NotNull
    private final Executor ioExecutor;
    @NotNull
    private final ConcurrentHashMap<String, Object> values;

    public /* synthetic */ C8033Wja3o2vx62(Executor executor, OooOO0O oooOO0O, String str, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(executor, oooOO0O, str);
    }

    /* access modifiers changed from: private */
    /* renamed from: apply$lambda-0  reason: not valid java name */
    public static final void m4426apply$lambda0(C8033Wja3o2vx62 wja3o2vx62, Serializable serializable) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "this$0");
        C8255OooO0o0.OooOOO0(serializable, "$serializable");
        OooO00o.writeSerializable(wja3o2vx62.file, serializable);
    }

    @NotNull
    public static final synchronized C8033Wja3o2vx62 get(@NotNull Executor executor, @NotNull OooOO0O oooOO0O, @NotNull String str) {
        C8033Wja3o2vx62 wja3o2vx62;
        synchronized (C8033Wja3o2vx62.class) {
            wja3o2vx62 = Companion.get(executor, oooOO0O, str);
        }
        return wja3o2vx62;
    }

    public final void apply() {
        this.ioExecutor.execute(new oOOO0O0O.oO000O0O.OooOO0O(6, this, new HashMap(this.values)));
    }

    public final boolean getBoolean(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "key");
        Object obj = this.values.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
    }

    public final int getInt(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "key");
        Object obj = this.values.get(str);
        return obj instanceof Integer ? ((Number) obj).intValue() : i;
    }

    public final long getLong(@NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(str, "key");
        Object obj = this.values.get(str);
        return obj instanceof Long ? ((Number) obj).longValue() : j;
    }

    @NotNull
    public final String getString(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "defaultValue");
        Object obj = this.values.get(str);
        return obj instanceof String ? (String) obj : str2;
    }

    @NotNull
    public final HashSet<String> getStringSet(@NotNull String str, @NotNull HashSet<String> hashSet) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(hashSet, "defaultValue");
        Object obj = this.values.get(str);
        return obj instanceof HashSet ? BsUTWEAMAI.getNewHashSet((HashSet) obj) : hashSet;
    }

    @NotNull
    public final C8033Wja3o2vx62 put(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.values.put(str, Boolean.valueOf(z));
        return this;
    }

    @NotNull
    public final C8033Wja3o2vx62 remove(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        if (this.values.containsKey(str)) {
            this.values.remove(str);
        }
        return this;
    }

    private C8033Wja3o2vx62(Executor executor, OooOO0O oooOO0O, String str) {
        this.ioExecutor = executor;
        File file2 = new File(oooOO0O.getSharedPrefsDir(), str);
        this.file = file2;
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        this.values = concurrentHashMap;
        Object readSerializable = OooO00o.readSerializable(file2);
        if (readSerializable instanceof HashMap) {
            concurrentHashMap.putAll((HashMap) readSerializable);
        }
    }

    @NotNull
    public final C8033Wja3o2vx62 put(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.values.put(str, str2);
        return this;
    }

    @Nullable
    public final Boolean getBoolean(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        Object obj = this.values.get(str);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        return null;
    }

    @Nullable
    public final String getString(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        Object obj = this.values.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @NotNull
    public final C8033Wja3o2vx62 put(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.values.put(str, Integer.valueOf(i));
        return this;
    }

    @NotNull
    public final C8033Wja3o2vx62 put(@NotNull String str, @Nullable HashSet<String> hashSet) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.values.put(str, BsUTWEAMAI.getNewHashSet(hashSet));
        return this;
    }

    @NotNull
    public final C8033Wja3o2vx62 put(@NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.values.put(str, Long.valueOf(j));
        return this;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8033Wja3o2vx62(Executor executor, OooOO0O oooOO0O, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(executor, oooOO0O, (i & 4) != 0 ? FILENAME : str);
    }
}
