/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.cognito;

import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CognitoCredentialsManager_Factory
implements Factory<CognitoCredentialsManager> {
    private final Provider<ClusterDataService> clusterDataServiceProvider;

    public CognitoCredentialsManager_Factory(Provider<ClusterDataService> clusterDataServiceProvider) {
        this.clusterDataServiceProvider = clusterDataServiceProvider;
    }

    public CognitoCredentialsManager get() {
        return CognitoCredentialsManager_Factory.newInstance((ClusterDataService)this.clusterDataServiceProvider.get());
    }

    public static CognitoCredentialsManager_Factory create(Provider<ClusterDataService> clusterDataServiceProvider) {
        return new CognitoCredentialsManager_Factory(clusterDataServiceProvider);
    }

    public static CognitoCredentialsManager newInstance(ClusterDataService clusterDataService) {
        return new CognitoCredentialsManager(clusterDataService);
    }
}

