/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceFetcher$QueryType
 *  com.facebook.business.audience.infra.db.QueryResults
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData$Action
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$IntRef
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.impl.utils;

import com.facebook.business.audience.infra.AudienceFetcher;
import com.facebook.business.audience.infra.db.QueryResults;
import com.facebook.business.audience.infra.impl.utils.AudienceQueryHelper;
import com.facebook.business.cloudbridge.config.access.AudienceRecordData;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/audience/infra/impl/utils/AudienceQueryHelper;", "", "()V", "logger", "Lmu/KLogger;", "getAudienceSize", "", "audienceResult", "Lcom/facebook/business/audience/infra/db/QueryResults;", "toAudienceRecordDataIterator", "Lcom/facebook/business/audience/infra/impl/utils/AudienceQueryHelper$AudienceRecordDataResult;", "audienceFetchingQueryType", "Lcom/facebook/business/audience/infra/AudienceFetcher$QueryType;", "AudienceRecordDataResult", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
public final class AudienceQueryHelper {
    @NotNull
    public static final AudienceQueryHelper INSTANCE = new AudienceQueryHelper();
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    private AudienceQueryHelper() {
    }

    @NotNull
    public final AudienceRecordDataResult toAudienceRecordDataIterator(@NotNull QueryResults audienceResult, @NotNull AudienceFetcher.QueryType audienceFetchingQueryType) {
        Intrinsics.checkNotNullParameter((Object)audienceResult, (String)"audienceResult");
        Intrinsics.checkNotNullParameter((Object)audienceFetchingQueryType, (String)"audienceFetchingQueryType");
        logger.info((Function0)new Function0<Object>(audienceFetchingQueryType){
            final /* synthetic */ AudienceFetcher.QueryType $audienceFetchingQueryType;
            {
                this.$audienceFetchingQueryType = $audienceFetchingQueryType;
                super(0);
            }

            public final Object invoke() {
                return "Starting to map query results to AudienceRecordData with query type: " + this.$audienceFetchingQueryType;
            }
        });
        List audienceList = new ArrayList();
        Ref.IntRef recordCount = new Ref.IntRef();
        while (!audienceResult.isEndOfPage()) {
            Instant instant;
            String string;
            String string2;
            BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(audienceResult, null){
                int label;
                final /* synthetic */ QueryResults $audienceResult;
                {
                    this.$audienceResult = $audienceResult;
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
                            Object object3 = this.$audienceResult.next((Continuation)this);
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

                public final Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            AudienceRecordData.Action audienceAction = AudienceRecordData.Action.ADD;
            long timestamp = 0L;
            if (audienceFetchingQueryType == AudienceFetcher.QueryType.AUDIENCE_DELTA) {
                if (Intrinsics.areEqual((Object)audienceResult.getByName("action").getString(), (Object)"DELETE")) {
                    audienceAction = AudienceRecordData.Action.REMOVE;
                }
                Long l = audienceResult.getByName("created_on").getLong();
                if (l == null) {
                    break;
                }
                timestamp = l;
            } else {
                Long l = audienceResult.getByName("last_updated").getLong();
                if (l == null) {
                    break;
                }
                timestamp = l;
            }
            if (audienceResult.getByName("data_key").getString() == null || audienceResult.getByName("rule_id").getString() == null) break;
            Intrinsics.checkNotNullExpressionValue((Object)Instant.EPOCH.plus(Duration.ofSeconds(timestamp / (long)1000000, (int)(timestamp % (long)1000000))), (String)"plus(...)");
            Long l = audienceResult.getByName("birth_year").getLong();
            Long l2 = audienceResult.getByName("birth_month").getLong();
            Long l3 = audienceResult.getByName("birth_day").getLong();
            String string3 = audienceResult.getByName("event_name").getString();
            String string4 = audienceResult.getByName("external_id").getString();
            String string5 = audienceResult.getByName("client_session_id").getString();
            String string6 = audienceResult.getByName("sgw_entity_id").getString();
            String string7 = audienceResult.getByName("gender").getString();
            Integer n = l3 != null ? Integer.valueOf((int)l3.longValue()) : null;
            Integer n2 = l2 != null ? Integer.valueOf((int)l2.longValue()) : null;
            Integer n3 = l != null ? Integer.valueOf((int)l.longValue()) : null;
            String string8 = audienceResult.getByName("country").getString();
            String string9 = audienceResult.getByName("state").getString();
            String string10 = audienceResult.getByName("city").getString();
            String string11 = audienceResult.getByName("zip_code").getString();
            String string12 = audienceResult.getByName("first_initial").getString();
            String string13 = audienceResult.getByName("last_name").getString();
            String string14 = audienceResult.getByName("first_name").getString();
            String string15 = audienceResult.getByName("madid").getString();
            String string16 = audienceResult.getByName("phone").getString();
            String string17 = audienceResult.getByName("email").getString();
            AudienceRecordData.Action action = audienceAction;
            audienceList.add(new AudienceRecordData(string2, string, instant, action, string17, string16, string15, string14, string13, string12, string11, string10, string9, string8, n3, n2, n, string7, string6, string5, string4, string3));
            int n4 = recordCount.element;
            recordCount.element = n4 + 1;
        }
        logger.info((Function0)new Function0<Object>(recordCount, (List<AudienceRecordData>)audienceList){
            final /* synthetic */ Ref.IntRef $recordCount;
            final /* synthetic */ List<AudienceRecordData> $audienceList;
            {
                this.$recordCount = $recordCount;
                this.$audienceList = $audienceList;
                super(0);
            }

            public final Object invoke() {
                return "Completed mapping query results: processed " + this.$recordCount.element + " records, returning " + this.$audienceList.size() + " audience records";
            }
        });
        return new AudienceRecordDataResult(audienceList.iterator(), recordCount.element);
    }

    public final long getAudienceSize(@NotNull QueryResults audienceResult) {
        Intrinsics.checkNotNullParameter((Object)audienceResult, (String)"audienceResult");
        BuildersKt.runBlocking$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Boolean>, Object>(audienceResult, null){
            int label;
            final /* synthetic */ QueryResults $audienceResult;
            {
                this.$audienceResult = $audienceResult;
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
                        Object object3 = this.$audienceResult.next((Continuation)this);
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

            public final Object invoke(CoroutineScope p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)1, null);
        Long l = audienceResult.getByName("count").getLong();
        return l != null ? l : 0L;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/audience/infra/impl/utils/AudienceQueryHelper$AudienceRecordDataResult;", "", "iterator", "", "Lcom/facebook/business/cloudbridge/config/access/AudienceRecordData;", "count", "", "(Ljava/util/Iterator;I)V", "getCount", "()I", "getIterator", "()Ljava/util/Iterator;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
    public static final class AudienceRecordDataResult {
        @NotNull
        private final Iterator<AudienceRecordData> iterator;
        private final int count;

        public AudienceRecordDataResult(@NotNull Iterator<AudienceRecordData> iterator, int count) {
            Intrinsics.checkNotNullParameter(iterator, (String)"iterator");
            this.iterator = iterator;
            this.count = count;
        }

        @NotNull
        public final Iterator<AudienceRecordData> getIterator() {
            return this.iterator;
        }

        public final int getCount() {
            return this.count;
        }

        @NotNull
        public final Iterator<AudienceRecordData> component1() {
            return this.iterator;
        }

        public final int component2() {
            return this.count;
        }

        @NotNull
        public final AudienceRecordDataResult copy(@NotNull Iterator<AudienceRecordData> iterator, int count) {
            Intrinsics.checkNotNullParameter(iterator, (String)"iterator");
            return new AudienceRecordDataResult(iterator, count);
        }

        public static /* synthetic */ AudienceRecordDataResult copy$default(AudienceRecordDataResult audienceRecordDataResult, Iterator iterator, int n, int n2, Object object) {
            if ((n2 & 1) != 0) {
                iterator = audienceRecordDataResult.iterator;
            }
            if ((n2 & 2) != 0) {
                n = audienceRecordDataResult.count;
            }
            return audienceRecordDataResult.copy(iterator, n);
        }

        @NotNull
        public String toString() {
            return "AudienceRecordDataResult(iterator=" + this.iterator + ", count=" + this.count + ")";
        }

        public int hashCode() {
            int result = this.iterator.hashCode();
            result = result * 31 + Integer.hashCode(this.count);
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudienceRecordDataResult)) {
                return false;
            }
            AudienceRecordDataResult audienceRecordDataResult = (AudienceRecordDataResult)other;
            if (!Intrinsics.areEqual(this.iterator, audienceRecordDataResult.iterator)) {
                return false;
            }
            return this.count == audienceRecordDataResult.count;
        }
    }
}

