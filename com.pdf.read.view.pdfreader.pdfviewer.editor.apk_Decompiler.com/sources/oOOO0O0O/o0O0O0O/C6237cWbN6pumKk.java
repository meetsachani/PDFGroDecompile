package oOOO0O0O.o0o0O0O;

import oOOO0O0O.o0OOoOo0.C4456OooO0O0;

/* renamed from: oOOO0O0O.o0o0O0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6237cWbN6pumKk extends C4456OooO0O0 {
    public final /* synthetic */ int o0000OO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6237cWbN6pumKk(int i) {
        super(20);
        this.o0000OO = i;
    }

    public void OooO(C6238eyd3OXAZgV eyd3oxazgv, StringBuilder sb) {
        switch (this.o0000OO) {
            case 1:
                eyd3oxazgv.OooO0o0();
                int HISPj7KHQ7 = eyd3oxazgv.cWbN6pumKk().HISPj7KHQ7() - eyd3oxazgv.HISPj7KHQ7();
                eyd3oxazgv.HISPj7KHQ7 -= sb.length();
                if (eyd3oxazgv.R7N8DF4OVS() > 1 || HISPj7KHQ7 > 1 || eyd3oxazgv.R7N8DF4OVS() != HISPj7KHQ7) {
                    eyd3oxazgv.OooO0oO(254);
                }
                if (eyd3oxazgv.BsUTWEAMAI() < 0) {
                    eyd3oxazgv.OooO0Oo(0);
                    return;
                }
                return;
            default:
                super.OooO(eyd3oxazgv, sb);
                return;
        }
    }

    public final int OooO0o(char c, StringBuilder sb) {
        switch (this.o0000OO) {
            case 0:
                if (c == ' ') {
                    sb.append(3);
                    return 1;
                } else if (c >= '0' && c <= '9') {
                    sb.append((char) (c - ','));
                    return 1;
                } else if (c < 'a' || c > 'z') {
                    if (c < ' ') {
                        sb.append(0);
                        sb.append(c);
                    } else if (c >= '!' && c <= '/') {
                        sb.append(1);
                        sb.append((char) (c - '!'));
                    } else if (c >= ':' && c <= '@') {
                        sb.append(1);
                        sb.append((char) (c - '+'));
                    } else if (c >= '[' && c <= '_') {
                        sb.append(1);
                        sb.append((char) (c - 'E'));
                    } else if (c == '`') {
                        sb.append(2);
                        sb.append((char) (c - '`'));
                    } else if (c >= 'A' && c <= 'Z') {
                        sb.append(2);
                        sb.append((char) (c - '@'));
                    } else if (c < '{' || c > 127) {
                        sb.append("\u0001\u001e");
                        return OooO0o((char) (c - 128), sb) + 2;
                    } else {
                        sb.append(2);
                        sb.append((char) (c - '`'));
                    }
                    return 2;
                } else {
                    sb.append((char) (c - 'S'));
                    return 1;
                }
            default:
                if (c == 13) {
                    sb.append(0);
                } else if (c == ' ') {
                    sb.append(3);
                } else if (c == '*') {
                    sb.append(1);
                } else if (c == '>') {
                    sb.append(2);
                } else if (c >= '0' && c <= '9') {
                    sb.append((char) (c - ','));
                } else if (c < 'A' || c > 'Z') {
                    C6232BsUTWEAMAI.Wja3o2vx62(c);
                    throw null;
                } else {
                    sb.append((char) (c - '3'));
                }
                return 1;
        }
    }

    public void OooO0o0(C6238eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OO) {
            case 1:
                StringBuilder sb = new StringBuilder();
                while (true) {
                    if (eyd3oxazgv.SJowARcXwM()) {
                        char eyd3OXAZgV = eyd3oxazgv.eyd3OXAZgV();
                        eyd3oxazgv.HISPj7KHQ7++;
                        OooO0o(eyd3OXAZgV, sb);
                        if (sb.length() % 3 == 0) {
                            C4456OooO0O0.OooOooO(eyd3oxazgv, sb);
                            if (C6232BsUTWEAMAI.R7N8DF4OVS(eyd3oxazgv.HISPj7KHQ7, 3, eyd3oxazgv.DxDJysLV5r()) != 3) {
                                eyd3oxazgv.OooO0Oo(0);
                            }
                        }
                    }
                }
                OooO(eyd3oxazgv, sb);
                return;
            default:
                super.OooO0o0(eyd3oxazgv);
                return;
        }
    }

    public final int OooO0oo() {
        switch (this.o0000OO) {
            case 0:
                return 2;
            default:
                return 3;
        }
    }
}
