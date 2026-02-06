package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o000ooo0.OooOOO0;

final class zzajf {
    @Nullable
    public static zzau zza(zzen zzen) {
        String str;
        zzen zzen2 = zzen;
        int zzg = zzen.zzg() + zzen.zzc();
        int zzg2 = zzen.zzg();
        int i = (zzg2 >> 24) & 255;
        zzau zzau = null;
        if (i == 169 || i == 253) {
            int i2 = zzg2 & 16777215;
            if (i2 == 6516084) {
                int zzg3 = zzen.zzg();
                if (zzen.zzg() == 1684108385) {
                    zzen2.zzM(8);
                    String zzA = zzen2.zzA(zzg3 - 16);
                    zzau = new zzaha(C.LANGUAGE_UNDETERMINED, zzA, zzA);
                } else {
                    zzea.zzf("MetadataUtil", "Failed to parse comment attribute: ".concat(zzff.zze(zzg2)));
                }
            } else {
                if (i2 != 7233901) {
                    if (i2 != 7631467) {
                        if (i2 != 6516589) {
                            if (i2 != 7828084) {
                                if (i2 == 6578553) {
                                    zzau = zze(zzg2, "TDRC", zzen2);
                                } else if (i2 == 4280916) {
                                    zzau = zze(zzg2, "TPE1", zzen2);
                                } else if (i2 == 7630703) {
                                    zzau = zze(zzg2, "TSSE", zzen2);
                                } else if (i2 == 6384738) {
                                    zzau = zze(zzg2, "TALB", zzen2);
                                } else if (i2 == 7108978) {
                                    zzau = zze(zzg2, "USLT", zzen2);
                                } else if (i2 == 6776174) {
                                    zzau = zze(zzg2, "TCON", zzen2);
                                } else if (i2 == 6779504) {
                                    zzau = zze(zzg2, "TIT1", zzen2);
                                }
                            }
                        }
                        zzau = zze(zzg2, "TCOM", zzen2);
                    }
                }
                zzau = zze(zzg2, "TIT2", zzen2);
            }
            return zzau;
        }
        if (zzg2 == 1735291493) {
            try {
                String zza = zzahg.zza(zzb(zzen) - 1);
                if (zza != null) {
                    zzau = new zzahk("TCON", (String) null, zzfyq.zzo(zza));
                } else {
                    zzea.zzf("MetadataUtil", "Failed to parse standard genre code");
                }
            } finally {
                zzen2.zzL(zzg);
            }
        } else if (zzg2 == 1684632427) {
            zzau = zzd(1684632427, "TPOS", zzen2);
        } else if (zzg2 == 1953655662) {
            zzau = zzd(1953655662, "TRCK", zzen2);
        } else if (zzg2 == 1953329263) {
            zzau = zzc(1953329263, "TBPM", zzen2, true, false);
        } else if (zzg2 == 1668311404) {
            zzau = zzc(1668311404, "TCMP", zzen2, true, true);
        } else if (zzg2 == 1668249202) {
            int zzg4 = zzen.zzg();
            if (zzen.zzg() == 1684108385) {
                int zzg5 = zzen.zzg();
                int i3 = zzaix.zza;
                int i4 = zzg5 & 16777215;
                if (i4 == 13) {
                    str = "image/jpeg";
                } else if (i4 == 14) {
                    str = "image/png";
                    i4 = 14;
                } else {
                    str = null;
                }
                if (str == null) {
                    zzea.zzf("MetadataUtil", "Unrecognized cover art flags: " + i4);
                } else {
                    zzen2.zzM(4);
                    int i5 = zzg4 - 16;
                    byte[] bArr = new byte[i5];
                    zzen2.zzH(bArr, 0, i5);
                    zzau = new zzagw(str, (String) null, 3, bArr);
                }
            } else {
                zzea.zzf("MetadataUtil", "Failed to parse cover art attribute");
            }
        } else if (zzg2 == 1631670868) {
            zzau = zze(1631670868, "TPE2", zzen2);
        } else if (zzg2 == 1936682605) {
            zzau = zze(1936682605, "TSOT", zzen2);
        } else if (zzg2 == 1936679276) {
            zzau = zze(1936679276, "TSOA", zzen2);
        } else if (zzg2 == 1936679282) {
            zzau = zze(1936679282, "TSOP", zzen2);
        } else if (zzg2 == 1936679265) {
            zzau = zze(1936679265, "TSO2", zzen2);
        } else if (zzg2 == 1936679791) {
            zzau = zze(1936679791, "TSOC", zzen2);
        } else if (zzg2 == 1920233063) {
            zzau = zzc(1920233063, "ITUNESADVISORY", zzen2, false, false);
        } else if (zzg2 == 1885823344) {
            zzau = zzc(1885823344, "ITUNESGAPLESS", zzen2, false, true);
        } else if (zzg2 == 1936683886) {
            zzau = zze(1936683886, "TVSHOWSORT", zzen2);
        } else if (zzg2 == 1953919848) {
            zzau = zze(1953919848, "TVSHOW", zzen2);
        } else if (zzg2 == 757935405) {
            String str2 = null;
            String str3 = null;
            int i6 = -1;
            int i7 = -1;
            while (zzen.zzc() < zzg) {
                int zzc = zzen.zzc();
                int zzg6 = zzen.zzg();
                int zzg7 = zzen.zzg();
                zzen2.zzM(4);
                if (zzg7 == 1835360622) {
                    str2 = zzen2.zzA(zzg6 - 12);
                } else {
                    int i8 = zzg6 - 12;
                    if (zzg7 == 1851878757) {
                        str3 = zzen2.zzA(i8);
                    } else {
                        if (zzg7 == 1684108385) {
                            i7 = zzg6;
                        }
                        if (zzg7 == 1684108385) {
                            i6 = zzc;
                        }
                        zzen2.zzM(i8);
                    }
                }
            }
            if (!(str2 == null || str3 == null)) {
                if (i6 != -1) {
                    zzen2.zzL(i6);
                    zzen2.zzM(16);
                    zzau = new zzahh(str2, str3, zzen2.zzA(i7 - 16));
                }
            }
        }
        return zzau;
        zzea.zzb("MetadataUtil", "Skipped unknown metadata entry: " + zzff.zze(zzg2));
        return zzau;
    }

    private static int zzb(zzen zzen) {
        int zzg = zzen.zzg();
        if (zzen.zzg() == 1684108385) {
            zzen.zzM(8);
            int i = zzg - 16;
            if (i == 1) {
                return zzen.zzm();
            }
            if (i == 2) {
                return zzen.zzq();
            }
            if (i == 3) {
                return zzen.zzo();
            }
            if (i == 4 && (zzen.zzf() & 128) == 0) {
                return zzen.zzp();
            }
        }
        zzea.zzf("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    @Nullable
    private static zzahf zzc(int i, String str, zzen zzen, boolean z, boolean z2) {
        int zzb = zzb(zzen);
        if (z2) {
            zzb = Math.min(1, zzb);
        }
        if (zzb >= 0) {
            return z ? new zzahk(str, (String) null, zzfyq.zzo(Integer.toString(zzb))) : new zzaha(C.LANGUAGE_UNDETERMINED, str, Integer.toString(zzb));
        }
        zzea.zzf("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzff.zze(i)));
        return null;
    }

    @Nullable
    private static zzahk zzd(int i, String str, zzen zzen) {
        int zzg = zzen.zzg();
        if (zzen.zzg() == 1684108385 && zzg >= 22) {
            zzen.zzM(10);
            int zzq = zzen.zzq();
            if (zzq > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(zzq);
                String sb2 = sb.toString();
                int zzq2 = zzen.zzq();
                if (zzq2 > 0) {
                    sb2 = OooOOO0.OyIbF7L6XB(sb2, RemoteSettings.FORWARD_SLASH_STRING, zzq2);
                }
                return new zzahk(str, (String) null, zzfyq.zzo(sb2));
            }
        }
        zzea.zzf("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzff.zze(i)));
        return null;
    }

    @Nullable
    private static zzahk zze(int i, String str, zzen zzen) {
        int zzg = zzen.zzg();
        if (zzen.zzg() == 1684108385) {
            zzen.zzM(8);
            return new zzahk(str, (String) null, zzfyq.zzo(zzen.zzA(zzg - 16)));
        }
        zzea.zzf("MetadataUtil", "Failed to parse text attribute: ".concat(zzff.zze(i)));
        return null;
    }
}
