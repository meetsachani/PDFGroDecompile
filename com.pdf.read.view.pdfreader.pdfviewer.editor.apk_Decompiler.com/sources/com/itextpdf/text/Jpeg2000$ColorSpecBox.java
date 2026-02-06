package com.itextpdf.text;

import java.util.ArrayList;

public class Jpeg2000$ColorSpecBox extends ArrayList<Integer> {
    private byte[] colorProfile;

    public int getApprox() {
        return ((Integer) get(2)).intValue();
    }

    public byte[] getColorProfile() {
        return this.colorProfile;
    }

    public int getEnumCs() {
        return ((Integer) get(3)).intValue();
    }

    public int getMeth() {
        return ((Integer) get(0)).intValue();
    }

    public int getPrec() {
        return ((Integer) get(1)).intValue();
    }

    public void setColorProfile(byte[] bArr) {
        this.colorProfile = bArr;
    }
}
