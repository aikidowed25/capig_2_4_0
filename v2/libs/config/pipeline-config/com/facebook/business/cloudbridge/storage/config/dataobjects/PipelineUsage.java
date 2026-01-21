/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineUsage;", "", "sourceCount", "", "activeSourceCount", "destCount", "activeDestCount", "totalEventsReceived", "", "(IIIIJ)V", "getActiveDestCount", "()I", "getActiveSourceCount", "getDestCount", "getSourceCount", "getTotalEventsReceived", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
public final class PipelineUsage {
    private final int sourceCount;
    private final int activeSourceCount;
    private final int destCount;
    private final int activeDestCount;
    private final long totalEventsReceived;

    public PipelineUsage(@JsonProperty(value="SOURCE_COUNT") int sourceCount, @JsonProperty(value="ACTIVE_SOURCE_COUNT") int activeSourceCount, @JsonProperty(value="DEST_COUNT") int destCount, @JsonProperty(value="ACTIVE_DEST_COUNT") int activeDestCount, @JsonProperty(value="TOTAL_EVENTS_RECEIVED") long totalEventsReceived) {
        this.sourceCount = sourceCount;
        this.activeSourceCount = activeSourceCount;
        this.destCount = destCount;
        this.activeDestCount = activeDestCount;
        this.totalEventsReceived = totalEventsReceived;
    }

    public /* synthetic */ PipelineUsage(int n, int n2, int n3, int n4, long l, int n5, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n5 & 1) != 0) {
            n = 0;
        }
        if ((n5 & 2) != 0) {
            n2 = 0;
        }
        if ((n5 & 4) != 0) {
            n3 = 0;
        }
        if ((n5 & 8) != 0) {
            n4 = 0;
        }
        if ((n5 & 0x10) != 0) {
            l = 0L;
        }
        this(n, n2, n3, n4, l);
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    public final int getActiveSourceCount() {
        return this.activeSourceCount;
    }

    public final int getDestCount() {
        return this.destCount;
    }

    public final int getActiveDestCount() {
        return this.activeDestCount;
    }

    public final long getTotalEventsReceived() {
        return this.totalEventsReceived;
    }

    public final int component1() {
        return this.sourceCount;
    }

    public final int component2() {
        return this.activeSourceCount;
    }

    public final int component3() {
        return this.destCount;
    }

    public final int component4() {
        return this.activeDestCount;
    }

    public final long component5() {
        return this.totalEventsReceived;
    }

    @NotNull
    public final PipelineUsage copy(@JsonProperty(value="SOURCE_COUNT") int sourceCount, @JsonProperty(value="ACTIVE_SOURCE_COUNT") int activeSourceCount, @JsonProperty(value="DEST_COUNT") int destCount, @JsonProperty(value="ACTIVE_DEST_COUNT") int activeDestCount, @JsonProperty(value="TOTAL_EVENTS_RECEIVED") long totalEventsReceived) {
        return new PipelineUsage(sourceCount, activeSourceCount, destCount, activeDestCount, totalEventsReceived);
    }

    public static /* synthetic */ PipelineUsage copy$default(PipelineUsage pipelineUsage, int n, int n2, int n3, int n4, long l, int n5, Object object) {
        if ((n5 & 1) != 0) {
            n = pipelineUsage.sourceCount;
        }
        if ((n5 & 2) != 0) {
            n2 = pipelineUsage.activeSourceCount;
        }
        if ((n5 & 4) != 0) {
            n3 = pipelineUsage.destCount;
        }
        if ((n5 & 8) != 0) {
            n4 = pipelineUsage.activeDestCount;
        }
        if ((n5 & 0x10) != 0) {
            l = pipelineUsage.totalEventsReceived;
        }
        return pipelineUsage.copy(n, n2, n3, n4, l);
    }

    @NotNull
    public String toString() {
        return "PipelineUsage(sourceCount=" + this.sourceCount + ", activeSourceCount=" + this.activeSourceCount + ", destCount=" + this.destCount + ", activeDestCount=" + this.activeDestCount + ", totalEventsReceived=" + this.totalEventsReceived + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.sourceCount);
        result = result * 31 + Integer.hashCode(this.activeSourceCount);
        result = result * 31 + Integer.hashCode(this.destCount);
        result = result * 31 + Integer.hashCode(this.activeDestCount);
        result = result * 31 + Long.hashCode(this.totalEventsReceived);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineUsage)) {
            return false;
        }
        PipelineUsage pipelineUsage = (PipelineUsage)other;
        if (this.sourceCount != pipelineUsage.sourceCount) {
            return false;
        }
        if (this.activeSourceCount != pipelineUsage.activeSourceCount) {
            return false;
        }
        if (this.destCount != pipelineUsage.destCount) {
            return false;
        }
        if (this.activeDestCount != pipelineUsage.activeDestCount) {
            return false;
        }
        return this.totalEventsReceived == pipelineUsage.totalEventsReceived;
    }

    public PipelineUsage() {
        this(0, 0, 0, 0, 0L, 31, null);
    }
}

