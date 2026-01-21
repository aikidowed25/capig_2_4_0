/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.PartnerQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerQuery_Factory
implements Factory<PartnerQuery> {
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<SMTPEmailService> smtpEmailServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public PartnerQuery_Factory(Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider, Provider<AuthzEngine> authzEngineProvider, Provider<ConfigDao> configDaoProvider, Provider<SMTPEmailService> smtpEmailServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.tenantManagerProvider = tenantManagerProvider;
        this.userManagerProvider = userManagerProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.configDaoProvider = configDaoProvider;
        this.smtpEmailServiceProvider = smtpEmailServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.partnerUsageDbDaoProvider = partnerUsageDbDaoProvider;
        this.scopesProvider = scopesProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.flagsProvider = flagsProvider;
    }

    public PartnerQuery get() {
        return PartnerQuery_Factory.newInstance((TenantManager)this.tenantManagerProvider.get(), (UserManager)this.userManagerProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (ConfigDao)this.configDaoProvider.get(), (SMTPEmailService)this.smtpEmailServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (PartnerUsageDbDao)this.partnerUsageDbDaoProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static PartnerQuery_Factory create(Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider, Provider<AuthzEngine> authzEngineProvider, Provider<ConfigDao> configDaoProvider, Provider<SMTPEmailService> smtpEmailServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<PartnerUsageDbDao> partnerUsageDbDaoProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new PartnerQuery_Factory(tenantManagerProvider, userManagerProvider, authzEngineProvider, configDaoProvider, smtpEmailServiceProvider, clusterMetadataProvider, partnerUsageDbDaoProvider, scopesProvider, ahpConfigFeaturesProvider, flagsProvider);
    }

    public static PartnerQuery newInstance(TenantManager tenantManager, UserManager userManager, AuthzEngine authzEngine, ConfigDao configDao, SMTPEmailService smtpEmailService, ClusterMetadata clusterMetadata, PartnerUsageDbDao partnerUsageDbDao, CloudBridgeScopes scopes, AHPConfigFeatures ahpConfigFeatures, CloudbridgeFlags flags) {
        return new PartnerQuery(tenantManager, userManager, authzEngine, configDao, smtpEmailService, clusterMetadata, partnerUsageDbDao, scopes, ahpConfigFeatures, flags);
    }
}

