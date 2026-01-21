/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.cloudbridge.plugin;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import com.facebook.cloudbridge.plugin.GoogleBigQueryPluginMutation;
import com.facebook.cloudbridge.plugin.MetaCapiPluginMutation;
import com.facebook.cloudbridge.plugin.MetaDfcaPluginMutation;
import com.facebook.cloudbridge.plugin.PluginMutation;
import com.facebook.cloudbridge.plugin.PluginStatusManager;
import com.facebook.cloudbridge.plugin.PluginType;
import com.facebook.cloudbridge.plugin.dataobjects.UpdatePluginResultDTO;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.vertx.ext.web.RoutingContext;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@\u00a2\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u0016J4\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u0010\u001eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/cloudbridge/plugin/PluginStatusManager;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;)V", "outboundPlugins", "", "Lcom/facebook/cloudbridge/plugin/PluginType;", "enableOutBoundPlugins", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updatePlugin", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/cloudbridge/plugin/dataobjects/UpdatePluginResultDTO;", "updatePluginInternal", "isPluginInstalled", "isDryRun", "pluginType", "(ZZLcom/facebook/cloudbridge/plugin/PluginType;Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.plugin-manager.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPluginStatusManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginStatusManager.kt\ncom/facebook/cloudbridge/plugin/PluginStatusManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,65:1\n1863#2,2:66\n*S KotlinDebug\n*F\n+ 1 PluginStatusManager.kt\ncom/facebook/cloudbridge/plugin/PluginStatusManager\n*L\n40#1:66,2\n*E\n"})
public final class PluginStatusManager {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final List<PluginType> outboundPlugins;

    @Inject
    public PluginStatusManager(@NotNull CloudBridgeScopes scopes, @NotNull ConfigDao configDao, @NotNull AuthzEngine authzEngine, @NotNull TenantDbDao tenantDbDao, @NotNull PipelineDbDao pipelineDbDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        this.scopes = scopes;
        this.configDao = configDao;
        this.authzEngine = authzEngine;
        this.tenantDbDao = tenantDbDao;
        this.pipelineDbDao = pipelineDbDao;
        PluginType[] pluginTypeArray = new PluginType[]{PluginType.META_CAPI, PluginType.GOOGLE_BIGQUERY};
        this.outboundPlugins = CollectionsKt.listOf((Object[])pluginTypeArray);
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataFetcherResult<UpdatePluginResultDTO>>> updatePlugin() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<UpdatePluginResultDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PluginStatusManager this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object3 = env.getArgument("input");
                        Intrinsics.checkNotNull((Object)object3);
                        Map inputAsMap = (Map)object3;
                        V v = inputAsMap.get("isPluginInstalled");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.Boolean");
                        boolean bl = (Boolean)v;
                        V v2 = inputAsMap.get("isDryRun");
                        Boolean bl2 = v2 instanceof Boolean ? (Boolean)v2 : null;
                        boolean bl3 = bl2 != null ? bl2 : false;
                        V v3 = inputAsMap.get("pluginType");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        this.label = 1;
                        Object object4 = PluginStatusManager.access$updatePluginInternal(this.this$0, bl, bl3, PluginType.valueOf((String)v3), VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env), (Continuation)this);
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<UpdatePluginResultDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object enableOutBoundPlugins(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof enableOutBoundPlugins.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PluginStatusManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.enableOutBoundPlugins(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = this.outboundPlugins;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl15:
                // 3 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    p = (PluginType)element$iv;
                    $i$a$-forEach-PluginStatusManager$enableOutBoundPlugins$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = ctx;
                    $continuation.L$2 = var5_8;
                    $continuation.label = 1;
                    v0 = this.updatePluginInternal(true, false, p, ctx, (Continuation<? super DataFetcherResult<UpdatePluginResultDTO>>)$continuation);
                    if (v0 != var11_5) continue;
                    return var11_5;
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-PluginStatusManager$enableOutBoundPlugins$2 = false;
                var5_8 = (Iterator<T>)$continuation.L$2;
                ctx = (RoutingContext)$continuation.L$1;
                this = (PluginStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
                ** GOTO lbl15
            }
        }
        return Boxing.boxBoolean((boolean)true);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object updatePluginInternal(boolean isPluginInstalled, boolean isDryRun, PluginType pluginType, RoutingContext ctx, Continuation<? super DataFetcherResult<UpdatePluginResultDTO>> $completion) {
        PluginMutation plugin = switch (WhenMappings.$EnumSwitchMapping$0[pluginType.ordinal()]) {
            case 1 -> new MetaCapiPluginMutation(this.configDao, this.tenantDbDao, this.pipelineDbDao, this.authzEngine);
            case 2 -> new GoogleBigQueryPluginMutation(this.configDao, this.tenantDbDao, this.pipelineDbDao, this.authzEngine);
            case 3 -> new MetaDfcaPluginMutation(this.configDao, this.authzEngine);
            default -> throw new IllegalArgumentException("Unsupported plugin type: " + pluginType);
        };
        return plugin.update(isPluginInstalled, isDryRun, ctx, $completion);
    }

    public static final /* synthetic */ Object access$updatePluginInternal(PluginStatusManager $this, boolean isPluginInstalled, boolean isDryRun, PluginType pluginType, RoutingContext ctx, Continuation $completion) {
        return $this.updatePluginInternal(isPluginInstalled, isDryRun, pluginType, ctx, (Continuation<? super DataFetcherResult<UpdatePluginResultDTO>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[PluginType.values().length];
            try {
                nArray[PluginType.META_CAPI.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[PluginType.GOOGLE_BIGQUERY.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[PluginType.META_DFCA.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

