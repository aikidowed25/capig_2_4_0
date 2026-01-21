/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.storage.daos.interfaces.StorageTableCreator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.pltv.daos.impl;

import com.facebook.business.pltv.daos.impl.PltvServiceImpl;
import com.facebook.business.pltv.daos.interfaces.PltvDao;
import com.facebook.business.storage.daos.interfaces.StorageTableCreator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PltvServiceImpl_Factory
implements Factory<PltvServiceImpl> {
    private final Provider<StorageTableCreator> storageTableCreatorProvider;
    private final Provider<PltvDao> pltvDaoProvider;

    public PltvServiceImpl_Factory(Provider<StorageTableCreator> storageTableCreatorProvider, Provider<PltvDao> pltvDaoProvider) {
        this.storageTableCreatorProvider = storageTableCreatorProvider;
        this.pltvDaoProvider = pltvDaoProvider;
    }

    public PltvServiceImpl get() {
        return PltvServiceImpl_Factory.newInstance((StorageTableCreator)this.storageTableCreatorProvider.get(), (PltvDao)this.pltvDaoProvider.get());
    }

    public static PltvServiceImpl_Factory create(Provider<StorageTableCreator> storageTableCreatorProvider, Provider<PltvDao> pltvDaoProvider) {
        return new PltvServiceImpl_Factory(storageTableCreatorProvider, pltvDaoProvider);
    }

    public static PltvServiceImpl newInstance(StorageTableCreator storageTableCreator, PltvDao pltvDao) {
        return new PltvServiceImpl(storageTableCreator, pltvDao);
    }
}

