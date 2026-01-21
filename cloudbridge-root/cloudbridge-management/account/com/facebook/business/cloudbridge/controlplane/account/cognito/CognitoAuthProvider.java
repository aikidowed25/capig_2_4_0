/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.Promise
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  io.vertx.ext.auth.authentication.Credentials
 *  io.vertx.ext.auth.authentication.UsernamePasswordCredentials
 *  io.vertx.ext.auth.impl.jose.JWT
 *  io.vertx.ext.web.handler.HttpException
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminInitiateAuthRequest
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AdminInitiateAuthRequest$Builder
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.AuthFlowType
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.CognitoIdentityProviderException
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.NotAuthorizedException
 *  software.amazon.awssdk.services.cognitoidentityprovider.model.UserNotFoundException
 */
package com.facebook.business.cloudbridge.controlplane.account.cognito;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.auth.UserAuthHelper;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAuthProvider;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserAuth;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.auth.User;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import io.vertx.ext.auth.authentication.Credentials;
import io.vertx.ext.auth.authentication.UsernamePasswordCredentials;
import io.vertx.ext.auth.impl.jose.JWT;
import io.vertx.ext.web.handler.HttpException;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AdminInitiateAuthRequest;
import software.amazon.awssdk.services.cognitoidentityprovider.model.AuthFlowType;
import software.amazon.awssdk.services.cognitoidentityprovider.model.CognitoIdentityProviderException;
import software.amazon.awssdk.services.cognitoidentityprovider.model.NotAuthorizedException;
import software.amazon.awssdk.services.cognitoidentityprovider.model.UserNotFoundException;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0002J\u0016\u0010\u0016\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoAuthProvider;", "Lio/vertx/ext/auth/authentication/AuthenticationProvider;", "cognitoClient", "Lsoftware/amazon/awssdk/services/cognitoidentityprovider/CognitoIdentityProviderClient;", "cloudBridgeScopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "cognitoCredentialsManager", "Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoCredentialsManager;", "userAuthAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/user/UserAuthAccessPatterns;", "accountManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "(Lsoftware/amazon/awssdk/services/cognitoidentityprovider/CognitoIdentityProviderClient;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoCredentialsManager;Lcom/facebook/business/cloudbridge/config/access/user/UserAuthAccessPatterns;Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;)V", "authenticate", "Lio/vertx/core/Future;", "Lio/vertx/ext/auth/User;", "credentials", "Lio/vertx/ext/auth/authentication/Credentials;", "handleUnauthorizedUser", "", "promise", "Lio/vertx/core/Promise;", "handleUnknownError", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class CognitoAuthProvider
implements AuthenticationProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CognitoIdentityProviderClient cognitoClient;
    @NotNull
    private final CloudBridgeScopes cloudBridgeScopes;
    @NotNull
    private final CognitoCredentialsManager cognitoCredentialsManager;
    @NotNull
    private final UserAuthAccessPatterns userAuthAccessPatterns;
    @NotNull
    private final AccountManagementService accountManagementService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CognitoAuthProvider(@NotNull CognitoIdentityProviderClient cognitoClient, @NotNull CloudBridgeScopes cloudBridgeScopes, @NotNull CognitoCredentialsManager cognitoCredentialsManager, @NotNull UserAuthAccessPatterns userAuthAccessPatterns, @NotNull AccountManagementService accountManagementService) {
        Intrinsics.checkNotNullParameter((Object)cognitoClient, (String)"cognitoClient");
        Intrinsics.checkNotNullParameter((Object)cloudBridgeScopes, (String)"cloudBridgeScopes");
        Intrinsics.checkNotNullParameter((Object)cognitoCredentialsManager, (String)"cognitoCredentialsManager");
        Intrinsics.checkNotNullParameter((Object)userAuthAccessPatterns, (String)"userAuthAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)accountManagementService, (String)"accountManagementService");
        this.cognitoClient = cognitoClient;
        this.cloudBridgeScopes = cloudBridgeScopes;
        this.cognitoCredentialsManager = cognitoCredentialsManager;
        this.userAuthAccessPatterns = userAuthAccessPatterns;
        this.accountManagementService = accountManagementService;
    }

    @NotNull
    public Future<User> authenticate(@NotNull Credentials credentials) {
        Intrinsics.checkNotNullParameter((Object)credentials, (String)"credentials");
        Promise promise = Promise.promise();
        BuildersKt.launch$default((CoroutineScope)this.cloudBridgeScopes.newScope("auth"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(credentials, this, (Promise<User>)promise, null){
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ Credentials $credentials;
            final /* synthetic */ CognitoAuthProvider this$0;
            final /* synthetic */ Promise<User> $promise;
            {
                this.$credentials = $credentials;
                this.this$0 = $receiver;
                this.$promise = $promise;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                block18: {
                    var11_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)var1_1);
                            if (!(this.$credentials instanceof UsernamePasswordCredentials)) {
                                var3_3 = "Failed requirement.";
                                throw new IllegalArgumentException(var3_3.toString());
                            }
                            username = ((UsernamePasswordCredentials)this.$credentials).getUsername();
                            password = ((UsernamePasswordCredentials)this.$credentials).getPassword();
                            var5_6 = new Pair[]{TuplesKt.to((Object)"USERNAME", (Object)username), TuplesKt.to((Object)"PASSWORD", (Object)password)};
                            authParams = MapsKt.mapOf((Pair[])var5_6);
                            var10_10 = AdminInitiateAuthRequest.builder();
                            this.L$0 = username;
                            this.L$1 = password;
                            this.L$2 = authParams;
                            this.L$3 = var10_10;
                            this.label = 1;
                            v0 = CognitoAuthProvider.access$getCognitoCredentialsManager$p(this.this$0).getAdminAppClientId((Continuation<? super String>)((Continuation)this));
                            ** if (v0 != var11_2) goto lbl23
lbl22:
                            // 1 sources

                            return var11_2;
lbl23:
                            // 1 sources

                            ** GOTO lbl33
                        }
                        case 1: {
                            var10_10 = (AdminInitiateAuthRequest.Builder)this.L$3;
                            authParams = (Map)this.L$2;
                            password = (String)this.L$1;
                            username = (String)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl33:
                            // 2 sources

                            var10_10 = var10_10.clientId((String)v0);
                            this.L$0 = username;
                            this.L$1 = password;
                            this.L$2 = authParams;
                            this.L$3 = var10_10;
                            this.label = 2;
                            v1 = CognitoAuthProvider.access$getCognitoCredentialsManager$p(this.this$0).getUserPoolId((Continuation<? super String>)((Continuation)this));
                            ** if (v1 != var11_2) goto lbl42
lbl41:
                            // 1 sources

                            return var11_2;
lbl42:
                            // 1 sources

                            ** GOTO lbl52
                        }
                        case 2: {
                            var10_10 = (AdminInitiateAuthRequest.Builder)this.L$3;
                            authParams = (Map)this.L$2;
                            password = (String)this.L$1;
                            username = (String)this.L$0;
                            try {
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl52:
                                // 2 sources

                                authRequest = (AdminInitiateAuthRequest)var10_10.userPoolId((String)v1).authParameters(authParams).authFlow(AuthFlowType.ADMIN_USER_PASSWORD_AUTH).build();
                                response = CognitoAuthProvider.access$getCognitoClient$p(this.this$0).adminInitiateAuth(authRequest);
                                v2 = response.authenticationResult();
                                v3 = idToken = v2 != null ? v2.idToken() : null;
                                if (idToken != null) {
                                    jwt = new JWT().allowEmbeddedKey(true);
                                    user = User.create((JsonObject)jwt.decode(idToken));
                                    this.$promise.succeed((Object)user);
                                }
                                break block18;
                            }
                            catch (CognitoIdentityProviderException e) {
                                var5_7 = e;
                                if (var5_7 instanceof UserNotFoundException) {
                                    response = this.$promise;
                                    Intrinsics.checkNotNull(response);
                                    CognitoAuthProvider.access$handleUnauthorizedUser(this.this$0, response);
                                    break block18;
                                }
                                if (!(var5_7 instanceof NotAuthorizedException)) break;
                                v4 = CognitoAuthProvider.access$getUserAuthAccessPatterns$p(this.this$0);
                                Intrinsics.checkNotNull((Object)username);
                                migratedUserAuth = v4.getByEmail(username);
                                if (migratedUserAuth == null) {
                                    var7_16 = this.$promise;
                                    Intrinsics.checkNotNull(var7_16);
                                    CognitoAuthProvider.access$handleUnauthorizedUser(this.this$0, var7_16);
                                    return Unit.INSTANCE;
                                }
                                Intrinsics.checkNotNull((Object)password);
                                if (!UserAuthHelper.INSTANCE.checkPasswordAgainstAuthConfig(password, migratedUserAuth)) {
                                    var7_17 = this.$promise;
                                    Intrinsics.checkNotNull(var7_17);
                                    CognitoAuthProvider.access$handleUnauthorizedUser(this.this$0, var7_17);
                                    return Unit.INSTANCE;
                                }
                                this.L$0 = username;
                                this.L$1 = migratedUserAuth;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 3;
                                v5 = CognitoAuthProvider.access$getAccountManagementService$p(this.this$0).updateAccountPassword(username, password, (Continuation<? super Unit>)((Continuation)this));
                                if (v5 == var11_2) {
                                    return var11_2;
                                }
                                ** GOTO lbl97
                            }
                        }
                        case 3: {
                            migratedUserAuth = (UserAuth)this.L$1;
                            username = (String)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v5 = $result;
lbl97:
                            // 2 sources

                            CognitoAuthProvider.access$getUserAuthAccessPatterns$p(this.this$0).delete(migratedUserAuth.getId());
                            this.$promise.complete((Object)User.create((JsonObject)JsonObject.of((String)"sub", (Object)migratedUserAuth.getId(), (String)"email", (Object)username)));
                            break block18;
                        }
                    }
                    CognitoAuthProvider.access$getLogger$cp().error((Function0)new Function0<Object>(e){
                        final /* synthetic */ CognitoIdentityProviderException $e;
                        {
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$e.awsErrorDetails().errorMessage();
                        }
                    });
                    var6_14 = this.$promise;
                    Intrinsics.checkNotNull(var6_14);
                    CognitoAuthProvider.access$handleUnknownError(this.this$0, var6_14);
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        Future future = promise.future();
        Intrinsics.checkNotNullExpressionValue((Object)future, (String)"future(...)");
        return future;
    }

    private final void handleUnauthorizedUser(Promise<User> promise) {
        promise.fail((Throwable)new HttpException(HttpResponseStatus.UNAUTHORIZED.code(), "The email or password you entered was incorrect. Please try again."));
    }

    private final void handleUnknownError(Promise<User> promise) {
        promise.fail((Throwable)new HttpException(HttpResponseStatus.INTERNAL_SERVER_ERROR.code(), "Encountered an internal error."));
    }

    public static final /* synthetic */ CognitoCredentialsManager access$getCognitoCredentialsManager$p(CognitoAuthProvider $this) {
        return $this.cognitoCredentialsManager;
    }

    public static final /* synthetic */ CognitoIdentityProviderClient access$getCognitoClient$p(CognitoAuthProvider $this) {
        return $this.cognitoClient;
    }

    public static final /* synthetic */ void access$handleUnauthorizedUser(CognitoAuthProvider $this, Promise promise) {
        $this.handleUnauthorizedUser((Promise<User>)promise);
    }

    public static final /* synthetic */ UserAuthAccessPatterns access$getUserAuthAccessPatterns$p(CognitoAuthProvider $this) {
        return $this.userAuthAccessPatterns;
    }

    public static final /* synthetic */ AccountManagementService access$getAccountManagementService$p(CognitoAuthProvider $this) {
        return $this.accountManagementService;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ void access$handleUnknownError(CognitoAuthProvider $this, Promise promise) {
        $this.handleUnknownError((Promise<User>)promise);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/cognito/CognitoAuthProvider$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

