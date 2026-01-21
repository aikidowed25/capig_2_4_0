/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.solutions.executor.LocalExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.local.LongRunJobExecutor;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_LocalExecutorProviderFactory
implements Factory<LocalExecutor> {
    private final SolutionsModule module;
    private final Provider<LongRunJobExecutor> longRunJobExecutorProvider;

    public SolutionsModule_LocalExecutorProviderFactory(SolutionsModule module, Provider<LongRunJobExecutor> longRunJobExecutorProvider) {
        this.module = module;
        this.longRunJobExecutorProvider = longRunJobExecutorProvider;
    }

    public LocalExecutor get() {
        return SolutionsModule_LocalExecutorProviderFactory.localExecutorProvider(this.module, this.longRunJobExecutorProvider);
    }

    public static SolutionsModule_LocalExecutorProviderFactory create(SolutionsModule module, Provider<LongRunJobExecutor> longRunJobExecutorProvider) {
        return new SolutionsModule_LocalExecutorProviderFactory(module, longRunJobExecutorProvider);
    }

    public static LocalExecutor localExecutorProvider(SolutionsModule instance, Provider<LongRunJobExecutor> longRunJobExecutor) {
        return (LocalExecutor)Preconditions.checkNotNullFromProvides((Object)instance.localExecutorProvider(longRunJobExecutor));
    }
}

