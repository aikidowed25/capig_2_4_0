/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.dos;

import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\fH\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003Jm\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013\u00a8\u0006+"}, d2={"Lcom/facebook/business/audience/consumer/dos/AudienceRuleSyncStatusDO;", "", "ruleId", "", "consumerId", "lastSyncTimestamp", "Ljava/time/Instant;", "batchStartTimeStamp", "batchEndTimeStamp", "pageToken", "lastPageToken", "pageSize", "", "jobStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;Ljava/time/Instant;Ljava/time/Instant;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getBatchEndTimeStamp", "()Ljava/time/Instant;", "getBatchStartTimeStamp", "getConsumerId", "()Ljava/lang/String;", "getJobStatus", "getLastPageToken", "getLastSyncTimestamp", "getPageSize", "()J", "getPageToken", "getRuleId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceRuleSyncStatusDO {
    @NotNull
    private final String ruleId;
    @NotNull
    private final String consumerId;
    @Nullable
    private final Instant lastSyncTimestamp;
    @Nullable
    private final Instant batchStartTimeStamp;
    @Nullable
    private final Instant batchEndTimeStamp;
    @Nullable
    private final String pageToken;
    @Nullable
    private final String lastPageToken;
    private final long pageSize;
    @NotNull
    private final String jobStatus;

    public AudienceRuleSyncStatusDO(@NotNull String ruleId, @NotNull String consumerId, @Nullable Instant lastSyncTimestamp, @Nullable Instant batchStartTimeStamp, @Nullable Instant batchEndTimeStamp, @Nullable String pageToken, @Nullable String lastPageToken, long pageSize, @NotNull String jobStatus) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        Intrinsics.checkNotNullParameter((Object)jobStatus, (String)"jobStatus");
        this.ruleId = ruleId;
        this.consumerId = consumerId;
        this.lastSyncTimestamp = lastSyncTimestamp;
        this.batchStartTimeStamp = batchStartTimeStamp;
        this.batchEndTimeStamp = batchEndTimeStamp;
        this.pageToken = pageToken;
        this.lastPageToken = lastPageToken;
        this.pageSize = pageSize;
        this.jobStatus = jobStatus;
    }

    @NotNull
    public final String getRuleId() {
        return this.ruleId;
    }

    @NotNull
    public final String getConsumerId() {
        return this.consumerId;
    }

    @Nullable
    public final Instant getLastSyncTimestamp() {
        return this.lastSyncTimestamp;
    }

    @Nullable
    public final Instant getBatchStartTimeStamp() {
        return this.batchStartTimeStamp;
    }

    @Nullable
    public final Instant getBatchEndTimeStamp() {
        return this.batchEndTimeStamp;
    }

    @Nullable
    public final String getPageToken() {
        return this.pageToken;
    }

    @Nullable
    public final String getLastPageToken() {
        return this.lastPageToken;
    }

    public final long getPageSize() {
        return this.pageSize;
    }

    @NotNull
    public final String getJobStatus() {
        return this.jobStatus;
    }

    @NotNull
    public final String component1() {
        return this.ruleId;
    }

    @NotNull
    public final String component2() {
        return this.consumerId;
    }

    @Nullable
    public final Instant component3() {
        return this.lastSyncTimestamp;
    }

    @Nullable
    public final Instant component4() {
        return this.batchStartTimeStamp;
    }

    @Nullable
    public final Instant component5() {
        return this.batchEndTimeStamp;
    }

    @Nullable
    public final String component6() {
        return this.pageToken;
    }

    @Nullable
    public final String component7() {
        return this.lastPageToken;
    }

    public final long component8() {
        return this.pageSize;
    }

    @NotNull
    public final String component9() {
        return this.jobStatus;
    }

    @NotNull
    public final AudienceRuleSyncStatusDO copy(@NotNull String ruleId, @NotNull String consumerId, @Nullable Instant lastSyncTimestamp, @Nullable Instant batchStartTimeStamp, @Nullable Instant batchEndTimeStamp, @Nullable String pageToken, @Nullable String lastPageToken, long pageSize, @NotNull String jobStatus) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)consumerId, (String)"consumerId");
        Intrinsics.checkNotNullParameter((Object)jobStatus, (String)"jobStatus");
        return new AudienceRuleSyncStatusDO(ruleId, consumerId, lastSyncTimestamp, batchStartTimeStamp, batchEndTimeStamp, pageToken, lastPageToken, pageSize, jobStatus);
    }

    public static /* synthetic */ AudienceRuleSyncStatusDO copy$default(AudienceRuleSyncStatusDO audienceRuleSyncStatusDO, String string, String string2, Instant instant, Instant instant2, Instant instant3, String string3, String string4, long l, String string5, int n, Object object) {
        if ((n & 1) != 0) {
            string = audienceRuleSyncStatusDO.ruleId;
        }
        if ((n & 2) != 0) {
            string2 = audienceRuleSyncStatusDO.consumerId;
        }
        if ((n & 4) != 0) {
            instant = audienceRuleSyncStatusDO.lastSyncTimestamp;
        }
        if ((n & 8) != 0) {
            instant2 = audienceRuleSyncStatusDO.batchStartTimeStamp;
        }
        if ((n & 0x10) != 0) {
            instant3 = audienceRuleSyncStatusDO.batchEndTimeStamp;
        }
        if ((n & 0x20) != 0) {
            string3 = audienceRuleSyncStatusDO.pageToken;
        }
        if ((n & 0x40) != 0) {
            string4 = audienceRuleSyncStatusDO.lastPageToken;
        }
        if ((n & 0x80) != 0) {
            l = audienceRuleSyncStatusDO.pageSize;
        }
        if ((n & 0x100) != 0) {
            string5 = audienceRuleSyncStatusDO.jobStatus;
        }
        return audienceRuleSyncStatusDO.copy(string, string2, instant, instant2, instant3, string3, string4, l, string5);
    }

    @NotNull
    public String toString() {
        return "AudienceRuleSyncStatusDO(ruleId=" + this.ruleId + ", consumerId=" + this.consumerId + ", lastSyncTimestamp=" + this.lastSyncTimestamp + ", batchStartTimeStamp=" + this.batchStartTimeStamp + ", batchEndTimeStamp=" + this.batchEndTimeStamp + ", pageToken=" + this.pageToken + ", lastPageToken=" + this.lastPageToken + ", pageSize=" + this.pageSize + ", jobStatus=" + this.jobStatus + ")";
    }

    public int hashCode() {
        int result = this.ruleId.hashCode();
        result = result * 31 + this.consumerId.hashCode();
        result = result * 31 + (this.lastSyncTimestamp == null ? 0 : this.lastSyncTimestamp.hashCode());
        result = result * 31 + (this.batchStartTimeStamp == null ? 0 : this.batchStartTimeStamp.hashCode());
        result = result * 31 + (this.batchEndTimeStamp == null ? 0 : this.batchEndTimeStamp.hashCode());
        result = result * 31 + (this.pageToken == null ? 0 : this.pageToken.hashCode());
        result = result * 31 + (this.lastPageToken == null ? 0 : this.lastPageToken.hashCode());
        result = result * 31 + Long.hashCode(this.pageSize);
        result = result * 31 + this.jobStatus.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceRuleSyncStatusDO)) {
            return false;
        }
        AudienceRuleSyncStatusDO audienceRuleSyncStatusDO = (AudienceRuleSyncStatusDO)other;
        if (!Intrinsics.areEqual((Object)this.ruleId, (Object)audienceRuleSyncStatusDO.ruleId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.consumerId, (Object)audienceRuleSyncStatusDO.consumerId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastSyncTimestamp, (Object)audienceRuleSyncStatusDO.lastSyncTimestamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.batchStartTimeStamp, (Object)audienceRuleSyncStatusDO.batchStartTimeStamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.batchEndTimeStamp, (Object)audienceRuleSyncStatusDO.batchEndTimeStamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pageToken, (Object)audienceRuleSyncStatusDO.pageToken)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastPageToken, (Object)audienceRuleSyncStatusDO.lastPageToken)) {
            return false;
        }
        if (this.pageSize != audienceRuleSyncStatusDO.pageSize) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.jobStatus, (Object)audienceRuleSyncStatusDO.jobStatus);
    }
}

