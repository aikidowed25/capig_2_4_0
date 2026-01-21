/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.BucketIndex
 *  com.facebook.business.cloudbridge.infra.core.BuildType
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdatePlan
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.google.auth.oauth2.GoogleCredentials
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.BucketIndex;
import com.facebook.business.cloudbridge.infra.core.BuildType;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdatePlan;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.AutomaticUpdateManagerBase;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTopicConfig;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTopicConfigBucketProvider;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTrigger;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GCPAutomaticUpdateManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.google.auth.oauth2.GoogleCredentials;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001!B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0016J\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0096@\u00a2\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u001cH\u0096@\u00a2\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010 R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\""}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPAutomaticUpdateManager;", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/AutomaticUpdateManagerBase;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "builtinSolutionsManager", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;", "buildTopicProvider", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfigBucketProvider;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionsManager;Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfigBucketProvider;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "getBuildTopic", "", "config", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfig;", "getRolloutBucketIndex", "", "setSolutionUpdatePlan", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdatePlan;", "solutionUpdatePlan", "(Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdatePlan;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSolutionUpdatePlans", "", "solutionUpdatePlans", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sync", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncBuildTriggerStatus", "topic", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGCPAutomaticUpdateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GCPAutomaticUpdateManager.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPAutomaticUpdateManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,118:1\n1202#2,2:119\n1230#2,4:121\n1557#2:128\n1628#2,3:129\n1755#2,3:132\n3829#3:125\n4344#3,2:126\n*S KotlinDebug\n*F\n+ 1 GCPAutomaticUpdateManager.kt\ncom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPAutomaticUpdateManager\n*L\n49#1:119,2\n49#1:121,4\n61#1:128\n61#1:129,3\n62#1:132,3\n60#1:125\n60#1:126,2\n*E\n"})
public final class GCPAutomaticUpdateManager
extends AutomaticUpdateManagerBase {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final BuiltinSolutionsManager builtinSolutionsManager;
    @NotNull
    private final BuildTopicConfigBucketProvider buildTopicProvider;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GCPAutomaticUpdateManager(@NotNull ClusterMetadata clusterMetadata, @NotNull CloudBridgeScopes scopes, @NotNull BuiltinSolutionsManager builtinSolutionsManager, @NotNull BuildTopicConfigBucketProvider buildTopicProvider, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)builtinSolutionsManager, (String)"builtinSolutionsManager");
        Intrinsics.checkNotNullParameter((Object)buildTopicProvider, (String)"buildTopicProvider");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        super(configDao);
        this.clusterMetadata = clusterMetadata;
        this.scopes = scopes;
        this.builtinSolutionsManager = builtinSolutionsManager;
        this.buildTopicProvider = buildTopicProvider;
    }

    private final int getRolloutBucketIndex() {
        return BucketIndex.INSTANCE.get(1, 10, this.clusterMetadata.getInstanceId());
    }

    /*
     * WARNING - void declaration
     */
    private final String getBuildTopic(BuildTopicConfig config) {
        void $this$associateByTo$iv$iv;
        void $this$associateBy$iv;
        BuildType buildType = WhenMappings.$EnumSwitchMapping$0[this.clusterMetadata.getBuildType().ordinal()] == 1 ? BuildType.PROD : this.clusterMetadata.getBuildType();
        Iterable iterable = config.getTopics();
        boolean $i$f$associateBy = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
        void var7_6 = $this$associateBy$iv;
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv : $this$associateByTo$iv$iv) {
            void topic;
            BuildTopicConfig.BuildTopic buildTopic = (BuildTopicConfig.BuildTopic)element$iv$iv;
            Map map = destination$iv$iv;
            boolean bl = false;
            map.put(BuildType.Companion.fromString(topic.getBuildType()), element$iv$iv);
        }
        BuildTopicConfig.BuildTopic buildTopic = destination$iv$iv.getOrDefault(buildType, new BuildTopicConfig.BuildTopic(null, null, null, 7, null));
        String topic = buildTopic.getBuckets().getOrDefault(String.valueOf(this.getRolloutBucketIndex()), buildTopic.getTopic());
        logger.info((Function0)new Function0<Object>(buildType, this, topic){
            final /* synthetic */ BuildType $buildType;
            final /* synthetic */ GCPAutomaticUpdateManager this$0;
            final /* synthetic */ String $topic;
            {
                this.$buildType = $buildType;
                this.this$0 = $receiver;
                this.$topic = $topic;
                super(0);
            }

            public final Object invoke() {
                return "BuildTopic for " + this.$buildType + " in bucket " + GCPAutomaticUpdateManager.access$getRolloutBucketIndex(this.this$0) + ": " + this.$topic;
            }
        });
        return topic;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object syncBuildTriggerStatus(String var1_1, Continuation<? super Unit> $completion) {
        block17: {
            if (!($completion instanceof syncBuildTriggerStatus.1)) ** GOTO lbl-1000
            var16_3 = $completion;
            if ((var16_3.label & -2147483648) != 0) {
                var16_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int I$0;
                    int I$1;
                    /* synthetic */ Object result;
                    final /* synthetic */ GCPAutomaticUpdateManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return GCPAutomaticUpdateManager.access$syncBuildTriggerStatus(this.this$0, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$filter$iv = BuiltinSolution.values();
                    $i$f$filter = false;
                    var6_8 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    var9_11 = 0;
                    var10_14 = $this$filterTo$iv$iv /* !! */ .length;
lbl19:
                    // 2 sources

                    while (var9_11 < var10_14) {
                        solution = element$iv$iv = $this$filterTo$iv$iv /* !! */ [var9_11];
                        $i$a$-filter-GCPAutomaticUpdateManager$syncBuildTriggerStatus$isDisabled$1 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = topic;
                        $continuation.L$2 = $this$filterTo$iv$iv /* !! */ ;
                        $continuation.L$3 = destination$iv$iv;
                        $continuation.L$4 = element$iv$iv;
                        $continuation.I$0 = var9_11;
                        $continuation.I$1 = var10_14;
                        $continuation.label = 1;
                        v0 = this.builtinSolutionsManager.isSolutionInstalled(solution, (Continuation)$continuation);
                        if (v0 == var17_5) {
                            return var17_5;
                        }
                        ** GOTO lbl48
                    }
                    break;
                }
                case 1: {
                    $i$f$filter = false;
                    $i$f$filterTo = false;
                    $i$a$-filter-GCPAutomaticUpdateManager$syncBuildTriggerStatus$isDisabled$1 = false;
                    var10_14 = $continuation.I$1;
                    var9_11 = $continuation.I$0;
                    element$iv$iv = (BuiltinSolution)$continuation.L$4;
                    destination$iv$iv = (Collection)$continuation.L$3;
                    $this$filterTo$iv$iv /* !! */  = (BuiltinSolution[])$continuation.L$2;
                    topic = (String)$continuation.L$1;
                    this = (GCPAutomaticUpdateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl48:
                    // 2 sources

                    if (((Boolean)v0).booleanValue()) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    ++var9_11;
                    ** GOTO lbl19
                }
            }
            $this$map$iv = (List)destination$iv$iv;
            $i$f$map = false;
            $this$filterTo$iv$iv /* !! */  = $this$map$iv;
            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            var9_12 = $this$mapTo$iv$iv.iterator();
lbl59:
            // 2 sources

            while (var9_12.hasNext()) {
                item$iv$iv = var9_12.next();
                element$iv$iv = (BuiltinSolution)item$iv$iv;
                var14_20 = destination$iv$iv;
                $i$a$-map-GCPAutomaticUpdateManager$syncBuildTriggerStatus$isDisabled$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = topic;
                $continuation.L$2 = destination$iv$iv;
                $continuation.L$3 = var9_12;
                $continuation.L$4 = var14_20;
                $continuation.label = 2;
                v1 = this.isAutomaticUpdateEnabled(solution.getSolutionType(), (Continuation<? super Boolean>)$continuation);
                if (v1 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl86
            }
            {
                break;
                case 2: {
                    $i$f$map = false;
                    $i$f$mapTo = false;
                    $i$a$-map-GCPAutomaticUpdateManager$syncBuildTriggerStatus$isDisabled$2 = false;
                    var14_20 = (Collection)$continuation.L$4;
                    var9_12 = (Iterator<T>)$continuation.L$3;
                    destination$iv$iv = (Collection)$continuation.L$2;
                    topic = (String)$continuation.L$1;
                    this = (GCPAutomaticUpdateManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl86:
                    // 2 sources

                    var14_20.add(Boxing.boxBoolean((boolean)((Boolean)v1)));
                    ** GOTO lbl59
                }
            }
            $this$any$iv = (List)destination$iv$iv;
            $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                v2 = false;
            } else {
                for (E element$iv : $this$any$iv) {
                    it = (Boolean)element$iv;
                    $i$a$-any-GCPAutomaticUpdateManager$syncBuildTriggerStatus$isDisabled$3 = false;
                    if (!(it == false)) continue;
                    v2 = true;
                    break block17;
                }
                v2 = false;
            }
        }
        isDisabled = v2;
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.label = 3;
        v3 = this.scopes.runBlocking((Function0)new Function0<Result<? extends Unit>>(this, isDisabled != false, topic){
            final /* synthetic */ GCPAutomaticUpdateManager this$0;
            final /* synthetic */ boolean $isDisabled;
            final /* synthetic */ String $topic;
            {
                this.this$0 = $receiver;
                this.$isDisabled = $isDisabled;
                this.$topic = $topic;
                super(0);
            }

            public final Object invoke-d1pmJ48() {
                Object object;
                block4: {
                    Throwable throwable;
                    Object $this$invoke_d1pmJ48_u24lambda_u240;
                    object = this.this$0;
                    boolean bl = this.$isDisabled;
                    String string = this.$topic;
                    try {
                        $this$invoke_d1pmJ48_u24lambda_u240 = object;
                        boolean bl2 = false;
                        String[] stringArray = new String[]{"https://www.googleapis.com/auth/cloud-platform"};
                        GoogleCredentials googleCredentials = GoogleCredentials.getApplicationDefault().createScoped(stringArray);
                        Intrinsics.checkNotNullExpressionValue((Object)googleCredentials, (String)"createScoped(...)");
                        GoogleCredentials credentials = googleCredentials;
                        credentials.refreshIfExpired();
                        String triggerName = BuildTrigger.Companion.clusterNameToTriggerName(GCPAutomaticUpdateManager.access$getClusterMetadata$p((GCPAutomaticUpdateManager)$this$invoke_d1pmJ48_u24lambda_u240).getClusterName());
                        BuildTrigger trigger = BuildTrigger.Companion.get(GCPAutomaticUpdateManager.access$getClusterMetadata$p((GCPAutomaticUpdateManager)$this$invoke_d1pmJ48_u24lambda_u240).getProjectID(), GCPAutomaticUpdateManager.access$getClusterMetadata$p((GCPAutomaticUpdateManager)$this$invoke_d1pmJ48_u24lambda_u240).getClusterRegion(), triggerName);
                        GCPAutomaticUpdateManager.access$getLogger$cp().info((Function0)new Function0<Object>(trigger){
                            final /* synthetic */ BuildTrigger $trigger;
                            {
                                this.$trigger = $trigger;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Found associated CloudBuild trigger: " + this.$trigger.getResourceName();
                            }
                        });
                        if (trigger.getDisabled() != bl) {
                            GCPAutomaticUpdateManager.access$getLogger$cp().info((Function0)new Function0<Object>(bl){
                                final /* synthetic */ boolean $isDisabled;
                                {
                                    this.$isDisabled = $isDisabled;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Synchronize trigger status to disabled=" + this.$isDisabled;
                                }
                            });
                            trigger.disableTrigger(bl);
                        }
                        if (((CharSequence)string).length() > 0 && !Intrinsics.areEqual((Object)string, (Object)trigger.getTopic())) {
                            GCPAutomaticUpdateManager.access$getLogger$cp().info((Function0)new Function0<Object>(string){
                                final /* synthetic */ String $topic;
                                {
                                    this.$topic = $topic;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Synchronize trigger topic to topic=" + this.$topic;
                                }
                            });
                            trigger.updateTopic(string);
                        }
                        $this$invoke_d1pmJ48_u24lambda_u240 = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable throwable2) {
                        $this$invoke_d1pmJ48_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable2));
                    }
                    object = $this$invoke_d1pmJ48_u24lambda_u240;
                    Throwable throwable3 = Result.exceptionOrNull-impl((Object)object);
                    if (throwable3 == null) break block4;
                    Throwable ex = throwable = throwable3;
                    boolean bl3 = false;
                    GCPAutomaticUpdateManager.access$getLogger$cp().error(ex, (Function0)syncBuildTriggerStatus.2.1.INSTANCE);
                }
                return object;
            }
        }, (Continuation)$continuation);
        if (v3 == var17_5) {
            return var17_5;
        }
        ** GOTO lbl116
        {
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl116:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object syncBuildTriggerStatus$default(GCPAutomaticUpdateManager gCPAutomaticUpdateManager, String string, Continuation continuation, int n, Object object) {
        if ((n & 1) != 0) {
            string = "";
        }
        return gCPAutomaticUpdateManager.syncBuildTriggerStatus(string, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object setSolutionUpdatePlan(@NotNull SolutionUpdatePlan var1_1, @NotNull Continuation<? super SolutionUpdatePlan> $completion) {
        if (!($completion instanceof setSolutionUpdatePlan.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GCPAutomaticUpdateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setSolutionUpdatePlan(null, (Continuation<? super SolutionUpdatePlan>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = super.setSolutionUpdatePlan((SolutionUpdatePlan)solutionUpdatePlan, (Continuation<? super SolutionUpdatePlan>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (GCPAutomaticUpdateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                plan = (SolutionUpdatePlan)v0;
                $continuation.L$0 = plan;
                $continuation.label = 2;
                v1 = GCPAutomaticUpdateManager.syncBuildTriggerStatus$default(this, null, (Continuation)$continuation, 1, null);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl33
            }
            case 2: {
                plan = (SolutionUpdatePlan)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                return plan;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object setSolutionUpdatePlans(@NotNull List<SolutionUpdatePlan> var1_1, @NotNull Continuation<? super List<SolutionUpdatePlan>> $completion) {
        if (!($completion instanceof setSolutionUpdatePlans.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ GCPAutomaticUpdateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setSolutionUpdatePlans(null, (Continuation<? super List<SolutionUpdatePlan>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = super.setSolutionUpdatePlans((List<SolutionUpdatePlan>)solutionUpdatePlans, (Continuation<? super List<SolutionUpdatePlan>>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (GCPAutomaticUpdateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                plans = (List)v0;
                $continuation.L$0 = plans;
                $continuation.label = 2;
                v1 = GCPAutomaticUpdateManager.syncBuildTriggerStatus$default(this, null, (Continuation)$continuation, 1, null);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl33
            }
            case 2: {
                plans = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                return plans;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object sync(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof sync.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ GCPAutomaticUpdateManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.sync((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_5 = this;
                $continuation.L$0 = this;
                $continuation.L$1 = var3_5;
                $continuation.label = 1;
                v0 = this.buildTopicProvider.get((Continuation<? super BuildTopicConfig>)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl25
            }
            case 1: {
                var3_5 = (GCPAutomaticUpdateManager)$continuation.L$1;
                this = (GCPAutomaticUpdateManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                topic = var3_5.getBuildTopic((BuildTopicConfig)v0);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.syncBuildTriggerStatus(topic, (Continuation<? super Unit>)$continuation);
                if (v1 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl36
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ int access$getRolloutBucketIndex(GCPAutomaticUpdateManager $this) {
        return $this.getRolloutBucketIndex();
    }

    public static final /* synthetic */ Object access$syncBuildTriggerStatus(GCPAutomaticUpdateManager $this, String topic, Continuation $completion) {
        return $this.syncBuildTriggerStatus(topic, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(GCPAutomaticUpdateManager $this) {
        return $this.clusterMetadata;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/GCPAutomaticUpdateManager$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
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
            int[] nArray = new int[BuildType.values().length];
            try {
                nArray[BuildType.UNKNOWN.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

