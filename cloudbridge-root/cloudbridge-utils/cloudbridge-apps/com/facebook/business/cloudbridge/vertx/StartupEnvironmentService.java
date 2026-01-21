/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.vertx.StartupEnvironmentService;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\nJ6\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\r\u001a\u00020\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\fH\u0086@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/vertx/StartupEnvironmentService;", "", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;)V", "initCognitoEnv", "", "cognitoUserPoolId", "", "cognitoAdminAppClientId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mergeEnv", "", "clusterDataKey", "incomingEnv", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
public final class StartupEnvironmentService {
    @NotNull
    private final ClusterDataService clusterDataService;

    @Inject
    public StartupEnvironmentService(@NotNull ClusterDataService clusterDataService) {
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        this.clusterDataService = clusterDataService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object mergeEnv(@NotNull String var1_1, @NotNull Map<String, String> var2_2, @NotNull Continuation<? super Map<String, String>> $completion) {
        block12: {
            if (!($completion instanceof mergeEnv.1)) ** GOTO lbl-1000
            var7_4 = $completion;
            if ((var7_4.label & -2147483648) != 0) {
                var7_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    /* synthetic */ Object result;
                    final /* synthetic */ StartupEnvironmentService this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.mergeEnv(null, null, (Continuation<? super Map<String, String>>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = clusterDataKey;
                    $continuation.L$2 = incomingEnv;
                    $continuation.label = 1;
                    v0 = this.clusterDataService.isDataEntryAvailable(clusterDataKey, (Continuation)$continuation);
                    if (v0 == var8_6) {
                        return var8_6;
                    }
                    ** GOTO lbl26
                }
                case 1: {
                    incomingEnv = (Map)$continuation.L$2;
                    clusterDataKey = (String)$continuation.L$1;
                    this = (StartupEnvironmentService)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl26:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = clusterDataKey;
                    $continuation.L$2 = incomingEnv;
                    $continuation.label = 2;
                    v1 = this.clusterDataService.getDataEntry(clusterDataKey, (Continuation)$continuation);
                    if (v1 == var8_6) {
                        return var8_6;
                    }
                    ** GOTO lbl41
                }
                case 2: {
                    incomingEnv = (Map)$continuation.L$2;
                    clusterDataKey = (String)$continuation.L$1;
                    this = (StartupEnvironmentService)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl41:
                    // 2 sources

                    v2 = (Map)v1;
                    break block12;
                }
            }
            v2 = MapsKt.emptyMap();
        }
        existingEnv = v2;
        mergedEnv = MapsKt.plus((Map)existingEnv, (Map)incomingEnv);
        if (!Intrinsics.areEqual((Object)mergedEnv, (Object)existingEnv)) {
            $continuation.L$0 = mergedEnv;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.label = 3;
            v3 = this.clusterDataService.createOrReplaceDataEntry(clusterDataKey, mergedEnv, (Continuation)$continuation);
            if (v3 == var8_6) {
                return var8_6;
            }
        }
        ** GOTO lbl60
        {
            case 3: {
                mergedEnv = (Map)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl60:
                // 2 sources

                return mergedEnv;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object initCognitoEnv(@Nullable String cognitoUserPoolId, @NotNull String cognitoAdminAppClientId, @NotNull Continuation<? super Unit> $completion) {
        String string = cognitoUserPoolId;
        if (string != null) {
            String it = string;
            boolean bl = false;
            CognitoCredentialsManager cognitoCredentialsManager = new CognitoCredentialsManager(this.clusterDataService);
            Object object = cognitoCredentialsManager.storeCredentials(cognitoUserPoolId, cognitoAdminAppClientId, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
        }
        return Unit.INSTANCE;
    }
}

