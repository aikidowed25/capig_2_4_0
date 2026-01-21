/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventProcessingTimeInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventProcessingTimeInfoDataBagItem;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagItem;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventProcessingTimeInfoData;", "()V", "signals.cloudbridge.v2.libs.databag.accessor.event-processing-time-info.jar-java17"})
public final class EventProcessingTimeInfoDataBagItem
extends DataBagItem<EventProcessingTimeInfoData> {
    @NotNull
    public static final EventProcessingTimeInfoDataBagItem INSTANCE = new EventProcessingTimeInfoDataBagItem();

    private EventProcessingTimeInfoDataBagItem() {
        super(Reflection.getOrCreateKotlinClass(EventProcessingTimeInfoData.class), "event_processing_time_info", null, 4, null);
    }
}

