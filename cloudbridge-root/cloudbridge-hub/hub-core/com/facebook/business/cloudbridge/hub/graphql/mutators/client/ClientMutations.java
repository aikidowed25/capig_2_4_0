/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.commons.web.error.SGException
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException
 *  com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt
 *  com.facebook.business.cloudbridge.datamodel.role.RoleAction
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HeadlessClientConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.ext.auth.User
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.client;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.ForbiddenSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.commons.web.error.SGException;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.role.RoleStore;
import com.facebook.business.cloudbridge.controlplane.account.role.RoutingContextRoleStore;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserUtilKt;
import com.facebook.business.cloudbridge.datamodel.role.RoleAction;
import com.facebook.business.cloudbridge.hub.graphql.data.client.ClientDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HeadlessClientConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.ext.auth.User;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fJ6\u0010\u000f\u001a2\u0012.\u0012,\u0012(\u0012&\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u000e0\u000e \u0011*\u0012\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\u00100\u00100\r0\fJ\u0012\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/client/ClientMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "headlessClientManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;)V", "deleteClient", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/client/ClientDTO;", "generateNewClient", "Lgraphql/execution/DataFetcherResult;", "kotlin.jvm.PlatformType", "regenerateClientSecret", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ClientMutations {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final HeadlessClientManagementService headlessClientManagementService;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private static final ClientDTO EMPTY_CLIENT_DTO = new ClientDTO("", "", false);

    @Inject
    public ClientMutations(@NotNull CloudBridgeScopes scopes, @NotNull AuthzEngine authzEngine, @NotNull HeadlessClientManagementService headlessClientManagementService, @NotNull UserManager userManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)headlessClientManagementService, (String)"headlessClientManagementService");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        this.scopes = scopes;
        this.authzEngine = authzEngine;
        this.headlessClientManagementService = headlessClientManagementService;
        this.userManager = userManager;
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<ClientDTO>>> generateNewClient() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<ClientDTO>>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ ClientMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var11_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)ClientMutations.access$getAuthzEngine$p(this.this$0), (RoleAction)RoleAction.ADMIN, (RoleStore)((RoleStore)new RoutingContextRoleStore(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env))), (boolean)false, (Continuation)((Continuation)this), (int)4, null);
                        ** if (v0 != var11_2) goto lbl13
lbl12:
                        // 1 sources

                        return var11_2;
lbl13:
                        // 1 sources

                        ** GOTO lbl20
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl20:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) {
                            throw new ForbiddenSGException("User is not authorized to create a new client", null, 2, null);
                        }
                        if (VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).user() == null) {
                            throw new BadRequestSGException("No logged in user available", null, 2, null);
                        }
                        v1 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v1);
                        clientId = (String)v1;
                        v2 = env.getArgument("cbroles");
                        Intrinsics.checkNotNull((Object)v2);
                        cbroles = (List)v2;
                        v3 = env.getArgument("userPassword");
                        Intrinsics.checkNotNull((Object)v3);
                        userPassword = (String)v3;
                        var7_8 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).user();
                        Intrinsics.checkNotNullExpressionValue((Object)var7_8, (String)"user(...)");
                        username = UserUtilKt.getUserName((User)var7_8);
                        if (StringsKt.isBlank((CharSequence)userPassword)) ** GOTO lbl52
                        this.L$0 = clientId;
                        this.L$1 = cbroles;
                        this.label = 2;
                        v4 = ClientMutations.access$getUserManager$p(this.this$0).checkPassword(username, userPassword, (Continuation)this);
                        ** if (v4 != var11_2) goto lbl43
lbl42:
                        // 1 sources

                        return var11_2;
lbl43:
                        // 1 sources

                        ** GOTO lbl51
                    }
                    case 2: {
                        cbroles = (List)this.L$1;
                        clientId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl51:
                        // 2 sources

                        if (((Boolean)v4).booleanValue()) ** GOTO lbl53
lbl52:
                        // 2 sources

                        throw new BadRequestSGException("Incorrect password for the current user.", null, 2, null);
lbl53:
                        // 1 sources

                        clientExistsErrorMessage = "Client " + clientId + " already exists";
                        this.L$0 = clientId;
                        this.L$1 = clientExistsErrorMessage;
                        this.label = 3;
                        v5 = ClientMutations.access$getHeadlessClientManagementService$p(this.this$0).createClient(clientId, cbroles, (Continuation)this);
                        ** if (v5 != var11_2) goto lbl62
lbl61:
                        // 1 sources

                        return var11_2;
lbl62:
                        // 1 sources

                        ** GOTO lbl70
                    }
                    case 3: {
                        clientExistsErrorMessage = (String)this.L$1;
                        clientId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl70:
                        // 2 sources

                        this.L$0 = clientId;
                        this.L$1 = clientExistsErrorMessage;
                        this.label = 4;
                        v6 = ClientMutations.access$getHeadlessClientManagementService$p(this.this$0).getNewClientSecret(clientId, (Continuation)this);
                        ** if (v6 != var11_2) goto lbl76
lbl75:
                        // 1 sources

                        return var11_2;
lbl76:
                        // 1 sources

                        ** GOTO lbl85
                    }
                    case 4: {
                        clientExistsErrorMessage = (String)this.L$1;
                        clientId = (String)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v6 = $result;
lbl85:
                            // 2 sources

                            secret = (String)v6;
                            var9_10 = new ClientDTO(clientId, secret, true);
                            {
                                catch (IllegalArgumentException var10_11) {
                                    throw new BadRequestSGException((String)clientExistsErrorMessage, null, 2, null);
                                }
                            }
                            client = var9_10;
                            var3_4 = DataFetcherResult.newResult().data((Object)client).build();
                        }
                        catch (SGException e) {
                            var3_4 = DataFetcherResult.newResult().data((Object)ClientMutations.access$getEMPTY_CLIENT_DTO$cp()).errors(CollectionsKt.listOf((Object)e)).build();
                        }
                        return var3_4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<ClientDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<ClientDTO>> deleteClient() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ClientDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ ClientMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)ClientMutations.access$getAuthzEngine$p(this.this$0), (RoleAction)RoleAction.ADMIN, (RoleStore)((RoleStore)new RoutingContextRoleStore(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env))), (boolean)false, (Continuation)((Continuation)this), (int)4, null);
                        if (v0 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) {
                            throw new ForbiddenSGException("User is not authorized to delete clients", null, 2, null);
                        }
                        v1 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v1);
                        clientId = (String)v1;
                        this.L$0 = clientId;
                        this.label = 2;
                        v2 = ClientMutations.access$getHeadlessClientManagementService$p(this.this$0).deleteClient(clientId, (Continuation)this);
                        if (v2 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl31
                    }
                    case 2: {
                        clientId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl31:
                        // 2 sources

                        return new ClientDTO(clientId, "", false);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ClientDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<ClientDTO>> regenerateClientSecret() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ClientDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ ClientMutations this$0;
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
                        this.L$0 = env;
                        this.label = 1;
                        v0 = AuthzEngine.isAuthorizedOnPartner$default((AuthzEngine)ClientMutations.access$getAuthzEngine$p(this.this$0), (RoleAction)RoleAction.ADMIN, (RoleStore)((RoleStore)new RoutingContextRoleStore(VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env))), (boolean)false, (Continuation)((Continuation)this), (int)4, null);
                        if (v0 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) {
                            throw new ForbiddenSGException("User is not authorized to regenerate client secret", null, 2, null);
                        }
                        v1 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v1);
                        clientId = (String)v1;
                        clientNotFoundMessage = "Client " + clientId + " does not exist";
                        this.L$0 = clientId;
                        this.L$1 = clientNotFoundMessage;
                        this.label = 2;
                        v2 = ClientMutations.access$getHeadlessClientManagementService$p(this.this$0).getClient(clientId, (Continuation)this);
                        ** if (v2 != var7_2) goto lbl30
lbl29:
                        // 1 sources

                        return var7_2;
lbl30:
                        // 1 sources

                        ** GOTO lbl38
                    }
                    case 2: {
                        clientNotFoundMessage = (String)this.L$1;
                        clientId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl38:
                        // 2 sources

                        client = (HeadlessClientConfig)v2;
                        this.L$0 = clientId;
                        this.L$1 = clientNotFoundMessage;
                        this.L$2 = client;
                        this.label = 3;
                        v3 = ClientMutations.access$getHeadlessClientManagementService$p(this.this$0).getNewClientSecret(clientId, (Continuation)this);
                        ** if (v3 != var7_2) goto lbl46
lbl45:
                        // 1 sources

                        return var7_2;
lbl46:
                        // 1 sources

                        ** GOTO lbl55
                    }
                    case 3: {
                        client = (HeadlessClientConfig)this.L$2;
                        clientNotFoundMessage = (String)this.L$1;
                        clientId = (String)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl55:
                            // 2 sources

                            secret = (String)v3;
                            var5_6 = new ClientDTO(clientId, secret, client.isEnabled());
                        }
                        catch (ElementNotFoundException var6_8) {
                            throw new NotFoundSGException((String)clientNotFoundMessage, null, 2, null);
                        }
                        return var5_6;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ClientDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ AuthzEngine access$getAuthzEngine$p(ClientMutations $this) {
        return $this.authzEngine;
    }

    public static final /* synthetic */ UserManager access$getUserManager$p(ClientMutations $this) {
        return $this.userManager;
    }

    public static final /* synthetic */ HeadlessClientManagementService access$getHeadlessClientManagementService$p(ClientMutations $this) {
        return $this.headlessClientManagementService;
    }

    public static final /* synthetic */ ClientDTO access$getEMPTY_CLIENT_DTO$cp() {
        return EMPTY_CLIENT_DTO;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/client/ClientMutations$Companion;", "", "()V", "EMPTY_CLIENT_DTO", "Lcom/facebook/business/cloudbridge/hub/graphql/data/client/ClientDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

