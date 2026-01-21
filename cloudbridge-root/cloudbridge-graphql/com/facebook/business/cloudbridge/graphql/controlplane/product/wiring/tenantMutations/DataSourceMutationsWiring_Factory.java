/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AHSDKDataSourceConfigMutations
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataSourceMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AHSDKDataSourceConfigMutations;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataSourceMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.DataSourceMutationsWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DataSourceMutationsWiring_Factory
implements Factory<DataSourceMutationsWiring> {
    private final Provider<DataSourceMutations> dataSourceMutationsProvider;
    private final Provider<AHSDKDataSourceConfigMutations> ahSDKDataSourceConfigMutationsProvider;

    public DataSourceMutationsWiring_Factory(Provider<DataSourceMutations> dataSourceMutationsProvider, Provider<AHSDKDataSourceConfigMutations> ahSDKDataSourceConfigMutationsProvider) {
        this.dataSourceMutationsProvider = dataSourceMutationsProvider;
        this.ahSDKDataSourceConfigMutationsProvider = ahSDKDataSourceConfigMutationsProvider;
    }

    public DataSourceMutationsWiring get() {
        return DataSourceMutationsWiring_Factory.newInstance((DataSourceMutations)this.dataSourceMutationsProvider.get(), (AHSDKDataSourceConfigMutations)this.ahSDKDataSourceConfigMutationsProvider.get());
    }

    public static DataSourceMutationsWiring_Factory create(Provider<DataSourceMutations> dataSourceMutationsProvider, Provider<AHSDKDataSourceConfigMutations> ahSDKDataSourceConfigMutationsProvider) {
        return new DataSourceMutationsWiring_Factory(dataSourceMutationsProvider, ahSDKDataSourceConfigMutationsProvider);
    }

    public static DataSourceMutationsWiring newInstance(DataSourceMutations dataSourceMutations, AHSDKDataSourceConfigMutations ahSDKDataSourceConfigMutations) {
        return new DataSourceMutationsWiring(dataSourceMutations, ahSDKDataSourceConfigMutations);
    }
}

