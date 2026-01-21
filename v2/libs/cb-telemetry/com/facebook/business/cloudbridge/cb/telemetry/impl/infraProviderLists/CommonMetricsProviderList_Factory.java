/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists;

import com.facebook.business.cloudbridge.cb.telemetry.impl.infraProviderLists.CommonMetricsProviderList;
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
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CommonMetricsProviderList_Factory
implements Factory<CommonMetricsProviderList> {
    private final Provider<HostUrlMetricsProvider> hostUrlMetricsProvider;
    private final Provider<OnboardMetricsProvider> onboardMetricsProvider;
    private final Provider<AutomaticSoftwareUpdateEnabledMetricsProvider> automaticSoftwareUpdateEnabledMetricsProvider;
    private final Provider<ClusterInsightProvider> clusterInsightProvider;
    private final Provider<CloudflareMetricsProvider> cloudflareMetricsProvider;
    private final Provider<DomainMetricsProvider> domainMetricsProvider;
    private final Provider<CostMetricProvider> costMetricProvider;
    private final Provider<ScalingConfigProvider> scalingConfigProvider;
    private final Provider<SMTPMetricsProvider> smtpMetricsProvider;
    private final Provider<QueueMetricsProvider> queueMetricsProvider;
    private final Provider<FeatureFlagsEnabledProvider> featureFlagsEnabledProvider;
    private final Provider<AddonSolutionsProvider> addonSolutionsProvider;
    private final Provider<FeatureMigrationProvider> featureMigrationProvider;

    public CommonMetricsProviderList_Factory(Provider<HostUrlMetricsProvider> hostUrlMetricsProvider, Provider<OnboardMetricsProvider> onboardMetricsProvider, Provider<AutomaticSoftwareUpdateEnabledMetricsProvider> automaticSoftwareUpdateEnabledMetricsProvider, Provider<ClusterInsightProvider> clusterInsightProvider, Provider<CloudflareMetricsProvider> cloudflareMetricsProvider, Provider<DomainMetricsProvider> domainMetricsProvider, Provider<CostMetricProvider> costMetricProvider, Provider<ScalingConfigProvider> scalingConfigProvider, Provider<SMTPMetricsProvider> smtpMetricsProvider, Provider<QueueMetricsProvider> queueMetricsProvider, Provider<FeatureFlagsEnabledProvider> featureFlagsEnabledProvider, Provider<AddonSolutionsProvider> addonSolutionsProvider, Provider<FeatureMigrationProvider> featureMigrationProvider) {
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

    public CommonMetricsProviderList get() {
        return CommonMetricsProviderList_Factory.newInstance((HostUrlMetricsProvider)this.hostUrlMetricsProvider.get(), (OnboardMetricsProvider)this.onboardMetricsProvider.get(), (AutomaticSoftwareUpdateEnabledMetricsProvider)this.automaticSoftwareUpdateEnabledMetricsProvider.get(), (ClusterInsightProvider)this.clusterInsightProvider.get(), (CloudflareMetricsProvider)this.cloudflareMetricsProvider.get(), (DomainMetricsProvider)this.domainMetricsProvider.get(), (CostMetricProvider)this.costMetricProvider.get(), (ScalingConfigProvider)this.scalingConfigProvider.get(), (SMTPMetricsProvider)this.smtpMetricsProvider.get(), (QueueMetricsProvider)this.queueMetricsProvider.get(), (FeatureFlagsEnabledProvider)this.featureFlagsEnabledProvider.get(), (AddonSolutionsProvider)this.addonSolutionsProvider.get(), (FeatureMigrationProvider)this.featureMigrationProvider.get());
    }

    public static CommonMetricsProviderList_Factory create(Provider<HostUrlMetricsProvider> hostUrlMetricsProvider, Provider<OnboardMetricsProvider> onboardMetricsProvider, Provider<AutomaticSoftwareUpdateEnabledMetricsProvider> automaticSoftwareUpdateEnabledMetricsProvider, Provider<ClusterInsightProvider> clusterInsightProvider, Provider<CloudflareMetricsProvider> cloudflareMetricsProvider, Provider<DomainMetricsProvider> domainMetricsProvider, Provider<CostMetricProvider> costMetricProvider, Provider<ScalingConfigProvider> scalingConfigProvider, Provider<SMTPMetricsProvider> smtpMetricsProvider, Provider<QueueMetricsProvider> queueMetricsProvider, Provider<FeatureFlagsEnabledProvider> featureFlagsEnabledProvider, Provider<AddonSolutionsProvider> addonSolutionsProvider, Provider<FeatureMigrationProvider> featureMigrationProvider) {
        return new CommonMetricsProviderList_Factory(hostUrlMetricsProvider, onboardMetricsProvider, automaticSoftwareUpdateEnabledMetricsProvider, clusterInsightProvider, cloudflareMetricsProvider, domainMetricsProvider, costMetricProvider, scalingConfigProvider, smtpMetricsProvider, queueMetricsProvider, featureFlagsEnabledProvider, addonSolutionsProvider, featureMigrationProvider);
    }

    public static CommonMetricsProviderList newInstance(HostUrlMetricsProvider hostUrlMetricsProvider, OnboardMetricsProvider onboardMetricsProvider, AutomaticSoftwareUpdateEnabledMetricsProvider automaticSoftwareUpdateEnabledMetricsProvider, ClusterInsightProvider clusterInsightProvider, CloudflareMetricsProvider cloudflareMetricsProvider, DomainMetricsProvider domainMetricsProvider, CostMetricProvider costMetricProvider, ScalingConfigProvider scalingConfigProvider, SMTPMetricsProvider smtpMetricsProvider, QueueMetricsProvider queueMetricsProvider, FeatureFlagsEnabledProvider featureFlagsEnabledProvider, AddonSolutionsProvider addonSolutionsProvider, FeatureMigrationProvider featureMigrationProvider) {
        return new CommonMetricsProviderList(hostUrlMetricsProvider, onboardMetricsProvider, automaticSoftwareUpdateEnabledMetricsProvider, clusterInsightProvider, cloudflareMetricsProvider, domainMetricsProvider, costMetricProvider, scalingConfigProvider, smtpMetricsProvider, queueMetricsProvider, featureFlagsEnabledProvider, addonSolutionsProvider, featureMigrationProvider);
    }
}

