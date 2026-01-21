/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry.util.web;

import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.telemetry.util.web.GetBusinessIdsForAllTenantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"}, d2={"getBusinessIdsForAllTenants", "", "", "tenantIds", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDaoCacheWrapper;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\ngetBusinessIdsForAllTenants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 getBusinessIdsForAllTenants.kt\ncom/facebook/business/cloudbridge/telemetry/util/web/GetBusinessIdsForAllTenantsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1368#2:27\n1454#2,2:28\n1611#2,9:30\n1863#2:39\n1864#2:41\n1620#2:42\n1456#2,3:43\n1#3:40\n*S KotlinDebug\n*F\n+ 1 getBusinessIdsForAllTenants.kt\ncom/facebook/business/cloudbridge/telemetry/util/web/GetBusinessIdsForAllTenantsKt\n*L\n12#1:27\n12#1:28,2\n14#1:30,9\n14#1:39\n14#1:41\n14#1:42\n12#1:43,3\n14#1:40\n*E\n"})
public final class GetBusinessIdsForAllTenantsKt {
    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final Object getBusinessIdsForAllTenants(@NotNull List<String> var0, @NotNull DataDestinationDbDaoCacheWrapper var1_1, @NotNull Continuation<? super List<String>> $completion) {
        block11: {
            if (!($completion instanceof getBusinessIdsForAllTenants.1)) ** GOTO lbl-1000
            var32_3 = $completion;
            if ((var32_3.label & -2147483648) != 0) {
                var32_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl($completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    /* synthetic */ Object result;
                    int label;

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return GetBusinessIdsForAllTenantsKt.getBusinessIdsForAllTenants(null, null, (Continuation<? super List<String>>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var33_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$flatMap$iv = tenantIds;
                    $i$f$flatMap = false;
                    var5_8 = $this$flatMap$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$flatMapTo = false;
                    var8_11 = $this$flatMapTo$iv$iv.iterator();
lbl18:
                    // 2 sources

                    while (var8_11.hasNext()) {
                        element$iv$iv = var8_11.next();
                        tenantId = (String)element$iv$iv;
                        $i$a$-flatMap-GetBusinessIdsForAllTenantsKt$getBusinessIdsForAllTenants$2 = false;
                        $continuation.L$0 = dataDestinationDbDao;
                        $continuation.L$1 = destination$iv$iv;
                        $continuation.L$2 = var8_11;
                        $continuation.L$3 = tenantId;
                        $continuation.L$4 = null;
                        $continuation.L$5 = null;
                        $continuation.label = 1;
                        v0 = dataDestinationDbDao.getAllDestinationsIdsByTenantId(tenantId, (Continuation)$continuation);
                        if (v0 == var33_5) {
                            return var33_5;
                        }
                        ** GOTO lbl44
                    }
                    break block11;
                }
                case 1: {
                    $i$f$flatMap = false;
                    $i$f$flatMapTo = false;
                    $i$a$-flatMap-GetBusinessIdsForAllTenantsKt$getBusinessIdsForAllTenants$2 = false;
                    tenantId = (String)$continuation.L$3;
                    var8_11 = (Iterator)$continuation.L$2;
                    destination$iv$iv = (Collection)$continuation.L$1;
                    dataDestinationDbDao = (DataDestinationDbDaoCacheWrapper)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl44:
                    // 2 sources

                    destinationIds = (List)v0;
                    $this$mapNotNull$iv = destinationIds;
                    $i$f$mapNotNull = false;
                    var15_18 = $this$mapNotNull$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$mapNotNullTo = false;
                    $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                    $i$f$forEach = false;
                    var20_23 = $this$forEach$iv$iv$iv.iterator();
lbl53:
                    // 3 sources

                    while (var20_23.hasNext()) {
                        element$iv$iv = element$iv$iv$iv = var20_23.next();
                        $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                        dd = (String)element$iv$iv;
                        $i$a$-mapNotNull-GetBusinessIdsForAllTenantsKt$getBusinessIdsForAllTenants$2$1 = false;
                        $continuation.L$0 = dataDestinationDbDao;
                        $continuation.L$1 = destination$iv$iv;
                        $continuation.L$2 = var8_11;
                        $continuation.L$3 = tenantId;
                        $continuation.L$4 = destination$iv$iv;
                        $continuation.L$5 = var20_23;
                        $continuation.label = 2;
                        v1 = dataDestinationDbDao.getById(tenantId, dd, (Continuation)$continuation);
                        if (v1 == var33_5) {
                            return var33_5;
                        }
                        ** GOTO lbl87
                    }
                    break;
                }
                case 2: {
                    $i$f$flatMap = false;
                    $i$f$flatMapTo = false;
                    $i$a$-flatMap-GetBusinessIdsForAllTenantsKt$getBusinessIdsForAllTenants$2 = false;
                    $i$f$mapNotNull = false;
                    $i$f$mapNotNullTo = false;
                    $i$f$forEach = false;
                    $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv = false;
                    $i$a$-mapNotNull-GetBusinessIdsForAllTenantsKt$getBusinessIdsForAllTenants$2$1 = false;
                    var20_23 = (Iterator<T>)$continuation.L$5;
                    destination$iv$iv = (Collection)$continuation.L$4;
                    tenantId = (String)$continuation.L$3;
                    var8_11 = (Iterator)$continuation.L$2;
                    destination$iv$iv = (Collection)$continuation.L$1;
                    dataDestinationDbDao = (DataDestinationDbDaoCacheWrapper)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl87:
                    // 2 sources

                    v2 = capiConfig = (destinationConfig = (DataDestinationConfig)v1) != null && (var27_30 = destinationConfig.getCustomConfigs()) != null ? (MetaCAPIConfig)ConversionKt.readConfig((Map)var27_30, (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class)) : null;
                    if ((v2 != null ? v2.getBusinessId() : null) == null) ** GOTO lbl53
                    it$iv$iv = it$iv$iv;
                    $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv = false;
                    destination$iv$iv.add(it$iv$iv);
                    ** GOTO lbl53
                }
            }
            list$iv$iv = (List)destination$iv$iv;
            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
            ** GOTO lbl18
        }
        return CollectionsKt.toList((Iterable)CollectionsKt.toSet((Iterable)((List)destination$iv$iv)));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

