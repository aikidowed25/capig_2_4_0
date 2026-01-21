/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.cloudbridge.plugin.PluginStatusManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareApiTokenUpdater;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareZoneIdRefresher;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainUpdater;
import com.facebook.business.cloudbridge.hub.graphql.mutators.PartnerMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.dataPipelineBasedScale.DataPipelineBasedAutoscaleLimitsMutator;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.eventBasedScale.EventBasedAutoscaleLimitsMutator;
import com.facebook.business.cloudbridge.hub.graphql.mutators.autoscalelimits.nodeBasedScale.NodeBasedAutoscaleLimitsMutator;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.cloudbridge.plugin.PluginStatusManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerMutations_Factory
implements Factory<PartnerMutations> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<SMTPEmailService> smtpEmailServiceProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<NodeBasedAutoscaleLimitsMutator> nodeBasedAutoscaleLimitsMutatorProvider;
    private final Provider<EventBasedAutoscaleLimitsMutator> updateEventBasedAutoscaleLimitsProvider;
    private final Provider<DataPipelineBasedAutoscaleLimitsMutator> updateDataPipelineBasedAutoscaleLimitsProvider;
    private final Provider<CloudflareApiTokenUpdater> cloudflareApiTokenUpdaterProvider;
    private final Provider<CloudflareZoneIdRefresher> cloudflareZoneIdRefresherProvider;
    private final Provider<DomainUpdater> domainUpdaterProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<PluginStatusManager> pluginStatusManagerProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;
    private final Provider<OpenBridgeClient> openBridgeClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public PartnerMutations_Factory(Provider<ConfigDao> configDaoProvider, Provider<UserManager> userManagerProvider, Provider<SMTPEmailService> smtpEmailServiceProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<NodeBasedAutoscaleLimitsMutator> nodeBasedAutoscaleLimitsMutatorProvider, Provider<EventBasedAutoscaleLimitsMutator> updateEventBasedAutoscaleLimitsProvider, Provider<DataPipelineBasedAutoscaleLimitsMutator> updateDataPipelineBasedAutoscaleLimitsProvider, Provider<CloudflareApiTokenUpdater> cloudflareApiTokenUpdaterProvider, Provider<CloudflareZoneIdRefresher> cloudflareZoneIdRefresherProvider, Provider<DomainUpdater> domainUpdaterProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<PluginStatusManager> pluginStatusManagerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider) {
        this.configDaoProvider = configDaoProvider;
        this.userManagerProvider = userManagerProvider;
        this.smtpEmailServiceProvider = smtpEmailServiceProvider;
        this.scopesProvider = scopesProvider;
        this.nodeBasedAutoscaleLimitsMutatorProvider = nodeBasedAutoscaleLimitsMutatorProvider;
        this.updateEventBasedAutoscaleLimitsProvider = updateEventBasedAutoscaleLimitsProvider;
        this.updateDataPipelineBasedAutoscaleLimitsProvider = updateDataPipelineBasedAutoscaleLimitsProvider;
        this.cloudflareApiTokenUpdaterProvider = cloudflareApiTokenUpdaterProvider;
        this.cloudflareZoneIdRefresherProvider = cloudflareZoneIdRefresherProvider;
        this.domainUpdaterProvider = domainUpdaterProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.pluginStatusManagerProvider = pluginStatusManagerProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.openBridgeClientProvider = openBridgeClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public PartnerMutations get() {
        return PartnerMutations_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (UserManager)this.userManagerProvider.get(), (SMTPEmailService)this.smtpEmailServiceProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (NodeBasedAutoscaleLimitsMutator)this.nodeBasedAutoscaleLimitsMutatorProvider.get(), (EventBasedAutoscaleLimitsMutator)this.updateEventBasedAutoscaleLimitsProvider.get(), (DataPipelineBasedAutoscaleLimitsMutator)this.updateDataPipelineBasedAutoscaleLimitsProvider.get(), (CloudflareApiTokenUpdater)this.cloudflareApiTokenUpdaterProvider.get(), (CloudflareZoneIdRefresher)this.cloudflareZoneIdRefresherProvider.get(), (DomainUpdater)this.domainUpdaterProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (PluginStatusManager)this.pluginStatusManagerProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get(), (OpenBridgeClient)this.openBridgeClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static PartnerMutations_Factory create(Provider<ConfigDao> configDaoProvider, Provider<UserManager> userManagerProvider, Provider<SMTPEmailService> smtpEmailServiceProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<NodeBasedAutoscaleLimitsMutator> nodeBasedAutoscaleLimitsMutatorProvider, Provider<EventBasedAutoscaleLimitsMutator> updateEventBasedAutoscaleLimitsProvider, Provider<DataPipelineBasedAutoscaleLimitsMutator> updateDataPipelineBasedAutoscaleLimitsProvider, Provider<CloudflareApiTokenUpdater> cloudflareApiTokenUpdaterProvider, Provider<CloudflareZoneIdRefresher> cloudflareZoneIdRefresherProvider, Provider<DomainUpdater> domainUpdaterProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<PluginStatusManager> pluginStatusManagerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider) {
        return new PartnerMutations_Factory(configDaoProvider, userManagerProvider, smtpEmailServiceProvider, scopesProvider, nodeBasedAutoscaleLimitsMutatorProvider, updateEventBasedAutoscaleLimitsProvider, updateDataPipelineBasedAutoscaleLimitsProvider, cloudflareApiTokenUpdaterProvider, cloudflareZoneIdRefresherProvider, domainUpdaterProvider, ahpConfigFeaturesProvider, pluginStatusManagerProvider, tenantDbDaoProvider, dataDestinationDbDaoProvider, openBridgeClientProvider, clusterMetadataProvider, domainHelperProvider);
    }

    public static PartnerMutations newInstance(ConfigDao configDao, UserManager userManager, SMTPEmailService smtpEmailService, CloudBridgeScopes scopes, NodeBasedAutoscaleLimitsMutator nodeBasedAutoscaleLimitsMutator, EventBasedAutoscaleLimitsMutator updateEventBasedAutoscaleLimits2, DataPipelineBasedAutoscaleLimitsMutator updateDataPipelineBasedAutoscaleLimits2, CloudflareApiTokenUpdater cloudflareApiTokenUpdater, CloudflareZoneIdRefresher cloudflareZoneIdRefresher, DomainUpdater domainUpdater, AHPConfigFeatures ahpConfigFeatures, PluginStatusManager pluginStatusManager, TenantDbDao tenantDbDao, DataDestinationDbDao dataDestinationDbDao, OpenBridgeClient openBridgeClient, ClusterMetadata clusterMetadata, DomainHelper domainHelper) {
        return new PartnerMutations(configDao, userManager, smtpEmailService, scopes, nodeBasedAutoscaleLimitsMutator, updateEventBasedAutoscaleLimits2, updateDataPipelineBasedAutoscaleLimits2, cloudflareApiTokenUpdater, cloudflareZoneIdRefresher, domainUpdater, ahpConfigFeatures, pluginStatusManager, tenantDbDao, dataDestinationDbDao, openBridgeClient, clusterMetadata, domainHelper);
    }
}

