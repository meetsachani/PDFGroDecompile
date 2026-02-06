package oOOO0O0O.oOo0000O;

public abstract class o00000OO implements C9643OooooOO {
    private static final Throwable JNDI_UNAVAILABILITY_CAUSE;

    static {
        try {
            Class.forName("javax.naming.directory.InitialDirContext");
            Class.forName("com.sun.jndi.dns.DnsContextFactory");
            e = null;
        } catch (ClassNotFoundException | Error | RuntimeException e) {
            e = e;
        }
        JNDI_UNAVAILABILITY_CAUSE = e;
    }
}
