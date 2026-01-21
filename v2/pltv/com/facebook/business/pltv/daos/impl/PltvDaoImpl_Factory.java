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
package com.facebook.business.pltv.daos.impl;

import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.pltv.daos.impl.PltvDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PltvDaoImpl_Factory
implements Factory<PltvDaoImpl> {
    private final Provider<AudienceDatabase> audienceDatabaseProvider;

    public PltvDaoImpl_Factory(Provider<AudienceDatabase> audienceDatabaseProvider) {
        this.audienceDatabaseProvider = audienceDatabaseProvider;
    }

    public PltvDaoImpl get() {
        return PltvDaoImpl_Factory.newInstance((AudienceDatabase)this.audienceDatabaseProvider.get());
    }

    public static PltvDaoImpl_Factory create(Provider<AudienceDatabase> audienceDatabaseProvider) {
        return new PltvDaoImpl_Factory(audienceDatabaseProvider);
    }

    public static PltvDaoImpl newInstance(AudienceDatabase audienceDatabase) {
        return new PltvDaoImpl(audienceDatabase);
    }
}

