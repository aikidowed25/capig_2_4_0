/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType
 *  com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.random.Random
 *  kotlin.ranges.CharRange
 *  kotlin.ranges.IntRange
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  okhttp3.MediaType
 *  okhttp3.MultipartBody
 *  okhttp3.MultipartBody$Builder
 *  okhttp3.RequestBody
 *  okhttp3.internal.Util
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType;
import com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CloudflareSnippetCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.model.CloudflareSnippetRulesResponse;
import com.facebook.business.cloudbridge.hub.graphql.data.model.CustomSnippetRuleRecord;
import com.facebook.business.cloudbridge.hub.graphql.data.model.CustomSnippetRuleRecordOutput;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareSnippetCreator;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Closeable;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.CharRange;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eJ&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0014J\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eJ\u0012\u0010\u001a\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0002J&\u0010\u001d\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator;", "", "cloudflareClient", "Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "(Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;)V", "associateSnippetRule", "", "token", "", "zoneId", "tenantDomain", "createSnippet", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/CloudflareSnippetCreationResultDTO;", "hostname", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createSnippetFileLocally", "Ljava/io/File;", "shortInstance", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findNewSnippetRuleExpression", "generateRandomString", "length", "", "hasSnippetOrCreate", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudflareSnippetCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudflareSnippetCreator.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1#2:232\n1557#3:233\n1628#3,3:234\n*S KotlinDebug\n*F\n+ 1 CloudflareSnippetCreator.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator\n*L\n199#1:233\n199#1:234,3\n*E\n"})
public final class CloudflareSnippetCreator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudflareClient cloudflareClient;
    @NotNull
    private final ObjectMapper objectMapper;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final InfraTelemetryPublisher infraTelemetryPublisher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudflareSnippetCreator(@NotNull CloudflareClient cloudflareClient, @Named(value="ConfiguredObjectMapper") @NotNull ObjectMapper objectMapper, @NotNull ClusterMetadata clusterMetadata, @NotNull InfraTelemetryPublisher infraTelemetryPublisher) {
        Intrinsics.checkNotNullParameter((Object)cloudflareClient, (String)"cloudflareClient");
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        this.cloudflareClient = cloudflareClient;
        this.objectMapper = objectMapper;
        this.clusterMetadata = clusterMetadata;
        this.infraTelemetryPublisher = infraTelemetryPublisher;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createSnippet(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super CloudflareSnippetCreationResultDTO> $completion) {
        if (!($completion instanceof createSnippet.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareSnippetCreator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createSnippet(null, null, null, (Continuation<? super CloudflareSnippetCreationResultDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                shortInstanceId = this.clusterMetadata.getShortInstanceId();
                $continuation.L$0 = this;
                $continuation.L$1 = token;
                $continuation.L$2 = zoneId;
                $continuation.L$3 = hostname;
                $continuation.L$4 = shortInstanceId;
                $continuation.label = 1;
                v0 = this.createSnippetFileLocally(hostname, CloudflareSnippetCreator.generateRandomString$default(this, 0, 1, null), (Continuation<? super File>)$continuation);
                if (v0 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl31
            }
            case 1: {
                shortInstanceId = (String)$continuation.L$4;
                hostname = (String)$continuation.L$3;
                zoneId = (String)$continuation.L$2;
                token = (String)$continuation.L$1;
                this = (CloudflareSnippetCreator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                tempSnippetFile = (File)v0;
                formBody = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM).addFormDataPart("files", tempSnippetFile.getName(), RequestBody.Companion.create(tempSnippetFile, MediaType.Companion.parse("text/javascript"))).addFormDataPart("metadata", "{\"main_module\": \"" + tempSnippetFile.getName() + "\"}").build();
                apiUrl = "/" + zoneId + "/snippets/sgw_" + shortInstanceId;
                v1 = responseBody = this.cloudflareClient.executeMultipartBodyRequest(apiUrl, token, RequestType.PUT, formBody).getBody();
                v2 = v1 != null ? StringsKt.contains$default((CharSequence)v1, (CharSequence)"\"success\":true", (boolean)false, (int)2, null) : false;
                if (v2) {
                    try {
                        $i$a$-runCatching-CloudflareSnippetCreator$createSnippet$2 = false;
                        v3 = tempSnippetFile.getPath();
                        Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getPath(...)");
                        v4 = Paths.get(v3, new String[0]);
                        Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"get(...)");
                        var10_14 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)Files.deleteIfExists(v4)));
                    }
                    catch (Throwable var11_15) {
                        var10_14 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_15));
                    }
                    v5 = Result.exceptionOrNull-impl((Object)var10_14);
                    if (v5 != null) {
                        exception = var11_16 = v5;
                        $i$a$-onFailure-CloudflareSnippetCreator$createSnippet$3 = false;
                        CloudflareSnippetCreator.logger.warn(exception, (Function0)new Function0<Object>(tempSnippetFile){
                            final /* synthetic */ File $tempSnippetFile;
                            {
                                this.$tempSnippetFile = $tempSnippetFile;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Cloud not delete temporary snippet file [" + this.$tempSnippetFile.getAbsolutePath() + "]";
                            }
                        });
                    }
                } else {
                    throw new BadRequestSGException("Snippet code for Cloudflare is unable to be created for the domain = " + hostname + ", with error message = " + responseBody, null, 2, null);
                }
                return new CloudflareSnippetCreationResultDTO(false, null, 3, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final String findNewSnippetRuleExpression(@NotNull String token, @NotNull String zoneId, @NotNull String tenantDomain) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)tenantDomain, (String)"tenantDomain");
        String shortInstanceId = this.clusterMetadata.getShortInstanceId();
        String apiUrl = "/" + zoneId + "/snippets/snippet_rules";
        CloudflareSnippetRulesResponse cloudflareSnippetRulesResponse = (CloudflareSnippetRulesResponse)ConversionKt.toClass((CloudflareResponse)CloudflareClient.executeRequest$default((CloudflareClient)this.cloudflareClient, (String)apiUrl, (String)token, (RequestType)RequestType.GET, null, (int)8, null), (ObjectMapper)this.objectMapper, CloudflareSnippetRulesResponse.class);
        boolean newRule = true;
        List list = cloudflareSnippetRulesResponse.getResult();
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        List existingRules = list;
        List outputRules = new ArrayList();
        for (CustomSnippetRuleRecord rule : existingRules) {
            String snippetName = rule.getSnippet_name();
            if (Intrinsics.areEqual((Object)snippetName, (Object)("sgw_" + shortInstanceId))) {
                String expression = rule.getExpression() + "  or (http.request.full_uri wildcard \"https://" + tenantDomain + "*\") ";
                outputRules.add(new CustomSnippetRuleRecordOutput(rule.getDescription(), rule.getEnabled(), expression, rule.getSnippet_name()));
                newRule = false;
                continue;
            }
            if (((CharSequence)snippetName).length() == 0) continue;
            outputRules.add(new CustomSnippetRuleRecordOutput(rule.getDescription(), rule.getEnabled(), rule.getExpression(), rule.getSnippet_name()));
        }
        if (newRule) {
            outputRules.add(new CustomSnippetRuleRecordOutput("sgw snippetrule", true, "(http.request.full_uri wildcard \"https://" + tenantDomain + "*\")", "sgw_" + shortInstanceId));
        }
        return CollectionsKt.joinToString$default((Iterable)outputRules, (CharSequence)",", null, null, (int)0, null, (Function1)findNewSnippetRuleExpression.1.INSTANCE, (int)30, null);
    }

    public final boolean associateSnippetRule(@NotNull String token, @NotNull String zoneId, @NotNull String tenantDomain) {
        String responseBody;
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)tenantDomain, (String)"tenantDomain");
        String newExpression = this.findNewSnippetRuleExpression(token, zoneId, tenantDomain);
        if (((CharSequence)newExpression).length() == 0) {
            return false;
        }
        String requestBody = StringsKt.trimIndent((String)("\n        {\n          \"rules\": [\n            " + newExpression + "\n          ]\n        }\n        "));
        String apiUrl = "/" + zoneId + "/snippets/snippet_rules";
        String string = responseBody = this.cloudflareClient.executeRequest(apiUrl, token, RequestType.PUT, requestBody).getBody();
        return string != null ? StringsKt.contains$default((CharSequence)string, (CharSequence)"\"success\":true", (boolean)false, (int)2, null) : false;
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Nullable
    public final Object hasSnippetOrCreate(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super CloudflareSnippetCreationResultDTO> $completion) {
        if (!($completion instanceof hasSnippetOrCreate.1)) ** GOTO lbl-1000
        var14_5 = $completion;
        if ((var14_5.label & -2147483648) != 0) {
            var14_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareSnippetCreator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.hasSnippetOrCreate(null, null, null, (Continuation<? super CloudflareSnippetCreationResultDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                shortInstanceId = this.clusterMetadata.getShortInstanceId();
                apiUrl = "/" + (String)zoneId + "/snippets/sgw_" + shortInstanceId;
                v0 = responseBody = CloudflareClient.executeRequest$default((CloudflareClient)this.cloudflareClient, (String)apiUrl, (String)token, (RequestType)RequestType.GET, null, (int)8, null).getBody();
                if (v0 != null ? StringsKt.contains$default((CharSequence)v0, (CharSequence)"\"success\":true", (boolean)false, (int)2, null) : false) return new CloudflareSnippetCreationResultDTO(false, null, 3, null);
                createdSnippet = new Ref.ObjectRef();
                createdSnippet.element = new CloudflareSnippetCreationResultDTO(false, null, 3, null);
                $i$a$-runCatching-CloudflareSnippetCreator$hasSnippetOrCreate$2 = false;
                var10_15 /* !! */  = createdSnippet;
                $continuation.L$0 = this;
                $continuation.L$1 = createdSnippet;
                $continuation.L$2 = var10_15 /* !! */ ;
                $continuation.label = 1;
                v1 = this.createSnippet((String)token, (String)zoneId, (String)hostname, (Continuation<? super CloudflareSnippetCreationResultDTO>)$continuation);
                ** if (v1 != var15_7) goto lbl30
lbl29:
                // 1 sources

                return var15_7;
lbl30:
                // 1 sources

                ** GOTO lbl40
            }
            case 1: {
                $i$a$-runCatching-CloudflareSnippetCreator$hasSnippetOrCreate$2 = false;
                var10_15 /* !! */  = (Ref.ObjectRef)$continuation.L$2;
                createdSnippet = (Ref.ObjectRef)$continuation.L$1;
                this = (CloudflareSnippetCreator)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl40:
                    // 2 sources

                    var10_15 /* !! */ .element = v1;
                    var9_13 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable var10_16) {
                    var9_13 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var10_16));
                }
                v2 = Result.exceptionOrNull-impl((Object)var9_13);
                if (v2 == null) return createdSnippet.element;
                var10_15 /* !! */  = v2;
                exception = var10_15 /* !! */ ;
                $i$a$-onFailure-CloudflareSnippetCreator$hasSnippetOrCreate$3 = false;
                CloudflareSnippetCreator.logger.error((Function0)new Function0<Object>(exception){
                    final /* synthetic */ Throwable $exception;
                    {
                        this.$exception = $exception;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Cloudflare Snippet is not existed. Failed to create Snippet in Cloudflare with the message: " + this.$exception.getMessage();
                    }
                });
                $continuation.L$0 = createdSnippet;
                $continuation.L$1 = var9_13;
                $continuation.L$2 = exception;
                $continuation.label = 2;
                v3 = this.infraTelemetryPublisher.log(new InfraEvent(String.valueOf(Clock.systemUTC().millis()), "CLOUDFLARE_SNIPPET_CREATION", "SNIPPET_CREATION_ERROR", "Cloudflare Snippet is not existed. Failed to create Snippet in Cloudflare with the message: " + exception.getMessage()), (Continuation)$continuation);
                if (v3 == var15_7) {
                    return var15_7;
                }
                ** GOTO lbl67
            }
            case 2: {
                $i$a$-onFailure-CloudflareSnippetCreator$hasSnippetOrCreate$3 = false;
                exception = (Throwable)$continuation.L$2;
                var9_14 = $continuation.L$1;
                createdSnippet = (Ref.ObjectRef)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl67:
                // 2 sources

                createdSnippet.element = new CloudflareSnippetCreationResultDTO(false, "Cloudflare Snippet is not existed. Failed to create Snippet in Cloudflare with the message: " + exception.getMessage());
                return createdSnippet.element;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final String generateRandomString(int length) {
        Collection collection;
        Iterable $this$mapTo$iv$iv;
        List charPool = CollectionsKt.plus((Collection)CollectionsKt.plus((Iterable)((Iterable)new CharRange('a', 'z')), (Iterable)((Iterable)new CharRange('A', 'Z'))), (Iterable)((Iterable)new CharRange('0', '9')));
        Iterable $this$map$iv = (Iterable)new IntRange(1, length);
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        Iterator iterator = $this$mapTo$iv$iv.iterator();
        while (iterator.hasNext()) {
            int item$iv$iv;
            int n = item$iv$iv = ((IntIterator)iterator).nextInt();
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(Random.Default.nextInt(0, charPool.size()));
        }
        $this$map$iv = (List)destination$iv$iv;
        $i$f$map = false;
        $this$mapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void p0;
            int it = ((Number)item$iv$iv).intValue();
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(Character.valueOf(((Character)charPool.get((int)p0)).charValue()));
        }
        return CollectionsKt.joinToString$default((Iterable)((List)destination$iv$iv), (CharSequence)"", null, null, (int)0, null, null, (int)62, null);
    }

    static /* synthetic */ String generateRandomString$default(CloudflareSnippetCreator cloudflareSnippetCreator, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = 6;
        }
        return cloudflareSnippetCreator.generateRandomString(n);
    }

    private final Object createSnippetFileLocally(String hostname, String shortInstance, Continuation<? super File> $completion) {
        Object object;
        File file = File.createTempFile("tmp_snippet_payload_file_" + shortInstance, ".js");
        String snippetFileContent = StringsKt.trimIndent((String)("\n        export default { \n         async fetch(request) {\n           const url1 = new URL(request.url); \n           url1.hostname = '" + hostname + "'; \n           return await fetch(\n             new Request(url1.toString(),new Request(request))\n           )\n         }\n        }"));
        FileWriter writer = new FileWriter(file);
        Object object2 = this;
        try {
            CloudflareSnippetCreator $this$createSnippetFileLocally_u24lambda_u245 = object2;
            boolean bl = false;
            writer.write(snippetFileContent);
            writer.close();
            object = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable bl) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = object;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable != null) {
            Object exception = object = throwable;
            boolean bl = false;
            Util.closeQuietly((Closeable)writer);
            throw exception;
        }
        Intrinsics.checkNotNull((Object)file);
        return file;
    }

    public static final /* synthetic */ Object access$createSnippetFileLocally(CloudflareSnippetCreator $this, String hostname, String shortInstance, Continuation $completion) {
        return $this.createSnippetFileLocally(hostname, shortInstance, (Continuation<? super File>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareSnippetCreator$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

