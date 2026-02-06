package oOOO0O0O.oO0oooOO;

import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oooOO.OooO0oo  reason: case insensitive filesystem */
public final class C8776OooO0oo {
    @Nullable
    private final Long createdAtMillis;
    @NotNull
    private final Map<KClass<?>, Object> extras;
    private final boolean isDirectory;
    private final boolean isRegularFile;
    @Nullable
    private final Long lastAccessedAtMillis;
    @Nullable
    private final Long lastModifiedAtMillis;
    @Nullable
    private final Long size;
    @Nullable
    private final C8787OooOo symlinkTarget;

    public C8776OooO0oo(boolean z, boolean z2, C8787OooOo oooOo, Long l, Long l2, Long l3, Long l4, Map map) {
        C8255OooO0o0.OooOOO0(map, "extras");
        this.isRegularFile = z;
        this.isDirectory = z2;
        this.symlinkTarget = oooOo;
        this.size = l;
        this.createdAtMillis = l2;
        this.lastModifiedAtMillis = l3;
        this.lastAccessedAtMillis = l4;
        this.extras = HISPj7KHQ7.OooO0Oo(map);
    }

    public static C8776OooO0oo HISPj7KHQ7(C8776OooO0oo oooO0oo, C8787OooOo oooOo) {
        boolean z = oooO0oo.isRegularFile;
        boolean z2 = oooO0oo.isDirectory;
        Long l = oooO0oo.size;
        Long l2 = oooO0oo.createdAtMillis;
        Long l3 = oooO0oo.lastModifiedAtMillis;
        Long l4 = oooO0oo.lastAccessedAtMillis;
        Map<KClass<?>, Object> map = oooO0oo.extras;
        C8255OooO0o0.OooOOO0(map, "extras");
        return new C8776OooO0oo(z, z2, oooOo, l, l2, l3, l4, map);
    }

    public final boolean BsUTWEAMAI() {
        return this.isDirectory;
    }

    public final C8787OooOo DxDJysLV5r() {
        return this.symlinkTarget;
    }

    public final boolean R7N8DF4OVS() {
        return this.isRegularFile;
    }

    public final Long Wja3o2vx62() {
        return this.lastModifiedAtMillis;
    }

    public final Long eyd3OXAZgV() {
        return this.size;
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.isRegularFile) {
            arrayList.add("isRegularFile");
        }
        if (this.isDirectory) {
            arrayList.add("isDirectory");
        }
        if (this.size != null) {
            arrayList.add("byteCount=" + this.size);
        }
        if (this.createdAtMillis != null) {
            arrayList.add("createdAt=" + this.createdAtMillis);
        }
        if (this.lastModifiedAtMillis != null) {
            arrayList.add("lastModifiedAt=" + this.lastModifiedAtMillis);
        }
        if (this.lastAccessedAtMillis != null) {
            arrayList.add("lastAccessedAt=" + this.lastAccessedAtMillis);
        }
        if (!this.extras.isEmpty()) {
            arrayList.add("extras=" + this.extras);
        }
        return OooOO0.o0000O0O(arrayList, ", ", "FileMetadata(", ")", (Function1) null, 56);
    }

    public /* synthetic */ C8776OooO0oo(boolean z, boolean z2, C8787OooOo oooOo, Long l, Long l2, Long l3, Long l4) {
        this(z, z2, oooOo, l, l2, l3, l4, HISPj7KHQ7.BsUTWEAMAI());
    }
}
