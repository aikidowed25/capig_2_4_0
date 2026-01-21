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
package com.facebook.business.cloudbridge.hub.web.backup.routes;

import com.facebook.business.cloudbridge.hub.web.backup.AutomaticBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.routes.BackupRoutesHandler;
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
public final class BackupRoutesHandler_Factory
implements Factory<BackupRoutesHandler> {
    private final Provider<AutomaticBackupService> automaticBackupServiceProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public BackupRoutesHandler_Factory(Provider<AutomaticBackupService> automaticBackupServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.automaticBackupServiceProvider = automaticBackupServiceProvider;
        this.executorProvider = executorProvider;
    }

    public BackupRoutesHandler get() {
        BackupRoutesHandler instance = BackupRoutesHandler_Factory.newInstance((AutomaticBackupService)this.automaticBackupServiceProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static BackupRoutesHandler_Factory create(Provider<AutomaticBackupService> automaticBackupServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new BackupRoutesHandler_Factory(automaticBackupServiceProvider, executorProvider);
    }

    public static BackupRoutesHandler newInstance(AutomaticBackupService automaticBackupService) {
        return new BackupRoutesHandler(automaticBackupService);
    }
}

