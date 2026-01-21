/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.cloud.firestore.Firestore
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.lock;

import com.facebook.business.cloudbridge.lock.FirestoreDbLockService;
import com.google.cloud.firestore.Firestore;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FirestoreDbLockService_Factory
implements Factory<FirestoreDbLockService> {
    private final Provider<Firestore> firestoreClientProvider;

    public FirestoreDbLockService_Factory(Provider<Firestore> firestoreClientProvider) {
        this.firestoreClientProvider = firestoreClientProvider;
    }

    public FirestoreDbLockService get() {
        return FirestoreDbLockService_Factory.newInstance((Firestore)this.firestoreClientProvider.get());
    }

    public static FirestoreDbLockService_Factory create(Provider<Firestore> firestoreClientProvider) {
        return new FirestoreDbLockService_Factory(firestoreClientProvider);
    }

    public static FirestoreDbLockService newInstance(Firestore firestoreClient) {
        return new FirestoreDbLockService(firestoreClient);
    }
}

