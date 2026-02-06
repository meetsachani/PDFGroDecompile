package com.bytedance.sdk.component.vDE.Is.vDE;

final class rJU {
    static eV Is;
    static long vDE;

    private rJU() {
    }

    public static eV Is() {
        synchronized (rJU.class) {
            eV eVVar = Is;
            if (eVVar == null) {
                return new eV();
            }
            Is = eVVar.rJU;
            eVVar.rJU = null;
            vDE -= 8192;
            return eVVar;
        }
    }

    public static void Is(eV eVVar) {
        if (eVVar.rJU != null || eVVar.bTR != null) {
            throw new IllegalArgumentException();
        } else if (!eVVar.EM) {
            synchronized (rJU.class) {
                try {
                    long j = vDE;
                    if (j + 8192 <= 65536) {
                        vDE = j + 8192;
                        eVVar.rJU = Is;
                        eVVar.Eq = 0;
                        eVVar.vDE = 0;
                        Is = eVVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
