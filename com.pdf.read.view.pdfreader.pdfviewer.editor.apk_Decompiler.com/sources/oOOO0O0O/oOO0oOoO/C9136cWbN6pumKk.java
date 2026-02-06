package oOOO0O0O.oOO0oOOo;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oOO0oOOo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C9136cWbN6pumKk {
    private boolean isCompressed;
    private C9127BsUTWEAMAI sidh;
    private C9133R7N8DF4OVS sidhCompressed;

    public C9136cWbN6pumKk(int i, boolean z) {
        C9136cWbN6pumKk cwbn6pumkk;
        int i2 = i;
        boolean z2 = z;
        this.isCompressed = z2;
        String str = "unable to load Picnic properties: ";
        String str2 = "ph3_T2";
        String str3 = "ph3_T1";
        String str4 = "ph2_T";
        String str5 = "T_tate2_Q";
        String str6 = "T_tate2_firststep_Q";
        String str7 = "T_tate2_P";
        String str8 = "T_tate2_firststep_P";
        String str9 = "T_tate3";
        String str10 = "table_v_qnr";
        String str11 = "table_v_qr";
        String str12 = "table_r_qnr";
        String str13 = "table_r_qr";
        String str14 = "u0_entang";
        if (i2 != 434) {
            String str15 = "ph3_T";
            String str16 = "u_entang";
            String str17 = "threeinv";
            if (i2 == 503) {
                String str18 = str14;
                String str19 = str15;
                String str20 = str16;
                String str21 = str17;
                if (z) {
                    String str22 = str18;
                    String str23 = str20;
                    InputStream resourceAsStream = C9135Wja3o2vx62.class.getResourceAsStream("p503.properties");
                    Properties properties = new Properties();
                    try {
                        properties.load(resourceAsStream);
                        int[] OooO00o = C8255OooO0o0.OooO00o(properties, "ph2_path", 51);
                        C8255OooO0o0.OooO00o(properties, "ph3_path", 54);
                        C8255OooO0o0.SJowARcXwM(properties, "A_gen", 48);
                        C8255OooO0o0.SJowARcXwM(properties, "B_gen", 48);
                        C8255OooO0o0.SJowARcXwM(properties, "XQB3", 16);
                        C8255OooO0o0.SJowARcXwM(properties, "A_basis_zero", 64);
                        C8255OooO0o0.SJowARcXwM(properties, "B_basis_zero", 64);
                        C8255OooO0o0.SJowARcXwM(properties, "B_gen_3_tors", 128);
                        C8255OooO0o0.SJowARcXwM(properties, "g_R_S_im", 8);
                        C8255OooO0o0.SJowARcXwM(properties, "Montgomery_R2", 8);
                        C8255OooO0o0.SJowARcXwM(properties, "Montgomery_RB1", 8);
                        C8255OooO0o0.SJowARcXwM(properties, "Montgomery_RB2", 8);
                        C8255OooO0o0.SJowARcXwM(properties, "Montgomery_one", 8);
                        C8255OooO0o0.SJowARcXwM(properties, str21, 8);
                        C8255OooO0o0.SJowARcXwM(properties, str23, 16);
                        C8255OooO0o0.SJowARcXwM(properties, str22, 16);
                        C8255OooO0o0.OyIbF7L6XB(properties, str13, 17, 8);
                        C8255OooO0o0.OyIbF7L6XB(properties, str12, 17, 8);
                        C8255OooO0o0.OyIbF7L6XB(properties, str11, 34, 8);
                        C8255OooO0o0.OyIbF7L6XB(properties, str10, 34, 8);
                        C8255OooO0o0.cWbN6pumKk(properties, 8);
                        C8255OooO0o0.SJowARcXwM(properties, str9, 7616);
                        C8255OooO0o0.SJowARcXwM(properties, str8, 32);
                        C8255OooO0o0.SJowARcXwM(properties, str7, 5952);
                        C8255OooO0o0.SJowARcXwM(properties, str6, 32);
                        C8255OooO0o0.SJowARcXwM(properties, str5, 5952);
                        C8255OooO0o0.SJowARcXwM(properties, str4, 12800);
                        C8255OooO0o0.SJowARcXwM(properties, str19, 11024);
                        int i3 = (OooO00o[50] + 783) * 2;
                        long[] jArr = new long[i3];
                        long[] jArr2 = new long[i3];
                    } catch (IOException e) {
                        IOException iOException = e;
                        throw new IllegalStateException(C2371HISPj7KHQ7.SJowARcXwM(iOException, new StringBuilder(str)), iOException);
                    }
                }
            } else if (i2 == 610) {
                String str24 = str16;
                String str25 = str17;
                if (z2) {
                    String str26 = str24;
                    InputStream resourceAsStream2 = C9137eyd3OXAZgV.class.getResourceAsStream("p610.properties");
                    Properties properties2 = new Properties();
                    try {
                        properties2.load(resourceAsStream2);
                        int[] OooO00o2 = C8255OooO0o0.OooO00o(properties2, "ph2_path", 62);
                        C8255OooO0o0.OooO00o(properties2, "ph3_path", 65);
                        C8255OooO0o0.SJowARcXwM(properties2, "A_gen", 60);
                        C8255OooO0o0.SJowARcXwM(properties2, "B_gen", 60);
                        C8255OooO0o0.SJowARcXwM(properties2, "XQB3", 20);
                        C8255OooO0o0.SJowARcXwM(properties2, "A_basis_zero", 80);
                        C8255OooO0o0.SJowARcXwM(properties2, "B_basis_zero", 80);
                        C8255OooO0o0.SJowARcXwM(properties2, "B_gen_3_tors", 160);
                        C8255OooO0o0.SJowARcXwM(properties2, "g_R_S_im", 10);
                        C8255OooO0o0.SJowARcXwM(properties2, "Montgomery_R2", 10);
                        C8255OooO0o0.SJowARcXwM(properties2, "Montgomery_RB1", 10);
                        C8255OooO0o0.SJowARcXwM(properties2, "Montgomery_RB2", 10);
                        C8255OooO0o0.SJowARcXwM(properties2, "Montgomery_one", 10);
                        C8255OooO0o0.SJowARcXwM(properties2, str25, 10);
                        C8255OooO0o0.SJowARcXwM(properties2, str26, 20);
                        C8255OooO0o0.SJowARcXwM(properties2, str14, 20);
                        C8255OooO0o0.OyIbF7L6XB(properties2, str13, 17, 10);
                        C8255OooO0o0.OyIbF7L6XB(properties2, str12, 17, 10);
                        C8255OooO0o0.OyIbF7L6XB(properties2, str11, 34, 10);
                        C8255OooO0o0.OyIbF7L6XB(properties2, str10, 34, 10);
                        C8255OooO0o0.cWbN6pumKk(properties2, 10);
                        C8255OooO0o0.SJowARcXwM(properties2, str9, 11500);
                        C8255OooO0o0.SJowARcXwM(properties2, str8, 40);
                        C8255OooO0o0.SJowARcXwM(properties2, str7, 9090);
                        C8255OooO0o0.SJowARcXwM(properties2, str6, 40);
                        C8255OooO0o0.SJowARcXwM(properties2, str5, 9090);
                        C8255OooO0o0.SJowARcXwM(properties2, str4, 19520);
                        C8255OooO0o0.SJowARcXwM(properties2, str15, 16640);
                        int i4 = (OooO00o2[61] + 959) * 2;
                        long[] jArr3 = new long[i4];
                        long[] jArr4 = new long[i4];
                    } catch (IOException e2) {
                        IOException iOException2 = e2;
                        throw new IllegalStateException(C2371HISPj7KHQ7.SJowARcXwM(iOException2, new StringBuilder(str)), iOException2);
                    }
                }
            } else if (i2 == 751 && z2) {
                InputStream resourceAsStream3 = C9128DxDJysLV5r.class.getResourceAsStream("p751.properties");
                Properties properties3 = new Properties();
                try {
                    properties3.load(resourceAsStream3);
                    int[] OooO00o3 = C8255OooO0o0.OooO00o(properties3, "ph2_path", 94);
                    C8255OooO0o0.OooO00o(properties3, "ph3_path", 81);
                    C8255OooO0o0.SJowARcXwM(properties3, "A_gen", 72);
                    C8255OooO0o0.SJowARcXwM(properties3, "B_gen", 72);
                    C8255OooO0o0.SJowARcXwM(properties3, "XQB3", 24);
                    C8255OooO0o0.SJowARcXwM(properties3, "A_basis_zero", 96);
                    C8255OooO0o0.SJowARcXwM(properties3, "B_basis_zero", 96);
                    C8255OooO0o0.SJowARcXwM(properties3, "B_gen_3_tors", PsExtractor.AUDIO_STREAM);
                    C8255OooO0o0.SJowARcXwM(properties3, "g_R_S_im", 12);
                    C8255OooO0o0.SJowARcXwM(properties3, "Montgomery_R2", 12);
                    C8255OooO0o0.SJowARcXwM(properties3, "Montgomery_RB1", 12);
                    C8255OooO0o0.SJowARcXwM(properties3, "Montgomery_RB2", 12);
                    C8255OooO0o0.SJowARcXwM(properties3, "Montgomery_one", 12);
                    C8255OooO0o0.SJowARcXwM(properties3, str17, 12);
                    C8255OooO0o0.SJowARcXwM(properties3, str16, 24);
                    C8255OooO0o0.SJowARcXwM(properties3, str14, 24);
                    C8255OooO0o0.OyIbF7L6XB(properties3, str13, 17, 12);
                    C8255OooO0o0.OyIbF7L6XB(properties3, str12, 17, 12);
                    C8255OooO0o0.OyIbF7L6XB(properties3, str11, 34, 12);
                    C8255OooO0o0.OyIbF7L6XB(properties3, str10, 34, 12);
                    C8255OooO0o0.cWbN6pumKk(properties3, 12);
                    C8255OooO0o0.SJowARcXwM(properties3, str9, 17184);
                    C8255OooO0o0.SJowARcXwM(properties3, str8, 48);
                    C8255OooO0o0.SJowARcXwM(properties3, str7, 13320);
                    C8255OooO0o0.SJowARcXwM(properties3, str6, 48);
                    C8255OooO0o0.SJowARcXwM(properties3, str5, 13320);
                    C8255OooO0o0.SJowARcXwM(properties3, str4, 17856);
                    C8255OooO0o0.SJowARcXwM(properties3, str3, 24960);
                    C8255OooO0o0.SJowARcXwM(properties3, str2, 24960);
                    int i5 = (OooO00o3[93] + 735) * 2;
                    long[] jArr5 = new long[i5];
                    long[] jArr6 = new long[i5];
                } catch (IOException e3) {
                    IOException iOException3 = e3;
                    throw new IllegalStateException(C2371HISPj7KHQ7.SJowARcXwM(iOException3, new StringBuilder(str)), iOException3);
                }
            }
        } else {
            String str27 = "threeinv";
            String str28 = "u_entang";
            String str29 = str12;
            String str30 = str13;
            String str31 = str14;
            if (z) {
                String str32 = str29;
                String str33 = str30;
                InputStream resourceAsStream4 = C9129HISPj7KHQ7.class.getResourceAsStream("p434.properties");
                Properties properties4 = new Properties();
                try {
                    properties4.load(resourceAsStream4);
                    int[] OooO00o4 = C8255OooO0o0.OooO00o(properties4, "ph2_path", 55);
                    int[] OooO00o5 = C8255OooO0o0.OooO00o(properties4, "ph3_path", 47);
                    C8255OooO0o0.SJowARcXwM(properties4, "A_gen", 42);
                    C8255OooO0o0.SJowARcXwM(properties4, "B_gen", 42);
                    C8255OooO0o0.SJowARcXwM(properties4, "XQB3", 14);
                    C8255OooO0o0.SJowARcXwM(properties4, "A_basis_zero", 56);
                    C8255OooO0o0.SJowARcXwM(properties4, "B_basis_zero", 56);
                    C8255OooO0o0.SJowARcXwM(properties4, "B_gen_3_tors", 112);
                    C8255OooO0o0.SJowARcXwM(properties4, "g_R_S_im", 7);
                    C8255OooO0o0.SJowARcXwM(properties4, "g_phiR_phiS_re", 7);
                    C8255OooO0o0.SJowARcXwM(properties4, "g_phiR_phiS_im", 7);
                    C8255OooO0o0.SJowARcXwM(properties4, "Montgomery_RB1", 7);
                    C8255OooO0o0.SJowARcXwM(properties4, "Montgomery_RB2", 7);
                    C8255OooO0o0.SJowARcXwM(properties4, str27, 7);
                    C8255OooO0o0.SJowARcXwM(properties4, str28, 14);
                    C8255OooO0o0.SJowARcXwM(properties4, str31, 14);
                    C8255OooO0o0.OyIbF7L6XB(properties4, str33, 17, 7);
                    C8255OooO0o0.OyIbF7L6XB(properties4, str32, 17, 7);
                    C8255OooO0o0.OyIbF7L6XB(properties4, str11, 34, 7);
                    C8255OooO0o0.OyIbF7L6XB(properties4, str10, 34, 7);
                    C8255OooO0o0.cWbN6pumKk(properties4, 7);
                    C8255OooO0o0.SJowARcXwM(properties4, str9, 5740);
                    C8255OooO0o0.SJowARcXwM(properties4, str8, 28);
                    C8255OooO0o0.SJowARcXwM(properties4, str7, 4494);
                    C8255OooO0o0.SJowARcXwM(properties4, str6, 28);
                    C8255OooO0o0.SJowARcXwM(properties4, str5, 4494);
                    C8255OooO0o0.SJowARcXwM(properties4, str4, 6048);
                    C8255OooO0o0.SJowARcXwM(properties4, str3, 8372);
                    C8255OooO0o0.SJowARcXwM(properties4, str2, 8372);
                    int i6 = (OooO00o4[54] + 423) * 2;
                    long[] jArr7 = new long[i6];
                    long[] jArr8 = new long[i6];
                    long[] jArr9 = new long[((OooO00o5[46] + 584) * 2)];
                } catch (IOException e4) {
                    IOException iOException4 = e4;
                    throw new IllegalStateException(C2371HISPj7KHQ7.SJowARcXwM(iOException4, new StringBuilder(str)), iOException4);
                }
            }
        }
        if (z) {
            cwbn6pumkk = this;
            cwbn6pumkk.sidhCompressed = new C9133R7N8DF4OVS(cwbn6pumkk);
        } else {
            cwbn6pumkk = this;
        }
        cwbn6pumkk.sidh = new C9127BsUTWEAMAI(cwbn6pumkk);
    }
}
