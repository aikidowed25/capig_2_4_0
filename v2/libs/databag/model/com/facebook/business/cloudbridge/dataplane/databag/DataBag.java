/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.JsonNode
 *  com.fasterxml.jackson.databind.annotation.JsonDeserialize
 *  com.fasterxml.jackson.databind.annotation.JsonSerialize
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag;

import com.facebook.business.cloudbridge.dataplane.databag.DataBagDeserializer;
import com.facebook.business.cloudbridge.dataplane.databag.DataBagSerializer;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagAccessor;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonDeserialize(using=DataBagDeserializer.class)
@JsonSerialize(using=DataBagSerializer.class)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0000J$\u0010\u0014\u001a\u0004\u0018\u0001H\u0015\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0017H\u0086\u0002\u00a2\u0006\u0002\u0010\u0018J$\u0010\b\u001a\u0004\u0018\u0001H\u0015\"\n\b\u0000\u0010\u0015\u0018\u0001*\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u0004H\u0086\b\u00a2\u0006\u0002\u0010\u001aJ%\u0010\u001b\u001a\u00020\u001c\"\b\b\u0000\u0010\u0015*\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0002\u001a\u0002H\u0015\u00a2\u0006\u0002\u0010\u001dJ,\u0010\u001e\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u00150 2\b\u0010!\u001a\u0004\u0018\u0001H\u0015H\u0086\u0002\u00a2\u0006\u0002\u0010\"J'\u0010#\u001a\u00020\u001c\"\u0004\b\u0000\u0010\u00152\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\u00150 2\u0006\u0010\u0002\u001a\u0002H\u0015\u00a2\u0006\u0002\u0010\"J\b\u0010%\u001a\u00020\u0004H\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\f0\u000b8F\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u00a8\u0006&"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "", "data", "", "", "Lcom/fasterxml/jackson/databind/JsonNode;", "context", "(Ljava/util/Map;Ljava/util/Map;)V", "getContext", "()Ljava/util/Map;", "rawEntries", "", "Lkotlin/Pair;", "getRawEntries", "()Ljava/util/List;", "contains", "", "accessor", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagAccessor;", "copy", "get", "T", "reader", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagReader;", "(Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagReader;)Ljava/lang/Object;", "key", "(Ljava/lang/String;)Ljava/lang/Object;", "putContext", "", "(Ljava/lang/String;Ljava/lang/Object;)V", "set", "writer", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagWriter;", "value", "(Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagWriter;Ljava/lang/Object;)V", "setIfAbsent", "item", "toString", "signals.cloudbridge.v2.libs.databag.model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataBag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataBag.kt\ncom/facebook/business/cloudbridge/dataplane/databag/DataBag\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,74:1\n1#2:75\n1863#3,2:76\n1557#3:78\n1628#3,3:79\n1863#3,2:82\n37#4,2:84\n*S KotlinDebug\n*F\n+ 1 DataBag.kt\ncom/facebook/business/cloudbridge/dataplane/databag/DataBag\n*L\n37#1:76,2\n44#1:78\n44#1:79,3\n48#1:82,2\n54#1:84,2\n*E\n"})
public final class DataBag {
    @NotNull
    private final Map<String, JsonNode> data;
    @NotNull
    private final Map<String, Object> context;

    public DataBag(@NotNull Map<String, JsonNode> data, @NotNull Map<String, Object> context) {
        Intrinsics.checkNotNullParameter(data, (String)"data");
        Intrinsics.checkNotNullParameter(context, (String)"context");
        this.data = data;
        this.context = context;
    }

    public /* synthetic */ DataBag(Map map, Map map2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = new LinkedHashMap();
        }
        if ((n & 2) != 0) {
            map2 = new LinkedHashMap();
        }
        this(map, map2);
    }

    @NotNull
    public final Map<String, Object> getContext() {
        return this.context;
    }

    @Nullable
    public final <T> T get(@NotNull DataBagReader<T> reader) {
        T t;
        Intrinsics.checkNotNullParameter(reader, (String)"reader");
        if (this.contains(reader)) {
            JsonNode jsonNode;
            DataBagReader<T> dataBagReader;
            block5: {
                Iterable iterable = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)reader.getKey()), (Iterable)reader.getAlias());
                dataBagReader = reader;
                for (String it : iterable) {
                    boolean bl = false;
                    jsonNode = this.data.get(it);
                    if (jsonNode == null) {
                        continue;
                    }
                    break block5;
                }
                jsonNode = null;
            }
            if (jsonNode == null) {
                throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
            }
            t = dataBagReader.deserialize(jsonNode);
        } else {
            t = null;
        }
        return t;
    }

    public final <T> void set(@NotNull DataBagWriter<T> writer, @Nullable T value) {
        Intrinsics.checkNotNullParameter(writer, (String)"writer");
        if (value == null) {
            this.data.remove(writer.getKey());
            Iterable $this$forEach$iv = writer.getAlias();
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                String it = (String)element$iv;
                boolean bl = false;
                this.data.remove(it);
            }
        } else {
            this.data.put(writer.getKey(), writer.serialize(value));
        }
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<Pair<String, JsonNode>> getRawEntries() {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = this.data.entrySet();
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Map.Entry entry = (Map.Entry)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            String key = (String)entry.getKey();
            JsonNode value = (JsonNode)entry.getValue();
            collection.add(new Pair((Object)key, (Object)value));
        }
        return (List)destination$iv$iv;
    }

    public final boolean contains(@NotNull DataBagAccessor accessor) {
        Intrinsics.checkNotNullParameter((Object)accessor, (String)"accessor");
        boolean result = false;
        result = this.data.containsKey(accessor.getKey());
        Iterable $this$forEach$iv = accessor.getAlias();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            String it = (String)element$iv;
            boolean bl = false;
            result = result || this.data.containsKey(it);
        }
        return result;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final DataBag copy() {
        void it;
        Object $this$toTypedArray$iv = this.getRawEntries();
        boolean $i$f$toTypedArray = false;
        Object thisCollection$iv = $this$toTypedArray$iv;
        Object object = thisCollection$iv.toArray(new Pair[0]);
        Map map = MapsKt.mutableMapOf((Pair[])Arrays.copyOf(object, ((Pair[])object).length));
        $this$toTypedArray$iv = object = (Map)new LinkedHashMap();
        Map map2 = map;
        boolean bl = false;
        it.putAll(this.context);
        Object object2 = object;
        Map map3 = map2;
        return new DataBag(map3, (Map<String, Object>)object2);
    }

    public final <T> void setIfAbsent(@NotNull DataBagWriter<T> item, T data) {
        Intrinsics.checkNotNullParameter(item, (String)"item");
        if (!this.contains(item)) {
            this.set(item, data);
        }
    }

    public final /* synthetic */ <T> T getContext(String key) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        boolean $i$f$getContext = false;
        Object object = this.getContext().get(key);
        Intrinsics.reifiedOperationMarker((int)2, (String)"T");
        return (T)object;
    }

    public final <T> void putContext(@NotNull String key, @NotNull T data) {
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter(data, (String)"data");
        this.context.put(key, data);
    }

    @NotNull
    public String toString() {
        return "*Masked DataBag*";
    }

    public DataBag() {
        this(null, null, 3, null);
    }
}

