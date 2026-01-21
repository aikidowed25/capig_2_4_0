/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.infra;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/audience/infra/AudienceStreamResponseStatus;", "", "(Ljava/lang/String;I)V", "SUCCESS", "FAILED", "UNABLE_TO_CONNECT", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public final class AudienceStreamResponseStatus
extends Enum<AudienceStreamResponseStatus> {
    public static final /* enum */ AudienceStreamResponseStatus SUCCESS = new AudienceStreamResponseStatus();
    public static final /* enum */ AudienceStreamResponseStatus FAILED = new AudienceStreamResponseStatus();
    public static final /* enum */ AudienceStreamResponseStatus UNABLE_TO_CONNECT = new AudienceStreamResponseStatus();
    private static final /* synthetic */ AudienceStreamResponseStatus[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static AudienceStreamResponseStatus[] values() {
        return (AudienceStreamResponseStatus[])$VALUES.clone();
    }

    public static AudienceStreamResponseStatus valueOf(String value) {
        return Enum.valueOf(AudienceStreamResponseStatus.class, value);
    }

    @NotNull
    public static EnumEntries<AudienceStreamResponseStatus> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = audienceStreamResponseStatusArray = new AudienceStreamResponseStatus[]{AudienceStreamResponseStatus.SUCCESS, AudienceStreamResponseStatus.FAILED, AudienceStreamResponseStatus.UNABLE_TO_CONNECT};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

