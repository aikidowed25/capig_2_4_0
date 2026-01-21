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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineType;", "", "(Ljava/lang/String;I)V", "META_CAPI_PIPELINE", "GATEWAY_PIPELINE", "signals.cloudbridge.v2.libs.config.pipeline-config.jar-java17"})
public final class PipelineType
extends Enum<PipelineType> {
    public static final /* enum */ PipelineType META_CAPI_PIPELINE = new PipelineType();
    public static final /* enum */ PipelineType GATEWAY_PIPELINE = new PipelineType();
    private static final /* synthetic */ PipelineType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static PipelineType[] values() {
        return (PipelineType[])$VALUES.clone();
    }

    public static PipelineType valueOf(String value) {
        return Enum.valueOf(PipelineType.class, value);
    }

    @NotNull
    public static EnumEntries<PipelineType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = pipelineTypeArray = new PipelineType[]{PipelineType.META_CAPI_PIPELINE, PipelineType.GATEWAY_PIPELINE};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

