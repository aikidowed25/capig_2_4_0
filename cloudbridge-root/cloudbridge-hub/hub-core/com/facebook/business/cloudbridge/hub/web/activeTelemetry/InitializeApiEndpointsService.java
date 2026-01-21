/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SolutionsHubConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0086@\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/activeTelemetry/InitializeApiEndpointsService;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "initializeGraphApiEndpoints", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initializeGraphApiUrl", "", "graphApi", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class InitializeApiEndpointsService {
    @NotNull
    private final ConfigDao configDao;

    @Inject
    public InitializeApiEndpointsService(@NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.configDao = configDao;
    }

    @Nullable
    public final Object initializeGraphApiEndpoints(@NotNull Continuation<? super Unit> $completion) {
        Object object = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(SolutionsHubConfig.class), (Function1)new Function1<SolutionsHubConfig, SolutionsHubConfig>(this){
            final /* synthetic */ InitializeApiEndpointsService this$0;
            {
                this.this$0 = $receiver;
                super(1);
            }

            public final SolutionsHubConfig invoke(SolutionsHubConfig it) {
                Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                return SolutionsHubConfig.copy$default((SolutionsHubConfig)it, null, (boolean)false, (String)InitializeApiEndpointsService.access$initializeGraphApiUrl(this.this$0, it.getTelemetryPublishServiceUrl()), (String)InitializeApiEndpointsService.access$initializeGraphApiUrl(this.this$0, it.getFeatureBasedRolloutsServiceUrl()), (boolean)false, (boolean)false, (boolean)false, (int)0, (int)0, (boolean)false, (boolean)false, (boolean)false, (boolean)false, (int)8179, null);
            }
        }, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final String initializeGraphApiUrl(String graphApi) {
        return ((CharSequence)graphApi).length() == 0 || StringsKt.startsWith$default((String)graphApi, (String)"https://graph.facebook.com/", (boolean)false, (int)2, null) ? "https://graph.facebook.com/v21.0/" : graphApi;
    }

    public static final /* synthetic */ String access$initializeGraphApiUrl(InitializeApiEndpointsService $this, String graphApi) {
        return $this.initializeGraphApiUrl(graphApi);
    }
}

