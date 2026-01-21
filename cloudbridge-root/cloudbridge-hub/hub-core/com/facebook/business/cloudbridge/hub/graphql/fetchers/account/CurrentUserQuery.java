/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.hub.graphql.data.account.CurrentUserDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.SMTPStatusDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TwoFactorAuthenticationDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.UserDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.CurrentUserQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.ext.auth.User;
import io.vertx.ext.web.RoutingContext;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0019\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J&\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0016J.\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/CurrentUserQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/CurrentUserDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "accountUtils", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/account/AccountUtils;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getCurrentUser", "includeTenants", "", "forceCanBeDeletedCheck", "env", "(ZZLgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentUserById", "userId", "", "(Ljava/lang/String;ZZLgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public class CurrentUserQuery
implements DataFetcher<CompletionStage<CurrentUserDTO>> {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AccountUtils accountUtils;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DataFetcher<CompletionStage<CurrentUserDTO>> fetcher;

    @Inject
    public CurrentUserQuery(@NotNull CloudBridgeScopes scopes, @NotNull ConfigDao configDao, @NotNull AccountUtils accountUtils, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)accountUtils, (String)"accountUtils");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.configDao = configDao;
        this.accountUtils = accountUtils;
        this.clusterMetadata = clusterMetadata;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super CurrentUserDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ CurrentUserQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("includeTenants");
                        Intrinsics.checkNotNull((Object)object3);
                        boolean bl = (Boolean)object3;
                        Boolean bl2 = (Boolean)env.getArgument("forceCanBeDeletedCheck");
                        if (bl2 == null) {
                            bl2 = Boxing.boxBoolean((boolean)false);
                        }
                        this.label = 1;
                        Object object4 = CurrentUserQuery.access$getCurrentUser(this.this$0, bl, bl2, env, (Continuation)this);
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super CurrentUserDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    private final Object getCurrentUser(boolean includeTenants, boolean forceCanBeDeletedCheck, DataFetchingEnvironment env, Continuation<? super CurrentUserDTO> $completion) {
        RoutingContext ctx = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
        String userId = UserUtilKt.getUserAccountId((User)ctx.user());
        return this.getCurrentUserById(userId, includeTenants, forceCanBeDeletedCheck, env, $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getCurrentUserById(String var1_1, boolean var2_2, boolean var3_3, DataFetchingEnvironment var4_4, Continuation<? super CurrentUserDTO> $completion) {
        if (!($completion instanceof getCurrentUserById.1)) ** GOTO lbl-1000
        var12_6 = $completion;
        if ((var12_6.label & -2147483648) != 0) {
            var12_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CurrentUserQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CurrentUserQuery.access$getCurrentUserById(this.this$0, null, false, false, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                ctx = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env);
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = ctx;
                $continuation.label = 1;
                v0 = this.accountUtils.getUserById(userId, includeTenants != false, ctx, forceCanBeDeletedCheck != false, (Continuation<? super UserDTO>)$continuation);
                if (v0 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl27
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (CurrentUserQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                user = (UserDTO)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = user;
                $continuation.label = 2;
                v1 = this.accountUtils.getDefaultTenantAccountId(userId, ctx, (Continuation<? super String>)$continuation);
                if (v1 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl42
            }
            case 2: {
                user = (UserDTO)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (CurrentUserQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                defaultTenantId = (String)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = userId;
                $continuation.L$2 = user;
                $continuation.L$3 = defaultTenantId;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v2 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl59
            }
            case 3: {
                defaultTenantId = (String)$continuation.L$3;
                user = (UserDTO)$continuation.L$2;
                userId = (String)$continuation.L$1;
                this = (CurrentUserQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl59:
                // 2 sources

                partnerConfig = (PartnerConfig)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = user;
                $continuation.L$2 = defaultTenantId;
                $continuation.L$3 = partnerConfig;
                $continuation.label = 4;
                v3 = this.accountUtils.getUser2FAStatus(userId, (Continuation<? super Boolean>)$continuation);
                if (v3 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl76
            }
            case 4: {
                partnerConfig = (PartnerConfig)$continuation.L$3;
                defaultTenantId = (String)$continuation.L$2;
                user = (UserDTO)$continuation.L$1;
                this = (CurrentUserQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl76:
                // 2 sources

                twoFactorAuthenticationStatus = (Boolean)v3;
                return new CurrentUserDTO("CurrentUserID", user, defaultTenantId, new SMTPStatusDTO("SMTPEnableStatus", partnerConfig.getSmtpEnabled()), new TwoFactorAuthenticationDTO("TwoFactorAuthenticationConfigurationID", partnerConfig.getTwoFactorAuthenticationEnabled()), Boxing.boxBoolean((boolean)(twoFactorAuthenticationStatus != false)), Boxing.boxBoolean((boolean)partnerConfig.getBackupEnabled()), this.clusterMetadata.getClusterType());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<CurrentUserDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getCurrentUser(CurrentUserQuery $this, boolean includeTenants, boolean forceCanBeDeletedCheck, DataFetchingEnvironment env, Continuation $completion) {
        return $this.getCurrentUser(includeTenants, forceCanBeDeletedCheck, env, (Continuation<? super CurrentUserDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getCurrentUserById(CurrentUserQuery $this, String userId, boolean includeTenants, boolean forceCanBeDeletedCheck, DataFetchingEnvironment env, Continuation $completion) {
        return $this.getCurrentUserById(userId, includeTenants, forceCanBeDeletedCheck, env, (Continuation<? super CurrentUserDTO>)$completion);
    }
}

