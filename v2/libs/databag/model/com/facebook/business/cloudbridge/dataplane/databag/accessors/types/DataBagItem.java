/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.core.TreeNode
 *  com.fasterxml.jackson.databind.JsonNode
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmClassMappingKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors.types;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagObjectMapper;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B+\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n\u00a2\u0006\u0002\u0010\u000bJ\u0015\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016\u00a2\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00028\u0000H\u0016\u00a2\u0006\u0002\u0010\u0015R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagItem;", "T", "", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagReader;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/types/DataBagWriter;", "klass", "Lkotlin/reflect/KClass;", "key", "", "alias", "", "(Lkotlin/reflect/KClass;Ljava/lang/String;Ljava/util/List;)V", "getAlias", "()Ljava/util/List;", "getKey", "()Ljava/lang/String;", "deserialize", "value", "Lcom/fasterxml/jackson/databind/JsonNode;", "(Lcom/fasterxml/jackson/databind/JsonNode;)Ljava/lang/Object;", "serialize", "(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/JsonNode;", "signals.cloudbridge.v2.libs.databag.model.jar-java17"})
public class DataBagItem<T>
implements DataBagReader<T>,
DataBagWriter<T> {
    @NotNull
    private final KClass<T> klass;
    @NotNull
    private final String key;
    @NotNull
    private final List<String> alias;

    public DataBagItem(@NotNull KClass<T> klass, @NotNull String key, @NotNull List<String> alias) {
        Intrinsics.checkNotNullParameter(klass, (String)"klass");
        Intrinsics.checkNotNullParameter((Object)key, (String)"key");
        Intrinsics.checkNotNullParameter(alias, (String)"alias");
        this.klass = klass;
        this.key = key;
        this.alias = alias;
    }

    public /* synthetic */ DataBagItem(KClass kClass, String string, List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(kClass, string, list);
    }

    @Override
    @NotNull
    public String getKey() {
        return this.key;
    }

    @Override
    @NotNull
    public List<String> getAlias() {
        return this.alias;
    }

    @Override
    @NotNull
    public JsonNode serialize(@NotNull T value) {
        Intrinsics.checkNotNullParameter(value, (String)"value");
        JsonNode jsonNode = DataBagObjectMapper.Companion.mapper().valueToTree(value);
        Intrinsics.checkNotNullExpressionValue((Object)jsonNode, (String)"valueToTree(...)");
        return jsonNode;
    }

    @Override
    @NotNull
    public T deserialize(@NotNull JsonNode value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        Object object = DataBagObjectMapper.Companion.mapper().treeToValue((TreeNode)value, JvmClassMappingKt.getJavaClass(this.klass));
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"treeToValue(...)");
        return (T)object;
    }
}

