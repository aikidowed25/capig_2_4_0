/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.config;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.hub.graphql.data.config.ConfigCacheResultDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0019\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/config/ConfigCacheQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/config/ConfigCacheResultDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "cache", "Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageCacheWrapper;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageCacheWrapper;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ConfigCacheQuery
implements DataFetcher<CompletionStage<ConfigCacheResultDTO>> {
    @NotNull
    private final ConfigImageCacheWrapper cache;
    @NotNull
    private final DataFetcher<CompletionStage<ConfigCacheResultDTO>> fetcher;

    @Inject
    public ConfigCacheQuery(@NotNull CloudBridgeScopes scopes, @NotNull ConfigImageCacheWrapper cache2) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)cache2, (String)"cache");
        this.cache = cache2;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ConfigCacheResultDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ ConfigCacheQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                block35: {
                    block34: {
                        block33: {
                            block32: {
                                block31: {
                                    block30: {
                                        block29: {
                                            block28: {
                                                block27: {
                                                    block26: {
                                                        block25: {
                                                            var33_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                            switch (this.label) {
                                                                case 0: {
                                                                    ResultKt.throwOnFailure((Object)var1_1);
                                                                    env = (DataFetchingEnvironment)this.L$0;
                                                                    tenantId = (String)env.getArgument("tenantId");
                                                                    dataSourceId = (String)env.getArgument("dataSourceId");
                                                                    v0 = tenantId;
                                                                    if (v0 == null) break;
                                                                    var6_6 = v0;
                                                                    var7_7 = this.this$0;
                                                                    it = var6_6;
                                                                    $i$a$-let-ConfigCacheQuery$fetcher$1$pipelines$1 = false;
                                                                    this.L$0 = tenantId;
                                                                    this.L$1 = dataSourceId;
                                                                    this.label = 1;
                                                                    v1 = ConfigCacheQuery.access$getCache$p((ConfigCacheQuery)var7_7).getPipelines((String)it, (Continuation)this);
                                                                    if (v1 == var33_2) {
                                                                        return var33_2;
                                                                    }
                                                                    ** GOTO lbl27
                                                                }
                                                                case 1: {
                                                                    $i$a$-let-ConfigCacheQuery$fetcher$1$pipelines$1 = false;
                                                                    dataSourceId = (String)this.L$1;
                                                                    tenantId = (String)this.L$0;
                                                                    ResultKt.throwOnFailure((Object)$result);
                                                                    v1 = $result;
lbl27:
                                                                    // 2 sources

                                                                    v2 = (List)v1;
                                                                    break block25;
                                                                }
                                                            }
                                                            v2 = null;
                                                        }
                                                        pipelines = v2;
                                                        v3 = tenantId;
                                                        if (v3 == null) break block26;
                                                        var7_7 = v3;
                                                        it = this.this$0;
                                                        it = var7_7;
                                                        $i$a$-let-ConfigCacheQuery$fetcher$1$datasourceIds$1 = false;
                                                        this.L$0 = tenantId;
                                                        this.L$1 = dataSourceId;
                                                        this.L$2 = pipelines;
                                                        this.label = 2;
                                                        v4 = ConfigCacheQuery.access$getCache$p((ConfigCacheQuery)it).getAllSourceIdsByTenantId((String)it, (Continuation)this);
                                                        if (v4 == var33_2) {
                                                            return var33_2;
                                                        }
                                                        ** GOTO lbl54
                                                        {
                                                            case 2: {
                                                                $i$a$-let-ConfigCacheQuery$fetcher$1$datasourceIds$1 = false;
                                                                pipelines = (List)this.L$2;
                                                                dataSourceId = (String)this.L$1;
                                                                tenantId = (String)this.L$0;
                                                                ResultKt.throwOnFailure((Object)$result);
                                                                v4 = $result;
lbl54:
                                                                // 2 sources

                                                                v5 = (List)v4;
                                                                break block27;
                                                            }
                                                        }
                                                    }
                                                    v5 = null;
                                                }
                                                datasourceIds = v5;
                                                v6 = tenantId;
                                                if (v6 == null) break block28;
                                                it = v6;
                                                it = this.this$0;
                                                it = it;
                                                $i$a$-let-ConfigCacheQuery$fetcher$1$destinations$1 = false;
                                                this.L$0 = tenantId;
                                                this.L$1 = dataSourceId;
                                                this.L$2 = pipelines;
                                                this.L$3 = datasourceIds;
                                                this.label = 3;
                                                v7 = ConfigCacheQuery.access$getCache$p(it).getDataDestinations((String)it, (Continuation)this);
                                                if (v7 == var33_2) {
                                                    return var33_2;
                                                }
                                                ** GOTO lbl84
                                                {
                                                    case 3: {
                                                        $i$a$-let-ConfigCacheQuery$fetcher$1$destinations$1 = false;
                                                        datasourceIds = (List)this.L$3;
                                                        pipelines = (List)this.L$2;
                                                        dataSourceId = (String)this.L$1;
                                                        tenantId = (String)this.L$0;
                                                        ResultKt.throwOnFailure((Object)$result);
                                                        v7 = $result;
lbl84:
                                                        // 2 sources

                                                        v8 = (Map)v7;
                                                        break block29;
                                                    }
                                                }
                                            }
                                            v8 = destinations = null;
                                        }
                                        if (tenantId == null || dataSourceId == null) break block30;
                                        this.L$0 = tenantId;
                                        this.L$1 = dataSourceId;
                                        this.L$2 = pipelines;
                                        this.L$3 = datasourceIds;
                                        this.L$4 = destinations;
                                        this.label = 4;
                                        v9 = ConfigCacheQuery.access$getCache$p(this.this$0).getPipelines(tenantId, dataSourceId, (Continuation)this);
                                        if (v9 == var33_2) {
                                            return var33_2;
                                        }
                                        ** GOTO lbl109
                                        {
                                            case 4: {
                                                destinations = (Map)this.L$4;
                                                datasourceIds = (List)this.L$3;
                                                pipelines = (List)this.L$2;
                                                dataSourceId = (String)this.L$1;
                                                tenantId = (String)this.L$0;
                                                ResultKt.throwOnFailure((Object)$result);
                                                v9 = $result;
lbl109:
                                                // 2 sources

                                                v10 = (List)v9;
                                                break block31;
                                            }
                                        }
                                    }
                                    v10 = dataSourcePipelines = null;
                                }
                                if (tenantId == null || dataSourceId == null) break block32;
                                this.L$0 = dataSourceId;
                                this.L$1 = pipelines;
                                this.L$2 = datasourceIds;
                                this.L$3 = destinations;
                                this.L$4 = dataSourcePipelines;
                                this.label = 5;
                                v11 = ConfigCacheQuery.access$getCache$p(this.this$0).getDataSource(tenantId, dataSourceId, (Continuation)this);
                                if (v11 == var33_2) {
                                    return var33_2;
                                }
                                ** GOTO lbl133
                                {
                                    case 5: {
                                        dataSourcePipelines = (List)this.L$4;
                                        destinations = (Map)this.L$3;
                                        datasourceIds = (List)this.L$2;
                                        pipelines = (List)this.L$1;
                                        dataSourceId = (String)this.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v11 = $result;
lbl133:
                                        // 2 sources

                                        v12 = (DataSourceConfig)v11;
                                        break block33;
                                    }
                                }
                            }
                            v12 = null;
                        }
                        dataSource = v12;
                        v13 = dataSourceId;
                        if (v13 == null) break block34;
                        var11_18 = v13;
                        var12_19 = this.this$0;
                        it = var11_18;
                        $i$a$-let-ConfigCacheQuery$fetcher$1$tenantIdByDataSource$1 = false;
                        this.L$0 = pipelines;
                        this.L$1 = datasourceIds;
                        this.L$2 = destinations;
                        this.L$3 = dataSourcePipelines;
                        this.L$4 = dataSource;
                        this.label = 6;
                        v14 = ConfigCacheQuery.access$getCache$p(var12_19).getTenantIdByDataSource(it, (Continuation)this);
                        if (v14 == var33_2) {
                            return var33_2;
                        }
                        ** GOTO lbl164
                        {
                            case 6: {
                                $i$a$-let-ConfigCacheQuery$fetcher$1$tenantIdByDataSource$1 = false;
                                dataSource = (DataSourceConfig)this.L$4;
                                dataSourcePipelines = (List)this.L$3;
                                destinations = (Map)this.L$2;
                                datasourceIds = (List)this.L$1;
                                pipelines = (List)this.L$0;
                                ResultKt.throwOnFailure((Object)$result);
                                v14 = $result;
lbl164:
                                // 2 sources

                                v15 = (String)v14;
                                break block35;
                            }
                        }
                    }
                    v15 = null;
                }
                tenantIdByDataSource = v15;
                v16 = pipelines;
                if (v16 != null) {
                    $this$map$iv = v16;
                    $i$f$map = false;
                    $i$a$-let-ConfigCacheQuery$fetcher$1$tenantIdByDataSource$1 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var19_36 = (PipelineConfig)item$iv$iv /* !! */ ;
                        var22_40 = destination$iv$iv;
                        $i$a$-map-ConfigCacheQuery$fetcher$1$1 = false;
                        var22_40.add(it.getId());
                    }
                    v17 /* !! */  = (List)destination$iv$iv;
                } else {
                    v17 /* !! */  = CollectionsKt.emptyList();
                }
                if ((v18 = datasourceIds) == null) {
                    v18 = CollectionsKt.emptyList();
                }
                if ((v19 = destinations) != null && (v19 = v19.values()) != null) {
                    $i$f$map = (Iterable)v19;
                    var23_41 = v18;
                    var22_40 = v17 /* !! */ ;
                    $i$f$map = false;
                    destination$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (E item$iv$iv : $this$mapTo$iv$iv) {
                        $i$a$-map-ConfigCacheQuery$fetcher$1$1 = (DataDestinationConfig)item$iv$iv /* !! */ ;
                        var24_43 = destination$iv$iv;
                        $i$a$-map-ConfigCacheQuery$fetcher$1$2 = false;
                        var24_43.add(it.getId());
                    }
                    var24_43 = (List)destination$iv$iv;
                    v17 /* !! */  = var22_40;
                    v18 = var23_41;
                    v20 /* !! */  = var24_43;
                } else {
                    v20 /* !! */  = CollectionsKt.emptyList();
                }
                v21 = dataSource;
                v22 = String.valueOf(v21 != null ? Boxing.boxBoolean((boolean)v21.getEnabled()) : null);
                v23 = dataSourcePipelines;
                if (v23 != null) {
                    $this$map$iv = v23;
                    var25_44 = v22;
                    var24_43 = v20 /* !! */ ;
                    var23_41 = v18;
                    var22_40 = v17 /* !! */ ;
                    $i$f$map = false;
                    $i$f$map = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        item$iv$iv /* !! */  = (PipelineConfig)item$iv$iv /* !! */ ;
                        var26_45 = destination$iv$iv;
                        $i$a$-map-ConfigCacheQuery$fetcher$1$3 = false;
                        var26_45.add(it.getId());
                    }
                    var26_45 = (List)destination$iv$iv;
                    v17 /* !! */  = var22_40;
                    v18 = var23_41;
                    v20 /* !! */  = var24_43;
                    v22 = var25_44;
                    v24 = var26_45;
                } else {
                    v24 = CollectionsKt.emptyList();
                }
                var27_46 = String.valueOf(tenantIdByDataSource);
                var28_47 = v24;
                var29_48 = v22;
                var30_49 = v20 /* !! */ ;
                var31_50 = v18;
                var32_51 = v17 /* !! */ ;
                return new ConfigCacheResultDTO(var32_51, var31_50, var30_49, var29_48, var28_47, var27_46);
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ConfigCacheResultDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<ConfigCacheResultDTO> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ ConfigImageCacheWrapper access$getCache$p(ConfigCacheQuery $this) {
        return $this.cache;
    }
}

