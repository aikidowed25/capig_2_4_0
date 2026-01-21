/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.pipeline.source.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/model/WebhookAuthenticationType;", "", "(Ljava/lang/String;I)V", "NO_AUTH", "API_KEY", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
public final class WebhookAuthenticationType
extends Enum<WebhookAuthenticationType> {
    @JsonProperty(value="NO_AUTH")
    public static final /* enum */ WebhookAuthenticationType NO_AUTH = new WebhookAuthenticationType();
    @JsonProperty(value="API_KEY")
    public static final /* enum */ WebhookAuthenticationType API_KEY = new WebhookAuthenticationType();
    private static final /* synthetic */ WebhookAuthenticationType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static WebhookAuthenticationType[] values() {
        return (WebhookAuthenticationType[])$VALUES.clone();
    }

    public static WebhookAuthenticationType valueOf(String value) {
        return Enum.valueOf(WebhookAuthenticationType.class, value);
    }

    @NotNull
    public static EnumEntries<WebhookAuthenticationType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = webhookAuthenticationTypeArray = new WebhookAuthenticationType[]{WebhookAuthenticationType.NO_AUTH, WebhookAuthenticationType.API_KEY};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

