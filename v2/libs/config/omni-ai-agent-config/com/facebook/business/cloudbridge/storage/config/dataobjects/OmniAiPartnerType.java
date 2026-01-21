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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/OmniAiPartnerType;", "", "(Ljava/lang/String;I)V", "ZENDESK", "SHOPIFY", "LOOP", "GORGIAS", "signals.cloudbridge.v2.libs.config.omni-ai-agent-config.jar-java17"})
public final class OmniAiPartnerType
extends Enum<OmniAiPartnerType> {
    public static final /* enum */ OmniAiPartnerType ZENDESK = new OmniAiPartnerType();
    public static final /* enum */ OmniAiPartnerType SHOPIFY = new OmniAiPartnerType();
    public static final /* enum */ OmniAiPartnerType LOOP = new OmniAiPartnerType();
    public static final /* enum */ OmniAiPartnerType GORGIAS = new OmniAiPartnerType();
    private static final /* synthetic */ OmniAiPartnerType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static OmniAiPartnerType[] values() {
        return (OmniAiPartnerType[])$VALUES.clone();
    }

    public static OmniAiPartnerType valueOf(String value) {
        return Enum.valueOf(OmniAiPartnerType.class, value);
    }

    @NotNull
    public static EnumEntries<OmniAiPartnerType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = omniAiPartnerTypeArray = new OmniAiPartnerType[]{OmniAiPartnerType.ZENDESK, OmniAiPartnerType.SHOPIFY, OmniAiPartnerType.LOOP, OmniAiPartnerType.GORGIAS};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

