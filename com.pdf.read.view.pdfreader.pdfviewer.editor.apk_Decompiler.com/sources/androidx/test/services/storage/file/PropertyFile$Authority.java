package androidx.test.services.storage.file;

public enum PropertyFile$Authority {
    TEST_ARGS("androidx.test.services.storage.testargs");
    
    private final String authority;

    private PropertyFile$Authority(String str) {
        str.getClass();
        this.authority = str;
    }

    public String getAuthority() {
        return this.authority;
    }
}
