/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale
 *  com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale
 *  com.facebook.business.cloudbridge.autoscale.RateBasedAutoscale
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.gcp;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.RateBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEDataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKERateBasedAutoscale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEAutoscaleManager;", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "gkeRateBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKERateBasedAutoscale;", "gkeDataPipelineBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEDataPipelineBasedAutoscale;", "(Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKERateBasedAutoscale;Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEDataPipelineBasedAutoscale;)V", "getDataPipelineBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/DataPipelineBasedAutoscale;", "getNodeBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale;", "getRateBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/RateBasedAutoscale;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class GKEAutoscaleManager
implements AutoscaleManager {
    @NotNull
    private final GKERateBasedAutoscale gkeRateBasedAutoscale;
    @NotNull
    private final GKEDataPipelineBasedAutoscale gkeDataPipelineBasedAutoscale;

    @Inject
    public GKEAutoscaleManager(@NotNull GKERateBasedAutoscale gkeRateBasedAutoscale, @NotNull GKEDataPipelineBasedAutoscale gkeDataPipelineBasedAutoscale) {
        Intrinsics.checkNotNullParameter((Object)gkeRateBasedAutoscale, (String)"gkeRateBasedAutoscale");
        Intrinsics.checkNotNullParameter((Object)gkeDataPipelineBasedAutoscale, (String)"gkeDataPipelineBasedAutoscale");
        this.gkeRateBasedAutoscale = gkeRateBasedAutoscale;
        this.gkeDataPipelineBasedAutoscale = gkeDataPipelineBasedAutoscale;
    }

    @Nullable
    public NodeBasedAutoscale getNodeBasedAutoscale() {
        return null;
    }

    @NotNull
    public RateBasedAutoscale getRateBasedAutoscale() {
        return this.gkeRateBasedAutoscale;
    }

    @NotNull
    public DataPipelineBasedAutoscale getDataPipelineBasedAutoscale() {
        return this.gkeDataPipelineBasedAutoscale;
    }
}

