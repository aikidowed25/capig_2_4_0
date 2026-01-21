/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceStoreAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.daos.impl.AudienceStoreDaoImpl;
import com.facebook.business.cloudbridge.config.access.AudienceStoreAccessPatterns;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceStoreDaoImpl_Factory
implements Factory<AudienceStoreDaoImpl> {
    private final Provider<AudienceStoreAccessPatterns> accessPatternsProvider;

    public AudienceStoreDaoImpl_Factory(Provider<AudienceStoreAccessPatterns> accessPatternsProvider) {
        this.accessPatternsProvider = accessPatternsProvider;
    }

    public AudienceStoreDaoImpl get() {
        return AudienceStoreDaoImpl_Factory.newInstance((AudienceStoreAccessPatterns)this.accessPatternsProvider.get());
    }

    public static AudienceStoreDaoImpl_Factory create(Provider<AudienceStoreAccessPatterns> accessPatternsProvider) {
        return new AudienceStoreDaoImpl_Factory(accessPatternsProvider);
    }

    public static AudienceStoreDaoImpl newInstance(AudienceStoreAccessPatterns accessPatterns) {
        return new AudienceStoreDaoImpl(accessPatterns);
    }
}

