/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.manager.CustomEventMappingManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CustomEventMappingManager_Factory
implements Factory<CustomEventMappingManager> {
    private final Provider<CustomEventMappingDbDao> customEventMappingDbDaoProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public CustomEventMappingManager_Factory(Provider<CustomEventMappingDbDao> customEventMappingDbDaoProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.customEventMappingDbDaoProvider = customEventMappingDbDaoProvider;
        this.scopesProvider = scopesProvider;
    }

    public CustomEventMappingManager get() {
        return CustomEventMappingManager_Factory.newInstance((CustomEventMappingDbDao)this.customEventMappingDbDaoProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static CustomEventMappingManager_Factory create(Provider<CustomEventMappingDbDao> customEventMappingDbDaoProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new CustomEventMappingManager_Factory(customEventMappingDbDaoProvider, scopesProvider);
    }

    public static CustomEventMappingManager newInstance(CustomEventMappingDbDao customEventMappingDbDao, CloudBridgeScopes scopes) {
        return new CustomEventMappingManager(customEventMappingDbDao, scopes);
    }
}

