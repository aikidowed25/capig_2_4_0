/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigHealthChecks;
import com.facebook.business.cloudbridge.capig.main.DataplaneMonitoringRoutes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataplaneMonitoringRoutes_Factory
implements Factory<DataplaneMonitoringRoutes> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CapigHealthChecks> capigHealthChecksProvider;

    public DataplaneMonitoringRoutes_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<CapigHealthChecks> capigHealthChecksProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.capigHealthChecksProvider = capigHealthChecksProvider;
    }

    public DataplaneMonitoringRoutes get() {
        return DataplaneMonitoringRoutes_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (CapigHealthChecks)this.capigHealthChecksProvider.get());
    }

    public static DataplaneMonitoringRoutes_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<CapigHealthChecks> capigHealthChecksProvider) {
        return new DataplaneMonitoringRoutes_Factory(clusterMetadataProvider, capigHealthChecksProvider);
    }

    public static DataplaneMonitoringRoutes newInstance(ClusterMetadata clusterMetadata, CapigHealthChecks capigHealthChecks) {
        return new DataplaneMonitoringRoutes(clusterMetadata, capigHealthChecks);
    }
}

