/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.jsoup.Connection$Response
 *  org.jsoup.Jsoup
 *  org.jsoup.nodes.Document
 *  org.jsoup.nodes.Element
 *  org.jsoup.select.Elements
 */
package com.facebook.business.cloudbridge.webdetect.pageloaders;

import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0014B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0000\u00a2\u0006\u0002\b\tJ\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000\u00a2\u0006\u0002\b\u000eJ\u001d\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0000\u00a2\u0006\u0002\b\u0013\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/webdetect/pageloaders/JsoupStaticPageLoader;", "", "()V", "elementsDataSearch", "", "elements", "Lorg/jsoup/select/Elements;", "pattern", "Lkotlin/text/Regex;", "elementsDataSearch$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17", "fetchPage", "Lcom/facebook/business/cloudbridge/webdetect/pageloaders/JsoupStaticPageLoader$PageInfo;", "url", "", "fetchPage$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17", "getElements", "doc", "Lorg/jsoup/nodes/Document;", "selector", "getElements$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17", "PageInfo", "signals.cloudbridge.v2.libs.cb-web-detect.jar-java17"})
@SourceDebugExtension(value={"SMAP\nJsoupStaticPageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsoupStaticPageLoader.kt\ncom/facebook/business/cloudbridge/webdetect/pageloaders/JsoupStaticPageLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,23:1\n1755#2,3:24\n*S KotlinDebug\n*F\n+ 1 JsoupStaticPageLoader.kt\ncom/facebook/business/cloudbridge/webdetect/pageloaders/JsoupStaticPageLoader\n*L\n21#1:24,3\n*E\n"})
public final class JsoupStaticPageLoader {
    @NotNull
    public final PageInfo fetchPage$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17(@NotNull String url) {
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Connection.Response response = Jsoup.connect((String)url).execute();
        Map map = response.headers();
        Intrinsics.checkNotNullExpressionValue((Object)map, (String)"headers(...)");
        Document document = response.parse();
        Intrinsics.checkNotNullExpressionValue((Object)document, (String)"parse(...)");
        return new PageInfo(map, document, url);
    }

    @NotNull
    public final Elements getElements$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17(@NotNull Document doc, @NotNull String selector) {
        Intrinsics.checkNotNullParameter((Object)doc, (String)"doc");
        Intrinsics.checkNotNullParameter((Object)selector, (String)"selector");
        Elements elements = doc.select(selector);
        Intrinsics.checkNotNullExpressionValue((Object)elements, (String)"select(...)");
        return elements;
    }

    public final boolean elementsDataSearch$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17(@NotNull Elements elements, @NotNull Regex pattern) {
        boolean bl;
        block3: {
            Intrinsics.checkNotNullParameter((Object)elements, (String)"elements");
            Intrinsics.checkNotNullParameter((Object)pattern, (String)"pattern");
            Iterable $this$any$iv = (Iterable)elements;
            boolean $i$f$any = false;
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                bl = false;
            } else {
                for (Object element$iv : $this$any$iv) {
                    Element el = (Element)element$iv;
                    boolean bl2 = false;
                    String string = el.data();
                    Intrinsics.checkNotNullExpressionValue((Object)string, (String)"data(...)");
                    if (!pattern.containsMatchIn((CharSequence)string)) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\bJ\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0004H\u00c6\u0003J3\u0010\u0012\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0004H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/webdetect/pageloaders/JsoupStaticPageLoader$PageInfo;", "", "headers", "", "", "doc", "Lorg/jsoup/nodes/Document;", "url", "(Ljava/util/Map;Lorg/jsoup/nodes/Document;Ljava/lang/String;)V", "getDoc", "()Lorg/jsoup/nodes/Document;", "getHeaders", "()Ljava/util/Map;", "getUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-web-detect.jar-java17"})
    public static final class PageInfo {
        @NotNull
        private final Map<String, String> headers;
        @NotNull
        private final Document doc;
        @NotNull
        private final String url;

        public PageInfo(@NotNull Map<String, String> headers, @NotNull Document doc, @NotNull String url) {
            Intrinsics.checkNotNullParameter(headers, (String)"headers");
            Intrinsics.checkNotNullParameter((Object)doc, (String)"doc");
            Intrinsics.checkNotNullParameter((Object)url, (String)"url");
            this.headers = headers;
            this.doc = doc;
            this.url = url;
        }

        @NotNull
        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        @NotNull
        public final Document getDoc() {
            return this.doc;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        @NotNull
        public final Map<String, String> component1() {
            return this.headers;
        }

        @NotNull
        public final Document component2() {
            return this.doc;
        }

        @NotNull
        public final String component3() {
            return this.url;
        }

        @NotNull
        public final PageInfo copy(@NotNull Map<String, String> headers, @NotNull Document doc, @NotNull String url) {
            Intrinsics.checkNotNullParameter(headers, (String)"headers");
            Intrinsics.checkNotNullParameter((Object)doc, (String)"doc");
            Intrinsics.checkNotNullParameter((Object)url, (String)"url");
            return new PageInfo(headers, doc, url);
        }

        public static /* synthetic */ PageInfo copy$default(PageInfo pageInfo2, Map map, Document document, String string, int n, Object object) {
            if ((n & 1) != 0) {
                map = pageInfo2.headers;
            }
            if ((n & 2) != 0) {
                document = pageInfo2.doc;
            }
            if ((n & 4) != 0) {
                string = pageInfo2.url;
            }
            return pageInfo2.copy(map, document, string);
        }

        @NotNull
        public String toString() {
            return "PageInfo(headers=" + this.headers + ", doc=" + this.doc + ", url=" + this.url + ")";
        }

        public int hashCode() {
            int result = ((Object)this.headers).hashCode();
            result = result * 31 + this.doc.hashCode();
            result = result * 31 + this.url.hashCode();
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageInfo)) {
                return false;
            }
            PageInfo pageInfo2 = (PageInfo)other;
            if (!Intrinsics.areEqual(this.headers, pageInfo2.headers)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.doc, (Object)pageInfo2.doc)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.url, (Object)pageInfo2.url);
        }
    }
}

