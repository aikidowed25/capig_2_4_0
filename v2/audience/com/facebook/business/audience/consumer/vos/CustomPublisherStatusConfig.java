/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.vos;

import com.facebook.business.audience.consumer.vos.AudienceConsumerPublisherConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ>\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u00d6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\""}, d2={"Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "Lcom/facebook/business/audience/consumer/vos/AudienceConsumerPublisherConfig;", "sessionId", "", "batchSeq", "", "lastBatchFlag", "", "estimatedNumTotal", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getBatchSeq", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEstimatedNumTotal", "setEstimatedNumTotal", "(Ljava/lang/Integer;)V", "getLastBatchFlag", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSessionId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/facebook/business/audience/consumer/vos/CustomPublisherStatusConfig;", "equals", "other", "", "hashCode", "toString", "", "signals.cloudbridge.v2.audience.jar-java17"})
public final class CustomPublisherStatusConfig
extends AudienceConsumerPublisherConfig {
    @Nullable
    private final Long sessionId;
    @Nullable
    private final Integer batchSeq;
    @Nullable
    private final Boolean lastBatchFlag;
    @Nullable
    private Integer estimatedNumTotal;

    public CustomPublisherStatusConfig(@Nullable Long sessionId, @Nullable Integer batchSeq, @Nullable Boolean lastBatchFlag, @Nullable Integer estimatedNumTotal) {
        super(null);
        this.sessionId = sessionId;
        this.batchSeq = batchSeq;
        this.lastBatchFlag = lastBatchFlag;
        this.estimatedNumTotal = estimatedNumTotal;
    }

    public /* synthetic */ CustomPublisherStatusConfig(Long l, Integer n, Boolean bl, Integer n2, int n3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n3 & 8) != 0) {
            n2 = 1;
        }
        this(l, n, bl, n2);
    }

    @Nullable
    public final Long getSessionId() {
        return this.sessionId;
    }

    @Nullable
    public final Integer getBatchSeq() {
        return this.batchSeq;
    }

    @Nullable
    public final Boolean getLastBatchFlag() {
        return this.lastBatchFlag;
    }

    @Nullable
    public final Integer getEstimatedNumTotal() {
        return this.estimatedNumTotal;
    }

    public final void setEstimatedNumTotal(@Nullable Integer n) {
        this.estimatedNumTotal = n;
    }

    @Nullable
    public final Long component1() {
        return this.sessionId;
    }

    @Nullable
    public final Integer component2() {
        return this.batchSeq;
    }

    @Nullable
    public final Boolean component3() {
        return this.lastBatchFlag;
    }

    @Nullable
    public final Integer component4() {
        return this.estimatedNumTotal;
    }

    @NotNull
    public final CustomPublisherStatusConfig copy(@Nullable Long sessionId, @Nullable Integer batchSeq, @Nullable Boolean lastBatchFlag, @Nullable Integer estimatedNumTotal) {
        return new CustomPublisherStatusConfig(sessionId, batchSeq, lastBatchFlag, estimatedNumTotal);
    }

    public static /* synthetic */ CustomPublisherStatusConfig copy$default(CustomPublisherStatusConfig customPublisherStatusConfig, Long l, Integer n, Boolean bl, Integer n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            l = customPublisherStatusConfig.sessionId;
        }
        if ((n3 & 2) != 0) {
            n = customPublisherStatusConfig.batchSeq;
        }
        if ((n3 & 4) != 0) {
            bl = customPublisherStatusConfig.lastBatchFlag;
        }
        if ((n3 & 8) != 0) {
            n2 = customPublisherStatusConfig.estimatedNumTotal;
        }
        return customPublisherStatusConfig.copy(l, n, bl, n2);
    }

    @NotNull
    public String toString() {
        return "CustomPublisherStatusConfig(sessionId=" + this.sessionId + ", batchSeq=" + this.batchSeq + ", lastBatchFlag=" + this.lastBatchFlag + ", estimatedNumTotal=" + this.estimatedNumTotal + ")";
    }

    public int hashCode() {
        int result = this.sessionId == null ? 0 : ((Object)this.sessionId).hashCode();
        result = result * 31 + (this.batchSeq == null ? 0 : ((Object)this.batchSeq).hashCode());
        result = result * 31 + (this.lastBatchFlag == null ? 0 : ((Object)this.lastBatchFlag).hashCode());
        result = result * 31 + (this.estimatedNumTotal == null ? 0 : ((Object)this.estimatedNumTotal).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomPublisherStatusConfig)) {
            return false;
        }
        CustomPublisherStatusConfig customPublisherStatusConfig = (CustomPublisherStatusConfig)other;
        if (!Intrinsics.areEqual((Object)this.sessionId, (Object)customPublisherStatusConfig.sessionId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.batchSeq, (Object)customPublisherStatusConfig.batchSeq)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastBatchFlag, (Object)customPublisherStatusConfig.lastBatchFlag)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.estimatedNumTotal, (Object)customPublisherStatusConfig.estimatedNumTotal);
    }
}

