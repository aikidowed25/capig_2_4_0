/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$CustomData
 *  com.facebook.business.pipeline.api.PipelineSinkProcessor
 *  com.facebook.business.pipeline.api.PipelineSinkProcessor$DefaultImpls
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.jackson.DatabindCodec
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  mu.KLogger
 *  mu.KotlinLogging
 *  okhttp3.HttpUrl
 *  org.apache.commons.codec.binary.Hex
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedDataFilteringProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.pipeline.api.PipelineSinkProcessor;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.jackson.DatabindCodec;
import java.security.MessageDigest;
import java.util.ArrayList;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import mu.KLogger;
import mu.KotlinLogging;
import okhttp3.HttpUrl;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0002J&\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010\u001cJ&\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020 2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/AhUnwantedDataFilteringProcessor;", "Lcom/facebook/business/pipeline/api/PipelineSinkProcessor;", "ahIntegrityProcessorUtil", "Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil;", "(Lcom/facebook/business/cloudbridge/dataplane/processors/AhintegrityProcessorUtil;)V", "logger", "Lmu/KLogger;", "getBlockListedParams", "", "eventName", "result", "getBlockListedValue", "", "unwantedData", "keyName", "getSensitiveParams", "getSensitiveValue", "getUnwantedDataForSdk", "Lio/vertx/core/json/JsonArray;", "destinationId", "tenantId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnwantedDataFromPixelConfig", "metaPixelId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "process", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "event", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeUnwantedParamForPixel", "", "removeUnwantedParamForSDK", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAhUnwantedDataFilteringProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AhUnwantedDataFilteringProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/AhUnwantedDataFilteringProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1863#2,2:244\n1863#2:246\n1557#2:247\n1628#2,3:248\n1864#2:251\n*S KotlinDebug\n*F\n+ 1 AhUnwantedDataFilteringProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/AhUnwantedDataFilteringProcessor\n*L\n156#1:244,2\n163#1:246\n164#1:247\n164#1:248,3\n163#1:251\n*E\n"})
public final class AhUnwantedDataFilteringProcessor
implements PipelineSinkProcessor {
    @NotNull
    private final AhintegrityProcessorUtil ahIntegrityProcessorUtil;
    @NotNull
    private final KLogger logger;

    @Inject
    public AhUnwantedDataFilteringProcessor(@NotNull AhintegrityProcessorUtil ahIntegrityProcessorUtil) {
        Intrinsics.checkNotNullParameter((Object)ahIntegrityProcessorUtil, (String)"ahIntegrityProcessorUtil");
        this.ahIntegrityProcessorUtil = ahIntegrityProcessorUtil;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public Object process(@NotNull ProcessableEvent var1_1, @NotNull Continuation<? super List<ProcessableEvent>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[CASE], 3[SWITCH]], but top level block is 1[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getUnwantedDataFromPixelConfig(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof getUnwantedDataFromPixelConfig.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AhUnwantedDataFilteringProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhUnwantedDataFilteringProcessor.access$getUnwantedDataFromPixelConfig(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = metaPixelId;
                $continuation.label = 1;
                v0 = AhintegrityProcessorUtil.getCachedPixelIntegrityResponse$default(this.ahIntegrityProcessorUtil, metaPixelId, null, (Continuation)$continuation, 2, null);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                metaPixelId = (String)$continuation.L$1;
                this = (AhUnwantedDataFilteringProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((var4_7 = (CharSequence)(metaPixelConfigResponse = (String)v0)) == null || var4_7.length() == 0) && (isOptin = this.ahIntegrityProcessorUtil.isOptinPixelIntegrityFeature(metaPixelConfigResponse, optInResponse = "instance.optIn(\"" + metaPixelId + "\", \"UnwantedData\", true)"))) {
                    expectedRules = "config.set(\"" + metaPixelId + "\", \"unwantedData\", ";
                    return this.ahIntegrityProcessorUtil.getJsonString(metaPixelConfigResponse, expectedRules);
                }
                return "";
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String getSensitiveParams(String eventName, String result) {
        if (((CharSequence)result).length() == 0) {
            return null;
        }
        JsonObject jsonObject = new JsonObject(result);
        JsonObject sensitiveKeys = jsonObject.getJsonObject("sensitive_keys");
        if (sensitiveKeys.containsKey(eventName)) {
            return sensitiveKeys.getJsonObject(eventName).toString();
        }
        return null;
    }

    private final String getBlockListedParams(String eventName, String result) {
        if (((CharSequence)result).length() == 0) {
            return null;
        }
        JsonObject jsonObject = new JsonObject(result);
        JsonObject blocklistedKeys = jsonObject.getJsonObject("blacklisted_keys");
        if (blocklistedKeys.containsKey(eventName)) {
            return blocklistedKeys.getJsonObject(eventName).toString();
        }
        return null;
    }

    private final List<String> getBlockListedValue(String eventName, String unwantedData, String keyName) {
        JsonArray dataToRemoveList;
        List blocklistedList = new ArrayList();
        String blocklistedParams = this.getBlockListedParams(eventName, unwantedData);
        CharSequence charSequence = blocklistedParams;
        if (!(charSequence == null || charSequence.length() == 0) && (dataToRemoveList = new JsonObject(blocklistedParams).getJsonArray(keyName)) != null) {
            int n = dataToRemoveList.size();
            for (int i = 0; i < n; ++i) {
                String string = dataToRemoveList.getString(i);
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getString(...)");
                blocklistedList.add(string);
            }
        }
        return blocklistedList;
    }

    private final List<String> getSensitiveValue(String eventName, String unwantedData, String keyName) {
        JsonArray dataToRemoveList;
        List sensitiveList = new ArrayList();
        String sensitiveParams = this.getSensitiveParams(eventName, unwantedData);
        CharSequence charSequence = sensitiveParams;
        if (!(charSequence == null || charSequence.length() == 0) && (dataToRemoveList = new JsonObject(sensitiveParams).getJsonArray(keyName)) != null) {
            int n = dataToRemoveList.size();
            for (int i = 0; i < n; ++i) {
                String string = dataToRemoveList.getString(i);
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getString(...)");
                sensitiveList.add(string);
            }
        }
        return sensitiveList;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object removeUnwantedParamForPixel(ProcessableEvent var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeUnwantedParamForPixel.1)) ** GOTO lbl-1000
        var33_3 = $completion;
        if ((var33_3.label & -2147483648) != 0) {
            var33_3.label -= -2147483648;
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
                final /* synthetic */ AhUnwantedDataFilteringProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhUnwantedDataFilteringProcessor.access$removeUnwantedParamForPixel(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var34_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                customData = event.getServerSideEvent().getCustomData();
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.L$2 = customData;
                $continuation.label = 1;
                v0 = this.ahIntegrityProcessorUtil.getPixelId(event, (Continuation<? super String>)$continuation);
                if (v0 == var34_5) {
                    return var34_5;
                }
                ** GOTO lbl27
            }
            case 1: {
                customData = (ServerSideEvent.CustomData)$continuation.L$2;
                event = (ProcessableEvent)$continuation.L$1;
                this = (AhUnwantedDataFilteringProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                metaPixelId = (String)v0;
                url = event.getServerSideEvent().getEventSourceUrl();
                v1 = event.getServerSideEvent().getEventName();
                Intrinsics.checkNotNull((Object)v1);
                eventName = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = event;
                $continuation.L$2 = customData;
                $continuation.L$3 = url;
                $continuation.L$4 = eventName;
                $continuation.label = 2;
                v2 = this.getUnwantedDataFromPixelConfig(metaPixelId, (Continuation<? super String>)$continuation);
                if (v2 == var34_5) {
                    return var34_5;
                }
                ** GOTO lbl50
            }
            case 2: {
                eventName = (String)$continuation.L$4;
                url = (String)$continuation.L$3;
                customData = (ServerSideEvent.CustomData)$continuation.L$2;
                event = (ProcessableEvent)$continuation.L$1;
                this = (AhUnwantedDataFilteringProcessor)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl50:
                // 2 sources

                unwantedData = (String)v2;
                blocklistedCustomData = this.getBlockListedValue(eventName, unwantedData, "cd");
                blocklistedUrl = this.getBlockListedValue(eventName, unwantedData, "url");
                sensitiveCustomData = this.getSensitiveValue(eventName, unwantedData, "cd");
                sensitiveUrl = this.getSensitiveValue(eventName, unwantedData, "url");
                sha256Digest = MessageDigest.getInstance("SHA-256");
                if (customData != null) {
                    mapper = DatabindCodec.mapper();
                    deserializedData = JsonObject.mapFrom((Object)customData);
                    $this$forEach$iv = blocklistedCustomData;
                    $i$f$forEach = false;
                    for (T element$iv : $this$forEach$iv) {
                        it = (String)element$iv /* !! */ ;
                        $i$a$-forEach-AhUnwantedDataFilteringProcessor$removeUnwantedParamForPixel$2 = false;
                        if (!deserializedData.containsKey(it)) continue;
                        deserializedData.remove(it);
                    }
                    $this$forEach$iv = sensitiveCustomData;
                    $i$f$forEach = false;
                    for (T element$iv : $this$forEach$iv) {
                        it = (String)element$iv /* !! */ ;
                        $i$a$-forEach-AhUnwantedDataFilteringProcessor$removeUnwantedParamForPixel$3 = false;
                        Intrinsics.checkNotNull((Object)deserializedData);
                        $this$map$iv = (Iterable)deserializedData;
                        $i$f$map = false;
                        var23_30 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (T item$iv$iv : $this$mapTo$iv$iv) {
                            var28_35 = (Map.Entry)item$iv$iv;
                            var29_36 = destination$iv$iv;
                            $i$a$-map-AhUnwantedDataFilteringProcessor$removeUnwantedParamForPixel$3$deserializedDataKeys$1 = false;
                            var29_36.add((String)it.getKey());
                        }
                        deserializedDataKeys = (List)destination$iv$iv;
                        for (String key : deserializedDataKeys) {
                            Intrinsics.checkNotNull((Object)key);
                            v3 = key.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getBytes(...)");
                            sha256CustomData = Hex.encodeHexString((byte[])sha256Digest.digest(v3));
                            if (!Intrinsics.areEqual((Object)sha256CustomData, (Object)it)) continue;
                            deserializedData.remove(key);
                        }
                    }
                    event.getServerSideEvent().setCustomData((ServerSideEvent.CustomData)mapper.readValue(deserializedData.encode(), ServerSideEvent.CustomData.class));
                }
                if (url != null) {
                    v4 = urlParts = HttpUrl.Companion.parse(url);
                    builder = v4 != null ? v4.newBuilder() : null;
                    urlParamsToRemove = false;
                    v5 = urlParts;
                    if (v5 == null || (v5 = v5.queryParameterNames()) == null) {
                        return Unit.INSTANCE;
                    }
                    queryString = v5;
                    var17_22 = queryString.iterator();
                    while (var17_22.hasNext()) {
                        var20_26 = key = (String)var17_22.next();
                        v6 = var20_26.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getBytes(...)");
                        sha256Key = Hex.encodeHexString((byte[])sha256Digest.digest(v6));
                        if (!blocklistedUrl.contains(key) && !sensitiveUrl.contains(sha256Key)) continue;
                        urlParamsToRemove = true;
                        v7 = builder;
                        if (v7 != null) {
                            v7.removeAllQueryParameters(key);
                        }
                        v8 = builder;
                        if (v8 == null) continue;
                        v8.addQueryParameter(key, "_removed_");
                    }
                    if (urlParamsToRemove) {
                        event.getServerSideEvent().setEventSourceUrl(String.valueOf(builder));
                    }
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getUnwantedDataForSdk(String var1_1, String var2_2, Continuation<? super JsonArray> $completion) {
        if (!($completion instanceof getUnwantedDataForSdk.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ AhUnwantedDataFilteringProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhUnwantedDataFilteringProcessor.access$getUnwantedDataForSdk(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.ahIntegrityProcessorUtil.getCachedIntegrityAppResponse((String)destinationId, (String)tenantId, (Continuation<? super JsonArray>)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                if (!(appConfigResponse = (JsonArray)v0).isEmpty() && appConfigResponse.getJsonObject(0).containsKey("app_sensitive_params")) {
                    sensitiveParams = appConfigResponse.getJsonObject(0);
                    v1 = sensitiveParams.getJsonArray("app_sensitive_params");
                    if (v1 == null) {
                        v1 = new JsonArray();
                    }
                    return v1;
                }
                return new JsonArray();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object removeUnwantedParamForSDK(ServerSideEvent var1_1, String var2_2, String var3_3, Continuation<? super Unit> $completion) {
        if (!($completion instanceof removeUnwantedParamForSDK.1)) ** GOTO lbl-1000
        var18_5 = $completion;
        if ((var18_5.label & -2147483648) != 0) {
            var18_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AhUnwantedDataFilteringProcessor this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AhUnwantedDataFilteringProcessor.access$removeUnwantedParamForSDK(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var19_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                customData = event.getCustomData();
                v0 = event.getEventName();
                Intrinsics.checkNotNull((Object)v0);
                eventName = v0;
                $continuation.L$0 = event;
                $continuation.L$1 = customData;
                $continuation.L$2 = eventName;
                $continuation.label = 1;
                v1 = this.getUnwantedDataForSdk((String)destinationId, (String)tenantId, (Continuation<? super JsonArray>)$continuation);
                if (v1 == var19_7) {
                    return var19_7;
                }
                ** GOTO lbl30
            }
            case 1: {
                eventName = (String)$continuation.L$2;
                customData = (ServerSideEvent.CustomData)$continuation.L$1;
                event = (ServerSideEvent)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl30:
                // 2 sources

                unwantedDataForApp = (JsonArray)v1;
                if (customData == null || unwantedDataForApp.isEmpty()) {
                    return Unit.INSTANCE;
                }
                mapper = DatabindCodec.mapper();
                deserializedData = JsonObject.mapFrom((Object)customData);
                var11_14 = unwantedDataForApp.size();
                for (i = 0; i < var11_14; ++i) {
                    sensitiveParam = unwantedDataForApp.getJsonObject(i);
                    key = sensitiveParam.getString("key");
                    if (!Intrinsics.areEqual((Object)key, (Object)eventName)) continue;
                    value = sensitiveParam.getJsonArray("value");
                    var16_19 = value.size();
                    for (j = 0; j < var16_19; ++j) {
                        if (!deserializedData.containsKey(value.getString(j))) continue;
                        deserializedData.remove(value.getString(j));
                    }
                }
                event.setCustomData((ServerSideEvent.CustomData)mapper.readValue(deserializedData.encode(), ServerSideEvent.CustomData.class));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public String getName() {
        return PipelineSinkProcessor.DefaultImpls.getName((PipelineSinkProcessor)this);
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineSinkProcessor.DefaultImpls.stop((PipelineSinkProcessor)this, $completion);
    }

    public static final /* synthetic */ Object access$getUnwantedDataFromPixelConfig(AhUnwantedDataFilteringProcessor $this, String metaPixelId, Continuation $completion) {
        return $this.getUnwantedDataFromPixelConfig(metaPixelId, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$removeUnwantedParamForPixel(AhUnwantedDataFilteringProcessor $this, ProcessableEvent event, Continuation $completion) {
        return $this.removeUnwantedParamForPixel(event, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getUnwantedDataForSdk(AhUnwantedDataFilteringProcessor $this, String destinationId, String tenantId, Continuation $completion) {
        return $this.getUnwantedDataForSdk(destinationId, tenantId, (Continuation<? super JsonArray>)$completion);
    }

    public static final /* synthetic */ Object access$removeUnwantedParamForSDK(AhUnwantedDataFilteringProcessor $this, ServerSideEvent event, String destinationId, String tenantId, Continuation $completion) {
        return $this.removeUnwantedParamForSDK(event, destinationId, tenantId, (Continuation<? super Unit>)$completion);
    }
}

