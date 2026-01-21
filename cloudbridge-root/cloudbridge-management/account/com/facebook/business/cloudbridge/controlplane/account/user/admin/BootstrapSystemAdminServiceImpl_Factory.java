/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.user.admin;

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminServiceImpl;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class BootstrapSystemAdminServiceImpl_Factory
implements Factory<BootstrapSystemAdminServiceImpl> {
    private final Provider<UserManager> userManagerProvider;
    private final Provider<String> storageBucketNameProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ClusterDataService> clusterDataServiceProvider;
    private final Provider<TenantManager> tenantManagerProvider;

    public BootstrapSystemAdminServiceImpl_Factory(Provider<UserManager> userManagerProvider, Provider<String> storageBucketNameProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<TenantManager> tenantManagerProvider) {
        this.userManagerProvider = userManagerProvider;
        this.storageBucketNameProvider = storageBucketNameProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.clusterDataServiceProvider = clusterDataServiceProvider;
        this.tenantManagerProvider = tenantManagerProvider;
    }

    public BootstrapSystemAdminServiceImpl get() {
        return BootstrapSystemAdminServiceImpl_Factory.newInstance((UserManager)this.userManagerProvider.get(), (String)this.storageBucketNameProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (ClusterDataService)this.clusterDataServiceProvider.get(), (TenantManager)this.tenantManagerProvider.get());
    }

    public static BootstrapSystemAdminServiceImpl_Factory create(Provider<UserManager> userManagerProvider, Provider<String> storageBucketNameProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ClusterDataService> clusterDataServiceProvider, Provider<TenantManager> tenantManagerProvider) {
        return new BootstrapSystemAdminServiceImpl_Factory(userManagerProvider, storageBucketNameProvider, clusterMetadataProvider, clusterDataServiceProvider, tenantManagerProvider);
    }

    public static BootstrapSystemAdminServiceImpl newInstance(UserManager userManager, String storageBucketName, ClusterMetadata clusterMetadata, ClusterDataService clusterDataService, TenantManager tenantManager) {
        return new BootstrapSystemAdminServiceImpl(userManager, storageBucketName, clusterMetadata, clusterDataService, tenantManager);
    }
}

