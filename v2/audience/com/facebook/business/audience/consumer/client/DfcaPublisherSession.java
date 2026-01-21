/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.client;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ2\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/audience/consumer/client/DfcaPublisherSession;", "", "sessionId", "", "batchSeq", "", "lastBatchFlag", "", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getBatchSeq", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLastBatchFlag", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getSessionId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/facebook/business/audience/consumer/client/DfcaPublisherSession;", "equals", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.audience.jar-java17"})
public final class DfcaPublisherSession {
    @Nullable
    private final Long sessionId;
    @Nullable
    private final Integer batchSeq;
    @Nullable
    private final Boolean lastBatchFlag;

    public DfcaPublisherSession(@Nullable Long sessionId, @Nullable Integer batchSeq, @Nullable Boolean lastBatchFlag) {
        this.sessionId = sessionId;
        this.batchSeq = batchSeq;
        this.lastBatchFlag = lastBatchFlag;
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

    @NotNull
    public final DfcaPublisherSession copy(@Nullable Long sessionId, @Nullable Integer batchSeq, @Nullable Boolean lastBatchFlag) {
        return new DfcaPublisherSession(sessionId, batchSeq, lastBatchFlag);
    }

    public static /* synthetic */ DfcaPublisherSession copy$default(DfcaPublisherSession dfcaPublisherSession, Long l, Integer n, Boolean bl, int n2, Object object) {
        if ((n2 & 1) != 0) {
            l = dfcaPublisherSession.sessionId;
        }
        if ((n2 & 2) != 0) {
            n = dfcaPublisherSession.batchSeq;
        }
        if ((n2 & 4) != 0) {
            bl = dfcaPublisherSession.lastBatchFlag;
        }
        return dfcaPublisherSession.copy(l, n, bl);
    }

    @NotNull
    public String toString() {
        return "DfcaPublisherSession(sessionId=" + this.sessionId + ", batchSeq=" + this.batchSeq + ", lastBatchFlag=" + this.lastBatchFlag + ")";
    }

    public int hashCode() {
        int result = this.sessionId == null ? 0 : ((Object)this.sessionId).hashCode();
        result = result * 31 + (this.batchSeq == null ? 0 : ((Object)this.batchSeq).hashCode());
        result = result * 31 + (this.lastBatchFlag == null ? 0 : ((Object)this.lastBatchFlag).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DfcaPublisherSession)) {
            return false;
        }
        DfcaPublisherSession dfcaPublisherSession = (DfcaPublisherSession)other;
        if (!Intrinsics.areEqual((Object)this.sessionId, (Object)dfcaPublisherSession.sessionId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.batchSeq, (Object)dfcaPublisherSession.batchSeq)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastBatchFlag, (Object)dfcaPublisherSession.lastBatchFlag);
    }
}

