/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.cloud.run.v2.ServicesClient
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge;

import com.google.cloud.run.v2.ServicesClient;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/GCPInfraCoreModule;", "", "()V", "provideCloudRunServiceClient", "Lcom/google/cloud/run/v2/ServicesClient;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-gcp.jar-java17"})
public final class GCPInfraCoreModule {
    @Provides
    @Singleton
    @Named(value="CloudRunServiceClient")
    @NotNull
    public final ServicesClient provideCloudRunServiceClient() {
        ServicesClient servicesClient = ServicesClient.create();
        Intrinsics.checkNotNullExpressionValue((Object)servicesClient, (String)"create(...)");
        return servicesClient;
    }
}

