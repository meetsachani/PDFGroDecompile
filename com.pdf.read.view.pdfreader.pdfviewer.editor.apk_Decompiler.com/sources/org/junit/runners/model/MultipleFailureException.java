package org.junit.runners.model;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.TestCouldNotBeSkippedException;
import org.junit.internal.AssumptionViolatedException;
import org.junit.internal.HISPj7KHQ7;

public class MultipleFailureException extends Exception {
    private static final long serialVersionUID = 1;
    private final List<Throwable> fErrors;

    public MultipleFailureException(List<Throwable> list) {
        if (!list.isEmpty()) {
            this.fErrors = new ArrayList(list.size());
            for (Throwable next : list) {
                if (next instanceof AssumptionViolatedException) {
                    next = new TestCouldNotBeSkippedException((AssumptionViolatedException) next);
                }
                this.fErrors.add(next);
            }
            return;
        }
        throw new IllegalArgumentException("List of Throwables must not be empty");
    }

    public static void assertEmpty(List<Throwable> list) throws Exception {
        if (!list.isEmpty()) {
            if (list.size() == 1) {
                Throwable th = list.get(0);
                int i = HISPj7KHQ7.HISPj7KHQ7;
                throw th;
            }
            throw new org.junit.internal.runners.model.MultipleFailureException(list);
        }
    }

    public List<Throwable> getFailures() {
        return Collections.unmodifiableList(this.fErrors);
    }

    public String getMessage() {
        StringBuilder sb = new StringBuilder(String.format("There were %d errors:", new Object[]{Integer.valueOf(this.fErrors.size())}));
        for (Throwable next : this.fErrors) {
            sb.append(String.format("%n  %s(%s)", new Object[]{next.getClass().getName(), next.getMessage()}));
        }
        return sb.toString();
    }

    public void printStackTrace() {
        for (Throwable printStackTrace : this.fErrors) {
            printStackTrace.printStackTrace();
        }
    }

    public void printStackTrace(PrintStream printStream) {
        for (Throwable printStackTrace : this.fErrors) {
            printStackTrace.printStackTrace(printStream);
        }
    }

    public void printStackTrace(PrintWriter printWriter) {
        for (Throwable printStackTrace : this.fErrors) {
            printStackTrace.printStackTrace(printWriter);
        }
    }
}
