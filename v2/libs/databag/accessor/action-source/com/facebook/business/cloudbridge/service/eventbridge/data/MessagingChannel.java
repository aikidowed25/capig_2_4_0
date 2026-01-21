/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  com.fasterxml.jackson.annotation.JsonValue
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/MessagingChannel;", "", "messagingChannel", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getMessagingChannel", "()Ljava/lang/String;", "WHATSAPP", "MESSENGER", "signals.cloudbridge.v2.libs.databag.accessor.action-source.jar-java17"})
public final class MessagingChannel
extends Enum<MessagingChannel> {
    @JsonValue
    @NotNull
    private final String messagingChannel;
    @JsonProperty(value="whatsapp")
    public static final /* enum */ MessagingChannel WHATSAPP = new MessagingChannel("whatsapp");
    @JsonProperty(value="messenger")
    public static final /* enum */ MessagingChannel MESSENGER = new MessagingChannel("messenger");
    private static final /* synthetic */ MessagingChannel[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private MessagingChannel(String messagingChannel) {
        this.messagingChannel = messagingChannel;
    }

    @NotNull
    public final String getMessagingChannel() {
        return this.messagingChannel;
    }

    public static MessagingChannel[] values() {
        return (MessagingChannel[])$VALUES.clone();
    }

    public static MessagingChannel valueOf(String value) {
        return Enum.valueOf(MessagingChannel.class, value);
    }

    @NotNull
    public static EnumEntries<MessagingChannel> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = messagingChannelArray = new MessagingChannel[]{MessagingChannel.WHATSAPP, MessagingChannel.MESSENGER};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

