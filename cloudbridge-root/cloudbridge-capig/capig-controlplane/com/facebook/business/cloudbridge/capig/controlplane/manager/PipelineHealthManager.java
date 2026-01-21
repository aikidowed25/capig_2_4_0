/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary
 *  com.facebook.business.cloudbridge.notification.Notification
 *  com.facebook.business.cloudbridge.notification.NotificationService
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineComponentType;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineHealthDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineHealthDetailDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.MetaCAPIConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineHealthManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineHealthManagerMetrics;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PipelineHealthConstants;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PipelineHealthUtils;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSummary;
import com.facebook.business.cloudbridge.notification.Notification;
import com.facebook.business.cloudbridge.notification.NotificationService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ.\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u000e\u0010\u0012\u001a\n\u0018\u00010\u0013j\u0004\u0018\u0001`\u00142\u0006\u0010\u0015\u001a\u00020\u0011H\u0002J\"\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J(\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010%\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0012\u0010'\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J&\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u001f2\u0006\u0010*\u001a\u00020\u00112\b\b\u0002\u0010+\u001a\u00020,H\u0086@\u00a2\u0006\u0002\u0010-J6\u0010.\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010/\u001a\u0004\u0018\u000100H\u0082@\u00a2\u0006\u0002\u00101J(\u00102\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00112\b\b\u0002\u0010+\u001a\u00020,H\u0086@\u00a2\u0006\u0002\u00104J,\u00105\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@\u00a2\u0006\u0002\u00106J0\u00107\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010/\u001a\u0004\u0018\u0001002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@\u00a2\u0006\u0002\u00108J\u0010\u00109\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010:\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006;"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManager;", "", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "pipelineHealthManagerMetrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManagerMetrics;", "notificationService", "Lcom/facebook/business/cloudbridge/notification/NotificationService;", "features", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManagerMetrics;Lcom/facebook/business/cloudbridge/notification/NotificationService;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "logger", "Lmu/KLogger;", "addError", "", "errors", "", "", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorMessage", "calculateHealthScore", "", "pipeline", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "metrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineMetrics;", "diagnostics", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$PipelineDiagnostics;", "generateDiagnosticsDetails", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthDetailDTO;", "generateHealthDetails", "generateQualityDetails", "generateTransmissionDetails", "getDiagnosticsHealth", "getDropRateHealth", "getEndpointsHealth", "getErrorRateHealth", "getHealthForTenant", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthDTO;", "tenantId", "shouldRefreshCache", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHealthFromPipeline", "metricsData", "Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$MetricsData;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;Ljava/util/List;Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$MetricsData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHealthFromPipelineId", "pipelineId", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPipelineDiagnostics", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPipelineMetrics", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;Lcom/facebook/business/cloudbridge/capig/controlplane/utils/PipelineHealthConstants$MetricsData;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQualityHealth", "getTransmissionHealth", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineHealthManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineHealthManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,483:1\n1557#2:484\n1628#2,3:485\n1863#2,2:488\n1863#2,2:490\n1863#2,2:492\n1863#2,2:494\n1863#2,2:496\n1863#2,2:498\n1863#2,2:500\n1557#2:503\n1628#2,3:504\n1557#2:507\n1628#2,3:508\n1279#2,2:511\n1293#2,4:513\n1279#2,2:517\n1293#2,4:519\n1#3:502\n*S KotlinDebug\n*F\n+ 1 PipelineHealthManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineHealthManager\n*L\n59#1:484\n59#1:485,3\n210#1:488,2\n272#1:490,2\n286#1:492,2\n323#1:494,2\n356#1:496,2\n370#1:498,2\n409#1:500,2\n464#1:503\n464#1:504,3\n465#1:507\n465#1:508,3\n468#1:511,2\n468#1:513,4\n469#1:517,2\n469#1:519,4\n*E\n"})
public final class PipelineHealthManager {
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final PipelineHealthManagerMetrics pipelineHealthManagerMetrics;
    @NotNull
    private final NotificationService notificationService;
    @NotNull
    private final AHPConfigFeatures features;
    @NotNull
    private final KLogger logger;

    @Inject
    public PipelineHealthManager(@NotNull PipelineManager pipelineManager, @NotNull PipelineHealthManagerMetrics pipelineHealthManagerMetrics, @NotNull NotificationService notificationService, @NotNull AHPConfigFeatures features) {
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)pipelineHealthManagerMetrics, (String)"pipelineHealthManagerMetrics");
        Intrinsics.checkNotNullParameter((Object)notificationService, (String)"notificationService");
        Intrinsics.checkNotNullParameter((Object)features, (String)"features");
        this.pipelineManager = pipelineManager;
        this.pipelineHealthManagerMetrics = pipelineHealthManagerMetrics;
        this.notificationService = notificationService;
        this.features = features;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object getHealthForTenant(@NotNull String var1_1, boolean var2_2, @NotNull Continuation<? super List<PipelineHealthDTO>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[TRYBLOCK]], but top level block is 16[WHILELOOP]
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

    public static /* synthetic */ Object getHealthForTenant$default(PipelineHealthManager pipelineHealthManager, String string, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return pipelineHealthManager.getHealthForTenant(string, bl, (Continuation<? super List<PipelineHealthDTO>>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getHealthFromPipelineId(@NotNull String var1_1, @NotNull String var2_2, boolean var3_3, @NotNull Continuation<? super PipelineHealthDTO> $completion) {
        if (!($completion instanceof getHealthFromPipelineId.1)) ** GOTO lbl-1000
        var11_5 = $completion;
        if ((var11_5.label & -2147483648) != 0) {
            var11_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getHealthFromPipelineId(null, null, false, (Continuation<? super PipelineHealthDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                errors = new ArrayList<E>();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.L$3 = errors;
                $continuation.Z$0 = shouldRefreshCache;
                $continuation.label = 1;
                v0 = this.features.isPipelineHealthEnabled((Continuation)$continuation);
                ** if (v0 != var12_7) goto lbl24
lbl23:
                // 1 sources

                return var12_7;
lbl24:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                shouldRefreshCache = $continuation.Z$0;
                errors = (List)$continuation.L$3;
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineHealthManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl35:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new IllegalStateException("Pipeline health is not enabled.");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.L$3 = errors;
                $continuation.Z$0 = shouldRefreshCache;
                $continuation.label = 2;
                v1 = PipelineManager.getPipeline$default(this.pipelineManager, tenantId, pipelineId, null, null, null, false, (Continuation)$continuation, 60, null);
                ** if (v1 != var12_7) goto lbl46
lbl45:
                // 1 sources

                return var12_7;
lbl46:
                // 1 sources

                ** GOTO lbl57
            }
            case 2: {
                shouldRefreshCache = $continuation.Z$0;
                errors = (List)$continuation.L$3;
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineHealthManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl57:
                // 2 sources

                pipeline = (PipelineDTO)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.L$3 = errors;
                $continuation.L$4 = pipeline;
                $continuation.label = 3;
                v2 = this.pipelineHealthManagerMetrics.getPipelineMetrics(tenantId, pipelineId, shouldRefreshCache != false, (Continuation<? super PipelineHealthConstants.MetricsData>)$continuation);
                ** if (v2 != var12_7) goto lbl69
lbl68:
                // 1 sources

                return var12_7;
lbl69:
                // 1 sources

                ** GOTO lbl81
            }
            case 3: {
                pipeline = (PipelineDTO)$continuation.L$4;
                errors = (List)$continuation.L$3;
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineHealthManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl81:
                // 2 sources

                var8_11 = (PipelineHealthConstants.MetricsData)v2;
                {
                    catch (Exception var9_12) {
                        var8_11 = null;
                    }
                }
                metricsData = var8_11;
                $continuation.L$0 = this;
                $continuation.L$1 = pipelineId;
                $continuation.L$2 = errors;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 4;
                v3 = this.getHealthFromPipeline(tenantId, pipeline, errors, metricsData, (Continuation<? super PipelineHealthDTO>)$continuation);
                ** if (v3 != var12_7) goto lbl95
lbl94:
                // 1 sources

                return var12_7;
lbl95:
                // 1 sources

                ** GOTO lbl104
            }
            case 4: {
                errors = (List)$continuation.L$2;
                pipelineId = (String)$continuation.L$1;
                this = (PipelineHealthManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl104:
                    // 2 sources

                    return v3;
                }
                catch (Exception e) {
                    this.addError(errors, e, "Failed to get pipeline " + pipelineId + ".");
                    return new PipelineHealthDTO(pipelineId, null, CollectionsKt.emptyList(), CollectionsKt.toList((Iterable)errors));
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getHealthFromPipelineId$default(PipelineHealthManager pipelineHealthManager, String string, String string2, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        return pipelineHealthManager.getHealthFromPipelineId(string, string2, bl, (Continuation<? super PipelineHealthDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getHealthFromPipeline(String var1_1, PipelineDTO var2_2, List<String> var3_3, PipelineHealthConstants.MetricsData var4_4, Continuation<? super PipelineHealthDTO> $completion) {
        if (!($completion instanceof getHealthFromPipeline.1)) ** GOTO lbl-1000
        var12_6 = $completion;
        if ((var12_6.label & -2147483648) != 0) {
            var12_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineHealthManager.access$getHealthFromPipeline(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipeline;
                $continuation.L$3 = errors;
                $continuation.label = 1;
                v0 = this.getPipelineMetrics(pipeline, (PipelineHealthConstants.MetricsData)metricsData, errors, (Continuation<? super PipelineHealthConstants.PipelineMetrics>)$continuation);
                if (v0 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                errors = (List)$continuation.L$3;
                pipeline = (PipelineDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineHealthManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                metrics = (PipelineHealthConstants.PipelineMetrics)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = pipeline;
                $continuation.L$2 = errors;
                $continuation.L$3 = metrics;
                $continuation.label = 2;
                v1 = this.getPipelineDiagnostics(tenantId, pipeline, errors, (Continuation<? super PipelineHealthConstants.PipelineDiagnostics>)$continuation);
                if (v1 == var13_8) {
                    return var13_8;
                }
                ** GOTO lbl45
            }
            case 2: {
                metrics = (PipelineHealthConstants.PipelineMetrics)$continuation.L$3;
                errors = (List)$continuation.L$2;
                pipeline = (PipelineDTO)$continuation.L$1;
                this = (PipelineHealthManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl45:
                // 2 sources

                diagnostics = (PipelineHealthConstants.PipelineDiagnostics)v1;
                score = this.calculateHealthScore(pipeline, metrics, diagnostics);
                details = this.generateHealthDetails(pipeline, metrics, diagnostics);
                return new PipelineHealthDTO(pipeline.getId(), Boxing.boxDouble((double)score), details, CollectionsKt.toList((Iterable)errors));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final double calculateHealthScore(PipelineDTO pipeline, PipelineHealthConstants.PipelineMetrics metrics2, PipelineHealthConstants.PipelineDiagnostics diagnostics) {
        double endpointsHealth = this.getEndpointsHealth(pipeline);
        double diagnosticsHealth = this.getDiagnosticsHealth(diagnostics);
        double transmissionHealth = this.getTransmissionHealth(diagnostics);
        double dropRateHealth = this.getDropRateHealth(metrics2);
        double errorRateHealth = this.getErrorRateHealth(metrics2);
        double qualityHealth = this.getQualityHealth(diagnostics);
        double[] dArray = new double[]{diagnosticsHealth, transmissionHealth, dropRateHealth, errorRateHealth, qualityHealth};
        return ComparisonsKt.minOf((double)endpointsHealth, (double[])dArray);
    }

    private final List<PipelineHealthDetailDTO> generateHealthDetails(PipelineDTO pipeline, PipelineHealthConstants.PipelineMetrics metrics2, PipelineHealthConstants.PipelineDiagnostics diagnostics) {
        List details = new ArrayList();
        if (pipeline.getDataSources().isEmpty()) {
            details.add(new PipelineHealthDetailDTO(PipelineHealthConstants.PipelineHealthFactors.NO_SOURCE.INSTANCE.getKey(), (String)PipelineHealthConstants.PipelineHealthFactors.NO_SOURCE.INSTANCE.getMessage().invoke((Object)pipeline.getName()), pipeline.getId(), PipelineComponentType.PIPELINE));
        }
        if (pipeline.getDataDestinations().isEmpty()) {
            details.add(new PipelineHealthDetailDTO(PipelineHealthConstants.PipelineHealthFactors.NO_DESTINATION.INSTANCE.getKey(), (String)PipelineHealthConstants.PipelineHealthFactors.NO_DESTINATION.INSTANCE.getMessage().invoke((Object)pipeline.getName()), pipeline.getId(), PipelineComponentType.PIPELINE));
        }
        details.addAll((Collection)this.generateTransmissionDetails(pipeline, diagnostics));
        if (metrics2 != null && PipelineHealthUtils.INSTANCE.hasEventsSent(metrics2.getAggregateMetrics()) && Intrinsics.areEqual((Object)PipelineHealthUtils.INSTANCE.hasHighDropRate(metrics2.getAggregateMetrics()), (Object)true)) {
            details.add(new PipelineHealthDetailDTO(PipelineHealthConstants.PipelineHealthFactors.HIGH_DROP_RATE.INSTANCE.getKey(), (String)PipelineHealthConstants.PipelineHealthFactors.HIGH_DROP_RATE.INSTANCE.getMessage().invoke((Object)pipeline.getName()), pipeline.getId(), PipelineComponentType.PIPELINE));
        }
        Iterable $this$forEach$iv = pipeline.getDataDestinations();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            DataDestinationDTO destination = (DataDestinationDTO)element$iv;
            boolean bl = false;
            Object object = metrics2;
            EventMetricsSummary destMetrics = object != null && (object = ((PipelineHealthConstants.PipelineMetrics)object).getDestinationsMetrics()) != null ? (EventMetricsSummary)object.get(destination.getId()) : null;
            if (destMetrics == null || !PipelineHealthUtils.INSTANCE.hasEventsSent(destMetrics) || !Intrinsics.areEqual((Object)PipelineHealthUtils.INSTANCE.hasHighErrorRate(destMetrics), (Object)true)) continue;
            details.add(new PipelineHealthDetailDTO(PipelineHealthConstants.PipelineHealthFactors.HIGH_ERROR_RATE.INSTANCE.getKey(), (String)PipelineHealthConstants.PipelineHealthFactors.HIGH_ERROR_RATE.INSTANCE.getMessage().invoke((Object)destination.getName()), destination.getId(), PipelineComponentType.DATA_DESTINATION));
        }
        details.addAll((Collection)this.generateDiagnosticsDetails(pipeline, diagnostics));
        details.addAll((Collection)this.generateQualityDetails(pipeline, diagnostics));
        return details;
    }

    private final double getEndpointsHealth(PipelineDTO pipeline) {
        int sourcesCount = pipeline.getDataSources().size();
        int destinationsCount = pipeline.getDataDestinations().size();
        return sourcesCount == 0 && destinationsCount == 0 ? 0.5 : (sourcesCount > 0 && destinationsCount > 0 ? 2.5 : 1.5);
    }

    private final double getTransmissionHealth(PipelineHealthConstants.PipelineDiagnostics diagnostics) {
        List sourcesDiagnostics = CollectionsKt.flatten((Iterable)diagnostics.getSourcesDiagnostics().values());
        List destinationsDiagnostics = CollectionsKt.flatten((Iterable)diagnostics.getDestinationsDiagnostics().values());
        return PipelineHealthUtils.INSTANCE.hasNoEventReceivedDiagnostic(sourcesDiagnostics) || PipelineHealthUtils.INSTANCE.hasNoEventSentDiagnostic(destinationsDiagnostics) ? 1.5 : 2.5;
    }

    private final List<PipelineHealthDetailDTO> generateTransmissionDetails(PipelineDTO pipeline, PipelineHealthConstants.PipelineDiagnostics diagnostics) {
        Object it;
        List details = new ArrayList();
        Iterable $this$forEach$iv = pipeline.getDataSources();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            List sourcesDiagnostics;
            it = (DataSourceDTO)element$iv;
            boolean bl = false;
            List list = diagnostics.getSourcesDiagnostics().get(((DataSourceDTO)it).getId());
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            if (!PipelineHealthUtils.INSTANCE.hasNoEventReceivedDiagnostic(sourcesDiagnostics = list)) continue;
            details.add(new PipelineHealthDetailDTO(PipelineHealthConstants.PipelineHealthFactors.NO_RECENT_EVENTS_RECEIVED.INSTANCE.getKey(), (String)PipelineHealthConstants.PipelineHealthFactors.NO_RECENT_EVENTS_RECEIVED.INSTANCE.getMessage().invoke((Object)((DataSourceDTO)it).getName()), ((DataSourceDTO)it).getId(), PipelineComponentType.DATA_SOURCE));
        }
        $this$forEach$iv = pipeline.getDataDestinations();
        $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            List destinationsDiagnostics;
            it = (DataDestinationDTO)element$iv;
            boolean bl = false;
            List list = diagnostics.getDestinationsDiagnostics().get(((DataDestinationDTO)it).getId());
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            if (!PipelineHealthUtils.INSTANCE.hasNoEventSentDiagnostic(destinationsDiagnostics = list)) continue;
            details.add(new PipelineHealthDetailDTO(PipelineHealthConstants.PipelineHealthFactors.NO_RECENT_EVENTS_SENT.INSTANCE.getKey(), (String)PipelineHealthConstants.PipelineHealthFactors.NO_RECENT_EVENTS_SENT.INSTANCE.getMessage().invoke((Object)((DataDestinationDTO)it).getName()), ((DataDestinationDTO)it).getId(), PipelineComponentType.DATA_DESTINATION));
        }
        return details;
    }

    private final double getDropRateHealth(PipelineHealthConstants.PipelineMetrics metrics2) {
        double d;
        if (metrics2 == null || !PipelineHealthUtils.INSTANCE.hasEventsSent(metrics2.getAggregateMetrics())) {
            return 2.5;
        }
        Boolean bl = PipelineHealthUtils.INSTANCE.hasHighDropRate(metrics2.getAggregateMetrics());
        if (bl == null) {
            d = 2.5;
        } else if (Intrinsics.areEqual((Object)bl, (Object)true)) {
            d = 1.5;
        } else if (Intrinsics.areEqual((Object)bl, (Object)false)) {
            d = 2.5;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return d;
    }

    private final double getErrorRateHealth(PipelineHealthConstants.PipelineMetrics metrics2) {
        if (metrics2 == null) {
            return 2.5;
        }
        Iterable $this$forEach$iv = metrics2.getDestinationsMetrics().values();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            EventMetricsSummary destinationMetrics = (EventMetricsSummary)element$iv;
            boolean bl = false;
            if (!PipelineHealthUtils.INSTANCE.hasEventsSent(destinationMetrics) || !Intrinsics.areEqual((Object)PipelineHealthUtils.INSTANCE.hasHighErrorRate(destinationMetrics), (Object)true)) continue;
            return 1.5;
        }
        return 2.5;
    }

    private final double getDiagnosticsHealth(PipelineHealthConstants.PipelineDiagnostics diagnostics) {
        List allDiagnosticIssues = CollectionsKt.plus((Collection)CollectionsKt.flatten((Iterable)diagnostics.getSourcesDiagnostics().values()), (Iterable)CollectionsKt.flatten((Iterable)diagnostics.getDestinationsDiagnostics().values()));
        return PipelineHealthUtils.INSTANCE.hasRelevantDiagnostics(allDiagnosticIssues) ? 1.5 : 2.5;
    }

    private final List<PipelineHealthDetailDTO> generateDiagnosticsDetails(PipelineDTO pipeline, PipelineHealthConstants.PipelineDiagnostics diagnostics) {
        Object it;
        List details = new ArrayList();
        Iterable $this$forEach$iv = pipeline.getDataSources();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            List sourcesDiagnostics;
            it = (DataSourceDTO)element$iv;
            boolean bl = false;
            List list = diagnostics.getSourcesDiagnostics().get(((DataSourceDTO)it).getId());
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            if (!PipelineHealthUtils.INSTANCE.hasRelevantDiagnostics(sourcesDiagnostics = list)) continue;
            details.add(new PipelineHealthDetailDTO(PipelineHealthConstants.PipelineHealthFactors.SOURCE_DIAGNOSTIC.INSTANCE.getKey(), (String)PipelineHealthConstants.PipelineHealthFactors.SOURCE_DIAGNOSTIC.INSTANCE.getMessage().invoke((Object)((DataSourceDTO)it).getName()), ((DataSourceDTO)it).getId(), PipelineComponentType.DATA_SOURCE));
        }
        $this$forEach$iv = pipeline.getDataDestinations();
        $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            List destDiagnostics;
            it = (DataDestinationDTO)element$iv;
            boolean bl = false;
            List list = diagnostics.getDestinationsDiagnostics().get(((DataDestinationDTO)it).getId());
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            if (!PipelineHealthUtils.INSTANCE.hasRelevantDiagnostics(destDiagnostics = list)) continue;
            details.add(new PipelineHealthDetailDTO(PipelineHealthConstants.PipelineHealthFactors.DESTINATION_DIAGNOSTIC.INSTANCE.getKey(), (String)PipelineHealthConstants.PipelineHealthFactors.DESTINATION_DIAGNOSTIC.INSTANCE.getMessage().invoke((Object)((DataDestinationDTO)it).getName()), ((DataDestinationDTO)it).getId(), PipelineComponentType.DATA_DESTINATION));
        }
        return details;
    }

    private final double getQualityHealth(PipelineHealthConstants.PipelineDiagnostics diagnostics) {
        List destinationDiagnostics = CollectionsKt.flatten((Iterable)diagnostics.getDestinationsDiagnostics().values());
        return PipelineHealthUtils.INSTANCE.hasLowEmqDiagnostic(destinationDiagnostics) || PipelineHealthUtils.INSTANCE.hasUnavailableEmqDiagnostic(destinationDiagnostics) ? 1.5 : 2.5;
    }

    private final List<PipelineHealthDetailDTO> generateQualityDetails(PipelineDTO pipeline, PipelineHealthConstants.PipelineDiagnostics diagnostics) {
        List details = new ArrayList();
        Iterable $this$forEach$iv = pipeline.getDataDestinations();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            List destDiagnostics;
            PipelineHealthConstants.PipelineHealthFactorObj factor;
            DataDestinationDTO it = (DataDestinationDTO)element$iv;
            boolean bl = false;
            List list = diagnostics.getDestinationsDiagnostics().get(it.getId());
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            if ((factor = PipelineHealthUtils.INSTANCE.hasUnavailableEmqDiagnostic(destDiagnostics = list) ? (PipelineHealthConstants.PipelineHealthFactorObj)PipelineHealthConstants.PipelineHealthFactors.UNAVAILABLE_EMQ_SCORE.INSTANCE : (PipelineHealthUtils.INSTANCE.hasLowEmqDiagnostic(destDiagnostics) ? (PipelineHealthConstants.PipelineHealthFactorObj)PipelineHealthConstants.PipelineHealthFactors.LOW_EMQ_SCORE.INSTANCE : null)) == null) continue;
            Object object = it.getMetaCAPIConfig();
            if (object == null || (object = ((MetaCAPIConfigDTO)object).getDataSetId()) == null) {
                object = "";
            }
            Object datasetId = object;
            details.add(new PipelineHealthDetailDTO(factor.getKey(), (String)factor.getMessage().invoke((Object)it.getName()), (String)datasetId, PipelineComponentType.CAPI_DATASET));
        }
        return details;
    }

    private final Object getPipelineMetrics(PipelineDTO pipeline, PipelineHealthConstants.MetricsData metricsData, List<String> errors, Continuation<? super PipelineHealthConstants.PipelineMetrics> $completion) {
        try {
            Object object;
            block5: {
                block4: {
                    object = metricsData;
                    if (object == null) break block4;
                    PipelineHealthConstants.MetricsData it = object;
                    boolean bl = false;
                    PipelineHealthConstants.PipelineMetrics pipelineMetrics = this.pipelineHealthManagerMetrics.groupPipelineMetrics(pipeline, it);
                    object = pipelineMetrics;
                    if (pipelineMetrics != null) break block5;
                }
                throw new Exception("Pipeline Metrics not found");
            }
            return object;
        }
        catch (Exception e) {
            this.addError(errors, e, "Failed to get metrics for pipeline " + pipeline.getId() + ".");
            return null;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object getPipelineDiagnostics(String var1_1, PipelineDTO var2_2, List<String> var3_3, Continuation<? super PipelineHealthConstants.PipelineDiagnostics> $completion) {
        if (!($completion instanceof getPipelineDiagnostics.1)) ** GOTO lbl-1000
        var22_5 = $completion;
        if ((var22_5.label & -2147483648) != 0) {
            var22_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineHealthManager.access$getPipelineDiagnostics(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var25_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$map$iv = pipeline.getDataSources();
                $i$f$map = false;
                var8_11 = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var13_19 = (DataSourceDTO)item$iv$iv;
                    var16_24 = destination$iv$iv /* !! */ ;
                    $i$a$-map-PipelineHealthManager$getPipelineDiagnostics$sourceIds$1 = false;
                    var16_24.add(it.getId());
                }
                sourceIds = (List)destination$iv$iv /* !! */ ;
                $this$map$iv = pipeline.getDataDestinations();
                $i$f$map = false;
                destination$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-map-PipelineHealthManager$getPipelineDiagnostics$sourceIds$1 = (DataDestinationDTO)item$iv$iv;
                    var16_24 = destination$iv$iv;
                    $i$a$-map-PipelineHealthManager$getPipelineDiagnostics$destinationIds$1 = false;
                    var16_24.add(it.getId());
                }
                destinationIds = (List)destination$iv$iv;
                $this$associateWith$iv = sourceIds;
                $i$f$associateWith = false;
                result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                $this$associateWithTo$iv$iv = $this$associateWith$iv;
                $i$f$associateWithTo = false;
                var12_18 = $this$associateWithTo$iv$iv.iterator();
lbl44:
                // 2 sources

                while (var12_18.hasNext()) {
                    element$iv$iv = var12_18.next();
                    it = (String)element$iv$iv;
                    var18_28 = element$iv$iv;
                    var17_27 = result$iv;
                    $i$a$-associateWith-PipelineHealthManager$getPipelineDiagnostics$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = pipeline;
                    $continuation.L$3 = errors;
                    $continuation.L$4 = destinationIds;
                    $continuation.L$5 = result$iv;
                    $continuation.L$6 = var12_18;
                    $continuation.L$7 = var17_27;
                    $continuation.L$8 = var18_28;
                    $continuation.label = 1;
                    v0 = PipelineHealthManager.getPipelineDiagnostics$getDiagnosticsWithErrorHandling(this, tenantId, errors, pipeline, "source", (String)id, (Continuation<? super List<Notification>>)$continuation);
                    if (v0 == var25_7) {
                        return var25_7;
                    }
                    ** GOTO lbl80
                }
                break;
            }
            case 1: {
                $i$f$associateWith = false;
                $i$f$associateWithTo = false;
                $i$a$-associateWith-PipelineHealthManager$getPipelineDiagnostics$2 = false;
                var18_28 = $continuation.L$8;
                var17_27 = (Map)$continuation.L$7;
                var12_18 = (Iterator<T>)$continuation.L$6;
                result$iv = (LinkedHashMap<K, V>)$continuation.L$5;
                destinationIds = (List)$continuation.L$4;
                errors = (List)$continuation.L$3;
                pipeline = (PipelineDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineHealthManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl80:
                // 2 sources

                var19_29 = (List)v0;
                var17_27.put(var18_28, var19_29);
                ** GOTO lbl44
            }
        }
        $this$associateWith$iv = destinationIds;
        var17_27 = result$iv;
        $i$f$associateWith = false;
        result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
        $this$associateWithTo$iv$iv = $this$associateWith$iv;
        $i$f$associateWithTo = false;
        var12_18 = $this$associateWithTo$iv$iv.iterator();
lbl91:
        // 2 sources

        while (var12_18.hasNext()) {
            element$iv$iv = var12_18.next();
            id = (String)element$iv$iv;
            var19_29 = element$iv$iv;
            var18_28 = result$iv;
            $i$a$-associateWith-PipelineHealthManager$getPipelineDiagnostics$3 = false;
            $continuation.L$0 = this;
            $continuation.L$1 = tenantId;
            $continuation.L$2 = pipeline;
            $continuation.L$3 = errors;
            $continuation.L$4 = result$iv;
            $continuation.L$5 = var12_18;
            $continuation.L$6 = var17_27;
            $continuation.L$7 = var18_28;
            $continuation.L$8 = var19_29;
            $continuation.label = 2;
            v1 = PipelineHealthManager.getPipelineDiagnostics$getDiagnosticsWithErrorHandling(this, tenantId, errors, pipeline, "destination", id, (Continuation<? super List<Notification>>)$continuation);
            if (v1 == var25_7) {
                return var25_7;
            }
            ** GOTO lbl127
        }
        {
            break;
            case 2: {
                $i$f$associateWith = false;
                $i$f$associateWithTo = false;
                $i$a$-associateWith-PipelineHealthManager$getPipelineDiagnostics$3 = false;
                var19_29 = $continuation.L$8;
                var18_28 = (Map)$continuation.L$7;
                var17_27 = (Map)$continuation.L$6;
                var12_18 = (Iterator)$continuation.L$5;
                result$iv = (LinkedHashMap)$continuation.L$4;
                errors = (List)$continuation.L$3;
                pipeline = (PipelineDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineHealthManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl127:
                // 2 sources

                var20_30 = (List)v1;
                var18_28.put(var19_29, var20_30);
                ** GOTO lbl91
            }
        }
        var23_31 = result$iv;
        var24_32 = var17_27;
        return new PipelineHealthConstants.PipelineDiagnostics(var24_32, var23_31);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void addError(List<String> errors, Exception e, String errorMessage) {
        if (e == null) {
            this.logger.error((Function0)new Function0<Object>(errorMessage){
                final /* synthetic */ String $errorMessage;
                {
                    this.$errorMessage = $errorMessage;
                    super(0);
                }

                public final Object invoke() {
                    return this.$errorMessage;
                }
            });
        } else {
            this.logger.error((Throwable)e, (Function0)new Function0<Object>(errorMessage, e){
                final /* synthetic */ String $errorMessage;
                final /* synthetic */ Exception $e;
                {
                    this.$errorMessage = $errorMessage;
                    this.$e = $e;
                    super(0);
                }

                public final Object invoke() {
                    return this.$errorMessage + "\nError " + this.$e;
                }
            });
        }
        errors.add(errorMessage);
    }

    /*
     * Unable to fully structure code
     */
    private static final Object getPipelineDiagnostics$getDiagnosticsWithErrorHandling(PipelineHealthManager var0, String var1_1, List<String> var2_2, PipelineDTO var3_3, String var4_4, String var5_5, Continuation<? super List<Notification>> $completion) {
        if (!($completion instanceof getPipelineDiagnostics.getDiagnosticsWithErrorHandling.1)) ** GOTO lbl-1000
        var9_7 = $completion;
        if ((var9_7.label & -2147483648) != 0) {
            var9_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineHealthManager.access$getPipelineDiagnostics$getDiagnosticsWithErrorHandling(null, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this$0;
                $continuation.L$1 = $errors;
                $continuation.L$2 = $pipeline;
                $continuation.L$3 = type;
                $continuation.L$4 = id;
                $continuation.label = 1;
                v0 = PipelineHealthUtils.INSTANCE.getSubjectDiagnostics(this$0.notificationService, (String)$tenantId, id, (Continuation<? super List<Notification>>)$continuation);
                ** if (v0 != var10_9) goto lbl23
lbl22:
                // 1 sources

                return var10_9;
lbl23:
                // 1 sources

                ** GOTO lbl34
            }
            case 1: {
                id = (String)$continuation.L$4;
                type = (String)$continuation.L$3;
                $pipeline = (PipelineDTO)$continuation.L$2;
                $errors = (List)$continuation.L$1;
                this$0 = (PipelineHealthManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl34:
                    // 2 sources

                    return v0;
                }
                catch (Exception e) {
                    this$0.addError($errors, e, "Failed to get diagnostics for " + $pipeline.getId() + "'s " + type + " " + id + ".");
                    return CollectionsKt.emptyList();
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getHealthFromPipeline(PipelineHealthManager $this, String tenantId, PipelineDTO pipeline, List errors, PipelineHealthConstants.MetricsData metricsData, Continuation $completion) {
        return $this.getHealthFromPipeline(tenantId, pipeline, errors, metricsData, (Continuation<? super PipelineHealthDTO>)$completion);
    }

    public static final /* synthetic */ Object access$getPipelineMetrics(PipelineHealthManager $this, PipelineDTO pipeline, PipelineHealthConstants.MetricsData metricsData, List errors, Continuation $completion) {
        return $this.getPipelineMetrics(pipeline, metricsData, errors, (Continuation<? super PipelineHealthConstants.PipelineMetrics>)$completion);
    }

    public static final /* synthetic */ Object access$getPipelineDiagnostics(PipelineHealthManager $this, String tenantId, PipelineDTO pipeline, List errors, Continuation $completion) {
        return $this.getPipelineDiagnostics(tenantId, pipeline, errors, (Continuation<? super PipelineHealthConstants.PipelineDiagnostics>)$completion);
    }

    public static final /* synthetic */ Object access$getPipelineDiagnostics$getDiagnosticsWithErrorHandling(PipelineHealthManager this$0, String $tenantId, List $errors, PipelineDTO $pipeline, String type, String id, Continuation $completion) {
        return PipelineHealthManager.getPipelineDiagnostics$getDiagnosticsWithErrorHandling(this$0, $tenantId, $errors, $pipeline, type, id, (Continuation<? super List<Notification>>)$completion);
    }
}

