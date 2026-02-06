package oOOO0O0O.o000Oooo;

import android.view.MotionEvent;

/* renamed from: oOOO0O0O.o000Oooo.Oooo0O0  reason: case insensitive filesystem */
public final class C1537Oooo0O0 {
    private static final long ASSUME_POINTER_STOPPED_MS = 40;
    private static final int HISTORY_SIZE = 20;
    private static final long RANGE_MS = 100;
    private int mDataPointsBufferLastUsedIndex = 0;
    private int mDataPointsBufferSize = 0;
    private final long[] mEventTimes = new long[20];
    private float mLastComputedVelocity = 0.0f;
    private final float[] mMovements = new float[20];

    public final void HISPj7KHQ7(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.mDataPointsBufferSize != 0 && eventTime - this.mEventTimes[this.mDataPointsBufferLastUsedIndex] > ASSUME_POINTER_STOPPED_MS) {
            this.mDataPointsBufferSize = 0;
            this.mLastComputedVelocity = 0.0f;
        }
        int i = (this.mDataPointsBufferLastUsedIndex + 1) % 20;
        this.mDataPointsBufferLastUsedIndex = i;
        int i2 = this.mDataPointsBufferSize;
        if (i2 != 20) {
            this.mDataPointsBufferSize = i2 + 1;
        }
        this.mMovements[i] = motionEvent.getAxisValue(26);
        this.mEventTimes[this.mDataPointsBufferLastUsedIndex] = eventTime;
    }

    public final void Wja3o2vx62() {
        long[] jArr;
        long j;
        float f;
        int i = this.mDataPointsBufferSize;
        float f2 = 0.0f;
        if (i >= 2) {
            int i2 = this.mDataPointsBufferLastUsedIndex;
            int i3 = ((i2 + 20) - (i - 1)) % 20;
            long j2 = this.mEventTimes[i2];
            while (true) {
                jArr = this.mEventTimes;
                j = jArr[i3];
                if (j2 - j <= RANGE_MS) {
                    break;
                }
                this.mDataPointsBufferSize--;
                i3 = (i3 + 1) % 20;
            }
            int i4 = this.mDataPointsBufferSize;
            if (i4 >= 2) {
                if (i4 == 2) {
                    int i5 = (i3 + 1) % 20;
                    long j3 = jArr[i5];
                    if (j != j3) {
                        f2 = this.mMovements[i5] / ((float) (j3 - j));
                    }
                } else {
                    int i6 = 0;
                    int i7 = 0;
                    float f3 = 0.0f;
                    while (true) {
                        f = 1.0f;
                        if (i6 >= this.mDataPointsBufferSize - 1) {
                            break;
                        }
                        int i8 = i6 + i3;
                        long[] jArr2 = this.mEventTimes;
                        long j4 = jArr2[i8 % 20];
                        int i9 = (i8 + 1) % 20;
                        if (jArr2[i9] != j4) {
                            i7++;
                            if (f3 < 0.0f) {
                                f = -1.0f;
                            }
                            float sqrt = f * ((float) Math.sqrt((double) (Math.abs(f3) * 2.0f)));
                            float f4 = this.mMovements[i9] / ((float) (this.mEventTimes[i9] - j4));
                            f3 += Math.abs(f4) * (f4 - sqrt);
                            if (i7 == 1) {
                                f3 *= 0.5f;
                            }
                        }
                        i6++;
                    }
                    if (f3 < 0.0f) {
                        f = -1.0f;
                    }
                    f2 = f * ((float) Math.sqrt((double) (Math.abs(f3) * 2.0f)));
                }
            }
        }
        float f5 = f2 * ((float) 1000);
        this.mLastComputedVelocity = f5;
        if (f5 < (-Math.abs(Float.MAX_VALUE))) {
            this.mLastComputedVelocity = -Math.abs(Float.MAX_VALUE);
        } else if (this.mLastComputedVelocity > Math.abs(Float.MAX_VALUE)) {
            this.mLastComputedVelocity = Math.abs(Float.MAX_VALUE);
        }
    }

    public final float eyd3OXAZgV(int i) {
        if (i != 26) {
            return 0.0f;
        }
        return this.mLastComputedVelocity;
    }
}
