/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HostMetaData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HostMetaData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0082@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PartnerAgentService;", "", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "getNormalizedPartnerName", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartnerAgent", "signals.cloudbridge.v2.pipeline.sinks.capi-sink.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPartnerAgentService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartnerAgentService.kt\ncom/meta/business/cloudbridge/service/pipeline/PartnerAgentService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n774#2:48\n865#2,2:49\n1#3:51\n*S KotlinDebug\n*F\n+ 1 PartnerAgentService.kt\ncom/meta/business/cloudbridge/service/pipeline/PartnerAgentService\n*L\n22#1:48\n22#1:49,2\n*E\n"})
public final class PartnerAgentService {
    @NotNull
    private final TenantAwareConfigAccessor configAccessor;
    @NotNull
    private final ClusterMetadata clusterMetadata;

    @Inject
    public PartnerAgentService(@NotNull TenantAwareConfigAccessor configAccessor, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.configAccessor = configAccessor;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getNormalizedPartnerName(Continuation<? super String> $completion) {
        if (!($completion instanceof getNormalizedPartnerName.1)) ** GOTO lbl-1000
        var12_2 = $completion;
        if ((var12_2.label & -2147483648) != 0) {
            var12_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PartnerAgentService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PartnerAgentService.access$getNormalizedPartnerName(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var13_4) {
                    return var13_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                var2_5 = new String[]{" "};
                $this$filter$iv = StringsKt.split$default((CharSequence)((PartnerConfig)v0).getPartnerName(), (String[])var2_5, (boolean)false, (int)0, (int)6, null);
                $i$f$filter = false;
                var4_7 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (String)element$iv$iv;
                    $i$a$-filter-PartnerAgentService$getNormalizedPartnerName$2 = false;
                    v1 = ((CharSequence)it).length() > 0;
                    if (!v1) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                return CollectionsKt.joinToString$default((Iterable)((List)destination$iv$iv), (CharSequence)"_", null, null, (int)0, null, null, (int)62, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getPartnerAgent(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getPartnerAgent.1)) ** GOTO lbl-1000
        var11_2 = $completion;
        if ((var11_2.label & -2147483648) != 0) {
            var11_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerAgentService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPartnerAgent((Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(HostMetaData.class), (Continuation)$continuation);
                if (v0 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (PartnerAgentService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                isAgency = ((HostMetaData)v0).isAgencySetup();
                $this$getPartnerAgent_u24lambda_u241 = var4_6 = new StringBuilder();
                $i$a$-apply-PartnerAgentService$getPartnerAgent$partnerName$1 = false;
                if (isAgency) {
                    $this$getPartnerAgent_u24lambda_u241.append("mt_");
                }
                var9_10 = var4_6;
                $continuation.L$0 = this;
                $continuation.L$1 = var9_10;
                $continuation.label = 2;
                v1 = this.getNormalizedPartnerName((Continuation<? super String>)$continuation);
                if (v1 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl41
            }
            case 2: {
                var9_10 = (StringBuilder)$continuation.L$1;
                this = (PartnerAgentService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                partnerName = var9_10.append((String)v1);
                $this$getPartnerAgent_u24lambda_u242 = $this$getPartnerAgent_u24lambda_u241 = new StringBuilder();
                $i$a$-apply-PartnerAgentService$getPartnerAgent$extraInfo$1 = false;
                if (this.clusterMetadata.getClusterType() != ClusterType.UNKNOWN) {
                    $this$getPartnerAgent_u24lambda_u242.append(this.clusterMetadata.getClusterType().getValue());
                }
                extraInfo = $this$getPartnerAgent_u24lambda_u241;
                $this$getPartnerAgent_u24lambda_u243 = var6_9 = new StringBuilder().append("capig");
                $i$a$-apply-PartnerAgentService$getPartnerAgent$agent$1 = false;
                Intrinsics.checkNotNull((Object)partnerName);
                if (((CharSequence)partnerName).length() > 0) {
                    $this$getPartnerAgent_u24lambda_u243.append((CharSequence)partnerName);
                }
                $this$getPartnerAgent_u24lambda_u244 = var6_9;
                $i$a$-apply-PartnerAgentService$getPartnerAgent$agent$2 = false;
                $this$getPartnerAgent_u24lambda_u244.append("-" + this.clusterMetadata.getAppVersion());
                $this$getPartnerAgent_u24lambda_u245 = var6_9;
                $i$a$-apply-PartnerAgentService$getPartnerAgent$agent$3 = false;
                if (((CharSequence)extraInfo).length() > 0) {
                    $this$getPartnerAgent_u24lambda_u245.append(" (").append((CharSequence)extraInfo).append(")");
                }
                agent = var6_9;
                v2 = agent.toString();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"toString(...)");
                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getNormalizedPartnerName(PartnerAgentService $this, Continuation $completion) {
        return $this.getNormalizedPartnerName((Continuation<? super String>)$completion);
    }
}

