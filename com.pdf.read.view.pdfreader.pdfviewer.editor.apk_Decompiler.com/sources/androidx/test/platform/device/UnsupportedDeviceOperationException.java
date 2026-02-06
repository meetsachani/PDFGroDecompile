package androidx.test.platform.device;

public class UnsupportedDeviceOperationException extends RuntimeException {
    public UnsupportedDeviceOperationException(String str) {
        super(str);
    }

    public UnsupportedDeviceOperationException(String str, Throwable th) {
        super(str, th);
    }
}
