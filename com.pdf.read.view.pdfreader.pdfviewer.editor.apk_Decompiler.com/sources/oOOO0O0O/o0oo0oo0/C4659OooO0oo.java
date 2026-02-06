package oOOO0O0O.o0Oo0Oo0;

import androidx.annotation.Nullable;
import java.util.Arrays;
import oOOO0O0O.o0Oo0.C4537OoooO0O;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0Oo0.OooO0oo  reason: case insensitive filesystem */
public final class C4659OooO0oo implements C4678Wja3o2vx62 {
    private static final int AVAILABLE_EXTRA_CAPACITY = 100;
    private int allocatedCount;
    private C4655HISPj7KHQ7[] availableAllocations = new C4655HISPj7KHQ7[100];
    private int availableCount = 0;
    private final int individualAllocationSize = 65536;
    @Nullable
    private final byte[] initialAllocationBlock = null;
    private int targetBufferSize;
    private final boolean trimOnReset = true;

    public final synchronized void BsUTWEAMAI(C4655HISPj7KHQ7 hISPj7KHQ7) {
        C4655HISPj7KHQ7[] hISPj7KHQ7Arr = this.availableAllocations;
        int i = this.availableCount;
        this.availableCount = i + 1;
        hISPj7KHQ7Arr[i] = hISPj7KHQ7;
        this.allocatedCount--;
        notifyAll();
    }

    public final synchronized void DxDJysLV5r(C4537OoooO0O ooooO0O) {
        while (ooooO0O != null) {
            try {
                C4655HISPj7KHQ7[] hISPj7KHQ7Arr = this.availableAllocations;
                int i = this.availableCount;
                this.availableCount = i + 1;
                C4655HISPj7KHQ7 hISPj7KHQ7 = ooooO0O.eyd3OXAZgV;
                hISPj7KHQ7.getClass();
                hISPj7KHQ7Arr[i] = hISPj7KHQ7;
                this.allocatedCount--;
                ooooO0O = ooooO0O.DxDJysLV5r;
                if (ooooO0O == null || ooooO0O.eyd3OXAZgV == null) {
                    ooooO0O = null;
                }
            } finally {
            }
        }
        notifyAll();
    }

    public final synchronized C4655HISPj7KHQ7 HISPj7KHQ7() {
        C4655HISPj7KHQ7 hISPj7KHQ7;
        try {
            int i = this.allocatedCount + 1;
            this.allocatedCount = i;
            int i2 = this.availableCount;
            if (i2 > 0) {
                C4655HISPj7KHQ7[] hISPj7KHQ7Arr = this.availableAllocations;
                int i3 = i2 - 1;
                this.availableCount = i3;
                hISPj7KHQ7 = hISPj7KHQ7Arr[i3];
                hISPj7KHQ7.getClass();
                this.availableAllocations[this.availableCount] = null;
            } else {
                C4655HISPj7KHQ7 hISPj7KHQ72 = new C4655HISPj7KHQ7(new byte[this.individualAllocationSize], 0);
                C4655HISPj7KHQ7[] hISPj7KHQ7Arr2 = this.availableAllocations;
                if (i > hISPj7KHQ7Arr2.length) {
                    this.availableAllocations = (C4655HISPj7KHQ7[]) Arrays.copyOf(hISPj7KHQ7Arr2, hISPj7KHQ7Arr2.length * 2);
                }
                hISPj7KHQ7 = hISPj7KHQ72;
            }
        } catch (Throwable th) {
            throw th;
        }
        return hISPj7KHQ7;
    }

    public final synchronized void R7N8DF4OVS() {
        if (this.trimOnReset) {
            cWbN6pumKk(0);
        }
    }

    public final synchronized void SJowARcXwM() {
        try {
            int i = 0;
            int max = Math.max(0, C4650Oooo0o0.cWbN6pumKk(this.targetBufferSize, this.individualAllocationSize) - this.allocatedCount);
            int i2 = this.availableCount;
            if (max < i2) {
                if (this.initialAllocationBlock != null) {
                    int i3 = i2 - 1;
                    while (i <= i3) {
                        C4655HISPj7KHQ7 hISPj7KHQ7 = this.availableAllocations[i];
                        hISPj7KHQ7.getClass();
                        if (hISPj7KHQ7.HISPj7KHQ7 == this.initialAllocationBlock) {
                            i++;
                        } else {
                            C4655HISPj7KHQ7 hISPj7KHQ72 = this.availableAllocations[i3];
                            hISPj7KHQ72.getClass();
                            if (hISPj7KHQ72.HISPj7KHQ7 != this.initialAllocationBlock) {
                                i3--;
                            } else {
                                C4655HISPj7KHQ7[] hISPj7KHQ7Arr = this.availableAllocations;
                                hISPj7KHQ7Arr[i] = hISPj7KHQ72;
                                hISPj7KHQ7Arr[i3] = hISPj7KHQ7;
                                i3--;
                                i++;
                            }
                        }
                    }
                    max = Math.max(max, i);
                    if (max >= this.availableCount) {
                        return;
                    }
                }
                Arrays.fill(this.availableAllocations, max, this.availableCount, (Object) null);
                this.availableCount = max;
            }
        } finally {
        }
    }

    public final int Wja3o2vx62() {
        return this.individualAllocationSize;
    }

    public final synchronized void cWbN6pumKk(int i) {
        boolean z = i < this.targetBufferSize;
        this.targetBufferSize = i;
        if (z) {
            SJowARcXwM();
        }
    }

    public final synchronized int eyd3OXAZgV() {
        return this.allocatedCount * this.individualAllocationSize;
    }
}
