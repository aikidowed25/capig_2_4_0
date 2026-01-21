/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.service;

import com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceMigrationService;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceMigrationService;", "", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "capigDataMigrationServiceImpl", "Lcom/facebook/business/capig/data/portability/CapigDataMigrationServiceImpl;", "(Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/capig/data/portability/CapigDataMigrationServiceImpl;)V", "logger", "Lmu/KLogger;", "migrateMetaCAPIPipelineToAHP", "", "tenantId", "", "pipelineId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataSourceMigrationService {
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final CapigDataMigrationServiceImpl capigDataMigrationServiceImpl;
    @NotNull
    private final KLogger logger;

    @Inject
    public DataSourceMigrationService(@NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull CapigDataMigrationServiceImpl capigDataMigrationServiceImpl) {
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)capigDataMigrationServiceImpl, (String)"capigDataMigrationServiceImpl");
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.capigDataMigrationServiceImpl = capigDataMigrationServiceImpl;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object migrateMetaCAPIPipelineToAHP(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof migrateMetaCAPIPipelineToAHP.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceMigrationService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.migrateMetaCAPIPipelineToAHP(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this.logger.info((Function0)new Function0<Object>(tenantId, pipelineId){
                    final /* synthetic */ String $tenantId;
                    final /* synthetic */ String $pipelineId;
                    {
                        this.$tenantId = $tenantId;
                        this.$pipelineId = $pipelineId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Starting Meta CAPI Pipeline to AHP migration for tenant: " + this.$tenantId + ", pipeline: " + this.$pipelineId;
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isPipelineMigrationEnabled((Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl27
            }
            case 1: {
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceMigrationService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl27:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    this.logger.warn((Function0)new Function0<Object>(tenantId){
                        final /* synthetic */ String $tenantId;
                        {
                            this.$tenantId = $tenantId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Pipeline migration is disabled for tenant: " + this.$tenantId;
                        }
                    });
                    throw new BadRequestSGException("Pipeline migration is currently disabled.", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.label = 2;
                v1 = this.capigDataMigrationServiceImpl.migrateMetaPipelineToSGW(tenantId, pipelineId, (Continuation)$continuation);
                ** if (v1 != var8_6) goto lbl39
lbl38:
                // 1 sources

                return var8_6;
lbl39:
                // 1 sources

                ** GOTO lbl48
            }
            case 2: {
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceMigrationService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl48:
                    // 2 sources

                    this.logger.info((Function0)new Function0<Object>(tenantId, pipelineId, (result = ((Boolean)v1).booleanValue()) != false){
                        final /* synthetic */ String $tenantId;
                        final /* synthetic */ String $pipelineId;
                        final /* synthetic */ boolean $result;
                        {
                            this.$tenantId = $tenantId;
                            this.$pipelineId = $pipelineId;
                            this.$result = $result;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Successfully migrated Meta CAPI Pipeline to AHP for tenant: " + this.$tenantId + ", pipeline: " + this.$pipelineId + ", result: " + this.$result;
                        }
                    });
                    var4_7 = result;
                }
                catch (Exception e) {
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(tenantId, pipelineId){
                        final /* synthetic */ String $tenantId;
                        final /* synthetic */ String $pipelineId;
                        {
                            this.$tenantId = $tenantId;
                            this.$pipelineId = $pipelineId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to migrate Meta CAPI Pipeline to AHP for tenant: " + this.$tenantId + ", pipeline: " + this.$pipelineId;
                        }
                    });
                    throw e;
                }
                return Boxing.boxBoolean((boolean)(var4_7 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

