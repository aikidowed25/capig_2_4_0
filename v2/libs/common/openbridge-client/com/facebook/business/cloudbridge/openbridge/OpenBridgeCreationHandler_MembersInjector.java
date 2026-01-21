/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.MembersInjector
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.QualifierMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.openbridge.OpenBridgeCreationHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

@QualifierMetadata
@DaggerGenerated
public final class OpenBridgeCreationHandler_MembersInjector
implements MembersInjector<OpenBridgeCreationHandler> {
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public OpenBridgeCreationHandler_MembersInjector(Provider<SchedulerTaskExecutor> executorProvider) {
        this.executorProvider = executorProvider;
    }

    public static MembersInjector<OpenBridgeCreationHandler> create(Provider<SchedulerTaskExecutor> executorProvider) {
        return new OpenBridgeCreationHandler_MembersInjector(executorProvider);
    }

    public void injectMembers(OpenBridgeCreationHandler instance) {
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor(instance, (SchedulerTaskExecutor)this.executorProvider.get());
    }
}

