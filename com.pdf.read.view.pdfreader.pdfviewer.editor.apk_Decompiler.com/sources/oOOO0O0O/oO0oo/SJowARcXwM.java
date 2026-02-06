package oOOO0O0O.oO0oO;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.io.FileWalkDirection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8310OooO00o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SJowARcXwM implements C8310OooO00o {
    /* access modifiers changed from: private */
    @NotNull
    public final FileWalkDirection direction;
    /* access modifiers changed from: private */
    public final int maxDepth = Integer.MAX_VALUE;
    /* access modifiers changed from: private */
    @Nullable
    public final Function1<File, Boolean> onEnter = null;
    /* access modifiers changed from: private */
    @Nullable
    public final Function2<File, IOException, Unit> onFail = null;
    /* access modifiers changed from: private */
    @Nullable
    public final Function1<File, Unit> onLeave = null;
    /* access modifiers changed from: private */
    @NotNull
    public final File start;

    public SJowARcXwM(File file, FileWalkDirection fileWalkDirection) {
        C8255OooO0o0.OooOOO0(file, "start");
        C8255OooO0o0.OooOOO0(fileWalkDirection, "direction");
        this.start = file;
        this.direction = fileWalkDirection;
    }

    public final Iterator iterator() {
        return new R7N8DF4OVS(this);
    }
}
