package oOOO0O0O.o00o0oO;

import androidx.room.BsUTWEAMAI;
import androidx.work.BackoffPolicy;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.impl.model.Dependency;
import androidx.work.impl.model.Preference;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.WorkName;
import androidx.work.impl.model.WorkProgress;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkTag;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.o00OoOO0.C2494cWbN6pumKk;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o00o0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2907Wja3o2vx62 extends C2494cWbN6pumKk {
    public final /* synthetic */ int HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2907Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI, int i) {
        super(bsUTWEAMAI);
        this.HISPj7KHQ7 = i;
    }

    public final void BsUTWEAMAI(C2624OooO00o oooO00o, Object obj) {
        int i;
        switch (this.HISPj7KHQ7) {
            case 0:
                Dependency dependency = (Dependency) obj;
                if (dependency.Wja3o2vx62() == null) {
                    oooO00o.o0OO00O(1);
                } else {
                    oooO00o.OoooOo0(1, dependency.Wja3o2vx62());
                }
                if (dependency.HISPj7KHQ7() == null) {
                    oooO00o.o0OO00O(2);
                    return;
                } else {
                    oooO00o.OoooOo0(2, dependency.HISPj7KHQ7());
                    return;
                }
            case 1:
                Preference preference = (Preference) obj;
                if (preference.HISPj7KHQ7() == null) {
                    oooO00o.o0OO00O(1);
                } else {
                    oooO00o.OoooOo0(1, preference.HISPj7KHQ7());
                }
                if (preference.Wja3o2vx62() == null) {
                    oooO00o.o0OO00O(2);
                    return;
                } else {
                    oooO00o.ooOO(2, preference.Wja3o2vx62().longValue());
                    return;
                }
            case 2:
                SystemIdInfo systemIdInfo = (SystemIdInfo) obj;
                String str = systemIdInfo.HISPj7KHQ7;
                if (str == null) {
                    oooO00o.o0OO00O(1);
                } else {
                    oooO00o.OoooOo0(1, str);
                }
                oooO00o.ooOO(2, (long) systemIdInfo.HISPj7KHQ7());
                oooO00o.ooOO(3, (long) systemIdInfo.Wja3o2vx62);
                return;
            case 3:
                WorkName workName = (WorkName) obj;
                if (workName.HISPj7KHQ7() == null) {
                    oooO00o.o0OO00O(1);
                } else {
                    oooO00o.OoooOo0(1, workName.HISPj7KHQ7());
                }
                if (workName.Wja3o2vx62() == null) {
                    oooO00o.o0OO00O(2);
                    return;
                } else {
                    oooO00o.OoooOo0(2, workName.Wja3o2vx62());
                    return;
                }
            case 4:
                WorkProgress workProgress = (WorkProgress) obj;
                if (workProgress.Wja3o2vx62() == null) {
                    oooO00o.o0OO00O(1);
                } else {
                    oooO00o.OoooOo0(1, workProgress.Wja3o2vx62());
                }
                byte[] eyd3OXAZgV = C2847cWbN6pumKk.eyd3OXAZgV(workProgress.HISPj7KHQ7());
                if (eyd3OXAZgV == null) {
                    oooO00o.o0OO00O(2);
                    return;
                } else {
                    oooO00o.o00o0O(2, eyd3OXAZgV);
                    return;
                }
            case 5:
                WorkSpec workSpec = (WorkSpec) obj;
                String str2 = workSpec.HISPj7KHQ7;
                int i2 = 1;
                if (str2 == null) {
                    oooO00o.o0OO00O(1);
                } else {
                    oooO00o.OoooOo0(1, str2);
                }
                oooO00o.ooOO(2, (long) C8259OooOO0O.oo000o(workSpec.Wja3o2vx62));
                String str3 = workSpec.eyd3OXAZgV;
                if (str3 == null) {
                    oooO00o.o0OO00O(3);
                } else {
                    oooO00o.OoooOo0(3, str3);
                }
                String str4 = workSpec.DxDJysLV5r;
                if (str4 == null) {
                    oooO00o.o0OO00O(4);
                } else {
                    oooO00o.OoooOo0(4, str4);
                }
                byte[] eyd3OXAZgV2 = C2847cWbN6pumKk.eyd3OXAZgV(workSpec.BsUTWEAMAI);
                if (eyd3OXAZgV2 == null) {
                    oooO00o.o0OO00O(5);
                } else {
                    oooO00o.o00o0O(5, eyd3OXAZgV2);
                }
                byte[] eyd3OXAZgV3 = C2847cWbN6pumKk.eyd3OXAZgV(workSpec.R7N8DF4OVS);
                if (eyd3OXAZgV3 == null) {
                    oooO00o.o0OO00O(6);
                } else {
                    oooO00o.o00o0O(6, eyd3OXAZgV3);
                }
                oooO00o.ooOO(7, workSpec.cWbN6pumKk);
                oooO00o.ooOO(8, workSpec.SJowARcXwM);
                oooO00o.ooOO(9, workSpec.OyIbF7L6XB);
                oooO00o.ooOO(10, (long) workSpec.OooO0O0);
                BackoffPolicy backoffPolicy = workSpec.OooO0OO;
                C8255OooO0o0.OooOOO0(backoffPolicy, "backoffPolicy");
                int i3 = C2903OooOO0O.Wja3o2vx62[backoffPolicy.ordinal()];
                if (i3 == 1) {
                    i = 0;
                } else if (i3 == 2) {
                    i = 1;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                oooO00o.ooOO(11, (long) i);
                oooO00o.ooOO(12, workSpec.OooO0Oo);
                oooO00o.ooOO(13, workSpec.OooO0o0);
                oooO00o.ooOO(14, workSpec.OooO0o);
                oooO00o.ooOO(15, workSpec.OooO0oO);
                oooO00o.ooOO(16, workSpec.OooO0oo ? 1 : 0);
                OutOfQuotaPolicy outOfQuotaPolicy = workSpec.OooO;
                C8255OooO0o0.OooOOO0(outOfQuotaPolicy, "policy");
                int i4 = C2903OooOO0O.DxDJysLV5r[outOfQuotaPolicy.ordinal()];
                if (i4 == 1) {
                    i2 = 0;
                } else if (i4 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                oooO00o.ooOO(17, (long) i2);
                oooO00o.ooOO(18, (long) workSpec.eyd3OXAZgV());
                oooO00o.ooOO(19, (long) workSpec.Wja3o2vx62());
                C2819BsUTWEAMAI bsUTWEAMAI = workSpec.OooO00o;
                if (bsUTWEAMAI != null) {
                    oooO00o.ooOO(20, (long) C8259OooOO0O.Ooooo00(bsUTWEAMAI.DxDJysLV5r()));
                    oooO00o.ooOO(21, bsUTWEAMAI.cWbN6pumKk() ? 1 : 0);
                    oooO00o.ooOO(22, bsUTWEAMAI.SJowARcXwM() ? 1 : 0);
                    oooO00o.ooOO(23, bsUTWEAMAI.R7N8DF4OVS() ? 1 : 0);
                    oooO00o.ooOO(24, bsUTWEAMAI.OyIbF7L6XB() ? 1 : 0);
                    oooO00o.ooOO(25, bsUTWEAMAI.Wja3o2vx62());
                    oooO00o.ooOO(26, bsUTWEAMAI.HISPj7KHQ7());
                    oooO00o.o00o0O(27, C8259OooOO0O.o00o0O(bsUTWEAMAI.eyd3OXAZgV()));
                    return;
                }
                oooO00o.o0OO00O(20);
                oooO00o.o0OO00O(21);
                oooO00o.o0OO00O(22);
                oooO00o.o0OO00O(23);
                oooO00o.o0OO00O(24);
                oooO00o.o0OO00O(25);
                oooO00o.o0OO00O(26);
                oooO00o.o0OO00O(27);
                return;
            case 6:
                WorkTag workTag = (WorkTag) obj;
                if (workTag.HISPj7KHQ7() == null) {
                    oooO00o.o0OO00O(1);
                } else {
                    oooO00o.OoooOo0(1, workTag.HISPj7KHQ7());
                }
                if (workTag.Wja3o2vx62() == null) {
                    oooO00o.o0OO00O(2);
                    return;
                } else {
                    oooO00o.OoooOo0(2, workTag.Wja3o2vx62());
                    return;
                }
            default:
                MasterDocsEntity masterDocsEntity = (MasterDocsEntity) obj;
                oooO00o.ooOO(1, masterDocsEntity.getId());
                oooO00o.OoooOo0(2, masterDocsEntity.getName());
                oooO00o.OoooOo0(3, masterDocsEntity.getFilePath());
                oooO00o.ooOO(4, masterDocsEntity.isDirectory() ? 1 : 0);
                oooO00o.ooOO(5, masterDocsEntity.getLastModified());
                oooO00o.ooOO(6, masterDocsEntity.getLength());
                oooO00o.OoooOo0(7, masterDocsEntity.getExtension());
                oooO00o.OoooOo0(8, masterDocsEntity.getFormat());
                oooO00o.ooOO(9, masterDocsEntity.isProtected() ? 1 : 0);
                oooO00o.ooOO(10, masterDocsEntity.isFavorite() ? 1 : 0);
                oooO00o.ooOO(11, masterDocsEntity.getLastOpened());
                oooO00o.ooOO(12, masterDocsEntity.isChecked() ? 1 : 0);
                oooO00o.ooOO(13, masterDocsEntity.isDemo() ? 1 : 0);
                oooO00o.ooOO(14, masterDocsEntity.isHighlighted() ? 1 : 0);
                return;
        }
    }

    public final String eyd3OXAZgV() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            case 6:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
            default:
                return "INSERT OR REPLACE INTO `all_documents` (`id`,`name`,`file_path`,`is_directory`,`last_modified`,`length`,`extension`,`file_format`,`is_protected`,`is_favorite`,`last_opened`,`isChecked`,`isDemo`,`isHighlighted`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }
}
