/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetchingEnvironment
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
package com.facebook.business.cloudbridge.graphql.controlplane.auth;

import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.AuthorizationHandler;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetchingEnvironment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J@\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0086@\u00a2\u0006\u0002\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0082@\u00a2\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0018J \u0010\u0019\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0082@\u00a2\u0006\u0002\u0010\u001aJ6\u0010\u001b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u001cJ.\u0010\u001d\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthorizationHandler;", "", "authManager", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;", "dataMigrationAuthManager", "Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AuthManager;Lcom/facebook/business/cloudbridge/controlplane/account/inframigration/DataMigrationAuthManager;)V", "checkAuthorization", "", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "permission", "", "accessLevel", "allowMetaAccess", "", "allowPartnerAccess", "resourceType", "(Lgraphql/schema/DataFetchingEnvironment;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRoleAction", "Lcom/facebook/business/cloudbridge/datamodel/role/RoleAction;", "handleMigrationAuth", "(Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePartnerAuth", "(Lgraphql/schema/DataFetchingEnvironment;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleSpecialResourceAuth", "(Lgraphql/schema/DataFetchingEnvironment;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleStandardAuth", "(Lgraphql/schema/DataFetchingEnvironment;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleTenantAuth", "(Lgraphql/schema/DataFetchingEnvironment;Ljava/lang/String;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class AuthorizationHandler {
    @NotNull
    private final AuthManager authManager;
    @NotNull
    private final DataMigrationAuthManager dataMigrationAuthManager;

    public AuthorizationHandler(@NotNull AuthManager authManager, @NotNull DataMigrationAuthManager dataMigrationAuthManager) {
        Intrinsics.checkNotNullParameter((Object)authManager, (String)"authManager");
        Intrinsics.checkNotNullParameter((Object)dataMigrationAuthManager, (String)"dataMigrationAuthManager");
        this.authManager = authManager;
        this.dataMigrationAuthManager = dataMigrationAuthManager;
    }

    @Nullable
    public final Object checkAuthorization(@NotNull DataFetchingEnvironment environment, @NotNull String permission, @NotNull String accessLevel, boolean allowMetaAccess, boolean allowPartnerAccess, @Nullable String resourceType, @NotNull Continuation<? super Unit> $completion) {
        if (Intrinsics.areEqual((Object)resourceType, (Object)"MIGRATION")) {
            Object object = this.handleSpecialResourceAuth(environment, resourceType, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        Object object = this.handleStandardAuth(environment, permission, accessLevel, allowMetaAccess, allowPartnerAccess, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object handleSpecialResourceAuth(DataFetchingEnvironment environment, String resourceType, Continuation<? super Unit> $completion) {
        if (Intrinsics.areEqual((Object)resourceType, (Object)"MIGRATION")) {
            Object object = this.handleMigrationAuth(environment, $completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        throw new ForbiddenSGException("Unknown resource type: " + resourceType, null, 2, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object handleMigrationAuth(DataFetchingEnvironment var1_1, Continuation<? super Unit> $completion) {
        block8: {
            if (!($completion instanceof handleMigrationAuth.1)) ** GOTO lbl-1000
            var6_3 = $completion;
            if ((var6_3.label & -2147483648) != 0) {
                var6_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    /* synthetic */ Object result;
                    final /* synthetic */ AuthorizationHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return AuthorizationHandler.access$handleMigrationAuth(this.this$0, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = inputMap = (Map)environment.getArgument("input");
                    v1 = migrationId = v0 != null ? (String)v0.get("migrationId") : (String)environment.getArgument("migrationId");
                    if (migrationId == null) break;
                    $continuation.label = 1;
                    v2 = this.dataMigrationAuthManager.canUserAdminMigration(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)environment), migrationId, (Continuation)$continuation);
                    if (v2 == var7_5) {
                        return var7_5;
                    }
                    ** GOTO lbl23
                }
                case 1: {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl23:
                    // 2 sources

                    if (!((Boolean)v2).booleanValue()) {
                        throw new ForbiddenSGException("User is not authorized to the fetch tenant migration data", null, 2, null);
                    }
                    break block8;
                }
            }
            throw new ForbiddenSGException("Invalid migration Id", null, 2, null);
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final Object handleStandardAuth(DataFetchingEnvironment environment, String permission, String accessLevel, boolean allowMetaAccess, boolean allowPartnerAccess, Continuation<? super Unit> $completion) {
        block6: {
            String string = accessLevel;
            switch (string.hashCode()) {
                case -74946392: {
                    if (string.equals("PARTNER")) break;
                    throw new ForbiddenSGException("Unknown access level: " + accessLevel, null, 2, null);
                }
                case -1979464429: {
                    if (!string.equals("TENANT_ADMIN_OR_PARTNER_MANAGE")) {
                        throw new ForbiddenSGException("Unknown access level: " + accessLevel, null, 2, null);
                    }
                    break block6;
                }
                case -1824006998: {
                    if (!string.equals("TENANT")) throw new ForbiddenSGException("Unknown access level: " + accessLevel, null, 2, null);
                    Object object = this.handleTenantAuth(environment, permission, allowMetaAccess, allowPartnerAccess, $completion);
                    if (object != IntrinsicsKt.getCOROUTINE_SUSPENDED()) return Unit.INSTANCE;
                    return object;
                }
            }
            Object object = this.handlePartnerAuth(environment, permission, allowMetaAccess, $completion);
            if (object != IntrinsicsKt.getCOROUTINE_SUSPENDED()) return Unit.INSTANCE;
            return object;
        }
        Object object = this.authManager.isAuthOnTenantAdminOrPartnerManage(environment, allowMetaAccess, $completion);
        if (object != IntrinsicsKt.getCOROUTINE_SUSPENDED()) return Unit.INSTANCE;
        return object;
        throw new ForbiddenSGException("Unknown access level: " + accessLevel, null, 2, null);
    }

    private final Object handleTenantAuth(DataFetchingEnvironment environment, String permission, boolean allowMetaAccess, boolean allowPartnerAccess, Continuation<? super Unit> $completion) {
        RoleAction roleAction = this.getRoleAction(permission);
        Object object = this.authManager.isAuthOnTenant(roleAction, environment, allowMetaAccess, allowPartnerAccess, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object handlePartnerAuth(DataFetchingEnvironment environment, String permission, boolean allowMetaAccess, Continuation<? super Unit> $completion) {
        RoleAction roleAction = this.getRoleAction(permission);
        Object object = this.authManager.isAuthOnPartner(roleAction, environment, allowMetaAccess, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final RoleAction getRoleAction(String permission) {
        block7: {
            block6: {
                var2_2 = permission;
                switch (var2_2.hashCode()) {
                    case -2028105371: {
                        if (var2_2.equals("MANAGE")) break;
                        ** break;
                    }
                    case 62130991: {
                        if (!var2_2.equals("ADMIN")) {
                            ** break;
                        }
                        break block6;
                    }
                    case 2634405: {
                        if (!var2_2.equals("VIEW")) ** break;
                        v0 = RoleAction.VIEW;
                        break block7;
                    }
                }
                v0 = RoleAction.MANAGE;
                break block7;
            }
            v0 = RoleAction.ADMIN;
            break block7;
lbl19:
            // 4 sources

            v0 = RoleAction.ADMIN;
        }
        return v0;
    }

    public static final /* synthetic */ Object access$handleSpecialResourceAuth(AuthorizationHandler $this, DataFetchingEnvironment environment, String resourceType, Continuation $completion) {
        return $this.handleSpecialResourceAuth(environment, resourceType, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$handleMigrationAuth(AuthorizationHandler $this, DataFetchingEnvironment environment, Continuation $completion) {
        return $this.handleMigrationAuth(environment, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$handleStandardAuth(AuthorizationHandler $this, DataFetchingEnvironment environment, String permission, String accessLevel, boolean allowMetaAccess, boolean allowPartnerAccess, Continuation $completion) {
        return $this.handleStandardAuth(environment, permission, accessLevel, allowMetaAccess, allowPartnerAccess, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$handleTenantAuth(AuthorizationHandler $this, DataFetchingEnvironment environment, String permission, boolean allowMetaAccess, boolean allowPartnerAccess, Continuation $completion) {
        return $this.handleTenantAuth(environment, permission, allowMetaAccess, allowPartnerAccess, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$handlePartnerAuth(AuthorizationHandler $this, DataFetchingEnvironment environment, String permission, boolean allowMetaAccess, Continuation $completion) {
        return $this.handlePartnerAuth(environment, permission, allowMetaAccess, (Continuation<? super Unit>)$completion);
    }
}

