/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.facebook.business.cloudbridge.vertx.StartupSupportModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class StartupSupportModule_StartupMetadataFactory
implements Factory<StartupMetadata> {
    private final StartupSupportModule module;

    public StartupSupportModule_StartupMetadataFactory(StartupSupportModule module) {
        this.module = module;
    }

    public StartupMetadata get() {
        return StartupSupportModule_StartupMetadataFactory.startupMetadata(this.module);
    }

    public static StartupSupportModule_StartupMetadataFactory create(StartupSupportModule module) {
        return new StartupSupportModule_StartupMetadataFactory(module);
    }

    public static StartupMetadata startupMetadata(StartupSupportModule instance) {
        return (StartupMetadata)Preconditions.checkNotNullFromProvides((Object)instance.startupMetadata());
    }
}

