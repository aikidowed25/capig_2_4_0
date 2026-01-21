/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.ConnectionDTO
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.common.ConnectionDTO;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00020\u0001:\u0001\u0014B\u001f\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ%\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\"\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0012\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationsFetcher;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/common/ConnectionDTO;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "dataDestinationManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getDataDestinations", "env", "(Lgraphql/schema/DataFetchingEnvironment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataDestinationsFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataDestinationsFetcher.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationsFetcher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1557#2:91\n1628#2,3:92\n*S KotlinDebug\n*F\n+ 1 DataDestinationsFetcher.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationsFetcher\n*L\n55#1:91\n55#1:92,3\n*E\n"})
public final class DataDestinationsFetcher
implements DataFetcher<CompletionStage<DataFetcherResult<ConnectionDTO<DataDestinationDTO>>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataDestinationManager dataDestinationManager;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<ConnectionDTO<DataDestinationDTO>>>> fetcher;
    public static final int defaultLimit = 50;

    @Inject
    public DataDestinationsFetcher(@NotNull DataDestinationManager dataDestinationManager, @NotNull PipelineDbDao pipelineDbDao, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)dataDestinationManager, (String)"dataDestinationManager");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.dataDestinationManager = dataDestinationManager;
        this.pipelineDbDao = pipelineDbDao;
        this.scopes = scopes;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<ConnectionDTO<DataDestinationDTO>>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationsFetcher this$0;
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
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        this.label = 1;
                        Object object3 = DataDestinationsFetcher.access$getDataDestinations(this.this$0, env, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<ConnectionDTO<DataDestinationDTO>>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Exception decompiling
     */
    private final Object getDataDestinations(DataFetchingEnvironment var1_1, Continuation<? super DataFetcherResult<ConnectionDTO<DataDestinationDTO>>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [2[TRYBLOCK]], but top level block is 11[WHILELOOP]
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

    @NotNull
    public CompletionStage<DataFetcherResult<ConnectionDTO<DataDestinationDTO>>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$getDataDestinations(DataDestinationsFetcher $this, DataFetchingEnvironment env, Continuation $completion) {
        return $this.getDataDestinations(env, (Continuation<? super DataFetcherResult<ConnectionDTO<DataDestinationDTO>>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationsFetcher$Companion;", "", "()V", "defaultLimit", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

