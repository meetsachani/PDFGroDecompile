package com.ping.comed.base;

import java.io.Serializable;
import oOOO0O0O.oO00OOO.cWbN6pumKk;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public enum CaseFormat {
    LOWER_HYPHEN(cWbN6pumKk.DxDJysLV5r('-'), "-") {
        public String convert(CaseFormat caseFormat, String str) {
            return caseFormat == CaseFormat.LOWER_UNDERSCORE ? str.replace('-', '_') : caseFormat == CaseFormat.UPPER_UNDERSCORE ? Wja3o2vx62.OoooOOO(str.replace('-', '_')) : CaseFormat.super.convert(caseFormat, str);
        }

        public String normalizeWord(String str) {
            return Wja3o2vx62.OoooOO0(str);
        }
    },
    LOWER_UNDERSCORE(cWbN6pumKk.DxDJysLV5r('_'), "_") {
        public String convert(CaseFormat caseFormat, String str) {
            return caseFormat == CaseFormat.LOWER_HYPHEN ? str.replace('_', '-') : caseFormat == CaseFormat.UPPER_UNDERSCORE ? Wja3o2vx62.OoooOOO(str) : CaseFormat.super.convert(caseFormat, str);
        }

        public String normalizeWord(String str) {
            return Wja3o2vx62.OoooOO0(str);
        }
    },
    LOWER_CAMEL(cWbN6pumKk.Wja3o2vx62('A', 'Z'), "") {
        public String normalizeWord(String str) {
            return CaseFormat.firstCharOnlyToUpper(str);
        }
    },
    UPPER_CAMEL(cWbN6pumKk.Wja3o2vx62('A', 'Z'), "") {
        public String normalizeWord(String str) {
            return CaseFormat.firstCharOnlyToUpper(str);
        }
    },
    UPPER_UNDERSCORE(cWbN6pumKk.DxDJysLV5r('_'), "_") {
        public String convert(CaseFormat caseFormat, String str) {
            return caseFormat == CaseFormat.LOWER_HYPHEN ? Wja3o2vx62.OoooOO0(str.replace('_', '-')) : caseFormat == CaseFormat.LOWER_UNDERSCORE ? Wja3o2vx62.OoooOO0(str) : CaseFormat.super.convert(caseFormat, str);
        }

        public String normalizeWord(String str) {
            return Wja3o2vx62.OoooOOO(str);
        }
    };
    
    private final cWbN6pumKk wordBoundary;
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
            if (obj instanceof StringConverter) {
                StringConverter stringConverter = (StringConverter) obj;
                return this.sourceFormat.equals(stringConverter.sourceFormat) && this.targetFormat.equals(stringConverter.targetFormat);
            }
        }

        public int hashCode() {
            return this.sourceFormat.hashCode() ^ this.targetFormat.hashCode();
        }

        public String toString() {
            return this.sourceFormat + ".converterTo(" + this.targetFormat + ")";
        }

        public String doBackward(String str) {
            if (str == null) {
                return null;
            }
            return this.targetFormat.to(this.sourceFormat, str);
        }

        public String doForward(String str) {
            if (str == null) {
                return null;
            }
            return this.sourceFormat.to(this.targetFormat, str);
        }
    }

    private CaseFormat(cWbN6pumKk cwbn6pumkk, String str) {
        this.wordBoundary = cwbn6pumkk;
        this.wordSeparator = str;
    }

    /* access modifiers changed from: private */
    public static String firstCharOnlyToUpper(String str) {
        if (str.length() == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        char charAt = str.charAt(0);
        if (charAt >= 'a' && charAt <= 'z') {
            charAt = (char) (charAt & '_');
        }
        sb.append(charAt);
        sb.append(Wja3o2vx62.OoooOO0(str.substring(1)));
        return sb.toString();
    }

    private String normalizeFirstWord(String str) {
        return this == LOWER_CAMEL ? Wja3o2vx62.OoooOO0(str) : normalizeWord(str);
    }

    public String convert(CaseFormat caseFormat, String str) {
        String str2;
        int i = 0;
        StringBuilder sb = null;
        int i2 = -1;
        while (true) {
            i2 = this.wordBoundary.eyd3OXAZgV(str, i2 + 1);
            if (i2 == -1) {
                break;
            }
            if (i == 0) {
                sb = new StringBuilder((this.wordSeparator.length() * 4) + str.length());
                str2 = caseFormat.normalizeFirstWord(str.substring(i, i2));
            } else {
                str2 = caseFormat.normalizeWord(str.substring(i, i2));
            }
            sb.append(str2);
            sb.append(caseFormat.wordSeparator);
            i = this.wordSeparator.length() + i2;
        }
        if (i == 0) {
            return caseFormat.normalizeFirstWord(str);
        }
        sb.append(caseFormat.normalizeWord(str.substring(i)));
        return sb.toString();
    }

    public eyd3OXAZgV converterTo(CaseFormat caseFormat) {
        return new StringConverter(this, caseFormat);
    }

    public abstract String normalizeWord(String str);

    public final String to(CaseFormat caseFormat, String str) {
        caseFormat.getClass();
        str.getClass();
        return caseFormat == this ? str : convert(caseFormat, str);
    }
}
