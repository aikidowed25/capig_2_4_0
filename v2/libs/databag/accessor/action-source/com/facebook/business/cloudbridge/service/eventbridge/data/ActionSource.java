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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;", "", "actionSource", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getActionSource", "()Ljava/lang/String;", "EMAIL", "WEBSITE", "PHONE_CALL", "CHAT", "PHYSICAL_STORE", "SYSTEM_GENERATED", "BUSINESS_MESSAGING", "APP", "OTHER", "signals.cloudbridge.v2.libs.databag.accessor.action-source.jar-java17"})
public final class ActionSource
extends Enum<ActionSource> {
    @JsonValue
    @NotNull
    private final String actionSource;
    @JsonProperty(value="email")
    public static final /* enum */ ActionSource EMAIL = new ActionSource("email");
    @JsonProperty(value="website")
    public static final /* enum */ ActionSource WEBSITE = new ActionSource("website");
    @JsonProperty(value="phone_call")
    public static final /* enum */ ActionSource PHONE_CALL = new ActionSource("phone_call");
    @JsonProperty(value="chat")
    public static final /* enum */ ActionSource CHAT = new ActionSource("chat");
    @JsonProperty(value="physical_store")
    public static final /* enum */ ActionSource PHYSICAL_STORE = new ActionSource("physical_store");
    @JsonProperty(value="system_generated")
    public static final /* enum */ ActionSource SYSTEM_GENERATED = new ActionSource("system_generated");
    @JsonProperty(value="business_messaging")
    public static final /* enum */ ActionSource BUSINESS_MESSAGING = new ActionSource("business_messaging");
    @JsonProperty(value="app")
    public static final /* enum */ ActionSource APP = new ActionSource("app");
    @JsonProperty(value="other")
    public static final /* enum */ ActionSource OTHER = new ActionSource("other");
    private static final /* synthetic */ ActionSource[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private ActionSource(String actionSource) {
        this.actionSource = actionSource;
    }

    @NotNull
    public final String getActionSource() {
        return this.actionSource;
    }

    public static ActionSource[] values() {
        return (ActionSource[])$VALUES.clone();
    }

    public static ActionSource valueOf(String value) {
        return Enum.valueOf(ActionSource.class, value);
    }

    @NotNull
    public static EnumEntries<ActionSource> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = actionSourceArray = new ActionSource[]{ActionSource.EMAIL, ActionSource.WEBSITE, ActionSource.PHONE_CALL, ActionSource.CHAT, ActionSource.PHYSICAL_STORE, ActionSource.SYSTEM_GENERATED, ActionSource.BUSINESS_MESSAGING, ActionSource.APP, ActionSource.OTHER};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

