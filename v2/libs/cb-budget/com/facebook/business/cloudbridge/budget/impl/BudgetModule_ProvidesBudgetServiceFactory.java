/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.budget.impl;

import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.impl.BudgetModule;
import com.facebook.business.cloudbridge.budget.impl.NoopBudgetService;
import com.facebook.business.cloudbridge.budget.impl.aws.AWSBudgetService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class BudgetModule_ProvidesBudgetServiceFactory
implements Factory<BudgetService> {
    private final BudgetModule module;
    private final Provider<AWSBudgetService> awsBudgetServiceProvider;
    private final Provider<NoopBudgetService> noopBudgetServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public BudgetModule_ProvidesBudgetServiceFactory(BudgetModule module, Provider<AWSBudgetService> awsBudgetServiceProvider, Provider<NoopBudgetService> noopBudgetServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.awsBudgetServiceProvider = awsBudgetServiceProvider;
        this.noopBudgetServiceProvider = noopBudgetServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public BudgetService get() {
        return BudgetModule_ProvidesBudgetServiceFactory.providesBudgetService(this.module, this.awsBudgetServiceProvider, this.noopBudgetServiceProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static BudgetModule_ProvidesBudgetServiceFactory create(BudgetModule module, Provider<AWSBudgetService> awsBudgetServiceProvider, Provider<NoopBudgetService> noopBudgetServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new BudgetModule_ProvidesBudgetServiceFactory(module, awsBudgetServiceProvider, noopBudgetServiceProvider, clusterMetadataProvider);
    }

    public static BudgetService providesBudgetService(BudgetModule instance, Provider<AWSBudgetService> awsBudgetService, Provider<NoopBudgetService> noopBudgetService, ClusterMetadata clusterMetadata) {
        return (BudgetService)Preconditions.checkNotNullFromProvides((Object)instance.providesBudgetService(awsBudgetService, noopBudgetService, clusterMetadata));
    }
}

