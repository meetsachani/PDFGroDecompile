package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class zzamw implements zzaom {
    private final List zza;

    public zzamw(int i, List list) {
        this.zza = list;
    }

    private final zzaod zzc(zzaol zzaol) {
        return new zzaod(zze(zzaol), "video/mp2t");
    }

    private final zzaor zzd(zzaol zzaol) {
        return new zzaor(zze(zzaol), "video/mp2t");
    }

    private final List zze(zzaol zzaol) {
        ArrayList arrayList;
        String str;
        int i;
        List list;
        zzen zzen = new zzen(zzaol.zze);
        List list2 = this.zza;
        while (zzen.zza() > 0) {
            int zzm = zzen.zzm();
            int zzc = zzen.zzc() + zzen.zzm();
            if (zzm == 134) {
                ArrayList arrayList2 = new ArrayList();
                int zzm2 = zzen.zzm() & 31;
                for (int i2 = 0; i2 < zzm2; i2++) {
                    String zzB = zzen.zzB(3, StandardCharsets.UTF_8);
                    int zzm3 = zzen.zzm();
                    boolean z = (zzm3 & 128) != 0;
                    if (z) {
                        i = zzm3 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i = 1;
                    }
                    byte zzm4 = (byte) zzen.zzm();
                    zzen.zzM(1);
                    if (z) {
                        byte b2 = zzm4 & 64;
                        int i3 = zzdk.zza;
                        list = Collections.singletonList(b2 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        list = null;
                    }
                    zzx zzx = new zzx();
                    zzx.zzah(str);
                    zzx.zzW(zzB);
                    zzx.zzB(i);
                    zzx.zzT(list);
                    arrayList2.add(zzx.zzan());
                }
                arrayList = arrayList2;
            } else {
                arrayList = list2;
            }
            zzen.zzL(zzc);
            list2 = arrayList;
        }
        return list2;
    }

    public final SparseArray zza() {
        return new SparseArray();
    }

    @Nullable
    public final zzaoo zzb(int i, zzaol zzaol) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new zzant(new zzanl(zzaol.zzb, zzaol.zza(), "video/mp2t"));
            }
            if (i == 21) {
                return new zzant(new zzanj("video/mp2t"));
            }
            if (i == 27) {
                return new zzant(new zzang(zzc(zzaol), false, false, "video/mp2t"));
            }
            if (i == 36) {
                return new zzant(new zzani(zzc(zzaol), "video/mp2t"));
            }
            if (i == 45) {
                return new zzant(new zzanm("video/mp2t"));
            }
            if (i == 89) {
                return new zzant(new zzamy(zzaol.zzd, "video/mp2t"));
            }
            if (i == 172) {
                return new zzant(new zzamt(zzaol.zzb, zzaol.zza(), "video/mp2t"));
            }
            if (i == 257) {
                return new zzaob(new zzans("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i != 128) {
                if (i != 129) {
                    if (i != 138) {
                        if (i == 139) {
                            return new zzant(new zzamx(zzaol.zzb, zzaol.zza(), 5408, "video/mp2t"));
                        }
                        switch (i) {
                            case 15:
                                return new zzant(new zzamv(false, zzaol.zzb, zzaol.zza(), "video/mp2t"));
                            case 16:
                                return new zzant(new zzane(zzd(zzaol), "video/mp2t"));
                            case 17:
                                return new zzant(new zzank(zzaol.zzb, zzaol.zza(), "video/mp2t"));
                            default:
                                switch (i) {
                                    case 134:
                                        return new zzaob(new zzans(MimeTypes.APPLICATION_SCTE35, "video/mp2t"));
                                    case 135:
                                        break;
                                    case PRIVACY_URL_ERROR_VALUE:
                                        break;
                                    default:
                                        return null;
                                }
                        }
                    }
                    return new zzant(new zzamx(zzaol.zzb, zzaol.zza(), 4096, "video/mp2t"));
                }
                return new zzant(new zzamr(zzaol.zzb, zzaol.zza(), "video/mp2t"));
            }
        }
        return new zzant(new zzanb(zzd(zzaol), "video/mp2t"));
    }

    public zzamw() {
        this(0);
    }

    public zzamw(int i) {
        this.zza = zzfyq.zzn();
    }
}
