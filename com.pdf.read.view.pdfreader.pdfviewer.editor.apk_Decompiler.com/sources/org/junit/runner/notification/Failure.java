package org.junit.runner.notification;

import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import oOOO0O0O.o000ooo0.OooOOO0;
import org.junit.internal.HISPj7KHQ7;
import org.junit.runner.Description;

public class Failure implements Serializable {
    private static final long serialVersionUID = 1;
    private final Description fDescription;
    private final Throwable fThrownException;

    public Failure(Description description, Throwable th) {
        this.fThrownException = th;
        this.fDescription = description;
    }

    public Description getDescription() {
        return this.fDescription;
    }

    public Throwable getException() {
        return this.fThrownException;
    }

    public String getMessage() {
        return getException().getMessage();
    }

    public String getTestHeader() {
        return this.fDescription.getDisplayName();
    }

    public String getTrace() {
        Throwable exception = getException();
        int i = HISPj7KHQ7.HISPj7KHQ7;
        StringWriter stringWriter = new StringWriter();
        exception.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public String getTrimmedTrace() {
        return HISPj7KHQ7.eyd3OXAZgV(getException());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getTestHeader());
        sb.append(": ");
        return OooOOO0.OooO0o0(this.fThrownException, sb);
    }
}
