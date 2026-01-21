/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  dagger.Module
 *  dagger.Provides
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAuthProvider;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAuthProvider;
import com.facebook.business.cloudbridge.controlplane.account.headless.ConfigHeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import dagger.Module;
import dagger.Provides;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@CoverageIgnore(reason="Tests for all the interfaces are added separately.")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0007J,\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0007J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\bH\u0007\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/AccountAuthProviderModule;", "", "()V", "providesAccountManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "cognitoAccountManagementService", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoAccountManagementService;", "configAccountManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/auth/ConfigAccountManagementService;", "providesCredentialsAuthProvider", "Lio/vertx/ext/auth/authentication/AuthenticationProvider;", "configAuthProvider", "Lcom/facebook/business/cloudbridge/controlplane/account/auth/ConfigAuthProvider;", "cognitoAuthProvider", "Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoAuthProvider;", "providesHeadlessClientManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "configHeadlessClientManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/ConfigHeadlessClientManagementService;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class AccountAuthProviderModule {
    @Provides
    @NotNull
    public final AuthenticationProvider providesCredentialsAuthProvider(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<ConfigAuthProvider> configAuthProvider, @NotNull Provider<CognitoAuthProvider> cognitoAuthProvider) {
        boolean isLcs;
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(configAuthProvider, (String)"configAuthProvider");
        Intrinsics.checkNotNullParameter(cognitoAuthProvider, (String)"cognitoAuthProvider");
        boolean bl = isLcs = clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER;
        if (isLcs) {
            Object object = cognitoAuthProvider.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            return (AuthenticationProvider)object;
        }
        Object object = configAuthProvider.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (AuthenticationProvider)object;
    }

    @Provides
    @NotNull
    public final AccountManagementService providesAccountManagementService(@NotNull ClusterMetadata clusterMetadata, @NotNull Provider<CognitoAccountManagementService> cognitoAccountManagementService, @NotNull Provider<ConfigAccountManagementService> configAccountManagementService) {
        boolean isLcs;
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter(cognitoAccountManagementService, (String)"cognitoAccountManagementService");
        Intrinsics.checkNotNullParameter(configAccountManagementService, (String)"configAccountManagementService");
        boolean bl = isLcs = clusterMetadata.getClusterType() == ClusterType.AWS_APPRUNNER;
        if (isLcs) {
            Object object = cognitoAccountManagementService.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            return (AccountManagementService)object;
        }
        Object object = configAccountManagementService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (AccountManagementService)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final HeadlessClientManagementService providesHeadlessClientManagementService(@NotNull Provider<ConfigHeadlessClientManagementService> configHeadlessClientManagementService) {
        Intrinsics.checkNotNullParameter(configHeadlessClientManagementService, (String)"configHeadlessClientManagementService");
        Object object = configHeadlessClientManagementService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (HeadlessClientManagementService)object;
    }
}

