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
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.noop;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.RateBasedAutoscale;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/noop/NoopAutoscaleManager;", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "()V", "getDataPipelineBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/DataPipelineBasedAutoscale;", "getNodeBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale;", "getRateBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/RateBasedAutoscale;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class NoopAutoscaleManager
implements AutoscaleManager {
    @Inject
    public NoopAutoscaleManager() {
    }

    @Nullable
    public NodeBasedAutoscale getNodeBasedAutoscale() {
        return null;
    }

    @Nullable
    public RateBasedAutoscale getRateBasedAutoscale() {
        return null;
    }

    @Nullable
    public DataPipelineBasedAutoscale getDataPipelineBasedAutoscale() {
        return null;
    }
}

