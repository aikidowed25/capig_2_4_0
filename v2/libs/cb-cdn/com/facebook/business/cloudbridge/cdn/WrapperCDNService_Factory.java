/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.CloudflareCDNService;
import com.facebook.business.cloudbridge.cdn.EKSCDNService;
import com.facebook.business.cloudbridge.cdn.GKECDNService;
import com.facebook.business.cloudbridge.cdn.LCSCDNService;
import com.facebook.business.cloudbridge.cdn.WrapperCDNService;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WrapperCDNService_Factory
implements Factory<WrapperCDNService> {
    private final Provider<EKSCDNService> eksCDNServiceProvider;
    private final Provider<LCSCDNService> lcsCDNServiceProvider;
    private final Provider<GKECDNService> gkeCDNServiceProvider;
    private final Provider<CloudflareCDNService> cloudflareCDNServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public WrapperCDNService_Factory(Provider<EKSCDNService> eksCDNServiceProvider, Provider<LCSCDNService> lcsCDNServiceProvider, Provider<GKECDNService> gkeCDNServiceProvider, Provider<CloudflareCDNService> cloudflareCDNServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider) {
        this.eksCDNServiceProvider = eksCDNServiceProvider;
        this.lcsCDNServiceProvider = lcsCDNServiceProvider;
        this.gkeCDNServiceProvider = gkeCDNServiceProvider;
        this.cloudflareCDNServiceProvider = cloudflareCDNServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public WrapperCDNService get() {
        return WrapperCDNService_Factory.newInstance(this.eksCDNServiceProvider, this.lcsCDNServiceProvider, this.gkeCDNServiceProvider, this.cloudflareCDNServiceProvider, (ClusterMetadata)this.clusterMetadataProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static WrapperCDNService_Factory create(Provider<EKSCDNService> eksCDNServiceProvider, Provider<LCSCDNService> lcsCDNServiceProvider, Provider<GKECDNService> gkeCDNServiceProvider, Provider<CloudflareCDNService> cloudflareCDNServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<DomainHelper> domainHelperProvider) {
        return new WrapperCDNService_Factory(eksCDNServiceProvider, lcsCDNServiceProvider, gkeCDNServiceProvider, cloudflareCDNServiceProvider, clusterMetadataProvider, domainHelperProvider);
    }

    public static WrapperCDNService newInstance(Provider<EKSCDNService> eksCDNService, Provider<LCSCDNService> lcsCDNService, Provider<GKECDNService> gkeCDNService, Provider<CloudflareCDNService> cloudflareCDNService, ClusterMetadata clusterMetadata, DomainHelper domainHelper) {
        return new WrapperCDNService(eksCDNService, lcsCDNService, gkeCDNService, cloudflareCDNService, clusterMetadata, domainHelper);
    }
}

