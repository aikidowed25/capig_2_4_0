/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale;

import com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.RateBasedAutoscale;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "", "getDataPipelineBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/DataPipelineBasedAutoscale;", "getNodeBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale;", "getRateBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/RateBasedAutoscale;", "signals.cloudbridge.v2.services.cb-autoscale-api.jar-java17"})
public interface AutoscaleManager {
    @Nullable
    public NodeBasedAutoscale getNodeBasedAutoscale();

    @Nullable
    public RateBasedAutoscale getRateBasedAutoscale();

    @Nullable
    public DataPipelineBasedAutoscale getDataPipelineBasedAutoscale();
}

