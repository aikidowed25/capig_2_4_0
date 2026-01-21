/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.scheduler;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.mutators.scheduler.ChangeSchedulerTaskFrequencyMutations;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ChangeSchedulerTaskFrequencyMutations_Factory
implements Factory<ChangeSchedulerTaskFrequencyMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<SchedulerTaskService> schedulerTaskServiceProvider;

    public ChangeSchedulerTaskFrequencyMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<SchedulerTaskService> schedulerTaskServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.schedulerTaskServiceProvider = schedulerTaskServiceProvider;
    }

    public ChangeSchedulerTaskFrequencyMutations get() {
        return ChangeSchedulerTaskFrequencyMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (SchedulerTaskService)this.schedulerTaskServiceProvider.get());
    }

    public static ChangeSchedulerTaskFrequencyMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<SchedulerTaskService> schedulerTaskServiceProvider) {
        return new ChangeSchedulerTaskFrequencyMutations_Factory(scopesProvider, schedulerTaskServiceProvider);
    }

    public static ChangeSchedulerTaskFrequencyMutations newInstance(CloudBridgeScopes scopes, SchedulerTaskService schedulerTaskService) {
        return new ChangeSchedulerTaskFrequencyMutations(scopes, schedulerTaskService);
    }
}

