/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates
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

import com.facebook.business.cloudbridge.hub.web.update.SolutionUpdateHandler;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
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
public final class SolutionUpdateHandler_Factory
implements Factory<SolutionUpdateHandler> {
    private final Provider<SolutionUpdates> solutionUpdatesProvider;
    private final Provider<SolutionRolloutPolicy> solutionRolloutPolicyProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public SolutionUpdateHandler_Factory(Provider<SolutionUpdates> solutionUpdatesProvider, Provider<SolutionRolloutPolicy> solutionRolloutPolicyProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.solutionUpdatesProvider = solutionUpdatesProvider;
        this.solutionRolloutPolicyProvider = solutionRolloutPolicyProvider;
        this.executorProvider = executorProvider;
    }

    public SolutionUpdateHandler get() {
        SolutionUpdateHandler instance = SolutionUpdateHandler_Factory.newInstance((SolutionUpdates)this.solutionUpdatesProvider.get(), (SolutionRolloutPolicy)this.solutionRolloutPolicyProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static SolutionUpdateHandler_Factory create(Provider<SolutionUpdates> solutionUpdatesProvider, Provider<SolutionRolloutPolicy> solutionRolloutPolicyProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new SolutionUpdateHandler_Factory(solutionUpdatesProvider, solutionRolloutPolicyProvider, executorProvider);
    }

    public static SolutionUpdateHandler newInstance(SolutionUpdates solutionUpdates, SolutionRolloutPolicy solutionRolloutPolicy) {
        return new SolutionUpdateHandler(solutionUpdates, solutionRolloutPolicy);
    }
}

