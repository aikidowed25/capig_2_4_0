/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.email.EmailType
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil
 *  com.facebook.business.cloudbridge.util.SendFBLoginIDDTO
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.FBLoginIDFlagMutation;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodel.user.User;
import com.facebook.business.cloudbridge.email.EmailType;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.util.EnhanceAdvancedMatchingUtil;
import com.facebook.business.cloudbridge.util.SendFBLoginIDDTO;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u0019\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/FBLoginIDFlagMutation;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/util/SendFBLoginIDDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "enhanceAdvancedMatchingUtil", "Lcom/facebook/business/cloudbridge/util/EnhanceAdvancedMatchingUtil;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "smtpEmailService", "Lcom/facebook/business/cloudbridge/email/SMTPEmailService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;Lcom/facebook/business/cloudbridge/util/EnhanceAdvancedMatchingUtil;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/email/SMTPEmailService;)V", "fetcher", "get", "env", "Lgraphql/schema/DataFetchingEnvironment;", "sendFirstTimeEmail", "", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class FBLoginIDFlagMutation
implements DataFetcher<CompletionStage<SendFBLoginIDDTO>> {
    @NotNull
    private final TenantAwareConfigDao configDao;
    @NotNull
    private final EnhanceAdvancedMatchingUtil enhanceAdvancedMatchingUtil;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final SMTPEmailService smtpEmailService;
    @NotNull
    private final DataFetcher<CompletionStage<SendFBLoginIDDTO>> fetcher;

    @Inject
    public FBLoginIDFlagMutation(@NotNull CloudBridgeScopes scopes, @NotNull TenantAwareConfigDao configDao, @NotNull EnhanceAdvancedMatchingUtil enhanceAdvancedMatchingUtil, @NotNull UserManager userManager, @NotNull TenantManager tenantManager, @NotNull SMTPEmailService smtpEmailService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)enhanceAdvancedMatchingUtil, (String)"enhanceAdvancedMatchingUtil");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)smtpEmailService, (String)"smtpEmailService");
        this.configDao = configDao;
        this.enhanceAdvancedMatchingUtil = enhanceAdvancedMatchingUtil;
        this.userManager = userManager;
        this.tenantManager = tenantManager;
        this.smtpEmailService = smtpEmailService;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super SendFBLoginIDDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ FBLoginIDFlagMutation this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = FBLoginIDFlagMutation.access$getConfigDao$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = env;
                        this.L$1 = tenantId;
                        this.label = 1;
                        v1 = v0.forTenant(tenantId).readConfig(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Continuation)this);
                        if (v1 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl21
                    }
                    case 1: {
                        tenantId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl21:
                        // 2 sources

                        tenantConfig = (EventBridgeConfig)v1;
                        currentSendFBLoginID = tenantConfig.getFbLoginIDFlag();
                        updateFBLoginIDFlag = (Boolean)env.getArgument("fbLoginIDFlag");
                        v2 = FBLoginIDFlagMutation.access$getConfigDao$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = tenantId;
                        this.L$1 = currentSendFBLoginID;
                        this.L$2 = updateFBLoginIDFlag;
                        this.label = 2;
                        v3 = v2.forTenant(tenantId).mutateConfig(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Function1)new Function1<EventBridgeConfig, EventBridgeConfig>(updateFBLoginIDFlag){
                            final /* synthetic */ Boolean $updateFBLoginIDFlag;
                            {
                                this.$updateFBLoginIDFlag = $updateFBLoginIDFlag;
                                super(1);
                            }

                            public final EventBridgeConfig invoke(EventBridgeConfig config) {
                                Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                                return EventBridgeConfig.copy$default((EventBridgeConfig)config, null, (boolean)false, (boolean)false, (Boolean)this.$updateFBLoginIDFlag, (int)7, null);
                            }
                        }, (Continuation)this);
                        if (v3 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl40
                    }
                    case 2: {
                        updateFBLoginIDFlag = (Boolean)this.L$2;
                        currentSendFBLoginID = (Boolean)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl40:
                        // 2 sources

                        if (!Intrinsics.areEqual((Object)currentSendFBLoginID, (Object)Boxing.boxBoolean((boolean)true)) && Intrinsics.areEqual((Object)updateFBLoginIDFlag, (Object)Boxing.boxBoolean((boolean)true))) {
                            Intrinsics.checkNotNull((Object)tenantId);
                            this.L$0 = tenantId;
                            this.L$1 = updateFBLoginIDFlag;
                            this.L$2 = null;
                            this.label = 3;
                            v4 = FBLoginIDFlagMutation.access$sendFirstTimeEmail(this.this$0, tenantId, (Continuation)this);
                            if (v4 == var7_2) {
                                return var7_2;
                            }
                        }
                        ** GOTO lbl55
                    }
                    case 3: {
                        updateFBLoginIDFlag = (Boolean)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl55:
                        // 2 sources

                        v5 = FBLoginIDFlagMutation.access$getEnhanceAdvancedMatchingUtil$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        v6 = v5.getSendFBLoginIDDTO((String)var3_4, updateFBLoginIDFlag, (Continuation)this);
                        if (v6 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl68
                    }
                    case 4: {
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl68:
                        // 2 sources

                        return v6;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super SendFBLoginIDDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object sendFirstTimeEmail(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof sendFirstTimeEmail.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ FBLoginIDFlagMutation this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FBLoginIDFlagMutation.access$sendFirstTimeEmail(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.smtpEmailService.isSMTPSetupAndEnabled((Continuation)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (FBLoginIDFlagMutation)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) break;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 2;
                v1 = this.userManager.getAdminUsersForTenant(tenantId, (Continuation)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                tenantId = (String)$continuation.L$1;
                this = (FBLoginIDFlagMutation)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                tenantAdmins = (List)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenantAdmins;
                $continuation.label = 3;
                v2 = this.tenantManager.getTenant(tenantId, (Continuation)$continuation);
                if (v2 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl52
            }
            case 3: {
                tenantAdmins = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (FBLoginIDFlagMutation)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl52:
                // 2 sources

                tenant = (Tenant)v2;
                if (!(((Collection)tenantAdmins).isEmpty() == false)) break;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = tenantAdmins;
                $continuation.L$3 = tenant;
                $continuation.label = 4;
                v3 = this.configDao.readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v3 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl70
            }
            case 4: {
                tenant = (Tenant)$continuation.L$3;
                tenantAdmins = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (FBLoginIDFlagMutation)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl70:
                // 2 sources

                partnerConfig = (PartnerConfig)v3;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 5;
                v4 = UserManager.sendEmail$default((UserManager)this.userManager, (String)((User)tenantAdmins.get(0)).getId(), (EmailType)EmailType.FB_LOGIN_ID_ENABLED, (String)partnerConfig.getPartnerDisplayName(), (String)tenant.getName(), (boolean)true, (String)var1_1, null, (Continuation)$continuation, (int)64, null);
                if (v4 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl83
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl83:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<SendFBLoginIDDTO> get(@Nullable DataFetchingEnvironment env) {
        Object object = this.fetcher.get(env);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$sendFirstTimeEmail(FBLoginIDFlagMutation $this, String tenantId, Continuation $completion) {
        return $this.sendFirstTimeEmail(tenantId, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ TenantAwareConfigDao access$getConfigDao$p(FBLoginIDFlagMutation $this) {
        return $this.configDao;
    }

    public static final /* synthetic */ EnhanceAdvancedMatchingUtil access$getEnhanceAdvancedMatchingUtil$p(FBLoginIDFlagMutation $this) {
        return $this.enhanceAdvancedMatchingUtil;
    }
}

