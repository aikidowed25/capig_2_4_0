/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbAddonSolutionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_AddonSolutionsManagerFactory
implements Factory<AddonSolutionsManager> {
    private final SolutionsModule module;
    private final Provider<DbAddonSolutionsManager> dbAddonSolutionsManagerProvider;

    public SolutionsModule_AddonSolutionsManagerFactory(SolutionsModule module, Provider<DbAddonSolutionsManager> dbAddonSolutionsManagerProvider) {
        this.module = module;
        this.dbAddonSolutionsManagerProvider = dbAddonSolutionsManagerProvider;
    }

    public AddonSolutionsManager get() {
        return SolutionsModule_AddonSolutionsManagerFactory.addonSolutionsManager(this.module, (DbAddonSolutionsManager)this.dbAddonSolutionsManagerProvider.get());
    }

    public static SolutionsModule_AddonSolutionsManagerFactory create(SolutionsModule module, Provider<DbAddonSolutionsManager> dbAddonSolutionsManagerProvider) {
        return new SolutionsModule_AddonSolutionsManagerFactory(module, dbAddonSolutionsManagerProvider);
    }

    public static AddonSolutionsManager addonSolutionsManager(SolutionsModule instance, DbAddonSolutionsManager dbAddonSolutionsManager) {
        return (AddonSolutionsManager)Preconditions.checkNotNullFromProvides((Object)instance.addonSolutionsManager(dbAddonSolutionsManager));
    }
}

