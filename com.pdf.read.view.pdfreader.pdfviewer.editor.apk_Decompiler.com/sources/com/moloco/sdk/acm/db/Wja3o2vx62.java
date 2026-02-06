package com.moloco.sdk.acm.db;

import androidx.core.app.NotificationCompat;
import androidx.room.BsUTWEAMAI;
import androidx.work.impl.WorkDatabase_Impl;
import com.facebook.share.internal.ShareConstants;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.RoomAppSingleton_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import oOOO0O0O.o00OoOO0.C2481OooOoOO;
import oOOO0O0O.o00OoOO0.C2483OooOoo0;
import oOOO0O0O.o00OoOoo.C2533BsUTWEAMAI;
import oOOO0O0O.o00OoOoo.C2534DxDJysLV5r;
import oOOO0O0O.o00OoOoo.C2536R7N8DF4OVS;
import oOOO0O0O.o00OoOoo.C2538eyd3OXAZgV;
import oOOO0O0O.o00OooO0.C2641eyd3OXAZgV;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class Wja3o2vx62 extends C2481OooOoOO {
    public final /* synthetic */ int Wja3o2vx62 = 1;
    public final /* synthetic */ BsUTWEAMAI eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(MetricsDb_Impl metricsDb_Impl) {
        super(1);
        this.eyd3OXAZgV = metricsDb_Impl;
    }

    public final void BsUTWEAMAI(C2641eyd3OXAZgV eyd3oxazgv) {
        switch (this.Wja3o2vx62) {
            case 0:
                C5505OooOOO0.o0OoOo0(eyd3oxazgv);
                return;
            case 1:
                C5505OooOOO0.o0OoOo0(eyd3oxazgv);
                return;
            default:
                C5505OooOOO0.o0OoOo0(eyd3oxazgv);
                return;
        }
    }

    public final void DxDJysLV5r(C2641eyd3OXAZgV eyd3oxazgv) {
        switch (this.Wja3o2vx62) {
            case 0:
                MetricsDb_Impl metricsDb_Impl = (MetricsDb_Impl) this.eyd3OXAZgV;
                metricsDb_Impl.getClass();
                metricsDb_Impl.OooOOo(eyd3oxazgv);
                return;
            case 1:
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.eyd3OXAZgV;
                workDatabase_Impl.getClass();
                eyd3oxazgv.OooO0Oo("PRAGMA foreign_keys = ON");
                workDatabase_Impl.OooOOo(eyd3oxazgv);
                return;
            default:
                RoomAppSingleton_Impl roomAppSingleton_Impl = (RoomAppSingleton_Impl) this.eyd3OXAZgV;
                roomAppSingleton_Impl.getClass();
                roomAppSingleton_Impl.OooOOo(eyd3oxazgv);
                return;
        }
    }

    public final void HISPj7KHQ7(C2641eyd3OXAZgV eyd3oxazgv) {
        switch (this.Wja3o2vx62) {
            case 0:
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS `events` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `eventType` TEXT NOT NULL, `data` INTEGER, `tags` TEXT NOT NULL)");
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                eyd3oxazgv.OooO0Oo("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b1f78eccdc6d7153084e9120766fe56b')");
                return;
            case 1:
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                eyd3oxazgv.OooO0Oo("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
                eyd3oxazgv.OooO0Oo("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `required_network_type` INTEGER NOT NULL, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
                eyd3oxazgv.OooO0Oo("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
                eyd3oxazgv.OooO0Oo("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                eyd3oxazgv.OooO0Oo("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                eyd3oxazgv.OooO0Oo("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                eyd3oxazgv.OooO0Oo("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '5181942b9ebc31ce68dacb56c16fd79f')");
                return;
            default:
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS `all_documents` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `file_path` TEXT NOT NULL, `is_directory` INTEGER NOT NULL, `last_modified` INTEGER NOT NULL, `length` INTEGER NOT NULL, `extension` TEXT NOT NULL, `file_format` TEXT NOT NULL, `is_protected` INTEGER NOT NULL, `is_favorite` INTEGER NOT NULL, `last_opened` INTEGER NOT NULL, `isChecked` INTEGER NOT NULL, `isDemo` INTEGER NOT NULL, `isHighlighted` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                eyd3oxazgv.OooO0Oo("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                eyd3oxazgv.OooO0Oo("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '813f9749e205207ace31ff194ff2b1ca')");
                return;
        }
    }

    public final C2483OooOoo0 R7N8DF4OVS(C2641eyd3OXAZgV eyd3oxazgv) {
        C2641eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        switch (this.Wja3o2vx62) {
            case 0:
                HashMap hashMap = new HashMap(6);
                hashMap.put("id", new C2538eyd3OXAZgV(1, "id", "INTEGER", (String) null, true, 1));
                hashMap.put("name", new C2538eyd3OXAZgV(0, "name", "TEXT", (String) null, true, 1));
                hashMap.put("timestamp", new C2538eyd3OXAZgV(0, "timestamp", "INTEGER", (String) null, true, 1));
                hashMap.put("eventType", new C2538eyd3OXAZgV(0, "eventType", "TEXT", (String) null, true, 1));
                hashMap.put("data", new C2538eyd3OXAZgV(0, "data", "INTEGER", (String) null, false, 1));
                hashMap.put("tags", new C2538eyd3OXAZgV(0, "tags", "TEXT", (String) null, true, 1));
                C2536R7N8DF4OVS r7n8df4ovs = new C2536R7N8DF4OVS("events", hashMap, new HashSet(0), new HashSet(0));
                C2536R7N8DF4OVS HISPj7KHQ7 = C2536R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv2, "events");
                if (r7n8df4ovs.equals(HISPj7KHQ7)) {
                    return new C2483OooOoo0(true, (String) null);
                }
                return new C2483OooOoo0(false, "events(com.moloco.sdk.acm.db.EventEntity).\n Expected:\n" + r7n8df4ovs + "\n Found:\n" + HISPj7KHQ7);
            case 1:
                HashMap hashMap2 = new HashMap(2);
                hashMap2.put("work_spec_id", new C2538eyd3OXAZgV(1, "work_spec_id", "TEXT", (String) null, true, 1));
                hashMap2.put("prerequisite_id", new C2538eyd3OXAZgV(2, "prerequisite_id", "TEXT", (String) null, true, 1));
                HashSet hashSet = new HashSet(2);
                hashSet.add(new C2534DxDJysLV5r("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
                hashSet.add(new C2534DxDJysLV5r("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"prerequisite_id"}), Arrays.asList(new String[]{"id"})));
                HashSet hashSet2 = new HashSet(2);
                hashSet2.add(new C2533BsUTWEAMAI("index_Dependency_work_spec_id", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"}), false));
                hashSet2.add(new C2533BsUTWEAMAI("index_Dependency_prerequisite_id", Arrays.asList(new String[]{"prerequisite_id"}), Arrays.asList(new String[]{"ASC"}), false));
                C2536R7N8DF4OVS r7n8df4ovs2 = new C2536R7N8DF4OVS("Dependency", hashMap2, hashSet, hashSet2);
                C2536R7N8DF4OVS HISPj7KHQ72 = C2536R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv2, "Dependency");
                if (!r7n8df4ovs2.equals(HISPj7KHQ72)) {
                    return new C2483OooOoo0(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + r7n8df4ovs2 + "\n Found:\n" + HISPj7KHQ72);
                }
                HashMap hashMap3 = new HashMap(27);
                hashMap3.put("id", new C2538eyd3OXAZgV(1, "id", "TEXT", (String) null, true, 1));
                hashMap3.put("state", new C2538eyd3OXAZgV(0, "state", "INTEGER", (String) null, true, 1));
                hashMap3.put("worker_class_name", new C2538eyd3OXAZgV(0, "worker_class_name", "TEXT", (String) null, true, 1));
                hashMap3.put("input_merger_class_name", new C2538eyd3OXAZgV(0, "input_merger_class_name", "TEXT", (String) null, false, 1));
                hashMap3.put("input", new C2538eyd3OXAZgV(0, "input", "BLOB", (String) null, true, 1));
                hashMap3.put("output", new C2538eyd3OXAZgV(0, "output", "BLOB", (String) null, true, 1));
                hashMap3.put("initial_delay", new C2538eyd3OXAZgV(0, "initial_delay", "INTEGER", (String) null, true, 1));
                hashMap3.put("interval_duration", new C2538eyd3OXAZgV(0, "interval_duration", "INTEGER", (String) null, true, 1));
                hashMap3.put("flex_duration", new C2538eyd3OXAZgV(0, "flex_duration", "INTEGER", (String) null, true, 1));
                hashMap3.put("run_attempt_count", new C2538eyd3OXAZgV(0, "run_attempt_count", "INTEGER", (String) null, true, 1));
                hashMap3.put("backoff_policy", new C2538eyd3OXAZgV(0, "backoff_policy", "INTEGER", (String) null, true, 1));
                hashMap3.put("backoff_delay_duration", new C2538eyd3OXAZgV(0, "backoff_delay_duration", "INTEGER", (String) null, true, 1));
                hashMap3.put("last_enqueue_time", new C2538eyd3OXAZgV(0, "last_enqueue_time", "INTEGER", (String) null, true, 1));
                hashMap3.put("minimum_retention_duration", new C2538eyd3OXAZgV(0, "minimum_retention_duration", "INTEGER", (String) null, true, 1));
                hashMap3.put("schedule_requested_at", new C2538eyd3OXAZgV(0, "schedule_requested_at", "INTEGER", (String) null, true, 1));
                hashMap3.put("run_in_foreground", new C2538eyd3OXAZgV(0, "run_in_foreground", "INTEGER", (String) null, true, 1));
                hashMap3.put("out_of_quota_policy", new C2538eyd3OXAZgV(0, "out_of_quota_policy", "INTEGER", (String) null, true, 1));
                hashMap3.put("period_count", new C2538eyd3OXAZgV(0, "period_count", "INTEGER", "0", true, 1));
                hashMap3.put("generation", new C2538eyd3OXAZgV(0, "generation", "INTEGER", "0", true, 1));
                hashMap3.put("required_network_type", new C2538eyd3OXAZgV(0, "required_network_type", "INTEGER", (String) null, true, 1));
                hashMap3.put("requires_charging", new C2538eyd3OXAZgV(0, "requires_charging", "INTEGER", (String) null, true, 1));
                hashMap3.put("requires_device_idle", new C2538eyd3OXAZgV(0, "requires_device_idle", "INTEGER", (String) null, true, 1));
                hashMap3.put("requires_battery_not_low", new C2538eyd3OXAZgV(0, "requires_battery_not_low", "INTEGER", (String) null, true, 1));
                hashMap3.put("requires_storage_not_low", new C2538eyd3OXAZgV(0, "requires_storage_not_low", "INTEGER", (String) null, true, 1));
                hashMap3.put("trigger_content_update_delay", new C2538eyd3OXAZgV(0, "trigger_content_update_delay", "INTEGER", (String) null, true, 1));
                hashMap3.put("trigger_max_content_delay", new C2538eyd3OXAZgV(0, "trigger_max_content_delay", "INTEGER", (String) null, true, 1));
                hashMap3.put("content_uri_triggers", new C2538eyd3OXAZgV(0, "content_uri_triggers", "BLOB", (String) null, true, 1));
                HashSet hashSet3 = new HashSet(0);
                HashSet hashSet4 = new HashSet(2);
                hashSet4.add(new C2533BsUTWEAMAI("index_WorkSpec_schedule_requested_at", Arrays.asList(new String[]{"schedule_requested_at"}), Arrays.asList(new String[]{"ASC"}), false));
                hashSet4.add(new C2533BsUTWEAMAI("index_WorkSpec_last_enqueue_time", Arrays.asList(new String[]{"last_enqueue_time"}), Arrays.asList(new String[]{"ASC"}), false));
                C2536R7N8DF4OVS r7n8df4ovs3 = new C2536R7N8DF4OVS("WorkSpec", hashMap3, hashSet3, hashSet4);
                C2536R7N8DF4OVS HISPj7KHQ73 = C2536R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv2, "WorkSpec");
                if (!r7n8df4ovs3.equals(HISPj7KHQ73)) {
                    return new C2483OooOoo0(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + r7n8df4ovs3 + "\n Found:\n" + HISPj7KHQ73);
                }
                HashMap hashMap4 = new HashMap(2);
                hashMap4.put("tag", new C2538eyd3OXAZgV(1, "tag", "TEXT", (String) null, true, 1));
                hashMap4.put("work_spec_id", new C2538eyd3OXAZgV(2, "work_spec_id", "TEXT", (String) null, true, 1));
                HashSet hashSet5 = new HashSet(1);
                hashSet5.add(new C2534DxDJysLV5r("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
                HashSet hashSet6 = new HashSet(1);
                hashSet6.add(new C2533BsUTWEAMAI("index_WorkTag_work_spec_id", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"}), false));
                C2536R7N8DF4OVS r7n8df4ovs4 = new C2536R7N8DF4OVS("WorkTag", hashMap4, hashSet5, hashSet6);
                C2536R7N8DF4OVS HISPj7KHQ74 = C2536R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv2, "WorkTag");
                if (!r7n8df4ovs4.equals(HISPj7KHQ74)) {
                    return new C2483OooOoo0(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + r7n8df4ovs4 + "\n Found:\n" + HISPj7KHQ74);
                }
                HashMap hashMap5 = new HashMap(3);
                hashMap5.put("work_spec_id", new C2538eyd3OXAZgV(1, "work_spec_id", "TEXT", (String) null, true, 1));
                hashMap5.put("generation", new C2538eyd3OXAZgV(2, "generation", "INTEGER", "0", true, 1));
                hashMap5.put("system_id", new C2538eyd3OXAZgV(0, "system_id", "INTEGER", (String) null, true, 1));
                HashSet hashSet7 = new HashSet(1);
                hashSet7.add(new C2534DxDJysLV5r("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
                C2536R7N8DF4OVS r7n8df4ovs5 = new C2536R7N8DF4OVS("SystemIdInfo", hashMap5, hashSet7, new HashSet(0));
                C2536R7N8DF4OVS HISPj7KHQ75 = C2536R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv2, "SystemIdInfo");
                if (!r7n8df4ovs5.equals(HISPj7KHQ75)) {
                    return new C2483OooOoo0(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + r7n8df4ovs5 + "\n Found:\n" + HISPj7KHQ75);
                }
                HashMap hashMap6 = new HashMap(2);
                hashMap6.put("name", new C2538eyd3OXAZgV(1, "name", "TEXT", (String) null, true, 1));
                hashMap6.put("work_spec_id", new C2538eyd3OXAZgV(2, "work_spec_id", "TEXT", (String) null, true, 1));
                HashSet hashSet8 = new HashSet(1);
                hashSet8.add(new C2534DxDJysLV5r("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
                HashSet hashSet9 = new HashSet(1);
                hashSet9.add(new C2533BsUTWEAMAI("index_WorkName_work_spec_id", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"ASC"}), false));
                C2536R7N8DF4OVS r7n8df4ovs6 = new C2536R7N8DF4OVS("WorkName", hashMap6, hashSet8, hashSet9);
                C2536R7N8DF4OVS HISPj7KHQ76 = C2536R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv2, "WorkName");
                if (!r7n8df4ovs6.equals(HISPj7KHQ76)) {
                    return new C2483OooOoo0(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + r7n8df4ovs6 + "\n Found:\n" + HISPj7KHQ76);
                }
                HashMap hashMap7 = new HashMap(2);
                hashMap7.put("work_spec_id", new C2538eyd3OXAZgV(1, "work_spec_id", "TEXT", (String) null, true, 1));
                hashMap7.put(NotificationCompat.CATEGORY_PROGRESS, new C2538eyd3OXAZgV(0, NotificationCompat.CATEGORY_PROGRESS, "BLOB", (String) null, true, 1));
                HashSet hashSet10 = new HashSet(1);
                hashSet10.add(new C2534DxDJysLV5r("WorkSpec", "CASCADE", "CASCADE", Arrays.asList(new String[]{"work_spec_id"}), Arrays.asList(new String[]{"id"})));
                C2536R7N8DF4OVS r7n8df4ovs7 = new C2536R7N8DF4OVS("WorkProgress", hashMap7, hashSet10, new HashSet(0));
                C2536R7N8DF4OVS HISPj7KHQ77 = C2536R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv2, "WorkProgress");
                if (!r7n8df4ovs7.equals(HISPj7KHQ77)) {
                    return new C2483OooOoo0(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + r7n8df4ovs7 + "\n Found:\n" + HISPj7KHQ77);
                }
                HashMap hashMap8 = new HashMap(2);
                hashMap8.put("key", new C2538eyd3OXAZgV(1, "key", "TEXT", (String) null, true, 1));
                hashMap8.put("long_value", new C2538eyd3OXAZgV(0, "long_value", "INTEGER", (String) null, false, 1));
                C2536R7N8DF4OVS r7n8df4ovs8 = new C2536R7N8DF4OVS("Preference", hashMap8, new HashSet(0), new HashSet(0));
                C2536R7N8DF4OVS HISPj7KHQ78 = C2536R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv2, "Preference");
                if (r7n8df4ovs8.equals(HISPj7KHQ78)) {
                    return new C2483OooOoo0(true, (String) null);
                }
                return new C2483OooOoo0(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + r7n8df4ovs8 + "\n Found:\n" + HISPj7KHQ78);
            default:
                HashMap hashMap9 = new HashMap(14);
                hashMap9.put("id", new C2538eyd3OXAZgV(1, "id", "INTEGER", (String) null, true, 1));
                hashMap9.put("name", new C2538eyd3OXAZgV(0, "name", "TEXT", (String) null, true, 1));
                hashMap9.put("file_path", new C2538eyd3OXAZgV(0, "file_path", "TEXT", (String) null, true, 1));
                hashMap9.put("is_directory", new C2538eyd3OXAZgV(0, "is_directory", "INTEGER", (String) null, true, 1));
                hashMap9.put("last_modified", new C2538eyd3OXAZgV(0, "last_modified", "INTEGER", (String) null, true, 1));
                hashMap9.put("length", new C2538eyd3OXAZgV(0, "length", "INTEGER", (String) null, true, 1));
                hashMap9.put(ShareConstants.MEDIA_EXTENSION, new C2538eyd3OXAZgV(0, ShareConstants.MEDIA_EXTENSION, "TEXT", (String) null, true, 1));
                hashMap9.put("file_format", new C2538eyd3OXAZgV(0, "file_format", "TEXT", (String) null, true, 1));
                hashMap9.put("is_protected", new C2538eyd3OXAZgV(0, "is_protected", "INTEGER", (String) null, true, 1));
                hashMap9.put("is_favorite", new C2538eyd3OXAZgV(0, "is_favorite", "INTEGER", (String) null, true, 1));
                hashMap9.put("last_opened", new C2538eyd3OXAZgV(0, "last_opened", "INTEGER", (String) null, true, 1));
                hashMap9.put("isChecked", new C2538eyd3OXAZgV(0, "isChecked", "INTEGER", (String) null, true, 1));
                hashMap9.put("isDemo", new C2538eyd3OXAZgV(0, "isDemo", "INTEGER", (String) null, true, 1));
                hashMap9.put("isHighlighted", new C2538eyd3OXAZgV(0, "isHighlighted", "INTEGER", (String) null, true, 1));
                C2536R7N8DF4OVS r7n8df4ovs9 = new C2536R7N8DF4OVS("all_documents", hashMap9, new HashSet(0), new HashSet(0));
                C2536R7N8DF4OVS HISPj7KHQ79 = C2536R7N8DF4OVS.HISPj7KHQ7(eyd3oxazgv2, "all_documents");
                if (r7n8df4ovs9.equals(HISPj7KHQ79)) {
                    return new C2483OooOoo0(true, (String) null);
                }
                return new C2483OooOoo0(false, "all_documents(com.pdf.read.view.pdfreader.pdfviewer.editor.base.database.MasterDocsEntity).\n Expected:\n" + r7n8df4ovs9 + "\n Found:\n" + HISPj7KHQ79);
        }
    }

    public final void Wja3o2vx62(C2641eyd3OXAZgV eyd3oxazgv) {
        switch (this.Wja3o2vx62) {
            case 0:
                eyd3oxazgv.OooO0Oo("DROP TABLE IF EXISTS `events`");
                ((MetricsDb_Impl) this.eyd3OXAZgV).getClass();
                return;
            case 1:
                eyd3oxazgv.OooO0Oo("DROP TABLE IF EXISTS `Dependency`");
                eyd3oxazgv.OooO0Oo("DROP TABLE IF EXISTS `WorkSpec`");
                eyd3oxazgv.OooO0Oo("DROP TABLE IF EXISTS `WorkTag`");
                eyd3oxazgv.OooO0Oo("DROP TABLE IF EXISTS `SystemIdInfo`");
                eyd3oxazgv.OooO0Oo("DROP TABLE IF EXISTS `WorkName`");
                eyd3oxazgv.OooO0Oo("DROP TABLE IF EXISTS `WorkProgress`");
                eyd3oxazgv.OooO0Oo("DROP TABLE IF EXISTS `Preference`");
                ((WorkDatabase_Impl) this.eyd3OXAZgV).getClass();
                return;
            default:
                eyd3oxazgv.OooO0Oo("DROP TABLE IF EXISTS `all_documents`");
                ((RoomAppSingleton_Impl) this.eyd3OXAZgV).getClass();
                return;
        }
    }

    public final void eyd3OXAZgV() {
        switch (this.Wja3o2vx62) {
            case 0:
                ((MetricsDb_Impl) this.eyd3OXAZgV).getClass();
                return;
            case 1:
                ((WorkDatabase_Impl) this.eyd3OXAZgV).getClass();
                return;
            default:
                ((RoomAppSingleton_Impl) this.eyd3OXAZgV).getClass();
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(RoomAppSingleton_Impl roomAppSingleton_Impl) {
        super(3);
        this.eyd3OXAZgV = roomAppSingleton_Impl;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Wja3o2vx62(WorkDatabase_Impl workDatabase_Impl) {
        super(16);
        this.eyd3OXAZgV = workDatabase_Impl;
    }
}
