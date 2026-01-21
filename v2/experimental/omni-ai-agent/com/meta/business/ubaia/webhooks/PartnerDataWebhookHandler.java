/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.kotlin.core.json.Json
 *  io.vertx.kotlin.core.json.JsonKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.ubaia.webhooks;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.meta.business.ubaia.partners.GenericPartnerClient;
import com.meta.business.ubaia.webhooks.PartnerDataWebhookHandler;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.kotlin.core.json.Json;
import io.vertx.kotlin.core.json.JsonKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0094@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/meta/business/ubaia/webhooks/PartnerDataWebhookHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "partnerClient", "Lcom/meta/business/ubaia/partners/GenericPartnerClient;", "(Lcom/meta/business/ubaia/partners/GenericPartnerClient;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleSingleRequest", "Lio/vertx/core/json/JsonObject;", "req", "(Lio/vertx/core/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPartnerDataWebhookHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerDataWebhookHandler.kt\ncom/meta/business/ubaia/webhooks/PartnerDataWebhookHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,62:1\n1#2:63\n1557#3:64\n1628#3,3:65\n1557#3:69\n1628#3,3:70\n62#4:68\n62#4:73\n62#4:74\n62#4:75\n*S KotlinDebug\n*F\n+ 1 PartnerDataWebhookHandler.kt\ncom/meta/business/ubaia/webhooks/PartnerDataWebhookHandler\n*L\n25#1:64\n25#1:65,3\n36#1:69\n36#1:70,3\n29#1:68\n40#1:73\n44#1:74\n52#1:75\n*E\n"})
public final class PartnerDataWebhookHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final GenericPartnerClient partnerClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PartnerDataWebhookHandler(@NotNull GenericPartnerClient partnerClient) {
        Intrinsics.checkNotNullParameter((Object)partnerClient, (String)"partnerClient");
        this.partnerClient = partnerClient;
    }

    /*
     * Exception decompiling
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 10[WHILELOOP]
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
    private final Object handleSingleRequest(JsonObject var1_1, Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof handleSingleRequest.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerDataWebhookHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerDataWebhookHandler.access$handleSingleRequest(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = req;
                $continuation.label = 1;
                v0 = this.partnerClient.fetchData(req, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                req = (JsonObject)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                response = (HttpResponse)v0;
                $i$f$json = false;
                $this$handleSingleRequest_u24lambda_u249 = Json.INSTANCE;
                $i$a$-json-PartnerDataWebhookHandler$handleSingleRequest$2 = false;
                var7_10 = new Pair[4];
                var7_10[0] = TuplesKt.to((Object)"request_id", (Object)req.getString("request_id"));
                var7_10[1] = TuplesKt.to((Object)"http_status_code", (Object)Boxing.boxInt((int)response.statusCode()));
                var7_10[2] = TuplesKt.to((Object)"body", (Object)response.bodyAsString());
                v1 = var8_11 = response.headers().get("Content-Type");
                if (v1 == null) {
                    v2 = "application/json";
                } else {
                    Intrinsics.checkNotNull((Object)v1);
                    v2 = var8_11;
                }
                var7_10[3] = TuplesKt.to((Object)"content_type", (Object)v2);
                return JsonKt.obj((Json)$this$handleSingleRequest_u24lambda_u249, (Pair[])var7_10);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$handleSingleRequest(PartnerDataWebhookHandler $this, JsonObject req, Continuation $completion) {
        return $this.handleSingleRequest(req, (Continuation<? super JsonObject>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/meta/business/ubaia/webhooks/PartnerDataWebhookHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.experimental.omni-ai-agent.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

