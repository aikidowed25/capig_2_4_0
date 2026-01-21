/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.infra.core.BootstrapOptions
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HostMetaData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SignalsGatewayPluginConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.infra.core.BootstrapOptions;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.CreateOBModel;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeCreationHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskResult;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HostMetaData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SignalsGatewayPluginConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0015H\u0094@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeCreationHandler;", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskBaseHandler;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "openBridgeClientDomainService", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "options", "Lcom/facebook/business/cloudbridge/infra/core/BootstrapOptions;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;Lcom/facebook/business/cloudbridge/infra/core/BootstrapOptions;)V", "createOBForBootStrap", "", "defaultDomain", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleCreateOBforBootstrap", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTaskResult;", "Companion", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
public final class OpenBridgeCreationHandler
extends SchedulerTaskBaseHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final OpenBridgeClientDomainService openBridgeClientDomainService;
    @NotNull
    private final BootstrapOptions options;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public OpenBridgeCreationHandler(@NotNull ConfigDao configDao, @NotNull TenantDbDao tenantDbDao, @NotNull ClusterMetadata clusterMetadata, @NotNull OpenBridgeClientDomainService openBridgeClientDomainService, @NotNull BootstrapOptions options) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)openBridgeClientDomainService, (String)"openBridgeClientDomainService");
        Intrinsics.checkNotNullParameter((Object)options, (String)"options");
        super("Scheduler_Task_CreateOBForTenant");
        this.configDao = configDao;
        this.tenantDbDao = tenantDbDao;
        this.clusterMetadata = clusterMetadata;
        this.openBridgeClientDomainService = openBridgeClientDomainService;
        this.options = options;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object run(@NotNull Continuation<? super SchedulerTaskResult> $completion) {
        if (!($completion instanceof run.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeCreationHandler this$0;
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
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.handleCreateOBforBootstrap((Continuation<? super Unit>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return new SchedulerTaskResult(SchedulerTaskStatus.SUCCESS, null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object handleCreateOBforBootstrap(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCreateOBforBootstrap.1)) ** GOTO lbl-1000
        var13_2 = $completion;
        if ((var13_2.label & -2147483648) != 0) {
            var13_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeCreationHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleCreateOBforBootstrap((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v0 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (OpenBridgeCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if (emOBCreated = ((DomainConfig)v0).getEmOBCreated()) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(HostMetaData.class), (Continuation)$continuation);
                if (v1 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl34
            }
            case 2: {
                this = (OpenBridgeCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl34:
                // 2 sources

                if (obCreateSkipForUpgrade = ((HostMetaData)v1).getObCreateSkipForUpgrade()) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.label = 3;
                v2 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(HostMetaData.class), (Continuation)$continuation);
                if (v2 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl46
            }
            case 3: {
                this = (OpenBridgeCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl46:
                // 2 sources

                v3 = isFromEM = Intrinsics.areEqual((Object)(onboardEntryPoint = ((HostMetaData)v2).getOnboardEntryPoint()), (Object)"EM") != false || Intrinsics.areEqual((Object)onboardEntryPoint, (Object)"MULTI_PIXEL_EM") != false;
                if (!isFromEM) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.label = 4;
                v4 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Continuation)$continuation);
                if (v4 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl59
            }
            case 4: {
                this = (OpenBridgeCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl59:
                // 2 sources

                if (StringsKt.isBlank((CharSequence)(defaultDomain = ((DomainConfig)v4).getFallbackDomainName()))) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = defaultDomain;
                $continuation.label = 5;
                v5 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Continuation)$continuation);
                if (v5 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl73
            }
            case 5: {
                defaultDomain = (String)$continuation.L$1;
                this = (OpenBridgeCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl73:
                // 2 sources

                isSGWInstance = ((SolutionsHubConfig)v5).isSignalsGatewayInstance();
                $continuation.L$0 = this;
                $continuation.L$1 = defaultDomain;
                $continuation.Z$0 = isSGWInstance;
                $continuation.label = 6;
                v6 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v6 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl88
            }
            case 6: {
                isSGWInstance = $continuation.Z$0;
                defaultDomain = (String)$continuation.L$1;
                this = (OpenBridgeCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl88:
                // 2 sources

                partnerConfig = (PartnerConfig)v6;
                configPerSGPlugin = partnerConfig.getConfigPerSignalsGatewayPlugin();
                v7 = (SignalsGatewayPluginConfig)configPerSGPlugin.get("META_CAPI_PLUGIN");
                metaPluginConfirmed = v7 != null ? Boxing.boxBoolean((boolean)v7.getPluginConfirmed()) : null;
                v8 = (SignalsGatewayPluginConfig)configPerSGPlugin.get("META_CAPI_PLUGIN");
                v9 = metaPluginEnabled = v8 != null ? Boxing.boxBoolean((boolean)v8.getEnabled()) : null;
                if ((!isSGWInstance || !Intrinsics.areEqual((Object)metaPluginConfirmed, (Object)Boxing.boxBoolean((boolean)true)) || !Intrinsics.areEqual((Object)metaPluginEnabled, (Object)Boxing.boxBoolean((boolean)true))) && isSGWInstance) break;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 7;
                v10 = this.createOBForBootStrap(defaultDomain, (Continuation<? super Unit>)$continuation);
                if (v10 == var14_4) {
                    return var14_4;
                }
                ** GOTO lbl105
            }
            case 7: {
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl105:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object createOBForBootStrap(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof createOBForBootStrap.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ OpenBridgeCreationHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return OpenBridgeCreationHandler.access$createOBForBootStrap(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = defaultDomain;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                defaultDomain = (String)$continuation.L$1;
                this = (OpenBridgeCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                tenants = (List)v0;
                tenant = (Tenant)CollectionsKt.first((List)tenants);
                owningInstanceId = this.clusterMetadata.getInstanceId();
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.label = 2;
                v1 = this.openBridgeClientDomainService.createOB(new CreateOBModel(tenant, owningInstanceId, defaultDomain, this.options.getOnboardPixelNew()).setFallbackDomain(defaultDomain), (Continuation<? super Boolean>)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl39
            }
            case 2: {
                tenant = (Tenant)$continuation.L$1;
                this = (OpenBridgeCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                if (!(createdOBResult = ((Boolean)v1).booleanValue())) break;
                OpenBridgeCreationHandler.logger.info((Function0)new Function0<Object>(tenant){
                    final /* synthetic */ Tenant $tenant;
                    {
                        this.$tenant = $tenant;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Open bridge config created for tenant " + this.$tenant.getId();
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(DomainConfig.class), (Function1)createOBForBootStrap.3.INSTANCE, (Continuation)$continuation);
                if (v2 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl52
            }
            case 3: {
                this = (OpenBridgeCreationHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl52:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 4;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(HostMetaData.class), (Function1)createOBForBootStrap.4.INSTANCE, (Continuation)$continuation);
                if (v3 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl61
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl61:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        OpenBridgeCreationHandler.logger.error((Function0)new Function0<Object>(tenant){
            final /* synthetic */ Tenant $tenant;
            {
                this.$tenant = $tenant;
                super(0);
            }

            public final Object invoke() {
                return "Failed to create open bridge config for tenant " + this.$tenant.getId();
            }
        });
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$createOBForBootStrap(OpenBridgeCreationHandler $this, String defaultDomain, Continuation $completion) {
        return $this.createOBForBootStrap(defaultDomain, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeCreationHandler$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

