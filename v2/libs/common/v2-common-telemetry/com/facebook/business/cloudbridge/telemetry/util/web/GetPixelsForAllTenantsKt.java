/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.telemetry.util.web;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.telemetry.util.web.GetPixelsForAllTenantsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0086@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"}, d2={"getPixelsForAllTenants", "", "", "tenantIds", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "(Ljava/util/List;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\ngetPixelsForAllTenants.kt\nKotlin\n*S Kotlin\n*F\n+ 1 getPixelsForAllTenants.kt\ncom/facebook/business/cloudbridge/telemetry/util/web/GetPixelsForAllTenantsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,11:1\n1368#2:12\n1454#2,5:13\n*S KotlinDebug\n*F\n+ 1 getPixelsForAllTenants.kt\ncom/facebook/business/cloudbridge/telemetry/util/web/GetPixelsForAllTenantsKt\n*L\n9#1:12\n9#1:13,5\n*E\n"})
public final class GetPixelsForAllTenantsKt {
    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final Object getPixelsForAllTenants(@NotNull List<String> var0, @NotNull DataSourceDbDaoCacheWrapper var1_1, @NotNull Continuation<? super List<String>> $completion) {
        if (!($completion instanceof getPixelsForAllTenants.1)) ** GOTO lbl-1000
        var13_3 = $completion;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return GetPixelsForAllTenantsKt.getPixelsForAllTenants(null, null, (Continuation<? super List<String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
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
                    $i$a$-flatMap-GetPixelsForAllTenantsKt$getPixelsForAllTenants$2 = false;
                    $continuation.L$0 = dataSourceDbDao;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var8_11;
                    $continuation.label = 1;
                    v0 = dataSourceDbDao.getAllSourceIdsByTenantId(tenantId, (Continuation)$continuation);
                    if (v0 == var14_5) {
                        return var14_5;
                    }
                    ** GOTO lbl40
                }
                break;
            }
            case 1: {
                $i$f$flatMap = false;
                $i$f$flatMapTo = false;
                $i$a$-flatMap-GetPixelsForAllTenantsKt$getPixelsForAllTenants$2 = false;
                var8_11 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                dataSourceDbDao = (DataSourceDbDaoCacheWrapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl40:
                // 2 sources

                list$iv$iv = (List)v0;
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
                ** GOTO lbl18
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

