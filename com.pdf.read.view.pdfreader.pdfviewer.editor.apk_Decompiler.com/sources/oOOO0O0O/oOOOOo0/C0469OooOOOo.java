package oOOO0O0O.OooOoO0;

/* renamed from: oOOO0O0O.OooOoO0.OooOOOo  reason: case insensitive filesystem */
public final class C0469OooOOOo {
    private static final float ALTIDUTE_CORRECTION_CIVIL_TWILIGHT = -0.10471976f;
    private static final float C1 = 0.0334196f;
    private static final float C2 = 3.49066E-4f;
    private static final float C3 = 5.236E-6f;
    private static final float DEGREES_TO_RADIANS = 0.017453292f;
    private static final float J0 = 9.0E-4f;
    private static final float OBLIQUITY = 0.4092797f;
    private static final long UTC_2000 = 946728000000L;
    private static C0469OooOOOo sInstance;
    public int HISPj7KHQ7;
    public long Wja3o2vx62;
    public long eyd3OXAZgV;

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.OooOoO0.OooOOOo, java.lang.Object] */
    public static C0469OooOOOo Wja3o2vx62() {
        if (sInstance == null) {
            sInstance = new Object();
        }
        return sInstance;
    }

    public final void HISPj7KHQ7(double d, double d2, long j) {
        float f = ((float) (j - UTC_2000)) / 8.64E7f;
        float f2 = (0.01720197f * f) + 6.24006f;
        double d3 = (double) f2;
        double sin = Math.sin(d3);
        Double.isNaN(d3);
        Double.isNaN(d3);
        Double.isNaN(d3);
        double sin2 = (Math.sin((double) (f2 * 3.0f)) * 5.236000106378924E-6d) + (Math.sin((double) (2.0f * f2)) * 3.4906598739326E-4d) + (sin * 0.03341960161924362d) + d3 + 1.796593063d + 3.141592653589793d;
        double d4 = (-d2) / 360.0d;
        double d5 = (double) (f - J0);
        Double.isNaN(d5);
        Double.isNaN(d5);
        Double.isNaN(d5);
        double round = (double) (((float) Math.round(d5 - d4)) + J0);
        Double.isNaN(round);
        Double.isNaN(round);
        Double.isNaN(round);
        double sin3 = (Math.sin(2.0d * sin2) * -0.0069d) + (Math.sin(d3) * 0.0053d) + round + d4;
        double asin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(sin2));
        double d6 = 0.01745329238474369d * d;
        double sin4 = (Math.sin(-0.10471975803375244d) - (Math.sin(asin) * Math.sin(d6))) / (Math.cos(asin) * Math.cos(d6));
        if (sin4 >= 1.0d) {
            this.HISPj7KHQ7 = 1;
        } else if (sin4 <= -1.0d) {
            this.HISPj7KHQ7 = 0;
        } else {
            double acos = (double) ((float) (Math.acos(sin4) / 6.283185307179586d));
            Double.isNaN(acos);
            Double.isNaN(acos);
            Double.isNaN(acos);
            this.eyd3OXAZgV = Math.round((sin3 + acos) * 8.64E7d) + UTC_2000;
            Double.isNaN(acos);
            Double.isNaN(acos);
            Double.isNaN(acos);
            long round2 = Math.round((sin3 - acos) * 8.64E7d) + UTC_2000;
            this.Wja3o2vx62 = round2;
            if (round2 >= j || this.eyd3OXAZgV <= j) {
                this.HISPj7KHQ7 = 1;
                return;
            } else {
                this.HISPj7KHQ7 = 0;
                return;
            }
        }
        this.eyd3OXAZgV = -1;
        this.Wja3o2vx62 = -1;
    }
}
