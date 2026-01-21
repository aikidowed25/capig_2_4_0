/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventChannel;", "", "(Ljava/lang/String;I)V", "EVENT_BUS", "IN_MEMORY_FLOW", "RABBITMQ", "KINESIS", "signals.cloudbridge.v2.libs.config.event-channel-config.jar-java17"})
public final class EventChannel
extends Enum<EventChannel> {
    public static final /* enum */ EventChannel EVENT_BUS = new EventChannel();
    public static final /* enum */ EventChannel IN_MEMORY_FLOW = new EventChannel();
    public static final /* enum */ EventChannel RABBITMQ = new EventChannel();
    public static final /* enum */ EventChannel KINESIS = new EventChannel();
    private static final /* synthetic */ EventChannel[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static EventChannel[] values() {
        return (EventChannel[])$VALUES.clone();
    }

    public static EventChannel valueOf(String value) {
        return Enum.valueOf(EventChannel.class, value);
    }

    @NotNull
    public static EnumEntries<EventChannel> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = eventChannelArray = new EventChannel[]{EventChannel.EVENT_BUS, EventChannel.IN_MEMORY_FLOW, EventChannel.RABBITMQ, EventChannel.KINESIS};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

