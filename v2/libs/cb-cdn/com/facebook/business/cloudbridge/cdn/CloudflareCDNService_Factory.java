/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  okhttp3.OkHttpClient
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.CloudflareCDNService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudflareCDNService_Factory
implements Factory<CloudflareCDNService> {
    private final Provider<OkHttpClient> okHttpClientProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public CloudflareCDNService_Factory(Provider<OkHttpClient> okHttpClientProvider, Provider<ConfigDao> configDaoProvider) {
        this.okHttpClientProvider = okHttpClientProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public CloudflareCDNService get() {
        return CloudflareCDNService_Factory.newInstance((OkHttpClient)this.okHttpClientProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static CloudflareCDNService_Factory create(Provider<OkHttpClient> okHttpClientProvider, Provider<ConfigDao> configDaoProvider) {
        return new CloudflareCDNService_Factory(okHttpClientProvider, configDaoProvider);
    }

    public static CloudflareCDNService newInstance(OkHttpClient okHttpClient, ConfigDao configDao) {
        return new CloudflareCDNService(okHttpClient, configDao);
    }
}

