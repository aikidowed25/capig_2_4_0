/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.ConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventChannel;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\b\u0010\u0017\u001a\u00020\u0005H\u0017J\t\u0010\u0018\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventChannelConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConfigObject;", "channel", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventChannel;", "msgTtlInQueue", "", "queueMaxLength", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventChannel;Ljava/lang/String;I)V", "getChannel", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventChannel;", "getMsgTtlInQueue", "()Ljava/lang/String;", "getQueueMaxLength", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "getKey", "hashCode", "toString", "signals.cloudbridge.v2.libs.config.event-channel-config.jar-java17"})
public final class EventChannelConfig
extends ConfigObject {
    @NotNull
    private final EventChannel channel;
    @NotNull
    private final String msgTtlInQueue;
    private final int queueMaxLength;

    public EventChannelConfig(@JsonProperty(value="CHANNEL") @NotNull EventChannel channel, @JsonProperty(value="MSG_TTL_IN_QUEUE") @NotNull String msgTtlInQueue, @JsonProperty(value="QUEUE_MAX_LENGTH") int queueMaxLength) {
        Intrinsics.checkNotNullParameter((Object)((Object)channel), (String)"channel");
        Intrinsics.checkNotNullParameter((Object)msgTtlInQueue, (String)"msgTtlInQueue");
        this.channel = channel;
        this.msgTtlInQueue = msgTtlInQueue;
        this.queueMaxLength = queueMaxLength;
    }

    public /* synthetic */ EventChannelConfig(EventChannel eventChannel, String string, int n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            eventChannel = EventChannel.IN_MEMORY_FLOW;
        }
        if ((n2 & 2) != 0) {
            string = "3600000";
        }
        if ((n2 & 4) != 0) {
            n = 1000000;
        }
        this(eventChannel, string, n);
    }

    @NotNull
    public final EventChannel getChannel() {
        return this.channel;
    }

    @NotNull
    public final String getMsgTtlInQueue() {
        return this.msgTtlInQueue;
    }

    public final int getQueueMaxLength() {
        return this.queueMaxLength;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "EVENT_CHANNEL_CONFIG";
    }

    @NotNull
    public final EventChannel component1() {
        return this.channel;
    }

    @NotNull
    public final String component2() {
        return this.msgTtlInQueue;
    }

    public final int component3() {
        return this.queueMaxLength;
    }

    @NotNull
    public final EventChannelConfig copy(@JsonProperty(value="CHANNEL") @NotNull EventChannel channel, @JsonProperty(value="MSG_TTL_IN_QUEUE") @NotNull String msgTtlInQueue, @JsonProperty(value="QUEUE_MAX_LENGTH") int queueMaxLength) {
        Intrinsics.checkNotNullParameter((Object)((Object)channel), (String)"channel");
        Intrinsics.checkNotNullParameter((Object)msgTtlInQueue, (String)"msgTtlInQueue");
        return new EventChannelConfig(channel, msgTtlInQueue, queueMaxLength);
    }

    public static /* synthetic */ EventChannelConfig copy$default(EventChannelConfig eventChannelConfig, EventChannel eventChannel, String string, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            eventChannel = eventChannelConfig.channel;
        }
        if ((n2 & 2) != 0) {
            string = eventChannelConfig.msgTtlInQueue;
        }
        if ((n2 & 4) != 0) {
            n = eventChannelConfig.queueMaxLength;
        }
        return eventChannelConfig.copy(eventChannel, string, n);
    }

    @NotNull
    public String toString() {
        return "EventChannelConfig(channel=" + this.channel + ", msgTtlInQueue=" + this.msgTtlInQueue + ", queueMaxLength=" + this.queueMaxLength + ")";
    }

    public int hashCode() {
        int result = this.channel.hashCode();
        result = result * 31 + this.msgTtlInQueue.hashCode();
        result = result * 31 + Integer.hashCode(this.queueMaxLength);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventChannelConfig)) {
            return false;
        }
        EventChannelConfig eventChannelConfig = (EventChannelConfig)((Object)other);
        if (this.channel != eventChannelConfig.channel) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.msgTtlInQueue, (Object)eventChannelConfig.msgTtlInQueue)) {
            return false;
        }
        return this.queueMaxLength == eventChannelConfig.queueMaxLength;
    }

    public EventChannelConfig() {
        this(null, null, 0, 7, null);
    }
}

