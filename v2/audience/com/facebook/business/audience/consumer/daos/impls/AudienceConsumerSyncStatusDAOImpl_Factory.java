/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.consumer.daos.impls;

import com.facebook.business.audience.consumer.daos.impls.AudienceConsumerSyncStatusDAOImpl;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerSyncStatusAccessPatterns;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerSyncStatusDAOImpl_Factory
implements Factory<AudienceConsumerSyncStatusDAOImpl> {
    private final Provider<AudienceConsumerSyncStatusAccessPatterns> accessPatternsProvider;

    public AudienceConsumerSyncStatusDAOImpl_Factory(Provider<AudienceConsumerSyncStatusAccessPatterns> accessPatternsProvider) {
        this.accessPatternsProvider = accessPatternsProvider;
    }

    public AudienceConsumerSyncStatusDAOImpl get() {
        return AudienceConsumerSyncStatusDAOImpl_Factory.newInstance((AudienceConsumerSyncStatusAccessPatterns)this.accessPatternsProvider.get());
    }

    public static AudienceConsumerSyncStatusDAOImpl_Factory create(Provider<AudienceConsumerSyncStatusAccessPatterns> accessPatternsProvider) {
        return new AudienceConsumerSyncStatusDAOImpl_Factory(accessPatternsProvider);
    }

    public static AudienceConsumerSyncStatusDAOImpl newInstance(AudienceConsumerSyncStatusAccessPatterns accessPatterns) {
        return new AudienceConsumerSyncStatusDAOImpl(accessPatterns);
    }
}

