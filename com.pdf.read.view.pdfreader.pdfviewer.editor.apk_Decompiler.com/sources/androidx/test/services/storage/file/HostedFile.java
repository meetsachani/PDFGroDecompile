package androidx.test.services.storage.file;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public abstract class HostedFile {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TAG = "HostedFile";
    private static final AtomicBoolean loggedOutputDir = new AtomicBoolean(false);

    public enum FileHost {
        TEST_FILE("androidx.test.services.storage.runfiles", false),
        EXPORT_PROPERTIES("androidx.test.services.storage.properties", true),
        OUTPUT("androidx.test.services.storage.outputfiles", true),
        INTERNAL_USE_ONLY("androidx.test.services.storage._internal_use_files", true);
        
        private final String authority;
        private final boolean writeable;

        private FileHost(String str, boolean z) {
            int i = HostedFile.HISPj7KHQ7;
            str.getClass();
            this.authority = str;
            this.writeable = z;
        }

        public String getAuthority() {
            return this.authority;
        }

        public boolean isWritable() {
            return this.writeable;
        }
    }

    public enum FileType {
        FILE("f"),
        DIRECTORY("d");
        
        private String type;

        private FileType(String str) {
            int i = HostedFile.HISPj7KHQ7;
            str.getClass();
            this.type = str;
        }

        public static FileType fromTypeCode(String str) {
            for (FileType fileType : values()) {
                if (fileType.getTypeCode().equals(str)) {
                    return fileType;
                }
            }
            throw new IllegalArgumentException(C0810OooO0o.OooO0o("unknown type: ", str));
        }

        public String getTypeCode() {
            return this.type;
        }
    }

    public enum HostedFileColumn {
        NAME("name", String.class, 3, 0),
        TYPE("type", String.class, 3, 1),
        SIZE("size", Long.class, 1, 2),
        DATA("_data", Byte[].class, 4, 3),
        DISPLAY_NAME("_display_name", String.class, 3, 4),
        SIZE_2("_size", Long.class, 2, 5);
        
        private final int androidType;
        private final String columnName;
        private final Class<?> columnType;
        private final int position;

        private HostedFileColumn(String str, Class<?> cls, int i, int i2) {
            int i3 = HostedFile.HISPj7KHQ7;
            str.getClass();
            this.columnName = str;
            cls.getClass();
            this.columnType = cls;
            this.androidType = i;
            this.position = i2;
        }

        public static String[] getColumnNames() {
            HostedFileColumn[] values = values();
            int length = values.length;
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = values[i].getColumnName();
            }
            return strArr;
        }

        public int getAndroidType() {
            return this.androidType;
        }

        public String getColumnName() {
            return this.columnName;
        }

        public Class<?> getColumnType() {
            return this.columnType;
        }

        public int getPosition() {
            return this.position;
        }
    }
}
