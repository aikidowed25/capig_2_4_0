/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.executor.Executor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.solutions.executor.Executor;
import com.facebook.business.cloudbridge.infra.solutions.executor.dual.DualExecutor;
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
public final class SolutionsModule_ExecutorProviderFactory
implements Factory<Executor> {
    private final SolutionsModule module;
    private final Provider<DualExecutor> dualExecutorProvider;

    public SolutionsModule_ExecutorProviderFactory(SolutionsModule module, Provider<DualExecutor> dualExecutorProvider) {
        this.module = module;
        this.dualExecutorProvider = dualExecutorProvider;
    }

    public Executor get() {
        return SolutionsModule_ExecutorProviderFactory.executorProvider(this.module, this.dualExecutorProvider);
    }

    public static SolutionsModule_ExecutorProviderFactory create(SolutionsModule module, Provider<DualExecutor> dualExecutorProvider) {
        return new SolutionsModule_ExecutorProviderFactory(module, dualExecutorProvider);
    }

    public static Executor executorProvider(SolutionsModule instance, Provider<DualExecutor> dualExecutor) {
        return (Executor)Preconditions.checkNotNullFromProvides((Object)instance.executorProvider(dualExecutor));
    }
}

