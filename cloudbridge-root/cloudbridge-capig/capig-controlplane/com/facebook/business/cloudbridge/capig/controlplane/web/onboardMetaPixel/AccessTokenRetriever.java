/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.onboardMetaPixel;

import com.facebook.business.cloudbridge.capig.controlplane.web.onboardMetaPixel.AccessTokenRetriever;
import com.facebook.business.cloudbridge.capig.controlplane.web.onboardMetaPixel.TenantIdAndAccessToken;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0086@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/onboardMetaPixel/AccessTokenRetriever;", "", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "(Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;)V", "getTenantIdAndAccessToken", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/onboardMetaPixel/TenantIdAndAccessToken;", "businessId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAccessTokenRetriever.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessTokenRetriever.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/onboardMetaPixel/AccessTokenRetriever\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,61:1\n1863#2:62\n1863#2,2:63\n1864#2:65\n*S KotlinDebug\n*F\n+ 1 AccessTokenRetriever.kt\ncom/facebook/business/cloudbridge/capig/controlplane/web/onboardMetaPixel/AccessTokenRetriever\n*L\n37#1:62\n38#1:63,2\n37#1:65\n*E\n"})
public final class AccessTokenRetriever {
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;

    @Inject
    public AccessTokenRetriever(@NotNull TenantDbDao tenantDbDao, @NotNull DataDestinationDbDao dataDestinationDbDao) {
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        this.tenantDbDao = tenantDbDao;
        this.dataDestinationDbDao = dataDestinationDbDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getTenantIdAndAccessToken(@NotNull String var1_1, @NotNull Continuation<? super TenantIdAndAccessToken> $completion) {
        if (!($completion instanceof getTenantIdAndAccessToken.1)) ** GOTO lbl-1000
        var24_3 = $completion;
        if ((var24_3.label & -2147483648) != 0) {
            var24_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ AccessTokenRetriever this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getTenantIdAndAccessToken(null, (Continuation<? super TenantIdAndAccessToken>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var25_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = businessId;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAllTenantIds((Continuation)$continuation);
                if (v0 == var25_5) {
                    return var25_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                businessId = (String)$continuation.L$1;
                this = (AccessTokenRetriever)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                tenantIds = (List)v0;
                $this$forEach$iv = tenantIds;
                $i$f$forEach = false;
                var6_9 = $this$forEach$iv.iterator();
lbl28:
                // 2 sources

                while (var6_9.hasNext()) {
                    element$iv = var6_9.next();
                    tenantId = (String)element$iv;
                    $i$a$-forEach-AccessTokenRetriever$getTenantIdAndAccessToken$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = businessId;
                    $continuation.L$2 = var6_9;
                    $continuation.L$3 = tenantId;
                    $continuation.label = 2;
                    v1 = this.dataDestinationDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                    if (v1 == var25_5) {
                        return var25_5;
                    }
                    ** GOTO lbl51
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-AccessTokenRetriever$getTenantIdAndAccessToken$2 = false;
                tenantId = (String)$continuation.L$3;
                var6_9 = (Iterator<T>)$continuation.L$2;
                businessId = (String)$continuation.L$1;
                this = (AccessTokenRetriever)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl51:
                // 2 sources

                $this$forEach$iv = (Iterable)v1;
                $i$f$forEach = false;
                for (T element$iv : $this$forEach$iv) {
                    destConfig = (DataDestinationConfig)element$iv;
                    $i$a$-forEach-AccessTokenRetriever$getTenantIdAndAccessToken$2$1 = false;
                    var16_19 = (MetaCAPIConfig)ConversionKt.readConfig((Map)destConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                    if (var16_19 == null) continue;
                    capiConfig = var16_19;
                    $i$a$-let-AccessTokenRetriever$getTenantIdAndAccessToken$2$1$1 = false;
                    if (capiConfig.getBusinessId() == null) continue;
                    $i$a$-let-AccessTokenRetriever$getTenantIdAndAccessToken$2$1$1$1 = false;
                    if (!Intrinsics.areEqual((Object)onboardedBusinessId, (Object)businessId)) continue;
                    v2 = capiConfig.getAccessToken();
                    if (v2 == null) continue;
                    accessToken = v2;
                    $i$a$-let-AccessTokenRetriever$getTenantIdAndAccessToken$2$1$1$1$1 = false;
                    return new TenantIdAndAccessToken(tenantId, accessToken);
                }
                ** GOTO lbl28
            }
        }
        return null;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

