/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver$DefaultImpls
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.pipeline.observers;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.meta.business.cloudbridge.pipeline.observers.SDKVersionUpdateObserver;
import java.lang.module.ModuleDescriptor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/SDKVersionUpdateObserver;", "Lcom/facebook/business/pipeline/api/PreProcessingPipelineObserver;", "dataSourceDbDaoCache", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "(Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDaoCacheWrapper;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;)V", "observe", "", "data", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "(Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
public final class SDKVersionUpdateObserver
implements PreProcessingPipelineObserver {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSourceDbDaoCacheWrapper dataSourceDbDaoCache;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    public static final String AHSDK_PREFIX = "AHiOSSDK.";
    @NotNull
    public static final String DETECTED_SDK_VERSION_KEY = "detected_sdk_version";

    @Inject
    public SDKVersionUpdateObserver(@NotNull DataSourceDbDaoCacheWrapper dataSourceDbDaoCache, @NotNull DataSourceDbDao dataSourceDbDao) {
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDaoCache, (String)"dataSourceDbDaoCache");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        this.dataSourceDbDaoCache = dataSourceDbDaoCache;
        this.dataSourceDbDao = dataSourceDbDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object observe(@NotNull PipelineDataRequestVO var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof observe.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ SDKVersionUpdateObserver this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.observe(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = userAgent = data.getClientUserAgent();
                if (!(v0 != null ? StringsKt.startsWith$default((String)v0, (String)"AHiOSSDK.", (boolean)false, (int)2, null) : false)) {
                    return Unit.INSTANCE;
                }
                tenantId = data.getTenantId();
                dataSourceId = data.getSourceId();
                $continuation.L$0 = this;
                $continuation.L$1 = userAgent;
                $continuation.L$2 = tenantId;
                $continuation.label = 1;
                v1 = this.dataSourceDbDaoCache.getById(tenantId, dataSourceId, (Continuation)$continuation);
                if (v1 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl31
            }
            case 1: {
                tenantId = (String)$continuation.L$2;
                userAgent = (String)$continuation.L$1;
                this = (SDKVersionUpdateObserver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                v2 = (DataSourceConfig)v1;
                if (v2 == null) {
                    return Unit.INSTANCE;
                }
                dataSourceConfig = v2;
                dataSourceSDKVersion = (String)dataSourceConfig.getCustomConfigs().get("detected_sdk_version");
                v3 = userAgent.substring(StringsKt.indexOf$default((CharSequence)userAgent, (String)"AHiOSSDK.", (int)0, (boolean)false, (int)6, null) + 9);
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"substring(...)");
                currentEventSdkVersion = v3;
                var9_12 = dataSourceSDKVersion;
                if (!(var9_12 == null || StringsKt.isBlank((CharSequence)var9_12) != false) && ModuleDescriptor.Version.parse(dataSourceSDKVersion).compareTo(ModuleDescriptor.Version.parse(currentEventSdkVersion)) >= 0) break;
                dataSourceConfig.getCustomConfigs().put("detected_sdk_version", currentEventSdkVersion);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceConfig;
                $continuation.label = 2;
                v4 = this.dataSourceDbDaoCache.put(tenantId, dataSourceConfig, (Continuation)$continuation);
                if (v4 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl57
            }
            case 2: {
                dataSourceConfig = (DataSourceConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (SDKVersionUpdateObserver)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl57:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v5 = this.dataSourceDbDao.update(tenantId, dataSourceConfig, (Continuation)$continuation);
                if (v5 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl68
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl68:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PreProcessingPipelineObserver.DefaultImpls.stop((PreProcessingPipelineObserver)this, $completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/meta/business/cloudbridge/pipeline/observers/SDKVersionUpdateObserver$Companion;", "", "()V", "AHSDK_PREFIX", "", "DETECTED_SDK_VERSION_KEY", "signals.cloudbridge.v2.pipeline.observers.pipeline-observer.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

