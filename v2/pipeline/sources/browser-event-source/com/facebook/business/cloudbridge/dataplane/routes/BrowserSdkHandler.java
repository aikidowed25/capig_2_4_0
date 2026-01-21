/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader
 *  com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader$DefaultImpls
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig
 *  com.github.benmanes.caffeine.cache.AsyncLoadingCache
 *  com.github.benmanes.caffeine.cache.Caffeine
 *  io.micrometer.core.instrument.Counter
 *  io.netty.handler.codec.http.HttpHeaderNames
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.Handler
 *  io.vertx.core.Vertx
 *  io.vertx.core.http.HttpHeaders
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.ext.web.RoutingContext
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.functions.Function6
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlin.time.Duration
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.future.FutureKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  okhttp3.HttpUrl
 *  okhttp3.HttpUrl$Builder
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.commons.cache.BuildSuspendKt;
import com.facebook.business.cloudbridge.commons.cache.SuspendCacheLoader;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.BrowserSdkConfig;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkCacheWrapper;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkHandler;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkUtil;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AutomaticUpdatesConfig;
import com.github.benmanes.caffeine.cache.AsyncLoadingCache;
import com.github.benmanes.caffeine.cache.Caffeine;
import io.micrometer.core.instrument.Counter;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.Handler;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpHeaders;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.ext.web.RoutingContext;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.lang.invoke.LambdaMetafactory;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.future.FutureKt;
import mu.KLogger;
import mu.KotlinLogging;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001=B[\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u00a2\u0006\u0002\u0010\u0018J\u001a\u0010-\u001a\u0004\u0018\u00010\"2\b\u0010.\u001a\u0004\u0018\u00010\"H\u0082@\u00a2\u0006\u0002\u0010/J\u0010\u00100\u001a\u0004\u0018\u00010\"H\u0082@\u00a2\u0006\u0002\u00101J\u0014\u00102\u001a\u00020\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0002J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0002H\u0016J\u0016\u00106\u001a\u0002042\u0006\u00107\u001a\u00020\u0002H\u0082@\u00a2\u0006\u0002\u00108J\b\u00109\u001a\u00020,H\u0002J\u0016\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\"0(H\u0002J\u000e\u0010;\u001a\u00020\"H\u0082@\u00a2\u0006\u0002\u00101J\b\u0010<\u001a\u000204H\u0002R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000Ri\u0010\u001b\u001a[\b\u0001\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0013\u0012\u00110 \u00a2\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(!\u0012\u0015\u0012\u0013\u0018\u00010\"\u00a2\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(#\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\"0$\u0012\u0006\u0012\u0004\u0018\u00010%0\u001cX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010&R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\"0(X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\"X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006>"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkHandler;", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "vertx", "Lio/vertx/core/Vertx;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "browserSdkConfig", "Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig;", "flagsUtil", "Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/AHPixelFeatureFlagUtil;", "autoUpdateConfig", "Lkotlin/Function0;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AutomaticUpdatesConfig;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "browserSdkUtil", "Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkUtil;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lio/vertx/core/Vertx;Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/capig/extension/service/meters/Meters;Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/BrowserSdkConfig;Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/AHPixelFeatureFlagUtil;Lkotlin/jvm/functions/Function0;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkUtil;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "browserSdkEndpointRequest", "Lio/micrometer/core/instrument/Counter;", "downloadSdkContent", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "client", "", "isInitialDownload", "", "version", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/jvm/functions/Function4;", "legacySdkOverrideCache", "Lcom/github/benmanes/caffeine/cache/AsyncLoadingCache;", "localJsVersion", "localSdkFile", "sdkOverrideCache", "Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkCacheWrapper;", "getSdkContent", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSdkContentWithoutConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTargetUrl", "handle", "", "event", "handleSuspend", "context", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initializeCache", "initializeLegacyCache", "initializeLocalSdkFile", "setupPeriodicCacheRequest", "Companion", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserSdkHandler
implements Handler<RoutingContext> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final BrowserSdkConfig browserSdkConfig;
    @NotNull
    private final AHPixelFeatureFlagUtil flagsUtil;
    @NotNull
    private final Function0<AutomaticUpdatesConfig> autoUpdateConfig;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final BrowserSdkUtil browserSdkUtil;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final BrowserSdkCacheWrapper sdkOverrideCache;
    @NotNull
    private final AsyncLoadingCache<String, String> legacySdkOverrideCache;
    @NotNull
    private final Counter browserSdkEndpointRequest;
    @Nullable
    private String localSdkFile;
    @NotNull
    private String localJsVersion;
    @NotNull
    private final Function4<WebClient, Boolean, String, Continuation<? super String>, Object> downloadSdkContent;
    private static final long MAX_AGE_VALUE = Duration.getInWholeSeconds-impl((long)DurationKt.toDuration((int)30, (DurationUnit)DurationUnit.MINUTES));
    public static final int HTTP_RESPONSE_CODE_OK = 200;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final Function6<ConfigDao, BrowserSdkHandler, WebClient, String, Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object>, Continuation<? super String>, Object> reloadSdkContent = (Function6)new Function6<ConfigDao, BrowserSdkHandler, WebClient, String, Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object>, Continuation<? super String>, Object>(null){
        int label;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        /* synthetic */ Object L$3;
        /* synthetic */ Object L$4;

        /*
         * Exception decompiling
         */
        public final Object invokeSuspend(Object var1_1) {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[SWITCH], 6[CASE]], but top level block is 2[TRYBLOCK]
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
             *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
             *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
             *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
             *     at org.benf.cfr.reader.entities.ClassFileField.dump(ClassFileField.java:76)
             *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:66)
             *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        }

        public final Object invoke(ConfigDao p1, BrowserSdkHandler p2, WebClient p3, String p4, Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object> p5, Continuation<? super String> p6) {
            var var7_7 = new /* invalid duplicate definition of identical inner class */;
            var7_7.L$0 = p1;
            var7_7.L$1 = p2;
            var7_7.L$2 = p3;
            var7_7.L$3 = p4;
            var7_7.L$4 = p5;
            return var7_7.invokeSuspend(Unit.INSTANCE);
        }
    };

    public BrowserSdkHandler(@NotNull Vertx vertx, @NotNull WebClient webClient, @NotNull Meters meters, @NotNull BrowserSdkConfig browserSdkConfig, @NotNull AHPixelFeatureFlagUtil flagsUtil, @NotNull Function0<AutomaticUpdatesConfig> autoUpdateConfig2, @NotNull ClusterMetadata clusterMetadata, @NotNull BrowserSdkUtil browserSdkUtil, @NotNull ConfigDao configDao, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)browserSdkConfig, (String)"browserSdkConfig");
        Intrinsics.checkNotNullParameter((Object)flagsUtil, (String)"flagsUtil");
        Intrinsics.checkNotNullParameter(autoUpdateConfig2, (String)"autoUpdateConfig");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)browserSdkUtil, (String)"browserSdkUtil");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.vertx = vertx;
        this.webClient = webClient;
        this.browserSdkConfig = browserSdkConfig;
        this.flagsUtil = flagsUtil;
        this.autoUpdateConfig = autoUpdateConfig2;
        this.clusterMetadata = clusterMetadata;
        this.browserSdkUtil = browserSdkUtil;
        this.configDao = configDao;
        this.ahpConfigFeatures = ahpConfigFeatures;
        String[] stringArray = new String[]{"target", "browser_sdk_endpoint"};
        this.browserSdkEndpointRequest = meters.counter("ingress_hit", stringArray);
        this.localJsVersion = "";
        this.downloadSdkContent = (Function4)new Function4<WebClient, Boolean, String, Continuation<? super String>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            /* synthetic */ Object L$1;
            final /* synthetic */ BrowserSdkHandler this$0;
            {
                this.this$0 = $receiver;
                super(4, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        client = (WebClient)this.L$0;
                        isInitialDownload = this.Z$0;
                        version = (String)this.L$1;
                        var5_6 = this.this$0;
                        $i$a$-runCatching-BrowserSdkHandler$downloadSdkContent$1$1 = false;
                        v0 = var2_3.getAbs(BrowserSdkHandler.access$getTargetUrl((BrowserSdkHandler)var5_6, version)).send().map((Function<Object, String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, invokeSuspend$lambda$2$lambda$0(kotlin.jvm.functions.Function1 java.lang.Object ), (Ljava/lang/Object;)Ljava/lang/String;)((Function1)downloadSdkContent.1.1.INSTANCE));
                        Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"map(...)");
                        this.L$0 = var5_6;
                        this.Z$0 = isInitialDownload;
                        this.label = 1;
                        v1 = VertxCoroutineKt.coAwait((Future)v0, (Continuation)this);
                        ** if (v1 != var12_2) goto lbl21
lbl20:
                        // 1 sources

                        return var12_2;
lbl21:
                        // 1 sources

                        ** GOTO lbl30
                    }
                    case 1: {
                        $i$a$-runCatching-BrowserSdkHandler$downloadSdkContent$1$1 = false;
                        isInitialDownload = this.Z$0;
                        var5_6 = (BrowserSdkHandler)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl30:
                            // 2 sources

                            if ((var9_9 = (String)v1) == null) ** GOTO lbl-1000
                            it = var7_10 = var9_9;
                            $i$a$-takeIf-BrowserSdkHandler$downloadSdkContent$1$1$2 = false;
                            v2 = var8_14 = !StringsKt.isBlank((CharSequence)it) != false ? var7_10 : null;
                            if (var8_14 != null) {
                                v3 = var8_14;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v3 = isInitialDownload != false ? BrowserSdkHandler.access$getLocalSdkFile$p((BrowserSdkHandler)var5_6) : null;
                            }
                            var6_8 = Result.constructor-impl((Object)v3);
                        }
                        catch (Throwable var7_11) {
                            var6_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var7_11));
                        }
                        var5_6 = var6_8;
                        var6_8 = this.this$0;
                        if (Result.exceptionOrNull-impl((Object)var5_6) == null) {
                            v4 = var5_6;
                        } else {
                            $i$a$-getOrElse-BrowserSdkHandler$downloadSdkContent$1$2 = false;
                            v4 = isInitialDownload ? BrowserSdkHandler.access$getLocalSdkFile$p((BrowserSdkHandler)var6_8) : null;
                        }
                        return v4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(WebClient p1, boolean p2, String p3, Continuation<? super String> p4) {
                var var5_5 = new /* invalid duplicate definition of identical inner class */;
                var5_5.L$0 = p1;
                var5_5.Z$0 = p2;
                var5_5.L$1 = p3;
                return var5_5.invokeSuspend(Unit.INSTANCE);
            }

            private static final String invokeSuspend$lambda$2$lambda$0(Function1 $tmp0, Object p0) {
                return (String)$tmp0.invoke(p0);
            }
        };
        this.sdkOverrideCache = this.initializeCache();
        this.legacySdkOverrideCache = this.initializeLegacyCache();
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getIO())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            Object L$0;
            int label;
            final /* synthetic */ BrowserSdkHandler this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var2_3 = this.this$0;
                        this.L$0 = var2_3;
                        this.label = 1;
                        v0 = BrowserSdkHandler.access$initializeLocalSdkFile(this.this$0, (Continuation)this);
                        if (v0 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        var2_3 = (BrowserSdkHandler)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        BrowserSdkHandler.access$setLocalSdkFile$p(var2_3, (String)v0);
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
    }

    private final Object initializeLocalSdkFile(Continuation<? super String> $completion) {
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(this, null){
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ BrowserSdkHandler this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        Object object2;
                        Object object3;
                        ResultKt.throwOnFailure((Object)object);
                        CoroutineScope $this$withContext = (CoroutineScope)this.L$0;
                        String path = "/" + BrowserSdkHandler.access$getBrowserSdkConfig$p(this.this$0).getSdkRoot() + "/" + BrowserSdkHandler.access$getBrowserSdkConfig$p(this.this$0).getSdkName();
                        try {
                            String string;
                            URL resourceUrl;
                            boolean bl = false;
                            URL uRL = resourceUrl = $this$withContext.getClass().getResource(path);
                            if (uRL != null) {
                                Intrinsics.checkNotNull((Object)uRL);
                                URL uRL2 = resourceUrl;
                                Charset charset = Charsets.UTF_8;
                                byte[] byArray = TextStreamsKt.readBytes((URL)uRL2);
                                string = new String(byArray, charset);
                            } else {
                                string = null;
                            }
                            Intrinsics.checkNotNull(string);
                            String text = string;
                            BrowserSdkHandler.Companion.getLogger().info("Loading local Sdk file for " + path + " from " + resourceUrl);
                            object3 = Result.constructor-impl((Object)text);
                        }
                        catch (Throwable throwable) {
                            object3 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                        }
                        if (Result.exceptionOrNull-impl((Object)object3) == null) {
                            object2 = object3;
                        } else {
                            boolean bl = false;
                            BrowserSdkHandler.Companion.getLogger().warn((Function0)new Function0<Object>(path){
                                final /* synthetic */ String $path;
                                {
                                    this.$path = $path;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Loading local Sdk file [" + this.$path + "] is not successful. Empty string returned";
                                }
                            });
                            object2 = "";
                        }
                        return object2;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), $completion);
    }

    private final BrowserSdkCacheWrapper initializeCache() {
        Function4<WebClient, Boolean, String, Continuation<? super String>, Object> function4 = this.downloadSdkContent;
        Function6<ConfigDao, BrowserSdkHandler, WebClient, String, Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object>, Continuation<? super String>, Object> function6 = reloadSdkContent;
        WebClient webClient = this.webClient;
        BrowserSdkConfig browserSdkConfig = this.browserSdkConfig;
        ConfigDao configDao = this.configDao;
        BrowserSdkCacheWrapper cache = new BrowserSdkCacheWrapper(browserSdkConfig, function4, function6, webClient, this, configDao, null, null, 192, null);
        this.setupPeriodicCacheRequest();
        return cache;
    }

    private final AsyncLoadingCache<String, String> initializeLegacyCache() {
        Caffeine caffeine = Caffeine.newBuilder().refreshAfterWrite(java.time.Duration.ofSeconds(this.browserSdkConfig.getOverrideLegacyCacheExpiryInSec()));
        Intrinsics.checkNotNullExpressionValue((Object)caffeine, (String)"refreshAfterWrite(...)");
        return BuildSuspendKt.buildSuspend$default((Caffeine)caffeine, null, (SuspendCacheLoader)new SuspendCacheLoader(this){
            final /* synthetic */ BrowserSdkHandler this$0;
            {
                this.this$0 = $receiver;
            }

            public final Object load(String string, Continuation<? super String> $completion) {
                return BrowserSdkHandler.access$getDownloadSdkContent$p(this.this$0).invoke((Object)BrowserSdkHandler.access$getWebClient$p(this.this$0), (Object)Boxing.boxBoolean((boolean)true), null, $completion);
            }

            public Object reload(K key, V oldValue, Continuation<? super V> $completion) {
                return SuspendCacheLoader.DefaultImpls.reload((SuspendCacheLoader)this, key, oldValue, $completion);
            }
        }, (int)1, null);
    }

    private final void setupPeriodicCacheRequest() {
        if (((AutomaticUpdatesConfig)this.autoUpdateConfig.invoke()).getHubEnabled()) {
            this.vertx.setPeriodic(this.browserSdkConfig.getOverrideCacheRequestFrequencyInMiliSec(), arg_0 -> BrowserSdkHandler.setupPeriodicCacheRequest$lambda$0(this, arg_0));
        }
    }

    /*
     * Unable to fully structure code
     */
    private final Object getSdkContentWithoutConfig(Continuation<? super String> $completion) {
        if (!($completion instanceof getSdkContentWithoutConfig.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ BrowserSdkHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BrowserSdkHandler.access$getSdkContentWithoutConfig(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!((AutomaticUpdatesConfig)this.autoUpdateConfig.invoke()).getHubEnabled()) {
                    return this.localSdkFile;
                }
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl24
            }
            case 1: {
                this = (BrowserSdkHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) break;
                BrowserSdkHandler.logger.info((Function0)getSdkContentWithoutConfig.2.INSTANCE);
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.sdkOverrideCache.get(this.browserSdkConfig.getSdkName(), (Continuation<? super String>)$continuation);
                if (v1 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                return v1;
            }
        }
        BrowserSdkHandler.logger.info((Function0)getSdkContentWithoutConfig.3.INSTANCE);
        var2_5 = this.legacySdkOverrideCache.get((Object)this.browserSdkConfig.getSdkName());
        Intrinsics.checkNotNullExpressionValue((Object)var2_5, (String)"get(...)");
        $continuation.L$0 = null;
        $continuation.label = 3;
        v2 = FutureKt.await((CompletionStage)var2_5, (Continuation)$continuation);
        if (v2 == var5_4) {
            return var5_4;
        }
        ** GOTO lbl48
        {
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl48:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getSdkContent(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof getSdkContent.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ BrowserSdkHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BrowserSdkHandler.access$getSdkContent(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = id;
                $continuation.label = 1;
                v0 = this.getSdkContentWithoutConfig((Continuation<? super String>)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                id = (String)$continuation.L$1;
                this = (BrowserSdkHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                sdk = (String)v0;
                if (id == null || !(((CharSequence)id).length() > 0) || sdk == null) break;
                $continuation.L$0 = sdk;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.browserSdkUtil.getSdkConfigs(id, (Continuation<? super String>)$continuation);
                if (v1 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                sdk = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                config = (String)v1;
                $this$getSdkContent_u24lambda_u241 = var6_8 = new StringBuilder();
                $i$a$-buildString-BrowserSdkHandler$getSdkContent$content$1 = false;
                $this$getSdkContent_u24lambda_u241.append(sdk);
                $this$getSdkContent_u24lambda_u241.append(config);
                v2 = var6_8.toString();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"toString(...)");
                content = v2;
                BrowserSdkHandler.logger.debug("Append pixel config to sdk content");
                return content;
            }
        }
        return sdk;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String getTargetUrl(String version) {
        HttpUrl.Builder builder = HttpUrl.Companion.get(this.browserSdkConfig.getRemoteURL()).newBuilder();
        builder.addQueryParameter("instanceID", this.clusterMetadata.getInstanceId());
        if (version != null) {
            builder.addQueryParameter("v", StringsKt.startsWith$default((String)version, (String)"dev_next", (boolean)false, (int)2, null) ? "dev_next" : version);
        }
        String targetUrl = builder.build().toString();
        logger.info("Downloading from " + targetUrl);
        return targetUrl;
    }

    static /* synthetic */ String getTargetUrl$default(BrowserSdkHandler browserSdkHandler, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = null;
        }
        return browserSdkHandler.getTargetUrl(string);
    }

    public void handle(@NotNull RoutingContext event) {
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, event, null){
            int label;
            final /* synthetic */ BrowserSdkHandler this$0;
            final /* synthetic */ RoutingContext $event;
            {
                this.this$0 = $receiver;
                this.$event = $event;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        BrowserSdkHandler.access$getBrowserSdkEndpointRequest$p(this.this$0).increment();
                        this.label = 1;
                        Object object3 = BrowserSdkHandler.access$handleSuspend(this.this$0, this.$event, (Continuation)this);
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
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
    }

    /*
     * Unable to fully structure code
     */
    private final Object handleSuspend(RoutingContext var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleSuspend.1)) ** GOTO lbl-1000
        var7_3 = $completion;
        if ((var7_3.label & -2147483648) != 0) {
            var7_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ BrowserSdkHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return BrowserSdkHandler.access$handleSuspend(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = context;
                $continuation.label = 1;
                v0 = this.flagsUtil.isAHPixelEnabled((Continuation<? super Boolean>)$continuation);
                if (v0 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                context = (RoutingContext)$continuation.L$1;
                this = (BrowserSdkHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    context.response().setStatusCode(HttpResponseStatus.NOT_FOUND.code()).end();
                    return Unit.INSTANCE;
                }
                dataSourceId = context.pathParam("pixel_id");
                response = context.response();
                $continuation.L$0 = response;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.getSdkContent(dataSourceId, (Continuation<? super String>)$continuation);
                if (v1 == var8_5) {
                    return var8_5;
                }
                ** GOTO lbl41
            }
            case 2: {
                response = (HttpServerResponse)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                sdk = (String)v1;
                response.setStatusCode(HttpResponseStatus.OK.code());
                response.putHeader(HttpHeaders.CACHE_CONTROL, (CharSequence)("public, max-age=" + BrowserSdkHandler.MAX_AGE_VALUE));
                response.putHeader(HttpHeaders.CONTENT_TYPE, (CharSequence)"application/x-javascript;charset=utf-8");
                response.putHeader((CharSequence)HttpHeaderNames.PRAGMA, (CharSequence)"public");
                response.end(sdk);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final void setupPeriodicCacheRequest$lambda$0(BrowserSdkHandler this$0, Long it) {
        BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getDefault())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this$0, null){
            int label;
            final /* synthetic */ BrowserSdkHandler this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = BrowserSdkHandler.access$getSdkOverrideCache$p(this.this$0).get(BrowserSdkHandler.access$getBrowserSdkConfig$p(this.this$0).getSdkName(), (Continuation<? super String>)((Continuation)this));
                        if (object3 != object2) return Unit.INSTANCE;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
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
    }

    public static final /* synthetic */ Object access$initializeLocalSdkFile(BrowserSdkHandler $this, Continuation $completion) {
        return $this.initializeLocalSdkFile((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ BrowserSdkConfig access$getBrowserSdkConfig$p(BrowserSdkHandler $this) {
        return $this.browserSdkConfig;
    }

    public static final /* synthetic */ Function4 access$getDownloadSdkContent$p(BrowserSdkHandler $this) {
        return $this.downloadSdkContent;
    }

    public static final /* synthetic */ WebClient access$getWebClient$p(BrowserSdkHandler $this) {
        return $this.webClient;
    }

    public static final /* synthetic */ Object access$getSdkContentWithoutConfig(BrowserSdkHandler $this, Continuation $completion) {
        return $this.getSdkContentWithoutConfig((Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$getSdkContent(BrowserSdkHandler $this, String id, Continuation $completion) {
        return $this.getSdkContent(id, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Counter access$getBrowserSdkEndpointRequest$p(BrowserSdkHandler $this) {
        return $this.browserSdkEndpointRequest;
    }

    public static final /* synthetic */ Object access$handleSuspend(BrowserSdkHandler $this, RoutingContext context, Continuation $completion) {
        return $this.handleSuspend(context, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ BrowserSdkCacheWrapper access$getSdkOverrideCache$p(BrowserSdkHandler $this) {
        return $this.sdkOverrideCache;
    }

    public static final /* synthetic */ String access$getTargetUrl(BrowserSdkHandler $this, String version) {
        return $this.getTargetUrl(version);
    }

    public static final /* synthetic */ String access$getLocalSdkFile$p(BrowserSdkHandler $this) {
        return $this.localSdkFile;
    }

    public static final /* synthetic */ void access$setLocalSdkFile$p(BrowserSdkHandler $this, String string) {
        $this.localSdkFile = string;
    }

    public static final /* synthetic */ String access$getLocalJsVersion$p(BrowserSdkHandler $this) {
        return $this.localJsVersion;
    }

    public static final /* synthetic */ void access$setLocalJsVersion$p(BrowserSdkHandler $this, String string) {
        $this.localJsVersion = string;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u00a8\u0001\u0010\r\u001a\u0093\u0001\b\u0001\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012]\u0012[\b\u0001\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0013\u0012\u00110\u0017\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0018\u0012\u0015\u0012\u0013\u0018\u00010\u0012\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0019\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000eX\u0080\u0004\u00a2\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkHandler$Companion;", "", "()V", "HTTP_RESPONSE_CODE_OK", "", "MAX_AGE_VALUE", "", "getMAX_AGE_VALUE", "()J", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "reloadSdkContent", "Lkotlin/Function6;", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkHandler;", "Lio/vertx/ext/web/client/WebClient;", "", "Lkotlin/Function4;", "Lkotlin/ParameterName;", "name", "client", "", "isInitialDownload", "version", "Lkotlin/coroutines/Continuation;", "getReloadSdkContent$signals_cloudbridge_v2_pipeline_sources_browser_event_source_jar_java17", "()Lkotlin/jvm/functions/Function6;", "Lkotlin/jvm/functions/Function6;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public final long getMAX_AGE_VALUE() {
            return MAX_AGE_VALUE;
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        @NotNull
        public final Function6<ConfigDao, BrowserSdkHandler, WebClient, String, Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ? extends Object>, Continuation<? super String>, Object> getReloadSdkContent$signals_cloudbridge_v2_pipeline_sources_browser_event_source_jar_java17() {
            return reloadSdkContent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

