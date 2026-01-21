/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.Module
 *  dagger.Provides
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.module;

import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules.AccessTokenCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules.DataSourceBasedCheck;
import dagger.Module;
import dagger.Provides;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/module/HealthCheckModule;", "", "()V", "provideHealthCheckRuleResources", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/rules/DataSourceBasedCheck;", "accessTokenCheck", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/healthcheck/rules/AccessTokenCheck;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class HealthCheckModule {
    @Provides
    @NotNull
    public final List<DataSourceBasedCheck> provideHealthCheckRuleResources(@NotNull AccessTokenCheck accessTokenCheck) {
        Intrinsics.checkNotNullParameter((Object)accessTokenCheck, (String)"accessTokenCheck");
        return CollectionsKt.listOf((Object)accessTokenCheck);
    }
}

