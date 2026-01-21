/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dao.pipeline;

import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PipelineDbDaoCacheWrapper_Factory
implements Factory<PipelineDbDaoCacheWrapper> {
    private final Provider<ConfigImageCacheWrapper> configImageCacheProvider;

    public PipelineDbDaoCacheWrapper_Factory(Provider<ConfigImageCacheWrapper> configImageCacheProvider) {
        this.configImageCacheProvider = configImageCacheProvider;
    }

    public PipelineDbDaoCacheWrapper get() {
        return PipelineDbDaoCacheWrapper_Factory.newInstance((ConfigImageCacheWrapper)this.configImageCacheProvider.get());
    }

    public static PipelineDbDaoCacheWrapper_Factory create(Provider<ConfigImageCacheWrapper> configImageCacheProvider) {
        return new PipelineDbDaoCacheWrapper_Factory(configImageCacheProvider);
    }

    public static PipelineDbDaoCacheWrapper newInstance(ConfigImageCacheWrapper configImageCache) {
        return new PipelineDbDaoCacheWrapper(configImageCache);
    }
}

