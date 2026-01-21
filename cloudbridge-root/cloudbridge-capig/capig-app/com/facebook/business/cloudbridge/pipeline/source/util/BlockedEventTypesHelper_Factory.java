/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.util;

import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BlockedEventTypesHelper_Factory
implements Factory<BlockedEventTypesHelper> {
    private final Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider;

    public BlockedEventTypesHelper_Factory(Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider) {
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
    }

    public BlockedEventTypesHelper get() {
        return BlockedEventTypesHelper_Factory.newInstance((PipelineDbDaoCacheWrapper)this.pipelineDbDaoProvider.get());
    }

    public static BlockedEventTypesHelper_Factory create(Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoProvider) {
        return new BlockedEventTypesHelper_Factory(pipelineDbDaoProvider);
    }

    public static BlockedEventTypesHelper newInstance(PipelineDbDaoCacheWrapper pipelineDbDao) {
        return new BlockedEventTypesHelper(pipelineDbDao);
    }
}

