/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.logging.HashValue
 *  com.facebook.business.cloudbridge.datamodel.user.User
 *  com.facebook.business.cloudbridge.datamodel.user.UserStatus
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  io.vertx.core.Future
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  io.vertx.ext.auth.authentication.Credentials
 *  io.vertx.ext.auth.authentication.UsernamePasswordCredentials
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.services;

import com.facebook.business.cloudbridge.commons.logging.HashValue;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAuthProvider;
import com.facebook.business.cloudbridge.controlplane.account.dos.OtpValidationResultDO;
import com.facebook.business.cloudbridge.controlplane.account.mfa.MFAUtilsKt;
import com.facebook.business.cloudbridge.controlplane.account.services.AccountService;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.controlplane.account.vos.AuthResultVO;
import com.facebook.business.cloudbridge.datamodel.user.UserStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import io.vertx.core.Future;
import io.vertx.ext.auth.User;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import io.vertx.ext.auth.authentication.Credentials;
import io.vertx.ext.auth.authentication.UsernamePasswordCredentials;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ*\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/services/AccountService;", "", "authenticator", "Lio/vertx/ext/auth/authentication/AuthenticationProvider;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;", "(Lio/vertx/ext/auth/authentication/AuthenticationProvider;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/storage/config/ConfigAccessor;)V", "logger", "Lmu/KLogger;", "authenticate", "Lcom/facebook/business/cloudbridge/controlplane/account/vos/AuthResultVO;", "username", "", "password", "oneTimeCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAccountService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccountService.kt\ncom/facebook/business/cloudbridge/controlplane/account/services/AccountService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1#2:77\n*E\n"})
public final class AccountService {
    @NotNull
    private final AuthenticationProvider authenticator;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final ConfigAccessor configAccessor;
    @NotNull
    private final KLogger logger;

    @Inject
    public AccountService(@NotNull AuthenticationProvider authenticator, @NotNull UserManager userManager, @NotNull ConfigAccessor configAccessor) {
        Intrinsics.checkNotNullParameter((Object)authenticator, (String)"authenticator");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        this.authenticator = authenticator;
        this.userManager = userManager;
        this.configAccessor = configAccessor;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object authenticate(@NotNull String var1_1, @NotNull String var2_2, @Nullable String var3_3, @NotNull Continuation<? super AuthResultVO> $completion) {
        block29: {
            if (!($completion instanceof authenticate.1)) ** GOTO lbl-1000
            var13_5 = $completion;
            if ((var13_5.label & -2147483648) != 0) {
                var13_5.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    /* synthetic */ Object result;
                    final /* synthetic */ AccountService this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.authenticate(null, null, null, (Continuation<? super AuthResultVO>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    var6_8 = this;
                    $this$authenticate_u24lambda_u240 = var6_8;
                    $i$a$-runCatching-AccountService$authenticate$user$1 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = username;
                    $continuation.L$2 = password;
                    $continuation.L$3 = oneTimeCode;
                    $continuation.label = 1;
                    v0 = $this$authenticate_u24lambda_u240.userManager.getUser(username, (Continuation<? super com.facebook.business.cloudbridge.datamodel.user.User>)$continuation);
                    ** if (v0 != var14_7) goto lbl26
lbl25:
                    // 1 sources

                    return var14_7;
lbl26:
                    // 1 sources

                    ** GOTO lbl37
                }
                case 1: {
                    $i$a$-runCatching-AccountService$authenticate$user$1 = false;
                    oneTimeCode = (String)$continuation.L$3;
                    password = (String)$continuation.L$2;
                    username = (String)$continuation.L$1;
                    this = (AccountService)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl37:
                        // 2 sources

                        $this$authenticate_u24lambda_u240 = Result.constructor-impl((Object)((com.facebook.business.cloudbridge.datamodel.user.User)v0));
                    }
                    catch (Throwable $i$a$-runCatching-AccountService$authenticate$user$1) {
                        $this$authenticate_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AccountService$authenticate$user$1));
                    }
                    var6_8 = $this$authenticate_u24lambda_u240;
                    user = (com.facebook.business.cloudbridge.datamodel.user.User)(Result.isFailure-impl((Object)var6_8) != false ? null : var6_8);
                    if (user == null && !(this.authenticator instanceof CognitoAuthProvider)) {
                        return AuthResultVO.UserNotFound.INSTANCE;
                    }
                    v1 = user;
                    if (v1 != null) {
                        it = v1;
                        $i$a$-let-AccountService$authenticate$2 = false;
                        if (it.getTemporarilyLocked()) {
                            return AuthResultVO.AccountLocked.INSTANCE;
                        }
                        if (it.getStatus() == UserStatus.PENDING) {
                            return AuthResultVO.PasswordResetRequired.INSTANCE;
                        }
                    }
                    credentials = new UsernamePasswordCredentials(username, password);
                    $i$a$-let-AccountService$authenticate$2 = this;
                    $this$authenticate_u24lambda_u242 = (AccountService)$i$a$-let-AccountService$authenticate$2;
                    $i$a$-runCatching-AccountService$authenticate$authenticatedUser$1 = false;
                    var11_18 = $this$authenticate_u24lambda_u242.authenticator.authenticate((Credentials)credentials);
                    Intrinsics.checkNotNullExpressionValue((Object)var11_18, (String)"authenticate(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = username;
                    $continuation.L$2 = oneTimeCode;
                    $continuation.L$3 = null;
                    $continuation.label = 2;
                    v2 = VertxCoroutineKt.coAwait((Future)var11_18, (Continuation)$continuation);
                    ** if (v2 != var14_7) goto lbl72
lbl71:
                    // 1 sources

                    return var14_7;
lbl72:
                    // 1 sources

                    ** GOTO lbl82
                }
                case 2: {
                    $i$a$-runCatching-AccountService$authenticate$authenticatedUser$1 = false;
                    oneTimeCode = (String)$continuation.L$2;
                    username = (String)$continuation.L$1;
                    this = (AccountService)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl82:
                        // 2 sources

                        $this$authenticate_u24lambda_u242 = Result.constructor-impl((Object)((User)v2));
                    }
                    catch (Throwable $i$a$-runCatching-AccountService$authenticate$authenticatedUser$1) {
                        $this$authenticate_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AccountService$authenticate$authenticatedUser$1));
                    }
                    $i$a$-let-AccountService$authenticate$2 = $this$authenticate_u24lambda_u242;
                    v3 = Result.exceptionOrNull-impl((Object)$i$a$-let-AccountService$authenticate$2);
                    if (v3 != null) {
                        ex = v3;
                        $i$a$-getOrElse-AccountService$authenticate$authenticatedUser$2 = false;
                        this.logger.error((Throwable)ex, (Function0)new Function0<Object>(username){
                            final /* synthetic */ String $username;
                            {
                                this.$username = $username;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Failed to authenticate account " + new HashValue((Object)this.$username);
                            }
                        });
                        return AuthResultVO.IncorrectCredentials.INSTANCE;
                    }
                    authenticatedUser = (User)$i$a$-let-AccountService$authenticate$2;
                    $continuation.L$0 = this;
                    $continuation.L$1 = username;
                    $continuation.L$2 = oneTimeCode;
                    $continuation.L$3 = authenticatedUser;
                    $continuation.label = 3;
                    v4 = MFAUtilsKt.mfaStatusCheck(username, this.configAccessor, this.userManager, (Continuation<? super Boolean>)$continuation);
                    if (v4 == var14_7) {
                        return var14_7;
                    }
                    ** GOTO lbl111
                }
                case 3: {
                    authenticatedUser = (User)$continuation.L$3;
                    oneTimeCode = (String)$continuation.L$2;
                    username = (String)$continuation.L$1;
                    this = (AccountService)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl111:
                    // 2 sources

                    if (!(mfaRequired = ((Boolean)v4).booleanValue())) break;
                    ex = oneTimeCode;
                    if (ex == null || ex.length() == 0) {
                        return AuthResultVO.MfaRequired.INSTANCE;
                    }
                    $continuation.L$0 = authenticatedUser;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.label = 4;
                    v5 = this.userManager.verifyOTPForUser(username, oneTimeCode, (Continuation<? super OtpValidationResultDO>)$continuation);
                    if (v5 == var14_7) {
                        return var14_7;
                    }
                    ** GOTO lbl128
                }
                case 4: {
                    authenticatedUser = (User)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl128:
                    // 2 sources

                    if (!Intrinsics.areEqual((Object)(result = (OtpValidationResultDO)v5), (Object)OtpValidationResultDO.Success.INSTANCE)) {
                        if (result instanceof OtpValidationResultDO.Failure) {
                            return new AuthResultVO.MfaCodeInvalid(((OtpValidationResultDO.Failure)result).getMsg());
                        }
                        if (Intrinsics.areEqual((Object)result, (Object)OtpValidationResultDO.UnexpectedError.INSTANCE) != false ? true : Intrinsics.areEqual((Object)result, (Object)OtpValidationResultDO.UserConfigNotFound.INSTANCE)) {
                            return AuthResultVO.UnexpectedError.INSTANCE;
                        }
                    }
                    break block29;
                }
            }
            var9_15 = oneTimeCode;
            if (!(var9_15 == null || var9_15.length() == 0)) {
                return new AuthResultVO.MfaCodeInvalid(null, 1, null);
            }
        }
        Intrinsics.checkNotNull((Object)authenticatedUser);
        return new AuthResultVO.Success(authenticatedUser);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object authenticate$default(AccountService accountService, String string, String string2, String string3, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            string3 = null;
        }
        return accountService.authenticate(string, string2, string3, (Continuation<? super AuthResultVO>)continuation);
    }
}

