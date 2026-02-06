package com.mbridge.msdk.mbsignalcommon.mapping;

public class a extends Throwable {
    private Class<?> a;

    /* renamed from: b  reason: collision with root package name */
    private String f5745b;

    public a(String str) {
        super(str);
    }

    public void a(Class<?> cls) {
        this.a = cls;
    }

    public String toString() {
        if (getCause() == null) {
            return super.toString();
        }
        return getClass().getName() + ": " + getCause();
    }

    public a(Exception exc) {
        super(exc);
    }

    public void a(String str) {
        this.f5745b = str;
    }
}
