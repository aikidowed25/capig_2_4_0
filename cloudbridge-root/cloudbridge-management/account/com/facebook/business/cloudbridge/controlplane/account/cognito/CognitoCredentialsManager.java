/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.cognito;

import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoCredentialsManager;", "", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;)V", "getAdminAppClientId", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserPoolId", "storeCredentials", "", "userPoolId", "adminAppClientId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class CognitoCredentialsManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private static final String DATA_ENTRY_NAME = "cognito-credentials";
    @NotNull
    private static final String USER_POOL_ID_DATA_KEY = "user-pool-id";
    @NotNull
    private static final String ADMIN_APP_CLIENT_ID_DATA_KEY = "admin-app-client-id";

    @Inject
    public CognitoCredentialsManager(@NotNull ClusterDataService clusterDataService) {
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        this.clusterDataService = clusterDataService;
    }

    @Nullable
    public final Object storeCredentials(@NotNull String userPoolId2, @NotNull String adminAppClientId, @NotNull Continuation<? super Unit> $completion) {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)USER_POOL_ID_DATA_KEY, (Object)userPoolId2), TuplesKt.to((Object)ADMIN_APP_CLIENT_ID_DATA_KEY, (Object)adminAppClientId)};
        Object object = this.clusterDataService.createOrReplaceDataEntry(DATA_ENTRY_NAME, MapsKt.mapOf((Pair[])pairArray), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object getUserPoolId(@NotNull Continuation<? super String> $completion) {
        return this.clusterDataService.getDataValue(DATA_ENTRY_NAME, USER_POOL_ID_DATA_KEY, $completion);
    }

    @Nullable
    public final Object getAdminAppClientId(@NotNull Continuation<? super String> $completion) {
        return this.clusterDataService.getDataValue(DATA_ENTRY_NAME, ADMIN_APP_CLIENT_ID_DATA_KEY, $completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoCredentialsManager$Companion;", "", "()V", "ADMIN_APP_CLIENT_ID_DATA_KEY", "", "DATA_ENTRY_NAME", "USER_POOL_ID_DATA_KEY", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

