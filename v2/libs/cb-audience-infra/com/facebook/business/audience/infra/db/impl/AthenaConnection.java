/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.db.Connection
 *  com.facebook.business.audience.infra.db.Connection$DefaultImpls
 *  com.facebook.business.audience.infra.db.DbException
 *  com.facebook.business.audience.infra.db.ExecutionDetails
 *  com.facebook.business.audience.infra.db.Query
 *  com.facebook.business.audience.infra.db.QueryResults
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlin.time.Duration
 *  kotlinx.coroutines.DelayKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
 *  software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.athena.AthenaClient
 *  software.amazon.awssdk.services.athena.AthenaClientBuilder
 *  software.amazon.awssdk.services.athena.model.Database
 *  software.amazon.awssdk.services.athena.model.GetQueryExecutionRequest
 *  software.amazon.awssdk.services.athena.model.QueryExecutionContext$Builder
 *  software.amazon.awssdk.services.athena.model.StartQueryExecutionRequest
 *  software.amazon.awssdk.services.athena.model.WorkGroup
 */
package com.facebook.business.audience.infra.db.impl;

import com.facebook.business.audience.infra.db.Connection;
import com.facebook.business.audience.infra.db.DbException;
import com.facebook.business.audience.infra.db.ExecutionDetails;
import com.facebook.business.audience.infra.db.Query;
import com.facebook.business.audience.infra.db.QueryResults;
import com.facebook.business.audience.infra.db.impl.AthenaConnection;
import com.facebook.business.audience.infra.db.impl.AthenaCreateTableQuery;
import com.facebook.business.audience.infra.db.impl.AthenaQuery;
import com.facebook.business.audience.infra.db.impl.AthenaQueryResults;
import com.facebook.business.audience.infra.impl.AWSAudienceDatabase;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.DelayKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.athena.AthenaClient;
import software.amazon.awssdk.services.athena.AthenaClientBuilder;
import software.amazon.awssdk.services.athena.model.Database;
import software.amazon.awssdk.services.athena.model.GetQueryExecutionRequest;
import software.amazon.awssdk.services.athena.model.QueryExecutionContext;
import software.amazon.awssdk.services.athena.model.StartQueryExecutionRequest;
import software.amazon.awssdk.services.athena.model.WorkGroup;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 62\u00020\u0001:\u00016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0096@\u00a2\u0006\u0002\u0010\u0013J*\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096@\u00a2\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0016H\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00160 H\u0082@\u00a2\u0006\u0002\u0010!J2\u0010\"\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\b&\u0010'J,\u0010(\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\b)\u0010*J2\u0010+\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010,\u001a\u00020\u0019H\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\b-\u0010.J,\u0010/\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0016\u00f8\u0001\u0000\u00a2\u0006\u0004\b0\u0010*J\u0016\u00101\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013J\u001e\u00102\u001a\u0002032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u00104\u001a\u00020\u0016H\u0082@\u00a2\u0006\u0002\u00105R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00067"}, d2={"Lcom/facebook/business/audience/infra/db/impl/AthenaConnection;", "Lcom/facebook/business/audience/infra/db/Connection;", "database", "Lcom/facebook/business/audience/infra/impl/AWSAudienceDatabase;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/audience/infra/impl/AWSAudienceDatabase;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "athenaClient", "Lsoftware/amazon/awssdk/services/athena/AthenaClient;", "getAthenaClient", "()Lsoftware/amazon/awssdk/services/athena/AthenaClient;", "athenaClient$delegate", "Lkotlin/Lazy;", "close", "", "executeQuery", "Lcom/facebook/business/audience/infra/db/QueryResults;", "query", "Lcom/facebook/business/audience/infra/db/Query;", "(Lcom/facebook/business/audience/infra/db/Query;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQueryResult", "executionId", "", "pageToken", "pageSize", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasTable", "", "tableName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listTables", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newCreateTableQuery", "pollInterval", "Lkotlin/time/Duration;", "maxQueryTime", "newCreateTableQuery-VTINZ0E", "(Ljava/lang/String;Ljava/lang/String;JJ)Lcom/facebook/business/audience/infra/db/Query;", "newOptimizeTableQuery", "newOptimizeTableQuery-5qebJ5I", "(Ljava/lang/String;JJ)Lcom/facebook/business/audience/infra/db/Query;", "newQuery", "maxResultSize", "newQuery-vLdBGDU", "(Ljava/lang/String;JJI)Lcom/facebook/business/audience/infra/db/Query;", "newVacuumTableQuery", "newVacuumTableQuery-5qebJ5I", "startQuery", "waitForQueryToComplete", "Lcom/facebook/business/audience/infra/db/ExecutionDetails;", "queryExecutionId", "(Lcom/facebook/business/audience/infra/db/Query;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAthenaConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AthenaConnection.kt\ncom/facebook/business/audience/infra/db/impl/AthenaConnection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,214:1\n1#2:215\n295#3,2:216\n*S KotlinDebug\n*F\n+ 1 AthenaConnection.kt\ncom/facebook/business/audience/infra/db/impl/AthenaConnection\n*L\n206#1:216,2\n*E\n"})
public final class AthenaConnection
implements Connection {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AWSAudienceDatabase database;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final Lazy athenaClient$delegate;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public AthenaConnection(@NotNull AWSAudienceDatabase database2, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)database2, (String)"database");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.database = database2;
        this.clusterMetadata = clusterMetadata;
        this.athenaClient$delegate = LazyKt.lazy((Function0)((Function0)new Function0<AthenaClient>(this){
            final /* synthetic */ AthenaConnection this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final AthenaClient invoke() {
                return (AthenaClient)((AthenaClientBuilder)((AthenaClientBuilder)AthenaClient.builder().region(Region.of((String)AthenaConnection.access$getClusterMetadata$p(this.this$0).getClusterRegion()))).credentialsProvider((AwsCredentialsProvider)DefaultCredentialsProvider.create())).build();
            }
        }));
    }

    private final AthenaClient getAthenaClient() {
        Lazy lazy = this.athenaClient$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (AthenaClient)object;
    }

    private final Object startQuery(Query query, Continuation<? super String> $completion) {
        logger.info((Function0)new Function0<Object>(this){
            final /* synthetic */ AthenaConnection this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final Object invoke() {
                Database database2 = AthenaConnection.access$getDatabase$p(this.this$0).getDatabase();
                WorkGroup workGroup = AthenaConnection.access$getDatabase$p(this.this$0).getWorkgroup();
                return "start query, database = " + (database2 != null ? database2.name() : null) + ", workgroup = " + (workGroup != null ? workGroup.name() : null);
            }
        });
        WorkGroup workGroup = this.database.getWorkgroup();
        StartQueryExecutionRequest request = (StartQueryExecutionRequest)StartQueryExecutionRequest.builder().queryString(query.getQuery()).queryExecutionContext(arg_0 -> AthenaConnection.startQuery$lambda$0(this, arg_0)).workGroup(workGroup != null ? workGroup.name() : null).build();
        String string = this.getAthenaClient().startQueryExecution(request).queryExecutionId();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"queryExecutionId(...)");
        return string;
    }

    /*
     * Unable to fully structure code
     */
    private final Object waitForQueryToComplete(Query var1_1, String var2_2, Continuation<? super ExecutionDetails> $completion) {
        if (!($completion instanceof waitForQueryToComplete.1)) ** GOTO lbl-1000
        var13_4 = $completion;
        if ((var13_4.label & -2147483648) != 0) {
            var13_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ AthenaConnection this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AthenaConnection.access$waitForQueryToComplete(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = (int)Duration.div-LRDsOJo((long)query.getMaxQueryTime-UwyO8pc(), (long)query.getPollInterval-UwyO8pc());
                var5_8 = 0;
lbl14:
                // 2 sources

                while (var5_8 < var4_7) {
                    $i$a$-repeat-AthenaConnection$waitForQueryToComplete$2 = false;
                    request = (GetQueryExecutionRequest)GetQueryExecutionRequest.builder().queryExecutionId(queryExecutionId).build();
                    response = this.getAthenaClient().getQueryExecution(request);
                    queryExecution = response.queryExecution();
                    Intrinsics.checkNotNullExpressionValue((Object)queryExecution.status().state().toString(), (String)"toString(...)");
                    var10_13 = new String[]{"SUCCEEDED", "FAILED", "CANCELLED"};
                    if (CollectionsKt.listOf((Object[])var10_13).contains(state)) {
                        v0 = queryExecution.status().stateChangeReason();
                        if (v0 == null) {
                            v0 = "";
                        }
                        v1 = queryExecution.statistics();
                        v2 = v1 != null ? v1.engineExecutionTimeInMillis() : null;
                        v3 = v2 == null ? 0L : v2;
                        v4 = queryExecution.statistics();
                        v5 = v4 != null ? v4.dataScannedInBytes() : null;
                        v6 = v5 == null ? 0L : v5;
                        v7 = queryExecution.status().submissionDateTime();
                        v8 = queryExecution.status().completionDateTime();
                        v9 = queryExecution.statistics();
                        v10 = v9 != null ? v9.queryQueueTimeInMillis() : null;
                        v11 = v10 == null ? 0L : v10;
                        v12 = queryExecution.statistics();
                        v13 = v12 != null ? v12.queryPlanningTimeInMillis() : null;
                        v14 = v13 == null ? 0L : v13;
                        v15 = queryExecution.statistics();
                        v16 = v15 != null ? v15.serviceProcessingTimeInMillis() : null;
                        v17 = v16 == null ? 0L : v16;
                        v18 = queryExecution.resultConfiguration();
                        v19 = v18 != null ? v18.outputLocation() : null;
                        if (v19 == null) {
                            v19 = "";
                        }
                        return new ExecutionDetails(state, v0, v3, v6, v7, v8, v11, v14, v17, v19);
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = query;
                    $continuation.L$2 = queryExecutionId;
                    $continuation.I$0 = var4_7;
                    $continuation.I$1 = var5_8;
                    $continuation.label = 1;
                    v20 = DelayKt.delay-VtjQ1oo((long)query.getPollInterval-UwyO8pc(), (Continuation)$continuation);
                    if (v20 == var14_6) {
                        return var14_6;
                    }
                    ** GOTO lbl67
                }
                break;
            }
            case 1: {
                $i$a$-repeat-AthenaConnection$waitForQueryToComplete$2 = false;
                var5_8 = $continuation.I$1;
                var4_7 = $continuation.I$0;
                queryExecutionId = (String)$continuation.L$2;
                query = (Query)$continuation.L$1;
                this = (AthenaConnection)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v20 = $result;
lbl67:
                // 2 sources

                ++var5_8;
                ** GOTO lbl14
            }
        }
        AthenaConnection.logger.info((Function0)new Function0<Object>(query){
            final /* synthetic */ Query $query;
            {
                this.$query = $query;
                super(0);
            }

            public final Object invoke() {
                return "Query timed out after " + Duration.getInWholeSeconds-impl((long)this.$query.getMaxQueryTime-UwyO8pc()) + "s";
            }
        });
        throw new RuntimeException("Query timed out after " + Duration.getInWholeSeconds-impl((long)query.getMaxQueryTime-UwyO8pc()) + "s");
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public Query newQuery-vLdBGDU(@NotNull String query, long pollInterval, long maxQueryTime, int maxResultSize) {
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        return new AthenaQuery(query, pollInterval, maxQueryTime, maxResultSize, null);
    }

    @NotNull
    public Query newCreateTableQuery-VTINZ0E(@NotNull String query, @NotNull String tableName, long pollInterval, long maxQueryTime) {
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        return new AthenaCreateTableQuery(query, pollInterval, maxQueryTime, 1, tableName, this.database.getCloudResourcesInfo(), null);
    }

    @Nullable
    public Query newOptimizeTableQuery-5qebJ5I(@NotNull String tableName, long pollInterval, long maxQueryTime) {
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        String sql = "OPTIMIZE " + tableName + " REWRITE DATA USING BIN_PACK";
        return new AthenaQuery(sql, pollInterval, maxQueryTime, 1, null);
    }

    @Nullable
    public Query newVacuumTableQuery-5qebJ5I(@NotNull String tableName, long pollInterval, long maxQueryTime) {
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        String sql = "VACUUM " + tableName;
        return new AthenaQuery(sql, pollInterval, maxQueryTime, 1, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object executeQuery(@NotNull Query var1_1, @NotNull Continuation<? super QueryResults> $completion) {
        if (!($completion instanceof executeQuery.1)) ** GOTO lbl-1000
        var9_3 = $completion;
        if ((var9_3.label & -2147483648) != 0) {
            var9_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ AthenaConnection this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.executeQuery(null, (Continuation<? super QueryResults>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var3_6 = this;
                $this$executeQuery_u24lambda_u242 = var3_6;
                $i$a$-runCatching-AthenaConnection$executeQuery$2 = false;
                $continuation.L$0 = query;
                $continuation.L$1 = $this$executeQuery_u24lambda_u242;
                $continuation.label = 1;
                v0 = $this$executeQuery_u24lambda_u242.startQuery(query, (Continuation<? super String>)$continuation);
                ** if (v0 != var10_5) goto lbl24
lbl23:
                // 1 sources

                return var10_5;
lbl24:
                // 1 sources

                ** GOTO lbl33
            }
            case 1: {
                $i$a$-runCatching-AthenaConnection$executeQuery$2 = false;
                $this$executeQuery_u24lambda_u242 = (AthenaConnection)$continuation.L$1;
                query = (Query)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                executionId = (String)v0;
                $continuation.L$0 = query;
                $continuation.L$1 = $this$executeQuery_u24lambda_u242;
                $continuation.L$2 = executionId;
                $continuation.label = 2;
                v1 = $this$executeQuery_u24lambda_u242.waitForQueryToComplete(query, executionId, (Continuation<? super ExecutionDetails>)$continuation);
                ** if (v1 != var10_5) goto lbl41
lbl40:
                // 1 sources

                return var10_5;
lbl41:
                // 1 sources

                ** GOTO lbl51
            }
            case 2: {
                $i$a$-runCatching-AthenaConnection$executeQuery$2 = false;
                executionId = (String)$continuation.L$2;
                $this$executeQuery_u24lambda_u242 = (AthenaConnection)$continuation.L$1;
                query = (Query)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl51:
                    // 2 sources

                    if (!Intrinsics.areEqual((Object)(executionDetails = (ExecutionDetails)v1).getState(), (Object)"SUCCEEDED")) {
                        throw new RuntimeException("Query " + executionDetails.getState() + ": " + executionDetails.getStateChangeReason());
                    }
                    var4_7 = Result.constructor-impl((Object)new AthenaQueryResults($this$executeQuery_u24lambda_u242.getAthenaClient(), executionId, null, query.getMaxResultSize(), executionDetails));
                }
                catch (Throwable $i$a$-runCatching-AthenaConnection$executeQuery$2) {
                    var4_7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-AthenaConnection$executeQuery$2));
                }
                var3_6 = var4_7;
                v2 = Result.exceptionOrNull-impl((Object)var3_6);
                if (v2 != null) {
                    ex = var4_7 = v2;
                    $i$a$-onFailure-AthenaConnection$executeQuery$3 = false;
                    AthenaConnection.logger.error((Throwable)ex, (Function0)executeQuery.3.1.INSTANCE);
                    throw new DbException("Failed to execute query", (Throwable)ex);
                }
                ResultKt.throwOnFailure((Object)var3_6);
                return var3_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public Object getQueryResult(@NotNull String executionId, @Nullable String pageToken, @Nullable Integer pageSize, @NotNull Continuation<? super QueryResults> $completion) {
        return new AthenaQueryResults(this.getAthenaClient(), executionId, pageToken, pageSize, null);
    }

    /*
     * Unable to fully structure code
     */
    private final Object listTables(Continuation<? super List<String>> $completion) {
        if (!($completion instanceof listTables.1)) ** GOTO lbl-1000
        var8_2 = $completion;
        if ((var8_2.label & -2147483648) != 0) {
            var8_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ AthenaConnection this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return AthenaConnection.access$listTables(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                query = Connection.DefaultImpls.newQuery-vLdBGDU$default((Connection)this, (String)"SHOW TABLES", (long)0L, (long)0L, (int)0, (int)14, null);
                $continuation.label = 1;
                v0 = this.executeQuery(query, (Continuation<? super QueryResults>)$continuation);
                if (v0 == var9_4) {
                    return var9_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl21:
                // 2 sources

                results = (QueryResults)v0;
                tableNames = new ArrayList<E>();
lbl23:
                // 3 sources

                while (true) {
                    $continuation.L$0 = results;
                    $continuation.L$1 = tableNames;
                    $continuation.label = 2;
                    v1 = results.next((Continuation)$continuation);
                    if (v1 == var9_4) {
                        return var9_4;
                    }
                    ** GOTO lbl36
                    break;
                }
            }
            case 2: {
                tableNames = (List)$continuation.L$1;
                results = (QueryResults)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) ** GOTO lbl44
                if (results.get(0).getString() == null) ** GOTO lbl43
                $i$a$-let-AthenaConnection$listTables$2 = false;
                Boxing.boxBoolean((boolean)tableNames.add(it));
                ** GOTO lbl23
lbl43:
                // 1 sources

                ** continue;
lbl44:
                // 1 sources

                return tableNames;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object hasTable(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof hasTable.1)) ** GOTO lbl-1000
        var10_3 = $completion;
        if ((var10_3.label & -2147483648) != 0) {
            var10_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ AthenaConnection this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.hasTable(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = tableName;
                $continuation.label = 1;
                v0 = this.listTables((Continuation<? super List<String>>)$continuation);
                if (v0 == var11_5) {
                    return var11_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                tableName = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                $this$firstOrNull$iv = (Iterable)v0;
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    it = (String)element$iv;
                    $i$a$-firstOrNull-AthenaConnection$hasTable$2 = false;
                    if (!StringsKt.equals((String)it, (String)tableName, (boolean)true)) continue;
                    v1 = element$iv;
                    ** GOTO lbl31
                }
                v1 = null;
lbl31:
                // 2 sources

                return Boxing.boxBoolean((boolean)(v1 != null));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public void close() {
        this.getAthenaClient().close();
    }

    private static final void startQuery$lambda$0(AthenaConnection this$0, QueryExecutionContext.Builder it) {
        Database database2 = this$0.database.getDatabase();
        it.database(database2 != null ? database2.name() : null);
    }

    public static final /* synthetic */ Object access$startQuery(AthenaConnection $this, Query query, Continuation $completion) {
        return $this.startQuery(query, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ AWSAudienceDatabase access$getDatabase$p(AthenaConnection $this) {
        return $this.database;
    }

    public static final /* synthetic */ Object access$waitForQueryToComplete(AthenaConnection $this, Query query, String queryExecutionId, Continuation $completion) {
        return $this.waitForQueryToComplete(query, queryExecutionId, (Continuation<? super ExecutionDetails>)$completion);
    }

    public static final /* synthetic */ Object access$listTables(AthenaConnection $this, Continuation $completion) {
        return $this.listTables((Continuation<? super List<String>>)$completion);
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(AthenaConnection $this) {
        return $this.clusterMetadata;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/audience/infra/db/impl/AthenaConnection$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

