/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.handler.SessionHandler
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.handler;

import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.handler.CloudbridgePartnerAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.handler.CloudbridgeUserAuthHandler;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.handler.SessionHandler;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0012\u0010\t\u001a\u00020\n*\u00020\u000bH\u0084@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgePartnerAuthHandler;", "Lcom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgeUserAuthHandler;", "sessionHandler", "Lio/vertx/ext/web/handler/SessionHandler;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "roleAction", "Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "(Lio/vertx/ext/web/handler/SessionHandler;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;)V", "isAuthorizedOnPartner", "", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudbridgePartnerAuthHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudbridgePartnerAuthHandler.kt\ncom/facebook/business/cloudbridge/controlplane/account/handler/CloudbridgePartnerAuthHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,21:1\n1#2:22\n*E\n"})
public abstract class CloudbridgePartnerAuthHandler
extends CloudbridgeUserAuthHandler {
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final RoleAction roleAction;

    public CloudbridgePartnerAuthHandler(@NotNull SessionHandler sessionHandler, @NotNull AuthzEngine authzEngine, @NotNull RoleAction roleAction) {
        Intrinsics.checkNotNullParameter((Object)sessionHandler, (String)"sessionHandler");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)roleAction, (String)"roleAction");
        super(sessionHandler);
        this.authzEngine = authzEngine;
        this.roleAction = roleAction;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected final Object isAuthorizedOnPartner(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isAuthorizedOnPartner.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgePartnerAuthHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.isAuthorizedOnPartner(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$isAuthorizedOnPartner.request().pause();
                roleStore = new RoutingContextRoleStore($this$isAuthorizedOnPartner);
                $continuation.L$0 = $this$isAuthorizedOnPartner;
                $continuation.label = 1;
                v0 = AuthzEngine.isAuthorizedOnPartner$default(this.authzEngine, this.roleAction, roleStore, false, (Continuation)$continuation, 4, null);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                $this$isAuthorizedOnPartner = (RoutingContext)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                var4_7 = v0;
                ((Boolean)var4_7).booleanValue();
                $i$a$-also-CloudbridgePartnerAuthHandler$isAuthorizedOnPartner$2 = false;
                $this$isAuthorizedOnPartner.request().resume();
                return var4_7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

