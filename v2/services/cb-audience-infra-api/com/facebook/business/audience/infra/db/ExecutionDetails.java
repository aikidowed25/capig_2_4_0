/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.db;

import java.time.Duration;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0006H\u00c6\u0003J\t\u0010'\u001a\u00020\u0006H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010*\u001a\u00020\u0006H\u00c6\u0003J\t\u0010+\u001a\u00020\u0006H\u00c6\u0003J\t\u0010,\u001a\u00020\u0006H\u00c6\u0003Jq\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00101\u001a\u000202H\u00d6\u0001J\t\u00103\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0011R\u0011\u0010!\u001a\u00020\u00068F\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u0013\u00a8\u00064"}, d2={"Lcom/facebook/business/audience/infra/db/ExecutionDetails;", "", "state", "", "stateChangeReason", "engineExecutionTimeMs", "", "dataScannedBytes", "submissionTime", "Ljava/time/Instant;", "completionTime", "queryQueueTimeMs", "queryPlanningTimeMs", "serviceProcessingTimeMs", "outputLocation", "(Ljava/lang/String;Ljava/lang/String;JJLjava/time/Instant;Ljava/time/Instant;JJJLjava/lang/String;)V", "getCompletionTime", "()Ljava/time/Instant;", "getDataScannedBytes", "()J", "dataScannedMB", "", "getDataScannedMB", "()D", "getEngineExecutionTimeMs", "getOutputLocation", "()Ljava/lang/String;", "getQueryPlanningTimeMs", "getQueryQueueTimeMs", "getServiceProcessingTimeMs", "getState", "getStateChangeReason", "getSubmissionTime", "totalExecutionTimeMs", "getTotalExecutionTimeMs", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public final class ExecutionDetails {
    @NotNull
    private final String state;
    @NotNull
    private final String stateChangeReason;
    private final long engineExecutionTimeMs;
    private final long dataScannedBytes;
    @Nullable
    private final Instant submissionTime;
    @Nullable
    private final Instant completionTime;
    private final long queryQueueTimeMs;
    private final long queryPlanningTimeMs;
    private final long serviceProcessingTimeMs;
    @NotNull
    private final String outputLocation;

    public ExecutionDetails(@NotNull String state, @NotNull String stateChangeReason, long engineExecutionTimeMs, long dataScannedBytes, @Nullable Instant submissionTime, @Nullable Instant completionTime, long queryQueueTimeMs, long queryPlanningTimeMs, long serviceProcessingTimeMs, @NotNull String outputLocation) {
        Intrinsics.checkNotNullParameter((Object)state, (String)"state");
        Intrinsics.checkNotNullParameter((Object)stateChangeReason, (String)"stateChangeReason");
        Intrinsics.checkNotNullParameter((Object)outputLocation, (String)"outputLocation");
        this.state = state;
        this.stateChangeReason = stateChangeReason;
        this.engineExecutionTimeMs = engineExecutionTimeMs;
        this.dataScannedBytes = dataScannedBytes;
        this.submissionTime = submissionTime;
        this.completionTime = completionTime;
        this.queryQueueTimeMs = queryQueueTimeMs;
        this.queryPlanningTimeMs = queryPlanningTimeMs;
        this.serviceProcessingTimeMs = serviceProcessingTimeMs;
        this.outputLocation = outputLocation;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }

    @NotNull
    public final String getStateChangeReason() {
        return this.stateChangeReason;
    }

    public final long getEngineExecutionTimeMs() {
        return this.engineExecutionTimeMs;
    }

    public final long getDataScannedBytes() {
        return this.dataScannedBytes;
    }

    @Nullable
    public final Instant getSubmissionTime() {
        return this.submissionTime;
    }

    @Nullable
    public final Instant getCompletionTime() {
        return this.completionTime;
    }

    public final long getQueryQueueTimeMs() {
        return this.queryQueueTimeMs;
    }

    public final long getQueryPlanningTimeMs() {
        return this.queryPlanningTimeMs;
    }

    public final long getServiceProcessingTimeMs() {
        return this.serviceProcessingTimeMs;
    }

    @NotNull
    public final String getOutputLocation() {
        return this.outputLocation;
    }

    public final double getDataScannedMB() {
        return (double)this.dataScannedBytes / 1024.0 / 1024.0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final long getTotalExecutionTimeMs() {
        Instant instant = this.submissionTime;
        Instant instant2 = instant;
        if (instant == null) return 0L;
        Instant sub = instant2;
        boolean bl = false;
        Instant instant3 = this.completionTime;
        if (instant3 == null) return 0L;
        Instant comp = instant3;
        boolean bl2 = false;
        Long l = Duration.between(sub, comp).toMillis();
        instant2 = l;
        if (l == null) return 0L;
        long l2 = (Long)((Object)instant2);
        return l2;
    }

    @NotNull
    public final String component1() {
        return this.state;
    }

    @NotNull
    public final String component2() {
        return this.stateChangeReason;
    }

    public final long component3() {
        return this.engineExecutionTimeMs;
    }

    public final long component4() {
        return this.dataScannedBytes;
    }

    @Nullable
    public final Instant component5() {
        return this.submissionTime;
    }

    @Nullable
    public final Instant component6() {
        return this.completionTime;
    }

    public final long component7() {
        return this.queryQueueTimeMs;
    }

    public final long component8() {
        return this.queryPlanningTimeMs;
    }

    public final long component9() {
        return this.serviceProcessingTimeMs;
    }

    @NotNull
    public final String component10() {
        return this.outputLocation;
    }

    @NotNull
    public final ExecutionDetails copy(@NotNull String state, @NotNull String stateChangeReason, long engineExecutionTimeMs, long dataScannedBytes, @Nullable Instant submissionTime, @Nullable Instant completionTime, long queryQueueTimeMs, long queryPlanningTimeMs, long serviceProcessingTimeMs, @NotNull String outputLocation) {
        Intrinsics.checkNotNullParameter((Object)state, (String)"state");
        Intrinsics.checkNotNullParameter((Object)stateChangeReason, (String)"stateChangeReason");
        Intrinsics.checkNotNullParameter((Object)outputLocation, (String)"outputLocation");
        return new ExecutionDetails(state, stateChangeReason, engineExecutionTimeMs, dataScannedBytes, submissionTime, completionTime, queryQueueTimeMs, queryPlanningTimeMs, serviceProcessingTimeMs, outputLocation);
    }

    public static /* synthetic */ ExecutionDetails copy$default(ExecutionDetails executionDetails, String string, String string2, long l, long l2, Instant instant, Instant instant2, long l3, long l4, long l5, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = executionDetails.state;
        }
        if ((n & 2) != 0) {
            string2 = executionDetails.stateChangeReason;
        }
        if ((n & 4) != 0) {
            l = executionDetails.engineExecutionTimeMs;
        }
        if ((n & 8) != 0) {
            l2 = executionDetails.dataScannedBytes;
        }
        if ((n & 0x10) != 0) {
            instant = executionDetails.submissionTime;
        }
        if ((n & 0x20) != 0) {
            instant2 = executionDetails.completionTime;
        }
        if ((n & 0x40) != 0) {
            l3 = executionDetails.queryQueueTimeMs;
        }
        if ((n & 0x80) != 0) {
            l4 = executionDetails.queryPlanningTimeMs;
        }
        if ((n & 0x100) != 0) {
            l5 = executionDetails.serviceProcessingTimeMs;
        }
        if ((n & 0x200) != 0) {
            string3 = executionDetails.outputLocation;
        }
        return executionDetails.copy(string, string2, l, l2, instant, instant2, l3, l4, l5, string3);
    }

    @NotNull
    public String toString() {
        return "ExecutionDetails(state=" + this.state + ", stateChangeReason=" + this.stateChangeReason + ", engineExecutionTimeMs=" + this.engineExecutionTimeMs + ", dataScannedBytes=" + this.dataScannedBytes + ", submissionTime=" + this.submissionTime + ", completionTime=" + this.completionTime + ", queryQueueTimeMs=" + this.queryQueueTimeMs + ", queryPlanningTimeMs=" + this.queryPlanningTimeMs + ", serviceProcessingTimeMs=" + this.serviceProcessingTimeMs + ", outputLocation=" + this.outputLocation + ")";
    }

    public int hashCode() {
        int result = this.state.hashCode();
        result = result * 31 + this.stateChangeReason.hashCode();
        result = result * 31 + Long.hashCode(this.engineExecutionTimeMs);
        result = result * 31 + Long.hashCode(this.dataScannedBytes);
        result = result * 31 + (this.submissionTime == null ? 0 : this.submissionTime.hashCode());
        result = result * 31 + (this.completionTime == null ? 0 : this.completionTime.hashCode());
        result = result * 31 + Long.hashCode(this.queryQueueTimeMs);
        result = result * 31 + Long.hashCode(this.queryPlanningTimeMs);
        result = result * 31 + Long.hashCode(this.serviceProcessingTimeMs);
        result = result * 31 + this.outputLocation.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExecutionDetails)) {
            return false;
        }
        ExecutionDetails executionDetails = (ExecutionDetails)other;
        if (!Intrinsics.areEqual((Object)this.state, (Object)executionDetails.state)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.stateChangeReason, (Object)executionDetails.stateChangeReason)) {
            return false;
        }
        if (this.engineExecutionTimeMs != executionDetails.engineExecutionTimeMs) {
            return false;
        }
        if (this.dataScannedBytes != executionDetails.dataScannedBytes) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.submissionTime, (Object)executionDetails.submissionTime)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.completionTime, (Object)executionDetails.completionTime)) {
            return false;
        }
        if (this.queryQueueTimeMs != executionDetails.queryQueueTimeMs) {
            return false;
        }
        if (this.queryPlanningTimeMs != executionDetails.queryPlanningTimeMs) {
            return false;
        }
        if (this.serviceProcessingTimeMs != executionDetails.serviceProcessingTimeMs) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.outputLocation, (Object)executionDetails.outputLocation);
    }
}

