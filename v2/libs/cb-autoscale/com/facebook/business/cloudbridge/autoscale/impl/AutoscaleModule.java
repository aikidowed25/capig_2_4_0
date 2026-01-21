/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
 *  com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.autoscale.impl;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.ClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.QPSService;
import com.facebook.business.cloudbridge.autoscale.impl.AwsInfraModule;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEQPSService;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.AppRunnerClusterAutoscaleService;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSQPSService;
import com.facebook.business.cloudbridge.autoscale.impl.noop.NoopAutoscaleManager;
import com.facebook.business.cloudbridge.autoscale.impl.noop.NoopQPSService;
import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module(includes={AwsInfraModule.class})
@CoverageIgnore(reason="Integration tests for all the interfaces are added separately")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\f\u001a\u00020\rH\u0007JH\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0006\u0010\f\u001a\u00020\rH\u0007J:\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00062\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00062\u0006\u0010\f\u001a\u00020\rH\u0007\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/AutoscaleModule;", "", "()V", "provideClusterAutoscaleService", "Lcom/facebook/business/cloudbridge/autoscale/ClusterAutoscaleService;", "eksClusterAutoscaleService", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSClusterAutoscaleService;", "gkeClusterAutoscaleService", "Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEClusterAutoscaleService;", "appRunnerClusterAutoscaleService", "Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/AppRunnerClusterAutoscaleService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "providesAutoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/AutoscaleManager;", "eksAutoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/impl/eks/EKSAutoscaleManager;", "gkeAutoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEAutoscaleManager;", "lcsAutoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSAutoscaleManager;", "noopAutoscaleManager", "Lcom/facebook/business/cloudbridge/autoscale/impl/noop/NoopAutoscaleManager;", "providesClusterQPS", "Lcom/facebook/business/cloudbridge/autoscale/QPSService;", "gkeQPSService", "Lcom/facebook/business/cloudbridge/autoscale/impl/gcp/GKEQPSService;", "lcsQPSService", "Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSQPSService;", "noopQPSService", "Lcom/facebook/business/cloudbridge/autoscale/impl/noop/NoopQPSService;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class AutoscaleModule {
    @Provides
    @NotNull
    public final ClusterAutoscaleService provideClusterAutoscaleService(@NotNull Provider<EKSClusterAutoscaleService> eksClusterAutoscaleService, @NotNull Provider<GKEClusterAutoscaleService> gkeClusterAutoscaleService, @NotNull Provider<AppRunnerClusterAutoscaleService> appRunnerClusterAutoscaleService, @NotNull ClusterMetadata clusterMetadata) {
        ClusterAutoscaleService clusterAutoscaleService;
        Intrinsics.checkNotNullParameter(eksClusterAutoscaleService, (String)"eksClusterAutoscaleService");
        Intrinsics.checkNotNullParameter(gkeClusterAutoscaleService, (String)"gkeClusterAutoscaleService");
        Intrinsics.checkNotNullParameter(appRunnerClusterAutoscaleService, (String)"appRunnerClusterAutoscaleService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        if (clusterMetadata.getClusterType() == ClusterType.GCP_GKE) {
            Object object = gkeClusterAutoscaleService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            clusterAutoscaleService = (ClusterAutoscaleService)object;
        } else if (clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER) {
            Object object = appRunnerClusterAutoscaleService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            clusterAutoscaleService = (ClusterAutoscaleService)object;
        } else {
            Object object = eksClusterAutoscaleService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            clusterAutoscaleService = (ClusterAutoscaleService)object;
        }
        return clusterAutoscaleService;
    }

    @Provides
    @NotNull
    public final QPSService providesClusterQPS(@NotNull Provider<GKEQPSService> gkeQPSService, @NotNull Provider<LCSQPSService> lcsQPSService, @NotNull Provider<NoopQPSService> noopQPSService, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter(gkeQPSService, (String)"gkeQPSService");
        Intrinsics.checkNotNullParameter(lcsQPSService, (String)"lcsQPSService");
        Intrinsics.checkNotNullParameter(noopQPSService, (String)"noopQPSService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = gkeQPSService.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (QPSService)v0;
            }
            case 2 -> {
                Object v2 = lcsQPSService.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (QPSService)v2;
            }
            default -> {
                Object v3 = noopQPSService.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (QPSService)v3;
            }
        };
    }

    @Provides
    @NotNull
    public final AutoscaleManager providesAutoscaleManager(@NotNull Provider<EKSAutoscaleManager> eksAutoscaleManager, @NotNull Provider<GKEAutoscaleManager> gkeAutoscaleManager, @NotNull Provider<LCSAutoscaleManager> lcsAutoscaleManager, @NotNull Provider<NoopAutoscaleManager> noopAutoscaleManager, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter(eksAutoscaleManager, (String)"eksAutoscaleManager");
        Intrinsics.checkNotNullParameter(gkeAutoscaleManager, (String)"gkeAutoscaleManager");
        Intrinsics.checkNotNullParameter(lcsAutoscaleManager, (String)"lcsAutoscaleManager");
        Intrinsics.checkNotNullParameter(noopAutoscaleManager, (String)"noopAutoscaleManager");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = gkeAutoscaleManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (AutoscaleManager)v0;
            }
            case 3 -> {
                Object v2 = eksAutoscaleManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (AutoscaleManager)v2;
            }
            case 2 -> {
                Object v3 = lcsAutoscaleManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (AutoscaleManager)v3;
            }
            default -> {
                Object v4 = noopAutoscaleManager.get();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"get(...)");
                yield (AutoscaleManager)v4;
            }
        };
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

