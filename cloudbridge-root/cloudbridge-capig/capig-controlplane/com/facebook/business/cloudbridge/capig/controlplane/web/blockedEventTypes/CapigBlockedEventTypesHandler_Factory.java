/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes;

import com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigBlockedEventTypesHandler_Factory
implements Factory<CapigBlockedEventTypesHandler> {
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheWrapperProvider;
    private final Provider<BlockedEventTypesHelper> blockedEventTypesHelperProvider;

    public CapigBlockedEventTypesHandler_Factory(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheWrapperProvider, Provider<BlockedEventTypesHelper> blockedEventTypesHelperProvider) {
        this.dataSourceDbDaoCacheWrapperProvider = dataSourceDbDaoCacheWrapperProvider;
        this.blockedEventTypesHelperProvider = blockedEventTypesHelperProvider;
    }

    public CapigBlockedEventTypesHandler get() {
        return CapigBlockedEventTypesHandler_Factory.newInstance((DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoCacheWrapperProvider.get(), (BlockedEventTypesHelper)this.blockedEventTypesHelperProvider.get());
    }

    public static CapigBlockedEventTypesHandler_Factory create(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheWrapperProvider, Provider<BlockedEventTypesHelper> blockedEventTypesHelperProvider) {
        return new CapigBlockedEventTypesHandler_Factory(dataSourceDbDaoCacheWrapperProvider, blockedEventTypesHelperProvider);
    }

    public static CapigBlockedEventTypesHandler newInstance(DataSourceDbDaoCacheWrapper dataSourceDbDaoCacheWrapper, BlockedEventTypesHelper blockedEventTypesHelper) {
        return new CapigBlockedEventTypesHandler(dataSourceDbDaoCacheWrapper, blockedEventTypesHelper);
    }
}

