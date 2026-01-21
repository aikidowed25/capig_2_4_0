/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.budgets.BudgetsClient
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.budgets.BudgetsClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class InfraCoreModule_ProvideBudgetClientFactory
implements Factory<BudgetsClient> {
    private final InfraCoreModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public InfraCoreModule_ProvideBudgetClientFactory(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public BudgetsClient get() {
        return InfraCoreModule_ProvideBudgetClientFactory.provideBudgetClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static InfraCoreModule_ProvideBudgetClientFactory create(InfraCoreModule module, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new InfraCoreModule_ProvideBudgetClientFactory(module, clusterMetadataProvider);
    }

    public static BudgetsClient provideBudgetClient(InfraCoreModule instance, ClusterMetadata clusterMetadata) {
        return (BudgetsClient)Preconditions.checkNotNullFromProvides((Object)instance.provideBudgetClient(clusterMetadata));
    }
}

