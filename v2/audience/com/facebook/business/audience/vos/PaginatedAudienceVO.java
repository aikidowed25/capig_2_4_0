/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.vos;

import com.facebook.business.audience.vos.AudienceRecordVO;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u000eH\u00c6\u0003J]\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010$\u001a\u00020\u000e2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020'H\u00d6\u0001J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006)"}, d2={"Lcom/facebook/business/audience/vos/PaginatedAudienceVO;", "", "ruleId", "", "totalRecords", "", "endTimestamp", "Ljava/time/Instant;", "addedRecords", "", "Lcom/facebook/business/audience/vos/AudienceRecordVO;", "removedRecords", "nextPageToken", "hasNextPage", "", "(Ljava/lang/String;JLjava/time/Instant;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Z)V", "getAddedRecords", "()Ljava/util/List;", "getEndTimestamp", "()Ljava/time/Instant;", "getHasNextPage", "()Z", "getNextPageToken", "()Ljava/lang/String;", "getRemovedRecords", "getRuleId", "getTotalRecords", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class PaginatedAudienceVO {
    @NotNull
    private final String ruleId;
    private final long totalRecords;
    @NotNull
    private final Instant endTimestamp;
    @NotNull
    private final List<AudienceRecordVO> addedRecords;
    @NotNull
    private final List<AudienceRecordVO> removedRecords;
    @Nullable
    private final String nextPageToken;
    private final boolean hasNextPage;

    public PaginatedAudienceVO(@NotNull String ruleId, long totalRecords, @NotNull Instant endTimestamp, @NotNull List<AudienceRecordVO> addedRecords, @NotNull List<AudienceRecordVO> removedRecords, @Nullable String nextPageToken, boolean hasNextPage) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)endTimestamp, (String)"endTimestamp");
        Intrinsics.checkNotNullParameter(addedRecords, (String)"addedRecords");
        Intrinsics.checkNotNullParameter(removedRecords, (String)"removedRecords");
        this.ruleId = ruleId;
        this.totalRecords = totalRecords;
        this.endTimestamp = endTimestamp;
        this.addedRecords = addedRecords;
        this.removedRecords = removedRecords;
        this.nextPageToken = nextPageToken;
        this.hasNextPage = hasNextPage;
    }

    @NotNull
    public final String getRuleId() {
        return this.ruleId;
    }

    public final long getTotalRecords() {
        return this.totalRecords;
    }

    @NotNull
    public final Instant getEndTimestamp() {
        return this.endTimestamp;
    }

    @NotNull
    public final List<AudienceRecordVO> getAddedRecords() {
        return this.addedRecords;
    }

    @NotNull
    public final List<AudienceRecordVO> getRemovedRecords() {
        return this.removedRecords;
    }

    @Nullable
    public final String getNextPageToken() {
        return this.nextPageToken;
    }

    public final boolean getHasNextPage() {
        return this.hasNextPage;
    }

    @NotNull
    public final String component1() {
        return this.ruleId;
    }

    public final long component2() {
        return this.totalRecords;
    }

    @NotNull
    public final Instant component3() {
        return this.endTimestamp;
    }

    @NotNull
    public final List<AudienceRecordVO> component4() {
        return this.addedRecords;
    }

    @NotNull
    public final List<AudienceRecordVO> component5() {
        return this.removedRecords;
    }

    @Nullable
    public final String component6() {
        return this.nextPageToken;
    }

    public final boolean component7() {
        return this.hasNextPage;
    }

    @NotNull
    public final PaginatedAudienceVO copy(@NotNull String ruleId, long totalRecords, @NotNull Instant endTimestamp, @NotNull List<AudienceRecordVO> addedRecords, @NotNull List<AudienceRecordVO> removedRecords, @Nullable String nextPageToken, boolean hasNextPage) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)endTimestamp, (String)"endTimestamp");
        Intrinsics.checkNotNullParameter(addedRecords, (String)"addedRecords");
        Intrinsics.checkNotNullParameter(removedRecords, (String)"removedRecords");
        return new PaginatedAudienceVO(ruleId, totalRecords, endTimestamp, addedRecords, removedRecords, nextPageToken, hasNextPage);
    }

    public static /* synthetic */ PaginatedAudienceVO copy$default(PaginatedAudienceVO paginatedAudienceVO, String string, long l, Instant instant, List list, List list2, String string2, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = paginatedAudienceVO.ruleId;
        }
        if ((n & 2) != 0) {
            l = paginatedAudienceVO.totalRecords;
        }
        if ((n & 4) != 0) {
            instant = paginatedAudienceVO.endTimestamp;
        }
        if ((n & 8) != 0) {
            list = paginatedAudienceVO.addedRecords;
        }
        if ((n & 0x10) != 0) {
            list2 = paginatedAudienceVO.removedRecords;
        }
        if ((n & 0x20) != 0) {
            string2 = paginatedAudienceVO.nextPageToken;
        }
        if ((n & 0x40) != 0) {
            bl = paginatedAudienceVO.hasNextPage;
        }
        return paginatedAudienceVO.copy(string, l, instant, list, list2, string2, bl);
    }

    @NotNull
    public String toString() {
        return "PaginatedAudienceVO(ruleId=" + this.ruleId + ", totalRecords=" + this.totalRecords + ", endTimestamp=" + this.endTimestamp + ", addedRecords=" + this.addedRecords + ", removedRecords=" + this.removedRecords + ", nextPageToken=" + this.nextPageToken + ", hasNextPage=" + this.hasNextPage + ")";
    }

    public int hashCode() {
        int result = this.ruleId.hashCode();
        result = result * 31 + Long.hashCode(this.totalRecords);
        result = result * 31 + this.endTimestamp.hashCode();
        result = result * 31 + ((Object)this.addedRecords).hashCode();
        result = result * 31 + ((Object)this.removedRecords).hashCode();
        result = result * 31 + (this.nextPageToken == null ? 0 : this.nextPageToken.hashCode());
        result = result * 31 + Boolean.hashCode(this.hasNextPage);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaginatedAudienceVO)) {
            return false;
        }
        PaginatedAudienceVO paginatedAudienceVO = (PaginatedAudienceVO)other;
        if (!Intrinsics.areEqual((Object)this.ruleId, (Object)paginatedAudienceVO.ruleId)) {
            return false;
        }
        if (this.totalRecords != paginatedAudienceVO.totalRecords) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.endTimestamp, (Object)paginatedAudienceVO.endTimestamp)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.addedRecords, paginatedAudienceVO.addedRecords)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.removedRecords, paginatedAudienceVO.removedRecords)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nextPageToken, (Object)paginatedAudienceVO.nextPageToken)) {
            return false;
        }
        return this.hasNextPage == paginatedAudienceVO.hasNextPage;
    }
}

