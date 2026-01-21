/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  com.fasterxml.jackson.databind.Module
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  com.fasterxml.jackson.databind.SerializationFeature
 *  com.fasterxml.jackson.datatype.jsr310.JavaTimeModule
 *  com.fasterxml.jackson.module.kotlin.ExtensionsKt
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.http.HttpServerResponse
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.update;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.hub.web.update.AddonSolutionsManagerRoutesProvider;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.module.kotlin.ExtensionsKt;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.http.HttpServerResponse;
import io.vertx.ext.web.RoutingContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\r\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/update/AddonSolutionsManagerRoutesProvider;", "", "solutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;", "solutionsInstallation", "Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;", "(Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsManager;Lcom/facebook/business/cloudbridge/infra/solutions/AddonSolutionsInstallation;)V", "doDeleteSolution", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "getDoDeleteSolution", "()Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "doGetSolutions", "getDoGetSolutions", "doUpdateSolution", "getDoUpdateSolution", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class AddonSolutionsManagerRoutesProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AddonSolutionsManager solutionsManager;
    @NotNull
    private final AddonSolutionsInstallation solutionsInstallation;
    @NotNull
    private final AbstractCoroutineRouteHandler doGetSolutions;
    @NotNull
    private final AbstractCoroutineRouteHandler doUpdateSolution;
    @NotNull
    private final AbstractCoroutineRouteHandler doDeleteSolution;
    private static final ObjectMapper objectMapper = ExtensionsKt.registerKotlinModule((ObjectMapper)ExtensionsKt.jacksonObjectMapper()).registerModule((Module)new JavaTimeModule()).disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AddonSolutionsManagerRoutesProvider(@NotNull AddonSolutionsManager solutionsManager, @NotNull AddonSolutionsInstallation solutionsInstallation) {
        Intrinsics.checkNotNullParameter((Object)solutionsManager, (String)"solutionsManager");
        Intrinsics.checkNotNullParameter((Object)solutionsInstallation, (String)"solutionsInstallation");
        this.solutionsManager = solutionsManager;
        this.solutionsInstallation = solutionsInstallation;
        this.doGetSolutions = new AbstractCoroutineRouteHandler(this){
            final /* synthetic */ AddonSolutionsManagerRoutesProvider this$0;
            {
                this.this$0 = $receiver;
            }

            /*
             * Unable to fully structure code
             */
            protected Object handleCoro(RoutingContext var1_1, Continuation<? super Unit> $completion) {
                block11: {
                    if (!($completion instanceof doGetSolutions.handleCoro.1)) ** GOTO lbl-1000
                    var9_3 = $completion;
                    if ((var9_3.label & -2147483648) != 0) {
                        var9_3.label -= -2147483648;
                    } else lbl-1000:
                    // 2 sources

                    {
                        $continuation = new ContinuationImpl(this, $completion){
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            /* synthetic */ Object result;
                            final /* synthetic */ doGetSolutions.1 this$0;
                            int label;
                            {
                                this.this$0 = this$0;
                                super($completion);
                            }

                            public final Object invokeSuspend(Object $result) {
                                this.result = $result;
                                this.label |= Integer.MIN_VALUE;
                                return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                            }
                        };
                    }
                    $result = $continuation.result;
                    var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch ($continuation.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            solutionId = ctx.pathParam("solutionId");
                            var4_7 = solutionId;
                            if (!(var4_7 == null || StringsKt.isBlank((CharSequence)var4_7) != false)) break;
                            var6_8 = AddonSolutionsManagerRoutesProvider.access$getObjectMapper$cp();
                            var5_10 = ctx.response().setStatusCode(HttpResponseStatus.OK.code());
                            $continuation.L$0 = var5_10;
                            $continuation.L$1 = var6_8;
                            $continuation.label = 1;
                            v0 = AddonSolutionsManagerRoutesProvider.access$getSolutionsManager$p(this.this$0).getInstalledSolutions((Continuation)$continuation);
                            if (v0 == var10_5) {
                                return var10_5;
                            }
                            ** GOTO lbl29
                        }
                        case 1: {
                            var6_8 = (ObjectMapper)$continuation.L$1;
                            var5_10 = (HttpServerResponse)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl29:
                            // 2 sources

                            var7_12 = v0;
                            var5_10.end(var6_8.writeValueAsString(var7_12));
                            break block11;
                        }
                    }
                    v1 = AddonSolutionsManagerRoutesProvider.access$getSolutionsManager$p(this.this$0);
                    Intrinsics.checkNotNull((Object)solutionId);
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = solutionId;
                    $continuation.label = 2;
                    v2 = v1.isSolutionInstalled(solutionId, (Continuation)$continuation);
                    if (v2 == var10_5) {
                        return var10_5;
                    }
                    ** GOTO lbl49
                    {
                        case 2: {
                            solutionId = (String)$continuation.L$2;
                            ctx = (RoutingContext)$continuation.L$1;
                            this = $continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl49:
                            // 2 sources

                            if (!((Boolean)v2).booleanValue()) break;
                            var6_9 = AddonSolutionsManagerRoutesProvider.access$getObjectMapper$cp();
                            var5_11 = ctx.response().setStatusCode(HttpResponseStatus.OK.code());
                            v3 = AddonSolutionsManagerRoutesProvider.access$getSolutionsManager$p(this.this$0);
                            Intrinsics.checkNotNull((Object)solutionId);
                            $continuation.L$0 = var5_11;
                            $continuation.L$1 = var6_9;
                            $continuation.L$2 = null;
                            $continuation.label = 3;
                            v4 = v3.getSolutionCurrentVersion(solutionId, (Continuation)$continuation);
                            if (v4 == var10_5) {
                                return var10_5;
                            }
                            ** GOTO lbl67
                        }
                        case 3: {
                            var6_9 = (ObjectMapper)$continuation.L$1;
                            var5_11 = (HttpServerResponse)$continuation.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v4 = $result;
lbl67:
                            // 2 sources

                            var7_13 = v4;
                            var5_11.end(var6_9.writeValueAsString(var7_13));
                            break block11;
                        }
                    }
                    ctx.fail(HttpResponseStatus.NOT_FOUND.code());
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
        this.doUpdateSolution = new AbstractCoroutineRouteHandler(this){
            final /* synthetic */ AddonSolutionsManagerRoutesProvider this$0;
            {
                this.this$0 = $receiver;
            }

            /*
             * Exception decompiling
             */
            protected Object handleCoro(RoutingContext var1_1, Continuation<? super Unit> $completion) {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[CASE], 4[SWITCH]], but top level block is 3[TRYBLOCK]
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
                 *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                 *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                 *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                 *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                 *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            }
        };
        this.doDeleteSolution = new AbstractCoroutineRouteHandler(this){
            final /* synthetic */ AddonSolutionsManagerRoutesProvider this$0;
            {
                this.this$0 = $receiver;
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            protected Object handleCoro(RoutingContext var1_1, Continuation<? super Unit> $completion) {
                if (!($completion instanceof doDeleteSolution.handleCoro.1)) ** GOTO lbl-1000
                var10_3 = $completion;
                if ((var10_3.label & -2147483648) != 0) {
                    var10_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        /* synthetic */ Object result;
                        final /* synthetic */ doDeleteSolution.1 this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        public final Object invokeSuspend(Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var3_6 /* !! */  = this;
                        var4_7 = this.this$0;
                        $i$a$-runCatching-AddonSolutionsManagerRoutesProvider$doDeleteSolution$1$handleCoro$2 = false;
                        solutionId = ctx.pathParam("solutionId");
                        var8_11 = solutionId;
                        if (var8_11 == null || var8_11.length() == 0) {
                            throw new Exception("solutionId must be provided");
                        }
                        v0 = AddonSolutionsManagerRoutesProvider.access$getSolutionsManager$p((AddonSolutionsManagerRoutesProvider)var4_7);
                        Intrinsics.checkNotNull((Object)solutionId);
                        $continuation.L$0 = ctx;
                        $continuation.L$1 = var4_7;
                        $continuation.L$2 = solutionId;
                        $continuation.label = 1;
                        v1 = v0.isSolutionInstalled(solutionId, (Continuation)$continuation);
                        ** if (v1 != var11_5) goto lbl32
lbl31:
                        // 1 sources

                        return var11_5;
lbl32:
                        // 1 sources

                        ** GOTO lbl42
                    }
                    case 1: {
                        $i$a$-runCatching-AddonSolutionsManagerRoutesProvider$doDeleteSolution$1$handleCoro$2 = false;
                        solutionId = (String)$continuation.L$2;
                        var4_7 = (AddonSolutionsManagerRoutesProvider)$continuation.L$1;
                        ctx = (RoutingContext)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl42:
                        // 2 sources

                        if (!((Boolean)v1).booleanValue()) {
                            throw new Exception("Solution " + solutionId + " does not exist");
                        }
                        v2 = AddonSolutionsManagerRoutesProvider.access$getSolutionsManager$p((AddonSolutionsManagerRoutesProvider)var4_7);
                        Intrinsics.checkNotNull((Object)solutionId);
                        $continuation.L$0 = ctx;
                        $continuation.L$1 = null;
                        $continuation.L$2 = null;
                        $continuation.label = 2;
                        v3 = v2.removeSolution(solutionId, (Continuation)$continuation);
                        ** if (v3 != var11_5) goto lbl53
lbl52:
                        // 1 sources

                        return var11_5;
lbl53:
                        // 1 sources

                        ** GOTO lbl61
                    }
                    case 2: {
                        $i$a$-runCatching-AddonSolutionsManagerRoutesProvider$doDeleteSolution$1$handleCoro$2 = false;
                        ctx = (RoutingContext)$continuation.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl61:
                            // 2 sources

                            var5_12 = Result.constructor-impl((Object)ctx.response().setStatusCode(HttpResponseStatus.NO_CONTENT.code()).end());
                        }
                        catch (Throwable $i$a$-runCatching-AddonSolutionsManagerRoutesProvider$doDeleteSolution$1$handleCoro$2) {
                            var5_12 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AddonSolutionsManagerRoutesProvider$doDeleteSolution$1$handleCoro$2));
                        }
                        var3_6 /* !! */  = var5_12;
                        v4 = Result.exceptionOrNull-impl((Object)var3_6 /* !! */ );
                        if (v4 != null) {
                            ex = var4_7 = v4;
                            $i$a$-onFailure-AddonSolutionsManagerRoutesProvider$doDeleteSolution$1$handleCoro$3 = false;
                            ctx.response().setStatusCode(HttpResponseStatus.BAD_REQUEST.code()).end("Invalid Input: " + ex.getMessage());
                            AddonSolutionsManagerRoutesProvider.access$getLogger$cp().error((Throwable)ex, (Function0)new Function0<Object>(ctx){
                                final /* synthetic */ RoutingContext $ctx;
                                {
                                    this.$ctx = $ctx;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Failed to delete addon solution " + this.$ctx.pathParam("solutionId");
                                }
                            });
                        }
                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        };
    }

    @NotNull
    public final AbstractCoroutineRouteHandler getDoGetSolutions() {
        return this.doGetSolutions;
    }

    @NotNull
    public final AbstractCoroutineRouteHandler getDoUpdateSolution() {
        return this.doUpdateSolution;
    }

    @NotNull
    public final AbstractCoroutineRouteHandler getDoDeleteSolution() {
        return this.doDeleteSolution;
    }

    public static final /* synthetic */ ObjectMapper access$getObjectMapper$cp() {
        return objectMapper;
    }

    public static final /* synthetic */ AddonSolutionsManager access$getSolutionsManager$p(AddonSolutionsManagerRoutesProvider $this) {
        return $this.solutionsManager;
    }

    public static final /* synthetic */ AddonSolutionsInstallation access$getSolutionsInstallation$p(AddonSolutionsManagerRoutesProvider $this) {
        return $this.solutionsInstallation;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/update/AddonSolutionsManagerRoutesProvider$Companion;", "", "()V", "logger", "Lmu/KLogger;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "kotlin.jvm.PlatformType", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

