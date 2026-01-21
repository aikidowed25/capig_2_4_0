/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.daos.interfaces.AudienceDao
 *  com.facebook.business.audience.daos.interfaces.AudienceStoreDao
 *  com.facebook.business.audience.dos.AudienceStoreDO
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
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
package com.facebook.business.cloudbridge.capig.controlplane.web.audience;

import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.audience.daos.interfaces.AudienceStoreDao;
import com.facebook.business.audience.dos.AudienceStoreDO;
import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceAggregationHandler;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0094@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceAggregationHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "audienceStoreDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceStoreDao;", "audienceDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceDao;", "(Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/audience/daos/interfaces/AudienceStoreDao;Lcom/facebook/business/audience/daos/interfaces/AudienceDao;)V", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCustomAudienceAggregationHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAudienceAggregationHandler.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceAggregationHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,36:1\n1863#2:37\n1863#2:38\n1864#2:40\n1864#2:41\n1#3:39\n*S KotlinDebug\n*F\n+ 1 CustomAudienceAggregationHandler.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceAggregationHandler\n*L\n27#1:37\n28#1:38\n28#1:40\n27#1:41\n*E\n"})
public final class CustomAudienceAggregationHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final AudienceStoreDao audienceStoreDao;
    @NotNull
    private final AudienceDao audienceDao;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CustomAudienceAggregationHandler(@NotNull TenantDbDao tenantDbDao, @NotNull AudienceStoreDao audienceStoreDao, @NotNull AudienceDao audienceDao) {
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)audienceStoreDao, (String)"audienceStoreDao");
        Intrinsics.checkNotNullParameter((Object)audienceDao, (String)"audienceDao");
        super("Scheduler_Task_CustomAudienceAggregation");
        this.tenantDbDao = tenantDbDao;
        this.audienceStoreDao = audienceStoreDao;
        this.audienceDao = audienceDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        block10: {
            if (!($completion instanceof run.1)) ** GOTO lbl-1000
            var18_2 = $completion;
            if ((var18_2.label & -2147483648) != 0) {
                var18_2.label -= -2147483648;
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
                    final /* synthetic */ CustomAudienceAggregationHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.run((Continuation<? super SchedulerTaskResult>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var19_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            block0 : switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    CustomAudienceAggregationHandler.logger.info((Function0)run.2.INSTANCE);
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = this.tenantDbDao.getAllTenantIds((Continuation)$continuation);
                    if (v0 == var19_4) {
                        return var19_4;
                    }
                    ** GOTO lbl23
                }
                case 1: {
                    this = (CustomAudienceAggregationHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl23:
                    // 2 sources

                    $this$forEach$iv = (Iterable)v0;
                    $i$f$forEach = false;
                    var4_7 = $this$forEach$iv.iterator();
                    while (var4_7.hasNext()) {
                        element$iv = var4_7.next();
                        tenantId = (String)element$iv;
                        $i$a$-forEach-CustomAudienceAggregationHandler$run$3 = false;
                        $this$forEach$iv = this.audienceStoreDao.findAllByTenantId(tenantId);
                        $i$f$forEach = false;
                        var10_13 = $this$forEach$iv.iterator();
lbl33:
                        // 4 sources

                        while (var10_13.hasNext()) {
                            element$iv = var10_13.next();
                            store = (AudienceStoreDO)element$iv;
                            $i$a$-forEach-CustomAudienceAggregationHandler$run$3$1 = false;
                            if (store.getId() == null) break block0;
                            storeId = var14_17;
                            $i$a$-also-CustomAudienceAggregationHandler$run$3$1$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = var4_7;
                            $continuation.L$2 = tenantId;
                            $continuation.L$3 = var10_13;
                            $continuation.L$4 = var14_17;
                            $continuation.label = 2;
                            v1 = this.audienceDao.aggregateAudienceData(tenantId, storeId, (Continuation)$continuation);
                            if (v1 != var19_4) continue;
                            return var19_4;
                        }
                    }
                    break block10;
                }
                case 2: {
                    $i$f$forEach = false;
                    $i$a$-forEach-CustomAudienceAggregationHandler$run$3 = false;
                    $i$f$forEach = false;
                    $i$a$-forEach-CustomAudienceAggregationHandler$run$3$1 = false;
                    $i$a$-also-CustomAudienceAggregationHandler$run$3$1$1 = false;
                    var14_17 = (String)$continuation.L$4;
                    var10_13 = (Iterator<T>)$continuation.L$3;
                    tenantId = (String)$continuation.L$2;
                    var4_7 = (Iterator)$continuation.L$1;
                    this = (CustomAudienceAggregationHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                    ** GOTO lbl33
                }
            }
            ** GOTO lbl33
        }
        return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/audience/CustomAudienceAggregationHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

