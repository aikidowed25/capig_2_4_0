/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HostMetaData
 *  com.facebook.business.cloudbridge.telemetry.util.web.GetBusinessIdsForAllTenantsKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.clienttype;

import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.web.clienttype.ClientTypeCalculatorRouteHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HostMetaData;
import com.facebook.business.cloudbridge.telemetry.util.web.GetBusinessIdsForAllTenantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000fH\u0094@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/clienttype/ClientTypeCalculatorRouteHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;", "(Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;)V", "isPossiblyAgency", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nClientTypeCalculatorRouteHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClientTypeCalculatorRouteHandler.kt\ncom/facebook/business/cloudbridge/hub/web/clienttype/ClientTypeCalculatorRouteHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1557#2:50\n1628#2,3:51\n1368#2:54\n1454#2,5:55\n*S KotlinDebug\n*F\n+ 1 ClientTypeCalculatorRouteHandler.kt\ncom/facebook/business/cloudbridge/hub/web/clienttype/ClientTypeCalculatorRouteHandler\n*L\n40#1:50\n40#1:51,3\n44#1:54\n44#1:55,5\n*E\n"})
public final class ClientTypeCalculatorRouteHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDao;
    @NotNull
    private final DataDestinationDbDaoCacheWrapper dataDestinationDbDao;
    private static final int TENANT_MIN_THRESHOLD = 5;
    private static final int BUSINESS_MIN_THRESHOLD = 3;
    private static final int PIXELS_MIN_THRESHOLD = 6;

    @Inject
    public ClientTypeCalculatorRouteHandler(@NotNull TenantDbDao tenantDbDao, @NotNull ConfigDao configDao, @NotNull DataSourceDbDaoCacheWrapper dataSourceDbDao, @NotNull DataDestinationDbDaoCacheWrapper dataDestinationDbDao) {
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        super("Scheduler_Task_ClientTypeCalculator");
        this.tenantDbDao = tenantDbDao;
        this.configDao = configDao;
        this.dataSourceDbDao = dataSourceDbDao;
        this.dataDestinationDbDao = dataDestinationDbDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ ClientTypeCalculatorRouteHandler this$0;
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
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.isPossiblyAgency((Continuation<? super Boolean>)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ClientTypeCalculatorRouteHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                possiblyAgencySetup = (Boolean)v0;
                $continuation.L$0 = null;
                $continuation.Z$0 = possiblyAgencySetup;
                $continuation.label = 2;
                v1 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(HostMetaData.class), (Function1)new Function1<HostMetaData, HostMetaData>(possiblyAgencySetup != false){
                    final /* synthetic */ boolean $possiblyAgencySetup;
                    {
                        this.$possiblyAgencySetup = $possiblyAgencySetup;
                        super(1);
                    }

                    public final HostMetaData invoke(HostMetaData config) {
                        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                        return HostMetaData.copy$default((HostMetaData)config, null, (boolean)false, (boolean)this.$possiblyAgencySetup, (boolean)false, (boolean)false, (int)27, null);
                    }
                }, (Continuation)$continuation);
                if (v1 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl34
            }
            case 2: {
                possiblyAgencySetup = $continuation.Z$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, String.valueOf(possiblyAgencySetup != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object isPossiblyAgency(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isPossiblyAgency.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ ClientTypeCalculatorRouteHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ClientTypeCalculatorRouteHandler.access$isPossiblyAgency(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var19_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getTotalCount(null, (Continuation)$continuation);
                if (v0 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ClientTypeCalculatorRouteHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((tenantCount = ((Number)v0).longValue()) >= 5L) {
                    return Boxing.boxBoolean((boolean)true);
                }
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.tenantDbDao.getAllFast((Continuation)$continuation);
                if (v1 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl34
            }
            case 2: {
                this = (ClientTypeCalculatorRouteHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                $this$map$iv = (Iterable)v1;
                $i$f$map = false;
                var7_10 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var12_18 = (Tenant)item$iv$iv;
                    var16_21 = destination$iv$iv;
                    $i$a$-map-ClientTypeCalculatorRouteHandler$isPossiblyAgency$tenantIds$1 = false;
                    var16_21.add(t.getId());
                }
                tenantIds = (List)destination$iv$iv;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantIds;
                $continuation.label = 3;
                v2 = GetBusinessIdsForAllTenantsKt.getBusinessIdsForAllTenants((List)tenantIds, (DataDestinationDbDaoCacheWrapper)this.dataDestinationDbDao, (Continuation)$continuation);
                if (v2 == var19_4) {
                    return var19_4;
                }
                ** GOTO lbl59
            }
            case 3: {
                tenantIds = (List)$continuation.L$1;
                this = (ClientTypeCalculatorRouteHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl59:
                // 2 sources

                if ((bizIdCount = ((Collection)CollectionsKt.distinct((Iterable)((Iterable)v2))).size()) >= 3) {
                    return Boxing.boxBoolean((boolean)true);
                }
                $this$flatMap$iv = tenantIds;
                $i$f$flatMap = false;
                $i$f$mapTo = $this$flatMap$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$flatMapTo = false;
                var12_18 = $this$flatMapTo$iv$iv.iterator();
lbl67:
                // 2 sources

                while (var12_18.hasNext()) {
                    element$iv$iv = var12_18.next();
                    tenantId = (String)element$iv$iv;
                    $i$a$-flatMap-ClientTypeCalculatorRouteHandler$isPossiblyAgency$pixelIds$1 = false;
                    Intrinsics.checkNotNull((Object)tenantId);
                    $continuation.L$0 = this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var12_18;
                    $continuation.label = 4;
                    v3 = this.dataSourceDbDao.getAllSourceIdsByTenantId(tenantId, (Continuation)$continuation);
                    if (v3 == var19_4) {
                        return var19_4;
                    }
                    ** GOTO lbl90
                }
                break;
            }
            case 4: {
                $i$f$flatMap = false;
                $i$f$flatMapTo = false;
                $i$a$-flatMap-ClientTypeCalculatorRouteHandler$isPossiblyAgency$pixelIds$1 = false;
                var12_18 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (ClientTypeCalculatorRouteHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl90:
                // 2 sources

                list$iv$iv = (List)v3;
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                ** GOTO lbl67
            }
        }
        pixelIds = (List)destination$iv$iv;
        return Boxing.boxBoolean((boolean)(pixelIds.size() > 6));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$isPossiblyAgency(ClientTypeCalculatorRouteHandler $this, Continuation $completion) {
        return $this.isPossiblyAgency((Continuation<? super Boolean>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/clienttype/ClientTypeCalculatorRouteHandler$Companion;", "", "()V", "BUSINESS_MIN_THRESHOLD", "", "PIXELS_MIN_THRESHOLD", "TENANT_MIN_THRESHOLD", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

