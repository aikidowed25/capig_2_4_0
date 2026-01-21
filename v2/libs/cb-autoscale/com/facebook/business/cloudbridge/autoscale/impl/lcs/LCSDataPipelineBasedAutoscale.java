/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale
 *  com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale$Result
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ScalingConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.autoscale.impl.lcs;

import com.facebook.business.cloudbridge.autoscale.DataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSDataPipelineBasedAutoscale;
import com.facebook.business.cloudbridge.autoscale.impl.lcs.LCSScalingManager;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ScalingConfig;
import java.util.Collection;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSDataPipelineBasedAutoscale;", "Lcom/facebook/business/cloudbridge/autoscale/DataPipelineBasedAutoscale;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "lcsScalingManager", "Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSScalingManager;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/autoscale/impl/lcs/LCSScalingManager;)V", "getDataPipelineLimit", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSupportedDataPipelineLimits", "", "reconcile", "", "setDataPipelineLimit", "Lcom/facebook/business/cloudbridge/autoscale/DataPipelineBasedAutoscale$Result;", "limit", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-autoscale.jar-java17"})
public final class LCSDataPipelineBasedAutoscale
implements DataPipelineBasedAutoscale {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final LCSScalingManager lcsScalingManager;

    @Inject
    public LCSDataPipelineBasedAutoscale(@NotNull ConfigDao configDao, @NotNull LCSScalingManager lcsScalingManager) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)lcsScalingManager, (String)"lcsScalingManager");
        this.configDao = configDao;
        this.lcsScalingManager = lcsScalingManager;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getDataPipelineLimit(@NotNull Continuation<? super Integer> $completion) {
        if (!($completion instanceof getDataPipelineLimit.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ LCSDataPipelineBasedAutoscale this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataPipelineLimit((Continuation<? super Integer>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(ScalingConfig.class), (Continuation)$continuation);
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

                return Boxing.boxInt((int)((ScalingConfig)v0).getMaxDataPipelineLimit());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getSupportedDataPipelineLimits(@NotNull Continuation<? super int[]> $completion) {
        return CollectionsKt.toIntArray((Collection)LCSScalingManager.Companion.getDataPipelineResourceMap().keySet());
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object setDataPipelineLimit(int var1_1, @NotNull Continuation<? super DataPipelineBasedAutoscale.Result> $completion) {
        if (!($completion instanceof setDataPipelineLimit.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                int I$0;
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ LCSDataPipelineBasedAutoscale this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setDataPipelineLimit(0, (Continuation<? super DataPipelineBasedAutoscale.Result>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this;
                $this$setDataPipelineLimit_u24lambda_u240 = var3_6;
                $i$a$-runCatching-LCSDataPipelineBasedAutoscale$setDataPipelineLimit$2 = false;
                $continuation.L$0 = $this$setDataPipelineLimit_u24lambda_u240;
                $continuation.I$0 = limit;
                $continuation.label = 1;
                v0 = $this$setDataPipelineLimit_u24lambda_u240.lcsScalingManager.updateHubReplicas(limit, (Continuation<? super Unit>)$continuation);
                ** if (v0 != var9_5) goto lbl24
lbl23:
                // 1 sources

                return var9_5;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $i$a$-runCatching-LCSDataPipelineBasedAutoscale$setDataPipelineLimit$2 = false;
                limit = $continuation.I$0;
                $this$setDataPipelineLimit_u24lambda_u240 = (LCSDataPipelineBasedAutoscale)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = $this$setDataPipelineLimit_u24lambda_u240.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(ScalingConfig.class), (Function1)new Function1<ScalingConfig, ScalingConfig>(limit){
                    final /* synthetic */ int $limit;
                    {
                        this.$limit = $limit;
                        super(1);
                    }

                    public final ScalingConfig invoke(ScalingConfig config) {
                        Intrinsics.checkNotNullParameter((Object)config, (String)"config");
                        return ScalingConfig.copy$default((ScalingConfig)config, (boolean)false, (int)0, (int)0, (int)this.$limit, (int)7, null);
                    }
                }, (Continuation)$continuation);
                ** if (v1 != var9_5) goto lbl38
lbl37:
                // 1 sources

                return var9_5;
lbl38:
                // 1 sources

                ** GOTO lbl45
            }
            case 2: {
                $i$a$-runCatching-LCSDataPipelineBasedAutoscale$setDataPipelineLimit$2 = false;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl45:
                    // 2 sources

                    $this$setDataPipelineLimit_u24lambda_u240 = Result.constructor-impl((Object)new DataPipelineBasedAutoscale.Result(true, null, 2, null));
                }
                catch (Throwable $i$a$-runCatching-LCSDataPipelineBasedAutoscale$setDataPipelineLimit$2) {
                    $this$setDataPipelineLimit_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-LCSDataPipelineBasedAutoscale$setDataPipelineLimit$2));
                }
                var3_6 = $this$setDataPipelineLimit_u24lambda_u240;
                v2 = Result.exceptionOrNull-impl((Object)var3_6);
                if (v2 != null) ** GOTO lbl55
                v3 = var3_6;
                ** GOTO lbl75
lbl55:
                // 1 sources

                ex = v2;
                $i$a$-getOrElse-LCSDataPipelineBasedAutoscale$setDataPipelineLimit$3 = false;
                if (ex.getMessage() != null) ** GOTO lbl60
                v4 = "Failed to update autoscaling limit";
                ** GOTO lbl71
lbl60:
                // 1 sources

                v5 = ex.getMessage();
                Intrinsics.checkNotNull((Object)v5);
                if (StringsKt.contains$default((CharSequence)v5, (CharSequence)"OPERATION_IN_PROGRESS", (boolean)false, (int)2, null)) ** GOTO lbl-1000
                v6 = ex.getMessage();
                Intrinsics.checkNotNull((Object)v6);
                if (StringsKt.contains$default((CharSequence)v6, (CharSequence)"You can't delete the auto scaling configuration", (boolean)false, (int)2, null)) lbl-1000:
                // 2 sources

                {
                    v4 = "Another update is in progress, try again later";
                } else {
                    v7 = ex.getMessage();
                    v4 = v7;
                    Intrinsics.checkNotNull((Object)v7);
                }
lbl71:
                // 3 sources

                errorMessage = v4;
                v3 = new DataPipelineBasedAutoscale.Result(false, CollectionsKt.listOf((Object)errorMessage));
lbl75:
                // 2 sources

                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object reconcile(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof reconcile.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ LCSDataPipelineBasedAutoscale this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.reconcile((Continuation<? super Unit>)((Continuation)this));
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
                v0 = this.getDataPipelineLimit((Continuation<? super Integer>)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (LCSDataPipelineBasedAutoscale)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                dataPipelineLimit = ((Number)v0).intValue();
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.setDataPipelineLimit(dataPipelineLimit, (Continuation<? super DataPipelineBasedAutoscale.Result>)$continuation);
                if (v1 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

