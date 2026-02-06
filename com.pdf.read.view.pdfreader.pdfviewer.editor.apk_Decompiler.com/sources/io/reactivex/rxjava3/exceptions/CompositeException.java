package io.reactivex.rxjava3.exceptions;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import oOOO0O0O.oO0o000o.C8085HISPj7KHQ7;
import oOOO0O0O.oO0o000o.C8086Wja3o2vx62;
import oOOO0O0O.oO0o000o.C8087eyd3OXAZgV;

public final class CompositeException extends RuntimeException {
    private static final long serialVersionUID = 3026362227162912146L;
    private Throwable cause;
    private final List<Throwable> exceptions;
    private final String message;

    public static final class ExceptionOverview extends RuntimeException {
        private static final long serialVersionUID = 3875212506787802066L;

        public ExceptionOverview(String str) {
            super(str);
        }

        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public CompositeException(Throwable... thArr) {
        this((Iterable<? extends Throwable>) thArr == null ? Collections.singletonList(new NullPointerException("exceptions was null")) : Arrays.asList(thArr));
    }

    private void appendStackTrace(C8085HISPj7KHQ7 hISPj7KHQ7, Throwable th, String str) {
        hISPj7KHQ7.HISPj7KHQ7(str).HISPj7KHQ7(th).HISPj7KHQ7(10);
        for (StackTraceElement HISPj7KHQ7 : th.getStackTrace()) {
            hISPj7KHQ7.HISPj7KHQ7("\t\tat ").HISPj7KHQ7(HISPj7KHQ7).HISPj7KHQ7(10);
        }
        if (th.getCause() != null) {
            hISPj7KHQ7.HISPj7KHQ7("\tCaused by: ");
            appendStackTrace(hISPj7KHQ7, th.getCause(), "");
        }
    }

    public synchronized Throwable getCause() {
        int i;
        try {
            if (this.cause == null) {
                String property = System.getProperty("line.separator");
                if (this.exceptions.size() > 1) {
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    StringBuilder sb = new StringBuilder();
                    sb.append("Multiple exceptions (");
                    sb.append(this.exceptions.size());
                    sb.append(")");
                    sb.append(property);
                    for (Throwable next : this.exceptions) {
                        int i2 = 0;
                        while (true) {
                            if (next == null) {
                                break;
                            }
                            for (int i3 = 0; i3 < i2; i3++) {
                                sb.append("  ");
                            }
                            sb.append("|-- ");
                            sb.append(next.getClass().getCanonicalName());
                            sb.append(": ");
                            String message2 = next.getMessage();
                            if (message2 == null || !message2.contains(property)) {
                                sb.append(message2);
                                sb.append(property);
                            } else {
                                sb.append(property);
                                for (String str : message2.split(property)) {
                                    for (int i4 = 0; i4 < i2 + 2; i4++) {
                                        sb.append("  ");
                                    }
                                    sb.append(str);
                                    sb.append(property);
                                }
                            }
                            int i5 = 0;
                            while (true) {
                                i = i2 + 2;
                                if (i5 >= i) {
                                    break;
                                }
                                sb.append("  ");
                                i5++;
                            }
                            StackTraceElement[] stackTrace = next.getStackTrace();
                            if (stackTrace.length > 0) {
                                sb.append("at ");
                                sb.append(stackTrace[0]);
                                sb.append(property);
                            }
                            if (!identityHashMap.containsKey(next)) {
                                identityHashMap.put(next, Boolean.TRUE);
                                next = next.getCause();
                                i2++;
                            } else {
                                Throwable cause2 = next.getCause();
                                if (cause2 != null) {
                                    for (int i6 = 0; i6 < i; i6++) {
                                        sb.append("  ");
                                    }
                                    sb.append("|-- ");
                                    sb.append("(cause not expanded again) ");
                                    sb.append(cause2.getClass().getCanonicalName());
                                    sb.append(": ");
                                    sb.append(cause2.getMessage());
                                    sb.append(property);
                                }
                            }
                        }
                    }
                    this.cause = new ExceptionOverview(sb.toString().trim());
                } else {
                    this.cause = this.exceptions.get(0);
                }
            }
        } finally {
        }
        return this.cause;
    }

    public List<Throwable> getExceptions() {
        return this.exceptions;
    }

    public String getMessage() {
        return this.message;
    }

    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public int size() {
        return this.exceptions.size();
    }

    public void printStackTrace(PrintStream printStream) {
        printStackTrace((C8085HISPj7KHQ7) new C8086Wja3o2vx62(printStream));
    }

    public void printStackTrace(PrintWriter printWriter) {
        printStackTrace((C8085HISPj7KHQ7) new C8087eyd3OXAZgV(printWriter));
    }

    public CompositeException(Iterable<? extends Throwable> iterable) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (iterable != null) {
            for (Throwable th : iterable) {
                if (th instanceof CompositeException) {
                    linkedHashSet.addAll(((CompositeException) th).getExceptions());
                } else if (th != null) {
                    linkedHashSet.add(th);
                } else {
                    linkedHashSet.add(new NullPointerException("Throwable was null!"));
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException("errors was null"));
        }
        if (!linkedHashSet.isEmpty()) {
            List<Throwable> unmodifiableList = Collections.unmodifiableList(new ArrayList(linkedHashSet));
            this.exceptions = unmodifiableList;
            this.message = unmodifiableList.size() + " exceptions occurred. ";
            return;
        }
        throw new IllegalArgumentException("errors is empty");
    }

    private void printStackTrace(C8085HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.HISPj7KHQ7(this).HISPj7KHQ7("\n");
        for (StackTraceElement HISPj7KHQ7 : getStackTrace()) {
            hISPj7KHQ7.HISPj7KHQ7("\tat ").HISPj7KHQ7(HISPj7KHQ7).HISPj7KHQ7("\n");
        }
        int i = 1;
        for (Throwable appendStackTrace : this.exceptions) {
            hISPj7KHQ7.HISPj7KHQ7("  ComposedException ").HISPj7KHQ7(Integer.valueOf(i)).HISPj7KHQ7(" :\n");
            appendStackTrace(hISPj7KHQ7, appendStackTrace, "\t");
            i++;
        }
        hISPj7KHQ7.HISPj7KHQ7("\n");
    }
}
