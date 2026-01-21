/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotAuthorizedSGException
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData
 *  io.vertx.core.Future
 *  io.vertx.core.MultiMap
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.core.json.Json
 *  io.vertx.kotlin.core.json.JsonKt
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.JvmClassMappingKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.common;

import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotAuthorizedSGException;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteClientSessionAuthToken;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClientImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.HealthCheckDataDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import io.vertx.core.Future;
import io.vertx.core.MultiMap;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.core.json.Json;
import io.vertx.kotlin.core.json.JsonKt;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u0011\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ$\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0010JN\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\u0004\u0018\u00010\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ*\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010!J \u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010&J(\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010)J@\u0010*\u001a\u0004\u0018\u0001H+\"\b\b\u0000\u0010+*\u00020\u00132\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\b2\f\u0010-\u001a\b\u0012\u0004\u0012\u0002H+0.H\u0096@\u00a2\u0006\u0002\u0010/J&\u00100\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010)J\u001e\u00103\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010 \u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00065"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClientImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "(Lio/vertx/ext/web/client/WebClient;)V", "checkHubStatus", "", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeGraphQLCall", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "query", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "variables", "", "", "remoteClientSessionAuthToken", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;", "accessToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCookie", "cookies", "", "cookieName", "getHealthCheckData", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/HealthCheckDataDTO;", "getInstanceMetadata", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "sessionCookie", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartnerData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSystemAccessToken", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clientId", "clientSecret", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantDataFromRemoteHost", "T", "tenantId", "type", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Ljava/lang/String;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWebSessionCookie", "username", "password", "getXSRFTokenAndRefreshedWebSessionCookie", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nRemoteInstanceClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteInstanceClientImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClientImpl\n+ 2 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,296:1\n62#2:297\n*S KotlinDebug\n*F\n+ 1 RemoteInstanceClientImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClientImpl\n*L\n180#1:297\n*E\n"})
public final class RemoteInstanceClientImpl
implements RemoteInstanceClient {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final WebClient webClient;
    @NotNull
    public static final String GENERIC_ERROR_MESSAGE = "Problem connecting with server";

    @Inject
    public RemoteInstanceClientImpl(@Named(value="WebClient Remote Instance Client") @NotNull WebClient webClient) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        this.webClient = webClient;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object executeGraphQLCall(@NotNull String var1_1, @NotNull String var2_2, @Nullable Map<String, ? extends Object> var3_3, @Nullable RemoteClientSessionAuthToken var4_4, @Nullable String var5_5, @NotNull Continuation<? super HttpResponse<Buffer>> $completion) {
        if (!($completion instanceof executeGraphQLCall.1)) ** GOTO lbl-1000
        var12_7 = $completion;
        if ((var12_7.label & -2147483648) != 0) {
            var12_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.executeGraphQLCall(null, null, null, null, null, (Continuation<? super HttpResponse<Buffer>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (remoteClientSessionAuthToken == null && accessToken == null) {
                    throw new BadRequestSGException("Access token or session cookie not provided", null, 2, null);
                }
                request = this.webClient.postAbs((String)url);
                request.putHeader("Content-Type", "application/json");
                if (remoteClientSessionAuthToken != null) {
                    request.putHeader("Cookie", remoteClientSessionAuthToken.getCookie());
                    if (remoteClientSessionAuthToken.getXsrfToken() != null) {
                        request.putHeader("x-xsrf-token", remoteClientSessionAuthToken.getXsrfToken());
                    }
                } else {
                    request.putHeader("Authorization", "Bearer " + (String)accessToken);
                }
                var9_11 = new Pair[]{TuplesKt.to((Object)"query", (Object)query), TuplesKt.to((Object)"variables", (Object)variables)};
                body = MapsKt.mapOf((Pair[])var9_11);
                var10_13 = request.sendJson((Object)body);
                Intrinsics.checkNotNullExpressionValue((Object)var10_13, (String)"sendJson(...)");
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var10_13, (Continuation)$continuation);
                if (v0 == var13_9) {
                    return var13_9;
                }
                ** GOTO lbl38
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"coAwait(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object executeGraphQLCall(@NotNull InfraMigrationConfig var1_1, @NotNull String var2_2, @NotNull Continuation<? super HttpResponse<Buffer>> $completion) {
        if (!($completion instanceof executeGraphQLCall.2)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.executeGraphQLCall(null, null, (Continuation<? super HttpResponse<Buffer>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (infraMigrationConfig.getInstanceAccessData() == null) {
                    throw new BadRequestSGException("Access Credentials are not present", null, 2, null);
                }
                v0 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v0);
                useClientCredentials = v0.getUseClientCredentials();
                if (!useClientCredentials) {
                    v1 = infraMigrationConfig.getInstanceAccessData();
                    Intrinsics.checkNotNull((Object)v1);
                    if (v1.getSession() == null) {
                        throw new BadRequestSGException("Session Token is not present", null, 2, null);
                    }
                }
                if (useClientCredentials) ** GOTO lbl29
                v2 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v2);
                v3 = v2.getSession();
                v4 = v3;
                Intrinsics.checkNotNull((Object)v3);
                ** GOTO lbl46
lbl29:
                // 1 sources

                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = query;
                $continuation.Z$0 = useClientCredentials;
                $continuation.label = 1;
                v5 = this.getSystemAccessToken(infraMigrationConfig, (Continuation<? super String>)$continuation);
                if (v5 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl45
            }
            case 1: {
                useClientCredentials = $continuation.Z$0;
                query = (String)$continuation.L$2;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (RemoteInstanceClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl45:
                // 2 sources

                v4 = (String)v5;
lbl46:
                // 2 sources

                accessToken = v4;
                v6 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v6);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v7 = this.executeGraphQLCall(v6.getUrl() + "/hub/graphql/", var2_2, null, useClientCredentials != false ? null : new RemoteClientSessionAuthToken(accessToken, null), useClientCredentials != false ? accessToken : null, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v7 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl60
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl60:
                // 2 sources

                return v7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getSystemAccessToken(InfraMigrationConfig var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof getSystemAccessToken.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return RemoteInstanceClientImpl.access$getSystemAccessToken(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = infraMigrationConfig.getInstanceAccessData();
                url = v0 != null ? v0.getUrl() : null;
                v1 = infraMigrationConfig.getInstanceAccessData();
                clientId = v1 != null ? v1.getClientId() : null;
                v2 = infraMigrationConfig.getInstanceAccessData();
                clientSecret = v2 != null ? v2.getClientSecret() : null;
                migrationId = infraMigrationConfig.getId();
                var7_10 = url;
                if (var7_10 == null || var7_10.length() == 0) {
                    throw new BadRequestSGException("url is empty for migrationId - " + migrationId, null, 2, null);
                }
                var7_10 = clientId;
                if (var7_10 == null || var7_10.length() == 0) {
                    throw new BadRequestSGException("clientId is empty for migrationId - " + migrationId, null, 2, null);
                }
                var7_10 = clientSecret;
                if (var7_10 == null || var7_10.length() == 0) {
                    throw new BadRequestSGException("clientSecret is empty for migrationId - " + migrationId, null, 2, null);
                }
                $continuation.label = 1;
                v3 = this.getSystemAccessToken(url, clientId, clientSecret, (Continuation<? super String>)$continuation);
                if (v3 == var10_5) {
                    return var10_5;
                }
                ** GOTO lbl36
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl36:
                // 2 sources

                v4 = (String)v3;
                if (v4 == null) {
                    throw new BadRequestSGException("Unable to fetch access token from the client credentials provided.", null, 2, null);
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getSystemAccessToken(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getSystemAccessToken.2)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSystemAccessToken(null, null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                form = MultiMap.caseInsensitiveMultiMap();
                form.set("client_id", (String)clientId);
                form.set("client_secret", (String)clientSecret);
                form.set("grant_type", "client_credentials");
                var7_9 = this.webClient.postAbs((String)url + "/clients/token").sendForm(form);
                Intrinsics.checkNotNullExpressionValue((Object)var7_9, (String)"sendForm(...)");
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var7_9, (Continuation)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl29
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                if ((response = (HttpResponse)v0).statusCode() == 200) {
                    v1 = response.bodyAsJsonObject();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"bodyAsJsonObject(...)");
                    return JsonKt.get((JsonObject)v1, (String)"access_token");
                }
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object checkHubStatus(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof checkHubStatus.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.checkHubStatus(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = this.webClient.getAbs((String)url + "/hub/health").send();
                Intrinsics.checkNotNullExpressionValue((Object)var4_6, (String)"send(...)");
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var4_6, (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((healthCheckResponse = (HttpResponse)v0).statusCode() == 200) {
                    healthCheckResponseJson = healthCheckResponse.bodyAsJsonObject();
                    Intrinsics.checkNotNull((Object)healthCheckResponseJson);
                    if (Intrinsics.areEqual((Object)JsonKt.get((JsonObject)healthCheckResponseJson, (String)"status"), (Object)"UP")) {
                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                return Boxing.boxBoolean((boolean)false);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String getCookie(List<String> cookies, String cookieName) {
        for (String cookie : cookies) {
            if (!StringsKt.contains$default((CharSequence)cookie, (CharSequence)cookieName, (boolean)false, (int)2, null)) continue;
            String[] stringArray = new String[]{";"};
            return (String)StringsKt.split$default((CharSequence)cookie, (String[])stringArray, (boolean)false, (int)0, (int)6, null).get(0);
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getHealthCheckData(@NotNull String var1_1, @NotNull Continuation<? super HealthCheckDataDTO> $completion) {
        if (!($completion instanceof getHealthCheckData.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getHealthCheckData(null, (Continuation<? super HealthCheckDataDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_6 = this.webClient.getAbs((String)url + "/hub/health").send();
                Intrinsics.checkNotNullExpressionValue((Object)var4_6, (String)"send(...)");
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var4_6, (Continuation)$continuation);
                if (v0 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((healthCheckResponse = (HttpResponse)v0).statusCode() == 200) {
                    healthCheckResponseJson = healthCheckResponse.bodyAsJsonObject();
                    healthCheckArray = healthCheckResponseJson.getJsonArray("checks");
                    var7_10 = healthCheckArray.size();
                    for (pos = 0; pos < var7_10; ++pos) {
                        check = healthCheckArray.getJsonObject(pos);
                        data = check.getJsonObject("data");
                        if (data == null) continue;
                        return new HealthCheckDataDTO((String)JsonKt.get((JsonObject)data, (String)"cluster_type"), (String)JsonKt.get((JsonObject)data, (String)"instance_id"));
                    }
                }
                throw new Exception("Failed to get health check data");
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getWebSessionCookie(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getWebSessionCookie.1)) ** GOTO lbl-1000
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
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getWebSessionCookie(null, null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = username;
                $continuation.L$3 = password;
                $continuation.label = 1;
                v0 = this.checkHubStatus(url, (Continuation<? super Boolean>)$continuation);
                if (v0 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                password = (String)$continuation.L$3;
                username = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (RemoteInstanceClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new BadRequestSGException("The url provided is not running, please check the instance and try again!", null, 2, null);
                }
                request = this.webClient.postAbs(url + "/auth/login-auth");
                $i$f$json = false;
                var8_10 = Json.INSTANCE;
                var11_11 = request;
                $i$a$-json-RemoteInstanceClientImpl$getWebSessionCookie$response$1 = false;
                var10_13 = new Pair[]{TuplesKt.to((Object)"username", (Object)username), TuplesKt.to((Object)"password", (Object)password)};
                v1 = var11_11.sendJsonObject(JsonKt.obj((Json)$this$getWebSessionCookie_u24lambda_u240, (Pair[])var10_13));
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"sendJsonObject(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v2 = VertxCoroutineKt.coAwait((Future)v1, (Continuation)$continuation);
                if (v2 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl52
            }
            case 2: {
                this = (RemoteInstanceClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl52:
                // 2 sources

                if ((response = (HttpResponse)v2).statusCode() == 401) {
                    throw new NotAuthorizedSGException("Incorrect credentials or url provided for migration", null, 2, null);
                }
                if (response.statusCode() != 200) {
                    throw new InternalServerSGException("Problem connecting with server", null, 2, null);
                }
                v3 = response.cookies();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"cookies(...)");
                v4 = this.getCookie(v3, "vertx-web.session");
                if (v4 == null) {
                    throw new InternalServerSGException("Unable to fetch session cookie", null, 2, null);
                }
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getXSRFTokenAndRefreshedWebSessionCookie(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super RemoteClientSessionAuthToken> $completion) {
        if (!($completion instanceof getXSRFTokenAndRefreshedWebSessionCookie.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getXSRFTokenAndRefreshedWebSessionCookie(null, null, (Continuation<? super RemoteClientSessionAuthToken>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                request = this.webClient.getAbs((String)url + "/hub/");
                request.putHeader("Cookie", (String)sessionCookie);
                var6_8 = request.send();
                Intrinsics.checkNotNullExpressionValue((Object)var6_8, (String)"send(...)");
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var6_8, (Continuation)$continuation);
                if (v0 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                this = (RemoteInstanceClientImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                if ((response = (HttpResponse)v0).statusCode() == 200) {
                    v1 = response.cookies();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"cookies(...)");
                    xsrfToken = this.getCookie(v1, "XSRF-TOKEN");
                    var8_10 = response.cookies();
                    Intrinsics.checkNotNullExpressionValue((Object)var8_10, (String)"cookies(...)");
                    webSessionCookie = this.getCookie((List<String>)var8_10, "vertx-web.session");
                    if (webSessionCookie != null && xsrfToken != null) {
                        var8_10 = new String[]{"="};
                        return new RemoteClientSessionAuthToken(webSessionCookie, (String)StringsKt.split$default((CharSequence)xsrfToken, (String[])var8_10, (boolean)false, (int)0, (int)6, null).get(1));
                    }
                }
                throw new InternalServerSGException("Problem connecting with server", null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getInstanceMetadata(@NotNull String var1_1, @Nullable RemoteClientSessionAuthToken var2_2, @Nullable String var3_3, @NotNull Continuation<? super InstanceMetadata> $completion) {
        if (!($completion instanceof getInstanceMetadata.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getInstanceMetadata(null, null, null, (Continuation<? super InstanceMetadata>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                request = this.webClient.postAbs((String)url + "/hub/migration/instance-metadata");
                if (sessionCookie != null) {
                    request.putHeader("cookie", sessionCookie.getCookie());
                    if (sessionCookie.getXsrfToken() != null) {
                        request.putHeader("x-xsrf-token", sessionCookie.getXsrfToken());
                    }
                } else if (accessToken != null) {
                    request.putHeader("Authorization", "Bearer " + (String)accessToken);
                } else {
                    throw new InternalServerSGException("No access token/session cookie found", null, 2, null);
                }
                request.putHeader("content-type", "application/json");
                var7_9 = request.send();
                Intrinsics.checkNotNullExpressionValue((Object)var7_9, (String)"send(...)");
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var7_9, (Continuation)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl37
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                if ((response = (HttpResponse)v0).statusCode() == 200) {
                    v1 = response.bodyAsJsonObject().mapTo(InstanceMetadata.class);
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"mapTo(...)");
                    return v1;
                }
                throw new InternalServerSGException("Problem connecting with server", null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getPartnerData(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super PartnerData> $completion) {
        if (!($completion instanceof getPartnerData.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ RemoteInstanceClientImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPartnerData(null, null, (Continuation<? super PartnerData>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                request = this.webClient.postAbs((String)url + "/hub/migration/partner-data");
                request.putHeader("Authorization", "Bearer " + (String)accessToken);
                var6_8 = request.send();
                Intrinsics.checkNotNullExpressionValue((Object)var6_8, (String)"send(...)");
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var6_8, (Continuation)$continuation);
                if (v0 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl25
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                if ((response = (HttpResponse)v0).statusCode() == 200) {
                    return response.bodyAsJsonObject().mapTo(PartnerData.class);
                }
                return null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public <T> Object getTenantDataFromRemoteHost(@NotNull String var1_1, @NotNull InfraMigrationConfig var2_2, @NotNull String var3_3, @NotNull KClass<T> var4_4, @NotNull Continuation<? super T> $completion) {
        block15: {
            if (!($completion instanceof getTenantDataFromRemoteHost.1)) ** GOTO lbl-1000
            var13_6 = $completion;
            if ((var13_6.label & -2147483648) != 0) {
                var13_6.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    boolean Z$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ RemoteInstanceClientImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.getTenantDataFromRemoteHost(null, null, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var14_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = infraMigrationConfig.getInstanceAccessData();
                    if (v0 == null) {
                        throw new BadRequestSGException("Access Credentials are not present while fetching tenant data from remote host", null, 2, null);
                    }
                    useClientCredentials = v0.getUseClientCredentials();
                    if (!useClientCredentials) {
                        v1 = infraMigrationConfig.getInstanceAccessData();
                        Intrinsics.checkNotNull((Object)v1);
                        if (v1.getSession() == null) {
                            throw new BadRequestSGException("Session Token is not present while fetching tenant data from remote host", null, 2, null);
                        }
                    }
                    if (!useClientCredentials) break;
                    $continuation.L$0 = this;
                    $continuation.L$1 = url;
                    $continuation.L$2 = tenantId;
                    $continuation.L$3 = type;
                    $continuation.Z$0 = useClientCredentials;
                    $continuation.label = 1;
                    v2 = this.getSystemAccessToken((InfraMigrationConfig)infraMigrationConfig, (Continuation<? super String>)$continuation);
                    if (v2 == var14_8) {
                        return var14_8;
                    }
                    ** GOTO lbl40
                }
                case 1: {
                    useClientCredentials = $continuation.Z$0;
                    type = (KClass)$continuation.L$3;
                    tenantId = (String)$continuation.L$2;
                    url = (String)$continuation.L$1;
                    this = (RemoteInstanceClientImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl40:
                    // 2 sources

                    v3 = (String)v2;
                    break block15;
                }
            }
            v4 = infraMigrationConfig.getInstanceAccessData();
            Intrinsics.checkNotNull((Object)v4);
            v5 = v4.getSession();
            v3 = v5;
            Intrinsics.checkNotNull((Object)v5);
        }
        accessToken = v3;
        form = MultiMap.caseInsensitiveMultiMap();
        form.set("tenantId", tenantId);
        request = this.webClient.postAbs(url);
        if (useClientCredentials) {
            request.putHeader("Authorization", "Bearer " + accessToken);
        } else {
            request.putHeader("cookie", accessToken);
            request.putHeader("content-type", "application/json");
        }
        var11_13 = request.sendForm(form);
        Intrinsics.checkNotNullExpressionValue((Object)var11_13, (String)"sendForm(...)");
        $continuation.L$0 = type;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.label = 2;
        v6 = VertxCoroutineKt.coAwait((Future)var11_13, $continuation);
        if (v6 == var14_8) {
            return var14_8;
        }
        ** GOTO lbl76
        {
            case 2: {
                type = (KClass)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl76:
                // 2 sources

                if ((response = (HttpResponse)v6).statusCode() == 200) {
                    return response.bodyAsJsonObject().mapTo(JvmClassMappingKt.getJavaClass((KClass)type));
                }
                throw new BadRequestSGException("Unable to get tenant data from remote host. Got status code " + response.statusCode() + " with message " + response.statusMessage(), null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getSystemAccessToken(RemoteInstanceClientImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.getSystemAccessToken(infraMigrationConfig, (Continuation<? super String>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClientImpl$Companion;", "", "()V", "GENERIC_ERROR_MESSAGE", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

