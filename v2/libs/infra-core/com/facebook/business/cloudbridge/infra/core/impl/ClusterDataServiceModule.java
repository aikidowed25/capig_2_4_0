/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterDataService;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/ClusterDataServiceModule;", "", "()V", "provideClusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "dbClusterDataService", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/infra/core/impl/db/DbClusterDataService;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class ClusterDataServiceModule {
    @Provides
    @NotNull
    public final ClusterDataService provideClusterDataService(@NotNull Provider<DbClusterDataService> dbClusterDataService) {
        Intrinsics.checkNotNullParameter(dbClusterDataService, (String)"dbClusterDataService");
        Object object = dbClusterDataService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (ClusterDataService)object;
    }
}

