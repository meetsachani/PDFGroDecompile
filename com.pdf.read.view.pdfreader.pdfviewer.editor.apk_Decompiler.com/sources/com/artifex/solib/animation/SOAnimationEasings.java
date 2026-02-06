package com.artifex.solib.animation;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class SOAnimationEasings {
    public static float A(float f) {
        float f2 = 1.0f - f;
        double d = (double) f2;
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        return 1.0f - (((f2 * f2) * f2) - (f2 * ((float) Math.sin(d * 3.141592653589793d))));
    }

    public static float B(float f) {
        double d = (double) f;
        float f2 = f * 2.0f;
        if (d < 0.5d) {
            double d2 = (double) f2;
            Double.isNaN(d2);
            Double.isNaN(d2);
            Double.isNaN(d2);
            return (((f2 * f2) * f2) - (f2 * ((float) Math.sin(d2 * 3.141592653589793d)))) * 0.5f;
        }
        float f3 = 1.0f - (f2 - 1.0f);
        double d3 = (double) f3;
        Double.isNaN(d3);
        Double.isNaN(d3);
        Double.isNaN(d3);
        return ((1.0f - (((f3 * f3) * f3) - (f3 * ((float) Math.sin(d3 * 3.141592653589793d))))) * 0.5f) + 0.5f;
    }

    public static float C(float f) {
        return 1.0f - D(1.0f - f);
    }

    public static float D(float f) {
        double d = (double) f;
        return d < 0.36363636363636365d ? ((121.0f * f) * f) / 16.0f : d < 0.7272727272727273d ? (((9.075f * f) * f) - (f * 9.9f)) + 3.4f : d < 0.9d ? (((12.066482f * f) * f) - (f * 19.635458f)) + 8.898061f : (((10.8f * f) * f) - (f * 20.52f)) + 10.72f;
    }

    public static float E(float f) {
        double d = (double) f;
        float f2 = f * 2.0f;
        return d < 0.5d ? C(f2) * 0.5f : (D(f2 - 1.0f) * 0.5f) + 0.5f;
    }

    public static float a(float f) {
        return f;
    }

    public static float b(float f) {
        return f * f;
    }

    public static float c(float f) {
        return -((f - 2.0f) * f);
    }

    public static float d(float f) {
        if (((double) f) < 0.5d) {
            return 2.0f * f * f;
        }
        return ((f * 4.0f) + ((-2.0f * f) * f)) - 1.0f;
    }

    public static float e(float f) {
        return f * f * f;
    }

    public static float f(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2) + 1.0f;
    }

    public static float g(float f) {
        if (((double) f) < 0.5d) {
            return 4.0f * f * f * f;
        }
        float f2 = (f * 2.0f) - 2.0f;
        return (0.5f * f2 * f2 * f2) + 1.0f;
    }

    public static float h(float f) {
        return f * f * f * f;
    }

    public static float i(float f) {
        float f2 = f - 1.0f;
        return C2371HISPj7KHQ7.Wja3o2vx62(1.0f, f, f2 * f2 * f2, 1.0f);
    }

    public static float j(float f) {
        if (((double) f) < 0.5d) {
            return 8.0f * f * f * f * f;
        }
        float f2 = f - 1.0f;
        return (-8.0f * f2 * f2 * f2 * f2) + 1.0f;
    }

    public static float k(float f) {
        return f * f * f * f * f;
    }

    public static float l(float f) {
        float f2 = f - 1.0f;
        return (f2 * f2 * f2 * f2 * f2) + 1.0f;
    }

    public static float m(float f) {
        if (((double) f) < 0.5d) {
            return 16.0f * f * f * f * f * f;
        }
        float f2 = (f * 2.0f) - 2.0f;
        return (0.5f * f2 * f2 * f2 * f2 * f2) + 1.0f;
    }

    public static float n(float f) {
        double d = (double) (f - 1.0f);
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        return ((float) Math.sin((d * 3.141592653589793d) / 2.0d)) + 1.0f;
    }

    public static float o(float f) {
        double d = (double) f;
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        return (float) Math.sin((d * 3.141592653589793d) / 2.0d);
    }

    public static float p(float f) {
        double d = (double) f;
        Double.isNaN(d);
        return ((float) (1.0d - Math.cos(C2371HISPj7KHQ7.HISPj7KHQ7(d, d, d, 3.141592653589793d)))) * 0.5f;
    }

    public static float q(float f) {
        return 1.0f - ((float) Math.sqrt((double) (1.0f - (f * f))));
    }

    public static float r(float f) {
        return (float) Math.sqrt((double) ((2.0f - f) * f));
    }

    public static float s(float f) {
        if (((double) f) < 0.5d) {
            return (1.0f - ((float) Math.sqrt((double) (1.0f - ((f * f) * 4.0f))))) * 0.5f;
        }
        float f2 = f * 2.0f;
        return (((float) Math.sqrt((double) ((f2 - 1.0f) * (-(f2 - 3.0f))))) + 1.0f) * 0.5f;
    }

    public static float t(float f) {
        return ((double) f) == 0.0d ? f : (float) Math.pow(2.0d, (double) ((f - 1.0f) * 10.0f));
    }

    public static float u(float f) {
        return ((double) f) == 1.0d ? f : 1.0f - ((float) Math.pow(2.0d, (double) (f * -10.0f)));
    }

    public static float v(float f) {
        double d = (double) f;
        return (d == 0.0d || d == 1.0d) ? f : d < 0.5d ? ((float) Math.pow(2.0d, (double) ((f * 20.0f) - 10.0f))) * 0.5f : (((float) Math.pow(2.0d, (double) ((f * -20.0f) + 10.0f))) * -0.5f) + 1.0f;
    }

    public static float w(float f) {
        double d = (double) f;
        Double.isNaN(d);
        return (float) (Math.pow(2.0d, (double) ((f - 1.0f) * 10.0f)) * Math.sin(C2371HISPj7KHQ7.HISPj7KHQ7(d, d, d, 20.420352248333657d)));
    }

    public static float x(float f) {
        double d = (double) (1.0f + f);
        Double.isNaN(d);
        return (float) ((Math.pow(2.0d, (double) (f * -10.0f)) * Math.sin(C2371HISPj7KHQ7.HISPj7KHQ7(d, d, d, -20.420352248333657d))) + 1.0d);
    }

    public static float y(float f) {
        double d;
        double d2 = (double) f;
        float f2 = f * 2.0f;
        if (d2 < 0.5d) {
            double d3 = (double) f2;
            Double.isNaN(d3);
            d = Math.pow(2.0d, (double) ((f2 - 1.0f) * 10.0f)) * Math.sin(C2371HISPj7KHQ7.HISPj7KHQ7(d3, d3, d3, 20.420352248333657d));
        } else {
            float f3 = f2 - 1.0f;
            double d4 = (double) (1.0f + f3);
            Double.isNaN(d4);
            d = (Math.pow(2.0d, (double) (f3 * -10.0f)) * Math.sin(C2371HISPj7KHQ7.HISPj7KHQ7(d4, d4, d4, -20.420352248333657d))) + 2.0d;
        }
        return ((float) d) * 0.5f;
    }

    public static float z(float f) {
        double d = (double) f;
        Double.isNaN(d);
        Double.isNaN(d);
        Double.isNaN(d);
        return ((f * f) * f) - (f * ((float) Math.sin(d * 3.141592653589793d)));
    }

    public static float a(int i, float f, float f2, float f3) {
        float f4;
        switch (i) {
            case 1:
                f4 = b(f3);
                break;
            case 2:
                f4 = c(f3);
                break;
            case 3:
                f4 = d(f3);
                break;
            case 4:
                f4 = e(f3);
                break;
            case 5:
                f4 = f(f3);
                break;
            case 6:
                f4 = g(f3);
                break;
            case 7:
                f4 = h(f3);
                break;
            case 8:
                f4 = i(f3);
                break;
            case 9:
                f4 = j(f3);
                break;
            case 10:
                f4 = k(f3);
                break;
            case 11:
                f4 = l(f3);
                break;
            case 12:
                f4 = m(f3);
                break;
            case 13:
                f4 = n(f3);
                break;
            case 14:
                f4 = o(f3);
                break;
            case 15:
                f4 = p(f3);
                break;
            case 16:
                f4 = q(f3);
                break;
            case 17:
                f4 = r(f3);
                break;
            case 18:
                f4 = s(f3);
                break;
            case 19:
                f4 = t(f3);
                break;
            case 20:
                f4 = u(f3);
                break;
            case 21:
                f4 = v(f3);
                break;
            case 22:
                f4 = w(f3);
                break;
            case 23:
                f4 = x(f3);
                break;
            case 24:
                f4 = y(f3);
                break;
            case 25:
                f4 = C(f3);
                break;
            case 26:
                f4 = D(f3);
                break;
            case 27:
                f4 = E(f3);
                break;
            case 28:
                f4 = z(f3);
                break;
            case 29:
                f4 = A(f3);
                break;
            case 30:
                f4 = B(f3);
                break;
            default:
                f4 = a(f3);
                break;
        }
        return (f4 * f2) + f;
    }
}
