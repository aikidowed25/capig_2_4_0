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
import com.facebook.business.audience.infra.impl.AudienceFetcherImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceFetcherImpl_Factory
implements Factory<AudienceFetcherImpl> {
    private final Provider<AudienceDatabase> audienceDatabaseProvider;

    public AudienceFetcherImpl_Factory(Provider<AudienceDatabase> audienceDatabaseProvider) {
        this.audienceDatabaseProvider = audienceDatabaseProvider;
    }

    public AudienceFetcherImpl get() {
        return AudienceFetcherImpl_Factory.newInstance((AudienceDatabase)this.audienceDatabaseProvider.get());
    }

    public static AudienceFetcherImpl_Factory create(Provider<AudienceDatabase> audienceDatabaseProvider) {
        return new AudienceFetcherImpl_Factory(audienceDatabaseProvider);
    }

    public static AudienceFetcherImpl newInstance(AudienceDatabase audienceDatabase) {
        return new AudienceFetcherImpl(audienceDatabase);
    }
}

