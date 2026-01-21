/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.SolutionsDataAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl.db;

import com.facebook.business.cloudbridge.config.access.SolutionsDataAccessPatterns;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbBuiltinSolutionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DbBuiltinSolutionsManager_Factory
implements Factory<DbBuiltinSolutionsManager> {
    private final Provider<SolutionsDataAccessPatterns> solutionsDataAccessPatternsProvider;

    public DbBuiltinSolutionsManager_Factory(Provider<SolutionsDataAccessPatterns> solutionsDataAccessPatternsProvider) {
        this.solutionsDataAccessPatternsProvider = solutionsDataAccessPatternsProvider;
    }

    public DbBuiltinSolutionsManager get() {
        return DbBuiltinSolutionsManager_Factory.newInstance((SolutionsDataAccessPatterns)this.solutionsDataAccessPatternsProvider.get());
    }

    public static DbBuiltinSolutionsManager_Factory create(Provider<SolutionsDataAccessPatterns> solutionsDataAccessPatternsProvider) {
        return new DbBuiltinSolutionsManager_Factory(solutionsDataAccessPatternsProvider);
    }

    public static DbBuiltinSolutionsManager newInstance(SolutionsDataAccessPatterns solutionsDataAccessPatterns) {
        return new DbBuiltinSolutionsManager(solutionsDataAccessPatterns);
    }
}

