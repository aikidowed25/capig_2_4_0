/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import com.facebook.business.cloudbridge.hub.k8s.certificates.CertificateBootstrapTask;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CertificateBootstrapTask_Factory
implements Factory<CertificateBootstrapTask> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;

    public CertificateBootstrapTask_Factory(Provider<ConfigDao> configDaoProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        this.configDaoProvider = configDaoProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
    }

    public CertificateBootstrapTask get() {
        return CertificateBootstrapTask_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get());
    }

    public static CertificateBootstrapTask_Factory create(Provider<ConfigDao> configDaoProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        return new CertificateBootstrapTask_Factory(configDaoProvider, ingressDomainServiceProvider);
    }

    public static CertificateBootstrapTask newInstance(ConfigDao configDao, IngressDomainService ingressDomainService) {
        return new CertificateBootstrapTask(configDao, ingressDomainService);
    }
}

