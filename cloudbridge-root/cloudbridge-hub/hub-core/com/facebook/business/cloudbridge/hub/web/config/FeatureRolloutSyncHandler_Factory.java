/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.config;

import com.facebook.business.cloudbridge.hub.updates.featurerollouts.FeatureRolloutsManager;
import com.facebook.business.cloudbridge.hub.web.config.FeatureRolloutSyncHandler;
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
public final class FeatureRolloutSyncHandler_Factory
implements Factory<FeatureRolloutSyncHandler> {
    private final Provider<FeatureRolloutsManager> featureRolloutsManagerProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public FeatureRolloutSyncHandler_Factory(Provider<FeatureRolloutsManager> featureRolloutsManagerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.featureRolloutsManagerProvider = featureRolloutsManagerProvider;
        this.executorProvider = executorProvider;
    }

    public FeatureRolloutSyncHandler get() {
        FeatureRolloutSyncHandler instance = FeatureRolloutSyncHandler_Factory.newInstance((FeatureRolloutsManager)this.featureRolloutsManagerProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static FeatureRolloutSyncHandler_Factory create(Provider<FeatureRolloutsManager> featureRolloutsManagerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new FeatureRolloutSyncHandler_Factory(featureRolloutsManagerProvider, executorProvider);
    }

    public static FeatureRolloutSyncHandler newInstance(FeatureRolloutsManager featureRolloutsManager) {
        return new FeatureRolloutSyncHandler(featureRolloutsManager);
    }
}

