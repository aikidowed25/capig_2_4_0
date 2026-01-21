/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.cloudbridge.plugin.PluginType
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.Plugin;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PluginsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PluginUtilKt;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.cloudbridge.plugin.PluginType;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\u001f\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0082@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PluginsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/Plugin;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getPlugins", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPluginsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PluginsQuery\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,64:1\n13346#2,2:65\n*S KotlinDebug\n*F\n+ 1 PluginsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PluginsQuery\n*L\n30#1:65,2\n*E\n"})
public final class PluginsQuery
implements DataFetcher<CompletionStage<List<? extends Plugin>>> {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final DataFetcher<CompletionStage<List<Plugin>>> fetcher;

    @Inject
    public PluginsQuery(@NotNull CloudBridgeScopes scopes, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.configDao = configDao;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends Plugin>>, Object>(this, null){
            int label;
            final /* synthetic */ PluginsQuery this$0;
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
                        this.label = 1;
                        Object object3 = PluginsQuery.access$getPlugins(this.this$0, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<Plugin>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<List<Plugin>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    private final Object getPlugins(Continuation<? super List<Plugin>> $completion) {
        if (!($completion instanceof getPlugins.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ PluginsQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PluginsQuery.access$getPlugins(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var22_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        block0 : switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                pluginList = new ArrayList<E>();
                $this$forEach$iv = PluginType.values();
                $i$f$forEach = false;
                var6_9 = $this$forEach$iv.length;
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-PluginsQuery$getPlugins$2 = false;
                var6_9 = $continuation.I$1;
                var5_8 = $continuation.I$0;
                var12_15 = (List)$continuation.L$4;
                var11_14 = (PluginType)$continuation.L$3;
                $this$forEach$iv = (PluginType[])$continuation.L$2;
                pluginList = (List)$continuation.L$1;
                this = (PluginsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
                while (true) {
                    var13_16 = v0;
                    var16_17 = (Boolean)var13_16;
                    var17_18 = var11_14;
                    var12_15.add(new Plugin(var17_18, var16_17 != false));
                    break block0;
                    break;
                }
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-PluginsQuery$getPlugins$2 = false;
                var6_9 = $continuation.I$1;
                var5_8 = $continuation.I$0;
                var12_15 = (List)$continuation.L$4;
                var11_14 = (PluginType)$continuation.L$3;
                $this$forEach$iv = (PluginType[])$continuation.L$2;
                pluginList = (List)$continuation.L$1;
                this = (PluginsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                while (true) {
                    var13_16 = v1;
                    var18_19 = (Boolean)var13_16;
                    var19_20 = var11_14;
                    var12_15.add(new Plugin(var19_20, var18_19 != false));
                    break block0;
                    break;
                }
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-PluginsQuery$getPlugins$2 = false;
                var6_9 = $continuation.I$1;
                var5_8 = $continuation.I$0;
                var12_15 = (List)$continuation.L$4;
                var11_14 = (PluginType)$continuation.L$3;
                $this$forEach$iv = (PluginType[])$continuation.L$2;
                pluginList = (List)$continuation.L$1;
                this = (PluginsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
                while (true) {
                    var13_16 = v2;
                    var20_21 = (Boolean)var13_16;
                    var21_22 = var11_14;
                    var12_15.add(new Plugin(var21_22, var20_21 != false));
                    break block0;
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        block15: for (var5_8 = 0; var5_8 < var6_9; ++var5_8) {
            pluginType = element$iv = $this$forEach$iv[var5_8];
            $i$a$-forEach-PluginsQuery$getPlugins$2 = false;
            var10_13 = pluginType;
            switch (WhenMappings.$EnumSwitchMapping$0[var10_13.ordinal()]) {
                case 1: {
                    var11_14 = PluginType.META_CAPI;
                    var12_15 = pluginList;
                    $continuation.L$0 = this;
                    $continuation.L$1 = pluginList;
                    $continuation.L$2 = $this$forEach$iv;
                    $continuation.L$3 = var11_14;
                    $continuation.L$4 = var12_15;
                    $continuation.I$0 = var5_8;
                    $continuation.I$1 = var6_9;
                    $continuation.label = 1;
                    if ((v0 = PluginUtilKt.isMetaCapiPluginEnabled(this.configDao, (Continuation<? super Boolean>)$continuation)) != var22_4) ** continue;
                    return var22_4;
                }
                case 2: {
                    var11_14 = PluginType.GOOGLE_BIGQUERY;
                    var12_15 = pluginList;
                    $continuation.L$0 = this;
                    $continuation.L$1 = pluginList;
                    $continuation.L$2 = $this$forEach$iv;
                    $continuation.L$3 = var11_14;
                    $continuation.L$4 = var12_15;
                    $continuation.I$0 = var5_8;
                    $continuation.I$1 = var6_9;
                    $continuation.label = 2;
                    if ((v1 = PluginUtilKt.isGoogleBigQueryPluginEnabled(this.configDao, (Continuation<? super Boolean>)$continuation)) != var22_4) ** continue;
                    return var22_4;
                }
                case 3: {
                    var11_14 = PluginType.META_DFCA;
                    var12_15 = pluginList;
                    $continuation.L$0 = this;
                    $continuation.L$1 = pluginList;
                    $continuation.L$2 = $this$forEach$iv;
                    $continuation.L$3 = var11_14;
                    $continuation.L$4 = var12_15;
                    $continuation.I$0 = var5_8;
                    $continuation.I$1 = var6_9;
                    $continuation.label = 3;
                    if ((v2 = PluginUtilKt.isMetaDfcaPluginEnabled(this.configDao, (Continuation<? super Boolean>)$continuation)) != var22_4) ** continue;
                    return var22_4;
                }
                case 4: {
                    pluginList.add(new Plugin(PluginType.PARTNER_INTEGRATION, true));
                    continue block15;
                }
            }
        }
        return pluginList;
    }

    public static final /* synthetic */ Object access$getPlugins(PluginsQuery $this, Continuation $completion) {
        return $this.getPlugins((Continuation<? super List<Plugin>>)$completion);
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
            try {
                nArray[PluginType.PARTNER_INTEGRATION.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

