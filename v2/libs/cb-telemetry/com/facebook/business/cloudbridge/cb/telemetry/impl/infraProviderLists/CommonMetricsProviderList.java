/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.AddonSolutionsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.AutomaticSoftwareUpdateEnabledMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.CloudflareMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.ClusterInsightProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.CostMetricProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.DomainMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.FeatureFlagsEnabledProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.FeatureMigrationProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.HostUrlMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.OnboardMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.QueueMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.SMTPMetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.ScalingConfigProvider;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001Bo\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\u0002\u0010\u001cJ\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eR\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/infraProviderLists/CommonMetricsProviderList;", "", "hostUrlMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/HostUrlMetricsProvider;", "onboardMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/OnboardMetricsProvider;", "automaticSoftwareUpdateEnabledMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/AutomaticSoftwareUpdateEnabledMetricsProvider;", "clusterInsightProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/ClusterInsightProvider;", "cloudflareMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/CloudflareMetricsProvider;", "domainMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/DomainMetricsProvider;", "costMetricProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/CostMetricProvider;", "scalingConfigProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/ScalingConfigProvider;", "smtpMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/SMTPMetricsProvider;", "queueMetricsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/QueueMetricsProvider;", "featureFlagsEnabledProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/FeatureFlagsEnabledProvider;", "addonSolutionsProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/AddonSolutionsProvider;", "featureMigrationProvider", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/FeatureMigrationProvider;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/HostUrlMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/OnboardMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/AutomaticSoftwareUpdateEnabledMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/ClusterInsightProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/CloudflareMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/DomainMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/CostMetricProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/ScalingConfigProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/SMTPMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/QueueMetricsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/FeatureFlagsEnabledProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/AddonSolutionsProvider;Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/FeatureMigrationProvider;)V", "getProviders", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class CommonMetricsProviderList {
    @NotNull
    private final HostUrlMetricsProvider hostUrlMetricsProvider;
    @NotNull
    private final OnboardMetricsProvider onboardMetricsProvider;
    @NotNull
    private final AutomaticSoftwareUpdateEnabledMetricsProvider automaticSoftwareUpdateEnabledMetricsProvider;
    @NotNull
    private final ClusterInsightProvider clusterInsightProvider;
    @NotNull
    private final CloudflareMetricsProvider cloudflareMetricsProvider;
    @NotNull
    private final DomainMetricsProvider domainMetricsProvider;
    @NotNull
    private final CostMetricProvider costMetricProvider;
    @NotNull
    private final ScalingConfigProvider scalingConfigProvider;
    @NotNull
    private final SMTPMetricsProvider smtpMetricsProvider;
    @NotNull
    private final QueueMetricsProvider queueMetricsProvider;
    @NotNull
    private final FeatureFlagsEnabledProvider featureFlagsEnabledProvider;
    @NotNull
    private final AddonSolutionsProvider addonSolutionsProvider;
    @NotNull
    private final FeatureMigrationProvider featureMigrationProvider;

    @Inject
    public CommonMetricsProviderList(@NotNull HostUrlMetricsProvider hostUrlMetricsProvider, @NotNull OnboardMetricsProvider onboardMetricsProvider, @NotNull AutomaticSoftwareUpdateEnabledMetricsProvider automaticSoftwareUpdateEnabledMetricsProvider, @NotNull ClusterInsightProvider clusterInsightProvider, @NotNull CloudflareMetricsProvider cloudflareMetricsProvider, @NotNull DomainMetricsProvider domainMetricsProvider, @NotNull CostMetricProvider costMetricProvider, @NotNull ScalingConfigProvider scalingConfigProvider, @NotNull SMTPMetricsProvider smtpMetricsProvider, @NotNull QueueMetricsProvider queueMetricsProvider, @NotNull FeatureFlagsEnabledProvider featureFlagsEnabledProvider, @NotNull AddonSolutionsProvider addonSolutionsProvider, @NotNull FeatureMigrationProvider featureMigrationProvider) {
        Intrinsics.checkNotNullParameter((Object)hostUrlMetricsProvider, (String)"hostUrlMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)onboardMetricsProvider, (String)"onboardMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)automaticSoftwareUpdateEnabledMetricsProvider, (String)"automaticSoftwareUpdateEnabledMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)clusterInsightProvider, (String)"clusterInsightProvider");
        Intrinsics.checkNotNullParameter((Object)cloudflareMetricsProvider, (String)"cloudflareMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)domainMetricsProvider, (String)"domainMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)costMetricProvider, (String)"costMetricProvider");
        Intrinsics.checkNotNullParameter((Object)scalingConfigProvider, (String)"scalingConfigProvider");
        Intrinsics.checkNotNullParameter((Object)smtpMetricsProvider, (String)"smtpMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)queueMetricsProvider, (String)"queueMetricsProvider");
        Intrinsics.checkNotNullParameter((Object)featureFlagsEnabledProvider, (String)"featureFlagsEnabledProvider");
        Intrinsics.checkNotNullParameter((Object)addonSolutionsProvider, (String)"addonSolutionsProvider");
        Intrinsics.checkNotNullParameter((Object)featureMigrationProvider, (String)"featureMigrationProvider");
        this.hostUrlMetricsProvider = hostUrlMetricsProvider;
        this.onboardMetricsProvider = onboardMetricsProvider;
        this.automaticSoftwareUpdateEnabledMetricsProvider = automaticSoftwareUpdateEnabledMetricsProvider;
        this.clusterInsightProvider = clusterInsightProvider;
        this.cloudflareMetricsProvider = cloudflareMetricsProvider;
        this.domainMetricsProvider = domainMetricsProvider;
        this.costMetricProvider = costMetricProvider;
        this.scalingConfigProvider = scalingConfigProvider;
        this.smtpMetricsProvider = smtpMetricsProvider;
        this.queueMetricsProvider = queueMetricsProvider;
        this.featureFlagsEnabledProvider = featureFlagsEnabledProvider;
        this.addonSolutionsProvider = addonSolutionsProvider;
        this.featureMigrationProvider = featureMigrationProvider;
    }

    @NotNull
    public final List<MetricsProvider> getProviders() {
        Object[] objectArray = new MetricsProvider[]{this.hostUrlMetricsProvider, this.onboardMetricsProvider, this.automaticSoftwareUpdateEnabledMetricsProvider, this.clusterInsightProvider, this.cloudflareMetricsProvider, this.domainMetricsProvider, this.costMetricProvider, this.scalingConfigProvider, this.smtpMetricsProvider, this.queueMetricsProvider, this.featureFlagsEnabledProvider, this.addonSolutionsProvider, this.featureMigrationProvider};
        return CollectionsKt.listOf((Object[])objectArray);
    }
}

