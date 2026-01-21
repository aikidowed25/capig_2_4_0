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
package com.facebook.business.cloudbridge.hub.web.cert;

import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateManager;
import com.facebook.business.cloudbridge.hub.web.cert.CertificateManagementHandler;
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
public final class CertificateManagementHandler_Factory
implements Factory<CertificateManagementHandler> {
    private final Provider<CertificateManager> certificateManagerProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public CertificateManagementHandler_Factory(Provider<CertificateManager> certificateManagerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.certificateManagerProvider = certificateManagerProvider;
        this.executorProvider = executorProvider;
    }

    public CertificateManagementHandler get() {
        CertificateManagementHandler instance = CertificateManagementHandler_Factory.newInstance((CertificateManager)this.certificateManagerProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static CertificateManagementHandler_Factory create(Provider<CertificateManager> certificateManagerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new CertificateManagementHandler_Factory(certificateManagerProvider, executorProvider);
    }

    public static CertificateManagementHandler newInstance(CertificateManager certificateManager) {
        return new CertificateManagementHandler(certificateManager);
    }
}

