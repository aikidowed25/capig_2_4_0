/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.utils.TimestampUtilsKt
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.dos.AudienceRecordDO;
import com.facebook.business.audience.infra.utils.TimestampUtilsKt;
import io.vertx.core.json.JsonObject;
import java.time.Instant;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006J\u001e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/audience/managers/impls/AudienceIngestionHelper;", "", "()V", "combineAudienceList", "", "audienceList", "", "stringifyAudienceJson", "storeId", "ruleId", "event", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "signals.cloudbridge.v2.audience.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAudienceIngestionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudienceIngestionHelper.kt\ncom/facebook/business/audience/managers/impls/AudienceIngestionHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,77:1\n1863#2,2:78\n*S KotlinDebug\n*F\n+ 1 AudienceIngestionHelper.kt\ncom/facebook/business/audience/managers/impls/AudienceIngestionHelper\n*L\n32#1:78,2\n*E\n"})
public final class AudienceIngestionHelper {
    @Inject
    public AudienceIngestionHelper() {
    }

    @NotNull
    public final String combineAudienceList(@NotNull List<String> audienceList) {
        Intrinsics.checkNotNullParameter(audienceList, (String)"audienceList");
        Object eventsJson = null;
        eventsJson = "";
        Iterable $this$forEach$iv = audienceList;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            String audience = (String)element$iv;
            boolean bl = false;
            eventsJson = eventsJson + audience;
            eventsJson = eventsJson + "\n";
        }
        return eventsJson;
    }

    @NotNull
    public final String stringifyAudienceJson(@NotNull String storeId, @NotNull String ruleId, @NotNull AudienceRecordDO event) {
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        Pair[] pairArray = new Pair[22];
        pairArray[0] = TuplesKt.to((Object)"store_id", (Object)storeId);
        pairArray[1] = TuplesKt.to((Object)"rule_id", (Object)ruleId);
        pairArray[2] = TuplesKt.to((Object)"data_key", (Object)event.getDataKey());
        pairArray[3] = TuplesKt.to((Object)"email", (Object)event.getEmail());
        pairArray[4] = TuplesKt.to((Object)"phone", (Object)event.getPhone());
        pairArray[5] = TuplesKt.to((Object)"madid", (Object)event.getMadid());
        pairArray[6] = TuplesKt.to((Object)"first_name", (Object)event.getFirstName());
        pairArray[7] = TuplesKt.to((Object)"last_name", (Object)event.getLastName());
        pairArray[8] = TuplesKt.to((Object)"first_initial", (Object)event.getFirstInitial());
        pairArray[9] = TuplesKt.to((Object)"zip_code", (Object)event.getZipCode());
        pairArray[10] = TuplesKt.to((Object)"city", (Object)event.getCity());
        pairArray[11] = TuplesKt.to((Object)"state", (Object)event.getState());
        pairArray[12] = TuplesKt.to((Object)"country", (Object)event.getCountry());
        pairArray[13] = TuplesKt.to((Object)"birth_year", (Object)event.getBirthYear());
        pairArray[14] = TuplesKt.to((Object)"birth_month", (Object)event.getBirthMonth());
        pairArray[15] = TuplesKt.to((Object)"birth_day", (Object)event.getBirthDay());
        pairArray[16] = TuplesKt.to((Object)"gender", (Object)event.getGender());
        pairArray[17] = TuplesKt.to((Object)"sgw_entity_id", (Object)event.getSgwEntityId());
        pairArray[18] = TuplesKt.to((Object)"client_session_id", (Object)event.getClientSessionId());
        pairArray[19] = TuplesKt.to((Object)"external_id", (Object)event.getExternalId());
        pairArray[20] = TuplesKt.to((Object)"event_name", (Object)event.getEventName());
        Instant instant = Instant.now();
        Intrinsics.checkNotNullExpressionValue((Object)instant, (String)"now(...)");
        pairArray[21] = TuplesKt.to((Object)"received_time", (Object)TimestampUtilsKt.getMicroseconds((Instant)instant));
        String string = new JsonObject(MapsKt.mapOf((Pair[])pairArray)).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }
}

