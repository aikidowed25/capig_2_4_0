/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkUtil;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/routes/BrowserSdkUtil;", "", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "flagUtil", "Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/AHPixelFeatureFlagUtil;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "(Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/cloudbridge/dataplane/gatewaypixel/AHPixelFeatureFlagUtil;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;)V", "getSdkConfigs", "", "pixelId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.pipeline.sources.browser-event-source.jar-java17"})
public final class BrowserSdkUtil {
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final AHPixelFeatureFlagUtil flagUtil;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;

    @Inject
    public BrowserSdkUtil(@NotNull AhPixelService ahPixelService, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull AHPixelFeatureFlagUtil flagUtil, @NotNull AHPConfigFeatures ahpConfigFeatures) {
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)flagUtil, (String)"flagUtil");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        this.ahPixelService = ahPixelService;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.flagUtil = flagUtil;
        this.ahpConfigFeatures = ahpConfigFeatures;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getSdkConfigs(@NotNull String var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof getSdkConfigs.1)) ** GOTO lbl-1000
        var12_3 = $completion;
        if ((var12_3.label & -2147483648) != 0) {
            var12_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ BrowserSdkUtil this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getSdkConfigs(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.label = 1;
                v0 = this.dataSourceIdHelper.getTenantId(pixelId, (Continuation)$continuation);
                if (v0 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                pixelId = (String)$continuation.L$1;
                this = (BrowserSdkUtil)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    return null;
                }
                tenantId = v1;
                var8_7 = pixelId;
                var7_8 = var3_6;
                var6_9 = this.ahPixelService;
                $continuation.L$0 = this;
                $continuation.L$1 = pixelId;
                $continuation.L$2 = var6_9;
                $continuation.L$3 = var7_8;
                $continuation.L$4 = var8_7;
                $continuation.label = 2;
                v2 = this.ahpConfigFeatures.isJSProfilingPluginDisabled((Continuation)$continuation);
                if (v2 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl49
            }
            case 2: {
                var8_7 = (String)$continuation.L$4;
                var7_8 = (String)$continuation.L$3;
                var6_9 = (AhPixelService)$continuation.L$2;
                pixelId = (String)$continuation.L$1;
                this = (BrowserSdkUtil)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl49:
                // 2 sources

                var9_10 = v2;
                var9_11 = (Boolean)var9_10;
                $continuation.L$0 = pixelId;
                $continuation.L$1 = var6_9;
                $continuation.L$2 = var7_8;
                $continuation.L$3 = var8_7;
                $continuation.L$4 = null;
                $continuation.Z$0 = var9_11;
                $continuation.label = 3;
                v3 = this.ahpConfigFeatures.isSGWPixelAutoForkingMetaEventsEnabled((Continuation)$continuation);
                if (v3 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl70
            }
            case 3: {
                var9_11 = $continuation.Z$0;
                var8_7 = (String)$continuation.L$3;
                var7_8 = (String)$continuation.L$2;
                var6_9 = (AhPixelService)$continuation.L$1;
                pixelId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl70:
                // 2 sources

                var10_12 = v3;
                $continuation.L$0 = pixelId;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v4 = var6_9.getPluginScripts(var7_8, var8_7, var9_11 != false, ((Boolean)var10_12).booleanValue(), (Continuation)$continuation);
                if (v4 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl84
            }
            case 4: {
                pixelId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl84:
                // 2 sources

                v5 = (String)v4;
                if (v5 == null) {
                    return null;
                }
                commands = v5;
                commandWithConfigLoaded = "cbq.configLoaded('" + pixelId + "');";
                return commands + commandWithConfigLoaded;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

