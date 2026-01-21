/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.config.ProductConfig
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.info;

import com.facebook.business.cloudbridge.commons.config.ProductConfig;
import com.facebook.business.cloudbridge.hub.web.info.ProductInfoHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ProductInfoHandler_Factory
implements Factory<ProductInfoHandler> {
    private final Provider<ProductConfig> productConfigProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public ProductInfoHandler_Factory(Provider<ProductConfig> productConfigProvider, Provider<ConfigDao> configDaoProvider) {
        this.productConfigProvider = productConfigProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public ProductInfoHandler get() {
        return ProductInfoHandler_Factory.newInstance((ProductConfig)this.productConfigProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static ProductInfoHandler_Factory create(Provider<ProductConfig> productConfigProvider, Provider<ConfigDao> configDaoProvider) {
        return new ProductInfoHandler_Factory(productConfigProvider, configDaoProvider);
    }

    public static ProductInfoHandler newInstance(ProductConfig productConfig, ConfigDao configDao) {
        return new ProductInfoHandler(productConfig, configDao);
    }
}

