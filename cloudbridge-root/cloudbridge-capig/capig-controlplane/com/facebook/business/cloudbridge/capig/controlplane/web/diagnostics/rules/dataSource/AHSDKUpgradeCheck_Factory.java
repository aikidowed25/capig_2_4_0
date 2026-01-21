/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.AHSDKUpgradeCheck;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class AHSDKUpgradeCheck_Factory
implements Factory<AHSDKUpgradeCheck> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheProvider;
    private final Provider<String> graphApiBaseUrlProvider;

    public AHSDKUpgradeCheck_Factory(Provider<WebClient> webClientProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheProvider, Provider<String> graphApiBaseUrlProvider) {
        this.webClientProvider = webClientProvider;
        this.dataSourceDbDaoCacheProvider = dataSourceDbDaoCacheProvider;
        this.graphApiBaseUrlProvider = graphApiBaseUrlProvider;
    }

    public AHSDKUpgradeCheck get() {
        return AHSDKUpgradeCheck_Factory.newInstance((WebClient)this.webClientProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoCacheProvider.get(), (String)this.graphApiBaseUrlProvider.get());
    }

    public static AHSDKUpgradeCheck_Factory create(Provider<WebClient> webClientProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheProvider, Provider<String> graphApiBaseUrlProvider) {
        return new AHSDKUpgradeCheck_Factory(webClientProvider, dataSourceDbDaoCacheProvider, graphApiBaseUrlProvider);
    }

    public static AHSDKUpgradeCheck newInstance(WebClient webClient, DataSourceDbDaoCacheWrapper dataSourceDbDaoCache, String graphApiBaseUrl) {
        return new AHSDKUpgradeCheck(webClient, dataSourceDbDaoCache, graphApiBaseUrl);
    }
}

