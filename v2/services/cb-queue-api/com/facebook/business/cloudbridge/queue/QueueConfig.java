/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.queue;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/queue/QueueConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "queuePollingIntervalInMills", "", "queuePollingBatchSize", "", "(JI)V", "getQueuePollingBatchSize", "()I", "getQueuePollingIntervalInMills", "()J", "component1", "component2", "copy", "equals", "", "other", "", "getKey", "", "hashCode", "toString", "signals.cloudbridge.v2.services.cb-queue-api.jar-java17"})
public final class QueueConfig
extends ConfigObject {
    private final long queuePollingIntervalInMills;
    private final int queuePollingBatchSize;

    public QueueConfig(@JsonProperty(value="QUEUE_POLLING_INTERVAL") long queuePollingIntervalInMills, @JsonProperty(value="QUEUE_POLLING_BATCH_SIZE") int queuePollingBatchSize) {
        this.queuePollingIntervalInMills = queuePollingIntervalInMills;
        this.queuePollingBatchSize = queuePollingBatchSize;
    }

    public /* synthetic */ QueueConfig(long l, int n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            l = 500L;
        }
        if ((n2 & 2) != 0) {
            n = 700;
        }
        this(l, n);
    }

    public final long getQueuePollingIntervalInMills() {
        return this.queuePollingIntervalInMills;
    }

    public final int getQueuePollingBatchSize() {
        return this.queuePollingBatchSize;
    }

    @NotNull
    public String getKey() {
        return "QUEUE_CONFIG";
    }

    public final long component1() {
        return this.queuePollingIntervalInMills;
    }

    public final int component2() {
        return this.queuePollingBatchSize;
    }

    @NotNull
    public final QueueConfig copy(@JsonProperty(value="QUEUE_POLLING_INTERVAL") long queuePollingIntervalInMills, @JsonProperty(value="QUEUE_POLLING_BATCH_SIZE") int queuePollingBatchSize) {
        return new QueueConfig(queuePollingIntervalInMills, queuePollingBatchSize);
    }

    public static /* synthetic */ QueueConfig copy$default(QueueConfig queueConfig, long l, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            l = queueConfig.queuePollingIntervalInMills;
        }
        if ((n2 & 2) != 0) {
            n = queueConfig.queuePollingBatchSize;
        }
        return queueConfig.copy(l, n);
    }

    @NotNull
    public String toString() {
        return "QueueConfig(queuePollingIntervalInMills=" + this.queuePollingIntervalInMills + ", queuePollingBatchSize=" + this.queuePollingBatchSize + ")";
    }

    public int hashCode() {
        int result = Long.hashCode(this.queuePollingIntervalInMills);
        result = result * 31 + Integer.hashCode(this.queuePollingBatchSize);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueueConfig)) {
            return false;
        }
        QueueConfig queueConfig = (QueueConfig)((Object)other);
        if (this.queuePollingIntervalInMills != queueConfig.queuePollingIntervalInMills) {
            return false;
        }
        return this.queuePollingBatchSize == queueConfig.queuePollingBatchSize;
    }

    public QueueConfig() {
        this(0L, 0, 3, null);
    }
}

