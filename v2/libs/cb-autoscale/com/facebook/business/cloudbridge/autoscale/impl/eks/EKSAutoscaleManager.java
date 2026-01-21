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
 */
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.NodeBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.RateBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSDataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSNodeBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSRateBasedAutoscale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSAutoscaleManager;", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "eksNodeBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSNodeBasedAutoscale;", "eksRateBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSRateBasedAutoscale;", "eksDataPipelineBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSDataPipelineBasedAutoscale;", "(Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSNodeBasedAutoscale;Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSRateBasedAutoscale;Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSDataPipelineBasedAutoscale;)V", "getDataPipelineBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/DataPipelineBasedAutoscale;", "getNodeBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/NodeBasedAutoscale;", "getRateBasedAutoscale", "Lcom/facebook/business/cloudbridge/autoscale/RateBasedAutoscale;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class EKSAutoscaleManager
implements AutoscaleManager {
    @NotNull
    private final EKSNodeBasedAutoscale eksNodeBasedAutoscale;
    @NotNull
    private final EKSRateBasedAutoscale eksRateBasedAutoscale;
    @NotNull
    private final EKSDataPipelineBasedAutoscale eksDataPipelineBasedAutoscale;

    @Inject
    public EKSAutoscaleManager(@NotNull EKSNodeBasedAutoscale eksNodeBasedAutoscale, @NotNull EKSRateBasedAutoscale eksRateBasedAutoscale, @NotNull EKSDataPipelineBasedAutoscale eksDataPipelineBasedAutoscale) {
        Intrinsics.checkNotNullParameter((Object)eksNodeBasedAutoscale, (String)"eksNodeBasedAutoscale");
        Intrinsics.checkNotNullParameter((Object)eksRateBasedAutoscale, (String)"eksRateBasedAutoscale");
        Intrinsics.checkNotNullParameter((Object)eksDataPipelineBasedAutoscale, (String)"eksDataPipelineBasedAutoscale");
        this.eksNodeBasedAutoscale = eksNodeBasedAutoscale;
        this.eksRateBasedAutoscale = eksRateBasedAutoscale;
        this.eksDataPipelineBasedAutoscale = eksDataPipelineBasedAutoscale;
    }

    @NotNull
    public NodeBasedAutoscale getNodeBasedAutoscale() {
        return this.eksNodeBasedAutoscale;
    }

    @NotNull
    public RateBasedAutoscale getRateBasedAutoscale() {
        return this.eksRateBasedAutoscale;
    }

    @NotNull
    public DataPipelineBasedAutoscale getDataPipelineBasedAutoscale() {
        return this.eksDataPipelineBasedAutoscale;
    }
}

