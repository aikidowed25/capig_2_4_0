/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\"\u0014\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"customHttpConfigDestinations", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "validEventRetentionDays", "", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationManagerKt {
    @NotNull
    private static final Set<Integer> validEventRetentionDays;
    @NotNull
    private static final List<DataDestinationType> customHttpConfigDestinations;

    public static final /* synthetic */ Set access$getValidEventRetentionDays$p() {
        return validEventRetentionDays;
    }

    public static final /* synthetic */ List access$getCustomHttpConfigDestinations$p() {
        return customHttpConfigDestinations;
    }

    static {
        Object[] objectArray = new Integer[]{7, 30, 60, 90, 180};
        validEventRetentionDays = SetsKt.setOf((Object[])objectArray);
        objectArray = new DataDestinationType[]{DataDestinationType.CUSTOM_HTTP_API, DataDestinationType.GOOGLE_BIGQUERY_API};
        customHttpConfigDestinations = CollectionsKt.listOf((Object[])objectArray);
    }
}

