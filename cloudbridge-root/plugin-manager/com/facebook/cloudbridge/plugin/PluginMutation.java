/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.NotAuthorizedSGException
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  graphql.execution.DataFetcherResult
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.cloudbridge.plugin;

import com.facebook.business.cloudbridge.commons.web.error.NotAuthorizedSGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.cloudbridge.plugin.PluginMutation;
import com.facebook.cloudbridge.plugin.dataobjects.UpdatePluginResultDTO;
import graphql.execution.DataFetcherResult;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J,\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u00a4@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/cloudbridge/plugin/PluginMutation;", "", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;)V", "update", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/cloudbridge/plugin/dataobjects/UpdatePluginResultDTO;", "pluginInstalled", "", "isDryRun", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(ZZLio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateImpl", "signals.cloudbridge.cloudbridge-root.plugin-manager.jar-java17"})
public abstract class PluginMutation {
    @NotNull
    private final AuthzEngine authzEngine;

    public PluginMutation(@NotNull AuthzEngine authzEngine) {
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        this.authzEngine = authzEngine;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object update(boolean var1_1, boolean var2_2, @NotNull RoutingContext var3_3, @NotNull Continuation<? super DataFetcherResult<UpdatePluginResultDTO>> $completion) {
        if (!($completion instanceof update.1)) ** GOTO lbl-1000
        var6_5 = $completion;
        if ((var6_5.label & -2147483648) != 0) {
            var6_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                boolean Z$1;
                /* synthetic */ Object result;
                final /* synthetic */ PluginMutation this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.update(false, false, null, (Continuation<? super DataFetcherResult<UpdatePluginResultDTO>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.Z$0 = pluginInstalled;
                $continuation.Z$1 = isDryRun;
                $continuation.label = 1;
                v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (RoleStore)((RoleStore)new RoutingContextRoleStore(ctx)), (boolean)false, (Continuation)$continuation, (int)4, null);
                if (v0 == var7_7) {
                    return var7_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                isDryRun = $continuation.Z$1;
                pluginInstalled = $continuation.Z$0;
                ctx = (RoutingContext)$continuation.L$1;
                this = (PluginMutation)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new NotAuthorizedSGException("User is not authorized to manage plugins", null, 2, null);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.updateImpl(pluginInstalled != false, isDryRun != false, ctx, (Continuation<? super DataFetcherResult<UpdatePluginResultDTO>>)$continuation);
                if (v1 == var7_7) {
                    return var7_7;
                }
                ** GOTO lbl40
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl40:
                // 2 sources

                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    protected abstract Object updateImpl(boolean var1, boolean var2, @NotNull RoutingContext var3, @NotNull Continuation<? super DataFetcherResult<UpdatePluginResultDTO>> var4);
}

