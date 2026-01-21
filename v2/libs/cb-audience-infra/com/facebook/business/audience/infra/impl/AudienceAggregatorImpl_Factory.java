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
import com.facebook.business.audience.infra.impl.AudienceAggregatorImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceAggregatorImpl_Factory
implements Factory<AudienceAggregatorImpl> {
    private final Provider<AudienceDatabase> audienceDatabaseProvider;

    public AudienceAggregatorImpl_Factory(Provider<AudienceDatabase> audienceDatabaseProvider) {
        this.audienceDatabaseProvider = audienceDatabaseProvider;
    }

    public AudienceAggregatorImpl get() {
        return AudienceAggregatorImpl_Factory.newInstance((AudienceDatabase)this.audienceDatabaseProvider.get());
    }

    public static AudienceAggregatorImpl_Factory create(Provider<AudienceDatabase> audienceDatabaseProvider) {
        return new AudienceAggregatorImpl_Factory(audienceDatabaseProvider);
    }

    public static AudienceAggregatorImpl newInstance(AudienceDatabase audienceDatabase) {
        return new AudienceAggregatorImpl(audienceDatabase);
    }
}

