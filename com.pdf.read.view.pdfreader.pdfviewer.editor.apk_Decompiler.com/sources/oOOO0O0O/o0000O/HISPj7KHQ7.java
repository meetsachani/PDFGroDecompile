package oOOO0O0O.o0000O;

public final class HISPj7KHQ7 {
    private boolean initialCondition = true;
    private long previousT = Long.MAX_VALUE;
    private float previousX = Float.NaN;
    private float work;

    public final void HISPj7KHQ7(long j, float f) {
        if (this.previousT == Long.MAX_VALUE || Float.isNaN(this.previousX)) {
            this.previousT = j;
            this.previousX = f;
        } else if (j == this.previousT) {
            this.previousX = f;
        } else {
            float f2 = this.work;
            float signum = Math.signum(f2) * ((float) Math.sqrt((double) (Math.abs(f2) * ((float) 2))));
            float f3 = (f - this.previousX) / (((float) (j - this.previousT)) * 0.001f);
            float abs = (Math.abs(f3) * (f3 - signum)) + this.work;
            this.work = abs;
            if (this.initialCondition) {
                this.work = abs * 0.5f;
                this.initialCondition = false;
            }
            this.previousT = j;
            this.previousX = f;
        }
    }

    public final float Wja3o2vx62() {
        float f = this.work;
        return Math.signum(f) * ((float) Math.sqrt((double) (Math.abs(f) * ((float) 2))));
    }

    public final void eyd3OXAZgV() {
        this.work = 0.0f;
        this.previousT = Long.MAX_VALUE;
        this.previousX = Float.NaN;
        this.initialCondition = true;
    }
}
