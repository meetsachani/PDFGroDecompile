package androidx.compose.animation.core;

import kotlin.Pair;
import oOOO0O0O.Ooooo00.C0836OooO0O0;
import oOOO0O0O.Ooooo00.C0845OooOO0o;
import oOOO0O0O.Ooooo00.OooOo;

public final class eyd3OXAZgV implements C0845OooOO0o {
    private final float dampingRatio;
    private final OooOo spring;
    private final float stiffness;
    private final float visibilityThreshold;

    public eyd3OXAZgV(float f, float f2, float f3) {
        this.dampingRatio = f;
        this.stiffness = f2;
        this.visibilityThreshold = f3;
        OooOo oooOo = new OooOo();
        oooOo.eyd3OXAZgV(f);
        oooOo.BsUTWEAMAI(f2);
        this.spring = oooOo;
    }

    public final float BsUTWEAMAI(float f, float f2, float f3, long j) {
        this.spring.DxDJysLV5r(f2);
        return Float.intBitsToFloat((int) (this.spring.R7N8DF4OVS(f, f3, j / 1000000) >> 32));
    }

    public final long DxDJysLV5r(float f, float f2, float f3) {
        double d;
        double d2;
        C0836OooO0O0 oooO0O0;
        long j;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        float Wja3o2vx62 = this.spring.Wja3o2vx62();
        float HISPj7KHQ7 = this.spring.HISPj7KHQ7();
        float f4 = this.visibilityThreshold;
        double d9 = (double) Wja3o2vx62;
        double d10 = (double) HISPj7KHQ7;
        double d11 = (double) (f3 / f4);
        double d12 = (double) ((f - f2) / f4);
        double d13 = (double) 1.0f;
        double sqrt = d10 * 2.0d * Math.sqrt(d9);
        double d14 = -sqrt;
        double d15 = (sqrt * sqrt) - (4.0d * d9);
        int i = (d15 > 0.0d ? 1 : (d15 == 0.0d ? 0 : -1));
        if (i < 0) {
            d = d13;
            d2 = d10;
            oooO0O0 = new C0836OooO0O0(0.0d, Math.sqrt(Math.abs(d15)));
        } else {
            d2 = d10;
            d = d13;
            oooO0O0 = new C0836OooO0O0(Math.sqrt(d15), 0.0d);
        }
        oooO0O0._real = oooO0O0._real + d14;
        oooO0O0._real = oooO0O0._real / 2.0d;
        oooO0O0._imaginary = oooO0O0._imaginary / 2.0d;
        C0836OooO0O0 oooO0O02 = i < 0 ? new C0836OooO0O0(0.0d, Math.sqrt(Math.abs(d15))) : new C0836OooO0O0(Math.sqrt(d15), 0.0d);
        double d16 = (double) -1;
        oooO0O02._real = oooO0O02._real * d16;
        oooO0O02._imaginary = oooO0O02._imaginary * d16;
        oooO0O02._real = oooO0O02._real + d14;
        oooO0O02._real = oooO0O02._real / 2.0d;
        oooO0O02._imaginary = oooO0O02._imaginary / 2.0d;
        Pair pair = new Pair(oooO0O0, oooO0O02);
        int i2 = (d12 > 0.0d ? 1 : (d12 == 0.0d ? 0 : -1));
        if (i2 == 0 && d11 == 0.0d) {
            j = 0;
        } else {
            if (i2 < 0) {
                d11 = -d11;
            }
            double abs = Math.abs(d12);
            double d17 = Double.MAX_VALUE;
            if (d2 > 1.0d) {
                double R7N8DF4OVS = ((C0836OooO0O0) pair.getFirst()).R7N8DF4OVS();
                double R7N8DF4OVS2 = ((C0836OooO0O0) pair.getSecond()).R7N8DF4OVS();
                double d18 = R7N8DF4OVS - R7N8DF4OVS2;
                double d19 = ((R7N8DF4OVS * abs) - d11) / d18;
                double d20 = abs - d19;
                d3 = Math.log(Math.abs(d / d20)) / R7N8DF4OVS;
                double log = Math.log(Math.abs(d / d19)) / R7N8DF4OVS2;
                if (!(!Double.isInfinite(d3) && !Double.isNaN(d3))) {
                    d3 = log;
                } else {
                    if (!(true ^ (!Double.isInfinite(log) && !Double.isNaN(log)))) {
                        d3 = Math.max(d3, log);
                    }
                }
                double d21 = d20 * R7N8DF4OVS;
                double log2 = Math.log(d21 / ((-d19) * R7N8DF4OVS2)) / (R7N8DF4OVS2 - R7N8DF4OVS);
                if (Double.isNaN(log2) || log2 <= 0.0d) {
                    d6 = -d;
                } else {
                    if (log2 > 0.0d) {
                        if ((-((Math.exp(log2 * R7N8DF4OVS2) * d19) + (Math.exp(R7N8DF4OVS * log2) * d20))) < d) {
                            if (d19 <= 0.0d || d20 >= 0.0d) {
                                d7 = d3;
                                d8 = d;
                            } else {
                                d8 = d;
                                d7 = 0.0d;
                            }
                            d6 = -d8;
                            d3 = d7;
                        }
                    }
                    d3 = Math.log((-((d19 * R7N8DF4OVS2) * R7N8DF4OVS2)) / (d21 * R7N8DF4OVS)) / d18;
                    d6 = d;
                }
                SpringEstimationKt$estimateOverDamped$fn$1 springEstimationKt$estimateOverDamped$fn$1 = new SpringEstimationKt$estimateOverDamped$fn$1(d20, R7N8DF4OVS, d19, R7N8DF4OVS2, d6);
                SpringEstimationKt$estimateOverDamped$fnPrime$1 springEstimationKt$estimateOverDamped$fnPrime$1 = new SpringEstimationKt$estimateOverDamped$fnPrime$1(d20, R7N8DF4OVS, d19, R7N8DF4OVS2);
                if (Math.abs(((Number) springEstimationKt$estimateOverDamped$fn$1.invoke(Double.valueOf(d3))).doubleValue()) >= 1.0E-4d) {
                    int i3 = 0;
                    while (d17 > 0.001d && i3 < 100) {
                        i3++;
                        double doubleValue = d3 - (((Number) springEstimationKt$estimateOverDamped$fn$1.invoke(Double.valueOf(d3))).doubleValue() / ((Number) springEstimationKt$estimateOverDamped$fnPrime$1.invoke(Double.valueOf(d3))).doubleValue());
                        d17 = Math.abs(d3 - doubleValue);
                        d3 = doubleValue;
                    }
                }
            } else {
                double d22 = d;
                if (d2 < 1.0d) {
                    double R7N8DF4OVS3 = ((C0836OooO0O0) pair.getFirst()).R7N8DF4OVS();
                    double BsUTWEAMAI = (d11 - (R7N8DF4OVS3 * abs)) / ((C0836OooO0O0) pair.getFirst()).BsUTWEAMAI();
                    d3 = Math.log(d22 / Math.sqrt((BsUTWEAMAI * BsUTWEAMAI) + (abs * abs))) / R7N8DF4OVS3;
                } else {
                    double R7N8DF4OVS4 = ((C0836OooO0O0) pair.getFirst()).R7N8DF4OVS();
                    double d23 = R7N8DF4OVS4 * abs;
                    double d24 = d11 - d23;
                    double log3 = Math.log(Math.abs(d22 / abs)) / R7N8DF4OVS4;
                    double log4 = Math.log(Math.abs(d22 / d24));
                    double d25 = log4;
                    for (int i4 = 0; i4 < 6; i4++) {
                        d25 = log4 - Math.log(Math.abs(d25 / R7N8DF4OVS4));
                    }
                    double d26 = d25 / R7N8DF4OVS4;
                    if (!(!Double.isInfinite(log3) && !Double.isNaN(log3))) {
                        log3 = d26;
                    } else {
                        if (!(true ^ (!Double.isInfinite(d26) && !Double.isNaN(d26)))) {
                            log3 = Math.max(log3, d26);
                        }
                    }
                    double d27 = (-(d23 + d24)) / (R7N8DF4OVS4 * d24);
                    if (Double.isNaN(d27) || d27 <= 0.0d) {
                        d4 = -d22;
                        d5 = log3;
                    } else {
                        if (d27 > 0.0d) {
                            double d28 = R7N8DF4OVS4 * d27;
                            if ((-((Math.exp(d28) * d27 * d24) + (Math.exp(d28) * abs))) < d22) {
                                d5 = (d24 >= 0.0d || abs <= 0.0d) ? log3 : 0.0d;
                                d4 = -d22;
                            }
                        }
                        d5 = (-(2.0d / R7N8DF4OVS4)) - (abs / d24);
                        d4 = d22;
                    }
                    SpringEstimationKt$estimateCriticallyDamped$fn$1 springEstimationKt$estimateCriticallyDamped$fn$1 = new SpringEstimationKt$estimateCriticallyDamped$fn$1(abs, d24, R7N8DF4OVS4, d4);
                    SpringEstimationKt$estimateCriticallyDamped$fnPrime$1 springEstimationKt$estimateCriticallyDamped$fnPrime$1 = new SpringEstimationKt$estimateCriticallyDamped$fnPrime$1(d24, R7N8DF4OVS4, abs);
                    double d29 = d5;
                    int i5 = 0;
                    while (d17 > 0.001d && i5 < 100) {
                        i5++;
                        double doubleValue2 = d3 - (((Number) springEstimationKt$estimateCriticallyDamped$fn$1.invoke(Double.valueOf(d3))).doubleValue() / ((Number) springEstimationKt$estimateCriticallyDamped$fnPrime$1.invoke(Double.valueOf(d3))).doubleValue());
                        d17 = Math.abs(d3 - doubleValue2);
                        d29 = doubleValue2;
                    }
                }
            }
            j = (long) (d3 * 1000.0d);
        }
        return j * 1000000;
    }

    public final float Wja3o2vx62(float f, float f2, float f3, long j) {
        this.spring.DxDJysLV5r(f2);
        return Float.intBitsToFloat((int) (this.spring.R7N8DF4OVS(f, f3, j / 1000000) & 4294967295L));
    }

    public final float eyd3OXAZgV(float f, float f2, float f3) {
        return 0.0f;
    }
}
