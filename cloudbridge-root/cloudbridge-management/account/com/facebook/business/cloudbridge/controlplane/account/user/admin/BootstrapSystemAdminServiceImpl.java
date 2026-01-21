/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserCreationResult
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.user.admin;

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminService;
import com.facebook.business.cloudbridge.controlplane.account.user.admin.BootstrapSystemAdminServiceImpl;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.datamodel.user.UserCreationResult;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0014J\u000e\u0010\u0015\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u000e\u0010\u0016\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u001bJ\u0016\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0005H\u0082@\u00a2\u0006\u0002\u0010\u0019J\u0016\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminServiceImpl;", "Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminService;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "storageBucketName", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "(Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;)V", "checkAdminExist", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "Lcom/facebook/business/cloudbridge/datamodel/user/User;", "email", "password", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSetupInstructionsUrl", "isInvitationValid", "reinstateFactoryUser", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setIsInvitationValid", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTenantNameIfExists", "verifyInvite", "invite", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nBootstrapSystemAdminServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BootstrapSystemAdminServiceImpl.kt\ncom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminServiceImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
public final class BootstrapSystemAdminServiceImpl
implements BootstrapSystemAdminService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final String storageBucketName;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private static final String FIRST_ADMIN_ROLE = "agency-admin";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public BootstrapSystemAdminServiceImpl(@NotNull UserManager userManager, @Named(value="storage bucket name") @NotNull String storageBucketName, @NotNull ClusterMetadata clusterMetadata, @NotNull ClusterDataService clusterDataService, @NotNull TenantManager tenantManager) {
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)storageBucketName, (String)"storageBucketName");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        this.userManager = userManager;
        this.storageBucketName = storageBucketName;
        this.clusterMetadata = clusterMetadata;
        this.clusterDataService = clusterDataService;
        this.tenantManager = tenantManager;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object verifyInvite(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof verifyInvite.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ BootstrapSystemAdminServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.verifyInvite(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = invite;
                $continuation.label = 1;
                v0 = this.isInvitationValid((Continuation<? super Boolean>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                invite = (String)$continuation.L$1;
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    return Boxing.boxBoolean((boolean)false);
                }
                $continuation.L$0 = invite;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.clusterDataService.getDataEntry("ADMIN_CONFIG", (Continuation)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                invite = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                systemAdminCreationConfig = (Map)v1;
                return Boxing.boxBoolean((boolean)Intrinsics.areEqual(systemAdminCreationConfig.get("INVITATION_CODE"), (Object)invite));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object create(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super User> $completion) {
        if (!($completion instanceof create.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ BootstrapSystemAdminServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.create(null, null, (Continuation<? super User>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this;
                $this$create_u24lambda_u240 = var4_7;
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$create$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = password;
                $continuation.L$3 = $this$create_u24lambda_u240;
                $continuation.label = 1;
                v0 = $this$create_u24lambda_u240.userManager.createUser(email, (Continuation<? super UserCreationResult>)$continuation);
                ** if (v0 != var10_6) goto lbl26
lbl25:
                // 1 sources

                return var10_6;
lbl26:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$create$2 = false;
                $this$create_u24lambda_u240 = (BootstrapSystemAdminServiceImpl)$continuation.L$3;
                password = (String)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                userCreationResult = (UserCreationResult)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = $this$create_u24lambda_u240;
                $continuation.L$3 = userCreationResult;
                $continuation.label = 2;
                v1 = $this$create_u24lambda_u240.userManager.changePassword(email, password, (Continuation<? super Unit>)$continuation);
                ** if (v1 != var10_6) goto lbl46
lbl45:
                // 1 sources

                return var10_6;
lbl46:
                // 1 sources

                ** GOTO lbl57
            }
            case 2: {
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$create$2 = false;
                userCreationResult = (UserCreationResult)$continuation.L$3;
                $this$create_u24lambda_u240 = (BootstrapSystemAdminServiceImpl)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl57:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = $this$create_u24lambda_u240;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v2 = $this$create_u24lambda_u240.userManager.changeRoleForUser(userCreationResult.getUserId(), null, "agency-admin", (Continuation<? super Unit>)$continuation);
                ** if (v2 != var10_6) goto lbl65
lbl64:
                // 1 sources

                return var10_6;
lbl65:
                // 1 sources

                ** GOTO lbl75
            }
            case 3: {
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$create$2 = false;
                $this$create_u24lambda_u240 = (BootstrapSystemAdminServiceImpl)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl75:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = $this$create_u24lambda_u240;
                $continuation.label = 4;
                v3 = $this$create_u24lambda_u240.setIsInvitationValid(false, (Continuation<? super Unit>)$continuation);
                ** if (v3 != var10_6) goto lbl82
lbl81:
                // 1 sources

                return var10_6;
lbl82:
                // 1 sources

                ** GOTO lbl92
            }
            case 4: {
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$create$2 = false;
                $this$create_u24lambda_u240 = (BootstrapSystemAdminServiceImpl)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl92:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = $this$create_u24lambda_u240;
                $continuation.label = 5;
                v4 = $this$create_u24lambda_u240.updateTenantNameIfExists(email, (Continuation<? super Unit>)$continuation);
                ** if (v4 != var10_6) goto lbl99
lbl98:
                // 1 sources

                return var10_6;
lbl99:
                // 1 sources

                ** GOTO lbl109
            }
            case 5: {
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$create$2 = false;
                $this$create_u24lambda_u240 = (BootstrapSystemAdminServiceImpl)$continuation.L$2;
                email = (String)$continuation.L$1;
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl109:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.L$2 = null;
                $continuation.label = 6;
                v5 = $this$create_u24lambda_u240.userManager.getUser(email, (Continuation<? super User>)$continuation);
                ** if (v5 != var10_6) goto lbl116
lbl115:
                // 1 sources

                return var10_6;
lbl116:
                // 1 sources

                ** GOTO lbl125
            }
            case 6: {
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$create$2 = false;
                email = (String)$continuation.L$1;
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl125:
                    // 2 sources

                    return v5;
                }
                catch (Throwable $i$a$-runCatching-BootstrapSystemAdminServiceImpl$create$2) {
                    var4_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-BootstrapSystemAdminServiceImpl$create$2));
                    v6 = Result.exceptionOrNull-impl((Object)var4_7);
                    if (v6 == null) break;
                    it = v6;
                    $i$a$-getOrElse-BootstrapSystemAdminServiceImpl$create$3 = false;
                    $continuation.L$0 = it;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.label = 7;
                    v7 = this.reinstateFactoryUser(email, (Continuation<? super Unit>)$continuation);
                    if (v7 == var10_6) {
                        return var10_6;
                    }
                    ** GOTO lbl147
                }
            }
            case 7: {
                $i$a$-getOrElse-BootstrapSystemAdminServiceImpl$create$3 = false;
                it = (Throwable)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl147:
                // 2 sources

                throw it;
            }
        }
        throw new KotlinNothingValueException();
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object checkAdminExist(@NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkAdminExist.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ BootstrapSystemAdminServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.checkAdminExist((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.isInvitationValid((Continuation<? super Boolean>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return Boxing.boxBoolean((boolean)((Boolean)v0 == false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getSetupInstructionsUrl(@NotNull Continuation<? super String> $completion) {
        return this.clusterMetadata.getClusterType() == ClusterType.GCP_GKE ? "https://storage.cloud.google.com/" + this.storageBucketName + "/capig-onboarding-guide.html" : "";
    }

    /*
     * Unable to fully structure code
     */
    private final Object isInvitationValid(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isInvitationValid.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ BootstrapSystemAdminServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BootstrapSystemAdminServiceImpl.access$isInvitationValid(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataEntry("ADMIN_CONFIG", (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                systemAdminCreationConfig = (Map)v0;
                v1 = (String)systemAdminCreationConfig.get("INVITATION_VALID");
                return Boxing.boxBoolean((boolean)(v1 != null ? Boolean.parseBoolean(v1) : false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object setIsInvitationValid(boolean var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof setIsInvitationValid.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ BootstrapSystemAdminServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BootstrapSystemAdminServiceImpl.access$setIsInvitationValid(this.this$0, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.Z$0 = isInvitationValid;
                $continuation.label = 1;
                v0 = this.clusterDataService.getDataEntry("ADMIN_CONFIG", (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                isInvitationValid = $continuation.Z$0;
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                systemAdminCreationConfig = (Map)v0;
                newSystemAdminCreationConfig = MapsKt.plus((Map)systemAdminCreationConfig, (Map)MapsKt.mapOf((Pair)TuplesKt.to((Object)"INVITATION_VALID", (Object)String.valueOf(isInvitationValid != false))));
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.clusterDataService.createOrReplaceDataEntry("ADMIN_CONFIG", newSystemAdminCreationConfig, (Continuation)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl35
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object reinstateFactoryUser(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof reinstateFactoryUser.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ BootstrapSystemAdminServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BootstrapSystemAdminServiceImpl.access$reinstateFactoryUser(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = email;
                $continuation.label = 1;
                v0 = this.userManager.checkIfUserExists(email, (Continuation<? super Boolean>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                email = (String)$continuation.L$1;
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) ** GOTO lbl47
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.userManager.getUser(email, (Continuation<? super User>)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl36
            }
            case 2: {
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                newAdmin = (User)v1;
                $continuation.L$0 = this;
                $continuation.label = 3;
                v2 = this.userManager.deleteUser(newAdmin.getId(), (Continuation<? super Unit>)$continuation);
                if (v2 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl47
            }
            case 3: {
                this = (BootstrapSystemAdminServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl47:
                // 3 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v3 = this.setIsInvitationValid(true, (Continuation<? super Unit>)$continuation);
                if (v3 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl57
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl57:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateTenantNameIfExists(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateTenantNameIfExists.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ BootstrapSystemAdminServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BootstrapSystemAdminServiceImpl.access$updateTenantNameIfExists(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this;
                $this$updateTenantNameIfExists_u24lambda_u242 = var3_6;
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$updateTenantNameIfExists$2 = false;
                $continuation.L$0 = email;
                $continuation.L$1 = $this$updateTenantNameIfExists_u24lambda_u242;
                $continuation.label = 1;
                v0 = $this$updateTenantNameIfExists_u24lambda_u242.tenantManager.getTenantByName("Bootstrap Tenant", (Continuation<? super Tenant>)$continuation);
                ** if (v0 != var9_5) goto lbl24
lbl23:
                // 1 sources

                return var9_5;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$updateTenantNameIfExists$2 = false;
                $this$updateTenantNameIfExists_u24lambda_u242 = (BootstrapSystemAdminServiceImpl)$continuation.L$1;
                email = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                tenant = (Tenant)v0;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = $this$updateTenantNameIfExists_u24lambda_u242.tenantManager.updateTenant(tenant.getId(), "Tenant for " + email, Boxing.boxInt((int)tenant.getStatus().status), Boxing.boxBoolean((boolean)tenant.getCanPartnerManage()), Boxing.boxBoolean((boolean)tenant.isSGWTermsAccepted()), (Continuation<? super Unit>)$continuation);
                ** if (v1 != var9_5) goto lbl40
lbl39:
                // 1 sources

                return var9_5;
lbl40:
                // 1 sources

                ** GOTO lbl47
            }
            case 2: {
                $i$a$-runCatching-BootstrapSystemAdminServiceImpl$updateTenantNameIfExists$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl47:
                    // 2 sources

                    var4_7 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-BootstrapSystemAdminServiceImpl$updateTenantNameIfExists$2) {
                    var4_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-BootstrapSystemAdminServiceImpl$updateTenantNameIfExists$2));
                }
                var3_6 = var4_7;
                v2 = Result.exceptionOrNull-impl((Object)var3_6);
                if (v2 != null) {
                    it = var4_7 = v2;
                    $i$a$-onFailure-BootstrapSystemAdminServiceImpl$updateTenantNameIfExists$3 = false;
                    BootstrapSystemAdminServiceImpl.logger.debug((Function0)new Function0<Object>((Throwable)it){
                        final /* synthetic */ Throwable $it;
                        {
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to update name for tenant because of " + this.$it.getMessage();
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$isInvitationValid(BootstrapSystemAdminServiceImpl $this, Continuation $completion) {
        return $this.isInvitationValid((Continuation<? super Boolean>)$completion);
    }

    public static final /* synthetic */ Object access$setIsInvitationValid(BootstrapSystemAdminServiceImpl $this, boolean isInvitationValid2, Continuation $completion) {
        return $this.setIsInvitationValid(isInvitationValid2, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$reinstateFactoryUser(BootstrapSystemAdminServiceImpl $this, String email, Continuation $completion) {
        return $this.reinstateFactoryUser(email, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateTenantNameIfExists(BootstrapSystemAdminServiceImpl $this, String email, Continuation $completion) {
        return $this.updateTenantNameIfExists(email, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/user/admin/BootstrapSystemAdminServiceImpl$Companion;", "", "()V", "FIRST_ADMIN_ROLE", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

