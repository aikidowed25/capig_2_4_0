/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.updates.JobExecuteUpdateService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import com.facebook.business.cloudbridge.infra.solutions.updates.JobExecuteUpdateService;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.JobExecuteUpdateImp;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_ExecuteUpdateFactory
implements Factory<JobExecuteUpdateService> {
    private final SolutionsModule module;
    private final Provider<JobExecuteUpdateImp> jobExecuteUpdateImpProvider;

    public SolutionsModule_ExecuteUpdateFactory(SolutionsModule module, Provider<JobExecuteUpdateImp> jobExecuteUpdateImpProvider) {
        this.module = module;
        this.jobExecuteUpdateImpProvider = jobExecuteUpdateImpProvider;
    }

    public JobExecuteUpdateService get() {
        return SolutionsModule_ExecuteUpdateFactory.executeUpdate(this.module, (JobExecuteUpdateImp)this.jobExecuteUpdateImpProvider.get());
    }

    public static SolutionsModule_ExecuteUpdateFactory create(SolutionsModule module, Provider<JobExecuteUpdateImp> jobExecuteUpdateImpProvider) {
        return new SolutionsModule_ExecuteUpdateFactory(module, jobExecuteUpdateImpProvider);
    }

    public static JobExecuteUpdateService executeUpdate(SolutionsModule instance, JobExecuteUpdateImp jobExecuteUpdateImp) {
        return (JobExecuteUpdateService)Preconditions.checkNotNullFromProvides((Object)instance.executeUpdate(jobExecuteUpdateImp));
    }
}

