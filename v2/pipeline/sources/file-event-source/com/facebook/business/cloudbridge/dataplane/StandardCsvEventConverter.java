/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$CustomData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$OriginalEventData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$StoreData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextEscaper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CsvHeaderMapping
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.CsvDefaultValues;
import com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverter;
import com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverterKt;
import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextEscaper;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CsvHeaderMapping;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006J\u001a\u0010\b\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006J\u001c\u0010\t\u001a\u0004\u0018\u00010\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0002J(\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002J\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0007H\u0002\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/StandardCsvEventConverter;", "", "()V", "convertRowToEvent", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "rawRow", "", "", "convertRowToServerSideEvent", "getDataSetIdFromRow", "row", "parseActionSource", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ActionSource;", "str", "parseCustomData", "parseEventTime", "rawTime", "parseOriginalEventData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$OriginalEventData;", "parseStoreData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$StoreData;", "headers", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CsvHeaderMapping;", "parseWithFormat", "Companion", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nStandardCsvEventConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardCsvEventConverter.kt\ncom/facebook/business/cloudbridge/dataplane/StandardCsvEventConverter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,212:1\n295#2,2:213\n1246#2,4:217\n1246#2,4:223\n1246#2,4:246\n1246#2,4:259\n477#3:215\n423#3:216\n462#3:221\n412#3:222\n503#3,7:227\n487#3,7:237\n477#3:244\n423#3:245\n487#3,7:250\n477#3:257\n423#3:258\n1#4:234\n216#5,2:235\n*S KotlinDebug\n*F\n+ 1 StandardCsvEventConverter.kt\ncom/facebook/business/cloudbridge/dataplane/StandardCsvEventConverter\n*L\n42#1:213,2\n48#1:217,4\n49#1:223,4\n145#1:246,4\n164#1:259,4\n48#1:215\n48#1:216\n49#1:221\n49#1:222\n50#1:227,7\n144#1:237,7\n145#1:244\n145#1:245\n163#1:250,7\n164#1:257\n164#1:258\n107#1:235,2\n*E\n"})
public final class StandardCsvEventConverter {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final ZoneId timeZone;
    @NotNull
    private static final KLogger logger;
    @NotNull
    private static final CsvHeaderMapping headers;

    @Inject
    public StandardCsvEventConverter() {
    }

    @Nullable
    public final String getDataSetIdFromRow(@NotNull Map<String, String> row) {
        Object object;
        Object v1;
        block1: {
            Intrinsics.checkNotNullParameter(row, (String)"row");
            Iterable $this$firstOrNull$iv = row.entrySet();
            boolean $i$f$firstOrNull = false;
            for (Object element$iv : $this$firstOrNull$iv) {
                Map.Entry it = (Map.Entry)element$iv;
                boolean bl = false;
                String string = ((Object)StringsKt.trim((CharSequence)((String)it.getKey()))).toString().toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toUpperCase(...)");
                if (!Intrinsics.areEqual((Object)string, (Object)headers.getDataSetId())) continue;
                v1 = element$iv;
                break block1;
            }
            v1 = null;
        }
        return (object = (Map.Entry)v1) != null && (object = (String)object.getValue()) != null ? ((Object)StringsKt.trim((CharSequence)((CharSequence)object))).toString() : null;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final ServerSideEvent convertRowToServerSideEvent(@NotNull Map<String, String> rawRow) {
        ServerSideEvent serverEvent;
        block17: {
            ServerSideEvent serverSideEvent2;
            ActionSource actionSource;
            String string;
            String string2;
            Object it;
            CharSequence charSequence22;
            List list;
            String[] stringArray22;
            Object object;
            Object madIds;
            List list2;
            String[] it$iv$iv;
            void $this$mapValuesTo$iv$iv;
            Map.Entry bl;
            Object it2;
            Map map;
            Map $this$mapKeysTo$iv$iv;
            Intrinsics.checkNotNullParameter(rawRow, (String)"rawRow");
            Map<String, String> $this$mapKeys$iv = rawRow;
            boolean $i$f$mapKeys = false;
            Map<String, String> map2 = $this$mapKeys$iv;
            Object destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapKeys$iv.size()));
            boolean bl2 = false;
            Iterable $this$associateByTo$iv$iv$iv = $this$mapKeysTo$iv$iv.entrySet();
            boolean $i$f$associateByTo = false;
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                void it$iv$iv2;
                Map.Entry entry = (Map.Entry)element$iv$iv$iv;
                map = destination$iv$iv;
                boolean stringArray22 = false;
                Intrinsics.checkNotNullExpressionValue((Object)((Object)StringsKt.trim((CharSequence)((String)it2.getKey()))).toString().toUpperCase(Locale.ROOT), (String)"toUpperCase(...)");
                Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
                Map map3 = map;
                boolean bl32 = false;
                it2 = it$iv$iv2.getValue();
                map3.put(bl, it2);
            }
            Map $this$mapValues$iv = destination$iv$iv;
            boolean $i$f$mapValues = false;
            $this$mapKeysTo$iv$iv = $this$mapValues$iv;
            destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
            boolean bl3 = false;
            $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
            $i$f$associateByTo = false;
            for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
                void it3;
                it2 = (Map.Entry)element$iv$iv$iv;
                Map stringArray22 = destination$iv$iv;
                boolean charSequence22 = false;
                bl = (Map.Entry)element$iv$iv$iv;
                Object k = it$iv$iv.getKey();
                map = stringArray22;
                boolean bl6 = false;
                String string3 = ((Object)StringsKt.trim((CharSequence)((String)it3.getValue()))).toString();
                map.put(k, string3);
            }
            Map $this$filterValues$iv = destination$iv$iv;
            boolean $i$f$filterValues = false;
            LinkedHashMap result$iv = new LinkedHashMap();
            for (Map.Entry entry : $this$filterValues$iv.entrySet()) {
                String it4 = (String)entry.getValue();
                boolean bl4 = false;
                boolean bl5 = ((CharSequence)it4).length() > 0;
                if (!bl5) continue;
                result$iv.put(entry.getKey(), entry.getValue());
            }
            Map row = result$iv;
            String eventName = (String)row.get(headers.getEventName());
            String eventTime = (String)row.get(headers.getEventTime());
            String value = StandardCsvEventConverterKt.access$orDefault((String)row.get(headers.getValue()), "0.0");
            String currency = StandardCsvEventConverterKt.access$orDefault((String)row.get(headers.getCurrency()), "USD");
            String string4 = (String)row.get(headers.getContentIds());
            if (string4 != null) {
                String[] bl4 = new String[]{headers.getMultiValueSeparator()};
                list2 = StringsKt.split$default((CharSequence)string4, (String[])bl4, (boolean)false, (int)0, (int)6, null);
            } else {
                list2 = null;
            }
            List list3 = list2;
            String orderId = (String)row.get(headers.getOrderId());
            Object object2 = (String)row.get(headers.getMadId());
            if (object2 == null || (object2 = StringsKt.split$default((CharSequence)((CharSequence)object2), (String[])(it$iv$iv = new String[]{headers.getMultiValueSeparator()}), (boolean)false, (int)0, (int)6, null)) == null) {
                object2 = madIds = CollectionsKt.emptyList();
            }
            if ((object = (String)row.get(headers.getExternalId())) == null || (object = StringsKt.split$default((CharSequence)((CharSequence)object), (String[])(stringArray22 = new String[]{headers.getMultiValueSeparator()}), (boolean)false, (int)0, (int)6, null)) == null) {
                object = CollectionsKt.emptyList();
            }
            Object externalIds = object;
            String string5 = (String)row.get(headers.getDataProcessingOptions());
            if (string5 != null) {
                String[] stringArray22 = new String[]{headers.getMultiValueSeparator()};
                list = StringsKt.split$default((CharSequence)string5, (String[])stringArray22, (boolean)false, (int)0, (int)6, null);
            } else {
                list = null;
            }
            List dataProcessingOptions = list;
            String advancedMeasurementTable = (String)row.get(headers.getAdvancedMeasurementTable());
            List list4 = dataProcessingOptions;
            boolean isAmapiUpload = (list4 != null ? list4.contains("AMO") : false) && !((charSequence22 = (CharSequence)advancedMeasurementTable) == null || charSequence22.length() == 0);
            String string6 = (String)row.get(headers.getOptOut());
            boolean serverSideEvent22 = string6 != null ? Boolean.parseBoolean(string6) : false;
            List bl32 = CollectionsKt.listOfNotNull(row.get(headers.getEmail()));
            List list5 = CollectionsKt.listOfNotNull(row.get(headers.getPhone()));
            String string7 = (String)row.get(headers.getLastName());
            if (string7 != null) {
                it = string7;
                boolean bl4 = false;
                string2 = TextEscaper.INSTANCE.escapeField((String)it);
            } else {
                string2 = null;
            }
            List list6 = CollectionsKt.listOfNotNull(string2);
            String string8 = (String)row.get(headers.getFirstName());
            if (string8 != null) {
                String it5 = string8;
                boolean bl5 = false;
                string = TextEscaper.INSTANCE.escapeField(it5);
            } else {
                string = null;
            }
            Iterator<Map.Entry<String, String>> iterator = CollectionsKt.listOfNotNull(string);
            List list7 = CollectionsKt.listOfNotNull(row.get(headers.getDob()));
            it = CollectionsKt.listOfNotNull(row.get(headers.getZip()));
            List it5 = CollectionsKt.listOfNotNull(row.get(headers.getCity()));
            List list8 = CollectionsKt.listOfNotNull(row.get(headers.getState()));
            List list9 = CollectionsKt.listOfNotNull(row.get(headers.getCountry()));
            String string9 = (String)row.get(headers.getClickId());
            String string10 = (String)row.get(headers.getLeadId());
            ServerSideEvent.UserData bl6 = new ServerSideEvent.UserData(bl32, list5, null, list6, (List)((Object)iterator), it5, list8, (List)it, list9, list7, (List)madIds, null, null, null, null, null, null, (List)externalIds, null, null, string9, null, null, string10, null, null, null, null, 258865156, null);
            List list10 = list3;
            bl32 = new ServerSideEvent.CustomData(value, currency, null, null, list10 != null ? CollectionsKt.toMutableList((Collection)list10) : null, null, null, orderId, null, null, null, null, null, null, null, null, null, 130924, null);
            iterator = this;
            StandardCsvEventConverter it6 = (StandardCsvEventConverter)((Object)iterator);
            boolean bl7 = false;
            StandardCsvEventConverter standardCsvEventConverter = (StandardCsvEventConverter)((Object)(!isAmapiUpload ? iterator : null));
            if (standardCsvEventConverter != null) {
                StandardCsvEventConverter it3 = standardCsvEventConverter;
                boolean bl8 = false;
                actionSource = this.parseActionSource((String)row.get(headers.getActionSource()));
            } else {
                actionSource = null;
            }
            list5 = actionSource;
            ServerSideEvent $this$convertRowToServerSideEvent_u24lambda_u248 = serverSideEvent2 = (serverEvent = new ServerSideEvent(eventName, bl6, (ServerSideEvent.CustomData)bl32, null, null, Boolean.valueOf(serverSideEvent22), orderId, (ActionSource)list5, dataProcessingOptions, null, null, null, advancedMeasurementTable, null, null, null, null, null, null, null, null, null, false, null, 16772632, null));
            boolean bl9 = false;
            $this$convertRowToServerSideEvent_u24lambda_u248.setEventTime(this.parseEventTime(eventTime));
            ServerSideEvent $this$convertRowToServerSideEvent_u24lambda_u249 = serverSideEvent2;
            boolean bl10 = false;
            $this$convertRowToServerSideEvent_u24lambda_u249.setOriginalEventData(this.parseOriginalEventData(rawRow));
            ServerSideEvent $this$convertRowToServerSideEvent_u24lambda_u2411 = serverSideEvent2;
            boolean bl11 = false;
            Map<String, String> $this$forEach$iv = this.parseCustomData(rawRow);
            boolean $i$f$forEach = false;
            iterator = $this$forEach$iv.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, String> element$iv;
                Map.Entry<String, String> it7 = element$iv = iterator.next();
                boolean bl12 = false;
                ServerSideEvent.CustomData customData = $this$convertRowToServerSideEvent_u24lambda_u2411.getCustomData();
                if (customData == null) continue;
                customData.addProperty(it7.getKey(), (Object)it7.getValue());
            }
            ServerSideEvent $this$convertRowToServerSideEvent_u24lambda_u2413 = serverSideEvent2;
            boolean bl13 = false;
            ServerSideEvent.StoreData storeData = this.parseStoreData(row, headers);
            if (storeData == null) break block17;
            ServerSideEvent.StoreData it8 = storeData;
            boolean bl14 = false;
            ServerSideEvent.CustomData customData = $this$convertRowToServerSideEvent_u24lambda_u2413.getCustomData();
            if (customData != null) {
                customData.addProperty("store_data", (Object)it8);
            }
        }
        return serverEvent;
    }

    @NotNull
    public final ServerSideEvent convertRowToEvent(@NotNull Map<String, String> rawRow) {
        Intrinsics.checkNotNullParameter(rawRow, (String)"rawRow");
        return this.convertRowToServerSideEvent(rawRow);
    }

    private final ServerSideEvent.StoreData parseStoreData(Map<String, String> rawRow, CsvHeaderMapping headers) {
        ServerSideEvent.StoreData storeData;
        Object object = rawRow.get(headers.getBrandPageId());
        if ((object == null || StringsKt.isBlank((CharSequence)object)) && ((object = (CharSequence)rawRow.get(headers.getStoreCode())) == null || StringsKt.isBlank((CharSequence)object)) && ((object = (CharSequence)rawRow.get(headers.getStorePageId())) == null || StringsKt.isBlank((CharSequence)object))) {
            storeData = null;
        } else {
            Object object2;
            Object $this$parseStoreData_u24lambda_u2414;
            object = this;
            try {
                $this$parseStoreData_u24lambda_u2414 = (StandardCsvEventConverter)object;
                boolean bl = false;
                String string = rawRow.get(headers.getBrandPageId());
                String string2 = rawRow.get(headers.getStorePageId());
                $this$parseStoreData_u24lambda_u2414 = Result.constructor-impl((Object)new ServerSideEvent.StoreData(string != null ? Long.valueOf(Long.parseLong(string)) : null, rawRow.get(headers.getStoreCode()), string2 != null ? Long.valueOf(Long.parseLong(string2)) : null));
            }
            catch (Throwable bl) {
                $this$parseStoreData_u24lambda_u2414 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            }
            object = $this$parseStoreData_u24lambda_u2414;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object);
            if (throwable == null) {
                object2 = object;
            } else {
                Throwable it = throwable;
                boolean bl = false;
                logger.error(it, (Function0)parseStoreData.2.1.INSTANCE);
                object2 = null;
            }
            storeData = (ServerSideEvent.StoreData)object2;
        }
        return storeData;
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, String> parseCustomData(Map<String, String> rawRow) {
        void $this$mapKeysTo$iv$iv;
        Map<String, String> $this$filterKeys$iv = rawRow;
        boolean $i$f$filterKeys = false;
        Map<String, String> result$iv = new LinkedHashMap();
        for (Map.Entry<String, String> entry$iv : $this$filterKeys$iv.entrySet()) {
            String it = entry$iv.getKey();
            boolean bl = false;
            if (!StringsKt.startsWith((String)it, (String)"custom_data.", (boolean)true)) continue;
            ((HashMap)result$iv).put(entry$iv.getKey(), entry$iv.getValue());
        }
        Map $this$mapKeys$iv = result$iv;
        boolean $i$f$mapKeys = false;
        result$iv = $this$mapKeys$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapKeys$iv.size()));
        boolean $i$f$mapKeysTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapKeysTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it$iv$iv;
            void it;
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            Map map = destination$iv$iv;
            boolean bl = false;
            String string = ((String)it.getKey()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
            Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
            String string2 = StringsKt.removePrefix((String)string, (CharSequence)"custom_data.");
            Map map2 = map;
            boolean bl2 = false;
            entry = it$iv$iv.getValue();
            map2.put(string2, entry);
        }
        return destination$iv$iv;
    }

    private final ActionSource parseActionSource(String str) {
        Object object;
        Object object2 = this;
        try {
            ActionSource actionSource;
            StandardCsvEventConverter $this$parseActionSource_u24lambda_u2419 = object2;
            boolean bl = false;
            String string = str;
            if (string != null) {
                String it = string;
                boolean bl2 = false;
                String string2 = str.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toUpperCase(...)");
                actionSource = ActionSource.valueOf((String)string2);
            } else {
                actionSource = null;
            }
            object = Result.constructor-impl(actionSource);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object2 = object;
        ActionSource actionSource = (ActionSource)(Result.isFailure-impl((Object)object2) ? null : object2);
        if (actionSource == null) {
            actionSource = CsvDefaultValues.INSTANCE.getActionSource();
        }
        return actionSource;
    }

    private final String parseEventTime(String rawTime) {
        CharSequence charSequence = rawTime;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) {
            return String.valueOf(CsvDefaultValues.INSTANCE.eventTime());
        }
        return this.parseWithFormat(rawTime);
    }

    /*
     * WARNING - void declaration
     */
    private final ServerSideEvent.OriginalEventData parseOriginalEventData(Map<String, String> rawRow) {
        ServerSideEvent.OriginalEventData originalEventData;
        Object object;
        void $this$mapKeysTo$iv$iv;
        Map<String, String> $this$filterKeys$iv = rawRow;
        boolean $i$f$filterKeys = false;
        Map<String, String> result$iv = new LinkedHashMap();
        for (Map.Entry<String, String> entry$iv : $this$filterKeys$iv.entrySet()) {
            String it = entry$iv.getKey();
            boolean bl = false;
            if (!StringsKt.startsWith((String)it, (String)"original_event_data.", (boolean)true)) continue;
            ((HashMap)result$iv).put(entry$iv.getKey(), entry$iv.getValue());
        }
        Map $this$mapKeys$iv = result$iv;
        boolean $i$f$mapKeys = false;
        result$iv = $this$mapKeys$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapKeys$iv.size()));
        boolean $i$f$mapKeysTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapKeysTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            void it$iv$iv;
            void it;
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            Map map = destination$iv$iv;
            boolean bl = false;
            String string = ((String)it.getKey()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
            Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
            String string2 = StringsKt.removePrefix((String)string, (CharSequence)"original_event_data.");
            Map map2 = map;
            boolean bl2 = false;
            entry = it$iv$iv.getValue();
            map2.put(string2, entry);
        }
        Map filteredRow = MapsKt.toMap((Map)destination$iv$iv);
        if (filteredRow.isEmpty() || (object = (CharSequence)filteredRow.get("event_name")) == null || object.length() == 0) {
            originalEventData = null;
        } else {
            Object object2;
            Object $this$parseOriginalEventData_u24lambda_u2422;
            object = this;
            try {
                $this$parseOriginalEventData_u24lambda_u2422 = (StandardCsvEventConverter)object;
                boolean bl = false;
                String string = (String)filteredRow.get("event_id");
                String string3 = (String)filteredRow.get("event_name");
                String string4 = (String)filteredRow.get("event_time");
                Long l = string4 != null ? Long.valueOf(Long.parseLong(string4)) : null;
                String string5 = (String)filteredRow.get("order_id");
                $this$parseOriginalEventData_u24lambda_u2422 = Result.constructor-impl((Object)new ServerSideEvent.OriginalEventData(string3, l, string5, string));
            }
            catch (Throwable bl) {
                $this$parseOriginalEventData_u24lambda_u2422 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
            }
            object = $this$parseOriginalEventData_u24lambda_u2422;
            Throwable throwable = Result.exceptionOrNull-impl((Object)object);
            if (throwable == null) {
                object2 = object;
            } else {
                Throwable it = throwable;
                boolean bl = false;
                logger.error(it, (Function0)parseOriginalEventData.2.1.INSTANCE);
                object2 = null;
            }
            originalEventData = (ServerSideEvent.OriginalEventData)object2;
        }
        return originalEventData;
    }

    private final String parseWithFormat(String rawTime) {
        Object $this$parseWithFormat_u24lambda_u2424;
        ZoneOffset timeOffset = OffsetDateTime.now(timeZone).getOffset();
        Object object = this;
        try {
            $this$parseWithFormat_u24lambda_u2424 = object;
            boolean bl = false;
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(headers.getEventTimeFormat());
            Intrinsics.checkNotNullExpressionValue((Object)dateTimeFormatter, (String)"ofPattern(...)");
            DateTimeFormatter formatter = dateTimeFormatter;
            LocalDateTime localDateTime = LocalDateTime.parse(rawTime, formatter);
            Intrinsics.checkNotNullExpressionValue((Object)localDateTime, (String)"parse(...)");
            LocalDateTime dateTime = localDateTime;
            $this$parseWithFormat_u24lambda_u2424 = Result.constructor-impl((Object)String.valueOf(dateTime.toEpochSecond(timeOffset)));
        }
        catch (Throwable bl) {
            $this$parseWithFormat_u24lambda_u2424 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object = $this$parseWithFormat_u24lambda_u2424;
        String string = (String)(Result.isFailure-impl((Object)object) ? null : object);
        if (string == null) {
            Object object2;
            object = this;
            try {
                StandardCsvEventConverter $this$parseWithFormat_u24lambda_u2425 = (StandardCsvEventConverter)object;
                boolean bl = false;
                char[] cArray = new char[]{' '};
                DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern((String)StringsKt.split$default((CharSequence)headers.getEventTimeFormat(), (char[])cArray, (boolean)false, (int)0, (int)6, null).get(0));
                Intrinsics.checkNotNullExpressionValue((Object)dateTimeFormatter, (String)"ofPattern(...)");
                DateTimeFormatter formatter = dateTimeFormatter;
                LocalDate date = LocalDate.parse(rawTime, formatter);
                object2 = Result.constructor-impl((Object)String.valueOf(date.toEpochSecond(LocalTime.MIDNIGHT, timeOffset)));
            }
            catch (Throwable throwable) {
                object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            }
            object = object2;
            object2 = CsvDefaultValues.INSTANCE.getEpochTimeRegex().matches((CharSequence)rawTime) ? rawTime : String.valueOf(CsvDefaultValues.INSTANCE.eventTime());
            string = (String)(Result.isFailure-impl((Object)object) ? object2 : object);
        }
        return string;
    }

    static {
        ZoneId zoneId = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue((Object)zoneId, (String)"systemDefault(...)");
        timeZone = zoneId;
        logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
        headers = new CsvHeaderMapping(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x3FFFFFFF, null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/StandardCsvEventConverter$Companion;", "", "()V", "headers", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CsvHeaderMapping;", "getHeaders", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CsvHeaderMapping;", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "timeZone", "Ljava/time/ZoneId;", "getTimeZone", "()Ljava/time/ZoneId;", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ZoneId getTimeZone() {
            return timeZone;
        }

        @NotNull
        public final KLogger getLogger() {
            return logger;
        }

        @NotNull
        public final CsvHeaderMapping getHeaders() {
            return headers;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

