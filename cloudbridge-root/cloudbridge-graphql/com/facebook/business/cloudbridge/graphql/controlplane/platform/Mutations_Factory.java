/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.MetricMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.DownloadSystemLogsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.FileEventSourceMutator
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.IngressDomainMutation
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.PartnerMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.SignalsGatewayInstanceMutation
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.SolutionsVersionsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.account.AutomaticSystemOptimizationsMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.account.UserMutations
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.costmanagement.CostManagementMutation
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.scheduler.ChangeSchedulerTaskFrequencyMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.MetricMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.CertMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.InfraMigrationDataMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.Mutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.DownloadSystemLogsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.FileEventSourceMutator;
import com.facebook.business.cloudbridge.hub.graphql.mutators.IngressDomainMutation;
import com.facebook.business.cloudbridge.hub.graphql.mutators.PartnerMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.SignalsGatewayInstanceMutation;
import com.facebook.business.cloudbridge.hub.graphql.mutators.SolutionsVersionsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.AutomaticSystemOptimizationsMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.UserMutations;
import com.facebook.business.cloudbridge.hub.graphql.mutators.costmanagement.CostManagementMutation;
import com.facebook.business.cloudbridge.hub.graphql.mutators.scheduler.ChangeSchedulerTaskFrequencyMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class Mutations_Factory
implements Factory<Mutations> {
    private final Provider<SolutionsVersionsMutations> solutionsVersionsMutationsProvider;
    private final Provider<PartnerMutations> partnerMutationsProvider;
    private final Provider<TenantMutations> tenantMutationsProvider;
    private final Provider<UserMutations> userMutationsProvider;
    private final Provider<CertMutations> certMutationsProvider;
    private final Provider<AutomaticSystemOptimizationsMutations> automaticSystemOptimizationsMutationsProvider;
    private final Provider<InfraMigrationDataMutations> infraMigrationDataMutationsProvider;
    private final Provider<DownloadSystemLogsMutations> downloadSystemLogsMutationsProvider;
    private final Provider<MetricMutations> metricMutationsProvider;
    private final Provider<IngressDomainMutation> ingressDomainMutationProvider;
    private final Provider<FileEventSourceMutator> fileEventSourceMutatorProvider;
    private final Provider<SignalsGatewayInstanceMutation> signalsGatewayInstanceMutationProvider;
    private final Provider<CostManagementMutation> costManagementMutationsProvider;
    private final Provider<ChangeSchedulerTaskFrequencyMutations> changeSchedulerTaskFrequencyMutationsProvider;

    public Mutations_Factory(Provider<SolutionsVersionsMutations> solutionsVersionsMutationsProvider, Provider<PartnerMutations> partnerMutationsProvider, Provider<TenantMutations> tenantMutationsProvider, Provider<UserMutations> userMutationsProvider, Provider<CertMutations> certMutationsProvider, Provider<AutomaticSystemOptimizationsMutations> automaticSystemOptimizationsMutationsProvider, Provider<InfraMigrationDataMutations> infraMigrationDataMutationsProvider, Provider<DownloadSystemLogsMutations> downloadSystemLogsMutationsProvider, Provider<MetricMutations> metricMutationsProvider, Provider<IngressDomainMutation> ingressDomainMutationProvider, Provider<FileEventSourceMutator> fileEventSourceMutatorProvider, Provider<SignalsGatewayInstanceMutation> signalsGatewayInstanceMutationProvider, Provider<CostManagementMutation> costManagementMutationsProvider, Provider<ChangeSchedulerTaskFrequencyMutations> changeSchedulerTaskFrequencyMutationsProvider) {
        this.solutionsVersionsMutationsProvider = solutionsVersionsMutationsProvider;
        this.partnerMutationsProvider = partnerMutationsProvider;
        this.tenantMutationsProvider = tenantMutationsProvider;
        this.userMutationsProvider = userMutationsProvider;
        this.certMutationsProvider = certMutationsProvider;
        this.automaticSystemOptimizationsMutationsProvider = automaticSystemOptimizationsMutationsProvider;
        this.infraMigrationDataMutationsProvider = infraMigrationDataMutationsProvider;
        this.downloadSystemLogsMutationsProvider = downloadSystemLogsMutationsProvider;
        this.metricMutationsProvider = metricMutationsProvider;
        this.ingressDomainMutationProvider = ingressDomainMutationProvider;
        this.fileEventSourceMutatorProvider = fileEventSourceMutatorProvider;
        this.signalsGatewayInstanceMutationProvider = signalsGatewayInstanceMutationProvider;
        this.costManagementMutationsProvider = costManagementMutationsProvider;
        this.changeSchedulerTaskFrequencyMutationsProvider = changeSchedulerTaskFrequencyMutationsProvider;
    }

    public Mutations get() {
        return Mutations_Factory.newInstance((SolutionsVersionsMutations)this.solutionsVersionsMutationsProvider.get(), (PartnerMutations)this.partnerMutationsProvider.get(), (TenantMutations)this.tenantMutationsProvider.get(), (UserMutations)this.userMutationsProvider.get(), (CertMutations)this.certMutationsProvider.get(), (AutomaticSystemOptimizationsMutations)this.automaticSystemOptimizationsMutationsProvider.get(), (InfraMigrationDataMutations)this.infraMigrationDataMutationsProvider.get(), (DownloadSystemLogsMutations)this.downloadSystemLogsMutationsProvider.get(), (MetricMutations)this.metricMutationsProvider.get(), (IngressDomainMutation)this.ingressDomainMutationProvider.get(), (FileEventSourceMutator)this.fileEventSourceMutatorProvider.get(), (SignalsGatewayInstanceMutation)this.signalsGatewayInstanceMutationProvider.get(), (CostManagementMutation)this.costManagementMutationsProvider.get(), (ChangeSchedulerTaskFrequencyMutations)this.changeSchedulerTaskFrequencyMutationsProvider.get());
    }

    public static Mutations_Factory create(Provider<SolutionsVersionsMutations> solutionsVersionsMutationsProvider, Provider<PartnerMutations> partnerMutationsProvider, Provider<TenantMutations> tenantMutationsProvider, Provider<UserMutations> userMutationsProvider, Provider<CertMutations> certMutationsProvider, Provider<AutomaticSystemOptimizationsMutations> automaticSystemOptimizationsMutationsProvider, Provider<InfraMigrationDataMutations> infraMigrationDataMutationsProvider, Provider<DownloadSystemLogsMutations> downloadSystemLogsMutationsProvider, Provider<MetricMutations> metricMutationsProvider, Provider<IngressDomainMutation> ingressDomainMutationProvider, Provider<FileEventSourceMutator> fileEventSourceMutatorProvider, Provider<SignalsGatewayInstanceMutation> signalsGatewayInstanceMutationProvider, Provider<CostManagementMutation> costManagementMutationsProvider, Provider<ChangeSchedulerTaskFrequencyMutations> changeSchedulerTaskFrequencyMutationsProvider) {
        return new Mutations_Factory(solutionsVersionsMutationsProvider, partnerMutationsProvider, tenantMutationsProvider, userMutationsProvider, certMutationsProvider, automaticSystemOptimizationsMutationsProvider, infraMigrationDataMutationsProvider, downloadSystemLogsMutationsProvider, metricMutationsProvider, ingressDomainMutationProvider, fileEventSourceMutatorProvider, signalsGatewayInstanceMutationProvider, costManagementMutationsProvider, changeSchedulerTaskFrequencyMutationsProvider);
    }

    public static Mutations newInstance(SolutionsVersionsMutations solutionsVersionsMutations, PartnerMutations partnerMutations, TenantMutations tenantMutations, UserMutations userMutations, CertMutations certMutations, AutomaticSystemOptimizationsMutations automaticSystemOptimizationsMutations, InfraMigrationDataMutations infraMigrationDataMutations, DownloadSystemLogsMutations downloadSystemLogsMutations, MetricMutations metricMutations, IngressDomainMutation ingressDomainMutation, FileEventSourceMutator fileEventSourceMutator, SignalsGatewayInstanceMutation signalsGatewayInstanceMutation, CostManagementMutation costManagementMutations, ChangeSchedulerTaskFrequencyMutations changeSchedulerTaskFrequencyMutations) {
        return new Mutations(solutionsVersionsMutations, partnerMutations, tenantMutations, userMutations, certMutations, automaticSystemOptimizationsMutations, infraMigrationDataMutations, downloadSystemLogsMutations, metricMutations, ingressDomainMutation, fileEventSourceMutator, signalsGatewayInstanceMutation, costManagementMutations, changeSchedulerTaskFrequencyMutations);
    }
}

