/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.SchedulerTriggerHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTask
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.scheduler;

import com.facebook.business.cloudbridge.SchedulerTriggerHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.scheduler.CapigSchedulerTriggerHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTask;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.List;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CapigSchedulerTriggerHandler_Factory
implements Factory<CapigSchedulerTriggerHandler> {
    private final Provider<SchedulerTriggerHandler> schedulerTriggerHandlerProvider;
    private final Provider<List<SchedulerTask>> schedulerTasksProvider;

    public CapigSchedulerTriggerHandler_Factory(Provider<SchedulerTriggerHandler> schedulerTriggerHandlerProvider, Provider<List<SchedulerTask>> schedulerTasksProvider) {
        this.schedulerTriggerHandlerProvider = schedulerTriggerHandlerProvider;
        this.schedulerTasksProvider = schedulerTasksProvider;
    }

    public CapigSchedulerTriggerHandler get() {
        return CapigSchedulerTriggerHandler_Factory.newInstance((SchedulerTriggerHandler)this.schedulerTriggerHandlerProvider.get(), (List)this.schedulerTasksProvider.get());
    }

    public static CapigSchedulerTriggerHandler_Factory create(Provider<SchedulerTriggerHandler> schedulerTriggerHandlerProvider, Provider<List<SchedulerTask>> schedulerTasksProvider) {
        return new CapigSchedulerTriggerHandler_Factory(schedulerTriggerHandlerProvider, schedulerTasksProvider);
    }

    public static CapigSchedulerTriggerHandler newInstance(SchedulerTriggerHandler schedulerTriggerHandler, List<SchedulerTask> schedulerTasks) {
        return new CapigSchedulerTriggerHandler(schedulerTriggerHandler, schedulerTasks);
    }
}

