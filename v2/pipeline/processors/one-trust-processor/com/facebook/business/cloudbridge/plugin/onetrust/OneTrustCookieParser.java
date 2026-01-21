/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.handler.codec.http.QueryStringDecoder
 *  kotlin.Metadata
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.plugin.onetrust;

import io.netty.handler.codec.http.QueryStringDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0005H\u0002\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustCookieParser;", "", "()V", "parseGroupsCookie", "", "", "", "cookie", "toBoolean", "kv", "Companion", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nOneTrustCookieParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OneTrustCookieParser.kt\ncom/facebook/business/cloudbridge/plugin/onetrust/OneTrustCookieParser\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1557#2:43\n1628#2,3:44\n774#2:47\n865#2,2:48\n1187#2,2:50\n1261#2,4:52\n*S KotlinDebug\n*F\n+ 1 OneTrustCookieParser.kt\ncom/facebook/business/cloudbridge/plugin/onetrust/OneTrustCookieParser\n*L\n30#1:43\n30#1:44,3\n31#1:47\n31#1:48,2\n32#1:50,2\n32#1:52,4\n*E\n"})
public final class OneTrustCookieParser {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String GROUPS_NAME = "groups";
    @NotNull
    public static final String GROUPS_SEPARATOR = ",";
    @NotNull
    public static final String VALUE_SEPARATOR = ":";
    @NotNull
    public static final String TRUE_VALUE = "1";

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Boolean> parseGroupsCookie(@Nullable String cookie) {
        Object object = cookie;
        if (object == null || object.length() == 0) {
            return MapsKt.emptyMap();
        }
        try {
            void $this$associateTo$iv$iv;
            void $this$associate$iv;
            void $this$filterTo$iv$iv;
            Iterable $this$filter$iv;
            List it;
            String[] stringArray;
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv;
            String[] stringArray2;
            QueryStringDecoder decoder = new QueryStringDecoder(cookie, false);
            List list = (List)decoder.parameters().get(GROUPS_NAME);
            String groupsString = list != null ? (String)CollectionsKt.firstOrNull((List)list) : null;
            Object object2 = groupsString;
            if (object2 == null || (object2 = StringsKt.split$default((CharSequence)((CharSequence)object2), (String[])(stringArray2 = new String[]{GROUPS_SEPARATOR}), (boolean)false, (int)0, (int)6, null)) == null) {
                object2 = CollectionsKt.emptyList();
            }
            Object groupList = object2;
            Iterable iterable = (Iterable)groupList;
            boolean $i$f$map = false;
            void var7_9 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                String string = (String)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                stringArray = new String[]{VALUE_SEPARATOR};
                collection.add(StringsKt.split$default((CharSequence)((CharSequence)((Object)it)), (String[])stringArray, (boolean)false, (int)0, (int)6, null));
            }
            $this$map$iv = (List)destination$iv$iv;
            boolean $i$f$filter = false;
            $this$mapTo$iv$iv = $this$filter$iv;
            destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                it = (List)element$iv$iv;
                boolean bl = false;
                if (!(it.size() == 2)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            $this$filter$iv = (List)destination$iv$iv;
            boolean $i$f$associate = false;
            int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
            destination$iv$iv = $this$associate$iv;
            Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
            boolean $i$f$associateTo = false;
            for (Object element$iv$iv : $this$associateTo$iv$iv) {
                Map map = destination$iv$iv2;
                List it2 = (List)element$iv$iv;
                boolean bl = false;
                stringArray = TuplesKt.to(it2.get(0), (Object)this.toBoolean((String)it2.get(1)));
                map.put(stringArray.getFirst(), stringArray.getSecond());
            }
            object = destination$iv$iv2;
        }
        catch (Exception exception) {
            object = MapsKt.emptyMap();
        }
        return object;
    }

    private final boolean toBoolean(String kv) {
        return Intrinsics.areEqual((Object)kv, (Object)TRUE_VALUE);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/plugin/onetrust/OneTrustCookieParser$Companion;", "", "()V", "GROUPS_NAME", "", "GROUPS_SEPARATOR", "TRUE_VALUE", "VALUE_SEPARATOR", "signals.cloudbridge.v2.pipeline.processors.one-trust-processor.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

