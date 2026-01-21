/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.AudienceTableManager
 *  com.facebook.business.audience.infra.TableVersion
 *  com.facebook.business.audience.infra.db.Table
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.storage.daos.impl;

import com.facebook.business.audience.daos.interfaces.AudienceTableMetadataDao;
import com.facebook.business.audience.daos.query.AudienceVersioningQuery;
import com.facebook.business.audience.dos.AudienceTableMetadataDO;
import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.AudienceTableManager;
import com.facebook.business.audience.infra.TableVersion;
import com.facebook.business.audience.infra.db.Table;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.storage.daos.impl.StorageTableCreatorImpl;
import com.facebook.business.storage.daos.interfaces.StorageTableCreator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/storage/daos/impl/StorageTableCreatorImpl;", "Lcom/facebook/business/storage/daos/interfaces/StorageTableCreator;", "audienceTableMetadataDao", "Lcom/facebook/business/audience/daos/interfaces/AudienceTableMetadataDao;", "audienceTableManager", "Lcom/facebook/business/audience/infra/AudienceTableManager;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "audienceDatabase", "Lcom/facebook/business/audience/infra/AudienceDatabase;", "(Lcom/facebook/business/audience/daos/interfaces/AudienceTableMetadataDao;Lcom/facebook/business/audience/infra/AudienceTableManager;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/audience/infra/AudienceDatabase;)V", "createTables", "", "tables", "", "Lcom/facebook/business/audience/infra/db/Table;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nStorageTableCreatorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StorageTableCreatorImpl.kt\ncom/facebook/business/storage/daos/impl/StorageTableCreatorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1863#2,2:111\n*S KotlinDebug\n*F\n+ 1 StorageTableCreatorImpl.kt\ncom/facebook/business/storage/daos/impl/StorageTableCreatorImpl\n*L\n42#1:111,2\n*E\n"})
public final class StorageTableCreatorImpl
implements StorageTableCreator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AudienceTableMetadataDao audienceTableMetadataDao;
    @NotNull
    private final AudienceTableManager audienceTableManager;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final AudienceDatabase audienceDatabase;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public StorageTableCreatorImpl(@NotNull AudienceTableMetadataDao audienceTableMetadataDao, @NotNull AudienceTableManager audienceTableManager, @NotNull ClusterMetadata clusterMetadata, @NotNull AudienceDatabase audienceDatabase) {
        Intrinsics.checkNotNullParameter((Object)audienceTableMetadataDao, (String)"audienceTableMetadataDao");
        Intrinsics.checkNotNullParameter((Object)audienceTableManager, (String)"audienceTableManager");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)audienceDatabase, (String)"audienceDatabase");
        this.audienceTableMetadataDao = audienceTableMetadataDao;
        this.audienceTableManager = audienceTableManager;
        this.clusterMetadata = clusterMetadata;
        this.audienceDatabase = audienceDatabase;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object createTables(@NotNull List<Table> var1_1, @NotNull Continuation<? super Unit> $completion) {
        block18: {
            if (!($completion instanceof createTables.1)) ** GOTO lbl-1000
            var17_3 = $completion;
            if ((var17_3.label & -2147483648) != 0) {
                var17_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    /* synthetic */ Object result;
                    final /* synthetic */ StorageTableCreatorImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.createTables(null, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var18_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            block0 : switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    StorageTableCreatorImpl.logger.info((Function0)createTables.2.INSTANCE);
                    if (this.clusterMetadata.getClusterType() != ClusterType.AWS_EKS) {
                        StorageTableCreatorImpl.logger.info((Function0)new Function0<Object>(this){
                            final /* synthetic */ StorageTableCreatorImpl this$0;
                            {
                                this.this$0 = $receiver;
                                super(0);
                            }

                            public final Object invoke() {
                                return "custom audience is not available on " + StorageTableCreatorImpl.access$getClusterMetadata$p(this.this$0).getClusterType() + " ";
                            }
                        });
                        return Unit.INSTANCE;
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = tables;
                    $continuation.label = 1;
                    v0 = this.audienceDatabase.hasDatabase((Continuation)$continuation);
                    if (v0 == var18_5) {
                        return var18_5;
                    }
                    ** GOTO lbl28
                }
                case 1: {
                    tables = (List)$continuation.L$1;
                    this = (StorageTableCreatorImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl28:
                    // 2 sources

                    if (!((Boolean)v0).booleanValue()) {
                        StorageTableCreatorImpl.logger.info((Function0)createTables.4.INSTANCE);
                        return Unit.INSTANCE;
                    }
                    $this$forEach$iv = tables;
                    $i$f$forEach = false;
                    var5_8 = $this$forEach$iv.iterator();
lbl34:
                    // 3 sources

                    while (var5_8.hasNext()) {
                        element$iv = var5_8.next();
                        table = (Table)element$iv;
                        $i$a$-forEach-StorageTableCreatorImpl$createTables$5 = false;
                        if (this.audienceTableMetadataDao.getTableMetadataByName(table.getName()) == null) break block0;
                        $i$a$-let-StorageTableCreatorImpl$createTables$5$1 = false;
                        if (table.getVersion() >= metadata.getVersion()) ** GOTO lbl48
                        StorageTableCreatorImpl.logger.info((Function0)new Function0<Object>(table, metadata){
                            final /* synthetic */ Table $table;
                            final /* synthetic */ AudienceTableMetadataDO $metadata;
                            {
                                this.$table = $table;
                                this.$metadata = $metadata;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Table " + this.$table.getName() + " version (" + this.$table.getVersion() + ") is less than metadata version (" + this.$metadata.getVersion() + "), removing metadata";
                            }
                        });
                        this.audienceTableMetadataDao.deleteTableMetadata(table.getName());
                        this.audienceTableMetadataDao.createTableMetadata(table.getName(), table.getVersion());
                        StorageTableCreatorImpl.logger.info((Function0)new Function0<Object>(table){
                            final /* synthetic */ Table $table;
                            {
                                this.$table = $table;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Metadata re-created for table " + this.$table.getName() + " with version " + this.$table.getVersion();
                            }
                        });
                        ** GOTO lbl77
lbl48:
                        // 1 sources

                        if (table.getVersion() <= metadata.getVersion()) ** GOTO lbl77
                        StorageTableCreatorImpl.logger.info((Function0)new Function0<Object>(table, metadata){
                            final /* synthetic */ Table $table;
                            final /* synthetic */ AudienceTableMetadataDO $metadata;
                            {
                                this.$table = $table;
                                this.$metadata = $metadata;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Table " + this.$table.getName() + " has " + this.$metadata.getVersion() + " but the latest version is " + this.$table.getVersion() + ", updating";
                            }
                        });
                        queries = AudienceVersioningQuery.INSTANCE.getAllUpdatesQuery(table, metadata.getVersion());
                        tableVersions = CollectionsKt.listOf((Object)new TableVersion(table.getVersion(), table, queries));
                        $continuation.L$0 = this;
                        $continuation.L$1 = var5_8;
                        $continuation.L$2 = table;
                        $continuation.L$3 = metadata;
                        $continuation.label = 2;
                        v1 = this.audienceTableManager.updateTableVersion(tableVersions, (Continuation)$continuation);
                        if (v1 == var18_5) {
                            return var18_5;
                        }
                        ** GOTO lbl72
                    }
                    break;
                }
                case 2: {
                    $i$f$forEach = false;
                    $i$a$-forEach-StorageTableCreatorImpl$createTables$5 = false;
                    $i$a$-let-StorageTableCreatorImpl$createTables$5$1 = false;
                    metadata = (AudienceTableMetadataDO)$continuation.L$3;
                    table = (Table)$continuation.L$2;
                    var5_8 = (Iterator<T>)$continuation.L$1;
                    this = (StorageTableCreatorImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl72:
                    // 2 sources

                    if ((newVersion = Math.max(highestAttainedVersion = ((Number)v1).intValue(), metadata.getVersion())) != metadata.getVersion()) {
                        StorageTableCreatorImpl.logger.info((Function0)new Function0<Object>(table, newVersion, metadata){
                            final /* synthetic */ Table $table;
                            final /* synthetic */ int $newVersion;
                            final /* synthetic */ AudienceTableMetadataDO $metadata;
                            {
                                this.$table = $table;
                                this.$newVersion = $newVersion;
                                this.$metadata = $metadata;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Table " + this.$table.getName() + " updated to version " + this.$newVersion + " (from " + this.$metadata.getVersion() + ")";
                            }
                        });
                        this.audienceTableMetadataDao.updateTableMetadata(new AudienceTableMetadataDO(metadata.getName(), newVersion, metadata.getLastModifiedOn(), metadata.getCreatedOn(), metadata.getStatus()));
                    }
lbl77:
                    // 5 sources

                    v2 = Unit.INSTANCE;
                    break block18;
                }
            }
            v2 = null;
        }
        if (v2 != null) ** GOTO lbl34
        $this$createTables_u24lambda_u242_u24lambda_u241 = this;
        $i$a$-run-StorageTableCreatorImpl$createTables$5$2 = false;
        $continuation.L$0 = this;
        $continuation.L$1 = var5_8;
        $continuation.L$2 = table;
        $continuation.L$3 = $this$createTables_u24lambda_u242_u24lambda_u241;
        $continuation.label = 3;
        v3 = $this$createTables_u24lambda_u242_u24lambda_u241.audienceTableManager.hasTable(table.getName(), (Continuation)$continuation);
        if (v3 == var18_5) {
            return var18_5;
        }
        ** GOTO lbl103
        {
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-StorageTableCreatorImpl$createTables$5 = false;
                $i$a$-run-StorageTableCreatorImpl$createTables$5$2 = false;
                $this$createTables_u24lambda_u242_u24lambda_u241 = (StorageTableCreatorImpl)$continuation.L$3;
                table = (Table)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (StorageTableCreatorImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl103:
                // 2 sources

                if (!((Boolean)v3).booleanValue()) {
                    StorageTableCreatorImpl.logger.info((Function0)new Function0<Object>(table){
                        final /* synthetic */ Table $table;
                        {
                            this.$table = $table;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Table " + this.$table.getName() + " does not exist, creating it";
                        }
                    });
                    $continuation.L$0 = this;
                    $continuation.L$1 = var5_8;
                    $continuation.L$2 = table;
                    $continuation.L$3 = $this$createTables_u24lambda_u242_u24lambda_u241;
                    $continuation.label = 4;
                    v4 = $this$createTables_u24lambda_u242_u24lambda_u241.audienceTableManager.createAudienceTables(CollectionsKt.listOf((Object)table), (Continuation)$continuation);
                    if (v4 == var18_5) {
                        return var18_5;
                    }
                }
                ** GOTO lbl124
            }
            case 4: {
                $i$f$forEach = false;
                $i$a$-forEach-StorageTableCreatorImpl$createTables$5 = false;
                $i$a$-run-StorageTableCreatorImpl$createTables$5$2 = false;
                $this$createTables_u24lambda_u242_u24lambda_u241 = (StorageTableCreatorImpl)$continuation.L$3;
                table = (Table)$continuation.L$2;
                var5_8 = (Iterator)$continuation.L$1;
                this = (StorageTableCreatorImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl124:
                // 2 sources

                $this$createTables_u24lambda_u242_u24lambda_u241.audienceTableMetadataDao.createTableMetadata(table.getName(), 1);
                StorageTableCreatorImpl.logger.info((Function0)new Function0<Object>(table){
                    final /* synthetic */ Table $table;
                    {
                        this.$table = $table;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Metadata created for table " + this.$table.getName();
                    }
                });
                ** GOTO lbl34
            }
        }
        StorageTableCreatorImpl.logger.info((Function0)createTables.6.INSTANCE);
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(StorageTableCreatorImpl $this) {
        return $this.clusterMetadata;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/storage/daos/impl/StorageTableCreatorImpl$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.audience.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

