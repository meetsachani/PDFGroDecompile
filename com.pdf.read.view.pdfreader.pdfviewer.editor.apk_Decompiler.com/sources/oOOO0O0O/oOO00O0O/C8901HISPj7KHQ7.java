package oOOO0O0O.oOO00O0o;

import java.math.BigInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8809BsUTWEAMAI;
import oOOO0O0O.oO0oooOo.C8811HISPj7KHQ7;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8813OooO00o;
import oOOO0O0O.oO0oooOo.C8814OooO0O0;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8818OooO0o0;
import oOOO0O0O.oO0oooOo.C8819OooO0oO;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8824OooOOO;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8829OooOOo0;
import oOOO0O0O.oO0oooOo.C8832OooOo0;
import oOOO0O0O.oO0oooOo.C8833OooOo00;
import oOOO0O0O.oO0oooOo.C8840OooOoo0;
import oOOO0O0O.oO0oooOo.C8841OooOooO;
import oOOO0O0O.oO0oooOo.C8845Oooo000;
import oOOO0O0O.oO0oooOo.C8847Oooo00o;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;
import oOOO0O0O.oO0oooOo.C8851Oooo0o0;
import oOOO0O0O.oO0oooOo.C8852Oooo0oO;
import oOOO0O0O.oO0oooOo.C8857OoooO0O;
import oOOO0O0O.oO0oooOo.C8858OoooOO0;
import oOOO0O0O.oO0oooOo.C8861OoooOo0;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8863OoooOoo;
import oOOO0O0O.oO0oooOo.C8864Ooooo00;
import oOOO0O0O.oO0oooOo.C8865Ooooo0o;
import oOOO0O0O.oO0oooOo.C8866OooooO0;
import oOOO0O0O.oO0oooOo.C8868OooooOo;
import oOOO0O0O.oO0oooOo.C8870Oooooo0;
import oOOO0O0O.oO0oooOo.C8871OoooooO;
import oOOO0O0O.oO0oooOo.C8873OyIbF7L6XB;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOOO00oO.OooO00o;

/* renamed from: oOOO0O0O.oOO00O0o.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8901HISPj7KHQ7 {
    private static final int SAMPLE_SIZE = 32;
    private static final String TAB = "    ";

    public static void HISPj7KHQ7(String str, C8825OooOOO0 oooOOO0, StringBuffer stringBuffer) {
        StringBuilder OooOO0O;
        C8825OooOOO0 oooOOO02;
        StringBuilder OooOO0o;
        String HISPj7KHQ7;
        StringBuilder OooOO0o2;
        BigInteger OooOO0o3;
        StringBuilder OooOO0o4;
        String OooOO0o5;
        int length;
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        if (oooOOO0 instanceof C8818OooO0o0) {
            stringBuffer.append(str);
            stringBuffer.append("NULL");
            stringBuffer.append(Wja3o2vx62);
            return;
        }
        int i = 0;
        if (oooOOO0 instanceof C8827OooOOOo) {
            stringBuffer.append(str);
            stringBuffer.append(oooOOO0 instanceof C8841OooOooO ? "BER Sequence" : oooOOO0 instanceof C8862OoooOoO ? "DER Sequence" : "Sequence");
            stringBuffer.append(Wja3o2vx62);
            C8827OooOOOo oooOOOo = (C8827OooOOOo) oooOOO0;
            String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(str, TAB);
            int size = oooOOOo.size();
            while (i < size) {
                HISPj7KHQ7(OyIbF7L6XB, oooOOOo.OooOOOO(i).BsUTWEAMAI(), stringBuffer);
                i++;
            }
        } else if (oooOOO0 instanceof C8829OooOOo0) {
            stringBuffer.append(str);
            stringBuffer.append(oooOOO0 instanceof C8845Oooo000 ? "BER Set" : oooOOO0 instanceof C8863OoooOoo ? "DER Set" : "Set");
            stringBuffer.append(Wja3o2vx62);
            C8829OooOOo0 oooOOo0 = (C8829OooOOo0) oooOOO0;
            String OyIbF7L6XB2 = C2371HISPj7KHQ7.OyIbF7L6XB(str, TAB);
            int length2 = oooOOo0.o0000OO0.length;
            while (i < length2) {
                HISPj7KHQ7(OyIbF7L6XB2, oooOOo0.o0000OO0[i].BsUTWEAMAI(), stringBuffer);
                i++;
            }
        } else {
            if (oooOOO0 instanceof C8811HISPj7KHQ7) {
                oooOOO02 = ((C8811HISPj7KHQ7) oooOOO0).o0000Oo0;
            } else if (oooOOO0 instanceof C8833OooOo00) {
                stringBuffer.append(str);
                stringBuffer.append(oooOOO0 instanceof C8847Oooo00o ? "BER Tagged " : oooOOO0 instanceof C8865Ooooo0o ? "DER Tagged " : "Tagged ");
                C8833OooOo00 oooOo00 = (C8833OooOo00) oooOOO0;
                stringBuffer.append(C3607eyd3OXAZgV.OooOo(oooOo00.o0000OO, oooOo00.o0000OOO));
                if (!oooOo00.OooOOOo()) {
                    stringBuffer.append(" IMPLICIT ");
                }
                stringBuffer.append(Wja3o2vx62);
                str = str + TAB;
                C8877cWbN6pumKk cwbn6pumkk = oooOo00.o0000OOo;
                oooOOO02 = (cwbn6pumkk instanceof C8817OooO0o ? (C8817OooO0o) cwbn6pumkk : cwbn6pumkk.BsUTWEAMAI()).BsUTWEAMAI();
            } else {
                if (oooOOO0 instanceof C8821OooOO0) {
                    C8821OooOO0 oooOO0 = (C8821OooOO0) oooOOO0;
                    if (oooOOO0 instanceof C8840OooOoo0) {
                        OooOO0o4 = C2371HISPj7KHQ7.OooOO0o(str, "BER Constructed Octet String[");
                        length = oooOO0.o0000OO0.length;
                    } else {
                        OooOO0o4 = C2371HISPj7KHQ7.OooOO0o(str, "DER Octet String[");
                        length = oooOO0.o0000OO0.length;
                    }
                    OooOO0o4.append(length);
                } else {
                    if (oooOOO0 instanceof C8812OooO) {
                        OooOO0O = C2371HISPj7KHQ7.OooOO0o(str, "ObjectIdentifier(");
                        OooOO0o5 = ((C8812OooO) oooOOO0).OooOOO();
                    } else if (oooOOO0 instanceof C8824OooOOO) {
                        OooOO0O = C2371HISPj7KHQ7.OooOO0o(str, "RelativeOID(");
                        OooOO0o5 = ((C8824OooOOO) oooOOO0).OooOO0o();
                    } else {
                        if (oooOOO0 instanceof C8809BsUTWEAMAI) {
                            OooOO0O = C2371HISPj7KHQ7.OooOO0o(str, "Boolean(");
                            OooOO0O.append(((C8809BsUTWEAMAI) oooOOO0).OooOOO0());
                        } else {
                            if (oooOOO0 instanceof C8816OooO0Oo) {
                                OooOO0o2 = C2371HISPj7KHQ7.OooOO0o(str, "Integer(");
                                OooOO0o3 = ((C8816OooO0Oo) oooOOO0).OooOOO0();
                            } else if (oooOOO0 instanceof C8878eyd3OXAZgV) {
                                C8878eyd3OXAZgV eyd3oxazgv = (C8878eyd3OXAZgV) oooOOO0;
                                byte[] OooOO0o6 = eyd3oxazgv.OooOO0o();
                                int Wja3o2vx622 = eyd3oxazgv.Wja3o2vx62();
                                OooOO0o4 = C2371HISPj7KHQ7.OooOO0o(str, eyd3oxazgv instanceof C8850Oooo0o ? "DER Bit String[" : eyd3oxazgv instanceof C8871OoooooO ? "DL Bit String[" : "BER Bit String[");
                                OooOO0o4.append(OooOO0o6.length);
                                OooOO0o4.append(", ");
                                OooOO0o4.append(Wja3o2vx622);
                            } else {
                                if (oooOOO0 instanceof C8857OoooO0O) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "IA5String(");
                                    HISPj7KHQ7 = OooO00o.HISPj7KHQ7(((C8857OoooO0O) oooOOO0).o0000OO0);
                                } else if (oooOOO0 instanceof C8866OooooO0) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "UTF8String(");
                                    HISPj7KHQ7 = ((C8866OooooO0) oooOOO0).R7N8DF4OVS();
                                } else if (oooOOO0 instanceof C8858OoooOO0) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "NumericString(");
                                    HISPj7KHQ7 = OooO00o.HISPj7KHQ7(((C8858OoooOO0) oooOOO0).o0000OO0);
                                } else if (oooOOO0 instanceof C8861OoooOo0) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "PrintableString(");
                                    HISPj7KHQ7 = OooO00o.HISPj7KHQ7(((C8861OoooOo0) oooOOO0).o0000OO0);
                                } else if (oooOOO0 instanceof C8870Oooooo0) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "VisibleString(");
                                    HISPj7KHQ7 = OooO00o.HISPj7KHQ7(((C8870Oooooo0) oooOOO0).o0000OO0);
                                } else if (oooOOO0 instanceof C8851Oooo0o0) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "BMPString(");
                                    HISPj7KHQ7 = ((C8851Oooo0o0) oooOOO0).R7N8DF4OVS();
                                } else if (oooOOO0 instanceof C8864Ooooo00) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "T61String(");
                                    HISPj7KHQ7 = OooO00o.HISPj7KHQ7(((C8864Ooooo00) oooOOO0).o0000OO0);
                                } else if (oooOOO0 instanceof C8814OooO0O0) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "GraphicString(");
                                    HISPj7KHQ7 = OooO00o.HISPj7KHQ7(((C8814OooO0O0) oooOOO0).o0000OO0);
                                } else if (oooOOO0 instanceof C8868OooooOo) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "VideotexString(");
                                    HISPj7KHQ7 = OooO00o.HISPj7KHQ7(((C8868OooooOo) oooOOO0).o0000OO0);
                                } else if (oooOOO0 instanceof C8832OooOo0) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "UTCTime(");
                                    HISPj7KHQ7 = ((C8832OooOo0) oooOOO0).OooOO0O();
                                } else if (oooOOO0 instanceof C8813OooO00o) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "GeneralizedTime(");
                                    HISPj7KHQ7 = ((C8813OooO00o) oooOOO0).OooOOOO();
                                } else if (oooOOO0 instanceof C8873OyIbF7L6XB) {
                                    OooOO0o2 = C2371HISPj7KHQ7.OooOO0o(str, "DER Enumerated(");
                                    OooOO0o3 = ((C8873OyIbF7L6XB) oooOOO0).OooOO0o();
                                } else if (oooOOO0 instanceof C8819OooO0oO) {
                                    OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "ObjectDescriptor(");
                                    HISPj7KHQ7 = OooO00o.HISPj7KHQ7(((C8819OooO0oO) oooOOO0).OooOO0O().o0000OO0);
                                } else if (oooOOO0 instanceof C8852Oooo0oO) {
                                    C8852Oooo0oO oooo0oO = (C8852Oooo0oO) oooOOO0;
                                    stringBuffer.append(str + "External " + Wja3o2vx62);
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(str);
                                    sb.append(TAB);
                                    str = sb.toString();
                                    if (oooo0oO.o0000OO0 != null) {
                                        StringBuilder OooOO0o7 = C2371HISPj7KHQ7.OooOO0o(str, "Direct Reference: ");
                                        OooOO0o7.append(oooo0oO.o0000OO0.OooOOO());
                                        OooOO0o7.append(Wja3o2vx62);
                                        stringBuffer.append(OooOO0o7.toString());
                                    }
                                    C8816OooO0Oo oooO0Oo = oooo0oO.o0000OO;
                                    if (oooO0Oo != null) {
                                        StringBuilder OooOO0o8 = C2371HISPj7KHQ7.OooOO0o(str, "Indirect Reference: ");
                                        OooOO0o8.append(oooO0Oo.toString());
                                        OooOO0o8.append(Wja3o2vx62);
                                        stringBuffer.append(OooOO0o8.toString());
                                    }
                                    C8825OooOOO0 oooOOO03 = oooo0oO.o0000OOO;
                                    if (oooOOO03 != null) {
                                        HISPj7KHQ7(str, oooOOO03, stringBuffer);
                                    }
                                    StringBuilder OooOO0o9 = C2371HISPj7KHQ7.OooOO0o(str, "Encoding: ");
                                    OooOO0o9.append(oooo0oO.o0000OOo);
                                    OooOO0o9.append(Wja3o2vx62);
                                    stringBuffer.append(OooOO0o9.toString());
                                    oooOOO02 = oooo0oO.o0000Oo0;
                                } else {
                                    OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
                                    OooOO0O.append(oooOOO0.toString());
                                    OooOO0O.append(Wja3o2vx62);
                                    stringBuffer.append(OooOO0O.toString());
                                    return;
                                }
                                OooOO0O.append(HISPj7KHQ7);
                                OooOO0O.append(") ");
                                OooOO0O.append(Wja3o2vx62);
                                stringBuffer.append(OooOO0O.toString());
                                return;
                            }
                            OooOO0O.append(OooOO0o3);
                        }
                        OooOO0O.append(")");
                        OooOO0O.append(Wja3o2vx62);
                        stringBuffer.append(OooOO0O.toString());
                        return;
                    }
                    OooOO0O.append(OooOO0o5);
                    OooOO0O.append(")");
                    OooOO0O.append(Wja3o2vx62);
                    stringBuffer.append(OooOO0O.toString());
                    return;
                }
                OooOO0o4.append("] ");
                stringBuffer.append(OooOO0o4.toString());
                stringBuffer.append(Wja3o2vx62);
                return;
            }
            HISPj7KHQ7(str, oooOOO02, stringBuffer);
        }
    }

    public static String Wja3o2vx62(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8825OooOOO0)) {
            if (oooOOO0 instanceof C8877cWbN6pumKk) {
                oooOOO0 = oooOOO0.BsUTWEAMAI();
            } else {
                return "unknown object type " + oooOOO0.toString();
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        HISPj7KHQ7("", oooOOO0, stringBuffer);
        return stringBuffer.toString();
    }
}
