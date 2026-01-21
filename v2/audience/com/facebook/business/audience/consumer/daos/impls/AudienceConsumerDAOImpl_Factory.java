/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.consumer.daos.impls;

import com.facebook.business.audience.consumer.daos.impls.AudienceConsumerDAOImpl;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerAccessPatterns;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerDAOImpl_Factory
implements Factory<AudienceConsumerDAOImpl> {
    private final Provider<AudienceConsumerAccessPatterns> accessPatternsProvider;

    public AudienceConsumerDAOImpl_Factory(Provider<AudienceConsumerAccessPatterns> accessPatternsProvider) {
        this.accessPatternsProvider = accessPatternsProvider;
    }

    public AudienceConsumerDAOImpl get() {
        return AudienceConsumerDAOImpl_Factory.newInstance((AudienceConsumerAccessPatterns)this.accessPatternsProvider.get());
    }

    public static AudienceConsumerDAOImpl_Factory create(Provider<AudienceConsumerAccessPatterns> accessPatternsProvider) {
        return new AudienceConsumerDAOImpl_Factory(accessPatternsProvider);
    }

    public static AudienceConsumerDAOImpl newInstance(AudienceConsumerAccessPatterns accessPatterns) {
        return new AudienceConsumerDAOImpl(accessPatterns);
    }
}

