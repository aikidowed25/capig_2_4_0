/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.vos;

import com.facebook.business.audience.consumer.vos.MetaAudienceRecordVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J7\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/audience/consumer/vos/PublishAudienceVO;", "", "estimatedTotalRecords", "", "addedRecords", "", "Lcom/facebook/business/audience/consumer/vos/MetaAudienceRecordVO;", "removedRecords", "(JLjava/util/List;Ljava/util/List;)V", "getAddedRecords", "()Ljava/util/List;", "getEstimatedTotalRecords", "()J", "getRemovedRecords", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.audience.jar-java17"})
public final class PublishAudienceVO {
    private final long estimatedTotalRecords;
    @Nullable
    private final List<MetaAudienceRecordVO> addedRecords;
    @Nullable
    private final List<MetaAudienceRecordVO> removedRecords;

    public PublishAudienceVO(long estimatedTotalRecords, @Nullable List<MetaAudienceRecordVO> addedRecords, @Nullable List<MetaAudienceRecordVO> removedRecords) {
        this.estimatedTotalRecords = estimatedTotalRecords;
        this.addedRecords = addedRecords;
        this.removedRecords = removedRecords;
    }

    public final long getEstimatedTotalRecords() {
        return this.estimatedTotalRecords;
    }

    @Nullable
    public final List<MetaAudienceRecordVO> getAddedRecords() {
        return this.addedRecords;
    }

    @Nullable
    public final List<MetaAudienceRecordVO> getRemovedRecords() {
        return this.removedRecords;
    }

    public final long component1() {
        return this.estimatedTotalRecords;
    }

    @Nullable
    public final List<MetaAudienceRecordVO> component2() {
        return this.addedRecords;
    }

    @Nullable
    public final List<MetaAudienceRecordVO> component3() {
        return this.removedRecords;
    }

    @NotNull
    public final PublishAudienceVO copy(long estimatedTotalRecords, @Nullable List<MetaAudienceRecordVO> addedRecords, @Nullable List<MetaAudienceRecordVO> removedRecords) {
        return new PublishAudienceVO(estimatedTotalRecords, addedRecords, removedRecords);
    }

    public static /* synthetic */ PublishAudienceVO copy$default(PublishAudienceVO publishAudienceVO, long l, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            l = publishAudienceVO.estimatedTotalRecords;
        }
        if ((n & 2) != 0) {
            list = publishAudienceVO.addedRecords;
        }
        if ((n & 4) != 0) {
            list2 = publishAudienceVO.removedRecords;
        }
        return publishAudienceVO.copy(l, list, list2);
    }

    @NotNull
    public String toString() {
        return "PublishAudienceVO(estimatedTotalRecords=" + this.estimatedTotalRecords + ", addedRecords=" + this.addedRecords + ", removedRecords=" + this.removedRecords + ")";
    }

    public int hashCode() {
        int result = Long.hashCode(this.estimatedTotalRecords);
        result = result * 31 + (this.addedRecords == null ? 0 : ((Object)this.addedRecords).hashCode());
        result = result * 31 + (this.removedRecords == null ? 0 : ((Object)this.removedRecords).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublishAudienceVO)) {
            return false;
        }
        PublishAudienceVO publishAudienceVO = (PublishAudienceVO)other;
        if (this.estimatedTotalRecords != publishAudienceVO.estimatedTotalRecords) {
            return false;
        }
        if (!Intrinsics.areEqual(this.addedRecords, publishAudienceVO.addedRecords)) {
            return false;
        }
        return Intrinsics.areEqual(this.removedRecords, publishAudienceVO.removedRecords);
    }
}

