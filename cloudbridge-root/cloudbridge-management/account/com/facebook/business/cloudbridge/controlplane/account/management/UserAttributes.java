/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.JvmSuppressWildcards
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.management;

import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u001f\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006\u00a2\u0006\u0002\u0010\tJ\u001b\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006H\u00c6\u0003J%\u0010\r\u001a\u00020\u00002\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u0006\u0010\u0013\u001a\u00020\u0003J\t\u0010\u0014\u001a\u00020\u0007H\u00d6\u0001R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes;", "", "json", "Lio/vertx/core/json/JsonObject;", "(Lio/vertx/core/json/JsonObject;)V", "map", "", "", "", "(Ljava/util/Map;)V", "getMap", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toJson", "toString", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
@JvmSuppressWildcards
@SourceDebugExtension(value={"SMAP\nUserAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserAttributes.kt\ncom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,44:1\n216#2,2:45\n*S KotlinDebug\n*F\n+ 1 UserAttributes.kt\ncom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes\n*L\n33#1:45,2\n*E\n"})
public final class UserAttributes {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final Map<String, List<String>> map;

    public UserAttributes(@NotNull Map<String, List<String>> map) {
        Intrinsics.checkNotNullParameter(map, (String)"map");
        this.map = map;
    }

    @NotNull
    public final Map<String, List<String>> getMap() {
        return this.map;
    }

    public UserAttributes(@NotNull JsonObject json) {
        Intrinsics.checkNotNullParameter((Object)json, (String)"json");
        this(Companion.fetchMap(json));
    }

    @NotNull
    public final JsonObject toJson() {
        JsonObject parentJsonObject = new JsonObject();
        Map<String, List<String>> $this$forEach$iv = this.map;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<String, List<String>>> iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, List<String>> element$iv;
            Map.Entry<String, List<String>> entry = element$iv = iterator.next();
            boolean bl = false;
            String k = entry.getKey();
            List<String> v = entry.getValue();
            JsonArray jsonArray = new JsonArray();
            for (String value : v) {
                jsonArray.add((Object)value);
            }
            parentJsonObject.put(k, (Object)jsonArray);
        }
        return parentJsonObject;
    }

    @NotNull
    public final Map<String, List<String>> component1() {
        return this.map;
    }

    @NotNull
    public final UserAttributes copy(@NotNull Map<String, List<String>> map) {
        Intrinsics.checkNotNullParameter(map, (String)"map");
        return new UserAttributes(map);
    }

    public static /* synthetic */ UserAttributes copy$default(UserAttributes userAttributes, Map map, int n, Object object) {
        if ((n & 1) != 0) {
            map = userAttributes.map;
        }
        return userAttributes.copy(map);
    }

    @NotNull
    public String toString() {
        return "UserAttributes(map=" + this.map + ")";
    }

    public int hashCode() {
        return ((Object)this.map).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAttributes)) {
            return false;
        }
        UserAttributes userAttributes = (UserAttributes)other;
        return Intrinsics.areEqual(this.map, userAttributes.map);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/management/UserAttributes$Companion;", "", "()V", "fetchMap", "", "", "", "json", "Lio/vertx/core/json/JsonObject;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Map<String, List<String>> fetchMap(@NotNull JsonObject json) {
            Intrinsics.checkNotNullParameter((Object)json, (String)"json");
            Map map = new LinkedHashMap();
            Set keys = json.fieldNames();
            for (String key : keys) {
                JsonArray jsonArray = json.getJsonArray(key);
                List list = new ArrayList();
                int n = jsonArray.size();
                for (int i = 0; i < n; ++i) {
                    String string = jsonArray.getString(i);
                    Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getString(...)");
                    list.add(string);
                }
                Intrinsics.checkNotNull((Object)key);
                map.put(key, list);
            }
            return map;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

