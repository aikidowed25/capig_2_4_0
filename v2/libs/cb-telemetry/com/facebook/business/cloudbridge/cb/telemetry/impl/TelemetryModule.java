/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.PodsMetricsDriver
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Named
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl;

import com.facebook.business.cloudbridge.cb.telemetry.ContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.drivers.PodsMetricsDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.NamespacedPodMeticsDriverFactory;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.AppRunnerContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.K8sContainerLogService;
import com.facebook.business.cloudbridge.cb.telemetry.impl.containerlogs.helper.CloudWatchLogsHelper;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.AWSCostInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.IngressCertificateInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.ManagedCertificateInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.NoopCostInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.AhpDebugEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.AhpEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.LCSEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.ProducerEventProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.EKSMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.GKEMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.LCSMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.OneboxMetricsProviderList;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventProviderListSelector;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0005\u00a2\u0006\u0002\u0010\u0002JB\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0012\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u0013H\u0007JH\u0010\u0014\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00062\u0006\u0010\f\u001a\u00020\rH\u0007J\u0016\u0010\u001d\u001a\u00020\u00042\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006H\u0007J:\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00062\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00062\f\u0010&\u001a\b\u0012\u0004\u0012\u00020!0\u00062\u0006\u0010\f\u001a\u00020\rH\u0007J,\u0010'\u001a\u00020(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00062\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00062\u0006\u0010\f\u001a\u00020\rH\u0007J,\u0010-\u001a\u00020.2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00062\f\u00101\u001a\b\u0012\u0004\u0012\u0002020\u00062\u0006\u0010\f\u001a\u00020\rH\u0007J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u0010\f\u001a\u00020\rH\u0007\u00a8\u00068"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/TelemetryModule;", "", "()V", "provideCapigMetricsProviderLists", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProviderList;", "ahpEventProviderList", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/AhpEventProviderList;", "ahpDebugEventProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/AhpDebugEventProviderList;", "lcsEventProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/LCSEventProviderList;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "provideCloudwatchLogsHelper", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/helper/CloudWatchLogsHelper;", "cloudWatchLogsClient", "Lsoftware/amazon/awssdk/services/cloudwatchlogs/CloudWatchLogsClient;", "provideHubMetricsProviderLists", "oneboxMetricsProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/OneboxMetricsProviderList;", "lcsMetricsProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/LCSMetricsProviderList;", "gkeMetricsProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/GKEMetricsProviderList;", "eksMetricsProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/EKSMetricsProviderList;", "provideProducerMetricsProviderLists", "producerEventProviderList", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/eventProviderList/ProducerEventProviderList;", "providesCertificateInsightDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CertificateInsightDriver;", "ingressCertificateInsightDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/IngressCertificateInsightDriver;", "managedCertificateInsightDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/ManagedCertificateInsightDriver;", "lcsCertificateInsightDriver", "providesContainerLogService", "Lcom/facebook/business/cloudbridge/cb/telemetry/ContainerLogService;", "k8sContainerLogService", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/K8sContainerLogService;", "appRunnerContainerLogService", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/containerlogs/AppRunnerContainerLogService;", "providesCostInsightDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CostInsightDriver;", "costAWSInsightDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/AWSCostInsightDriver;", "noopCostInsightDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/NoopCostInsightDriver;", "providesPodMetricsDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/PodsMetricsDriver;", "namespacedPodMeticsDriverFactory", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/NamespacedPodMeticsDriverFactory;", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class TelemetryModule {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String NAMESPACE_DEFAULT = "default";

    @Provides
    @NotNull
    public final CloudWatchLogsHelper provideCloudwatchLogsHelper(@Named(value="Infra Core CloudWatchLogsClient") @NotNull CloudWatchLogsClient cloudWatchLogsClient) {
        Intrinsics.checkNotNullParameter((Object)cloudWatchLogsClient, (String)"cloudWatchLogsClient");
        return new CloudWatchLogsHelper(cloudWatchLogsClient);
    }

    @Provides
    @Named(value="producer telemetry metrics provider list")
    @NotNull
    public final MetricsProviderList provideProducerMetricsProviderLists(@NotNull Provider<ProducerEventProviderList> producerEventProviderList) {
        Intrinsics.checkNotNullParameter(producerEventProviderList, (String)"producerEventProviderList");
        Object object = producerEventProviderList.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (MetricsProviderList)object;
    }

    @Provides
    @Named(value="hub telemetry metrics provider list")
    @NotNull
    public final MetricsProviderList provideHubMetricsProviderLists(@NotNull Provider<OneboxMetricsProviderList> oneboxMetricsProviderList, @NotNull Provider<LCSMetricsProviderList> lcsMetricsProviderList, @NotNull Provider<GKEMetricsProviderList> gkeMetricsProviderList, @NotNull Provider<EKSMetricsProviderList> eksMetricsProviderList, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter(oneboxMetricsProviderList, (String)"oneboxMetricsProviderList");
        Intrinsics.checkNotNullParameter(lcsMetricsProviderList, (String)"lcsMetricsProviderList");
        Intrinsics.checkNotNullParameter(gkeMetricsProviderList, (String)"gkeMetricsProviderList");
        Intrinsics.checkNotNullParameter(eksMetricsProviderList, (String)"eksMetricsProviderList");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object var6_6 = eksMetricsProviderList.get();
                Intrinsics.checkNotNull((Object)var6_6);
                yield (MetricsProviderList)var6_6;
            }
            case 2 -> {
                Object var6_7 = gkeMetricsProviderList.get();
                Intrinsics.checkNotNull((Object)var6_7);
                yield (MetricsProviderList)var6_7;
            }
            case 3 -> {
                Object var6_8 = lcsMetricsProviderList.get();
                Intrinsics.checkNotNull((Object)var6_8);
                yield (MetricsProviderList)var6_8;
            }
            default -> {
                Object var6_9 = oneboxMetricsProviderList.get();
                Intrinsics.checkNotNull((Object)var6_9);
                yield (MetricsProviderList)var6_9;
            }
        };
    }

    @Provides
    @Named(value="capig telemetry metrics provider list")
    @NotNull
    public final MetricsProviderList provideCapigMetricsProviderLists(@NotNull Provider<AhpEventProviderList> ahpEventProviderList, @NotNull Provider<AhpDebugEventProviderList> ahpDebugEventProviderList, @NotNull Provider<LCSEventProviderList> lcsEventProviderList, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter(ahpEventProviderList, (String)"ahpEventProviderList");
        Intrinsics.checkNotNullParameter(ahpDebugEventProviderList, (String)"ahpDebugEventProviderList");
        Intrinsics.checkNotNullParameter(lcsEventProviderList, (String)"lcsEventProviderList");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Object object = ahpEventProviderList.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        AhpEventProviderList ahpEventProviderList2 = (AhpEventProviderList)object;
        Object object2 = ahpDebugEventProviderList.get();
        Intrinsics.checkNotNullExpressionValue((Object)object2, (String)"get(...)");
        AhpDebugEventProviderList ahpDebugEventProviderList2 = (AhpDebugEventProviderList)object2;
        Object object3 = lcsEventProviderList.get();
        Intrinsics.checkNotNullExpressionValue((Object)object3, (String)"get(...)");
        return new EventProviderListSelector(ahpEventProviderList2, ahpDebugEventProviderList2, (LCSEventProviderList)object3, flags, clusterMetadata.getClusterType()).getEventProviderList();
    }

    @Provides
    @Singleton
    @NotNull
    public final PodsMetricsDriver providesPodMetricsDriver(@NotNull NamespacedPodMeticsDriverFactory namespacedPodMeticsDriverFactory, @NotNull ClusterMetadata clusterMetadata) {
        PodsMetricsDriver podsMetricsDriver;
        Intrinsics.checkNotNullParameter((Object)namespacedPodMeticsDriverFactory, (String)"namespacedPodMeticsDriverFactory");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        if (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()] == 2) {
            String[] stringArray = new String[]{NAMESPACE_DEFAULT};
            podsMetricsDriver = namespacedPodMeticsDriverFactory.create(stringArray);
        } else {
            podsMetricsDriver = namespacedPodMeticsDriverFactory.create(new String[0]);
        }
        return podsMetricsDriver;
    }

    @Provides
    @NotNull
    public final CertificateInsightDriver providesCertificateInsightDriver(@NotNull Provider<IngressCertificateInsightDriver> ingressCertificateInsightDriver, @NotNull Provider<ManagedCertificateInsightDriver> managedCertificateInsightDriver, @NotNull Provider<CertificateInsightDriver> lcsCertificateInsightDriver, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter(ingressCertificateInsightDriver, (String)"ingressCertificateInsightDriver");
        Intrinsics.checkNotNullParameter(managedCertificateInsightDriver, (String)"managedCertificateInsightDriver");
        Intrinsics.checkNotNullParameter(lcsCertificateInsightDriver, (String)"lcsCertificateInsightDriver");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 2 -> {
                Object v0 = managedCertificateInsightDriver.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (CertificateInsightDriver)v0;
            }
            case 3 -> {
                Object v2 = lcsCertificateInsightDriver.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (CertificateInsightDriver)v2;
            }
            default -> {
                Object v3 = ingressCertificateInsightDriver.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (CertificateInsightDriver)v3;
            }
        };
    }

    @Provides
    @NotNull
    public final CostInsightDriver providesCostInsightDriver(@NotNull Provider<AWSCostInsightDriver> costAWSInsightDriver, @NotNull Provider<NoopCostInsightDriver> noopCostInsightDriver, @NotNull ClusterMetadata clusterMetadata) {
        CostInsightDriver costInsightDriver;
        Intrinsics.checkNotNullParameter(costAWSInsightDriver, (String)"costAWSInsightDriver");
        Intrinsics.checkNotNullParameter(noopCostInsightDriver, (String)"noopCostInsightDriver");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        if (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()] == 3) {
            Object object = costAWSInsightDriver.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            costInsightDriver = (CostInsightDriver)object;
        } else {
            Object object = noopCostInsightDriver.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            costInsightDriver = (CostInsightDriver)object;
        }
        return costInsightDriver;
    }

    @Provides
    @NotNull
    public final ContainerLogService providesContainerLogService(@NotNull Provider<K8sContainerLogService> k8sContainerLogService, @NotNull Provider<AppRunnerContainerLogService> appRunnerContainerLogService, @NotNull ClusterMetadata clusterMetadata) {
        ContainerLogService containerLogService;
        Intrinsics.checkNotNullParameter(k8sContainerLogService, (String)"k8sContainerLogService");
        Intrinsics.checkNotNullParameter(appRunnerContainerLogService, (String)"appRunnerContainerLogService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        if (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()] == 3) {
            Object object = appRunnerContainerLogService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            containerLogService = (ContainerLogService)object;
        } else {
            Object object = k8sContainerLogService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            containerLogService = (ContainerLogService)object;
        }
        return containerLogService;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/TelemetryModule$Companion;", "", "()V", "NAMESPACE_DEFAULT", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_EKS.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

