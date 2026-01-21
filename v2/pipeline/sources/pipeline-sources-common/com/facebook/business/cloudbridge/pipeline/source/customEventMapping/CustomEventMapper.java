/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$AppData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$CustomData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingFieldMap
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.pipeline.source.customEventMapping;

import com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.pipeline.source.customEventMapping.CustomEventMapper;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomEventMappingFieldMap;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.vertx.core.json.JsonObject;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Parameter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J6\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u001a\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f0\u000bJR\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u001a\u0010\n\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f0\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00122\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0007H\u0002J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u0018J\u001a\u0010\u0019\u001a\u00020\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006J*\u0010\u001a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\f0\u000b2\u0006\u0010\u0016\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/customEventMapping/CustomEventMapper;", "", "customEventMappingDbDao", "Lcom/facebook/business/cloudbridge/dao/customEventMapping/CustomEventMappingDbDao;", "(Lcom/facebook/business/cloudbridge/dao/customEventMapping/CustomEventMappingDbDao;)V", "applyMap", "", "", "payload", "Lio/vertx/core/json/JsonObject;", "externalToInternalMap", "", "Lkotlin/Pair;", "applyMapToSameDepthFieldsDfsTraversal", "", "indexOfPreviousField", "", "internalToValueMap", "", "currentPath", "createServerSideEventFromPayload", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "mappingId", "payloadStr", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterMap", "getCustomEventMappingFromId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCustomEventMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomEventMapper.kt\ncom/facebook/business/cloudbridge/pipeline/source/customEventMapping/CustomEventMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,233:1\n1557#2:234\n1628#2,3:235\n295#2,2:238\n360#2,7:240\n1863#2,2:248\n1#3:247\n13346#4:250\n13346#4:251\n4135#4,11:252\n13347#4:263\n13347#4:264\n*S KotlinDebug\n*F\n+ 1 CustomEventMapper.kt\ncom/facebook/business/cloudbridge/pipeline/source/customEventMapping/CustomEventMapper\n*L\n64#1:234\n64#1:235,3\n105#1:238,2\n108#1:240,7\n168#1:248,2\n37#1:250\n38#1:251\n40#1:252,11\n38#1:263\n37#1:264\n*E\n"})
public final class CustomEventMapper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CustomEventMappingDbDao customEventMappingDbDao;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final List<Class<? extends Object>> dataClasses;
    @NotNull
    private static final Map<Class<?>, Set<String>> dataClassProperties;

    @Inject
    public CustomEventMapper(@NotNull CustomEventMappingDbDao customEventMappingDbDao) {
        Intrinsics.checkNotNullParameter((Object)customEventMappingDbDao, (String)"customEventMappingDbDao");
        this.customEventMappingDbDao = customEventMappingDbDao;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCustomEventMappingFromId(@NotNull String var1_1, @NotNull Continuation<? super List<Pair<String, String>>> $completion) {
        if (!($completion instanceof getCustomEventMappingFromId.1)) ** GOTO lbl-1000
        var16_3 = $completion;
        if ((var16_3.label & -2147483648) != 0) {
            var16_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CustomEventMapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCustomEventMappingFromId(null, (Continuation<? super List<Pair<String, String>>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = mappingId;
                $continuation.label = 1;
                v0 = this.customEventMappingDbDao.getTenantId(mappingId, (Continuation)$continuation);
                if (v0 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                mappingId = (String)$continuation.L$1;
                this = (CustomEventMapper)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((var4_7 = (CharSequence)(tenantId = (String)v0)) == null || StringsKt.isBlank((CharSequence)var4_7) != false) ** GOTO lbl50
                $continuation.L$0 = mappingId;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.customEventMappingDbDao.getById(tenantId, mappingId, (Continuation)$continuation);
                if (v1 == var17_5) {
                    return var17_5;
                }
                ** GOTO lbl36
            }
            case 2: {
                mappingId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl36:
                // 2 sources

                if ((customEventMappingConfig = (CustomEventMappingConfig)v1) != null) {
                    $this$map$iv = customEventMappingConfig.getExternalToInternalMap();
                    $i$f$map = false;
                    var7_10 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var12_15 = (CustomEventMappingFieldMap)item$iv$iv;
                        var14_17 = destination$iv$iv;
                        $i$a$-map-CustomEventMapper$getCustomEventMappingFromId$2 = false;
                        var14_17.add(new Pair((Object)it.getExternalField(), (Object)it.getInternalField()));
                    }
                    return (List)destination$iv$iv;
                }
lbl50:
                // 3 sources

                CustomEventMapper.logger.warn("No mapping found for mapping " + mappingId);
                return CollectionsKt.emptyList();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void applyMapToSameDepthFieldsDfsTraversal(int indexOfPreviousField, List<Pair<String, String>> externalToInternalMap, Map<String, Object> internalToValueMap, JsonObject payload, String currentPath) {
        int indexOfCurrentField = indexOfPreviousField;
        for (String externalField : payload.fieldNames()) {
            Integer searchIndex;
            Integer n;
            Object v2;
            String fullPath;
            Object value;
            block8: {
                value = payload.getValue(externalField);
                String string = fullPath = ((CharSequence)currentPath).length() == 0 ? externalField : currentPath + "." + externalField;
                if (value instanceof JsonObject) {
                    JsonObject jsonObject = (JsonObject)value;
                    Intrinsics.checkNotNull((Object)fullPath);
                    this.applyMapToSameDepthFieldsDfsTraversal(++indexOfCurrentField, externalToInternalMap, internalToValueMap, jsonObject, fullPath);
                    continue;
                }
                Iterable $this$firstOrNull$iv = (Iterable)RangesKt.until((int)indexOfCurrentField, (int)externalToInternalMap.size());
                boolean $i$f$firstOrNull = false;
                for (Object element$iv : $this$firstOrNull$iv) {
                    int it = ((Number)element$iv).intValue();
                    boolean bl = false;
                    String mappingKey = (String)externalToInternalMap.get(it).getFirst();
                    if (!(Intrinsics.areEqual((Object)externalField, (Object)mappingKey) || Intrinsics.areEqual((Object)fullPath, (Object)mappingKey))) continue;
                    v2 = element$iv;
                    break block8;
                }
                v2 = null;
            }
            if ((n = (Integer)v2) == null) {
                int n2;
                block9: {
                    List<Pair<String, String>> $this$indexOfFirst$iv = externalToInternalMap;
                    boolean $i$f$indexOfFirst = false;
                    int index$iv = 0;
                    Iterator<Pair<String, String>> iterator = $this$indexOfFirst$iv.iterator();
                    while (iterator.hasNext()) {
                        Pair<String, String> item$iv;
                        Pair<String, String> it = item$iv = iterator.next();
                        boolean bl = false;
                        if (Intrinsics.areEqual((Object)it.getFirst(), (Object)fullPath)) {
                            n2 = index$iv;
                            break block9;
                        }
                        ++index$iv;
                    }
                    n2 = -1;
                }
                Integer n3 = n2;
                int it = ((Number)n3).intValue();
                boolean bl = false;
                n = it != -1 ? n3 : null;
            }
            if ((searchIndex = n) == null) {
                logger.warn("Payload field " + externalField + " (path: " + fullPath + ") does not have mapping in data source custom mapping");
                continue;
            }
            indexOfCurrentField = searchIndex;
            String internalField = (String)externalToInternalMap.get(indexOfCurrentField).getSecond();
            if (internalField != null) {
                Intrinsics.checkNotNull((Object)value);
                internalToValueMap.put(internalField, value);
            }
            ++indexOfCurrentField;
        }
    }

    static /* synthetic */ void applyMapToSameDepthFieldsDfsTraversal$default(CustomEventMapper customEventMapper, int n, List list, Map map, JsonObject jsonObject, String string, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            string = "";
        }
        customEventMapper.applyMapToSameDepthFieldsDfsTraversal(n, list, map, jsonObject, string);
    }

    @NotNull
    public final Map<String, Object> applyMap(@NotNull JsonObject payload, @NotNull List<Pair<String, String>> externalToInternalMap) {
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        Intrinsics.checkNotNullParameter(externalToInternalMap, (String)"externalToInternalMap");
        Map internalToValueMap = new LinkedHashMap();
        CustomEventMapper.applyMapToSameDepthFieldsDfsTraversal$default(this, 0, externalToInternalMap, internalToValueMap, payload, null, 16, null);
        return MapsKt.toMap((Map)internalToValueMap);
    }

    @NotNull
    public final JsonObject filterMap(@NotNull Map<String, ? extends Object> internalToValueMap) {
        Intrinsics.checkNotNullParameter(internalToValueMap, (String)"internalToValueMap");
        Map dataClassJsons = new LinkedHashMap();
        Iterable $this$forEach$iv = dataClasses;
        boolean bl = false;
        Iterator iterator = $this$forEach$iv.iterator();
        while (iterator.hasNext()) {
            Object element$iv = iterator.next();
            Class dataClass = (Class)element$iv;
            boolean bl2 = false;
            dataClassJsons.put(dataClass, new JsonObject());
        }
        for (Map.Entry entry : internalToValueMap.entrySet()) {
            Object v2;
            Object value;
            String internalField;
            block9: {
                internalField = (String)entry.getKey();
                value = entry.getValue();
                Iterable iterable = dataClasses;
                for (Object t : iterable) {
                    Class dataClass = (Class)t;
                    boolean bl3 = false;
                    Set<String> set = dataClassProperties.get(dataClass);
                    boolean bl4 = set != null ? set.contains(internalField) : false;
                    if (!bl4) continue;
                    v2 = t;
                    break block9;
                }
                v2 = null;
            }
            Class<ServerSideEvent> matchingDataClass = v2;
            if (Intrinsics.areEqual((Object)internalField, (Object)"event_time")) {
                matchingDataClass = ServerSideEvent.class;
            }
            if (matchingDataClass != null) {
                JsonObject jsonObject = (JsonObject)dataClassJsons.get(matchingDataClass);
                if (jsonObject != null) {
                    jsonObject.put(internalField, value);
                }
                continue;
            }
            logger.warn("Internal field " + internalField + " not member of any ServerSideEvent data class");
        }
        JsonObject jsonObject = (JsonObject)dataClassJsons.get(ServerSideEvent.class);
        JsonObject serverSideEventJson = new JsonObject(jsonObject != null ? jsonObject.getMap() : null);
        JsonObject jsonObject2 = (JsonObject)dataClassJsons.get(ServerSideEvent.UserData.class);
        JsonObject customData = (JsonObject)dataClassJsons.get(ServerSideEvent.CustomData.class);
        JsonObject appData = (JsonObject)dataClassJsons.get(ServerSideEvent.AppData.class);
        if (jsonObject2 != null && !jsonObject2.isEmpty()) {
            serverSideEventJson.put("user_data", (Object)jsonObject2);
        }
        if (customData != null && !customData.isEmpty()) {
            serverSideEventJson.put("custom_data", (Object)customData);
        }
        if (appData != null && !appData.isEmpty()) {
            serverSideEventJson.put("app_data", (Object)appData);
        }
        return serverSideEventJson;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createServerSideEventFromPayload(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super ServerSideEvent> $completion) {
        if (!($completion instanceof createServerSideEventFromPayload.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CustomEventMapper this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createServerSideEventFromPayload(null, null, (Continuation<? super ServerSideEvent>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                payload = new JsonObject(payloadStr);
                $continuation.L$0 = this;
                $continuation.L$1 = payloadStr;
                $continuation.L$2 = payload;
                $continuation.label = 1;
                v0 = this.getCustomEventMappingFromId((String)mappingId, (Continuation<? super List<Pair<String, String>>>)$continuation);
                ** if (v0 != var10_6) goto lbl22
lbl21:
                // 1 sources

                return var10_6;
lbl22:
                // 1 sources

                ** GOTO lbl31
            }
            case 1: {
                payload = (JsonObject)$continuation.L$2;
                payloadStr = (String)$continuation.L$1;
                this = (CustomEventMapper)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    externalToInternalMap = (List)v0;
                    flatInternalToValueMap = this.applyMap(payload, externalToInternalMap);
                    serverSideEventJson = this.filterMap(flatInternalToValueMap);
                    v1 = serverSideEventJson.mapTo(ServerSideEvent.class);
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"mapTo(...)");
                    return v1;
                }
                catch (IllegalArgumentException e) {
                    CustomEventMapper.logger.error("Cannot parse payload string into JsonObject: " + payloadStr, (Throwable)e);
                    throw e;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    static {
        Class[] classArray = new Class[]{ServerSideEvent.class, ServerSideEvent.UserData.class, ServerSideEvent.CustomData.class, ServerSideEvent.AppData.class, EventMetaInfoData.class};
        dataClasses = CollectionsKt.listOf((Object[])classArray);
        dataClassProperties = new LinkedHashMap();
        for (Class clazz : dataClasses) {
            List jsonProperties = new ArrayList();
            Constructor<?>[] constructorArray = clazz.getDeclaredConstructors();
            Intrinsics.checkNotNullExpressionValue(constructorArray, (String)"getDeclaredConstructors(...)");
            Object[] $this$forEach$iv = constructorArray;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                Constructor constructor = (Constructor)element$iv;
                boolean bl = false;
                Parameter[] parameterArray = constructor.getParameters();
                Intrinsics.checkNotNullExpressionValue((Object)parameterArray, (String)"getParameters(...)");
                Object[] $this$forEach$iv2 = parameterArray;
                boolean $i$f$forEach2 = false;
                for (Object element$iv2 : $this$forEach$iv2) {
                    String jsonPropertyName;
                    void $this$filterIsInstanceTo$iv$iv;
                    Parameter parameter = (Parameter)element$iv2;
                    boolean bl2 = false;
                    Annotation[] annotationArray = parameter.getAnnotations();
                    Intrinsics.checkNotNullExpressionValue((Object)annotationArray, (String)"getAnnotations(...)");
                    Object[] $this$filterIsInstance$iv = annotationArray;
                    boolean $i$f$filterIsInstance = false;
                    Object[] objectArray = $this$filterIsInstance$iv;
                    Collection destination$iv$iv = new ArrayList();
                    boolean $i$f$filterIsInstanceTo = false;
                    for (void element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
                        if (!(element$iv$iv instanceof JsonProperty)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    JsonProperty jsonProperty = (JsonProperty)CollectionsKt.firstOrNull((List)((List)destination$iv$iv));
                    String string = jsonPropertyName = jsonProperty != null ? jsonProperty.value() : null;
                    if (jsonPropertyName == null) continue;
                    jsonProperties.add(jsonPropertyName);
                }
            }
            dataClassProperties.put(clazz, CollectionsKt.toSet((Iterable)jsonProperties));
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00050\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/pipeline/source/customEventMapping/CustomEventMapper$Companion;", "", "()V", "dataClassProperties", "", "Ljava/lang/Class;", "", "", "dataClasses", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.pipeline.sources.pipeline-sources-common.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

