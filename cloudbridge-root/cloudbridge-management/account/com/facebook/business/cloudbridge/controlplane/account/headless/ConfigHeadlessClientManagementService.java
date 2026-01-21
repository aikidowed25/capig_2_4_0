/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.logging.HashValue
 *  com.facebook.business.cloudbridge.config.access.HeadlessClientAccessPatterns
 *  com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole
 *  com.facebook.business.cloudbridge.datamodel.role.AgencyRole
 *  com.facebook.business.cloudbridge.datamodel.role.Role
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HeadlessClientConfig
 *  io.vertx.core.Vertx
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.auth.JWTOptions
 *  io.vertx.ext.auth.PubSecKeyOptions
 *  io.vertx.ext.auth.User
 *  io.vertx.ext.auth.authentication.Credentials
 *  io.vertx.ext.auth.authentication.TokenCredentials
 *  io.vertx.ext.auth.impl.jose.JWT
 *  io.vertx.ext.auth.jwt.JWTAuth
 *  io.vertx.ext.auth.jwt.JWTAuthOptions
 *  io.vertx.kotlin.core.json.JsonKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.apache.commons.codec.binary.Hex
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.headless;

import com.facebook.business.cloudbridge.commons.logging.HashValue;
import com.facebook.business.cloudbridge.config.access.HeadlessClientAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.error.ElementNotFoundException;
import com.facebook.business.cloudbridge.controlplane.account.headless.ClientTokenResponse;
import com.facebook.business.cloudbridge.controlplane.account.headless.ConfigHeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementServiceKt;
import com.facebook.business.cloudbridge.datamodel.role.AdvertiserRole;
import com.facebook.business.cloudbridge.datamodel.role.AgencyRole;
import com.facebook.business.cloudbridge.datamodel.role.Role;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HeadlessClientConfig;
import io.vertx.core.Vertx;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.auth.JWTOptions;
import io.vertx.ext.auth.PubSecKeyOptions;
import io.vertx.ext.auth.User;
import io.vertx.ext.auth.authentication.Credentials;
import io.vertx.ext.auth.authentication.TokenCredentials;
import io.vertx.ext.auth.impl.jose.JWT;
import io.vertx.ext.auth.jwt.JWTAuth;
import io.vertx.ext.auth.jwt.JWTAuthOptions;
import io.vertx.kotlin.core.json.JsonKt;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u001e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0007H\u0002J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000fH\u0096@\u00a2\u0006\u0002\u0010\u001fJ\u0016\u0010 \u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010!\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0015J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070#2\u0006\u0010$\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0015J$\u0010%\u001a\u00020&2\u0006\u0010$\u001a\u00020\u00072\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/headless/ConfigHeadlessClientManagementService;", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "vertx", "Lio/vertx/core/Vertx;", "clientAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/HeadlessClientAccessPatterns;", "appSecret", "", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/config/access/HeadlessClientAccessPatterns;Ljava/lang/String;)V", "tokenProvider", "Lio/vertx/ext/auth/jwt/JWTAuth;", "createClient", "", "clientId", "roles", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createClientWithSecret", "secretInPlaintext", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteClient", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disableClient", "enableClient", "generateClientCredentialsAccessToken", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/ClientTokenResponse;", "clientSecret", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateCryptographicallySecureSecret", "getAllClients", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HeadlessClientConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getClient", "getNewClientSecret", "getRolesFromToken", "", "accessToken", "isAccessTokenValid", "", "requiredRoles", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@SourceDebugExtension(value={"SMAP\nConfigHeadlessClientManagementService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigHeadlessClientManagementService.kt\ncom/facebook/business/cloudbridge/controlplane/account/headless/ConfigHeadlessClientManagementService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1368#2:215\n1454#2,5:216\n1557#2:221\n1628#2,3:222\n1#3:225\n*S KotlinDebug\n*F\n+ 1 ConfigHeadlessClientManagementService.kt\ncom/facebook/business/cloudbridge/controlplane/account/headless/ConfigHeadlessClientManagementService\n*L\n165#1:215\n165#1:216,5\n172#1:221\n172#1:222,3\n*E\n"})
public final class ConfigHeadlessClientManagementService
implements HeadlessClientManagementService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final HeadlessClientAccessPatterns clientAccessPatterns;
    @NotNull
    private final String appSecret;
    @NotNull
    private final JWTAuth tokenProvider;
    private static final int SECRET_NUM_BYTES = 16;
    public static final int TOKEN_EXPIRATION_SECS = 3600;
    private static final JWTOptions TOKEN_OPTIONS = new JWTOptions().setExpiresInSeconds(3600);
    @NotNull
    private static final String ROLES_CLAIM_KEY = "roles";

    @Inject
    public ConfigHeadlessClientManagementService(@NotNull Vertx vertx, @NotNull HeadlessClientAccessPatterns clientAccessPatterns, @Named(value="app secret") @NotNull String appSecret) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)clientAccessPatterns, (String)"clientAccessPatterns");
        Intrinsics.checkNotNullParameter((Object)appSecret, (String)"appSecret");
        this.clientAccessPatterns = clientAccessPatterns;
        this.appSecret = appSecret;
        JWTAuth jWTAuth = JWTAuth.create((Vertx)vertx, (JWTAuthOptions)new JWTAuthOptions().addPubSecKey(new PubSecKeyOptions().setAlgorithm("HS256").setBuffer(this.appSecret)));
        Intrinsics.checkNotNullExpressionValue((Object)jWTAuth, (String)"create(...)");
        this.tokenProvider = jWTAuth;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object createClient(@NotNull String var1_1, @NotNull List<String> var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createClient.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigHeadlessClientManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createClient(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = clientId;
                $continuation.L$2 = roles;
                $continuation.label = 1;
                v0 = this.getClient(clientId, (Continuation<? super HeadlessClientConfig>)$continuation);
                ** if (v0 != var7_6) goto lbl21
lbl20:
                // 1 sources

                return var7_6;
lbl21:
                // 1 sources

                ** GOTO lbl30
            }
            case 1: {
                roles = (List)$continuation.L$2;
                clientId = (String)$continuation.L$1;
                this = (ConfigHeadlessClientManagementService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl30:
                    // 2 sources

                    throw new IllegalArgumentException("A client already exists with the name: " + clientId + ". Please choose a different name and try again.");
                }
                catch (ElementNotFoundException var4_7) {
                    this.clientAccessPatterns.store(new HeadlessClientConfig(clientId, "", false, roles));
                    return Unit.INSTANCE;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object createClientWithSecret(@NotNull String var1_1, @NotNull String var2_2, @NotNull List<String> var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createClientWithSecret.1)) ** GOTO lbl-1000
        var7_5 = $completion;
        if ((var7_5.label & -2147483648) != 0) {
            var7_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigHeadlessClientManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createClientWithSecret(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (StringsKt.isBlank((CharSequence)clientId) || StringsKt.isBlank((CharSequence)secretInPlaintext) || roles.isEmpty()) {
                    throw new IllegalArgumentException("clientId and secretInPlaintext and roles must not be blank.");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = clientId;
                $continuation.L$2 = secretInPlaintext;
                $continuation.L$3 = roles;
                $continuation.label = 1;
                v0 = this.getClient(clientId, (Continuation<? super HeadlessClientConfig>)$continuation);
                ** if (v0 != var8_7) goto lbl24
lbl23:
                // 1 sources

                return var8_7;
lbl24:
                // 1 sources

                ** GOTO lbl34
            }
            case 1: {
                roles = (List)$continuation.L$3;
                secretInPlaintext = (String)$continuation.L$2;
                clientId = (String)$continuation.L$1;
                this = (ConfigHeadlessClientManagementService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl34:
                    // 2 sources

                    throw new IllegalArgumentException("A client already exists with the name: " + clientId + ". Please choose a different name and try again.");
                }
                catch (ElementNotFoundException var5_8) {
                    this.clientAccessPatterns.store(new HeadlessClientConfig(clientId, new HashValue((Object)secretInPlaintext).toString(), true, roles));
                    return Unit.INSTANCE;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getNewClientSecret(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getNewClientSecret.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigHeadlessClientManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getNewClientSecret(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getClient((String)clientId, (Continuation<? super HeadlessClientConfig>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ConfigHeadlessClientManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                client = (HeadlessClientConfig)v0;
                newSecretPlaintext = this.generateCryptographicallySecureSecret();
                isEnabled = ((CharSequence)client.getHashedClientSecret()).length() == 0 != false ? true : client.isEnabled();
                this.clientAccessPatterns.store(HeadlessClientConfig.copy$default((HeadlessClientConfig)client, null, (String)new HashValue((Object)newSecretPlaintext).toString(), (boolean)(isEnabled != false), null, (int)9, null));
                return newSecretPlaintext;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object disableClient(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof disableClient.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigHeadlessClientManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.disableClient(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getClient((String)clientId, (Continuation<? super HeadlessClientConfig>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ConfigHeadlessClientManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (!(client = (HeadlessClientConfig)v0).isEnabled()) {
                    return Unit.INSTANCE;
                }
                this.clientAccessPatterns.store(HeadlessClientConfig.copy$default((HeadlessClientConfig)client, null, null, (boolean)false, null, (int)11, null));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object enableClient(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof enableClient.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigHeadlessClientManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.enableClient(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.getClient((String)clientId, (Continuation<? super HeadlessClientConfig>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ConfigHeadlessClientManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((client = (HeadlessClientConfig)v0).isEnabled()) {
                    return Unit.INSTANCE;
                }
                if (((CharSequence)client.getHashedClientSecret()).length() == 0) {
                    throw new IllegalStateException("Cannot enable client before generating a client secret.");
                }
                this.clientAccessPatterns.store(HeadlessClientConfig.copy$default((HeadlessClientConfig)client, null, null, (boolean)true, null, (int)11, null));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object getClient(@NotNull String clientId, @NotNull Continuation<? super HeadlessClientConfig> $completion) {
        HeadlessClientConfig headlessClientConfig = this.clientAccessPatterns.load(clientId);
        if (headlessClientConfig == null) {
            throw new ElementNotFoundException("No client exists with the given clientId");
        }
        return headlessClientConfig;
    }

    @Override
    @Nullable
    public Object getAllClients(@NotNull Continuation<? super List<HeadlessClientConfig>> $completion) {
        return this.clientAccessPatterns.loadAll();
    }

    @Override
    @Nullable
    public Object deleteClient(@NotNull String clientId, @NotNull Continuation<? super Unit> $completion) {
        this.clientAccessPatterns.delete(clientId);
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object generateClientCredentialsAccessToken(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super ClientTokenResponse> $completion) {
        if (!($completion instanceof generateClientCredentialsAccessToken.1)) ** GOTO lbl-1000
        var18_4 = $completion;
        if ((var18_4.label & -2147483648) != 0) {
            var18_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ ConfigHeadlessClientManagementService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.generateClientCredentialsAccessToken(null, null, (Continuation<? super ClientTokenResponse>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var19_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = clientSecret;
                $continuation.label = 1;
                v0 = this.getClient((String)clientId, (Continuation<? super HeadlessClientConfig>)$continuation);
                if (v0 == var19_6) {
                    return var19_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                clientSecret = (String)$continuation.L$1;
                this = (ConfigHeadlessClientManagementService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!(client = (HeadlessClientConfig)v0).isEnabled() || ((CharSequence)client.getHashedClientSecret()).length() == 0) {
                    throw new IllegalStateException("This client is disabled. Please enable the client and try again.");
                }
                if (!Intrinsics.areEqual((Object)new HashValue((Object)clientSecret).toString(), (Object)client.getHashedClientSecret())) {
                    throw new IllegalArgumentException("The provided clientSecret is invalid.");
                }
                $this$flatMap$iv = client.getRoles();
                $i$f$flatMap = false;
                var8_11 = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                for (T element$iv$iv : $this$flatMapTo$iv$iv) {
                    it = (String)element$iv$iv;
                    $i$a$-flatMap-ConfigHeadlessClientManagementService$generateClientCredentialsAccessToken$childRoles$1 = false;
                    convertedRole = Role.Companion.convert(new Role(it));
                    list$iv$iv = convertedRole instanceof AdvertiserRole ? ((AdvertiserRole)convertedRole).getChildRoles() : (convertedRole instanceof AgencyRole ? ((AgencyRole)convertedRole).getChildRoles() : CollectionsKt.emptyList());
                    CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$flatMapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    list$iv$iv = (Role)item$iv$iv;
                    var16_19 = destination$iv$iv;
                    $i$a$-map-ConfigHeadlessClientManagementService$generateClientCredentialsAccessToken$childRoles$2 = false;
                    var16_19.add(it.getName());
                }
                childRoles = (List)destination$iv$iv;
                allRoles = CollectionsKt.distinct((Iterable)CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)client.getRoles(), (Iterable)childRoles), (Iterable)HeadlessClientManagementServiceKt.getDefaultRoles(this)));
                accessToken = this.tokenProvider.generateToken(new JsonObject().put("roles", (Object)allRoles), ConfigHeadlessClientManagementService.TOKEN_OPTIONS);
                Intrinsics.checkNotNull((Object)accessToken);
                return new ClientTokenResponse(accessToken, 3600L, null, 4, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object isAccessTokenValid(@NotNull String accessToken, @NotNull List<String> requiredRoles, @NotNull Continuation<? super Boolean> $completion) {
        var4_4 = this;
        try {
            $this$isAccessTokenValid_u24lambda_u242 = var4_4;
            $i$a$-runCatching-ConfigHeadlessClientManagementService$isAccessTokenValid$2 = false;
            user = (User)$this$isAccessTokenValid_u24lambda_u242.tokenProvider.authenticate((Credentials)new TokenCredentials(accessToken)).result();
            var8_11 = user.principal();
            v0 /* !! */  = var8_11;
            if (v0 /* !! */  == null) ** GOTO lbl-1000
            Intrinsics.checkNotNull((Object)v0 /* !! */ );
            v0 /* !! */  = (JsonArray)JsonKt.get((JsonObject)var8_11, (String)"roles");
            if (v0 /* !! */  != null) {
                v1 = v0 /* !! */ .getList();
            } else lbl-1000:
            // 2 sources

            {
                v1 = null;
            }
            roles = v1;
            var8_11 = roles;
            if (var8_11 == null || var8_11.isEmpty() != false) {
                return Boxing.boxBoolean((boolean)false);
            }
            return Boxing.boxBoolean((boolean)roles.containsAll((Collection)requiredRoles));
        }
        catch (Throwable $i$a$-runCatching-ConfigHeadlessClientManagementService$isAccessTokenValid$2) {
            var4_4 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-ConfigHeadlessClientManagementService$isAccessTokenValid$2));
            v2 = Result.exceptionOrNull-impl((Object)var4_4);
            if (v2 == null) {
                v3 = var4_4;
            } else {
                it = v2;
                $i$a$-getOrElse-ConfigHeadlessClientManagementService$isAccessTokenValid$3 = false;
                v3 = Boxing.boxBoolean((boolean)false);
            }
            return v3;
        }
    }

    @Override
    @Nullable
    public Object getRolesFromToken(@NotNull String accessToken, @NotNull Continuation<? super Set<String>> $completion) {
        JsonObject parsedTokenPayload;
        JsonObject jsonObject = parsedTokenPayload = JWT.parse((String)accessToken).getJsonObject("payload");
        JsonArray jsonArray = jsonObject != null ? jsonObject.getJsonArray(ROLES_CLAIM_KEY, new JsonArray()) : null;
        if (jsonArray == null) {
            return SetsKt.emptySet();
        }
        JsonArray rolesPayload = jsonArray;
        Set rolesSet = new LinkedHashSet();
        int n = rolesPayload.size();
        for (int i = 0; i < n; ++i) {
            String string;
            String string2;
            int index = i;
            boolean bl = false;
            String string3 = string2 = rolesPayload.getString(index);
            if (string3 == null) continue;
            Intrinsics.checkNotNull((Object)string3);
            String it = string = string2;
            boolean bl2 = false;
            rolesSet.add(it);
        }
        return rolesSet;
    }

    private final String generateCryptographicallySecureSecret() {
        SecureRandom random = new SecureRandom();
        byte[] secretBuffer = new byte[16];
        random.nextBytes(secretBuffer);
        return Hex.encodeHexString((byte[])secretBuffer).toString();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/headless/ConfigHeadlessClientManagementService$Companion;", "", "()V", "ROLES_CLAIM_KEY", "", "SECRET_NUM_BYTES", "", "TOKEN_EXPIRATION_SECS", "TOKEN_OPTIONS", "Lio/vertx/ext/auth/JWTOptions;", "kotlin.jvm.PlatformType", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

