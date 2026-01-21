/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.MetaPixelConfigClient
 *  com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.ahPixel;

import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.MetaPixelConfigClient;
import com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhPixelService_Factory
implements Factory<AhPixelService> {
    private final Provider<AhPixelConfigSgwDbManager> sgwDbManagerProvider;
    private final Provider<MetaPixelConfigClient> metaPixelConfigClientProvider;
    private final Provider<BlockedEventTypesHelper> blockedEventTypesHelperProvider;

    public AhPixelService_Factory(Provider<AhPixelConfigSgwDbManager> sgwDbManagerProvider, Provider<MetaPixelConfigClient> metaPixelConfigClientProvider, Provider<BlockedEventTypesHelper> blockedEventTypesHelperProvider) {
        this.sgwDbManagerProvider = sgwDbManagerProvider;
        this.metaPixelConfigClientProvider = metaPixelConfigClientProvider;
        this.blockedEventTypesHelperProvider = blockedEventTypesHelperProvider;
    }

    public AhPixelService get() {
        return AhPixelService_Factory.newInstance((AhPixelConfigSgwDbManager)this.sgwDbManagerProvider.get(), (MetaPixelConfigClient)this.metaPixelConfigClientProvider.get(), (BlockedEventTypesHelper)this.blockedEventTypesHelperProvider.get());
    }

    public static AhPixelService_Factory create(Provider<AhPixelConfigSgwDbManager> sgwDbManagerProvider, Provider<MetaPixelConfigClient> metaPixelConfigClientProvider, Provider<BlockedEventTypesHelper> blockedEventTypesHelperProvider) {
        return new AhPixelService_Factory(sgwDbManagerProvider, metaPixelConfigClientProvider, blockedEventTypesHelperProvider);
    }

    public static AhPixelService newInstance(AhPixelConfigSgwDbManager sgwDbManager, MetaPixelConfigClient metaPixelConfigClient, BlockedEventTypesHelper blockedEventTypesHelper) {
        return new AhPixelService(sgwDbManager, metaPixelConfigClient, blockedEventTypesHelper);
    }
}

