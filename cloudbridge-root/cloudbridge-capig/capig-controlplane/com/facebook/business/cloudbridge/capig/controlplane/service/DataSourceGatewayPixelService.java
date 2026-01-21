/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.InputSanitizer
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigUpdateVO
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelMigrationResultVO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.google.gson.Gson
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
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.service;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.GatewayFirstPartyPixelConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.GatewayPixelMigrationResultDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceGatewayPixelService;
import com.facebook.business.cloudbridge.commons.web.InputSanitizer;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigUpdateVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelMigrationResultVO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.google.gson.Gson;
import java.util.Collection;
import java.util.List;
import java.util.Map;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001e\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0017J&\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0017J2\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u001dH\u0086@\u00a2\u0006\u0002\u0010\u001eJ&\u0010\u001f\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020 H\u0086@\u00a2\u0006\u0002\u0010#J>\u0010$\u001a\u00020 2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020 H\u0086@\u00a2\u0006\u0002\u0010(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceGatewayPixelService;", "", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "ahPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "dataSourceManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;", "(Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;)V", "logger", "Lmu/KLogger;", "convertToDto", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayPixelMigrationResultDTO;", "from", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/vos/AhPixelMigrationResultVO;", "createGatewayPixelHeaderCode", "tenantId", "", "dataSourceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateConfigFromMetaPixel", "ahPixelId", "metaPixelId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateESTRulesFromMetaPixel", "updateGatewayPixelConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/GatewayFirstPartyPixelConfigDTO;", "pixelId", "inputConfig", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGatewayPixelSideLoading", "", "sgwPixelId", "isSideLoadingEnabled", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSGWOBInfoForAHPPixel", "busId", "token", "fromMeta", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataSourceGatewayPixelService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataSourceGatewayPixelService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceGatewayPixelService\n+ 2 asListOfType.kt\ncom/facebook/business/cloudbridge/util/AsListOfTypeKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,204:1\n19#2:205\n11#2:207\n1#3:206\n1734#4,3:208\n*S KotlinDebug\n*F\n+ 1 DataSourceGatewayPixelService.kt\ncom/facebook/business/cloudbridge/capig/controlplane/service/DataSourceGatewayPixelService\n*L\n63#1:205\n63#1:207\n63#1:206\n63#1:208,3\n*E\n"})
public final class DataSourceGatewayPixelService {
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final AhPixelService ahPixelService;
    @NotNull
    private final DataSourceManager dataSourceManager;
    @NotNull
    private final KLogger logger;

    @Inject
    public DataSourceGatewayPixelService(@NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull AhPixelService ahPixelService, @NotNull DataSourceManager dataSourceManager) {
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)ahPixelService, (String)"ahPixelService");
        Intrinsics.checkNotNullParameter((Object)dataSourceManager, (String)"dataSourceManager");
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.ahPixelService = ahPixelService;
        this.dataSourceManager = dataSourceManager;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateGatewayPixelConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Map<String, ? extends Object> var3_3, @NotNull Continuation<? super GatewayFirstPartyPixelConfigDTO> $completion) {
        if (!($completion instanceof updateGatewayPixelConfig.1)) ** GOTO lbl-1000
        var24_5 = $completion;
        if ((var24_5.label & -2147483648) != 0) {
            var24_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceGatewayPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateGatewayPixelConfig(null, null, null, (Continuation<? super GatewayFirstPartyPixelConfigDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var25_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelId;
                $continuation.L$3 = inputConfig;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var25_7) {
                    return var25_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                inputConfig = (Map)$continuation.L$3;
                pixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new NotFoundSGException("Endpoint is not supported", null, 2, null);
                }
                updateObject = new AhPixelConfigUpdateVO(null, null, null, null, null, null, null, 127, null);
                v1 = inputConfig.get("enableAam");
                if (v1 == null) ** GOTO lbl70
                it = v1;
                $i$a$-let-DataSourceGatewayPixelService$updateGatewayPixelConfig$2 = false;
                updateObject.setAamEnabled((Boolean)it);
                var9_12 = inputConfig;
                var10_13 = "aamFields";
                var11_14 = updateObject;
                $i$f$getListOfType = false;
                v2 = $this$getListOfType$iv.get(key$iv);
                if (v2 == null) ** GOTO lbl64
                it$iv = v2;
                $i$a$-let-AsListOfTypeKt$getListOfType$1$iv = false;
                $this$asListOfType$iv$iv = (List)it$iv;
                $i$f$asListOfType = false;
                $this$all$iv$iv$iv = $this$asListOfType$iv$iv;
                $i$f$all = false;
                if (!($this$all$iv$iv$iv instanceof Collection) || !((Collection)$this$all$iv$iv$iv).isEmpty()) ** GOTO lbl53
                v3 = true;
                ** GOTO lbl62
lbl53:
                // 1 sources

                var19_22 = $this$all$iv$iv$iv.iterator();
                while (var19_22.hasNext()) {
                    it$iv$iv = element$iv$iv$iv = var19_22.next();
                    $i$a$-all-AsListOfTypeKt$asListOfType$1$iv$iv = false;
                    v4 = it$iv$iv;
                    if (v4 != null ? v4 instanceof String : true) continue;
                    v3 = false;
                    ** GOTO lbl62
                }
                v3 = true;
lbl62:
                // 3 sources

                v5 = v3 ? $this$asListOfType$iv$iv : null;
                ** GOTO lbl65
lbl64:
                // 1 sources

                v5 = v6 = null;
lbl65:
                // 2 sources

                if (v5 == null) {
                    v6 = CollectionsKt.emptyList();
                }
                var11_14.setAamFields(v6);
lbl70:
                // 2 sources

                v7 = inputConfig.get("enableFirstPartyCookie");
                if (v7 != null) {
                    it = v7;
                    $i$a$-let-DataSourceGatewayPixelService$updateGatewayPixelConfig$3 = false;
                    updateObject.setFirstPartyCookieEnabled((Boolean)it);
                }
                v8 = inputConfig.get("enableAutomaticForkMetaPixelEvent");
                if (v8 != null) {
                    it = v8;
                    $i$a$-let-DataSourceGatewayPixelService$updateGatewayPixelConfig$4 = false;
                    updateObject.setAutoMaticForkEnabled((Boolean)it);
                }
                v9 = inputConfig.get("enableContactDataHash");
                if (v9 != null) {
                    it = v9;
                    $i$a$-let-DataSourceGatewayPixelService$updateGatewayPixelConfig$5 = false;
                    updateObject.setUnhashedPIIEnabled(Boxing.boxBoolean((boolean)((Boolean)it == false)));
                }
                v10 = inputConfig.get("customIntegrityScript");
                if (v10 != null) {
                    it = v10;
                    $i$a$-let-DataSourceGatewayPixelService$updateGatewayPixelConfig$6 = false;
                    updateObject.setCustomIntegrityScript((String)it);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v11 = this.ahPixelService.updateConfig(tenantId, pixelId, updateObject, (Continuation)$continuation);
                ** if (v11 != var25_7) goto lbl106
lbl105:
                // 1 sources

                return var25_7;
lbl106:
                // 1 sources

                ** GOTO lbl113
            }
            case 2: {
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v11 = $result;
lbl113:
                    // 2 sources

                    configVO = (AhPixelConfigVO)v11;
                    return this.dataSourceManager.convertToGatewayPixelConfigDTO(configVO);
                }
                catch (Exception e) {
                    errorMessage = "Could not save gateway pixel settings.";
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(errorMessage, e){
                        final /* synthetic */ String $errorMessage;
                        final /* synthetic */ Exception $e;
                        {
                            this.$errorMessage = $errorMessage;
                            this.$e = $e;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$errorMessage + " " + this.$e.getMessage();
                        }
                    });
                    throw new BadRequestSGException(errorMessage, (Throwable)e);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateConfigFromMetaPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super GatewayPixelMigrationResultDTO> $completion) {
        if (!($completion instanceof updateConfigFromMetaPixel.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceGatewayPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateConfigFromMetaPixel(null, null, null, (Continuation<? super GatewayPixelMigrationResultDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = ahPixelId;
                $continuation.L$3 = metaPixelId;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                metaPixelId = (String)$continuation.L$3;
                ahPixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new NotFoundSGException("Endpoint is not supported", null, 2, null);
                }
                var10_8 = metaPixelId;
                var9_9 = var2_2;
                var8_10 = var1_1;
                var7_11 = this.ahPixelService;
                $continuation.L$0 = this;
                $continuation.L$1 = var7_11;
                $continuation.L$2 = var8_10;
                $continuation.L$3 = var9_9;
                $continuation.L$4 = var10_8;
                $continuation.label = 2;
                v1 = this.ahpConfigFeatures.isSGWPixelAutoForkingMetaEventsEnabled((Continuation)$continuation);
                ** if (v1 != var14_7) goto lbl45
lbl44:
                // 1 sources

                return var14_7;
lbl45:
                // 1 sources

                ** GOTO lbl56
            }
            case 2: {
                var10_8 = (String)$continuation.L$4;
                var9_9 = (String)$continuation.L$3;
                var8_10 = (String)$continuation.L$2;
                var7_11 = (AhPixelService)$continuation.L$1;
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl56:
                // 2 sources

                var11_12 = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v2 = var7_11.importFromMetaPixel(var8_10, var9_9, var10_8, ((Boolean)var11_12).booleanValue(), true, (Continuation)$continuation);
                ** if (v2 != var14_7) goto lbl66
lbl65:
                // 1 sources

                return var14_7;
lbl66:
                // 1 sources

                ** GOTO lbl73
            }
            case 3: {
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl73:
                    // 2 sources

                    resultVO = (AhPixelMigrationResultVO)v2;
                    return this.convertToDto(resultVO);
                }
                catch (Exception e) {
                    errorMessage = "Could not update Signals Gateway Pixel settings from Meta Pixel. " + e.getMessage();
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(errorMessage){
                        final /* synthetic */ String $errorMessage;
                        {
                            this.$errorMessage = $errorMessage;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$errorMessage;
                        }
                    });
                    throw new BadRequestSGException(errorMessage, (Throwable)e);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateESTRulesFromMetaPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super GatewayPixelMigrationResultDTO> $completion) {
        if (!($completion instanceof updateESTRulesFromMetaPixel.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceGatewayPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateESTRulesFromMetaPixel(null, null, null, (Continuation<? super GatewayPixelMigrationResultDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = ahPixelId;
                $continuation.L$3 = metaPixelId;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSignalsGatewayPlatform((Continuation)$continuation);
                if (v0 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                metaPixelId = (String)$continuation.L$3;
                ahPixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new NotFoundSGException("Endpoint is not supported", null, 2, null);
                }
                var10_8 = metaPixelId;
                var9_9 = var2_2;
                var8_10 = var1_1;
                var7_11 = this.ahPixelService;
                $continuation.L$0 = this;
                $continuation.L$1 = var7_11;
                $continuation.L$2 = var8_10;
                $continuation.L$3 = var9_9;
                $continuation.L$4 = var10_8;
                $continuation.label = 2;
                v1 = this.ahpConfigFeatures.isSGWPixelAutoForkingMetaEventsEnabled((Continuation)$continuation);
                ** if (v1 != var14_7) goto lbl45
lbl44:
                // 1 sources

                return var14_7;
lbl45:
                // 1 sources

                ** GOTO lbl56
            }
            case 2: {
                var10_8 = (String)$continuation.L$4;
                var9_9 = (String)$continuation.L$3;
                var8_10 = (String)$continuation.L$2;
                var7_11 = (AhPixelService)$continuation.L$1;
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl56:
                // 2 sources

                var11_12 = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v2 = var7_11.importFromMetaPixel(var8_10, var9_9, var10_8, ((Boolean)var11_12).booleanValue(), true, (Continuation)$continuation);
                ** if (v2 != var14_7) goto lbl66
lbl65:
                // 1 sources

                return var14_7;
lbl66:
                // 1 sources

                ** GOTO lbl73
            }
            case 3: {
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl73:
                    // 2 sources

                    resultVO = (AhPixelMigrationResultVO)v2;
                    return this.convertToDto(resultVO);
                }
                catch (Exception e) {
                    errorMessage = "Meta Pixel event settings created using the event setup tool could not be applied to your Signals Gateway Pixel. " + e.getMessage();
                    this.logger.error((Throwable)e, (Function0)new Function0<Object>(errorMessage){
                        final /* synthetic */ String $errorMessage;
                        {
                            this.$errorMessage = $errorMessage;
                            super(0);
                        }

                        public final Object invoke() {
                            return this.$errorMessage;
                        }
                    });
                    throw new BadRequestSGException(errorMessage, (Throwable)e);
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object createGatewayPixelHeaderCode(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull Continuation<Object> $completion) {
        return this.dataSourceManager.createGatewayPixelHeaderCode(InputSanitizer.INSTANCE.sanitize(tenantId), InputSanitizer.INSTANCE.sanitize(dataSourceId), $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateSGWOBInfoForAHPPixel(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, boolean var6_6, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updateSGWOBInfoForAHPPixel.1)) ** GOTO lbl-1000
        var9_8 = $completion;
        if ((var9_8.label & -2147483648) != 0) {
            var9_8.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceGatewayPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateSGWOBInfoForAHPPixel(null, null, null, null, null, false, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.dataSourceManager.updateOBForSGWPixel((String)sgwPixelId, (String)token, (String)tenantId, (String)pixelId, (String)busId, fromMeta != false, (Continuation<? super Unit>)$continuation);
                if (v0 == var10_10) {
                    return var10_10;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateGatewayPixelSideLoading(@NotNull String var1_1, @NotNull String var2_2, boolean var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updateGatewayPixelSideLoading.1)) ** GOTO lbl-1000
        var9_5 = $completion;
        if ((var9_5.label & -2147483648) != 0) {
            var9_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataSourceGatewayPixelService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateGatewayPixelSideLoading(null, null, false, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sgwPixelId;
                $continuation.Z$0 = isSideLoadingEnabled;
                $continuation.label = 1;
                v0 = this.ahpConfigFeatures.isSGWSideLoadingEnabled((Continuation)$continuation);
                if (v0 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                isSideLoadingEnabled = $continuation.Z$0;
                sgwPixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new BadRequestSGException("Side loading is currently disabled.", null, 2, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sgwPixelId;
                $continuation.Z$0 = isSideLoadingEnabled;
                $continuation.label = 2;
                v1 = this.ahPixelService.getStorageConfig(tenantId, sgwPixelId, (Continuation)$continuation);
                if (v1 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl46
            }
            case 2: {
                isSideLoadingEnabled = $continuation.Z$0;
                sgwPixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataSourceGatewayPixelService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl46:
                // 2 sources

                ahpConfig = (AHPixelStorageConfig)v1;
                v2 = ahpConfig;
                var7_9 = (MetaCAPIConfig)new Gson().fromJson(v2 != null ? v2.getMetaCAPIConfig() : null, MetaCAPIConfig.class);
                if (var7_9 == null) {
                    throw new NotFoundSGException("No metaconfig located for the given ahp pixel.", null, 2, null);
                }
                metaConfig = var7_9;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v3 = this.dataSourceManager.updateOBSideLoading(sgwPixelId, tenantId, metaConfig, isSideLoadingEnabled != false, (Continuation<? super Unit>)$continuation);
                if (v3 == var10_7) {
                    return var10_7;
                }
                ** GOTO lbl63
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl63:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final GatewayPixelMigrationResultDTO convertToDto(AhPixelMigrationResultVO from) {
        return new GatewayPixelMigrationResultDTO(from.getPixelId(), from.getMetaPixelId(), from.getEnableAam(), from.getAamFields(), from.getEnableFirstPartyCookie(), from.getEnableAutomaticForkMetaPixelEvent(), from.getEstRuleCount(), from.getMigratedEstRuleCount());
    }
}

