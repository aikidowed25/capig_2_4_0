/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.CSRFHandlerProvider;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RedirectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RejectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class AccountAuthHandlers_Factory
implements Factory<AccountAuthHandlers> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<String> appSecretProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider;
    private final Provider<RejectingPartnerConsentHandler> rejectingPartnerConsentHandlerProvider;
    private final Provider<RedirectingPartnerConsentHandler> redirectingPartnerConsentHandlerProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<ClusterSecretService> clusterSecretServiceProvider;
    private final Provider<CSRFHandlerProvider> csrfHandlerProvider;
    private final Provider<ClusterDataService> clusterDataServiceProvider;

    public AccountAuthHandlers_Factory(Provider<Vertx> vertxProvider, Provider<String> appSecretProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider, Provider<RejectingPartnerConsentHandler> rejectingPartnerConsentHandlerProvider, Provider<RedirectingPartnerConsentHandler> redirectingPartnerConsentHandlerProvider, Provider<AuthzEngine> authzEngineProvider, Provider<ConfigDao> configDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<ClusterSecretService> clusterSecretServiceProvider, Provider<CSRFHandlerProvider> csrfHandlerProvider, Provider<ClusterDataService> clusterDataServiceProvider) {
        this.vertxProvider = vertxProvider;
        this.appSecretProvider = appSecretProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.headlessClientManagementServiceProvider = headlessClientManagementServiceProvider;
        this.rejectingPartnerConsentHandlerProvider = rejectingPartnerConsentHandlerProvider;
        this.redirectingPartnerConsentHandlerProvider = redirectingPartnerConsentHandlerProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.configDaoProvider = configDaoProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.clusterSecretServiceProvider = clusterSecretServiceProvider;
        this.csrfHandlerProvider = csrfHandlerProvider;
        this.clusterDataServiceProvider = clusterDataServiceProvider;
    }

    public AccountAuthHandlers get() {
        return AccountAuthHandlers_Factory.newInstance((Vertx)this.vertxProvider.get(), (String)this.appSecretProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (HeadlessClientManagementService)this.headlessClientManagementServiceProvider.get(), (RejectingPartnerConsentHandler)((Object)this.rejectingPartnerConsentHandlerProvider.get()), (RedirectingPartnerConsentHandler)((Object)this.redirectingPartnerConsentHandlerProvider.get()), (AuthzEngine)this.authzEngineProvider.get(), (ConfigDao)this.configDaoProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (ClusterSecretService)this.clusterSecretServiceProvider.get(), (CSRFHandlerProvider)this.csrfHandlerProvider.get(), (ClusterDataService)this.clusterDataServiceProvider.get());
    }

    public static AccountAuthHandlers_Factory create(Provider<Vertx> vertxProvider, Provider<String> appSecretProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider, Provider<RejectingPartnerConsentHandler> rejectingPartnerConsentHandlerProvider, Provider<RedirectingPartnerConsentHandler> redirectingPartnerConsentHandlerProvider, Provider<AuthzEngine> authzEngineProvider, Provider<ConfigDao> configDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<ClusterSecretService> clusterSecretServiceProvider, Provider<CSRFHandlerProvider> csrfHandlerProvider, Provider<ClusterDataService> clusterDataServiceProvider) {
        return new AccountAuthHandlers_Factory(vertxProvider, appSecretProvider, clusterMetadataProvider, headlessClientManagementServiceProvider, rejectingPartnerConsentHandlerProvider, redirectingPartnerConsentHandlerProvider, authzEngineProvider, configDaoProvider, ahpConfigFeaturesProvider, clusterSecretServiceProvider, csrfHandlerProvider, clusterDataServiceProvider);
    }

    public static AccountAuthHandlers newInstance(Vertx vertx, String appSecret, ClusterMetadata clusterMetadata, HeadlessClientManagementService headlessClientManagementService, RejectingPartnerConsentHandler rejectingPartnerConsentHandler, RedirectingPartnerConsentHandler redirectingPartnerConsentHandler, AuthzEngine authzEngine, ConfigDao configDao, AHPConfigFeatures ahpConfigFeatures, ClusterSecretService clusterSecretService, CSRFHandlerProvider csrfHandlerProvider, ClusterDataService clusterDataService) {
        return new AccountAuthHandlers(vertx, appSecret, clusterMetadata, headlessClientManagementService, rejectingPartnerConsentHandler, redirectingPartnerConsentHandler, authzEngine, configDao, ahpConfigFeatures, clusterSecretService, csrfHandlerProvider, clusterDataService);
    }
}

