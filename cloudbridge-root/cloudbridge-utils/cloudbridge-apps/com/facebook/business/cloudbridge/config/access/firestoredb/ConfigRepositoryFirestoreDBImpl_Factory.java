/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.firestoredb.ConfigRepositoryFirestoreDBImpl
 *  com.facebook.business.cloudbridge.infra.core.FirestoreDbConfig
 *  com.google.cloud.firestore.Firestore
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.firestoredb;

import com.facebook.business.cloudbridge.config.access.firestoredb.ConfigRepositoryFirestoreDBImpl;
import com.facebook.business.cloudbridge.infra.core.FirestoreDbConfig;
import com.google.cloud.firestore.Firestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConfigRepositoryFirestoreDBImpl_Factory
implements Factory<ConfigRepositoryFirestoreDBImpl> {
    private final Provider<FirestoreDbConfig> firestoreDbConfigProvider;
    private final Provider<Firestore> firestoreClientProvider;
    private final Provider<Clock> clockProvider;

    public ConfigRepositoryFirestoreDBImpl_Factory(Provider<FirestoreDbConfig> firestoreDbConfigProvider, Provider<Firestore> firestoreClientProvider, Provider<Clock> clockProvider) {
        this.firestoreDbConfigProvider = firestoreDbConfigProvider;
        this.firestoreClientProvider = firestoreClientProvider;
        this.clockProvider = clockProvider;
    }

    public ConfigRepositoryFirestoreDBImpl get() {
        return ConfigRepositoryFirestoreDBImpl_Factory.newInstance((FirestoreDbConfig)this.firestoreDbConfigProvider.get(), (Firestore)this.firestoreClientProvider.get(), (Clock)this.clockProvider.get());
    }

    public static ConfigRepositoryFirestoreDBImpl_Factory create(Provider<FirestoreDbConfig> firestoreDbConfigProvider, Provider<Firestore> firestoreClientProvider, Provider<Clock> clockProvider) {
        return new ConfigRepositoryFirestoreDBImpl_Factory(firestoreDbConfigProvider, firestoreClientProvider, clockProvider);
    }

    public static ConfigRepositoryFirestoreDBImpl newInstance(FirestoreDbConfig firestoreDbConfig, Firestore firestoreClient, Clock clock) {
        return new ConfigRepositoryFirestoreDBImpl(firestoreDbConfig, firestoreClient, clock);
    }
}

