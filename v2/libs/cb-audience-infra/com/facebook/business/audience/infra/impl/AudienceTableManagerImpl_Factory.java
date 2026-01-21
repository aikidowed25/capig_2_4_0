/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.impl.AudienceTableManagerImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceTableManagerImpl_Factory
implements Factory<AudienceTableManagerImpl> {
    private final Provider<AudienceDatabase> audienceDatabaseProvider;

    public AudienceTableManagerImpl_Factory(Provider<AudienceDatabase> audienceDatabaseProvider) {
        this.audienceDatabaseProvider = audienceDatabaseProvider;
    }

    public AudienceTableManagerImpl get() {
        return AudienceTableManagerImpl_Factory.newInstance((AudienceDatabase)this.audienceDatabaseProvider.get());
    }

    public static AudienceTableManagerImpl_Factory create(Provider<AudienceDatabase> audienceDatabaseProvider) {
        return new AudienceTableManagerImpl_Factory(audienceDatabaseProvider);
    }

    public static AudienceTableManagerImpl newInstance(AudienceDatabase audienceDatabase) {
        return new AudienceTableManagerImpl(audienceDatabase);
    }
}

