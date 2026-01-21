/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.MetaPixelInstanceStatusCheck;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MetaPixelInstanceStatusCheck_Factory
implements Factory<MetaPixelInstanceStatusCheck> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<OpenBridgeClient> openBridgeClientProvider;

    public MetaPixelInstanceStatusCheck_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<OpenBridgeClient> openBridgeClientProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.openBridgeClientProvider = openBridgeClientProvider;
    }

    public MetaPixelInstanceStatusCheck get() {
        return MetaPixelInstanceStatusCheck_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (OpenBridgeClient)this.openBridgeClientProvider.get());
    }

    public static MetaPixelInstanceStatusCheck_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<OpenBridgeClient> openBridgeClientProvider) {
        return new MetaPixelInstanceStatusCheck_Factory(clusterMetadataProvider, openBridgeClientProvider);
    }

    public static MetaPixelInstanceStatusCheck newInstance(ClusterMetadata clusterMetadata, OpenBridgeClient openBridgeClient) {
        return new MetaPixelInstanceStatusCheck(clusterMetadata, openBridgeClient);
    }
}

