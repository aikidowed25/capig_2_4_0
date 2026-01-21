/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.StartupMetadata
 *  com.google.cloud.firestore.Firestore
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.FirestoreDBModule;
import com.facebook.business.cloudbridge.infra.core.StartupMetadata;
import com.google.cloud.firestore.Firestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class FirestoreDBModule_ProvideClientFactory
implements Factory<Firestore> {
    private final FirestoreDBModule module;
    private final Provider<StartupMetadata> startupMetadataProvider;

    public FirestoreDBModule_ProvideClientFactory(FirestoreDBModule module, Provider<StartupMetadata> startupMetadataProvider) {
        this.module = module;
        this.startupMetadataProvider = startupMetadataProvider;
    }

    public Firestore get() {
        return FirestoreDBModule_ProvideClientFactory.provideClient(this.module, (StartupMetadata)this.startupMetadataProvider.get());
    }

    public static FirestoreDBModule_ProvideClientFactory create(FirestoreDBModule module, Provider<StartupMetadata> startupMetadataProvider) {
        return new FirestoreDBModule_ProvideClientFactory(module, startupMetadataProvider);
    }

    public static Firestore provideClient(FirestoreDBModule instance, StartupMetadata startupMetadata) {
        return (Firestore)Preconditions.checkNotNullFromProvides((Object)instance.provideClient(startupMetadata));
    }
}

