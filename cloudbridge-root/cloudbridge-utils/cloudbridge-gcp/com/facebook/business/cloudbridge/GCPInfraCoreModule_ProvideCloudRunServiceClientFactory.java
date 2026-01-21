/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.cloud.run.v2.ServicesClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.GCPInfraCoreModule;
import com.google.cloud.run.v2.ServicesClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class GCPInfraCoreModule_ProvideCloudRunServiceClientFactory
implements Factory<ServicesClient> {
    private final GCPInfraCoreModule module;

    public GCPInfraCoreModule_ProvideCloudRunServiceClientFactory(GCPInfraCoreModule module) {
        this.module = module;
    }

    public ServicesClient get() {
        return GCPInfraCoreModule_ProvideCloudRunServiceClientFactory.provideCloudRunServiceClient(this.module);
    }

    public static GCPInfraCoreModule_ProvideCloudRunServiceClientFactory create(GCPInfraCoreModule module) {
        return new GCPInfraCoreModule_ProvideCloudRunServiceClientFactory(module);
    }

    public static ServicesClient provideCloudRunServiceClient(GCPInfraCoreModule instance) {
        return (ServicesClient)Preconditions.checkNotNullFromProvides((Object)instance.provideCloudRunServiceClient());
    }
}

