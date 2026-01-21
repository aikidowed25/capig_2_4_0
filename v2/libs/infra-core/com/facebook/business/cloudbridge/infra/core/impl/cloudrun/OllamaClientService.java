/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.google.auth.oauth2.IdTokenCredentials
 *  com.google.auth.oauth2.IdTokenCredentials$Builder
 *  com.google.auth.oauth2.IdTokenProvider
 *  com.google.auth.oauth2.ServiceAccountCredentials
 *  io.vertx.core.json.DecodeException
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$IntRef
 *  kotlin.text.Charsets
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.cloudrun;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.impl.cloudrun.OllamaClientService;
import com.facebook.business.cloudbridge.infra.core.impl.cloudrun.OllamaClientWrapper;
import com.facebook.business.cloudbridge.infra.core.impl.cloudrun.OllamaParser;
import com.facebook.business.cloudbridge.infra.core.impl.cloudrun.PromptHandler;
import com.google.auth.oauth2.IdTokenCredentials;
import com.google.auth.oauth2.IdTokenProvider;
import com.google.auth.oauth2.ServiceAccountCredentials;
import io.vertx.core.json.DecodeException;
import io.vertx.core.json.JsonObject;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\bJ \u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001fJ&\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u0003H\u0086@\u00a2\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u0003H\u0086@\u00a2\u0006\u0002\u0010(J*\u0010)\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001d0\u001c2\u0006\u0010*\u001a\u00020\u0003H\u0086@\u00a2\u0006\u0002\u0010+J\u001a\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001d2\u0006\u0010-\u001a\u00020!R\u000e\u0010\t\u001a\u00020\nX\u0082D\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\f\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/cloudrun/OllamaClientService;", "", "bucketName", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "credentials", "url", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Ljava/lang/String;Ljava/lang/String;)V", "MAX_RETRY_ATTEMPTS", "", "getBucketName", "()Ljava/lang/String;", "getCredentials", "logger", "Lmu/KLogger;", "parser", "Lcom/facebook/business/cloudbridge/infra/core/impl/cloudrun/OllamaParser;", "promptHandler", "Lcom/facebook/business/cloudbridge/infra/core/impl/cloudrun/PromptHandler;", "responseMatch", "Lkotlin/text/Regex;", "getScopes", "()Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tokenCredential", "Lcom/google/auth/oauth2/IdTokenCredentials;", "getUrl", "getFieldsFromPayload", "", "Lkotlin/Pair;", "payload", "Lio/vertx/core/json/JsonObject;", "makePostRequest", "Ljava/io/InputStream;", "model", "prompt", "system", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapField", "externalField", "(Lio/vertx/core/json/JsonObject;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapPayload", "payloadString", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parse", "content", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class OllamaClientService {
    @NotNull
    private final String bucketName;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final String credentials;
    @NotNull
    private final String url;
    @NotNull
    private final KLogger logger;
    @NotNull
    private final IdTokenCredentials tokenCredential;
    @NotNull
    private final OllamaParser parser;
    @NotNull
    private final PromptHandler promptHandler;
    @NotNull
    private final Regex responseMatch;
    private final int MAX_RETRY_ATTEMPTS;

    public OllamaClientService(@NotNull String bucketName, @NotNull CloudBridgeScopes scopes, @NotNull String credentials, @NotNull String url) {
        Intrinsics.checkNotNullParameter((Object)bucketName, (String)"bucketName");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)credentials, (String)"credentials");
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        this.bucketName = bucketName;
        this.scopes = scopes;
        this.credentials = credentials;
        this.url = url;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.parser = new OllamaParser();
        this.promptHandler = new PromptHandler(null, null, null, 7, null);
        this.responseMatch = new Regex("(?<=" + this.promptHandler.getDelimiter().getFirst() + "\\s\")([^}]*)(?=\"\\s" + this.promptHandler.getDelimiter().getSecond() + ")");
        this.MAX_RETRY_ATTEMPTS = 10;
        try {
            JsonObject credentialsJson = new JsonObject(this.credentials);
            String string = credentialsJson.encode();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encode(...)");
            String string2 = string;
            byte[] byArray = string2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            ServiceAccountCredentials serviceCredential2 = ServiceAccountCredentials.fromStream((InputStream)new ByteArrayInputStream(byArray));
            IdTokenCredentials.Builder builder = IdTokenCredentials.newBuilder();
            Intrinsics.checkNotNull((Object)serviceCredential2, (String)"null cannot be cast to non-null type com.google.auth.oauth2.IdTokenProvider");
            string2 = builder.setIdTokenProvider((IdTokenProvider)serviceCredential2).setTargetAudience(this.url).build();
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"build(...)");
            this.tokenCredential = string2;
        }
        catch (Exception e) {
            if (e instanceof DecodeException) {
                this.logger.error((Function0)1.INSTANCE);
            } else {
                this.logger.error((Function0)2.INSTANCE);
            }
            throw e;
        }
    }

    @NotNull
    public final String getBucketName() {
        return this.bucketName;
    }

    @NotNull
    public final CloudBridgeScopes getScopes() {
        return this.scopes;
    }

    @NotNull
    public final String getCredentials() {
        return this.credentials;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final Object makePostRequest(@NotNull String model, @NotNull String prompt, @NotNull String system, @NotNull Continuation<? super InputStream> $completion) {
        OllamaClientWrapper clientWrapper = new OllamaClientWrapper(this.tokenCredential, this.url);
        JsonObject payload = new JsonObject().put("model", (Object)model).put("system", (Object)system).put("prompt", (Object)prompt).put("stream", (Object)Boxing.boxBoolean((boolean)false));
        Intrinsics.checkNotNull((Object)payload);
        return clientWrapper.makePostRequest(payload, $completion);
    }

    @NotNull
    public final Pair<String, String> parse(@NotNull InputStream content) {
        Intrinsics.checkNotNullParameter((Object)content, (String)"content");
        String responseStr = this.parser.parse(content);
        MatchResult match = Regex.find$default((Regex)this.responseMatch, (CharSequence)responseStr, (int)0, (int)2, null);
        if (match != null) {
            return new Pair((Object)match.getValue(), (Object)responseStr);
        }
        throw new ParseException("Delimiter not found in Ollama response " + responseStr + ".", 0);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object mapField(@NotNull JsonObject var1_1, @NotNull String var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof mapField.1)) ** GOTO lbl-1000
        var12_4 = $completion;
        if ((var12_4.label & -2147483648) != 0) {
            var12_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ OllamaClientService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.mapField(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = PromptHandler.generatePrompt$default(this.promptHandler, (String)externalField, (JsonObject)payload, null, 4, null);
                systemInfo = (String)var4_7.component1();
                prompt = (String)var4_7.component2();
                this.logger.info((Function0)new Function0<Object>((String)externalField, prompt){
                    final /* synthetic */ String $externalField;
                    final /* synthetic */ String $prompt;
                    {
                        this.$externalField = $externalField;
                        this.$prompt = $prompt;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Retrieved prompt for external field " + this.$externalField + ": " + this.$prompt;
                    }
                });
                attempts = new Ref.IntRef();
                attempts.element = 1;
lbl18:
                // 2 sources

                while (attempts.element < this.MAX_RETRY_ATTEMPTS) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = systemInfo;
                    $continuation.L$2 = prompt;
                    $continuation.L$3 = attempts;
                    $continuation.label = 1;
                    v0 = this.makePostRequest("llama3.2:3b", prompt, systemInfo, (Continuation<? super InputStream>)$continuation);
                    ** if (v0 != var13_6) goto lbl29
lbl28:
                    // 1 sources

                    return var13_6;
lbl29:
                    // 1 sources

                    ** GOTO lbl40
                }
                break;
            }
            case 1: {
                attempts = (Ref.IntRef)$continuation.L$3;
                prompt = (String)$continuation.L$2;
                systemInfo = (String)$continuation.L$1;
                this = (OllamaClientService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl40:
                    // 2 sources

                    content = (InputStream)v0;
                    this.logger.info((Function0)mapField.3.INSTANCE);
                    answerAndFullResponse = this.parse(content);
                    this.logger.info((Function0)new Function0<Object>(answerAndFullResponse){
                        final /* synthetic */ Pair<String, String> $answerAndFullResponse;
                        {
                            this.$answerAndFullResponse = $answerAndFullResponse;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Succesfully parsed response " + this.$answerAndFullResponse;
                        }
                    });
                    answer = (String)answerAndFullResponse.getFirst();
                    return answer;
                }
                catch (ParseException var8_11) {
                    this.logger.warn((Function0)new Function0<Object>(attempts, this){
                        final /* synthetic */ Ref.IntRef $attempts;
                        final /* synthetic */ OllamaClientService this$0;
                        {
                            this.$attempts = $attempts;
                            this.this$0 = $receiver;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to parse response. Attempt " + this.$attempts.element + "/" + OllamaClientService.access$getMAX_RETRY_ATTEMPTS$p(this.this$0) + ". Retrying...";
                        }
                    });
                    var9_13 = attempts.element;
                    attempts.element = var9_13 + 1;
                    ** GOTO lbl18
                }
            }
        }
        this.logger.error((Function0)new Function0<Object>(this){
            final /* synthetic */ OllamaClientService this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final Object invoke() {
                return "Failed to parse response after " + OllamaClientService.access$getMAX_RETRY_ATTEMPTS$p(this.this$0) + " attempts.";
            }
        });
        throw new Exception("Failed to parse response after " + this.MAX_RETRY_ATTEMPTS + " attempts.");
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final List<Pair<String, Integer>> getFieldsFromPayload(@NotNull JsonObject payload) {
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        ArrayList<Pair<String, Integer>> fields = new ArrayList<Pair<String, Integer>>();
        OllamaClientService.getFieldsFromPayload$dfs(fields, payload, 0);
        return CollectionsKt.toList((Iterable)fields);
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object mapPayload(@NotNull String var1_1, @NotNull Continuation<? super List<Pair<String, String>>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 7[WHILELOOP]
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

    private static final void getFieldsFromPayload$dfs(ArrayList<Pair<String, Integer>> fields, JsonObject jsonObj, int depth) {
        for (String fieldKey : jsonObj.fieldNames()) {
            fields.add((Pair<String, Integer>)new Pair((Object)fieldKey, (Object)depth));
            Object fieldValue = jsonObj.getValue(fieldKey);
            if (!(fieldValue instanceof JsonObject)) continue;
            OllamaClientService.getFieldsFromPayload$dfs(fields, (JsonObject)fieldValue, depth + 1);
        }
    }

    public static final /* synthetic */ int access$getMAX_RETRY_ATTEMPTS$p(OllamaClientService $this) {
        return $this.MAX_RETRY_ATTEMPTS;
    }
}

