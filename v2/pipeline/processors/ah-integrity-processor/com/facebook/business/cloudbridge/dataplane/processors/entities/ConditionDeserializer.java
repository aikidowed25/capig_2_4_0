/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.processors.entities;

import com.facebook.business.cloudbridge.dataplane.processors.entities.OrCondition;
import com.facebook.business.cloudbridge.dataplane.processors.entities.RuleCondition;
import com.facebook.business.cloudbridge.dataplane.processors.entities.SingleCondition;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/entities/ConditionDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/RuleCondition;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "parseSingleCondition", "Lcom/facebook/business/cloudbridge/dataplane/processors/entities/SingleCondition;", "jsonObject", "Lcom/google/gson/JsonObject;", "signals.cloudbridge.v2.pipeline.processors.ah-integrity-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nRuleCondition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuleCondition.kt\ncom/facebook/business/cloudbridge/dataplane/processors/entities/ConditionDeserializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1557#2:64\n1628#2,3:65\n1557#2:68\n1628#2,3:69\n*S KotlinDebug\n*F\n+ 1 RuleCondition.kt\ncom/facebook/business/cloudbridge/dataplane/processors/entities/ConditionDeserializer\n*L\n40#1:64\n40#1:65,3\n47#1:68\n47#1:69,3\n*E\n"})
public final class ConditionDeserializer
implements JsonDeserializer<RuleCondition> {
    /*
     * WARNING - void declaration
     */
    @NotNull
    public RuleCondition deserialize(@NotNull JsonElement json, @NotNull Type typeOfT, @NotNull JsonDeserializationContext context) {
        JsonObject jsonObject;
        block6: {
            void $this$mapTo$iv$iv;
            Object object;
            Object fieldName;
            List orConditions;
            Collection collection;
            Object item$iv$iv2;
            block8: {
                block7: {
                    void $this$mapTo$iv$iv2;
                    Intrinsics.checkNotNullParameter((Object)json, (String)"json");
                    Intrinsics.checkNotNullParameter((Object)typeOfT, (String)"typeOfT");
                    Intrinsics.checkNotNullParameter((Object)context, (String)"context");
                    jsonObject = json.getAsJsonObject();
                    if (!jsonObject.has("or")) break block6;
                    JsonArray jsonArray = jsonObject.getAsJsonArray("or");
                    Intrinsics.checkNotNullExpressionValue((Object)jsonArray, (String)"getAsJsonArray(...)");
                    Iterable $this$map$iv = (Iterable)jsonArray;
                    boolean $i$f$map = false;
                    Iterable iterable = $this$map$iv;
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    boolean $i$f$mapTo = false;
                    for (Object item$iv$iv2 : $this$mapTo$iv$iv2) {
                        void element;
                        JsonElement jsonElement = (JsonElement)item$iv$iv2;
                        collection = destination$iv$iv;
                        boolean bl = false;
                        JsonObject jsonObject2 = element.getAsJsonObject();
                        Intrinsics.checkNotNullExpressionValue((Object)jsonObject2, (String)"getAsJsonObject(...)");
                        collection.add(this.parseSingleCondition(jsonObject2));
                    }
                    orConditions = (List)destination$iv$iv;
                    SingleCondition firstCondition = (SingleCondition)CollectionsKt.firstOrNull((List)orConditions);
                    Object object2 = firstCondition;
                    if (object2 == null || (object2 = ((SingleCondition)object2).getFieldName()) == null) {
                        object2 = fieldName = "";
                    }
                    if ((object = firstCondition) == null || (object = ((SingleCondition)object).getOperator()) == null) break block7;
                    String string = ((String)object).toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
                    object = string;
                    if (string != null) break block8;
                }
                object = "";
            }
            Object operator = object;
            Iterable $this$map$iv = orConditions;
            boolean $i$f$map = false;
            item$iv$iv2 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv3 : $this$mapTo$iv$iv) {
                void it;
                SingleCondition singleCondition = (SingleCondition)item$iv$iv3;
                collection = destination$iv$iv;
                boolean bl = false;
                collection.add(it.getFieldValue());
            }
            List fieldValues = (List)destination$iv$iv;
            return new OrCondition((String)fieldName, (String)operator, fieldValues);
        }
        Intrinsics.checkNotNull((Object)jsonObject);
        return this.parseSingleCondition(jsonObject);
    }

    private final SingleCondition parseSingleCondition(JsonObject jsonObject) {
        Set set = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue((Object)set, (String)"entrySet(...)");
        Map.Entry entry = (Map.Entry)CollectionsKt.first((Iterable)set);
        String fieldName = (String)entry.getKey();
        Set set2 = ((JsonElement)entry.getValue()).getAsJsonObject().entrySet();
        Intrinsics.checkNotNullExpressionValue((Object)set2, (String)"entrySet(...)");
        Map.Entry operatorEntry = (Map.Entry)CollectionsKt.first((Iterable)set2);
        Object k = operatorEntry.getKey();
        Intrinsics.checkNotNullExpressionValue(k, (String)"<get-key>(...)");
        String string = ((String)k).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
        String operator = string;
        String fieldValue = ((JsonElement)operatorEntry.getValue()).getAsString();
        Intrinsics.checkNotNull((Object)fieldName);
        Intrinsics.checkNotNull((Object)fieldValue);
        return new SingleCondition(fieldName, operator, fieldValue);
    }
}

