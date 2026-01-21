/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.Promise
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  io.vertx.ext.auth.authentication.Credentials
 *  io.vertx.ext.auth.authentication.UsernamePasswordCredentials
 *  io.vertx.ext.web.handler.HttpException
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account.auth;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountConfig;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.Promise;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.auth.User;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import io.vertx.ext.auth.authentication.Credentials;
import io.vertx.ext.auth.authentication.UsernamePasswordCredentials;
import io.vertx.ext.web.handler.HttpException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0002J\u0016\u0010\u0010\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/auth/ConfigAuthProvider;", "Lio/vertx/ext/auth/authentication/AuthenticationProvider;", "cloudBridgeScopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "accountManagementService", "Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/controlplane/account/management/AccountManagementService;)V", "authenticate", "Lio/vertx/core/Future;", "Lio/vertx/ext/auth/User;", "credentials", "Lio/vertx/ext/auth/authentication/Credentials;", "handleUnauthorizedUser", "", "promise", "Lio/vertx/core/Promise;", "handleUnknownError", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class ConfigAuthProvider
implements AuthenticationProvider {
    @NotNull
    private final CloudBridgeScopes cloudBridgeScopes;
    @NotNull
    private final AccountManagementService accountManagementService;

    @Inject
    public ConfigAuthProvider(@NotNull CloudBridgeScopes cloudBridgeScopes, @NotNull AccountManagementService accountManagementService) {
        Intrinsics.checkNotNullParameter((Object)cloudBridgeScopes, (String)"cloudBridgeScopes");
        Intrinsics.checkNotNullParameter((Object)accountManagementService, (String)"accountManagementService");
        this.cloudBridgeScopes = cloudBridgeScopes;
        this.accountManagementService = accountManagementService;
    }

    @NotNull
    public Future<User> authenticate(@NotNull Credentials credentials) {
        Intrinsics.checkNotNullParameter((Object)credentials, (String)"credentials");
        Promise promise = Promise.promise();
        BuildersKt.launch$default((CoroutineScope)this.cloudBridgeScopes.newScope("auth"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(credentials, this, (Promise<User>)promise, null){
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ Credentials $credentials;
            final /* synthetic */ ConfigAuthProvider this$0;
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
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        if (!(this.$credentials instanceof UsernamePasswordCredentials)) {
                            var3_3 = "Failed requirement.";
                            throw new IllegalArgumentException(var3_3.toString());
                        }
                        username = ((UsernamePasswordCredentials)this.$credentials).getUsername();
                        password = ((UsernamePasswordCredentials)this.$credentials).getPassword();
                        v0 = ConfigAuthProvider.access$getAccountManagementService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)username);
                        this.L$0 = username;
                        this.L$1 = password;
                        this.label = 1;
                        v1 = v0.getUserByUserName(username, (Continuation<? super List<AccountConfig>>)((Continuation)this));
                        ** if (v1 != var7_2) goto lbl20
lbl19:
                        // 1 sources

                        return var7_2;
lbl20:
                        // 1 sources

                        ** GOTO lbl28
                    }
                    case 1: {
                        password = (String)this.L$1;
                        username = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl28:
                        // 2 sources

                        userFromDb = (AccountConfig)CollectionsKt.first((List)((List)v1));
                        v2 = ConfigAuthProvider.access$getAccountManagementService$p(this.this$0);
                        Intrinsics.checkNotNull((Object)username);
                        Intrinsics.checkNotNull((Object)password);
                        this.L$0 = userFromDb;
                        this.L$1 = null;
                        this.label = 2;
                        v3 = v2.checkAccountPassword(username, password, (Continuation<? super Boolean>)((Continuation)this));
                        ** if (v3 != var7_2) goto lbl38
lbl37:
                        // 1 sources

                        return var7_2;
lbl38:
                        // 1 sources

                        ** GOTO lbl45
                    }
                    case 2: {
                        userFromDb = (AccountConfig)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl45:
                            // 2 sources

                            if (!(isValidLogin = ((Boolean)v3).booleanValue())) {
                                var6_9 = this.$promise;
                                Intrinsics.checkNotNull(var6_9);
                                ConfigAuthProvider.access$handleUnauthorizedUser(this.this$0, var6_9);
                                return Unit.INSTANCE;
                            }
                            user = User.create((JsonObject)JsonObject.of((String)"sub", (Object)userFromDb.getAccountId(), (String)"email", (Object)userFromDb.getUsername()));
                            this.$promise.succeed((Object)user);
                        }
                        catch (Exception e) {
                            if (!(e instanceof ElementNotFoundException)) ** GOTO lbl59
                            var6_11 = this.$promise;
                            Intrinsics.checkNotNull(var6_11);
                            ConfigAuthProvider.access$handleUnauthorizedUser(this.this$0, var6_11);
                            ** GOTO lbl62
lbl59:
                            // 1 sources

                            var6_12 = this.$promise;
                            Intrinsics.checkNotNull(var6_12);
                            ConfigAuthProvider.access$handleUnknownError(this.this$0, var6_12);
                        }
lbl62:
                        // 3 sources

                        return Unit.INSTANCE;
                    }
                }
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

    public static final /* synthetic */ AccountManagementService access$getAccountManagementService$p(ConfigAuthProvider $this) {
        return $this.accountManagementService;
    }

    public static final /* synthetic */ void access$handleUnauthorizedUser(ConfigAuthProvider $this, Promise promise) {
        $this.handleUnauthorizedUser((Promise<User>)promise);
    }

    public static final /* synthetic */ void access$handleUnknownError(ConfigAuthProvider $this, Promise promise) {
        $this.handleUnknownError((Promise<User>)promise);
    }
}

