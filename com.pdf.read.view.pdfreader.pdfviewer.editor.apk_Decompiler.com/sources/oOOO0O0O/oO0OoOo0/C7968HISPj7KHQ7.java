package oOOO0O0O.oO0OoOo0;

import com.inmobi.commons.core.configs.AdConfig;

/* renamed from: oOOO0O0O.oO0OoOo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7968HISPj7KHQ7 {
    private static final int ASSEMBLE_DOCUMENT_BIT = 11;
    private static final int DEFAULT_PERMISSIONS = -4;
    private static final int EXTRACT_BIT = 5;
    private static final int EXTRACT_FOR_ACCESSIBILITY_BIT = 10;
    private static final int FAITHFUL_PRINT_BIT = 12;
    private static final int FILL_IN_FORM_BIT = 9;
    private static final int MODIFICATION_BIT = 4;
    private static final int MODIFY_ANNOTATIONS_BIT = 6;
    private static final int PRINT_BIT = 3;
    private int bytes;
    private boolean readOnly;

    public C7968HISPj7KHQ7(byte[] bArr) {
        this.readOnly = false;
        this.bytes = 0;
        int i = (bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.bytes = i;
        int i2 = (i | (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8;
        this.bytes = i2;
        int i3 = (i2 | (bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) << 8;
        this.bytes = i3;
        this.bytes = (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | i3;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0OoOo0.HISPj7KHQ7, java.lang.Object] */
    public static C7968HISPj7KHQ7 HISPj7KHQ7() {
        ? obj = new Object();
        obj.readOnly = false;
        obj.bytes = -4;
        obj.Wja3o2vx62(11, true);
        if (!obj.readOnly) {
            obj.Wja3o2vx62(5, true);
        }
        if (!obj.readOnly) {
            obj.Wja3o2vx62(10, true);
        }
        if (!obj.readOnly) {
            obj.Wja3o2vx62(9, true);
        }
        if (!obj.readOnly) {
            obj.Wja3o2vx62(4, true);
        }
        if (!obj.readOnly) {
            obj.Wja3o2vx62(6, true);
        }
        if (!obj.readOnly) {
            obj.Wja3o2vx62(3, true);
        }
        if (!obj.readOnly) {
            obj.Wja3o2vx62(12, true);
        }
        return obj;
    }

    public final void Wja3o2vx62(int i, boolean z) {
        int i2 = this.bytes;
        this.bytes = z ? (1 << (i - 1)) | i2 : (~(1 << (i - 1))) & i2;
    }

    public final void eyd3OXAZgV() {
        this.readOnly = true;
    }

    public C7968HISPj7KHQ7(int i) {
        this.readOnly = false;
        this.bytes = i;
    }
}
