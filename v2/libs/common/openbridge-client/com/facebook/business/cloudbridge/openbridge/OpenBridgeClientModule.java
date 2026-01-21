/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.Binds
 *  dagger.Module
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainServiceImpl;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientImpl;
import dagger.Binds;
import dagger.Module;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientModule;", "", "bindOpenBridgeClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "impl", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientImpl;", "bindOpenBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainServiceImpl;", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
public interface OpenBridgeClientModule {
    @Binds
    @Singleton
    @NotNull
    public OpenBridgeClient bindOpenBridgeClient(@NotNull OpenBridgeClientImpl var1);

    @Binds
    @Singleton
    @NotNull
    public OpenBridgeClientDomainService bindOpenBridgeClientDomainService(@NotNull OpenBridgeClientDomainServiceImpl var1);
}

