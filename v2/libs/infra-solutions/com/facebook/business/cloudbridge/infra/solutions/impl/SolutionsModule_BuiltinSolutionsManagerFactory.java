/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbBuiltinSolutionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_BuiltinSolutionsManagerFactory
implements Factory<BuiltinSolutionsManager> {
    private final SolutionsModule module;
    private final Provider<DbBuiltinSolutionsManager> dbBuiltinSolutionsManagerProvider;

    public SolutionsModule_BuiltinSolutionsManagerFactory(SolutionsModule module, Provider<DbBuiltinSolutionsManager> dbBuiltinSolutionsManagerProvider) {
        this.module = module;
        this.dbBuiltinSolutionsManagerProvider = dbBuiltinSolutionsManagerProvider;
    }

    public BuiltinSolutionsManager get() {
        return SolutionsModule_BuiltinSolutionsManagerFactory.builtinSolutionsManager(this.module, (DbBuiltinSolutionsManager)this.dbBuiltinSolutionsManagerProvider.get());
    }

    public static SolutionsModule_BuiltinSolutionsManagerFactory create(SolutionsModule module, Provider<DbBuiltinSolutionsManager> dbBuiltinSolutionsManagerProvider) {
        return new SolutionsModule_BuiltinSolutionsManagerFactory(module, dbBuiltinSolutionsManagerProvider);
    }

    public static BuiltinSolutionsManager builtinSolutionsManager(SolutionsModule instance, DbBuiltinSolutionsManager dbBuiltinSolutionsManager) {
        return (BuiltinSolutionsManager)Preconditions.checkNotNullFromProvides((Object)instance.builtinSolutionsManager(dbBuiltinSolutionsManager));
    }
}

