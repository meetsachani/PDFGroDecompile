package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import com.moloco.sdk.internal.C6858OooO0o0;
import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream.DxDJysLV5r;
import java.io.File;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.FileWalkDirection;
import oOOO0O0O.oO0oO.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8309OooO;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;

public final class SJowARcXwM {
    public final C8577R7N8DF4OVS BsUTWEAMAI = C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62());
    public final eyd3OXAZgV DxDJysLV5r;
    public final OyIbF7L6XB HISPj7KHQ7;
    public final ConcurrentHashMap R7N8DF4OVS = new ConcurrentHashMap();
    public final ConcurrentHashMap SJowARcXwM = new ConcurrentHashMap();
    public final Wja3o2vx62 Wja3o2vx62;
    public final HashSet cWbN6pumKk = new HashSet();
    public final HISPj7KHQ7 eyd3OXAZgV;

    public SJowARcXwM(OyIbF7L6XB oyIbF7L6XB, Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "mediaConfig");
        this.HISPj7KHQ7 = oyIbF7L6XB;
        this.Wja3o2vx62 = wja3o2vx62;
        this.eyd3OXAZgV = hISPj7KHQ7;
        this.DxDJysLV5r = eyd3oxazgv;
        C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62());
    }

    public static final void HISPj7KHQ7(SJowARcXwM sJowARcXwM, File file) {
        sJowARcXwM.getClass();
        try {
            C8255OooO0o0.OooOOO0(file, "<this>");
            FileWalkDirection fileWalkDirection = FileWalkDirection.TOP_DOWN;
            C8255OooO0o0.OooOOO0(fileWalkDirection, "direction");
            C8309OooO oooO = new C8309OooO(C8313OooO0Oo.cWbN6pumKk(new oOOO0O0O.oO0oO.SJowARcXwM(file, fileWalkDirection), j$c.a));
            long j = 0;
            while (oooO.hasNext()) {
                j += ((Number) oooO.next()).longValue();
            }
            sJowARcXwM.HISPj7KHQ7.getClass();
            if (j >= ((long) 209715200)) {
                try {
                    OyIbF7L6XB.Oooo00o(file);
                } catch (Exception e) {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", e.toString(), e, false, 8, (Object) null);
                }
            }
        } catch (Exception e2) {
            Exception exc = e2;
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheRepository", exc.toString(), exc, false, 8, (Object) null);
        }
    }

    public final OooOOO0 Wja3o2vx62() {
        eyd3OXAZgV eyd3oxazgv = this.DxDJysLV5r;
        OooOOO0 HISPj7KHQ72 = eyd3oxazgv.HISPj7KHQ7();
        if (HISPj7KHQ72 instanceof OooOO0O) {
            HISPj7KHQ72 = eyd3oxazgv.DxDJysLV5r();
        } else if (!(HISPj7KHQ72 instanceof C6861OooOO0o)) {
            throw new NoWhenBranchMatchedException();
        }
        if (HISPj7KHQ72 instanceof OooOO0O) {
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb = new StringBuilder("Failed to retrieve storageDir with error code: ");
            C6858OooO0o0 oooO0o0 = (C6858OooO0o0) ((OooOO0O) HISPj7KHQ72).HISPj7KHQ7;
            sb.append(oooO0o0.Wja3o2vx62);
            MolocoLogger.warn$default(molocoLogger, "MediaCacheRepository", sb.toString(), (Throwable) null, false, 12, (Object) null);
            switch (oooO0o0.Wja3o2vx62) {
                case 100:
                    return new OooOO0O(new DxDJysLV5r(DxDJysLV5r.eyd3OXAZgV));
                case 101:
                    return new OooOO0O(new DxDJysLV5r(DxDJysLV5r.Wja3o2vx62));
                case 102:
                    return new OooOO0O(new DxDJysLV5r(DxDJysLV5r.HISPj7KHQ7));
                default:
                    return new OooOO0O(new DxDJysLV5r(DxDJysLV5r.DxDJysLV5r));
            }
        } else if (HISPj7KHQ72 instanceof C6861OooOO0o) {
            return new C6861OooOO0o(((C6861OooOO0o) HISPj7KHQ72).HISPj7KHQ7);
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}
