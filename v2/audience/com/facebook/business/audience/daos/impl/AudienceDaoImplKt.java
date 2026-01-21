/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordData$Action
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.daos.impl.AudienceDaoImplKt;
import com.facebook.business.audience.daos.impl.AudienceRecordIterator;
import com.facebook.business.audience.dos.AudienceRecordDO;
import com.facebook.business.audience.dos.PaginatedAudienceDO;
import com.facebook.business.cloudbridge.config.access.AudienceRecordData;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0002\u001a\u00020\u00032\u001a\u0010\u0004\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0002\u001a\n\u0010\t\u001a\u00020\n*\u00020\u0007\u001a*\u0010\u000b\u001a\u00020\u0007*\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"logger", "Lmu/KLogger;", "toPaginatedAudienceDO", "Lcom/facebook/business/audience/dos/PaginatedAudienceDO;", "audienceResultPair", "Lkotlin/Pair;", "", "Lcom/facebook/business/cloudbridge/config/access/AudienceRecordData;", "", "toDO", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "toData", "action", "Lcom/facebook/business/cloudbridge/config/access/AudienceRecordData$Action;", "dataKey", "ruleId", "timestamp", "Ljava/time/Instant;", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceDaoImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceDaoImplKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,318:1\n1317#2,2:319\n*S KotlinDebug\n*F\n+ 1 AudienceDaoImpl.kt\ncom/facebook/business/audience/daos/impl/AudienceDaoImplKt\n*L\n243#1:319,2\n*E\n"})
public final class AudienceDaoImplKt {
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    private static final PaginatedAudienceDO toPaginatedAudienceDO(Pair<? extends Iterator<AudienceRecordData>, String> audienceResultPair) {
        Iterator allRecordChangeIterator = (Iterator)audienceResultPair.component1();
        String nextPageToken = (String)audienceResultPair.component2();
        AudienceRecordIterator deduplicatedRecordChanges = new AudienceRecordIterator(allRecordChangeIterator);
        List addedAudiences = new ArrayList();
        List removedAudiences = new ArrayList();
        Instant lastTimestamp = null;
        lastTimestamp = Instant.EPOCH;
        int recordCount = 0;
        Sequence $this$forEach$iv = SequencesKt.asSequence((Iterator)deduplicatedRecordChanges);
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            AudienceRecordData it = (AudienceRecordData)element$iv;
            boolean bl = false;
            switch (WhenMappings.$EnumSwitchMapping$0[it.getAction().ordinal()]) {
                case 1: {
                    addedAudiences.add(AudienceDaoImplKt.toDO(it));
                    break;
                }
                case 2: {
                    removedAudiences.add(AudienceDaoImplKt.toDO(it));
                }
            }
            if (it.getTimestamp().compareTo(lastTimestamp) > 0) {
                lastTimestamp = it.getTimestamp();
            }
            ++recordCount;
        }
        long l = recordCount;
        Instant instant = lastTimestamp;
        Intrinsics.checkNotNull((Object)instant);
        return new PaginatedAudienceDO(addedAudiences, removedAudiences, l, nextPageToken, instant);
    }

    @NotNull
    public static final AudienceRecordData toData(@NotNull AudienceRecordDO $this$toData, @NotNull AudienceRecordData.Action action, @NotNull String dataKey, @NotNull String ruleId, @NotNull Instant timestamp) {
        Intrinsics.checkNotNullParameter((Object)$this$toData, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)action, (String)"action");
        Intrinsics.checkNotNullParameter((Object)dataKey, (String)"dataKey");
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        return new AudienceRecordData(dataKey, ruleId, timestamp, action, $this$toData.getEmail(), $this$toData.getPhone(), $this$toData.getMadid(), $this$toData.getFirstName(), $this$toData.getLastName(), $this$toData.getFirstInitial(), $this$toData.getZipCode(), $this$toData.getCity(), $this$toData.getState(), $this$toData.getCountry(), $this$toData.getBirthYear(), $this$toData.getBirthMonth(), $this$toData.getBirthDay(), $this$toData.getGender(), $this$toData.getSgwEntityId(), $this$toData.getClientSessionId(), $this$toData.getExternalId(), $this$toData.getEventName());
    }

    @NotNull
    public static final AudienceRecordDO toDO(@NotNull AudienceRecordData $this$toDO) {
        Intrinsics.checkNotNullParameter((Object)$this$toDO, (String)"<this>");
        return new AudienceRecordDO($this$toDO.getDataKey(), $this$toDO.getEmail(), $this$toDO.getPhone(), $this$toDO.getMadid(), $this$toDO.getFirstName(), $this$toDO.getLastName(), $this$toDO.getFirstInitial(), $this$toDO.getZipCode(), $this$toDO.getCity(), $this$toDO.getState(), $this$toDO.getCountry(), $this$toDO.getBirthYear(), $this$toDO.getBirthMonth(), $this$toDO.getBirthDay(), $this$toDO.getGender(), $this$toDO.getSgwEntityId(), $this$toDO.getClientSessionId(), $this$toDO.getExternalId(), $this$toDO.getEventName());
    }

    public static final /* synthetic */ KLogger access$getLogger$p() {
        return logger;
    }

    public static final /* synthetic */ PaginatedAudienceDO access$toPaginatedAudienceDO(Pair audienceResultPair) {
        return AudienceDaoImplKt.toPaginatedAudienceDO((Pair<? extends Iterator<AudienceRecordData>, String>)audienceResultPair);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AudienceRecordData.Action.values().length];
            try {
                nArray[AudienceRecordData.Action.ADD.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AudienceRecordData.Action.REMOVE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

