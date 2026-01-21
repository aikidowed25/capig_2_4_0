/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  dagger.Module
 *  dagger.Provides
 *  io.fabric8.kubernetes.client.Client
 *  io.fabric8.kubernetes.client.Config
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.fabric8.kubernetes.client.KubernetesClientBuilder
 *  io.fabric8.openshift.client.OpenShiftClient
 *  io.fabric8.openshift.client.OpenShiftConfigBuilder
 *  javax.inject.Named
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.budgets.BudgetsClient
 *  software.amazon.awssdk.services.budgets.BudgetsClientBuilder
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClient
 *  software.amazon.awssdk.services.cloudfront.CloudFrontClientBuilder
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchClient
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchClientBuilder
 *  software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient
 *  software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClientBuilder
 *  software.amazon.awssdk.services.costexplorer.CostExplorerClient
 *  software.amazon.awssdk.services.costexplorer.CostExplorerClientBuilder
 *  software.amazon.awssdk.services.scheduler.SchedulerClient
 *  software.amazon.awssdk.services.scheduler.SchedulerClientBuilder
 *  software.amazon.awssdk.services.sts.StsClient
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.impl.db.AWSClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.impl.db.GCPClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.NoopClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.GKEIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.K8sIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.impl.lcs.LcsIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import dagger.Module;
import dagger.Provides;
import io.fabric8.kubernetes.client.Client;
import io.fabric8.kubernetes.client.Config;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.fabric8.kubernetes.client.KubernetesClientBuilder;
import io.fabric8.openshift.client.OpenShiftClient;
import io.fabric8.openshift.client.OpenShiftConfigBuilder;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.budgets.BudgetsClient;
import software.amazon.awssdk.services.budgets.BudgetsClientBuilder;
import software.amazon.awssdk.services.cloudfront.CloudFrontClient;
import software.amazon.awssdk.services.cloudfront.CloudFrontClientBuilder;
import software.amazon.awssdk.services.cloudwatch.CloudWatchClient;
import software.amazon.awssdk.services.cloudwatch.CloudWatchClientBuilder;
import software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClient;
import software.amazon.awssdk.services.cloudwatchlogs.CloudWatchLogsClientBuilder;
import software.amazon.awssdk.services.costexplorer.CostExplorerClient;
import software.amazon.awssdk.services.costexplorer.CostExplorerClientBuilder;
import software.amazon.awssdk.services.scheduler.SchedulerClient;
import software.amazon.awssdk.services.scheduler.SchedulerClientBuilder;
import software.amazon.awssdk.services.sts.StsClient;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J,\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012H\u0007J\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0012H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J:\u0010\u001c\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00122\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00122\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010$\u001a\u00020%H\u0007J\b\u0010&\u001a\u00020'H\u0007J\u0010\u0010(\u001a\u00020)2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006*"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/InfraCoreModule;", "", "()V", "provideAWSCloudfrontClient", "Lsoftware/amazon/awssdk/services/cloudfront/CloudFrontClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "provideAWSSTSClient", "Lsoftware/amazon/awssdk/services/sts/StsClient;", "provideBudgetClient", "Lsoftware/amazon/awssdk/services/budgets/BudgetsClient;", "provideCloudWatchClient", "Lsoftware/amazon/awssdk/services/cloudwatch/CloudWatchClient;", "provideCloudWatchLogClient", "Lsoftware/amazon/awssdk/services/cloudwatchlogs/CloudWatchLogsClient;", "provideClusterEncryptionService", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/ClusterEncryptionService;", "awsClusterEncryptionService", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/AWSClusterEncryptionService;", "gcpClusterEncryptionService", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/GCPClusterEncryptionService;", "provideClusterSecretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "service", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/DbClusterSecretService;", "provideCostExplorerClient", "Lsoftware/amazon/awssdk/services/costexplorer/CostExplorerClient;", "provideIngressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/ingress/IngressDomainService;", "k8sClusterIngressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/K8sIngressDomainService;", "gkeIngressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/GKEIngressDomainService;", "lcsIngressDomainService", "Lcom/facebook/business/cloudbridge/infra/core/impl/lcs/LcsIngressDomainService;", "provideKubeClient", "Lio/fabric8/kubernetes/client/KubernetesClient;", "provideOpenShiftClient", "Lio/fabric8/openshift/client/OpenShiftClient;", "provideSchedulerClient", "Lsoftware/amazon/awssdk/services/scheduler/SchedulerClient;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class InfraCoreModule {
    @Provides
    @Singleton
    @Named(value="Infra Core KubeClient")
    @NotNull
    public final KubernetesClient provideKubeClient() {
        KubernetesClient kubernetesClient = new KubernetesClientBuilder().build();
        Intrinsics.checkNotNullExpressionValue((Object)kubernetesClient, (String)"build(...)");
        return kubernetesClient;
    }

    @Provides
    @Singleton
    @Named(value="Infra Core OpenShiftClient")
    @NotNull
    public final OpenShiftClient provideOpenShiftClient() {
        Client client = new KubernetesClientBuilder().withConfig((Config)new OpenShiftConfigBuilder().build()).build().adapt(OpenShiftClient.class);
        Intrinsics.checkNotNullExpressionValue((Object)client, (String)"adapt(...)");
        return (OpenShiftClient)client;
    }

    @Provides
    @Singleton
    @Named(value="Infra Core CostExplorerClient")
    @NotNull
    public final CostExplorerClient provideCostExplorerClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((CostExplorerClientBuilder)CostExplorerClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (CostExplorerClient)object;
    }

    @Provides
    @Singleton
    @Named(value="Infra Core BudgetClient")
    @NotNull
    public final BudgetsClient provideBudgetClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((BudgetsClientBuilder)BudgetsClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (BudgetsClient)object;
    }

    @Provides
    @Singleton
    @Named(value="Infra Core EventbridgeSchedulerClient")
    @NotNull
    public final SchedulerClient provideSchedulerClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((SchedulerClientBuilder)SchedulerClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (SchedulerClient)object;
    }

    @Provides
    @Singleton
    @Named(value="Infra Core AWSSTSClient")
    @NotNull
    public final StsClient provideAWSSTSClient() {
        Object object = StsClient.builder().build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (StsClient)object;
    }

    @Provides
    @Singleton
    @Named(value="Infra Core AWSCloudfrontClient")
    @NotNull
    public final CloudFrontClient provideAWSCloudfrontClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((CloudFrontClientBuilder)CloudFrontClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (CloudFrontClient)object;
    }

    @Provides
    @Singleton
    @Named(value="Infra Core CloudWatchClient")
    @NotNull
    public final CloudWatchClient provideCloudWatchClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((CloudWatchClientBuilder)CloudWatchClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (CloudWatchClient)object;
    }

    @Provides
    @Singleton
    @Named(value="Infra Core CloudWatchLogsClient")
    @NotNull
    public final CloudWatchLogsClient provideCloudWatchLogClient(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Object object = ((CloudWatchLogsClientBuilder)CloudWatchLogsClient.builder().region(Region.of((String)clusterMetadata.getClusterRegion()))).build();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"build(...)");
        return (CloudWatchLogsClient)object;
    }

    @Provides
    @NotNull
    public final IngressDomainService provideIngressDomainService(@NotNull Provider<K8sIngressDomainService> k8sClusterIngressDomainService, @NotNull Provider<GKEIngressDomainService> gkeIngressDomainService, @NotNull Provider<LcsIngressDomainService> lcsIngressDomainService, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter(k8sClusterIngressDomainService, (String)"k8sClusterIngressDomainService");
        Intrinsics.checkNotNullParameter(gkeIngressDomainService, (String)"gkeIngressDomainService");
        Intrinsics.checkNotNullParameter(lcsIngressDomainService, (String)"lcsIngressDomainService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                Object v0 = gkeIngressDomainService.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (IngressDomainService)v0;
            }
            case 2 -> {
                Object v2 = lcsIngressDomainService.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (IngressDomainService)v2;
            }
            default -> {
                Object v3 = k8sClusterIngressDomainService.get();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"get(...)");
                yield (IngressDomainService)v3;
            }
        };
    }

    @Provides
    @NotNull
    public final ClusterEncryptionService provideClusterEncryptionService(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<AWSClusterEncryptionService> awsClusterEncryptionService, @NotNull Provider<GCPClusterEncryptionService> gcpClusterEncryptionService) {
        ClusterEncryptionService clusterEncryptionService;
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(awsClusterEncryptionService, (String)"awsClusterEncryptionService");
        Intrinsics.checkNotNullParameter(gcpClusterEncryptionService, (String)"gcpClusterEncryptionService");
        if (StringsKt.isBlank((CharSequence)clusterMetadata.getClusterKeyId())) {
            clusterEncryptionService = NoopClusterEncryptionService.INSTANCE;
        } else if (clusterMetadata.getClusterType().isAws()) {
            Object object = awsClusterEncryptionService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            clusterEncryptionService = (ClusterEncryptionService)object;
        } else if (clusterMetadata.getClusterType().isGcp()) {
            Object object = gcpClusterEncryptionService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            clusterEncryptionService = (ClusterEncryptionService)object;
        } else {
            clusterEncryptionService = NoopClusterEncryptionService.INSTANCE;
        }
        return clusterEncryptionService;
    }

    @Provides
    @NotNull
    public final ClusterSecretService provideClusterSecretService(@NotNull Provider<DbClusterSecretService> service) {
        Intrinsics.checkNotNullParameter(service, (String)"service");
        Object object = service.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (ClusterSecretService)object;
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
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

