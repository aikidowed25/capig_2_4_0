/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SignalsGatewayPluginConfig
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Reflection
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.utils;

import com.facebook.business.cloudbridge.capig.controlplane.utils.PluginUtilKt;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SignalsGatewayPluginConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0086@\u00a2\u0006\u0002\u0010\u0004\u001a\u0016\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0086@\u00a2\u0006\u0002\u0010\u0004\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0086@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0007"}, d2={"isGoogleBigQueryPluginEnabled", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isMetaCapiPluginEnabled", "isMetaDfcaPluginEnabled", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PluginUtilKt {
    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final Object isMetaCapiPluginEnabled(@NotNull ConfigDao var0, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isMetaCapiPluginEnabled.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PluginUtilKt.isMetaCapiPluginEnabled(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                configPerSGPlugin = ((PartnerConfig)v0).getConfigPerSignalsGatewayPlugin();
                v1 = (SignalsGatewayPluginConfig)configPerSGPlugin.get("META_CAPI_PLUGIN");
                return Boxing.boxBoolean((boolean)(v1 != null ? v1.getEnabled() : false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final Object isGoogleBigQueryPluginEnabled(@NotNull ConfigDao var0, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isGoogleBigQueryPluginEnabled.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PluginUtilKt.isGoogleBigQueryPluginEnabled(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                configPerSGPlugin = ((PartnerConfig)v0).getConfigPerSignalsGatewayPlugin();
                v1 = (SignalsGatewayPluginConfig)configPerSGPlugin.get("GOOGLE_BIGQUERY_PLUGIN");
                return Boxing.boxBoolean((boolean)(v1 != null ? v1.getEnabled() : false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final Object isMetaDfcaPluginEnabled(@NotNull ConfigDao var0, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof isMetaDfcaPluginEnabled.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PluginUtilKt.isMetaDfcaPluginEnabled(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v0 == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                configPerSGPlugin = ((PartnerConfig)v0).getConfigPerSignalsGatewayPlugin();
                v1 = (SignalsGatewayPluginConfig)configPerSGPlugin.get("META_DFCA_PLUGIN");
                return Boxing.boxBoolean((boolean)(v1 != null ? v1.getEnabled() : false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

