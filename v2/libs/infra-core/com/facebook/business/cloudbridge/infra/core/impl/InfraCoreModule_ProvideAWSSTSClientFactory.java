/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  software.amazon.awssdk.services.sts.StsClient
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import software.amazon.awssdk.services.sts.StsClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class InfraCoreModule_ProvideAWSSTSClientFactory
implements Factory<StsClient> {
    private final InfraCoreModule module;

    public InfraCoreModule_ProvideAWSSTSClientFactory(InfraCoreModule module) {
        this.module = module;
    }

    public StsClient get() {
        return InfraCoreModule_ProvideAWSSTSClientFactory.provideAWSSTSClient(this.module);
    }

    public static InfraCoreModule_ProvideAWSSTSClientFactory create(InfraCoreModule module) {
        return new InfraCoreModule_ProvideAWSSTSClientFactory(module);
    }

    public static StsClient provideAWSSTSClient(InfraCoreModule instance) {
        return (StsClient)Preconditions.checkNotNullFromProvides((Object)instance.provideAWSSTSClient());
    }
}

