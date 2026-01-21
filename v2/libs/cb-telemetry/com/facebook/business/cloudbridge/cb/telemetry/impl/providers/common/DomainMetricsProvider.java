/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.DomainMetricsProvider;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudfrontCertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import io.vertx.core.json.JsonObject;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/DomainMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "tenantAwareConfigAccessor", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;", "(Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigAccessor;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class DomainMetricsProvider
implements MetricsProvider {
    @NotNull
    private final TenantAwareConfigAccessor tenantAwareConfigAccessor;

    @Inject
    public DomainMetricsProvider(@NotNull TenantAwareConfigAccessor tenantAwareConfigAccessor) {
        Intrinsics.checkNotNullParameter((Object)tenantAwareConfigAccessor, (String)"tenantAwareConfigAccessor");
        this.tenantAwareConfigAccessor = tenantAwareConfigAccessor;
    }

    @NotNull
    public String getName() {
        return "domain_detail";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DomainMetricsProvider this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetrics((Continuation<? super JsonObject>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantAwareConfigAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (DomainMetricsProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                domainConfig = (DomainConfig)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = domainConfig;
                $continuation.label = 2;
                v1 = this.tenantAwareConfigAccessor.readConfigFast(Reflection.getOrCreateKotlinClass(CloudfrontCertificateConfig.class), (Continuation)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl35
            }
            case 2: {
                domainConfig = (DomainConfig)$continuation.L$1;
                this = (DomainMetricsProvider)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                cloudfrontConfig = (CloudfrontCertificateConfig)v1;
                var4_7 = new Pair[]{TuplesKt.to((Object)"primary_domain_name", (Object)domainConfig.getPrimaryDomainName()), TuplesKt.to((Object)"fallback_domain_name", (Object)domainConfig.getFallbackDomainName()), TuplesKt.to((Object)"domain_manage_status", (Object)domainConfig.getDomainManageStatus()), TuplesKt.to((Object)"domain_setup_option", (Object)domainConfig.getDomainSetUpOption()), TuplesKt.to((Object)"hub_primary_domain", (Object)domainConfig.getHubPrimaryDomainName()), TuplesKt.to((Object)"hub_fallback_domain", (Object)domainConfig.getHubDomainName()), TuplesKt.to((Object)"cloudfront_domain_status", (Object)domainConfig.getCloudfrontDomainManageStatus()), TuplesKt.to((Object)"event_manager_ob_created", (Object)Boxing.boxBoolean((boolean)domainConfig.getEmOBCreated())), TuplesKt.to((Object)"cloudfront_cdn_enabled", (Object)Boxing.boxBoolean((boolean)cloudfrontConfig.getCdnEnabled()))};
                return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)this.getName(), (Object)MapsKt.mapOf((Pair[])var4_7))));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

