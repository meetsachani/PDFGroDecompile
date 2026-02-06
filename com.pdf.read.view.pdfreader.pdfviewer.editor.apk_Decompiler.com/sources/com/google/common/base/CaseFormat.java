package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;
import oOOO0O0O.o0Ooo0oO.C5360BsUTWEAMAI;
import oOOO0O0O.o0Ooo0oO.C5361DxDJysLV5r;
import oOOO0O0O.o0Ooo0oO.C5362HISPj7KHQ7;
import oOOO0O0O.o0Ooo0oO.C5393SJowARcXwM;

public enum CaseFormat {
    LOWER_HYPHEN(new C5360BsUTWEAMAI('-'), "-") {
        public String convert(CaseFormat caseFormat, String str) {
            return caseFormat == CaseFormat.LOWER_UNDERSCORE ? str.replace('-', '_') : caseFormat == CaseFormat.UPPER_UNDERSCORE ? C5362HISPj7KHQ7.DxDJysLV5r(str.replace('-', '_')) : CaseFormat.super.convert(caseFormat, str);
        }

        public String normalizeWord(String str) {
            return C5362HISPj7KHQ7.eyd3OXAZgV(str);
        }
    },
    LOWER_UNDERSCORE(new C5360BsUTWEAMAI('_'), "_") {
        public String convert(CaseFormat caseFormat, String str) {
            return caseFormat == CaseFormat.LOWER_HYPHEN ? str.replace('_', '-') : caseFormat == CaseFormat.UPPER_UNDERSCORE ? C5362HISPj7KHQ7.DxDJysLV5r(str) : CaseFormat.super.convert(caseFormat, str);
        }

        public String normalizeWord(String str) {
            return C5362HISPj7KHQ7.eyd3OXAZgV(str);
        }
    },
    LOWER_CAMEL(new C5361DxDJysLV5r(), "") {
        public String normalizeFirstWord(String str) {
            return C5362HISPj7KHQ7.eyd3OXAZgV(str);
        }

        public String normalizeWord(String str) {
            return CaseFormat.firstCharOnlyToUpper(str);
        }
    },
    UPPER_CAMEL(new C5361DxDJysLV5r(), "") {
        public String normalizeWord(String str) {
            return CaseFormat.firstCharOnlyToUpper(str);
        }
    },
    UPPER_UNDERSCORE(new C5360BsUTWEAMAI('_'), "_") {
        public String convert(CaseFormat caseFormat, String str) {
            return caseFormat == CaseFormat.LOWER_HYPHEN ? C5362HISPj7KHQ7.eyd3OXAZgV(str.replace('_', '-')) : caseFormat == CaseFormat.LOWER_UNDERSCORE ? C5362HISPj7KHQ7.eyd3OXAZgV(str) : CaseFormat.super.convert(caseFormat, str);
        }

        public String normalizeWord(String str) {
            return C5362HISPj7KHQ7.DxDJysLV5r(str);
        }
    };
    
    private final C5393SJowARcXwM wordBoundary;
    private final String wordSeparator;

    public static final class StringConverter extends eyd3OXAZgV implements Serializable {
        private static final long serialVersionUID = 0;
        private final CaseFormat sourceFormat;
        private final CaseFormat targetFormat;

        public StringConverter(CaseFormat caseFormat, CaseFormat caseFormat2) {
            caseFormat.getClass();
            this.sourceFormat = caseFormat;
            caseFormat2.getClass();
            this.targetFormat = caseFormat2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof StringConverter)) {
                return false;
            }
            StringConverter stringConverter = (StringConverter) obj;
            return this.sourceFormat.equals(stringConverter.sourceFormat) && this.targetFormat.equals(stringConverter.targetFormat);
        }

        public int hashCode() {
            return this.sourceFormat.hashCode() ^ this.targetFormat.hashCode();
        }

        public String toString() {
            return this.sourceFormat + ".converterTo(" + this.targetFormat + ")";
        }

        public String doBackward(String str) {
            return this.targetFormat.to(this.sourceFormat, str);
        }

        public String doForward(String str) {
            return this.sourceFormat.to(this.targetFormat, str);
        }
    }

    /* access modifiers changed from: private */
    public static String firstCharOnlyToUpper(String str) {
        if (str.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char charAt = str.charAt(0);
        if (C5362HISPj7KHQ7.Wja3o2vx62(charAt)) {
            charAt = (char) (charAt ^ ' ');
        }
        sb.append(charAt);
        sb.append(C5362HISPj7KHQ7.eyd3OXAZgV(str.substring(1)));
        return sb.toString();
    }

    public String convert(CaseFormat caseFormat, String str) {
        StringBuilder sb = null;
        int i = 0;
        int i2 = -1;
        while (true) {
            i2 = this.wordBoundary.Wja3o2vx62(str, i2 + 1);
            if (i2 == -1) {
                break;
            }
            if (i == 0) {
                sb = new StringBuilder((caseFormat.wordSeparator.length() * 4) + str.length());
                sb.append(caseFormat.normalizeFirstWord(str.substring(i, i2)));
            } else {
                Objects.requireNonNull(sb);
                sb.append(caseFormat.normalizeWord(str.substring(i, i2)));
            }
            sb.append(caseFormat.wordSeparator);
            i = this.wordSeparator.length() + i2;
        }
        if (i == 0) {
            return caseFormat.normalizeFirstWord(str);
        }
        Objects.requireNonNull(sb);
        sb.append(caseFormat.normalizeWord(str.substring(i)));
        return sb.toString();
    }

    public eyd3OXAZgV converterTo(CaseFormat caseFormat) {
        return new StringConverter(this, caseFormat);
    }

    public String normalizeFirstWord(String str) {
        return normalizeWord(str);
    }

    public abstract String normalizeWord(String str);

    public final String to(CaseFormat caseFormat, String str) {
        caseFormat.getClass();
        str.getClass();
        return caseFormat == this ? str : convert(caseFormat, str);
    }

    private CaseFormat(C5393SJowARcXwM sJowARcXwM, String str) {
        this.wordBoundary = sJowARcXwM;
        this.wordSeparator = str;
    }
}
