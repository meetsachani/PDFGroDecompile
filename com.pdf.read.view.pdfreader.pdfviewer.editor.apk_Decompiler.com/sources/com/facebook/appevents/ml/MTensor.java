package com.facebook.appevents.ml;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOOoO.C8304cWbN6pumKk;
import org.jetbrains.annotations.NotNull;

public final class MTensor {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    private int capacity;
    @NotNull
    private float[] data;
    @NotNull
    private int[] shape;

    public static final class Companion {
        public Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
        }

        public static final int access$getCapacity(Companion companion, int[] iArr) {
            companion.getClass();
            if (iArr.length != 0) {
                int i = iArr[0];
                C8304cWbN6pumKk R7N8DF4OVS = new C8301R7N8DF4OVS(1, iArr.length - 1, 1).iterator();
                while (R7N8DF4OVS.hasNext()) {
                    i *= iArr[R7N8DF4OVS.HISPj7KHQ7()];
                }
                return i;
            }
            throw new UnsupportedOperationException("Empty array can't be reduced.");
        }
    }

    public MTensor(@NotNull int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "shape");
        this.shape = iArr;
        int access$getCapacity = Companion.access$getCapacity(Companion, iArr);
        this.capacity = access$getCapacity;
        this.data = new float[access$getCapacity];
    }

    @NotNull
    public final float[] getData() {
        return this.data;
    }

    public final int getShape(int i) {
        return this.shape[i];
    }

    public final int getShapeSize() {
        return this.shape.length;
    }

    public final void reshape(@NotNull int[] iArr) {
        C8255OooO0o0.OooOOO0(iArr, "shape");
        this.shape = iArr;
        int access$getCapacity = Companion.access$getCapacity(Companion, iArr);
        float[] fArr = new float[access$getCapacity];
        System.arraycopy(this.data, 0, fArr, 0, Math.min(this.capacity, access$getCapacity));
        this.data = fArr;
        this.capacity = access$getCapacity;
    }
}
