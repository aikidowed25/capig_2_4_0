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
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.onebox.HostTypeMetricsProvider;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HostTypeMetricsProvider_Factory
implements Factory<HostTypeMetricsProvider> {
    private final Provider<ClusterMetadata> clusterMetaDataProvider;

    public HostTypeMetricsProvider_Factory(Provider<ClusterMetadata> clusterMetaDataProvider) {
        this.clusterMetaDataProvider = clusterMetaDataProvider;
    }

    public HostTypeMetricsProvider get() {
        return HostTypeMetricsProvider_Factory.newInstance((ClusterMetadata)this.clusterMetaDataProvider.get());
    }

    public static HostTypeMetricsProvider_Factory create(Provider<ClusterMetadata> clusterMetaDataProvider) {
        return new HostTypeMetricsProvider_Factory(clusterMetaDataProvider);
    }

    public static HostTypeMetricsProvider newInstance(ClusterMetadata clusterMetaData) {
        return new HostTypeMetricsProvider(clusterMetaData);
    }
}

