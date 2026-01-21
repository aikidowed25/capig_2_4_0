/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns$DefaultImpls
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDataDestinationEdgeConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDataSourceEdgeConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.pipeline;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDataDestinationEdgeConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineDataSourceEdgeConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000bJ&\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000bJ.\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00162\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0019JB\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\b2\b\u0010 \u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010!J$\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0019J$\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0019J\u001e\u0010%\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010&J\u001e\u0010'\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)"}, d2={"Lcom/facebook/business/cloudbridge/config/access/pipeline/PipelineAccessDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "pipelineAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/PipelineAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/PipelineAccessPatterns;)V", "createPipelineDataDestinationEdge", "", "tenantId", "", "pipelineId", "dataSourceId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPipelineDataSourceEdge", "delete", "pipelineConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "deleteSource", "", "deleteDestination", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePipelineDataDestinationEdge", "getAllForTenant", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getById", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByPageForTenant", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "limit", "", "startKey", "filter", "pipelineType", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPipelineIdsForDataDestination", "destinationId", "getPipelineIdsForDataSource", "insert", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "Companion", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineAccessDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineAccessDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/pipeline/PipelineAccessDaoImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,145:1\n1557#2:146\n1628#2,3:147\n1557#2:150\n1628#2,3:151\n*S KotlinDebug\n*F\n+ 1 PipelineAccessDaoImpl.kt\ncom/facebook/business/cloudbridge/config/access/pipeline/PipelineAccessDaoImpl\n*L\n69#1:146\n69#1:147,3\n70#1:150\n70#1:151,3\n*E\n"})
public final class PipelineAccessDaoImpl
implements PipelineDbDao {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PipelineAccessPatterns pipelineAccessPatterns;
    public static final int MAX_ROWS = 20000;

    @Inject
    public PipelineAccessDaoImpl(@NotNull PipelineAccessPatterns pipelineAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)pipelineAccessPatterns, (String)"pipelineAccessPatterns");
        this.pipelineAccessPatterns = pipelineAccessPatterns;
    }

    @Nullable
    public Object getAllForTenant(@NotNull String tenantId, @NotNull Continuation<? super List<PipelineConfig>> $completion) {
        return PipelineAccessPatterns.DefaultImpls.loadAllTenantPipelines$default((PipelineAccessPatterns)this.pipelineAccessPatterns, (String)tenantId, (boolean)true, (int)20000, null, null, (int)24, null).getItems();
    }

    @Nullable
    public Object getByPageForTenant(@NotNull String tenantId, int limit, @Nullable String startKey, @Nullable String filter, @Nullable String pipelineType, @NotNull Continuation<? super EntityPage<PipelineConfig>> $completion) {
        return this.pipelineAccessPatterns.loadAllTenantPipelines(tenantId, true, limit, startKey, (Function1)new Function1<PipelineConfig, Boolean>(filter, pipelineType){
            final /* synthetic */ String $filter;
            final /* synthetic */ String $pipelineType;
            {
                this.$filter = $filter;
                this.$pipelineType = $pipelineType;
                super(1);
            }

            public final Boolean invoke(PipelineConfig pipelineConfig) {
                boolean bl;
                Intrinsics.checkNotNullParameter((Object)pipelineConfig, (String)"pipelineConfig");
                CharSequence charSequence = this.$filter;
                if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
                    bl = true;
                } else {
                    String string = pipelineConfig.getName();
                    bl = string != null ? StringsKt.contains((CharSequence)string, (CharSequence)this.$filter, (boolean)true) : false;
                }
                boolean nameMatches = bl;
                CharSequence charSequence2 = this.$pipelineType;
                boolean typeMatches = charSequence2 == null || StringsKt.isBlank((CharSequence)charSequence2) ? true : Intrinsics.areEqual((Object)pipelineConfig.getType(), (Object)this.$pipelineType);
                return nameMatches && typeMatches;
            }
        });
    }

    @Nullable
    public Object getById(@NotNull String tenantId, @NotNull String pipelineId, @NotNull Continuation<? super PipelineConfig> $completion) {
        return this.pipelineAccessPatterns.loadPipelineConfig(tenantId, pipelineId, true);
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object delete(@NotNull String tenantId, @NotNull PipelineConfig pipelineConfig, boolean deleteSource, boolean deleteDestination, @NotNull Continuation<? super Unit> $completion) {
        void $this$mapTo$iv$iv;
        Collection collection;
        void $this$mapTo$iv$iv2;
        Iterable $this$map$iv = pipelineConfig.getSourceConfig();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Iterable destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv2) {
            void source;
            SourceConfig sourceConfig = (SourceConfig)item$iv$iv;
            collection = destination$iv$iv;
            boolean bl = false;
            collection.add(source.getId());
        }
        List dataSourceIds = (List)destination$iv$iv;
        Iterable $this$map$iv2 = pipelineConfig.getDestinationConfig();
        boolean $i$f$map2 = false;
        destination$iv$iv = $this$map$iv2;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
        boolean $i$f$mapTo2 = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void destination;
            DestinationConfig bl = (DestinationConfig)item$iv$iv;
            collection = destination$iv$iv2;
            boolean bl2 = false;
            collection.add(destination.getId());
        }
        List dataDestinationIds = (List)destination$iv$iv2;
        this.pipelineAccessPatterns.deletePipelineConfig(tenantId, pipelineConfig.getId(), dataSourceIds, dataDestinationIds, deleteSource, deleteDestination);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object insert(@NotNull String tenantId, @NotNull PipelineConfig pipelineConfig, @NotNull Continuation<? super Unit> $completion) {
        this.pipelineAccessPatterns.storePipelineConfig(pipelineConfig, tenantId, pipelineConfig.getId());
        return Unit.INSTANCE;
    }

    @Nullable
    public Object update(@NotNull String tenantId, @NotNull PipelineConfig pipelineConfig, @NotNull Continuation<? super Unit> $completion) {
        this.pipelineAccessPatterns.storePipelineConfig(pipelineConfig, tenantId, pipelineConfig.getId());
        return Unit.INSTANCE;
    }

    @Nullable
    public Object createPipelineDataSourceEdge(@NotNull String tenantId, @NotNull String pipelineId, @NotNull String dataSourceId, @NotNull Continuation<? super Unit> $completion) {
        PipelineDataSourceEdgeConfig pipelineDataSourceEdgeConfig = new PipelineDataSourceEdgeConfig(UUID.randomUUID().toString(), true);
        this.pipelineAccessPatterns.storePipelineDataSourceEdge(pipelineDataSourceEdgeConfig, tenantId, pipelineId, dataSourceId);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object getPipelineIdsForDataSource(@NotNull String tenantId, @NotNull String dataSourceId, @NotNull Continuation<? super List<String>> $completion) {
        return this.pipelineAccessPatterns.getPipelineIdsForDataSourceId(tenantId, dataSourceId, 20000);
    }

    @Nullable
    public Object createPipelineDataDestinationEdge(@NotNull String tenantId, @NotNull String pipelineId, @NotNull String dataSourceId, @NotNull Continuation<? super Unit> $completion) {
        PipelineDataDestinationEdgeConfig pipelineDataSourceEdgeConfig = new PipelineDataDestinationEdgeConfig(UUID.randomUUID().toString(), true);
        this.pipelineAccessPatterns.storePipelineDataDestinationEdge(pipelineDataSourceEdgeConfig, tenantId, pipelineId, dataSourceId);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object deletePipelineDataDestinationEdge(@NotNull String tenantId, @NotNull String pipelineId, @NotNull String dataSourceId, @NotNull Continuation<? super Unit> $completion) {
        this.pipelineAccessPatterns.deletePipelineDataDestinationEdge(tenantId, pipelineId, dataSourceId);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object getPipelineIdsForDataDestination(@NotNull String tenantId, @NotNull String destinationId, @NotNull Continuation<? super List<String>> $completion) {
        return this.pipelineAccessPatterns.getPipelineIdsForDataDestinationId(tenantId, destinationId, 20000);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/config/access/pipeline/PipelineAccessDaoImpl$Companion;", "", "()V", "MAX_ROWS", "", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

