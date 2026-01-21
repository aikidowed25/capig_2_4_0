/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.daos.impl.AudienceTableMetadataDaoImpl;
import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatterns;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceTableMetadataDaoImpl_Factory
implements Factory<AudienceTableMetadataDaoImpl> {
    private final Provider<AudienceTableMetadataAccessPatterns> audienceTableMetadataAccessPatternsProvider;

    public AudienceTableMetadataDaoImpl_Factory(Provider<AudienceTableMetadataAccessPatterns> audienceTableMetadataAccessPatternsProvider) {
        this.audienceTableMetadataAccessPatternsProvider = audienceTableMetadataAccessPatternsProvider;
    }

    public AudienceTableMetadataDaoImpl get() {
        return AudienceTableMetadataDaoImpl_Factory.newInstance((AudienceTableMetadataAccessPatterns)this.audienceTableMetadataAccessPatternsProvider.get());
    }

    public static AudienceTableMetadataDaoImpl_Factory create(Provider<AudienceTableMetadataAccessPatterns> audienceTableMetadataAccessPatternsProvider) {
        return new AudienceTableMetadataDaoImpl_Factory(audienceTableMetadataAccessPatternsProvider);
    }

    public static AudienceTableMetadataDaoImpl newInstance(AudienceTableMetadataAccessPatterns audienceTableMetadataAccessPatterns) {
        return new AudienceTableMetadataDaoImpl(audienceTableMetadataAccessPatterns);
    }
}

