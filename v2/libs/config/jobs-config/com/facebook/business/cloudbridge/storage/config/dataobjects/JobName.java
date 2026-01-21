/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobName;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PIPELINE_HEALTH_METRICS", "LOGVIEW", "RECOVERY", "OFFLINE_DATASOURCE", "SOLUTION_UPDATE", "DOMAIN_MIGRATION", "EVENT_METRICS_COLLECTION", "FIRST_PARTY_PIPELINE_MIGRATION", "Companion", "signals.cloudbridge.v2.libs.config.jobs-config.jar-java17"})
public final class JobName
extends Enum<JobName> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String value;
    public static final /* enum */ JobName PIPELINE_HEALTH_METRICS;
    public static final /* enum */ JobName LOGVIEW;
    public static final /* enum */ JobName RECOVERY;
    public static final /* enum */ JobName OFFLINE_DATASOURCE;
    public static final /* enum */ JobName SOLUTION_UPDATE;
    public static final /* enum */ JobName DOMAIN_MIGRATION;
    public static final /* enum */ JobName EVENT_METRICS_COLLECTION;
    public static final /* enum */ JobName FIRST_PARTY_PIPELINE_MIGRATION;
    private static final /* synthetic */ JobName[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private JobName(String value) {
        this.value = value;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public static JobName[] values() {
        return (JobName[])$VALUES.clone();
    }

    public static JobName valueOf(String value) {
        return Enum.valueOf(JobName.class, value);
    }

    @NotNull
    public static EnumEntries<JobName> getEntries() {
        return $ENTRIES;
    }

    static {
        PIPELINE_HEALTH_METRICS = new JobName("pipeline-health-metrics");
        LOGVIEW = new JobName("logview");
        RECOVERY = new JobName("recovery");
        OFFLINE_DATASOURCE = new JobName("offline");
        SOLUTION_UPDATE = new JobName("solution-update");
        DOMAIN_MIGRATION = new JobName("domain-migration");
        EVENT_METRICS_COLLECTION = new JobName("event-metrics-collection");
        FIRST_PARTY_PIPELINE_MIGRATION = new JobName("first-party-pipeline-migration");
        $VALUES = jobNameArray = new JobName[]{JobName.PIPELINE_HEALTH_METRICS, JobName.LOGVIEW, JobName.RECOVERY, JobName.OFFLINE_DATASOURCE, JobName.SOLUTION_UPDATE, JobName.DOMAIN_MIGRATION, JobName.EVENT_METRICS_COLLECTION, JobName.FIRST_PARTY_PIPELINE_MIGRATION};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobName$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobName;", "value", "", "signals.cloudbridge.v2.libs.config.jobs-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nJobName.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobName.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/JobName$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,17:1\n1#2:18\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final JobName from(@NotNull String value) {
            JobName jobName;
            block1: {
                Intrinsics.checkNotNullParameter((Object)value, (String)"value");
                JobName[] jobNameArray = JobName.values();
                int n = jobNameArray.length;
                for (int i = 0; i < n; ++i) {
                    JobName jobName2;
                    JobName it = jobName2 = jobNameArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.getValue(), (Object)value)) continue;
                    jobName = jobName2;
                    break block1;
                }
                jobName = null;
            }
            return jobName;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

