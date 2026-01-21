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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.scheduler;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.scheduler.GetAllScheduledTaskQuery;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GetAllScheduledTaskQuery_Factory
implements Factory<GetAllScheduledTaskQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<SchedulerTaskService> schedulerTaskServiceProvider;

    public GetAllScheduledTaskQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<SchedulerTaskService> schedulerTaskServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.schedulerTaskServiceProvider = schedulerTaskServiceProvider;
    }

    public GetAllScheduledTaskQuery get() {
        return GetAllScheduledTaskQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (SchedulerTaskService)this.schedulerTaskServiceProvider.get());
    }

    public static GetAllScheduledTaskQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<SchedulerTaskService> schedulerTaskServiceProvider) {
        return new GetAllScheduledTaskQuery_Factory(scopesProvider, schedulerTaskServiceProvider);
    }

    public static GetAllScheduledTaskQuery newInstance(CloudBridgeScopes scopes, SchedulerTaskService schedulerTaskService) {
        return new GetAllScheduledTaskQuery(scopes, schedulerTaskService);
    }
}

