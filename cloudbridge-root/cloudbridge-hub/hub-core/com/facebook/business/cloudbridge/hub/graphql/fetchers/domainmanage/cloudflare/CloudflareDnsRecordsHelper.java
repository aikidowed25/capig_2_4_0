/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsHelper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareDnsParameters;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CertificateConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsHelper;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "getParameters", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareDnsParameters;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareDnsRecordsHelper {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ClusterMetadata clusterMetadata;

    @Inject
    public CloudflareDnsRecordsHelper(@NotNull ConfigDao configDao, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.configDao = configDao;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getParameters(@NotNull Continuation<? super CloudflareDnsParameters> $completion) {
        if (!($completion instanceof getParameters.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareDnsRecordsHelper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getParameters((Continuation<? super CloudflareDnsParameters>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CloudflareDnsRecordsHelper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                token = cloudflareConfig.getToken();
                zoneId = cloudflareConfig.getZoneId();
                loadBalancerUrl = "";
                recordType = "";
                clusterType = this.clusterMetadata.getClusterType();
                if (clusterType != ClusterType.AWS_EKS) ** GOTO lbl43
                $continuation.L$0 = token;
                $continuation.L$1 = zoneId;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CertificateConfig.class), (Continuation)$continuation);
                if (v1 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl41
            }
            case 2: {
                zoneId = (String)$continuation.L$1;
                token = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                loadBalancerUrl = ((CertificateConfig)v1).getAlbUrl();
                recordType = "CNAME";
lbl43:
                // 2 sources

                return new CloudflareDnsParameters(token, zoneId, loadBalancerUrl, recordType, null, 16, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

