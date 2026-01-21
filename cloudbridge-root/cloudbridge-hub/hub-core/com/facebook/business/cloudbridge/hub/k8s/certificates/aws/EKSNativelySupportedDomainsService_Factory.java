/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.aws.ACMManager
 *  com.facebook.business.cloudbridge.aws.ALBManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.aws;

import com.facebook.business.cloudbridge.aws.ACMManager;
import com.facebook.business.cloudbridge.aws.ALBManager;
import com.facebook.business.cloudbridge.hub.k8s.certificates.aws.EKSNativelySupportedDomainsService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EKSNativelySupportedDomainsService_Factory
implements Factory<EKSNativelySupportedDomainsService> {
    private final Provider<ALBManager> albManagerProvider;
    private final Provider<ACMManager> acmManagerProvider;

    public EKSNativelySupportedDomainsService_Factory(Provider<ALBManager> albManagerProvider, Provider<ACMManager> acmManagerProvider) {
        this.albManagerProvider = albManagerProvider;
        this.acmManagerProvider = acmManagerProvider;
    }

    public EKSNativelySupportedDomainsService get() {
        return EKSNativelySupportedDomainsService_Factory.newInstance((ALBManager)this.albManagerProvider.get(), (ACMManager)this.acmManagerProvider.get());
    }

    public static EKSNativelySupportedDomainsService_Factory create(Provider<ALBManager> albManagerProvider, Provider<ACMManager> acmManagerProvider) {
        return new EKSNativelySupportedDomainsService_Factory(albManagerProvider, acmManagerProvider);
    }

    public static EKSNativelySupportedDomainsService newInstance(ALBManager albManager, ACMManager acmManager) {
        return new EKSNativelySupportedDomainsService(albManager, acmManager);
    }
}

