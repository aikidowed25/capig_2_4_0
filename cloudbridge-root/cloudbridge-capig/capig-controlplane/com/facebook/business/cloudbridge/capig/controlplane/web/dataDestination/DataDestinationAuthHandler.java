/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.IpAddressKt
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth$AddAuthTo
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod
 *  com.google.auth.oauth2.AccessToken
 *  com.google.auth.oauth2.ServiceAccountCredentials
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.http.HttpMethod
 *  io.vertx.ext.web.client.HttpRequest
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.ext.web.multipart.MultipartForm
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.dataDestination;

import com.facebook.business.capig.common.vertx.IpAddressKt;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ApiKeyAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.BasicAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ClientCredentialsAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.JsonWebTokenAuth;
import com.facebook.business.cloudbridge.capig.controlplane.web.dataDestination.DataDestinationAuthHandler;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ApiKeyAuth;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.ServiceAccountCredentials;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.http.HttpMethod;
import io.vertx.ext.web.client.HttpRequest;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.ext.web.multipart.MultipartForm;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 )2\u00020\u0001:\u0001)B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J,\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014J\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00182\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010\u001f\u001a\u0004\u0018\u00010 2\u0014\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014J\u0018\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u001e\u0010#\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u001e\u0010$\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J\u001e\u0010%\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002J$\u0010&\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@\u00a2\u0006\u0002\u0010'J$\u0010(\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0082@\u00a2\u0006\u0002\u0010'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/dataDestination/DataDestinationAuthHandler;", "", "webClient", "Lio/vertx/ext/web/client/WebClient;", "webRequestScreener", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "(Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;)V", "addAuth", "", "env", "Lgraphql/schema/DataFetchingEnvironment;", "authType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "req", "Lio/vertx/ext/web/client/HttpRequest;", "Lio/vertx/core/buffer/Buffer;", "(Lgraphql/schema/DataFetchingEnvironment;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Lio/vertx/ext/web/client/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getApiKeyAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;", "apiKeyAuthInput", "", "", "getApiKeyAuthFromEnv", "getBasicAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/BasicAuth;", "basicAuthInput", "getBasicAuthFromEnv", "getClientCredentialsAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;", "clientCredentialsAuthInput", "getClientCredentialsAuthFromEnv", "getJsonWebTokenAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/JsonWebTokenAuth;", "jsonWebTokenAuthInput", "getJsonWebTokenAuthFromEnv", "handleApiKeyAuth", "handleBasicAuth", "handleBearerTokenAuth", "handleClientCredentialsAuth", "(Lgraphql/schema/DataFetchingEnvironment;Lio/vertx/ext/web/client/HttpRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleJsonWebTokenAuth", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationAuthHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final WebRequestScreener webRequestScreener;
    @NotNull
    private static final List<String> GOOGLE_BIGQUERY_SCOPE = CollectionsKt.listOf((Object)"https://www.googleapis.com/auth/bigquery");

    @Inject
    public DataDestinationAuthHandler(@NotNull WebClient webClient, @NotNull WebRequestScreener webRequestScreener) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        this.webClient = webClient;
        this.webRequestScreener = webRequestScreener;
    }

    @Nullable
    public final ApiKeyAuth getApiKeyAuthFromEnv(@NotNull DataFetchingEnvironment env, @NotNull AuthType authType) {
        Intrinsics.checkNotNullParameter((Object)env, (String)"env");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        if (authType == AuthType.API_KEY) {
            return this.getApiKeyAuth((Map)env.getArgument("apiKeyAuth"));
        }
        return null;
    }

    @Nullable
    public final ApiKeyAuth getApiKeyAuth(@Nullable Map<String, ? extends Object> apiKeyAuthInput2) {
        if (apiKeyAuthInput2 == null) {
            return null;
        }
        Object object = apiKeyAuthInput2.get("name");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        String name = (String)object;
        if (this.webRequestScreener.isHeaderRestricted(name)) {
            String string = "%s is not allowed for the API key.";
            Object[] objectArray = new Object[]{name};
            String string2 = String.format(string, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"format(...)");
            throw new BadRequestSGException(string2, null, 2, null);
        }
        Object object2 = apiKeyAuthInput2.get("value");
        Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
        String string = (String)object2;
        Object object3 = apiKeyAuthInput2.get("addTo");
        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
        return new ApiKeyAuth(name, string, ApiKeyAuth.AddAuthTo.valueOf((String)((String)object3)));
    }

    @Nullable
    public final BasicAuth getBasicAuthFromEnv(@NotNull DataFetchingEnvironment env, @NotNull AuthType authType) {
        Intrinsics.checkNotNullParameter((Object)env, (String)"env");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        if (authType == AuthType.BASIC) {
            return this.getBasicAuth((Map)env.getArgument("basicAuth"));
        }
        return null;
    }

    @Nullable
    public final BasicAuth getBasicAuth(@Nullable Map<String, ? extends Object> basicAuthInput) {
        if (basicAuthInput == null) {
            return null;
        }
        Object object = basicAuthInput.get("credentials");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        return new BasicAuth((String)object);
    }

    @Nullable
    public final ClientCredentialsAuth getClientCredentialsAuthFromEnv(@NotNull DataFetchingEnvironment env, @NotNull AuthType authType) {
        Intrinsics.checkNotNullParameter((Object)env, (String)"env");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        if (authType == AuthType.CLIENT_CREDENTIALS) {
            return this.getClientCredentialsAuth((Map)env.getArgument("clientCredentialsAuth"));
        }
        return null;
    }

    @Nullable
    public final ClientCredentialsAuth getClientCredentialsAuth(@Nullable Map<String, ? extends Object> clientCredentialsAuthInput) {
        if (clientCredentialsAuthInput == null) {
            return null;
        }
        Object object = clientCredentialsAuthInput.get("authEndpoint");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        String string = (String)object;
        Object object2 = clientCredentialsAuthInput.get("httpMethod");
        Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
        com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod httpMethod = com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod.valueOf((String)((String)object2));
        Object object3 = clientCredentialsAuthInput.get("clientId");
        Intrinsics.checkNotNull((Object)object3, (String)"null cannot be cast to non-null type kotlin.String");
        String string2 = (String)object3;
        Object object4 = clientCredentialsAuthInput.get("clientSecret");
        Intrinsics.checkNotNull((Object)object4, (String)"null cannot be cast to non-null type kotlin.String");
        return new ClientCredentialsAuth(string, httpMethod, string2, (String)object4);
    }

    @Nullable
    public final JsonWebTokenAuth getJsonWebTokenAuthFromEnv(@NotNull DataFetchingEnvironment env, @NotNull AuthType authType) {
        Intrinsics.checkNotNullParameter((Object)env, (String)"env");
        Intrinsics.checkNotNullParameter((Object)authType, (String)"authType");
        if (authType == AuthType.JSON_WEB_TOKEN) {
            return this.getJsonWebTokenAuth((Map)env.getArgument("jsonWebTokenAuth"));
        }
        return null;
    }

    @Nullable
    public final JsonWebTokenAuth getJsonWebTokenAuth(@Nullable Map<String, ? extends Object> jsonWebTokenAuthInput) {
        if (jsonWebTokenAuthInput == null) {
            return null;
        }
        Object object = jsonWebTokenAuthInput.get("serviceUserAccount");
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
        String string = (String)object;
        Object object2 = jsonWebTokenAuthInput.get("privateKey");
        Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.String");
        return new JsonWebTokenAuth(string, (String)object2);
    }

    @Nullable
    public final Object addAuth(@NotNull DataFetchingEnvironment env, @NotNull AuthType authType, @NotNull HttpRequest<Buffer> req, @NotNull Continuation<? super Unit> $completion) {
        switch (WhenMappings.$EnumSwitchMapping$0[authType.ordinal()]) {
            case 1: 
            case 2: {
                return Unit.INSTANCE;
            }
            case 3: {
                this.handleApiKeyAuth(env, req);
                break;
            }
            case 4: {
                this.handleBasicAuth(env, req);
                break;
            }
            case 5: {
                Object object = this.handleClientCredentialsAuth(env, req, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
            case 6: {
                Object object = this.handleJsonWebTokenAuth(env, req, $completion);
                if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return object;
                }
                return Unit.INSTANCE;
            }
            case 7: {
                this.handleBearerTokenAuth(env, req);
            }
        }
        return Unit.INSTANCE;
    }

    private final void handleApiKeyAuth(DataFetchingEnvironment env, HttpRequest<Buffer> req) {
        ApiKeyAuth apiKeyAuth;
        ApiKeyAuth apiKeyAuth2 = apiKeyAuth = this.getApiKeyAuthFromEnv(env, AuthType.API_KEY);
        if ((apiKeyAuth2 != null ? apiKeyAuth2.getAddTo() : null) == ApiKeyAuth.AddAuthTo.HEADER) {
            req.putHeader(apiKeyAuth.getName(), apiKeyAuth.getValue());
        } else {
            ApiKeyAuth apiKeyAuth3 = apiKeyAuth;
            if ((apiKeyAuth3 != null ? apiKeyAuth3.getAddTo() : null) == ApiKeyAuth.AddAuthTo.QUERY_PARAM) {
                req.addQueryParam(apiKeyAuth.getName(), apiKeyAuth.getValue());
            }
        }
    }

    private final void handleBasicAuth(DataFetchingEnvironment env, HttpRequest<Buffer> req) {
        BasicAuth basicAuth;
        BasicAuth basicAuth2 = basicAuth = this.getBasicAuthFromEnv(env, AuthType.BASIC);
        req.putHeader("Authorization", "Basic " + (basicAuth2 != null ? basicAuth2.getCredentials() : null));
    }

    /*
     * Unable to fully structure code
     */
    private final Object handleClientCredentialsAuth(DataFetchingEnvironment var1_1, HttpRequest<Buffer> var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleClientCredentialsAuth.1)) ** GOTO lbl-1000
        var11_4 = $completion;
        if ((var11_4.label & -2147483648) != 0) {
            var11_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationAuthHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DataDestinationAuthHandler.access$handleClientCredentialsAuth(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                clientCredentialsAuth = this.getClientCredentialsAuthFromEnv((DataFetchingEnvironment)env, AuthType.CLIENT_CREDENTIALS);
                v0 = clientCredentialsAuth;
                v1 = clientCredentialsAuth;
                requestData = MultipartForm.create().attribute("client_id", v0 != null ? v0.getClientId() : null).attribute("client_secret", v1 != null ? v1.getClientSecret() : null).attribute("grant_type", "client_credentials");
                v2 = clientCredentialsAuth;
                if (v2 != null && (v2 = v2.getAuthEndpoint()) != null) {
                    it = v2;
                    $i$a$-let-DataDestinationAuthHandler$handleClientCredentialsAuth$2 = false;
                    if (IpAddressKt.isUrlHostRestricted((String)it)) {
                        throw new BadRequestSGException("Invalid URL", null, 2, null);
                    }
                }
                v3 = clientCredentialsAuth;
                v4 = clientCredentialsAuth;
                var7_11 = this.webClient.requestAbs(HttpMethod.valueOf(v4 != null && (v4 = v4.getHttpMethod()) != null ? v4.name() : null), v3 != null ? v3.getAuthEndpoint() : null).sendMultipartForm(requestData);
                Intrinsics.checkNotNullExpressionValue((Object)var7_11, (String)"sendMultipartForm(...)");
                $continuation.L$0 = req;
                $continuation.label = 1;
                v5 = VertxCoroutineKt.coAwait((Future)var7_11, (Continuation)$continuation);
                if (v5 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl36
            }
            case 1: {
                req = (HttpRequest)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl36:
                // 2 sources

                response = (HttpResponse)v5;
                accessToken = response.bodyAsJsonObject().getString("access_token");
                req.putHeader("Authorization", "Bearer " + accessToken);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object handleJsonWebTokenAuth(DataFetchingEnvironment env, HttpRequest<Buffer> req, Continuation<? super Unit> $completion) {
        String privateKey;
        JsonWebTokenAuth jsonWebTokensAuth;
        JsonWebTokenAuth jsonWebTokenAuth = jsonWebTokensAuth = this.getJsonWebTokenAuthFromEnv(env, AuthType.JSON_WEB_TOKEN);
        String serviceUserAccount = jsonWebTokenAuth != null ? jsonWebTokenAuth.getServiceUserAccount() : null;
        JsonWebTokenAuth jsonWebTokenAuth2 = jsonWebTokensAuth;
        String string = privateKey = jsonWebTokenAuth2 != null ? jsonWebTokenAuth2.getPrivateKey() : null;
        String privateKeyUnescaped = string != null ? StringsKt.replace$default((String)string, (String)"\\n", (String)"\n", (boolean)false, (int)4, null) : null;
        ServiceAccountCredentials serviceAccountCredentials = ServiceAccountCredentials.fromPkcs8(null, (String)serviceUserAccount, (String)privateKeyUnescaped, null, (Collection)GOOGLE_BIGQUERY_SCOPE);
        Intrinsics.checkNotNullExpressionValue((Object)serviceAccountCredentials, (String)"fromPkcs8(...)");
        ServiceAccountCredentials credential = serviceAccountCredentials;
        AccessToken token = credential.refreshAccessToken();
        req.putHeader("Authorization", "Bearer " + token.getTokenValue());
        return Unit.INSTANCE;
    }

    private final void handleBearerTokenAuth(DataFetchingEnvironment env, HttpRequest<Buffer> req) {
        String bearerToken = (String)env.getArgument("bearerToken");
        req.putHeader("Authorization", "Bearer " + bearerToken);
    }

    public static final /* synthetic */ Object access$handleClientCredentialsAuth(DataDestinationAuthHandler $this, DataFetchingEnvironment env, HttpRequest req, Continuation $completion) {
        return $this.handleClientCredentialsAuth(env, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$handleJsonWebTokenAuth(DataDestinationAuthHandler $this, DataFetchingEnvironment env, HttpRequest req, Continuation $completion) {
        return $this.handleJsonWebTokenAuth(env, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/dataDestination/DataDestinationAuthHandler$Companion;", "", "()V", "GOOGLE_BIGQUERY_SCOPE", "", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AuthType.values().length];
            try {
                nArray[AuthType.NONE.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.UNKNOWN.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.API_KEY.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.BASIC.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.CLIENT_CREDENTIALS.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.JSON_WEB_TOKEN.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.BEARER_TOKEN.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

