/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.update;

import com.facebook.business.cloudbridge.hub.web.update.AddonSolutionInstallationCheckHandler;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AddonSolutionInstallationCheckHandler_Factory
implements Factory<AddonSolutionInstallationCheckHandler> {
    private final Provider<AddonSolutionsInstallation> solutionsInstallationProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public AddonSolutionInstallationCheckHandler_Factory(Provider<AddonSolutionsInstallation> solutionsInstallationProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.solutionsInstallationProvider = solutionsInstallationProvider;
        this.executorProvider = executorProvider;
    }

    public AddonSolutionInstallationCheckHandler get() {
        AddonSolutionInstallationCheckHandler instance = AddonSolutionInstallationCheckHandler_Factory.newInstance((AddonSolutionsInstallation)this.solutionsInstallationProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static AddonSolutionInstallationCheckHandler_Factory create(Provider<AddonSolutionsInstallation> solutionsInstallationProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new AddonSolutionInstallationCheckHandler_Factory(solutionsInstallationProvider, executorProvider);
    }

    public static AddonSolutionInstallationCheckHandler newInstance(AddonSolutionsInstallation solutionsInstallation) {
        return new AddonSolutionInstallationCheckHandler(solutionsInstallation);
    }
}

