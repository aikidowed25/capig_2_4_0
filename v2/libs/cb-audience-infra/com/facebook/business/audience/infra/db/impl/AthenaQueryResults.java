/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.db.ExecutionDetails
 *  com.facebook.business.audience.infra.db.QueryResults
 *  com.facebook.business.audience.infra.db.Value
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.services.athena.AthenaClient
 *  software.amazon.awssdk.services.athena.model.ColumnInfo
 *  software.amazon.awssdk.services.athena.model.Datum
 *  software.amazon.awssdk.services.athena.model.GetQueryResultsRequest
 *  software.amazon.awssdk.services.athena.model.GetQueryResultsResponse
 *  software.amazon.awssdk.services.athena.model.Row
 *  software.amazon.awssdk.services.athena.paginators.GetQueryResultsIterable
 */
package com.facebook.business.audience.infra.db.impl;

import com.facebook.business.audience.infra.db.ExecutionDetails;
import com.facebook.business.audience.infra.db.QueryResults;
import com.facebook.business.audience.infra.db.Value;
import com.facebook.business.audience.infra.db.impl.AthenaQueryResults;
import com.facebook.business.audience.infra.db.impl.AthenaValue;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.services.athena.AthenaClient;
import software.amazon.awssdk.services.athena.model.ColumnInfo;
import software.amazon.awssdk.services.athena.model.Datum;
import software.amazon.awssdk.services.athena.model.GetQueryResultsRequest;
import software.amazon.awssdk.services.athena.model.GetQueryResultsResponse;
import software.amazon.awssdk.services.athena.model.Row;
import software.amazon.awssdk.services.athena.paginators.GetQueryResultsIterable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 12\u00020\u0001:\u00011B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\bH\u0016J\u0010\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u0005H\u0016J\u0010\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0005H\u0016J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fH\u0016J\b\u0010'\u001a\u00020\u0005H\u0016J\n\u0010(\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010)\u001a\u00020\u0019H\u0016J\b\u0010*\u001a\u00020\u0019H\u0016J\u000e\u0010+\u001a\u00020\u0019H\u0096@\u00a2\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0001H\u0096@\u00a2\u0006\u0002\u00100R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00062"}, d2={"Lcom/facebook/business/audience/infra/db/impl/AthenaQueryResults;", "Lcom/facebook/business/audience/infra/db/QueryResults;", "athenaClient", "Lsoftware/amazon/awssdk/services/athena/AthenaClient;", "executionId", "", "pageToken", "pageSize", "", "executionDetails", "Lcom/facebook/business/audience/infra/db/ExecutionDetails;", "(Lsoftware/amazon/awssdk/services/athena/AthenaClient;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/facebook/business/audience/infra/db/ExecutionDetails;)V", "columnIndexMap", "", "columnNames", "", "columnTypes", "currentPageRowIterator", "", "Lsoftware/amazon/awssdk/services/athena/model/Row;", "currentRow", "Lcom/facebook/business/audience/infra/db/impl/AthenaValue;", "getExecutionDetails", "()Lcom/facebook/business/audience/infra/db/ExecutionDetails;", "isFirstPage", "", "isFirstRow", "nextPageToken", "pageIterator", "Lsoftware/amazon/awssdk/services/athena/model/GetQueryResultsResponse;", "get", "Lcom/facebook/business/audience/infra/db/Value;", "index", "getByName", "name", "getColumnIndex", "columnName", "getColumnNames", "getColumnTypes", "getExecutionId", "getNextPageToken", "hasNextPage", "isEndOfPage", "next", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outputQueryResults", "", "results", "(Lcom/facebook/business/audience/infra/db/QueryResults;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAthenaQueryResults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AthenaQueryResults.kt\ncom/facebook/business/audience/infra/db/impl/AthenaQueryResults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,256:1\n1#2:257\n1557#3:258\n1628#3,3:259\n1557#3:262\n1628#3,3:263\n1567#3:266\n1598#3,4:267\n1567#3:271\n1598#3,4:272\n*S KotlinDebug\n*F\n+ 1 AthenaQueryResults.kt\ncom/facebook/business/audience/infra/db/impl/AthenaQueryResults\n*L\n76#1:258\n76#1:259,3\n77#1:262\n77#1:263,3\n78#1:266\n78#1:267,4\n158#1:271\n158#1:272,4\n*E\n"})
public final class AthenaQueryResults
implements QueryResults {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final ExecutionDetails executionDetails;
    @NotNull
    private final List<String> columnNames;
    @NotNull
    private final List<String> columnTypes;
    @NotNull
    private final Map<String, Integer> columnIndexMap;
    @NotNull
    private final Iterator<GetQueryResultsResponse> pageIterator;
    @NotNull
    private Iterator<Row> currentPageRowIterator;
    @Nullable
    private List<AthenaValue> currentRow;
    private boolean isFirstRow;
    @NotNull
    private final String executionId;
    @Nullable
    private String nextPageToken;
    private boolean isFirstPage;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    private static final int MAX_PAGE_SIZE = 1000;

    /*
     * WARNING - void declaration
     */
    public AthenaQueryResults(@NotNull AthenaClient athenaClient2, @NotNull String executionId, @Nullable String pageToken, @Nullable Integer pageSize, @Nullable ExecutionDetails executionDetails) {
        int n;
        Object object;
        String it;
        Intrinsics.checkNotNullParameter((Object)athenaClient2, (String)"athenaClient");
        Intrinsics.checkNotNullParameter((Object)executionId, (String)"executionId");
        this.executionDetails = executionDetails;
        this.isFirstRow = true;
        this.isFirstPage = true;
        this.executionId = executionId;
        String string = pageToken;
        if (string != null) {
            it = string;
            boolean bl = false;
            this.isFirstPage = false;
        }
        String $this$_init__u24lambda_u242 = it = GetQueryResultsRequest.builder().queryExecutionId(executionId);
        int n2 = 0;
        String string2 = pageToken;
        if (string2 != null) {
            String it2 = string2;
            boolean bl = false;
            $this$_init__u24lambda_u242.nextToken(it2);
        }
        String string3 = it;
        Integer n3 = pageSize;
        if (n3 != null) {
            void it3;
            n2 = ((Number)n3).intValue();
            object = string3;
            boolean bl = false;
            int n4 = Math.min(MAX_PAGE_SIZE, (int)it3);
            string3 = object;
            n = n4;
        } else {
            n = MAX_PAGE_SIZE;
        }
        GetQueryResultsRequest request = (GetQueryResultsRequest)string3.maxResults(Integer.valueOf(n)).build();
        GetQueryResultsIterable getQueryResultsIterable = athenaClient2.getQueryResultsPaginator(request);
        Intrinsics.checkNotNullExpressionValue((Object)getQueryResultsIterable, (String)"getQueryResultsPaginator(...)");
        GetQueryResultsIterable resultsIterable = getQueryResultsIterable;
        Iterator iterator = resultsIterable.iterator();
        Intrinsics.checkNotNullExpressionValue((Object)iterator, (String)"iterator(...)");
        this.pageIterator = iterator;
        if (this.pageIterator.hasNext()) {
            void $this$mapIndexedTo$iv$iv;
            void $this$mapIndexed$iv;
            ColumnInfo it4;
            Iterable $this$mapTo$iv$iv;
            Iterable $this$map$iv;
            GetQueryResultsResponse firstPage = this.pageIterator.next();
            this.nextPageToken = firstPage.nextToken();
            List columnInfo = firstPage.resultSet().resultSetMetadata().columnInfo();
            Intrinsics.checkNotNull((Object)columnInfo);
            Iterable bl = columnInfo;
            object = this;
            boolean $i$f$map = false;
            void var12_21 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                ColumnInfo columnInfo2 = (ColumnInfo)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl2 = false;
                collection.add(it4.name());
            }
            ((AthenaQueryResults)object).columnNames = (List)destination$iv$iv;
            $this$map$iv = columnInfo;
            object = this;
            $i$f$map = false;
            $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                it4 = (ColumnInfo)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl3 = false;
                collection.add(it4.type());
            }
            ((AthenaQueryResults)object).columnTypes = (List)destination$iv$iv;
            $this$map$iv = this.columnNames;
            object = this;
            boolean $i$f$mapIndexed = false;
            $this$mapTo$iv$iv = $this$mapIndexed$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$mapIndexed$iv, (int)10));
            boolean $i$f$mapIndexedTo = false;
            int index$iv$iv = 0;
            for (Object item$iv$iv : $this$mapIndexedTo$iv$iv) {
                void index;
                void name;
                int n5;
                if ((n5 = index$iv$iv++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String string4 = (String)item$iv$iv;
                int n6 = n5;
                Collection collection = destination$iv$iv;
                boolean bl4 = false;
                collection.add(TuplesKt.to((Object)name, (Object)((int)index)));
            }
            ((AthenaQueryResults)object).columnIndexMap = MapsKt.toMap((Iterable)((List)destination$iv$iv));
            this.currentPageRowIterator = firstPage.resultSet().rows().iterator();
        } else {
            this.columnNames = CollectionsKt.emptyList();
            this.columnTypes = CollectionsKt.emptyList();
            this.columnIndexMap = MapsKt.emptyMap();
            this.currentPageRowIterator = CollectionsKt.emptyList().iterator();
        }
    }

    @Nullable
    public ExecutionDetails getExecutionDetails() {
        return this.executionDetails;
    }

    @NotNull
    public List<String> getColumnNames() {
        return CollectionsKt.toList((Iterable)this.columnNames);
    }

    @NotNull
    public List<String> getColumnTypes() {
        return CollectionsKt.toList((Iterable)this.columnTypes);
    }

    public int getColumnIndex(@NotNull String columnName) {
        Intrinsics.checkNotNullParameter((Object)columnName, (String)"columnName");
        Integer n = this.columnIndexMap.get(columnName);
        return n != null ? n : -1;
    }

    @NotNull
    public Value get(int index) {
        List<AthenaValue> list = this.currentRow;
        return list != null && (list = list.get(index)) != null ? (Value)list : (Value)new AthenaValue("unknown", null);
    }

    @NotNull
    public Value getByName(@NotNull String name) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        int index = this.getColumnIndex(name);
        if (index == -1) {
            throw new IllegalStateException("column " + name + " is not found");
        }
        return this.get(index);
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    public Object next(@NotNull Continuation<? super Boolean> $completion) {
        while (true) {
            if (this.currentPageRowIterator.hasNext()) {
                void $this$mapIndexedTo$iv$iv;
                void $this$mapIndexed$iv;
                Row row = this.currentPageRowIterator.next();
                if (this.isFirstPage && this.isFirstRow) {
                    this.isFirstRow = false;
                    continue;
                }
                List list = row.data();
                Intrinsics.checkNotNullExpressionValue((Object)list, (String)"data(...)");
                Iterable iterable = list;
                AthenaQueryResults athenaQueryResults = this;
                boolean $i$f$mapIndexed = false;
                void var5_6 = $this$mapIndexed$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$mapIndexed$iv, (int)10));
                boolean $i$f$mapIndexedTo = false;
                int index$iv$iv = 0;
                for (Object item$iv$iv : $this$mapIndexedTo$iv$iv) {
                    void datum;
                    String string;
                    void index;
                    int n;
                    if ((n = index$iv$iv++) < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Datum datum2 = (Datum)item$iv$iv;
                    int n2 = n;
                    Collection collection = destination$iv$iv;
                    boolean bl = false;
                    List<String> list2 = this.columnTypes;
                    boolean bl2 = false <= index ? index < list2.size() : false;
                    if (bl2) {
                        string = list2.get((int)index);
                    } else {
                        void it = index;
                        boolean bl3 = false;
                        string = "unknown";
                    }
                    String string2 = datum.varCharValue();
                    String string3 = string;
                    collection.add(new AthenaValue(string3, string2));
                }
                athenaQueryResults.currentRow = (List)destination$iv$iv;
                return Boxing.boxBoolean((boolean)true);
            }
            if (!this.pageIterator.hasNext()) break;
            GetQueryResultsResponse nextPage = this.pageIterator.next();
            this.nextPageToken = nextPage.nextToken();
            this.currentPageRowIterator = nextPage.resultSet().rows().iterator();
            this.isFirstRow = true;
        }
        this.currentRow = null;
        return Boxing.boxBoolean((boolean)false);
    }

    @Nullable
    public String getNextPageToken() {
        return this.nextPageToken;
    }

    @NotNull
    public String getExecutionId() {
        return this.executionId;
    }

    public boolean isEndOfPage() {
        return !this.currentPageRowIterator.hasNext();
    }

    public boolean hasNextPage() {
        return this.pageIterator.hasNext();
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object outputQueryResults(@NotNull QueryResults var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof outputQueryResults.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ AthenaQueryResults this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.outputQueryResults(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = results.getExecutionDetails();
                if (v0 != null) {
                    details = v0;
                    $i$a$-let-AthenaQueryResults$outputQueryResults$2 = false;
                    AthenaQueryResults.logger.info((Function0)new Function0<Object>(details){
                        final /* synthetic */ ExecutionDetails $details;
                        {
                            this.$details = $details;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Query state: " + this.$details.getState();
                        }
                    });
                    AthenaQueryResults.logger.info((Function0)new Function0<Object>(details){
                        final /* synthetic */ ExecutionDetails $details;
                        {
                            this.$details = $details;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Query data scanned: " + this.$details.getDataScannedBytes() + " bytes";
                        }
                    });
                    AthenaQueryResults.logger.info((Function0)new Function0<Object>(details){
                        final /* synthetic */ ExecutionDetails $details;
                        {
                            this.$details = $details;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Query duration: " + this.$details.getTotalExecutionTimeMs() + " ms";
                        }
                    });
                }
                AthenaQueryResults.logger.info((Function0)new Function0<Object>(results){
                    final /* synthetic */ QueryResults $results;
                    {
                        this.$results = $results;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Column names: " + CollectionsKt.joinToString$default((Iterable)this.$results.getColumnNames(), (CharSequence)",", (CharSequence)"[", (CharSequence)"]", (int)0, null, null, (int)56, null);
                    }
                });
                cols = results.getColumnNames().size();
lbl23:
                // 2 sources

                while (true) {
                    $continuation.L$0 = results;
                    $continuation.I$0 = cols;
                    $continuation.label = 1;
                    v1 = results.next((Continuation)$continuation);
                    if (v1 == var9_5) {
                        return var9_5;
                    }
                    ** GOTO lbl36
                    break;
                }
            }
            case 1: {
                cols = $continuation.I$0;
                results = (QueryResults)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                if (((Boolean)v1).booleanValue()) {
                    vals = new ArrayList<E>();
                    for (i = 0; i < cols; ++i) {
                        v = results.get(i);
                        v2 = v.getString();
                        if (v2 == null) {
                            v2 = "null";
                        }
                        vals.add(v2);
                    }
                    AthenaQueryResults.logger.info((Function0)new Function0<Object>((List<String>)vals){
                        final /* synthetic */ List<String> $vals;
                        {
                            this.$vals = $vals;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Row values: " + CollectionsKt.joinToString$default((Iterable)this.$vals, (CharSequence)",", (CharSequence)"[", (CharSequence)"]", (int)0, null, null, (int)56, null);
                        }
                    });
                    ** continue;
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/audience/infra/db/impl/AthenaQueryResults$Companion;", "", "()V", "MAX_PAGE_SIZE", "", "getMAX_PAGE_SIZE", "()I", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public final int getMAX_PAGE_SIZE() {
            return MAX_PAGE_SIZE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

