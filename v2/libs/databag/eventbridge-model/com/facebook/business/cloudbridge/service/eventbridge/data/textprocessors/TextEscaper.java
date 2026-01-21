/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors;

import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextEscaper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004J \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0004J \u0010\u0012\u001a\u00020\u00042\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextEscaper;", "", "()V", "COLON", "", "COMMA", "ESCAPED_COLON", "ESCAPED_COMMA", "escapeMap", "", "unescapeMap", "containsEscapedEntry", "", "value", "escapeField", "splitOrEmptyList", "", "separator", "transformToString", "unescapeField", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTextEscaper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextEscaper.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextEscaper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,77:1\n1797#2,3:78\n1755#2,3:81\n1557#2:86\n1628#2,3:87\n1187#2,2:90\n1261#2,4:92\n216#3,2:84\n*S KotlinDebug\n*F\n+ 1 TextEscaper.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextEscaper\n*L\n20#1:78,3\n25#1:81,3\n74#1:86\n74#1:87,3\n13#1:90,2\n13#1:92,4\n37#1:84,2\n*E\n"})
public final class TextEscaper {
    @NotNull
    public static final TextEscaper INSTANCE;
    @NotNull
    private static final String COMMA = ",";
    @NotNull
    private static final String COLON = ":";
    @NotNull
    private static final String ESCAPED_COMMA = "%2C";
    @NotNull
    private static final String ESCAPED_COLON = "%3A";
    @NotNull
    private static final Map<String, String> escapeMap;
    @NotNull
    private static final Map<String, String> unescapeMap;

    private TextEscaper() {
    }

    @NotNull
    public final String escapeField(@NotNull String value) {
        String string;
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        if (this.containsEscapedEntry(value)) {
            string = value;
        } else {
            Iterable $this$fold$iv = escapeMap.entrySet();
            boolean $i$f$fold = false;
            String accumulator$iv = value;
            for (Object element$iv : $this$fold$iv) {
                Map.Entry entry = (Map.Entry)element$iv;
                String acc = accumulator$iv;
                boolean bl = false;
                String original = (String)entry.getKey();
                String escaped = (String)entry.getValue();
                accumulator$iv = StringsKt.replace$default((String)acc, (String)original, (String)escaped, (boolean)false, (int)4, null);
            }
            string = accumulator$iv;
        }
        return string;
    }

    private final boolean containsEscapedEntry(String value) {
        boolean bl;
        block3: {
            Iterable $this$any$iv = escapeMap.values();
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    String it = (String)element$iv;
                    boolean bl2 = false;
                    if (!StringsKt.contains$default((CharSequence)value, (CharSequence)it, (boolean)false, (int)2, null)) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    @NotNull
    public final String unescapeField(@NotNull String value) {
        Intrinsics.checkNotNullParameter((Object)value, (String)"value");
        String unescapedValue = null;
        unescapedValue = value;
        Map<String, String> $this$forEach$iv = unescapeMap;
        boolean $i$f$forEach = false;
        Iterator<Map.Entry<String, String>> iterator = $this$forEach$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, String> element$iv;
            Map.Entry<String, String> entry = element$iv = iterator.next();
            boolean bl = false;
            String escaped = entry.getKey();
            String original = entry.getValue();
            unescapedValue = StringsKt.replace$default((String)unescapedValue, (String)escaped, (String)original, (boolean)false, (int)4, null);
        }
        return unescapedValue;
    }

    @NotNull
    public final String transformToString(@NotNull List<String> value, @NotNull String separator) {
        Intrinsics.checkNotNullParameter(value, (String)"value");
        Intrinsics.checkNotNullParameter((Object)separator, (String)"separator");
        return CollectionsKt.joinToString$default((Iterable)CollectionsKt.filterNotNull((Iterable)value), (CharSequence)separator, null, null, (int)0, null, (Function1)transformToString.1.INSTANCE, (int)30, null);
    }

    public static /* synthetic */ String transformToString$default(TextEscaper textEscaper, List list, String string, int n, Object object) {
        if ((n & 2) != 0) {
            string = COMMA;
        }
        return textEscaper.transformToString(list, string);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final List<String> splitOrEmptyList(@Nullable String value, @NotNull String separator) {
        List list;
        String[] stringArray;
        Intrinsics.checkNotNullParameter((Object)separator, (String)"separator");
        Object object = value;
        if (object != null && (object = StringsKt.split$default((CharSequence)((CharSequence)object), (String[])(stringArray = new String[]{separator}), (boolean)false, (int)0, (int)6, null)) != null) {
            void $this$mapTo$iv$iv;
            Iterable $this$map$iv = (Iterable)object;
            boolean $i$f$map = false;
            Iterable iterable = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it;
                String string = (String)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(INSTANCE.unescapeField((String)it));
            }
            list = (List)destination$iv$iv;
        } else {
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    public static /* synthetic */ List splitOrEmptyList$default(TextEscaper textEscaper, String string, String string2, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = COMMA;
        }
        return textEscaper.splitOrEmptyList(string, string2);
    }

    /*
     * WARNING - void declaration
     */
    static {
        void $this$associateTo$iv$iv;
        INSTANCE = new TextEscaper();
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)COMMA, (Object)ESCAPED_COMMA), TuplesKt.to((Object)COLON, (Object)ESCAPED_COLON)};
        escapeMap = MapsKt.mapOf((Pair[])pairArray);
        Iterable $this$associate$iv = escapeMap.entrySet();
        boolean $i$f$associate = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
        Iterable iterable = $this$associate$iv;
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateTo = false;
        for (Object element$iv$iv : $this$associateTo$iv$iv) {
            Map map = destination$iv$iv;
            Map.Entry entry = (Map.Entry)element$iv$iv;
            boolean bl = false;
            String k = (String)entry.getKey();
            String v = (String)entry.getValue();
            entry = TuplesKt.to((Object)v, (Object)k);
            map.put(entry.getFirst(), entry.getSecond());
        }
        unescapeMap = destination$iv$iv;
    }
}

