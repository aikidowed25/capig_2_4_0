/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.CustomEventMappingAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.customEventMapping;

import com.facebook.business.cloudbridge.config.access.CustomEventMappingAccessPatterns;
import com.facebook.business.cloudbridge.config.access.customEventMapping.CustomEventMappingDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CustomEventMappingDaoImpl_Factory
implements Factory<CustomEventMappingDaoImpl> {
    private final Provider<CustomEventMappingAccessPatterns> customEventMappingAccessPatternsProvider;

    public CustomEventMappingDaoImpl_Factory(Provider<CustomEventMappingAccessPatterns> customEventMappingAccessPatternsProvider) {
        this.customEventMappingAccessPatternsProvider = customEventMappingAccessPatternsProvider;
    }

    public CustomEventMappingDaoImpl get() {
        return CustomEventMappingDaoImpl_Factory.newInstance((CustomEventMappingAccessPatterns)this.customEventMappingAccessPatternsProvider.get());
    }

    public static CustomEventMappingDaoImpl_Factory create(Provider<CustomEventMappingAccessPatterns> customEventMappingAccessPatternsProvider) {
        return new CustomEventMappingDaoImpl_Factory(customEventMappingAccessPatternsProvider);
    }

    public static CustomEventMappingDaoImpl newInstance(CustomEventMappingAccessPatterns customEventMappingAccessPatterns) {
        return new CustomEventMappingDaoImpl(customEventMappingAccessPatterns);
    }
}

