/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.service.jwt.JWTProvider
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.SignalConfigMutations;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.SignalStatusManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.service.jwt.JWTProvider;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SignalConfigMutations_Factory
implements Factory<SignalConfigMutations> {
    private final Provider<JWTProvider> jwtProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<SignalStatusManager> signalStatusManagerProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<DataSourceManager> dataSourceManagerProvider;
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public SignalConfigMutations_Factory(Provider<JWTProvider> jwtProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<SignalStatusManager> signalStatusManagerProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.jwtProvider = jwtProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.scopesProvider = scopesProvider;
        this.signalStatusManagerProvider = signalStatusManagerProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.dataSourceManagerProvider = dataSourceManagerProvider;
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public SignalConfigMutations get() {
        return SignalConfigMutations_Factory.newInstance((JWTProvider)this.jwtProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (SignalStatusManager)this.signalStatusManagerProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (DataSourceManager)this.dataSourceManagerProvider.get(), (DataDestinationManager)this.dataDestinationManagerProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static SignalConfigMutations_Factory create(Provider<JWTProvider> jwtProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<SignalStatusManager> signalStatusManagerProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<DataSourceManager> dataSourceManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new SignalConfigMutations_Factory(jwtProvider, tenantDbDaoProvider, domainHelperProvider, scopesProvider, signalStatusManagerProvider, telemetryLoggerProvider, pipelineManagerProvider, dataSourceManagerProvider, dataDestinationManagerProvider, ahpConfigFeaturesProvider);
    }

    public static SignalConfigMutations newInstance(JWTProvider jwtProvider, TenantDbDao tenantDbDao, DomainHelper domainHelper, CloudBridgeScopes scopes, SignalStatusManager signalStatusManager, InfraTelemetryPublisher telemetryLogger, PipelineManager pipelineManager, DataSourceManager dataSourceManager, DataDestinationManager dataDestinationManager, AHPConfigFeatures ahpConfigFeatures) {
        return new SignalConfigMutations(jwtProvider, tenantDbDao, domainHelper, scopes, signalStatusManager, telemetryLogger, pipelineManager, dataSourceManager, dataDestinationManager, ahpConfigFeatures);
    }
}

