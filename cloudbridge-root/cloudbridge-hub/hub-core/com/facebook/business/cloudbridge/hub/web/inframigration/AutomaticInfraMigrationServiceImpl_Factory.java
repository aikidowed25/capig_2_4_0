/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  com.facebook.business.cloudbridge.lock.LockService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.web.inframigration.AutomaticInfraMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.lock.LockService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AutomaticInfraMigrationServiceImpl_Factory
implements Factory<AutomaticInfraMigrationServiceImpl> {
    private final Provider<InfraMigrationService> infraMigrationServiceProvider;
    private final Provider<LockService> lockServiceProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;
    private final Provider<InfraMigrationCredentialService> infraMigrationCredentialServiceProvider;
    private final Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider;
    private final Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<SolutionVersionsResolver> solutionVersionsResolverProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public AutomaticInfraMigrationServiceImpl_Factory(Provider<InfraMigrationService> infraMigrationServiceProvider, Provider<LockService> lockServiceProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<InfraMigrationCredentialService> infraMigrationCredentialServiceProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider, Provider<DomainHelper> domainHelperProvider, Provider<SolutionVersionsResolver> solutionVersionsResolverProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.infraMigrationServiceProvider = infraMigrationServiceProvider;
        this.lockServiceProvider = lockServiceProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
        this.infraMigrationCredentialServiceProvider = infraMigrationCredentialServiceProvider;
        this.infraTenantPreMigrationServiceProvider = infraTenantPreMigrationServiceProvider;
        this.headlessClientManagementServiceProvider = headlessClientManagementServiceProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.solutionVersionsResolverProvider = solutionVersionsResolverProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public AutomaticInfraMigrationServiceImpl get() {
        return AutomaticInfraMigrationServiceImpl_Factory.newInstance((InfraMigrationService)this.infraMigrationServiceProvider.get(), (LockService)this.lockServiceProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get(), (InfraMigrationCredentialService)this.infraMigrationCredentialServiceProvider.get(), (InfraTenantPreMigrationService)this.infraTenantPreMigrationServiceProvider.get(), (HeadlessClientManagementService)this.headlessClientManagementServiceProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (SolutionVersionsResolver)this.solutionVersionsResolverProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static AutomaticInfraMigrationServiceImpl_Factory create(Provider<InfraMigrationService> infraMigrationServiceProvider, Provider<LockService> lockServiceProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<InfraMigrationCredentialService> infraMigrationCredentialServiceProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider, Provider<DomainHelper> domainHelperProvider, Provider<SolutionVersionsResolver> solutionVersionsResolverProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new AutomaticInfraMigrationServiceImpl_Factory(infraMigrationServiceProvider, lockServiceProvider, infraMigrationConfigDbDaoProvider, infraMigrationCredentialServiceProvider, infraTenantPreMigrationServiceProvider, headlessClientManagementServiceProvider, domainHelperProvider, solutionVersionsResolverProvider, ahpConfigFeaturesProvider);
    }

    public static AutomaticInfraMigrationServiceImpl newInstance(InfraMigrationService infraMigrationService, LockService lockService, InfraMigrationConfigDbDao infraMigrationConfigDbDao, InfraMigrationCredentialService infraMigrationCredentialService, InfraTenantPreMigrationService infraTenantPreMigrationService, HeadlessClientManagementService headlessClientManagementService, DomainHelper domainHelper, SolutionVersionsResolver solutionVersionsResolver, AHPConfigFeatures ahpConfigFeatures) {
        return new AutomaticInfraMigrationServiceImpl(infraMigrationService, lockService, infraMigrationConfigDbDao, infraMigrationCredentialService, infraTenantPreMigrationService, headlessClientManagementService, domainHelper, solutionVersionsResolver, ahpConfigFeatures);
    }
}

