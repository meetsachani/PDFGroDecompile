package com.bytedance.sdk.component.vDE.Is;

public class vZ {
    public String EM;
    public VH Eq;
    public byte[] eV;
    public Is rJU;

    public enum Is {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public vZ() {
    }

    public static vZ Is(VH vh, String str) {
        return new vZ(vh, str, Is.STRING_TYPE);
    }

    public vZ(VH vh, String str, Is is) {
        this.Eq = vh;
        this.EM = str;
        this.rJU = is;
    }

    public static vZ Is(VH vh, byte[] bArr) {
        return new vZ(vh, bArr, Is.BYTE_ARRAY_TYPE);
    }

    public vZ(VH vh, byte[] bArr, Is is) {
        this.Eq = vh;
        this.eV = bArr;
        this.rJU = is;
    }
}
