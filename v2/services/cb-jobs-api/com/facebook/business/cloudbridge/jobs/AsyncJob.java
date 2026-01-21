/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobCpu
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobMemory
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobName
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.jobs;

import com.facebook.business.cloudbridge.storage.config.dataobjects.JobContainer;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobCpu;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobMemory;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobName;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\u0007H\u00c6\u0003J\t\u0010$\u001a\u00020\tH\u00c6\u0003J\t\u0010%\u001a\u00020\u000bH\u00c6\u0003J\t\u0010&\u001a\u00020\rH\u00c6\u0003J\t\u0010'\u001a\u00020\rH\u00c6\u0003J\t\u0010(\u001a\u00020\u0010H\u00c6\u0003JY\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001J\u0013\u0010*\u001a\u00020\u00102\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020-H\u00d6\u0001J\t\u0010.\u001a\u00020\rH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u00a8\u0006/"}, d2={"Lcom/facebook/business/cloudbridge/jobs/AsyncJob;", "", "jobName", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobName;", "container", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobContainer;", "cpu", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobCpu;", "memory", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobMemory;", "maxDurationMinutes", "Ljava/time/Duration;", "jobParamsJsonString", "", "identifier", "useContainerResourceConfig", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobName;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobContainer;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobCpu;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobMemory;Ljava/time/Duration;Ljava/lang/String;Ljava/lang/String;Z)V", "getContainer", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobContainer;", "getCpu", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobCpu;", "getIdentifier", "()Ljava/lang/String;", "getJobName", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobName;", "getJobParamsJsonString", "getMaxDurationMinutes", "()Ljava/time/Duration;", "getMemory", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/JobMemory;", "getUseContainerResourceConfig", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-jobs-api.jar-java17"})
public final class AsyncJob {
    @NotNull
    private final JobName jobName;
    @NotNull
    private final JobContainer container;
    @NotNull
    private final JobCpu cpu;
    @NotNull
    private final JobMemory memory;
    @NotNull
    private final Duration maxDurationMinutes;
    @NotNull
    private final String jobParamsJsonString;
    @NotNull
    private final String identifier;
    private final boolean useContainerResourceConfig;

    public AsyncJob(@NotNull JobName jobName, @NotNull JobContainer container, @NotNull JobCpu cpu, @NotNull JobMemory memory, @NotNull Duration maxDurationMinutes, @NotNull String jobParamsJsonString, @NotNull String identifier, boolean useContainerResourceConfig) {
        Intrinsics.checkNotNullParameter((Object)jobName, (String)"jobName");
        Intrinsics.checkNotNullParameter((Object)container, (String)"container");
        Intrinsics.checkNotNullParameter((Object)cpu, (String)"cpu");
        Intrinsics.checkNotNullParameter((Object)memory, (String)"memory");
        Intrinsics.checkNotNullParameter((Object)maxDurationMinutes, (String)"maxDurationMinutes");
        Intrinsics.checkNotNullParameter((Object)jobParamsJsonString, (String)"jobParamsJsonString");
        Intrinsics.checkNotNullParameter((Object)identifier, (String)"identifier");
        this.jobName = jobName;
        this.container = container;
        this.cpu = cpu;
        this.memory = memory;
        this.maxDurationMinutes = maxDurationMinutes;
        this.jobParamsJsonString = jobParamsJsonString;
        this.identifier = identifier;
        this.useContainerResourceConfig = useContainerResourceConfig;
    }

    public /* synthetic */ AsyncJob(JobName jobName, JobContainer jobContainer, JobCpu jobCpu, JobMemory jobMemory, Duration duration, String string, String string2, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            jobCpu = JobCpu.QUARTER;
        }
        if ((n & 8) != 0) {
            jobMemory = JobMemory.ONE_GB;
        }
        if ((n & 0x10) != 0) {
            Duration duration2 = Duration.ofMinutes(60L);
            Intrinsics.checkNotNullExpressionValue((Object)duration2, (String)"ofMinutes(...)");
            duration = duration2;
        }
        if ((n & 0x20) != 0) {
            string = "";
        }
        if ((n & 0x40) != 0) {
            string2 = "";
        }
        if ((n & 0x80) != 0) {
            bl = false;
        }
        this(jobName, jobContainer, jobCpu, jobMemory, duration, string, string2, bl);
    }

    @NotNull
    public final JobName getJobName() {
        return this.jobName;
    }

    @NotNull
    public final JobContainer getContainer() {
        return this.container;
    }

    @NotNull
    public final JobCpu getCpu() {
        return this.cpu;
    }

    @NotNull
    public final JobMemory getMemory() {
        return this.memory;
    }

    @NotNull
    public final Duration getMaxDurationMinutes() {
        return this.maxDurationMinutes;
    }

    @NotNull
    public final String getJobParamsJsonString() {
        return this.jobParamsJsonString;
    }

    @NotNull
    public final String getIdentifier() {
        return this.identifier;
    }

    public final boolean getUseContainerResourceConfig() {
        return this.useContainerResourceConfig;
    }

    @NotNull
    public final JobName component1() {
        return this.jobName;
    }

    @NotNull
    public final JobContainer component2() {
        return this.container;
    }

    @NotNull
    public final JobCpu component3() {
        return this.cpu;
    }

    @NotNull
    public final JobMemory component4() {
        return this.memory;
    }

    @NotNull
    public final Duration component5() {
        return this.maxDurationMinutes;
    }

    @NotNull
    public final String component6() {
        return this.jobParamsJsonString;
    }

    @NotNull
    public final String component7() {
        return this.identifier;
    }

    public final boolean component8() {
        return this.useContainerResourceConfig;
    }

    @NotNull
    public final AsyncJob copy(@NotNull JobName jobName, @NotNull JobContainer container, @NotNull JobCpu cpu, @NotNull JobMemory memory, @NotNull Duration maxDurationMinutes, @NotNull String jobParamsJsonString, @NotNull String identifier, boolean useContainerResourceConfig) {
        Intrinsics.checkNotNullParameter((Object)jobName, (String)"jobName");
        Intrinsics.checkNotNullParameter((Object)container, (String)"container");
        Intrinsics.checkNotNullParameter((Object)cpu, (String)"cpu");
        Intrinsics.checkNotNullParameter((Object)memory, (String)"memory");
        Intrinsics.checkNotNullParameter((Object)maxDurationMinutes, (String)"maxDurationMinutes");
        Intrinsics.checkNotNullParameter((Object)jobParamsJsonString, (String)"jobParamsJsonString");
        Intrinsics.checkNotNullParameter((Object)identifier, (String)"identifier");
        return new AsyncJob(jobName, container, cpu, memory, maxDurationMinutes, jobParamsJsonString, identifier, useContainerResourceConfig);
    }

    public static /* synthetic */ AsyncJob copy$default(AsyncJob asyncJob, JobName jobName, JobContainer jobContainer, JobCpu jobCpu, JobMemory jobMemory, Duration duration, String string, String string2, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            jobName = asyncJob.jobName;
        }
        if ((n & 2) != 0) {
            jobContainer = asyncJob.container;
        }
        if ((n & 4) != 0) {
            jobCpu = asyncJob.cpu;
        }
        if ((n & 8) != 0) {
            jobMemory = asyncJob.memory;
        }
        if ((n & 0x10) != 0) {
            duration = asyncJob.maxDurationMinutes;
        }
        if ((n & 0x20) != 0) {
            string = asyncJob.jobParamsJsonString;
        }
        if ((n & 0x40) != 0) {
            string2 = asyncJob.identifier;
        }
        if ((n & 0x80) != 0) {
            bl = asyncJob.useContainerResourceConfig;
        }
        return asyncJob.copy(jobName, jobContainer, jobCpu, jobMemory, duration, string, string2, bl);
    }

    @NotNull
    public String toString() {
        return "AsyncJob(jobName=" + this.jobName + ", container=" + this.container + ", cpu=" + this.cpu + ", memory=" + this.memory + ", maxDurationMinutes=" + this.maxDurationMinutes + ", jobParamsJsonString=" + this.jobParamsJsonString + ", identifier=" + this.identifier + ", useContainerResourceConfig=" + this.useContainerResourceConfig + ")";
    }

    public int hashCode() {
        int result = this.jobName.hashCode();
        result = result * 31 + this.container.hashCode();
        result = result * 31 + this.cpu.hashCode();
        result = result * 31 + this.memory.hashCode();
        result = result * 31 + this.maxDurationMinutes.hashCode();
        result = result * 31 + this.jobParamsJsonString.hashCode();
        result = result * 31 + this.identifier.hashCode();
        result = result * 31 + Boolean.hashCode(this.useContainerResourceConfig);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AsyncJob)) {
            return false;
        }
        AsyncJob asyncJob = (AsyncJob)other;
        if (this.jobName != asyncJob.jobName) {
            return false;
        }
        if (this.container != asyncJob.container) {
            return false;
        }
        if (this.cpu != asyncJob.cpu) {
            return false;
        }
        if (this.memory != asyncJob.memory) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.maxDurationMinutes, (Object)asyncJob.maxDurationMinutes)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.jobParamsJsonString, (Object)asyncJob.jobParamsJsonString)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.identifier, (Object)asyncJob.identifier)) {
            return false;
        }
        return this.useContainerResourceConfig == asyncJob.useContainerResourceConfig;
    }
}

