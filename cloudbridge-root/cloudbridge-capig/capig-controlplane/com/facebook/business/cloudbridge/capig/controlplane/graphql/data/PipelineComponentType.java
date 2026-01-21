/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineComponentType;", "", "(Ljava/lang/String;I)V", "PIPELINE", "DATA_SOURCE", "DATA_DESTINATION", "CAPI_DATASET", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineComponentType
extends Enum<PipelineComponentType> {
    public static final /* enum */ PipelineComponentType PIPELINE = new PipelineComponentType();
    public static final /* enum */ PipelineComponentType DATA_SOURCE = new PipelineComponentType();
    public static final /* enum */ PipelineComponentType DATA_DESTINATION = new PipelineComponentType();
    public static final /* enum */ PipelineComponentType CAPI_DATASET = new PipelineComponentType();
    private static final /* synthetic */ PipelineComponentType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    public static PipelineComponentType[] values() {
        return (PipelineComponentType[])$VALUES.clone();
    }

    public static PipelineComponentType valueOf(String value) {
        return Enum.valueOf(PipelineComponentType.class, value);
    }

    @NotNull
    public static EnumEntries<PipelineComponentType> getEntries() {
        return $ENTRIES;
    }

    static {
        $VALUES = pipelineComponentTypeArray = new PipelineComponentType[]{PipelineComponentType.PIPELINE, PipelineComponentType.DATA_SOURCE, PipelineComponentType.DATA_DESTINATION, PipelineComponentType.CAPI_DATASET};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
    }
}

