/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/InteractiveMessageType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "BUTTON_REPLY", "LIST_REPLY", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class InteractiveMessageType
extends Enum<InteractiveMessageType> {
    @NotNull
    private final String type;
    public static final /* enum */ InteractiveMessageType BUTTON_REPLY = new InteractiveMessageType("button_reply");
    public static final /* enum */ InteractiveMessageType LIST_REPLY = new InteractiveMessageType("list_reply");
    private static final /* synthetic */ InteractiveMessageType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private InteractiveMessageType(String type) {
        this.type = type;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public static InteractiveMessageType[] values() {
        return (InteractiveMessageType[])$VALUES.clone();
    }

    public static InteractiveMessageType valueOf(String value) {
        return Enum.valueOf(InteractiveMessageType.class, value);
    }

    @NotNull
    public static EnumEntries<InteractiveMessageType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = interactiveMessageTypeArray = new InteractiveMessageType[]{InteractiveMessageType.BUTTON_REPLY, InteractiveMessageType.LIST_REPLY};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

