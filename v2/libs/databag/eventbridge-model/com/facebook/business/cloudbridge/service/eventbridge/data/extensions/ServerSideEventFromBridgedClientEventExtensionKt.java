/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.UserAgentClientHints
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DynamicProductAdsProduct
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.fasterxml.jackson.core.JsonProcessingException
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KMutableProperty
 *  kotlin.reflect.full.KClasses
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.extensions;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.UserAgentClientHints;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DynamicProductAdsProduct;
import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.BridgedClientEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ClientEventPropertyKey;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventFromBridgedClientEventExtensionKt;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.full.KClasses;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a\u0012\u0010\u000b\u001a\u00020\f*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0012\u0010\u000b\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u000f\u001a\u0012\u0010\u000b\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u000f\u001a\f\u0010\u0013\u001a\u00020\u0014*\u00020\u0015H\u0002\"\u001f\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0016"}, d2={"mapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData$Companion;", "getMapper", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData$Companion;)Lcom/fasterxml/jackson/databind/ObjectMapper;", "mapper$delegate", "Lkotlin/Lazy;", "buildClientHintsData", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/UserAgentClientHints;", "pixelParams", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent$PixelParameters;", "from", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$Companion;", "bridgedEvent", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData$Companion;", "isVaguelyTruthy", "", "", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nServerSideEventFromBridgedClientEventExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSideEventFromBridgedClientEventExtension.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/extensions/ServerSideEventFromBridgedClientEventExtensionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,168:1\n1#2:169\n808#3,11:170\n808#3,11:181\n808#3,11:199\n295#3:210\n808#3,11:211\n296#3:222\n13346#4,2:192\n13346#4,2:196\n32#5,2:194\n216#6:198\n217#6:223\n*S KotlinDebug\n*F\n+ 1 ServerSideEventFromBridgedClientEventExtension.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/extensions/ServerSideEventFromBridgedClientEventExtensionKt\n*L\n41#1:170,11\n42#1:181,11\n97#1:199,11\n98#1:210\n100#1:211,11\n98#1:222\n42#1:192,2\n85#1:196,2\n74#1:194,2\n93#1:198\n93#1:223\n*E\n"})
public final class ServerSideEventFromBridgedClientEventExtensionKt {
    @NotNull
    private static final Lazy mapper$delegate = LazyKt.lazy((Function0)mapper.2.INSTANCE);

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final ServerSideEvent.UserData from(@NotNull ServerSideEvent.UserData.Companion $this$from, @NotNull BridgedClientEvent bridgedEvent) {
        void $this$filterIsInstanceTo$iv$iv;
        void $this$filterIsInstance$iv;
        UserAgentClientHints it;
        String it2;
        String string;
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)bridgedEvent, (String)"bridgedEvent");
        BridgedClientEvent.PixelParameters pixelParams = bridgedEvent.getPayload();
        UserAgentClientHints pixelClientHints = ServerSideEventFromBridgedClientEventExtensionKt.buildClientHintsData(pixelParams);
        Object $this$from_u24lambda_u243 = object = new ServerSideEvent.UserData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0xFFFFFFF, null);
        boolean bl = false;
        String string2 = pixelParams.getClickIdCookie();
        if (string2 != null) {
            it2 = string = string2;
            boolean bl2 = false;
            ((ServerSideEvent.UserData)$this$from_u24lambda_u243).setClickId(it2);
        }
        String string3 = pixelParams.getDomainScopedBrowserIdCookie();
        if (string3 != null) {
            it2 = string = string3;
            boolean bl3 = false;
            ((ServerSideEvent.UserData)$this$from_u24lambda_u243).setBrowserId(it2);
        }
        UserAgentClientHints userAgentClientHints = pixelClientHints;
        if (userAgentClientHints != null) {
            UserAgentClientHints userAgentClientHints2 = userAgentClientHints;
            it = userAgentClientHints2;
            boolean bl4 = false;
            ((ServerSideEvent.UserData)$this$from_u24lambda_u243).setUserAgentClientHints(it);
        }
        ServerSideEvent.UserData userData = object;
        $this$from_u24lambda_u243 = KClasses.getDeclaredMemberProperties((KClass)Reflection.getOrCreateKotlinClass(ServerSideEvent.UserData.class));
        boolean $i$f$filterIsInstance = false;
        it = $this$filterIsInstance$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterIsInstanceTo2 = false;
        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv) {
            if (!(element$iv$iv instanceof KMutableProperty)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        for (KMutableProperty prop : (List)destination$iv$iv) {
            void $this$filterIsInstanceTo$iv$iv2;
            Iterable $this$filterIsInstance$iv2 = prop.getAnnotations();
            boolean $i$f$filterIsInstance2 = false;
            Iterable $i$f$filterIsInstanceTo2 = $this$filterIsInstance$iv2;
            Collection destination$iv$iv2 = new ArrayList();
            boolean $i$f$filterIsInstanceTo3 = false;
            for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv2) {
                if (!(element$iv$iv instanceof ClientEventPropertyKey)) continue;
                destination$iv$iv2.add(element$iv$iv);
            }
            String[] stringArray = (String[])CollectionsKt.firstOrNull((List)((List)destination$iv$iv2));
            if (stringArray == null || (stringArray = stringArray.keys()) == null) continue;
            String[] $this$forEach$iv = stringArray;
            boolean $i$f$forEach = false;
            int n = $this$forEach$iv.length;
            for (int i = 0; i < n; ++i) {
                Object[] objectArray;
                String element$iv;
                String key = element$iv = $this$forEach$iv[i];
                boolean bl5 = false;
                Object object2 = pixelParams.getUserData();
                if (object2 == null || (object2 = object2.get(key)) == null) {
                    Map<String, String> map = pixelParams.getUserDataFormFields();
                    object2 = map != null ? map.get(key) : null;
                    if (object2 == null) continue;
                }
                Map<String, String> value = object2;
                if (StringsKt.contains$default((CharSequence)prop.getReturnType().toString(), (CharSequence)"kotlin.collections.List", (boolean)false, (int)2, null)) {
                    objectArray = new Object[2];
                    objectArray[0] = userData;
                    String[] stringArray2 = new String[]{","};
                    objectArray[1] = StringsKt.split$default((CharSequence)((CharSequence)((Object)value)), (String[])stringArray2, (boolean)false, (int)0, (int)6, null);
                    prop.getSetter().call(objectArray);
                    continue;
                }
                objectArray = new Object[]{userData, value};
                prop.getSetter().call(objectArray);
            }
        }
        return userData;
    }

    @NotNull
    public static final ObjectMapper getMapper(@NotNull ServerSideEvent.CustomData.Companion $this$mapper) {
        Intrinsics.checkNotNullParameter((Object)$this$mapper, (String)"<this>");
        Lazy lazy = mapper$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (ObjectMapper)object;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @NotNull
    public static final ServerSideEvent.CustomData from(@NotNull ServerSideEvent.CustomData.Companion $this$from, @NotNull BridgedClientEvent bridgedEvent) {
        Iterator<Map.Entry<String, String>> iterator;
        Object object;
        BridgedClientEvent.PixelParameters pixelParams;
        block15: {
            Object object2;
            Iterator<Map.Entry<String, String>> it;
            Object $this$from_u24lambda_u249;
            block14: {
                Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
                Intrinsics.checkNotNullParameter((Object)bridgedEvent, (String)"bridgedEvent");
                pixelParams = bridgedEvent.getPayload();
                object = new ArrayList();
                List list = new ArrayList();
                $this$from_u24lambda_u249 = object = new ServerSideEvent.CustomData(null, null, null, null, list, (List)object, null, null, null, null, null, null, null, null, null, null, null, 131023, null);
                boolean bl = false;
                Object object3 = pixelParams.getCustomData();
                if (object3 != null && (object3 = object3.get("contents")) != null) {
                    it = iterator = object3;
                    boolean bl2 = false;
                    try {
                        Iterator iterator2 = new JsonArray((String)((Object)it)).iterator();
                        Intrinsics.checkNotNullExpressionValue((Object)iterator2, (String)"iterator(...)");
                        Iterator $this$forEach$iv = iterator2;
                        boolean $i$f$forEach = false;
                        Iterator iterator3 = $this$forEach$iv;
                        while (iterator3.hasNext()) {
                            Object element$iv3;
                            Object msg = element$iv3 = iterator3.next();
                            boolean bl3 = false;
                            List<DynamicProductAdsProduct> list2 = ((ServerSideEvent.CustomData)$this$from_u24lambda_u249).getContents();
                            if (list2 == null) continue;
                            Object object4 = JsonObject.mapFrom(msg).mapTo(DynamicProductAdsProduct.class);
                            Intrinsics.checkNotNullExpressionValue((Object)object4, (String)"mapTo(...)");
                            list2.add((DynamicProductAdsProduct)object4);
                        }
                    }
                    catch (RuntimeException runtimeException) {
                        List<DynamicProductAdsProduct> list3 = ((ServerSideEvent.CustomData)$this$from_u24lambda_u249).getContents();
                        if (list3 == null) break block14;
                        Object object5 = new JsonObject((String)((Object)it)).mapTo(DynamicProductAdsProduct.class);
                        Intrinsics.checkNotNullExpressionValue((Object)object5, (String)"mapTo(...)");
                        list3.add((DynamicProductAdsProduct)object5);
                    }
                }
            }
            if ((object2 = pixelParams.getCustomData()) != null && (object2 = object2.get("content_ids")) != null) {
                it = iterator = object2;
                boolean bl = false;
                try {
                    String[] myObjects;
                    Object object6 = ServerSideEventFromBridgedClientEventExtensionKt.getMapper($this$from).readValue(it, String[].class);
                    Intrinsics.checkNotNullExpressionValue((Object)object6, (String)"readValue(...)");
                    String[] $this$forEach$iv2 = myObjects = (String[])object6;
                    boolean $i$f$forEach = false;
                    int msg = $this$forEach$iv2.length;
                    for (int element$iv3 = 0; element$iv3 < msg; ++element$iv3) {
                        String element$iv2;
                        String msg2 = element$iv2 = $this$forEach$iv2[element$iv3];
                        boolean bl4 = false;
                        List<String> list = ((ServerSideEvent.CustomData)$this$from_u24lambda_u249).getContentIds();
                        if (list == null) continue;
                        list.add(msg2);
                    }
                }
                catch (JsonProcessingException jsonProcessingException) {
                    List<String> list = ((ServerSideEvent.CustomData)$this$from_u24lambda_u249).getContentIds();
                    if (list == null) break block15;
                    list.add((String)((Object)it));
                }
            }
        }
        Object customData = object;
        Map<String, String> map = pixelParams.getCustomData();
        if (map != null) {
            Map<String, String> $this$forEach$iv = map;
            boolean $i$f$forEach = false;
            iterator = $this$forEach$iv.entrySet().iterator();
            while (iterator.hasNext()) {
                Object v11;
                Map.Entry<String, String> entry;
                block16: {
                    void $this$firstOrNull$iv;
                    void $this$filterIsInstanceTo$iv$iv;
                    Iterable $this$filterIsInstance$iv;
                    Map.Entry<String, String> element$iv;
                    entry = element$iv = iterator.next();
                    boolean bl = false;
                    Iterable $this$forEach$iv2 = KClasses.getDeclaredMemberProperties((KClass)Reflection.getOrCreateKotlinClass(ServerSideEvent.CustomData.class));
                    boolean $i$f$filterIsInstance = false;
                    void element$iv3 = $this$filterIsInstance$iv;
                    Collection destination$iv$iv = new ArrayList();
                    boolean $i$f$filterIsInstanceTo = false;
                    for (Object t : $this$filterIsInstanceTo$iv$iv) {
                        if (!(t instanceof KMutableProperty)) continue;
                        destination$iv$iv.add(t);
                    }
                    $this$filterIsInstance$iv = (List)destination$iv$iv;
                    boolean $i$f$firstOrNull = false;
                    for (Object element$iv4 : $this$firstOrNull$iv) {
                        Object[] objectArray;
                        void $this$filterIsInstanceTo$iv$iv2;
                        KMutableProperty prop = (KMutableProperty)element$iv4;
                        boolean bl5 = false;
                        Iterable iterable = prop.getAnnotations();
                        boolean $i$f$filterIsInstance2 = false;
                        Iterable iterable2 = iterable;
                        Collection destination$iv$iv2 = new ArrayList();
                        boolean $i$f$filterIsInstanceTo2 = false;
                        for (Object element$iv$iv : $this$filterIsInstanceTo$iv$iv2) {
                            if (!(element$iv$iv instanceof ClientEventPropertyKey)) continue;
                            destination$iv$iv2.add(element$iv$iv);
                        }
                        ClientEventPropertyKey clientEventPropertyKey = (ClientEventPropertyKey)CollectionsKt.firstOrNull((List)((List)destination$iv$iv2));
                        if (!(clientEventPropertyKey != null && (objectArray = clientEventPropertyKey.keys()) != null ? ArraysKt.contains((Object[])objectArray, (Object)entry.getKey()) : false)) continue;
                        v11 = element$iv4;
                        break block16;
                    }
                    v11 = null;
                }
                KMutableProperty matchedProp = v11;
                if (matchedProp != null) {
                    Object[] objectArray = new Object[]{customData, entry.getValue()};
                    matchedProp.getSetter().call(objectArray);
                    continue;
                }
                if (Intrinsics.areEqual((Object)entry.getKey(), (Object)"contents") || Intrinsics.areEqual((Object)entry.getKey(), (Object)"content_ids")) continue;
                HashMap<String, Object> hashMap = ((ServerSideEvent.CustomData)customData).getCustomProperties();
                if (hashMap == null) continue;
                hashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return customData;
    }

    @NotNull
    public static final ServerSideEvent from(@NotNull ServerSideEvent.Companion $this$from, @NotNull BridgedClientEvent bridgedEvent) {
        ServerSideEvent serverSideEvent;
        block3: {
            String it;
            String string;
            ServerSideEvent $this$from_u24lambda_u2414;
            BridgedClientEvent.PixelParameters pixelParams;
            block2: {
                Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
                Intrinsics.checkNotNullParameter((Object)bridgedEvent, (String)"bridgedEvent");
                pixelParams = bridgedEvent.getPayload();
                String string2 = pixelParams.getEvent();
                if (string2 == null) {
                    String string3 = "Required value was null.";
                    throw new IllegalStateException(string3.toString());
                }
                $this$from_u24lambda_u2414 = serverSideEvent = new ServerSideEvent(string2, ServerSideEventFromBridgedClientEventExtensionKt.from(ServerSideEvent.UserData.Companion, bridgedEvent), ServerSideEventFromBridgedClientEventExtensionKt.from(ServerSideEvent.CustomData.Companion, bridgedEvent), null, null, null, null, ActionSource.WEBSITE, bridgedEvent.getPayload().getDataProcessingOptions(), bridgedEvent.getPayload().getDataProcessingOptionsCountry(), bridgedEvent.getPayload().getDataProcessingOptionsState(), null, null, null, null, null, null, null, null, null, null, null, false, null, 0xFFF878, null);
                boolean bl = false;
                String string4 = pixelParams.getEventId();
                if (string4 != null) {
                    it = string = string4;
                    boolean bl2 = false;
                    $this$from_u24lambda_u2414.setEventId(it);
                }
                if (pixelParams.getInIframe() == null) break block2;
                String string5 = pixelParams.getInIframe();
                Intrinsics.checkNotNull((Object)string5);
                if (!ServerSideEventFromBridgedClientEventExtensionKt.isVaguelyTruthy(string5) || pixelParams.getReferLink() == null) break block2;
                $this$from_u24lambda_u2414.setEventSourceUrl(pixelParams.getReferLink());
                $this$from_u24lambda_u2414.setReferrerUrl(pixelParams.getReferLink());
                break block3;
            }
            String string6 = pixelParams.getDocumentLink();
            if (string6 == null) break block3;
            it = string = string6;
            boolean bl = false;
            $this$from_u24lambda_u2414.setEventSourceUrl(it);
        }
        return serverSideEvent;
    }

    private static final boolean isVaguelyTruthy(String $this$isVaguelyTruthy) {
        return Intrinsics.areEqual((Object)$this$isVaguelyTruthy, (Object)"1") || Intrinsics.areEqual((Object)$this$isVaguelyTruthy, (Object)"true");
    }

    private static final UserAgentClientHints buildClientHintsData(BridgedClientEvent.PixelParameters pixelParams) {
        String pixelDeviceModel = pixelParams.getClientHintsDeviceModel();
        String pixelPlatformVersion = pixelParams.getClientHintsPlatformVersion();
        String pixelBrowserFullVersion = pixelParams.getClientHintsBrowserFullVersion();
        if (pixelDeviceModel != null || pixelPlatformVersion != null || pixelBrowserFullVersion != null) {
            return new UserAgentClientHints(pixelPlatformVersion, pixelDeviceModel, pixelBrowserFullVersion);
        }
        return null;
    }
}

