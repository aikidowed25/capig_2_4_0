/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.dos;

import com.facebook.business.audience.dos.AudienceRecordDO;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u000bH\u00c6\u0003JI\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\tH\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\""}, d2={"Lcom/facebook/business/audience/dos/PaginatedAudienceDO;", "", "addedAudiences", "", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "removedAudiences", "totalRecords", "", "nextPageToken", "", "endTimestamp", "Ljava/time/Instant;", "(Ljava/util/List;Ljava/util/List;JLjava/lang/String;Ljava/time/Instant;)V", "getAddedAudiences", "()Ljava/util/List;", "getEndTimestamp", "()Ljava/time/Instant;", "getNextPageToken", "()Ljava/lang/String;", "getRemovedAudiences", "getTotalRecords", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class PaginatedAudienceDO {
    @NotNull
    private final List<AudienceRecordDO> addedAudiences;
    @NotNull
    private final List<AudienceRecordDO> removedAudiences;
    private final long totalRecords;
    @Nullable
    private final String nextPageToken;
    @NotNull
    private final Instant endTimestamp;

    public PaginatedAudienceDO(@NotNull List<AudienceRecordDO> addedAudiences, @NotNull List<AudienceRecordDO> removedAudiences, long totalRecords, @Nullable String nextPageToken, @NotNull Instant endTimestamp) {
        Intrinsics.checkNotNullParameter(addedAudiences, (String)"addedAudiences");
        Intrinsics.checkNotNullParameter(removedAudiences, (String)"removedAudiences");
        Intrinsics.checkNotNullParameter((Object)endTimestamp, (String)"endTimestamp");
        this.addedAudiences = addedAudiences;
        this.removedAudiences = removedAudiences;
        this.totalRecords = totalRecords;
        this.nextPageToken = nextPageToken;
        this.endTimestamp = endTimestamp;
    }

    @NotNull
    public final List<AudienceRecordDO> getAddedAudiences() {
        return this.addedAudiences;
    }

    @NotNull
    public final List<AudienceRecordDO> getRemovedAudiences() {
        return this.removedAudiences;
    }

    public final long getTotalRecords() {
        return this.totalRecords;
    }

    @Nullable
    public final String getNextPageToken() {
        return this.nextPageToken;
    }

    @NotNull
    public final Instant getEndTimestamp() {
        return this.endTimestamp;
    }

    @NotNull
    public final List<AudienceRecordDO> component1() {
        return this.addedAudiences;
    }

    @NotNull
    public final List<AudienceRecordDO> component2() {
        return this.removedAudiences;
    }

    public final long component3() {
        return this.totalRecords;
    }

    @Nullable
    public final String component4() {
        return this.nextPageToken;
    }

    @NotNull
    public final Instant component5() {
        return this.endTimestamp;
    }

    @NotNull
    public final PaginatedAudienceDO copy(@NotNull List<AudienceRecordDO> addedAudiences, @NotNull List<AudienceRecordDO> removedAudiences, long totalRecords, @Nullable String nextPageToken, @NotNull Instant endTimestamp) {
        Intrinsics.checkNotNullParameter(addedAudiences, (String)"addedAudiences");
        Intrinsics.checkNotNullParameter(removedAudiences, (String)"removedAudiences");
        Intrinsics.checkNotNullParameter((Object)endTimestamp, (String)"endTimestamp");
        return new PaginatedAudienceDO(addedAudiences, removedAudiences, totalRecords, nextPageToken, endTimestamp);
    }

    public static /* synthetic */ PaginatedAudienceDO copy$default(PaginatedAudienceDO paginatedAudienceDO, List list, List list2, long l, String string, Instant instant, int n, Object object) {
        if ((n & 1) != 0) {
            list = paginatedAudienceDO.addedAudiences;
        }
        if ((n & 2) != 0) {
            list2 = paginatedAudienceDO.removedAudiences;
        }
        if ((n & 4) != 0) {
            l = paginatedAudienceDO.totalRecords;
        }
        if ((n & 8) != 0) {
            string = paginatedAudienceDO.nextPageToken;
        }
        if ((n & 0x10) != 0) {
            instant = paginatedAudienceDO.endTimestamp;
        }
        return paginatedAudienceDO.copy(list, list2, l, string, instant);
    }

    @NotNull
    public String toString() {
        return "PaginatedAudienceDO(addedAudiences=" + this.addedAudiences + ", removedAudiences=" + this.removedAudiences + ", totalRecords=" + this.totalRecords + ", nextPageToken=" + this.nextPageToken + ", endTimestamp=" + this.endTimestamp + ")";
    }

    public int hashCode() {
        int result = ((Object)this.addedAudiences).hashCode();
        result = result * 31 + ((Object)this.removedAudiences).hashCode();
        result = result * 31 + Long.hashCode(this.totalRecords);
        result = result * 31 + (this.nextPageToken == null ? 0 : this.nextPageToken.hashCode());
        result = result * 31 + this.endTimestamp.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaginatedAudienceDO)) {
            return false;
        }
        PaginatedAudienceDO paginatedAudienceDO = (PaginatedAudienceDO)other;
        if (!Intrinsics.areEqual(this.addedAudiences, paginatedAudienceDO.addedAudiences)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.removedAudiences, paginatedAudienceDO.removedAudiences)) {
            return false;
        }
        if (this.totalRecords != paginatedAudienceDO.totalRecords) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nextPageToken, (Object)paginatedAudienceDO.nextPageToken)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.endTimestamp, (Object)paginatedAudienceDO.endTimestamp);
    }
}

