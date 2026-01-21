/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLIgnore
 *  com.expediagroup.graphql.server.operations.Query
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.expediagroup.graphql.generator.annotations.GraphQLIgnore;
import com.expediagroup.graphql.server.operations.Query;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PartnerIntegrationsDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerIntegrationsQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0014\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0007J\u0016\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PartnerIntegrationsQuery;", "Lcom/expediagroup/graphql/server/operations/Query;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;)V", "getConfigDao", "()Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "getFlags", "()Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "getScopes", "()Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "get", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PartnerIntegrationsDTO;", "partnerIntegrations", "roleStore", "Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleStore;", "(Lcom/facebook/business/cloudbridge/controlplane/account/role/RoleStore;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PartnerIntegrationsQuery
implements Query {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AuthzEngine authzEngine;

    @Inject
    public PartnerIntegrationsQuery(@NotNull CloudBridgeScopes scopes, @NotNull CloudbridgeFlags flags, @NotNull DomainHelper domainHelper, @NotNull ConfigDao configDao, @NotNull AuthzEngine authzEngine) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        this.scopes = scopes;
        this.flags = flags;
        this.domainHelper = domainHelper;
        this.configDao = configDao;
        this.authzEngine = authzEngine;
    }

    @NotNull
    public final CloudBridgeScopes getScopes() {
        return this.scopes;
    }

    @NotNull
    public final CloudbridgeFlags getFlags() {
        return this.flags;
    }

    @NotNull
    public final ConfigDao getConfigDao() {
        return this.configDao;
    }

    /*
     * Unable to fully structure code
     */
    private final Object partnerIntegrations(RoleStore var1_1, Continuation<? super PartnerIntegrationsDTO> $completion) {
        if (!($completion instanceof partnerIntegrations.1)) ** GOTO lbl-1000
        var13_3 = $completion;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerIntegrationsQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerIntegrationsQuery.access$partnerIntegrations(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = roleStore;
                $continuation.label = 1;
                v0 = this.flags.get("PARTNER_INTEGRATIONS", (Continuation)$continuation);
                if (v0 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                roleStore = (RoleStore)$continuation.L$1;
                this = (PartnerIntegrationsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = ((CloudbridgeFlagSet)v0).getBool("enabled");
                enabled = (int)(v1 != null ? v1 : true);
                $continuation.L$0 = this;
                $continuation.L$1 = roleStore;
                $continuation.I$0 = enabled;
                $continuation.label = 2;
                v2 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v2 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl40
            }
            case 2: {
                enabled = $continuation.I$0;
                roleStore = (RoleStore)$continuation.L$1;
                this = (PartnerIntegrationsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl40:
                // 2 sources

                hostUrl = (String)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = roleStore;
                $continuation.L$2 = hostUrl;
                $continuation.I$0 = enabled;
                $continuation.label = 3;
                v3 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v3 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl57
            }
            case 3: {
                enabled = $continuation.I$0;
                hostUrl = (String)$continuation.L$2;
                roleStore = (RoleStore)$continuation.L$1;
                this = (PartnerIntegrationsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl57:
                // 2 sources

                partnerConfig = (PartnerConfig)v3;
                partnerIntegrationsConfig = partnerConfig.getPartnerIntegrationsConfig();
                partnerEnabledIntegration = partnerIntegrationsConfig.getEnabled();
                content = partnerIntegrationsConfig.getContent();
                partnerEnabledRedirection = partnerIntegrationsConfig.getRedirectionEnabled();
                isEnabled = enabled != 0 && partnerEnabledIntegration != false ? 1 : 0;
                $continuation.L$0 = hostUrl;
                $continuation.L$1 = content;
                $continuation.L$2 = null;
                $continuation.Z$0 = partnerEnabledRedirection;
                $continuation.I$0 = isEnabled;
                $continuation.label = 4;
                v4 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)this.authzEngine, (RoleAction)RoleAction.ADMIN, (RoleStore)roleStore, (boolean)false, (Continuation)$continuation, (int)4, null);
                if (v4 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl80
            }
            case 4: {
                isEnabled = $continuation.I$0;
                partnerEnabledRedirection = $continuation.Z$0;
                content = (String)$continuation.L$1;
                hostUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl80:
                // 2 sources

                isAdmin = (Boolean)v4;
                return new PartnerIntegrationsDTO(isEnabled != 0, hostUrl, content, partnerEnabledRedirection != false, isAdmin != false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @GraphQLIgnore
    @NotNull
    public final DataFetcher<CompletionStage<PartnerIntegrationsDTO>> get() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super PartnerIntegrationsDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PartnerIntegrationsQuery this$0;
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
                        RoutingContextRoleStore roleStore = new RoutingContextRoleStore(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env));
                        this.label = 1;
                        Object object3 = PartnerIntegrationsQuery.access$partnerIntegrations(this.this$0, (RoleStore)roleStore, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super PartnerIntegrationsDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ Object access$partnerIntegrations(PartnerIntegrationsQuery $this, RoleStore roleStore, Continuation $completion) {
        return $this.partnerIntegrations(roleStore, (Continuation<? super PartnerIntegrationsDTO>)$completion);
    }
}

