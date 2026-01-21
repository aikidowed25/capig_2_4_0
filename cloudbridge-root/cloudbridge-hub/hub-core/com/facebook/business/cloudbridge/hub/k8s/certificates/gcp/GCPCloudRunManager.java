/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.google.api.gax.rpc.ApiException
 *  com.google.cloud.run.v2.Service
 *  com.google.cloud.run.v2.ServiceName
 *  com.google.cloud.run.v2.ServicesClient
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates.gcp;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.k8s.certificates.gcp.GCPCloudRunManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.run.v2.Service;
import com.google.cloud.run.v2.ServiceName;
import com.google.cloud.run.v2.ServicesClient;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCloudRunManager;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "cloudRunServiceClient", "Lcom/google/cloud/run/v2/ServicesClient;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/google/cloud/run/v2/ServicesClient;)V", "getCloudRunDomain", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFallbackDomain", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class GCPCloudRunManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final ServicesClient cloudRunServiceClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GCPCloudRunManager(@NotNull ConfigDao configDao, @NotNull ClusterMetadata clusterMetadata, @NotNull TenantDbDao tenantDbDao, @Named(value="CloudRunServiceClient") @NotNull ServicesClient cloudRunServiceClient) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)cloudRunServiceClient, (String)"cloudRunServiceClient");
        this.configDao = configDao;
        this.clusterMetadata = clusterMetadata;
        this.tenantDbDao = tenantDbDao;
        this.cloudRunServiceClient = cloudRunServiceClient;
    }

    @Nullable
    public final Object getCloudRunDomain(@NotNull Continuation<? super String> $completion) {
        String serviceName = StringsKt.removeSuffix((String)this.clusterMetadata.getClusterName(), (CharSequence)"-cluster");
        ServiceName serviceName2 = ServiceName.of((String)this.clusterMetadata.getProjectID(), (String)this.clusterMetadata.getClusterRegion(), (String)serviceName);
        Intrinsics.checkNotNullExpressionValue((Object)serviceName2, (String)"of(...)");
        ServiceName serviceNameRequest = serviceName2;
        String serviceUri = "";
        try {
            Service service = this.cloudRunServiceClient.getService(serviceNameRequest);
            logger.info("Found Cloud Run Service Name: " + service.getName());
            logger.info("Found Cloud Run Service URI: " + service.getUri());
            String string = service.getUri();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getUri(...)");
            serviceUri = StringsKt.removePrefix((String)string, (CharSequence)"https://");
        }
        catch (ApiException e) {
            logger.info("Cloud Run Service URI Not Found ", (Throwable)e);
        }
        return serviceUri;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateFallbackDomain(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateFallbackDomain.1)) ** GOTO lbl-1000
        var9_2 = $completion;
        if ((var9_2.label & -2147483648) != 0) {
            var9_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ GCPCloudRunManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateFallbackDomain((Continuation<? super Unit>)((Continuation)this));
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
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (GCPCloudRunManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(currentTemporaryDomain = ((DomainConfig)v0).getFallbackDomainName())) == false) {
                    return Unit.INSTANCE;
                }
                var7_7 = defaultDomain = new Ref.ObjectRef();
                $continuation.L$0 = this;
                $continuation.L$1 = defaultDomain;
                $continuation.L$2 = var7_7;
                $continuation.label = 2;
                v1 = this.getCloudRunDomain((Continuation<? super String>)$continuation);
                if (v1 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl39
            }
            case 2: {
                var7_7 = (Ref.ObjectRef)$continuation.L$2;
                defaultDomain = (Ref.ObjectRef)$continuation.L$1;
                this = (GCPCloudRunManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = var7_7.element = $result;
lbl39:
                // 2 sources

                if ((var4_8 = (CharSequence)defaultDomain.element) == null || StringsKt.isBlank((CharSequence)var4_8) != false) {
                    GCPCloudRunManager.logger.info((Function0)updateFallbackDomain.2.INSTANCE);
                    return Unit.INSTANCE;
                }
                var4_8 = defaultDomain.element;
                $this$updateFallbackDomain_u24lambda_u240 = (String)var4_8;
                $i$a$-apply-GCPCloudRunManager$updateFallbackDomain$3 = false;
                $continuation.L$0 = defaultDomain;
                $continuation.L$1 = var4_8;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)new Function1<DomainConfig, DomainConfig>($this$updateFallbackDomain_u24lambda_u240){
                    final /* synthetic */ String $this_apply;
                    {
                        this.$this_apply = $receiver;
                        super(1);
                    }

                    public final DomainConfig invoke(DomainConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return DomainConfig.copy$default((DomainConfig)it, null, (String)this.$this_apply, null, null, null, null, null, (boolean)false, (boolean)false, (boolean)false, (int)1021, null);
                    }
                }, (Continuation)$continuation);
                if (v2 == var10_4) {
                    return var10_4;
                }
                ** GOTO lbl59
            }
            case 3: {
                $i$a$-apply-GCPCloudRunManager$updateFallbackDomain$3 = false;
                var4_9 = $continuation.L$1;
                defaultDomain = (Ref.ObjectRef)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl59:
                // 2 sources

                GCPCloudRunManager.logger.info((Function0)new Function0<Object>((Ref.ObjectRef<String>)defaultDomain){
                    final /* synthetic */ Ref.ObjectRef<String> $defaultDomain;
                    {
                        this.$defaultDomain = $defaultDomain;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Populate Default Domain:" + this.$defaultDomain.element;
                    }
                });
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/k8s/certificates/gcp/GCPCloudRunManager$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

