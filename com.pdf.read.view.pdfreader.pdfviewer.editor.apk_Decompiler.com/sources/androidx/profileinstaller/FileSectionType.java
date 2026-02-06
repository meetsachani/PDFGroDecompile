package androidx.profileinstaller;

import oOOO0O0O.o000ooo0.OooOOO0;

enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);
    
    private final long mValue;

    private FileSectionType(long j) {
        this.mValue = j;
    }

    public static FileSectionType fromValue(long j) {
        FileSectionType[] values = values();
        for (int i = 0; i < values.length; i++) {
            if (values[i].getValue() == j) {
                return values[i];
            }
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "Unsupported FileSection Type "));
    }

    public long getValue() {
        return this.mValue;
    }
}
