/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.JobMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.JobMetadata;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeAppSupportModule_ProvideJobMetadataFactory
implements Factory<JobMetadata> {
    private final CloudbridgeAppSupportModule module;

    public CloudbridgeAppSupportModule_ProvideJobMetadataFactory(CloudbridgeAppSupportModule module) {
        this.module = module;
    }

    public JobMetadata get() {
        return CloudbridgeAppSupportModule_ProvideJobMetadataFactory.provideJobMetadata(this.module);
    }

    public static CloudbridgeAppSupportModule_ProvideJobMetadataFactory create(CloudbridgeAppSupportModule module) {
        return new CloudbridgeAppSupportModule_ProvideJobMetadataFactory(module);
    }

    public static JobMetadata provideJobMetadata(CloudbridgeAppSupportModule instance) {
        return (JobMetadata)Preconditions.checkNotNullFromProvides((Object)instance.provideJobMetadata());
    }
}

