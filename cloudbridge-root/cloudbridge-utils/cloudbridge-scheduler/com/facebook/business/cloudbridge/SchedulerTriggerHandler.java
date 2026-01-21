/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTask
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeSchedulerConfig
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.AwaitKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.SchedulerTriggerHandler;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolution;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTask;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeSchedulerConfig;
import io.vertx.ext.web.client.WebClient;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ.\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/SchedulerTriggerHandler;", "", "clusterSecretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;)V", "webClient", "Lio/vertx/ext/web/client/WebClient;", "triggerTask", "", "app", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;", "tasks", "", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTask;", "offsetMinutes", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolution;Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerTaskEndpoint", "url", "", "endpoint", "(Ljava/lang/String;Ljava/lang/String;Lio/vertx/ext/web/client/WebClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-scheduler.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSchedulerTriggerHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SchedulerTriggerHandler.kt\ncom/facebook/business/cloudbridge/SchedulerTriggerHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,124:1\n774#2:125\n865#2,2:126\n*S KotlinDebug\n*F\n+ 1 SchedulerTriggerHandler.kt\ncom/facebook/business/cloudbridge/SchedulerTriggerHandler\n*L\n86#1:125\n86#1:126,2\n*E\n"})
public final class SchedulerTriggerHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ClusterSecretService clusterSecretService;
    @NotNull
    private final ClusterDataService clusterDataService;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final WebClientFactory webClientFactory;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final int TIMEOUT_SECONDS = 300;

    @Inject
    public SchedulerTriggerHandler(@NotNull ClusterSecretService clusterSecretService, @NotNull ClusterDataService clusterDataService, @NotNull ConfigDao configDao, @Named(value="WebClientFactory Internal") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)clusterSecretService, (String)"clusterSecretService");
        Intrinsics.checkNotNullParameter((Object)clusterDataService, (String)"clusterDataService");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        this.clusterSecretService = clusterSecretService;
        this.clusterDataService = clusterDataService;
        this.configDao = configDao;
        this.webClientFactory = webClientFactory;
        this.webClient = WebClientFactory.build$default((WebClientFactory)this.webClientFactory, null, (Function1)webClient.1.INSTANCE, (int)1, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object triggerTask(@NotNull BuiltinSolution var1_1, @NotNull List<SchedulerTask> var2_2, int var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof triggerTask.1)) ** GOTO lbl-1000
        var21_5 = $completion;
        if ((var21_5.label & -2147483648) != 0) {
            var21_5.label -= -2147483648;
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ SchedulerTriggerHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.triggerTask(null, null, 0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var22_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = app;
                $continuation.L$2 = tasks;
                $continuation.I$0 = offsetMinutes;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(EventBridgeSchedulerConfig.class), (Continuation)$continuation);
                if (v0 == var22_7) {
                    return var22_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                offsetMinutes = $continuation.I$0;
                tasks = (List)$continuation.L$2;
                app = (BuiltinSolution)$continuation.L$1;
                this = (SchedulerTriggerHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                legacySchedulerConfigurations = (EventBridgeSchedulerConfig)v0;
                var7_9 = this;
                $this$triggerTask_u24lambda_u240 = var7_9;
                $i$a$-runCatching-SchedulerTriggerHandler$triggerTask$schedulerEnabled$1 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = app;
                $continuation.L$2 = tasks;
                $continuation.L$3 = legacySchedulerConfigurations;
                $continuation.I$0 = offsetMinutes;
                $continuation.label = 2;
                v1 = $this$triggerTask_u24lambda_u240.clusterDataService.getDataValueAsBoolean("EVENT_BRIDGE_SCHEDULER_CONFIG", "SCHEDULER_ENABLED", (Continuation)$continuation);
                ** if (v1 != var22_7) goto lbl44
lbl43:
                // 1 sources

                return var22_7;
lbl44:
                // 1 sources

                ** GOTO lbl56
            }
            case 2: {
                $i$a$-runCatching-SchedulerTriggerHandler$triggerTask$schedulerEnabled$1 = false;
                offsetMinutes = $continuation.I$0;
                legacySchedulerConfigurations = (EventBridgeSchedulerConfig)$continuation.L$3;
                tasks = (List)$continuation.L$2;
                app = (BuiltinSolution)$continuation.L$1;
                this = (SchedulerTriggerHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl56:
                    // 2 sources

                    v2 = (Boolean)v1;
                    $this$triggerTask_u24lambda_u240 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)(v2 != null ? v2 : false)));
                }
                catch (Throwable $i$a$-runCatching-SchedulerTriggerHandler$triggerTask$schedulerEnabled$1) {
                    $this$triggerTask_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-SchedulerTriggerHandler$triggerTask$schedulerEnabled$1));
                }
                var7_9 = $this$triggerTask_u24lambda_u240;
                $this$triggerTask_u24lambda_u240 = Boxing.boxBoolean((boolean)legacySchedulerConfigurations.getSchedulerEnabled());
                schedulerEnabled = (Boolean)(Result.isFailure-impl((Object)var7_9) != false ? $this$triggerTask_u24lambda_u240 : var7_9);
                $this$triggerTask_u24lambda_u240 = this;
                $this$triggerTask_u24lambda_u241 = (SchedulerTriggerHandler)$this$triggerTask_u24lambda_u240;
                $i$a$-runCatching-SchedulerTriggerHandler$triggerTask$hubUrl$1 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = app;
                $continuation.L$2 = tasks;
                $continuation.L$3 = legacySchedulerConfigurations;
                $continuation.I$0 = offsetMinutes;
                $continuation.Z$0 = schedulerEnabled;
                $continuation.label = 3;
                v3 = $this$triggerTask_u24lambda_u241.clusterDataService.getDataValue("EVENT_BRIDGE_SCHEDULER_CONFIG", "HUB_SCHEDULER_SERVICE_TRIGGER_URL", (Continuation)$continuation);
                ** if (v3 != var22_7) goto lbl81
lbl80:
                // 1 sources

                return var22_7;
lbl81:
                // 1 sources

                ** GOTO lbl95
            }
            case 3: {
                $i$a$-runCatching-SchedulerTriggerHandler$triggerTask$hubUrl$1 = false;
                schedulerEnabled = $continuation.Z$0;
                offsetMinutes = $continuation.I$0;
                legacySchedulerConfigurations = (EventBridgeSchedulerConfig)$continuation.L$3;
                tasks = (List)$continuation.L$2;
                app = (BuiltinSolution)$continuation.L$1;
                this = (SchedulerTriggerHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl95:
                    // 2 sources

                    $this$triggerTask_u24lambda_u241 = Result.constructor-impl((Object)((String)v3));
                }
                catch (Throwable $i$a$-runCatching-SchedulerTriggerHandler$triggerTask$hubUrl$1) {
                    $this$triggerTask_u24lambda_u241 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-SchedulerTriggerHandler$triggerTask$hubUrl$1));
                }
                $this$triggerTask_u24lambda_u240 = $this$triggerTask_u24lambda_u241;
                $this$triggerTask_u24lambda_u241 = legacySchedulerConfigurations.getHubSchedulerServiceTriggerUrl();
                hubUrl = (String)(Result.isFailure-impl((Object)$this$triggerTask_u24lambda_u240) != false ? $this$triggerTask_u24lambda_u241 : $this$triggerTask_u24lambda_u240);
                $this$triggerTask_u24lambda_u241 = this;
                $this$triggerTask_u24lambda_u242 = (SchedulerTriggerHandler)$this$triggerTask_u24lambda_u241;
                $i$a$-runCatching-SchedulerTriggerHandler$triggerTask$capigUrl$1 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = app;
                $continuation.L$2 = tasks;
                $continuation.L$3 = legacySchedulerConfigurations;
                $continuation.L$4 = hubUrl;
                $continuation.I$0 = offsetMinutes;
                $continuation.Z$0 = schedulerEnabled;
                $continuation.label = 4;
                v4 = $this$triggerTask_u24lambda_u242.clusterDataService.getDataValue("EVENT_BRIDGE_SCHEDULER_CONFIG", "CAPIG_SCHEDULER_SERVICE_TRIGGER_URL", (Continuation)$continuation);
                ** if (v4 != var22_7) goto lbl120
lbl119:
                // 1 sources

                return var22_7;
lbl120:
                // 1 sources

                ** GOTO lbl135
            }
            case 4: {
                $i$a$-runCatching-SchedulerTriggerHandler$triggerTask$capigUrl$1 = false;
                schedulerEnabled = $continuation.Z$0;
                offsetMinutes = $continuation.I$0;
                hubUrl = (String)$continuation.L$4;
                legacySchedulerConfigurations = (EventBridgeSchedulerConfig)$continuation.L$3;
                tasks = (List)$continuation.L$2;
                app = (BuiltinSolution)$continuation.L$1;
                this = (SchedulerTriggerHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl135:
                    // 2 sources

                    $this$triggerTask_u24lambda_u242 = Result.constructor-impl((Object)((String)v4));
                }
                catch (Throwable $i$a$-runCatching-SchedulerTriggerHandler$triggerTask$capigUrl$1) {
                    $this$triggerTask_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-SchedulerTriggerHandler$triggerTask$capigUrl$1));
                }
                $this$triggerTask_u24lambda_u241 = $this$triggerTask_u24lambda_u242;
                $this$triggerTask_u24lambda_u242 = legacySchedulerConfigurations.getCapigSchedulerServiceTriggerUrl();
                capigUrl = (String)(Result.isFailure-impl((Object)$this$triggerTask_u24lambda_u241) != false ? $this$triggerTask_u24lambda_u242 : $this$triggerTask_u24lambda_u241);
                if (!schedulerEnabled) break;
                $this$triggerTask_u24lambda_u242 = app;
                switch (WhenMappings.$EnumSwitchMapping$0[$this$triggerTask_u24lambda_u242.ordinal()]) {
                    case 1: {
                        v5 = hubUrl;
                        break;
                    }
                    case 2: {
                        v5 = capigUrl;
                        break;
                    }
                    default: {
                        v5 = "";
                    }
                }
                schedulerServiceUrl = v5;
                $this$filter$iv = tasks;
                $i$f$filter = false;
                var13_22 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (SchedulerTask)element$iv$iv;
                    $i$a$-filter-SchedulerTriggerHandler$triggerTask$currentTask$1 = false;
                    if (!it.getEnabled()) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                currentTask = (List)destination$iv$iv;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 5;
                v6 = CoroutineScopeKt.coroutineScope((Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends Unit>>, Object>((List<SchedulerTask>)currentTask, offsetMinutes, this, schedulerServiceUrl, null){
                    int label;
                    private /* synthetic */ Object L$0;
                    final /* synthetic */ List<SchedulerTask> $currentTask;
                    final /* synthetic */ int $offsetMinutes;
                    final /* synthetic */ SchedulerTriggerHandler this$0;
                    final /* synthetic */ String $schedulerServiceUrl;
                    {
                        this.$currentTask = $currentTask;
                        this.$offsetMinutes = $offsetMinutes;
                        this.this$0 = $receiver;
                        this.$schedulerServiceUrl = $schedulerServiceUrl;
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
                                void $this$mapTo$iv$iv;
                                ResultKt.throwOnFailure((Object)object);
                                CoroutineScope $this$coroutineScope = (CoroutineScope)this.L$0;
                                Iterable $this$map$iv = this.$currentTask;
                                int n = this.$offsetMinutes;
                                SchedulerTriggerHandler schedulerTriggerHandler = this.this$0;
                                String string = this.$schedulerServiceUrl;
                                boolean $i$f$map = false;
                                Iterable iterable = $this$map$iv;
                                Collection destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                                boolean $i$f$mapTo = false;
                                for (T item$iv$iv : $this$mapTo$iv$iv) {
                                    void task;
                                    SchedulerTask schedulerTask = (SchedulerTask)item$iv$iv;
                                    Collection collection = destination$iv$iv;
                                    boolean bl = false;
                                    collection.add(BuildersKt.async$default((CoroutineScope)$this$coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((SchedulerTask)task, n, schedulerTriggerHandler, string, null){
                                        int label;
                                        final /* synthetic */ SchedulerTask $task;
                                        final /* synthetic */ int $offsetMinutes;
                                        final /* synthetic */ SchedulerTriggerHandler this$0;
                                        final /* synthetic */ String $schedulerServiceUrl;
                                        {
                                            this.$task = $task;
                                            this.$offsetMinutes = $offsetMinutes;
                                            this.this$0 = $receiver;
                                            this.$schedulerServiceUrl = $schedulerServiceUrl;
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
                                                    if (!SchedulerTask.shouldTrigger$default((SchedulerTask)this.$task, (int)this.$offsetMinutes, null, (int)2, null)) return Unit.INSTANCE;
                                                    SchedulerTriggerHandler.access$getLogger$cp().info((Function0)new Function0<Object>(this.$task){
                                                        final /* synthetic */ SchedulerTask $task;
                                                        {
                                                            this.$task = $task;
                                                            super(0);
                                                        }

                                                        public final Object invoke() {
                                                            return "Routing task: " + this.$task.getName();
                                                        }
                                                    });
                                                    this.label = 1;
                                                    Object object3 = SchedulerTriggerHandler.triggerTaskEndpoint$default(this.this$0, this.$schedulerServiceUrl, this.$task.getEndpoint(), null, (Continuation)this, 4, null);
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
                                    }), (int)3, null));
                                }
                                this.label = 1;
                                Object object3 = AwaitKt.awaitAll((Collection)((List)destination$iv$iv), (Continuation)((Continuation)this));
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

                    public final Object invoke(CoroutineScope p1, Continuation<? super List<Unit>> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v6 == var22_7) {
                    return var22_7;
                }
                ** GOTO lbl181
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl181:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object triggerTask$default(SchedulerTriggerHandler schedulerTriggerHandler, BuiltinSolution builtinSolution, List list, int n, Continuation continuation, int n2, Object object) {
        if ((n2 & 4) != 0) {
            n = 0;
        }
        return schedulerTriggerHandler.triggerTask(builtinSolution, list, n, (Continuation<? super Unit>)continuation);
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object triggerTaskEndpoint(@NotNull String var1_1, @NotNull String var2_2, @NotNull WebClient var3_3, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[CASE], 5[SWITCH]], but top level block is 2[TRYBLOCK]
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

    public static /* synthetic */ Object triggerTaskEndpoint$default(SchedulerTriggerHandler schedulerTriggerHandler, String string, String string2, WebClient webClient2, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            webClient2 = schedulerTriggerHandler.webClient;
        }
        return schedulerTriggerHandler.triggerTaskEndpoint(string, string2, webClient2, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/SchedulerTriggerHandler$Companion;", "", "()V", "TIMEOUT_SECONDS", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-scheduler.jar-java17"})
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
            int[] nArray = new int[BuiltinSolution.values().length];
            try {
                nArray[BuiltinSolution.HUB.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[BuiltinSolution.CAPIG.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

