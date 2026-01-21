/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserData
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.handler.HubDataMigrationDataHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserData;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import java.io.Serializable;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0094@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/handler/HubDataMigrationDataHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "userDataBackupService", "Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "dataMigrationAuthService", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthService;", "(Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthService;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class HubDataMigrationDataHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final UserDataBackupService userDataBackupService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final DataMigrationAuthService dataMigrationAuthService;
    @NotNull
    private static final String TENANT_ID_ATTR = "tenantId";

    @Inject
    public HubDataMigrationDataHandler(@NotNull UserDataBackupService userDataBackupService, @NotNull ClusterMetadata clusterMetadata, @NotNull TenantDbDao tenantDbDao, @NotNull DataMigrationAuthService dataMigrationAuthService) {
        Intrinsics.checkNotNullParameter((Object)userDataBackupService, (String)"userDataBackupService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthService, (String)"dataMigrationAuthService");
        this.userDataBackupService = userDataBackupService;
        this.clusterMetadata = clusterMetadata;
        this.tenantDbDao = tenantDbDao;
        this.dataMigrationAuthService = dataMigrationAuthService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        block16: {
            if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
            var10_3 = $completion;
            if ((var10_3.label & -2147483648) != 0) {
                var10_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    /* synthetic */ Object result;
                    final /* synthetic */ HubDataMigrationDataHandler this$0;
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
            var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    tenantId = ctx.request().formAttributes().get("tenantId");
                    var4_7 = tenantId;
                    if (var4_7 == null || StringsKt.isBlank((CharSequence)var4_7) != false) {
                        ctx.fail(HttpResponseStatus.BAD_REQUEST.code());
                        return Unit.INSTANCE;
                    }
                    Intrinsics.checkNotNull((Object)tenantId);
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = tenantId;
                    $continuation.label = 1;
                    v0 = this.dataMigrationAuthService.canUserAccess(tenantId, ctx, (Continuation)$continuation);
                    if (v0 == var11_5) {
                        return var11_5;
                    }
                    ** GOTO lbl32
                }
                case 1: {
                    tenantId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (HubDataMigrationDataHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl32:
                    // 2 sources

                    if (!(canAccess = ((Boolean)v0).booleanValue())) {
                        ctx.response().setStatusCode(401).end();
                        return Unit.INSTANCE;
                    }
                    Intrinsics.checkNotNull((Object)tenantId);
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = tenantId;
                    $continuation.label = 2;
                    v1 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                    if (v1 == var11_5) {
                        return var11_5;
                    }
                    ** GOTO lbl51
                }
                case 2: {
                    tenantId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (HubDataMigrationDataHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl51:
                    // 2 sources

                    if ((v2 = (Tenant)v1) == null || (v2 = TenantEntityUtilKt.toTenant((Tenant)v2)) == null) {
                        throw new NoSuchElementException("Tenant not found");
                    }
                    tenant = v2;
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = tenantId;
                    $continuation.L$3 = tenant;
                    $continuation.label = 3;
                    v3 = this.dataMigrationAuthService.isAgencyUser(ctx, (Continuation)$continuation);
                    if (v3 == var11_5) {
                        return var11_5;
                    }
                    ** GOTO lbl70
                }
                case 3: {
                    tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$3;
                    tenantId = (String)$continuation.L$2;
                    ctx = (RoutingContext)$continuation.L$1;
                    this = (HubDataMigrationDataHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl70:
                    // 2 sources

                    if (!(isAgencyAdmin = ((Boolean)v3).booleanValue())) break;
                    Intrinsics.checkNotNull((Object)tenantId);
                    $continuation.L$0 = ctx;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.label = 4;
                    v4 = this.userDataBackupService.getUserDataForTenant(tenantId, (Continuation<? super List<UserData>>)$continuation);
                    if (v4 == var11_5) {
                        return var11_5;
                    }
                    ** GOTO lbl86
                }
                case 4: {
                    tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                    ctx = (RoutingContext)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl86:
                    // 2 sources

                    v5 = (List)v4;
                    break block16;
                }
            }
            v5 = CollectionsKt.emptyList();
        }
        userData = v5;
        message = JsonObject.mapFrom((Object)new HubTenantData(userData, tenant));
        ctx.response().end(Json.encodePrettily((Object)message));
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/handler/HubDataMigrationDataHandler$Companion;", "", "()V", "TENANT_ID_ATTR", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

