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
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideClusterMetadataFactory
implements Factory<ClusterMetadata> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideClusterMetadataFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public ClusterMetadata get() {
        return CloudbridgeAppSupportModule_ProvideClusterMetadataFactory.provideClusterMetadata(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideClusterMetadataFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideClusterMetadataFactory(module);
    }

    public static ClusterMetadata provideClusterMetadata(CloudbridgeAppSupportModule instance) {
        return (ClusterMetadata)Preconditions.checkNotNullFromProvides((Object)instance.provideClusterMetadata());
    }
}

