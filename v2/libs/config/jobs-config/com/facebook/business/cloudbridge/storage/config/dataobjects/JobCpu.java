/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobCpu;", "", "appRunnerValue", "", "kubernetesValue", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getAppRunnerValue", "()I", "getKubernetesValue", "()Ljava/lang/String;", "QUARTER", "HALF", "ONE", "signals.cloudbridge.v2.libs.config.jobs-config.jar-java17"})
public final class JobCpu
extends Enum<JobCpu> {
    private final int appRunnerValue;
    @NotNull
    private final String kubernetesValue;
    public static final /* enum */ JobCpu QUARTER = new JobCpu(256, "0.25");
    public static final /* enum */ JobCpu HALF = new JobCpu(512, "0.5");
    public static final /* enum */ JobCpu ONE = new JobCpu(1024, "1");
    private static final /* synthetic */ JobCpu[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private JobCpu(int appRunnerValue, String kubernetesValue) {
        this.appRunnerValue = appRunnerValue;
        this.kubernetesValue = kubernetesValue;
    }

    public final int getAppRunnerValue() {
        return this.appRunnerValue;
    }

    @NotNull
    public final String getKubernetesValue() {
        return this.kubernetesValue;
    }

    public static JobCpu[] values() {
        return (JobCpu[])$VALUES.clone();
    }

    public static JobCpu valueOf(String value) {
        return Enum.valueOf(JobCpu.class, value);
    }

    @NotNull
    public static EnumEntries<JobCpu> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = jobCpuArray = new JobCpu[]{JobCpu.QUARTER, JobCpu.HALF, JobCpu.ONE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

