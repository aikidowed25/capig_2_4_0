/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.owasp.encoder.Encode
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.InputSanitizer;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.owasp.encoder.Encode;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J;\u0010\u0007\u001a\u00020\b*\u00020\b2*\u0010\t\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000b0\n\"\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u000b\u00a2\u0006\u0002\u0010\fJ\n\u0010\r\u001a\u00020\u000e*\u00020\bJ\n\u0010\u000f\u001a\u00020\b*\u00020\bJ\n\u0010\u0010\u001a\u00020\b*\u00020\bJ\n\u0010\u0011\u001a\u00020\b*\u00020\bJ\n\u0010\u0012\u001a\u00020\b*\u00020\bJ\n\u0010\u0013\u001a\u00020\b*\u00020\bJ\"\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0015*\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0015J\n\u0010\u0016\u001a\u00020\b*\u00020\bJ\n\u0010\u0017\u001a\u00020\b*\u00020\bR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/InputSanitizer;", "", "()V", "DANGEROUS_PATH_CHARS_PATTERN", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "SAFE_PATH_SEGMENT_PATTERN", "applySanitizers", "", "sanitizers", "", "Lkotlin/Function1;", "(Ljava/lang/String;[Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "isValidPathSegment", "", "normalizeUnicode", "sanitize", "sanitizeForFilePath", "sanitizeForHtmlContent", "sanitizeForPlainText", "sanitizeMap", "", "stripControlCharacters", "stripNullBytes", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
@SourceDebugExtension(value={"SMAP\nInputSanitizer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputSanitizer.kt\ncom/facebook/business/cloudbridge/commons/web/InputSanitizer\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n434#2:149\n507#2,5:150\n434#2:155\n507#2,5:156\n434#2:161\n507#2,5:162\n462#3:167\n412#3:168\n1246#4,2:169\n1249#4:185\n136#5,9:171\n216#5:180\n217#5:183\n145#5:184\n1#6:181\n1#6:182\n*S KotlinDebug\n*F\n+ 1 InputSanitizer.kt\ncom/facebook/business/cloudbridge/commons/web/InputSanitizer\n*L\n28#1:149\n28#1:150,5\n36#1:155\n36#1:156,5\n70#1:161\n70#1:162,5\n135#1:167\n135#1:168\n135#1:169,2\n135#1:185\n140#1:171,9\n140#1:180\n140#1:183\n140#1:184\n140#1:182\n*E\n"})
public final class InputSanitizer {
    @NotNull
    public static final InputSanitizer INSTANCE = new InputSanitizer();
    private static final Pattern DANGEROUS_PATH_CHARS_PATTERN = Pattern.compile("[:*?\"<>|]|\\.\\.|//|\\\\");
    private static final Pattern SAFE_PATH_SEGMENT_PATTERN = Pattern.compile("^[a-zA-Z0-9_.-]+$");

    private InputSanitizer() {
    }

    @NotNull
    public final String sanitizeForHtmlContent(@NotNull String $this$sanitizeForHtmlContent) {
        Intrinsics.checkNotNullParameter((Object)$this$sanitizeForHtmlContent, (String)"<this>");
        String string = Encode.forHtml((String)$this$sanitizeForHtmlContent);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"forHtml(...)");
        return string;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String stripNullBytes(@NotNull String $this$stripNullBytes) {
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)$this$stripNullBytes, (String)"<this>");
        String $this$filter$iv = $this$stripNullBytes;
        boolean $i$f$filter = false;
        CharSequence charSequence = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        boolean $i$f$filterTo = false;
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char it = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            boolean bl = false;
            if (!(it != '\u0000')) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String string = ((StringBuilder)destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String stripControlCharacters(@NotNull String $this$stripControlCharacters) {
        void $this$filterTo$iv$iv;
        Intrinsics.checkNotNullParameter((Object)$this$stripControlCharacters, (String)"<this>");
        String $this$filter$iv = $this$stripControlCharacters;
        boolean $i$f$filter = false;
        CharSequence charSequence = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        boolean $i$f$filterTo = false;
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char c = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            boolean bl = false;
            if (!(!Character.isISOControl(c) || c == '\t' || c == '\n' || c == '\r')) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String string = ((StringBuilder)destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
        return string;
    }

    @NotNull
    public final String normalizeUnicode(@NotNull String $this$normalizeUnicode) {
        Intrinsics.checkNotNullParameter((Object)$this$normalizeUnicode, (String)"<this>");
        String string = Normalizer.normalize($this$normalizeUnicode, Normalizer.Form.NFKC);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"normalize(...)");
        return string;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final String sanitizeForFilePath(@NotNull String $this$sanitizeForFilePath) {
        void $this$filterTo$iv$iv;
        String sanitized;
        Intrinsics.checkNotNullParameter((Object)$this$sanitizeForFilePath, (String)"<this>");
        String normalized = this.normalizeUnicode($this$sanitizeForFilePath);
        String string = sanitized = DANGEROUS_PATH_CHARS_PATTERN.matcher(normalized).replaceAll("");
        Intrinsics.checkNotNull((Object)string);
        String $this$filter$iv = string;
        boolean $i$f$filter = false;
        CharSequence charSequence = $this$filter$iv;
        Appendable destination$iv$iv = new StringBuilder();
        boolean $i$f$filterTo = false;
        int n = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < n; ++index$iv$iv) {
            char element$iv$iv;
            char c = element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            boolean bl = false;
            if (!(Character.isLetterOrDigit(c) || c == '.' || c == '_' || c == '-' || c == '/' || c == '\\')) continue;
            destination$iv$iv.append(element$iv$iv);
        }
        String string2 = ((StringBuilder)destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
        string = sanitized = string2;
        Intrinsics.checkNotNull((Object)string);
        return this.stripControlCharacters(this.stripNullBytes(string));
    }

    public final boolean isValidPathSegment(@NotNull String $this$isValidPathSegment) {
        Intrinsics.checkNotNullParameter((Object)$this$isValidPathSegment, (String)"<this>");
        if (StringsKt.isBlank((CharSequence)$this$isValidPathSegment) || Intrinsics.areEqual((Object)$this$isValidPathSegment, (Object)".") || Intrinsics.areEqual((Object)$this$isValidPathSegment, (Object)"..")) {
            return false;
        }
        return SAFE_PATH_SEGMENT_PATTERN.matcher(this.normalizeUnicode($this$isValidPathSegment)).matches();
    }

    @NotNull
    public final String sanitizeForPlainText(@NotNull String $this$sanitizeForPlainText) {
        Intrinsics.checkNotNullParameter((Object)$this$sanitizeForPlainText, (String)"<this>");
        return this.stripControlCharacters(this.stripNullBytes(this.normalizeUnicode($this$sanitizeForPlainText)));
    }

    @NotNull
    public final String applySanitizers(@NotNull String $this$applySanitizers, Function1<? super String, String> ... sanitizers) {
        Intrinsics.checkNotNullParameter((Object)$this$applySanitizers, (String)"<this>");
        Intrinsics.checkNotNullParameter(sanitizers, (String)"sanitizers");
        String result = $this$applySanitizers;
        for (Function1<? super String, String> sanitizer : sanitizers) {
            result = (String)sanitizer.invoke((Object)result);
        }
        return result;
    }

    @NotNull
    public final String sanitize(@NotNull String $this$sanitize) {
        Intrinsics.checkNotNullParameter((Object)$this$sanitize, (String)"<this>");
        Function1[] function1Array = new Function1[]{sanitize.1.INSTANCE, sanitize.2.INSTANCE};
        return this.applySanitizers($this$sanitize, function1Array);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public final Map<String, Object> sanitizeMap(@NotNull Map<String, ? extends Object> $this$sanitizeMap) {
        void $this$mapValuesTo$iv$iv;
        Intrinsics.checkNotNullParameter($this$sanitizeMap, (String)"<this>");
        Map<String, ? extends Object> $this$mapValues$iv = $this$sanitizeMap;
        boolean $i$f$mapValues = false;
        Map<String, ? extends Object> map2 = $this$mapValues$iv;
        Map destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity((int)$this$mapValues$iv.size()));
        boolean $i$f$mapValuesTo = false;
        Iterable $this$associateByTo$iv$iv$iv = $this$mapValuesTo$iv$iv.entrySet();
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
            Object object;
            void it$iv$iv;
            Map.Entry entry = (Map.Entry)element$iv$iv$iv;
            Map map3 = destination$iv$iv;
            boolean bl = false;
            Map.Entry entry2 = (Map.Entry)element$iv$iv$iv;
            Object k = it$iv$iv.getKey();
            Map map4 = map3;
            boolean bl2 = false;
            Object value = entry2.getValue();
            Object v = value;
            if (v instanceof String) {
                object = INSTANCE.sanitize((String)value);
            } else if (v instanceof Map) {
                void $this$mapNotNullTo$iv$iv;
                void $this$mapNotNull$iv;
                Map map5 = (Map)value;
                InputSanitizer inputSanitizer = INSTANCE;
                boolean $i$f$mapNotNull = false;
                void var21_21 = $this$mapNotNull$iv;
                Collection destination$iv$iv2 = new ArrayList();
                boolean $i$f$mapNotNullTo = false;
                void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
                boolean $i$f$forEach = false;
                Iterator iterator = $this$forEach$iv$iv$iv.entrySet().iterator();
                while (iterator.hasNext()) {
                    Pair pair;
                    Map.Entry element$iv$iv$iv2;
                    Map.Entry element$iv$iv = element$iv$iv$iv2 = iterator.next();
                    boolean bl3 = false;
                    Map.Entry entry3 = element$iv$iv;
                    boolean bl4 = false;
                    Object key = entry3.getKey();
                    Object value2 = entry3.getValue();
                    if (value2 != null) {
                        Object it;
                        boolean bl5 = false;
                        pair = TuplesKt.to((Object)String.valueOf(key), it);
                    } else {
                        pair = null;
                    }
                    if (pair == null) continue;
                    Pair it$iv$iv2 = pair;
                    boolean bl6 = false;
                    destination$iv$iv2.add(it$iv$iv2);
                }
                object = inputSanitizer.sanitizeMap(MapsKt.toMap((Iterable)((List)destination$iv$iv2)));
            } else {
                object = value;
            }
            String string = object;
            map4.put(k, string);
        }
        return destination$iv$iv;
    }
}

