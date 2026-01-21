/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KAnnotatedElement
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KFunction
 *  kotlin.reflect.KParameter
 *  kotlin.reflect.KProperty1
 *  kotlin.reflect.full.KClasses
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors;

import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.annotations.UserDataFieldRule;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextEscaper;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextNormalizer;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KAnnotatedElement;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import kotlin.reflect.KParameter;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J$\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002J$\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006J4\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\"\u0010\u0011\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0012H\u0002JP\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\"\u0010\u0011\u001a\u001e\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "", "textHasher", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher;", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextHasher;)V", "applyHashing", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;", "userData", "applyHashingToField", "", "field", "fieldName", "annotation", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/annotations/UserDataFieldRule;", "applyNormalizationAndValidation", "normalizeAndValidation", "processAnnotatedFields", "operation", "Lkotlin/Function3;", "processListField", "", "unescapeRawValue", "value", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nUserDataFieldProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserDataFieldProcessor.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 KAnnotatedElements.kt\nkotlin/reflect/full/KAnnotatedElements\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,120:1\n1863#2:121\n288#2,2:123\n1611#2,9:125\n1863#2:134\n1864#2:136\n1620#2:137\n1864#2:138\n1279#2,2:139\n1293#2,2:141\n1296#2:144\n1611#2,9:145\n1863#2:154\n1864#2:156\n1620#2:157\n20#3:122\n1#4:135\n1#4:143\n1#4:155\n13346#5,2:158\n*S KotlinDebug\n*F\n+ 1 UserDataFieldProcessor.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor\n*L\n37#1:121\n38#1:123,2\n46#1:125,9\n46#1:134\n46#1:136\n46#1:137\n37#1:138\n63#1:139,2\n63#1:141,2\n63#1:144\n79#1:145,9\n79#1:154\n79#1:156\n79#1:157\n38#1:122\n46#1:135\n79#1:155\n92#1:158,2\n*E\n"})
public final class UserDataFieldProcessor {
    @NotNull
    private final TextHasher textHasher;

    @Inject
    public UserDataFieldProcessor(@NotNull TextHasher textHasher) {
        Intrinsics.checkNotNullParameter((Object)textHasher, (String)"textHasher");
        this.textHasher = textHasher;
    }

    @NotNull
    public final ServerSideEvent.UserData normalizeAndValidation(@NotNull ServerSideEvent.UserData userData) {
        Intrinsics.checkNotNullParameter((Object)userData, (String)"userData");
        return this.processAnnotatedFields(userData, (Function3<? super String, ? super String, ? super UserDataFieldRule, String>)((Function3)new Function3<String, String, UserDataFieldRule, String>((Object)this){

            public final String invoke(String p0, String p1, UserDataFieldRule p2) {
                Intrinsics.checkNotNullParameter((Object)p1, (String)"p1");
                Intrinsics.checkNotNullParameter((Object)p2, (String)"p2");
                return UserDataFieldProcessor.access$applyNormalizationAndValidation((UserDataFieldProcessor)this.receiver, p0, p1, p2);
            }
        }));
    }

    @NotNull
    public final ServerSideEvent.UserData applyHashing(@NotNull ServerSideEvent.UserData userData) {
        Intrinsics.checkNotNullParameter((Object)userData, (String)"userData");
        return this.processAnnotatedFields(userData, (Function3<? super String, ? super String, ? super UserDataFieldRule, String>)((Function3)new Function3<String, String, UserDataFieldRule, String>((Object)this){

            public final String invoke(String p0, String p1, UserDataFieldRule p2) {
                Intrinsics.checkNotNullParameter((Object)p1, (String)"p1");
                Intrinsics.checkNotNullParameter((Object)p2, (String)"p2");
                return UserDataFieldProcessor.access$applyHashingToField((UserDataFieldProcessor)this.receiver, p0, p1, p2);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    private final ServerSideEvent.UserData processAnnotatedFields(ServerSideEvent.UserData userData, Function3<? super String, ? super String, ? super UserDataFieldRule, String> operation) {
        void $this$associateWith$iv;
        List<String> currentValue;
        Collection properties = KClasses.getMemberProperties((KClass)Reflection.getOrCreateKotlinClass(ServerSideEvent.UserData.class));
        Map processedValues = new LinkedHashMap();
        Iterable $this$forEach$iv = properties;
        boolean $i$f$forEach22 = false;
        for (Object element$iv : $this$forEach$iv) {
            Object object;
            UserDataFieldRule annotation;
            Object v0;
            KProperty1 property;
            block8: {
                property = (KProperty1)element$iv;
                boolean bl = false;
                KAnnotatedElement $this$findAnnotation$iv = (KAnnotatedElement)property;
                boolean $i$f$findAnnotation = false;
                Iterable $this$firstOrNull$iv$iv = $this$findAnnotation$iv.getAnnotations();
                boolean $i$f$firstOrNull = false;
                for (Object element$iv$iv : $this$firstOrNull$iv$iv) {
                    Annotation it$iv = (Annotation)element$iv$iv;
                    boolean bl2 = false;
                    if (!(it$iv instanceof UserDataFieldRule)) continue;
                    v0 = element$iv$iv;
                    break block8;
                }
                v0 = null;
            }
            if ((annotation = (UserDataFieldRule)((Annotation)v0)) == null) continue;
            String fieldName = property.getName();
            currentValue = property.get((Object)userData);
            if (currentValue instanceof List) {
                void $this$mapNotNullTo$iv$iv;
                void $this$mapNotNull$iv;
                Object element$iv$iv;
                Iterable $i$f$firstOrNull = currentValue;
                UserDataFieldProcessor userDataFieldProcessor = this;
                boolean $i$f$mapNotNull = false;
                element$iv$iv = $this$mapNotNull$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$mapNotNullTo = false;
                void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                boolean $i$f$forEach = false;
                Iterator iterator = $this$forEach$iv$iv$iv.iterator();
                while (iterator.hasNext()) {
                    String it$iv$iv;
                    Object element$iv$iv$iv;
                    Object element$iv$iv2 = element$iv$iv$iv = iterator.next();
                    boolean bl = false;
                    Object it = element$iv$iv2;
                    boolean bl3 = false;
                    Object t = it;
                    if ((t != null ? t.toString() : null) == null) continue;
                    it$iv$iv = it$iv$iv;
                    boolean bl4 = false;
                    destination$iv$iv.add(it$iv$iv);
                }
                object = userDataFieldProcessor.processListField((List)destination$iv$iv, fieldName, annotation, operation);
            } else {
                List<String> list = currentValue;
                object = (list == null ? true : list instanceof String) ? operation.invoke((Object)currentValue, (Object)fieldName, (Object)annotation) : currentValue;
            }
            List<String> processedValue = object;
            processedValues.put(fieldName, processedValue);
        }
        KFunction kFunction = (KFunction)CollectionsKt.first((Iterable)Reflection.getOrCreateKotlinClass(ServerSideEvent.UserData.class).getConstructors());
        KFunction kFunction2 = KClasses.getPrimaryConstructor((KClass)Reflection.getOrCreateKotlinClass(ServerSideEvent.UserData.class));
        Intrinsics.checkNotNull((Object)kFunction2);
        Iterable $i$f$forEach22 = kFunction2.getParameters();
        KFunction kFunction3 = kFunction;
        boolean $i$f$associateWith = false;
        LinkedHashMap result$iv = new LinkedHashMap(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
        void $this$associateWithTo$iv$iv = $this$associateWith$iv;
        boolean $i$f$associateWithTo = false;
        for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
            void parameter;
            currentValue = (KParameter)element$iv$iv;
            Object t = element$iv$iv;
            Map map = result$iv;
            boolean bl = false;
            Object object = processedValues.get(parameter.getName());
            if (object == null) {
                Object v7;
                block9: {
                    Iterable iterable = properties;
                    Iterator iterator = iterable.iterator();
                    while (iterator.hasNext()) {
                        Object t2 = iterator.next();
                        KProperty1 it = (KProperty1)t2;
                        boolean bl5 = false;
                        if (!Intrinsics.areEqual((Object)it.getName(), (Object)parameter.getName())) continue;
                        v7 = t2;
                        break block9;
                    }
                    v7 = null;
                }
                KProperty1 kProperty1 = v7;
                object = kProperty1 != null ? kProperty1.get((Object)userData) : null;
            }
            Object v = object;
            map.put(t, v);
        }
        ServerSideEvent.UserData updatedInstance = (ServerSideEvent.UserData)kFunction3.callBy((Map)result$iv);
        return updatedInstance;
    }

    /*
     * WARNING - void declaration
     */
    private final List<String> processListField(List<String> field, String fieldName, UserDataFieldRule annotation, Function3<? super String, ? super String, ? super UserDataFieldRule, String> operation) {
        void $this$mapNotNullTo$iv$iv;
        Iterable $this$mapNotNull$iv = field;
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            String it$iv$iv;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            String value = (String)element$iv$iv;
            boolean bl2 = false;
            if ((String)operation.invoke((Object)value, (Object)fieldName, (Object)annotation) == null) continue;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        return (List)destination$iv$iv;
    }

    private final String applyNormalizationAndValidation(String field, String fieldName, UserDataFieldRule annotation) {
        String string;
        String string2 = field;
        if (string2 != null) {
            String it = string2;
            boolean bl = false;
            if (this.textHasher.isHashedValue(it)) {
                return it;
            }
            Object normalizedValue = null;
            normalizedValue = this.unescapeRawValue(it);
            TextNormalizer[] $this$forEach$iv = annotation.normalizers();
            boolean $i$f$forEach = false;
            int n = $this$forEach$iv.length;
            for (int i = 0; i < n; ++i) {
                TextNormalizer element$iv;
                TextNormalizer normalizer = element$iv = $this$forEach$iv[i];
                boolean bl2 = false;
                normalizedValue = normalizer.getOperation().invoke(normalizedValue);
            }
            if (!((Boolean)annotation.validator().getCheck().invoke(normalizedValue)).booleanValue()) {
                throw new IllegalArgumentException("Field " + fieldName + " did not validate");
            }
            string = normalizedValue;
        } else {
            string = null;
        }
        return string;
    }

    private final String applyHashingToField(String field, String fieldName, UserDataFieldRule annotation) {
        String string;
        String string2 = field;
        if (string2 != null) {
            String it = string2;
            boolean bl = false;
            if (annotation.hashBeforeSendingMeta()) {
                return this.textHasher.hashIfNotHashed(it);
            }
            string = it;
        } else {
            string = null;
        }
        return string;
    }

    private final String unescapeRawValue(String value) {
        return TextEscaper.INSTANCE.unescapeField(value);
    }

    public static final /* synthetic */ String access$applyNormalizationAndValidation(UserDataFieldProcessor $this, String field, String fieldName, UserDataFieldRule annotation) {
        return $this.applyNormalizationAndValidation(field, fieldName, annotation);
    }

    public static final /* synthetic */ String access$applyHashingToField(UserDataFieldProcessor $this, String field, String fieldName, UserDataFieldRule annotation) {
        return $this.applyHashingToField(field, fieldName, annotation);
    }
}

