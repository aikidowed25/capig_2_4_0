/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.coroutines.Continuation
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra;

import com.facebook.business.audience.infra.db.Query;
import com.facebook.business.cloudbridge.config.access.AudienceRecordData;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u000eJH\u0010\u0002\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00032\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\fJH\u0010\r\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00032\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\f\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/audience/infra/AudienceFetcher;", "", "loadAudienceChangesRecords", "Lkotlin/Pair;", "", "Lcom/facebook/business/cloudbridge/config/access/AudienceRecordData;", "", "ruleId", "pageToken", "pageSize", "", "queryString", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadAudienceRecords", "QueryType", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public interface AudienceFetcher {
    @Nullable
    public Object loadAudienceRecords(@NotNull String var1, @Nullable String var2, int var3, @NotNull String var4, @NotNull Continuation<? super Pair<? extends Iterator<AudienceRecordData>, String>> var5);

    @Nullable
    public Object loadAudienceChangesRecords(@NotNull String var1, @Nullable String var2, int var3, @NotNull String var4, @NotNull Continuation<? super Pair<? extends Iterator<AudienceRecordData>, String>> var5);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object loadAudienceRecords$default(AudienceFetcher audienceFetcher, String string, String string2, int n, String string3, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAudienceRecords");
            }
            if ((n2 & 2) != 0) {
                string2 = null;
            }
            if ((n2 & 4) != 0) {
                n = Query.Companion.getDEFAULT_MAX_RESULT_SIZE();
            }
            return audienceFetcher.loadAudienceRecords(string, string2, n, string3, (Continuation<? super Pair<? extends Iterator<AudienceRecordData>, String>>)continuation);
        }

        public static /* synthetic */ Object loadAudienceChangesRecords$default(AudienceFetcher audienceFetcher, String string, String string2, int n, String string3, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadAudienceChangesRecords");
            }
            if ((n2 & 2) != 0) {
                string2 = null;
            }
            if ((n2 & 4) != 0) {
                n = Query.Companion.getDEFAULT_MAX_RESULT_SIZE();
            }
            return audienceFetcher.loadAudienceChangesRecords(string, string2, n, string3, (Continuation<? super Pair<? extends Iterator<AudienceRecordData>, String>>)continuation);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/audience/infra/AudienceFetcher$QueryType;", "", "(Ljava/lang/String;I)V", "ALL_AUDIENCE", "AUDIENCE_DELTA", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
    public static final class QueryType
    extends Enum<QueryType> {
        public static final /* enum */ QueryType ALL_AUDIENCE = new QueryType();
        public static final /* enum */ QueryType AUDIENCE_DELTA = new QueryType();
        private static final /* synthetic */ QueryType[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        public static QueryType[] values() {
            return (QueryType[])$VALUES.clone();
        }

        public static QueryType valueOf(String value) {
            return Enum.valueOf(QueryType.class, value);
        }

        @NotNull
        public static EnumEntries<QueryType> getEntries() {
            return $ENTRIES;
        }

        static {
            $VALUES = queryTypeArray = new QueryType[]{QueryType.ALL_AUDIENCE, QueryType.AUDIENCE_DELTA};
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        }
    }
}

