/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserData
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.handler.PartnerDataHandler;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserData;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0094@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/handler/PartnerDataHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "userDataBackupService", "Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;", "dataMigrationAuthService", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthService;", "(Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthService;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerDataHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    private final UserDataBackupService userDataBackupService;
    @NotNull
    private final DataMigrationAuthService dataMigrationAuthService;

    @Inject
    public PartnerDataHandler(@NotNull UserDataBackupService userDataBackupService, @NotNull DataMigrationAuthService dataMigrationAuthService) {
        Intrinsics.checkNotNullParameter((Object)userDataBackupService, (String)"userDataBackupService");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthService, (String)"dataMigrationAuthService");
        this.userDataBackupService = userDataBackupService;
        this.dataMigrationAuthService = dataMigrationAuthService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerDataHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.label = 1;
                v0 = this.dataMigrationAuthService.isAgencyUser(ctx, (Continuation)$continuation);
                ** if (v0 != var7_5) goto lbl20
lbl19:
                // 1 sources

                return var7_5;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$1;
                this = (PartnerDataHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    ctx.response().setStatusCode(401).end();
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = ctx;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.userDataBackupService.getUserDataForPartner((Continuation<? super List<UserData>>)$continuation);
                ** if (v1 != var7_5) goto lbl38
lbl37:
                // 1 sources

                return var7_5;
lbl38:
                // 1 sources

                ** GOTO lbl45
            }
            case 2: {
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl45:
                    // 2 sources

                    partnerUserData = (List)v1;
                    message = JsonObject.mapFrom((Object)new PartnerData(partnerUserData));
                    ctx.response().end(Json.encodePrettily((Object)message));
                    return Unit.INSTANCE;
                }
                catch (Exception ex) {
                    ctx.response().setStatusCode(500).end(ex.getMessage());
                    return Unit.INSTANCE;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

