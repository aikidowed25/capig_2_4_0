/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmClassMappingKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KAnnotatedElement
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KFunction
 *  kotlin.reflect.KMutableProperty
 *  kotlin.reflect.KParameter
 *  kotlin.reflect.full.KAnnotatedElements
 *  kotlin.reflect.full.KClasses
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.util;

import com.facebook.business.cloudbridge.service.eventbridge.data.ClientEventPropertyKey;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KAnnotatedElement;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KParameter;
import kotlin.reflect.full.KAnnotatedElements;
import kotlin.reflect.full.KClasses;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u001e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\"\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u001a\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u001a\u001e\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a8\u0006\n"}, d2={"getAnnotationValues", "", "", "kotlinClass", "Lkotlin/reflect/KClass;", "", "isUserDefined", "", "obj", "objectToMap", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nObjectMapConversion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectMapConversion.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/util/ObjectMapConversionKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,77:1\n808#2,11:78\n808#2,11:89\n13346#3,2:100\n*S KotlinDebug\n*F\n+ 1 ObjectMapConversion.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/util/ObjectMapConversionKt\n*L\n49#1:78,11\n50#1:89,11\n50#1:100,2\n*E\n"})
public final class ObjectMapConversionKt {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final boolean isUserDefined(@Nullable Object obj) {
        if (obj == null) return false;
        String string = obj.getClass().getName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getName(...)");
        if (StringsKt.startsWith$default((String)string, (String)"java.", (boolean)false, (int)2, null)) return false;
        return true;
    }

    private static final Map<String, String> getAnnotationValues(KClass<Object> kotlinClass) {
        KFunction primaryConstructor;
        Map mp = new LinkedHashMap();
        KFunction kFunction = primaryConstructor = KClasses.getPrimaryConstructor(kotlinClass);
        if ((kFunction != null ? kFunction.getParameters() : null) != null) {
            for (KParameter parameter : primaryConstructor.getParameters()) {
                JsonProperty jsonName = (JsonProperty)CollectionsKt.firstOrNull((List)KAnnotatedElements.findAnnotations((KAnnotatedElement)((KAnnotatedElement)parameter), (KClass)Reflection.getOrCreateKotlinClass(JsonProperty.class)));
                if (parameter.getName() == null) continue;
                JsonProperty jsonProperty = jsonName;
                if ((jsonProperty != null ? jsonProperty.value() : null) == null) continue;
                String string = parameter.getName();
                Intrinsics.checkNotNull((Object)string);
                mp.put(string, jsonName.value());
            }
        }
        return mp;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final Map<String, Object> objectToMap(@Nullable Object obj) {
        Map objMap = new LinkedHashMap();
        if (obj != null) {
            void $this$filterIsInstanceTo$iv$iv;
            Map<String, String> jsonPropertyFields = ObjectMapConversionKt.getAnnotationValues((KClass<Object>)JvmClassMappingKt.getKotlinClass(obj.getClass()));
            Object[] $this$filterIsInstance$iv = (Object[])KClasses.getDeclaredMemberProperties((KClass)JvmClassMappingKt.getKotlinClass(obj.getClass()));
            boolean $i$f$filterIsInstance = false;
            Object[] objectArray = $this$filterIsInstance$iv;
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
                if (stringArray != null && (stringArray = stringArray.keys()) != null) {
                    String[] $this$forEach$iv = stringArray;
                    boolean $i$f$forEach = false;
                    int n = $this$forEach$iv.length;
                    for (int i = 0; i < n; ++i) {
                        String element$iv;
                        String key = element$iv = $this$forEach$iv[i];
                        boolean bl = false;
                        Object[] objectArray2 = new Object[]{obj};
                        Map<String, Object> value = prop.getGetter().call(objectArray2);
                        if (ObjectMapConversionKt.isUserDefined(value)) {
                            value = ObjectMapConversionKt.objectToMap(value);
                        }
                        if (value != null) {
                            objMap.put(key, value);
                            continue;
                        }
                        objMap.put(key, "null");
                    }
                }
                if (!jsonPropertyFields.containsKey(prop.getName())) continue;
                objectArray = new Object[]{obj};
                Object value = prop.getGetter().call(objectArray);
                if (value != null) {
                    String string = jsonPropertyFields.get(prop.getName());
                    Intrinsics.checkNotNull((Object)string);
                    objMap.put(string, value);
                    continue;
                }
                String string = jsonPropertyFields.get(prop.getName());
                Intrinsics.checkNotNull((Object)string);
                objMap.put(string, "null");
            }
        }
        return objMap;
    }
}

