package androidx.test.services.storage.file;

public enum PropertyFile$Column {
    NAME("name", 0),
    VALUE("value", 1);
    
    private final String columnName;
    private final int position;

    private PropertyFile$Column(String str, int i) {
        str.getClass();
        this.columnName = str;
        this.position = i;
    }

    public static String[] getNames() {
        PropertyFile$Column[] values = values();
        int length = values().length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = values[i].getName();
        }
        return strArr;
    }

    public String getName() {
        return this.columnName;
    }

    public int getPosition() {
        return this.position;
    }
}
