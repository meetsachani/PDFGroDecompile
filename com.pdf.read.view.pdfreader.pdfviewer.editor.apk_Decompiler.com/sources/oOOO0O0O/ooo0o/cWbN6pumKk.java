package oOOO0O0O.ooo0o;

import io.ktor.utils.io.pool.HISPj7KHQ7;
import oOOO0O0O.oO0O0ooo.C7749Wja3o2vx62;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0OO00.DxDJysLV5r;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public abstract class cWbN6pumKk {
    private static final int BUFFER_OBJECT_POOL_SIZE;
    private static final int BUFFER_POOL_SIZE;
    private static final int BUFFER_SIZE;
    @NotNull
    private static final BsUTWEAMAI BufferObjectNoPool = new C7749Wja3o2vx62(2);
    @NotNull
    private static final BsUTWEAMAI BufferObjectPool;
    @NotNull
    private static final BsUTWEAMAI BufferPool;

    static {
        int OooOoO = Wja3o2vx62.OooOoO(4096, "BufferSize");
        BUFFER_SIZE = OooOoO;
        int OooOoO2 = Wja3o2vx62.OooOoO(2048, "BufferPoolSize");
        BUFFER_POOL_SIZE = OooOoO2;
        int OooOoO3 = Wja3o2vx62.OooOoO(1024, "BufferObjectPoolSize");
        BUFFER_OBJECT_POOL_SIZE = OooOoO3;
        BufferPool = new DxDJysLV5r(OooOoO2, OooOoO);
        BufferObjectPool = new HISPj7KHQ7(OooOoO3);
    }

    public static final BsUTWEAMAI DxDJysLV5r() {
        return BufferPool;
    }

    public static final int HISPj7KHQ7() {
        return BUFFER_SIZE;
    }

    public static final BsUTWEAMAI Wja3o2vx62() {
        return BufferObjectNoPool;
    }

    public static final BsUTWEAMAI eyd3OXAZgV() {
        return BufferObjectPool;
    }
}
