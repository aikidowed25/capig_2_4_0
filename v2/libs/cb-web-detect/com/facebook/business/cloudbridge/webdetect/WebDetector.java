/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.RegexOption
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.jsoup.HttpStatusException
 *  org.jsoup.Jsoup
 *  org.jsoup.nodes.Document
 *  org.jsoup.nodes.Element
 *  org.jsoup.select.Elements
 */
package com.facebook.business.cloudbridge.webdetect;

import com.facebook.business.cloudbridge.webdetect.WebDetector;
import com.facebook.business.cloudbridge.webdetect.pageloaders.JsoupStaticPageLoader;
import java.net.URI;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jsoup.HttpStatusException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u001c\u0010\u000f\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0012J\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0016J\u001c\u0010\u0018\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0012J\u000e\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0012R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/webdetect/WebDetector;", "", "()V", "staticLoader", "Lcom/facebook/business/cloudbridge/webdetect/pageloaders/JsoupStaticPageLoader;", "getStaticLoader", "()Lcom/facebook/business/cloudbridge/webdetect/pageloaders/JsoupStaticPageLoader;", "detectCMS", "Lcom/facebook/business/cloudbridge/webdetect/WebDetector$Companion$CMSPlatform;", "pageInfo", "Lcom/facebook/business/cloudbridge/webdetect/pageloaders/JsoupStaticPageLoader$PageInfo;", "detectGTM", "", "document", "Lorg/jsoup/nodes/Document;", "detectGTMIDs", "detectedIDs", "", "", "jsContent", "detectInstalledPixel", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "detectPartnerAgent", "detectPixelIdsAndCheckFbevents", "wpDeepPingTest", "Companion", "signals.cloudbridge.v2.libs.cb-web-detect.jar-java17"})
@SourceDebugExtension(value={"SMAP\nWebDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebDetector.kt\ncom/facebook/business/cloudbridge/webdetect/WebDetector\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,117:1\n188#2,3:118\n1755#3,3:121\n1317#4,2:124\n1317#4,2:126\n1317#4,2:128\n*S KotlinDebug\n*F\n+ 1 WebDetector.kt\ncom/facebook/business/cloudbridge/webdetect/WebDetector\n*L\n61#1:118,3\n68#1:121,3\n110#1:124,2\n111#1:126,2\n112#1:128,2\n*E\n"})
public final class WebDetector {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final JsoupStaticPageLoader staticLoader = new JsoupStaticPageLoader();
    @NotNull
    private static final Regex pixelScriptRegex = new Regex("fbq\\s*\\(\\s*['\"]init['\"]", RegexOption.IGNORE_CASE);
    @NotNull
    private static final String shopifyUniqueHeader = "x-shopid";

    @NotNull
    public final JsoupStaticPageLoader getStaticLoader() {
        return this.staticLoader;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object detectInstalledPixel(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof detectInstalledPixel.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ WebDetector this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.detectInstalledPixel(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super JsoupStaticPageLoader.PageInfo>, Object>(this, (String)url, null){
                    int label;
                    final /* synthetic */ WebDetector this$0;
                    final /* synthetic */ String $url;
                    {
                        this.this$0 = $receiver;
                        this.$url = $url;
                        super(2, $completion);
                    }

                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                return this.this$0.getStaticLoader().fetchPage$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17(this.$url);
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super JsoupStaticPageLoader.PageInfo> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (WebDetector)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                pageInfo = (JsoupStaticPageLoader.PageInfo)v0;
                scripts = this.staticLoader.getElements$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17(pageInfo.getDoc(), "script");
                return Boxing.boxBoolean((boolean)this.staticLoader.elementsDataSearch$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17(scripts, WebDetector.pixelScriptRegex));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object detectPartnerAgent(@NotNull String var1_1, @NotNull Continuation<? super Companion.CMSPlatform> $completion) {
        if (!($completion instanceof detectPartnerAgent.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ WebDetector this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.detectPartnerAgent(null, (Continuation<? super Companion.CMSPlatform>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super JsoupStaticPageLoader.PageInfo>, Object>(this, (String)url, null){
                    int label;
                    final /* synthetic */ WebDetector this$0;
                    final /* synthetic */ String $url;
                    {
                        this.this$0 = $receiver;
                        this.$url = $url;
                        super(2, $completion);
                    }

                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                return this.this$0.getStaticLoader().fetchPage$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17(this.$url);
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super JsoupStaticPageLoader.PageInfo> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (WebDetector)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((result = this.detectCMS(pageInfo = (JsoupStaticPageLoader.PageInfo)v0)) != Companion.CMSPlatform.UNDEFINED) {
                    return result;
                }
                if (this.detectGTM(pageInfo.getDoc())) {
                    return Companion.CMSPlatform.gtm;
                }
                return result;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final Companion.CMSPlatform detectCMS(@NotNull JsoupStaticPageLoader.PageInfo pageInfo2) {
        boolean bl;
        Elements metaGenerator;
        boolean bl2;
        block10: {
            Intrinsics.checkNotNullParameter((Object)pageInfo2, (String)"pageInfo");
            Map<String, String> $this$any$iv = pageInfo2.getHeaders();
            boolean $i$f$any = false;
            if ($this$any$iv.isEmpty()) {
                bl2 = false;
            } else {
                Iterator<Map.Entry<String, String>> iterator = $this$any$iv.entrySet().iterator();
                while (iterator.hasNext()) {
                    Map.Entry<String, String> element$iv;
                    Map.Entry<String, String> it = element$iv = iterator.next();
                    boolean bl3 = false;
                    if (!Intrinsics.areEqual((Object)it.getKey(), (Object)shopifyUniqueHeader)) continue;
                    bl2 = true;
                    break block10;
                }
                bl2 = false;
            }
        }
        if (bl2) {
            return Companion.CMSPlatform.shopify;
        }
        Elements elements = metaGenerator = pageInfo2.getDoc().select("meta[name=generator]");
        if (elements != null) {
            boolean bl4;
            block11: {
                Iterable $this$any$iv = (Iterable)elements;
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl4 = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        Element it = (Element)element$iv;
                        boolean bl5 = false;
                        String string = it.attr("content");
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"attr(...)");
                        if (!StringsKt.contains((CharSequence)string, (CharSequence)"WordPress", (boolean)true)) continue;
                        bl4 = true;
                        break block11;
                    }
                    bl4 = false;
                }
            }
            bl = bl4;
        } else {
            bl = false;
        }
        if (bl) {
            return Companion.CMSPlatform.wordpress;
        }
        return Companion.CMSPlatform.UNDEFINED;
    }

    public final boolean wpDeepPingTest(@NotNull String url) {
        Object object;
        Object $this$wpDeepPingTest_u24lambda_u242;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Object object2 = this;
        try {
            $this$wpDeepPingTest_u24lambda_u242 = object2;
            boolean bl = false;
            Jsoup.connect((String)("https://" + new URI(url).getHost() + "/wp-admin")).followRedirects(true).execute();
            $this$wpDeepPingTest_u24lambda_u242 = Result.constructor-impl((Object)true);
        }
        catch (Throwable bl) {
            $this$wpDeepPingTest_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$wpDeepPingTest_u24lambda_u242;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable error = throwable;
            boolean bl = false;
            HttpStatusException httpStatusException = error instanceof HttpStatusException ? (HttpStatusException)error : null;
            object = httpStatusException != null ? httpStatusException.getStatusCode() == 403 : false;
        }
        return (Boolean)object;
    }

    public final boolean detectGTMIDs(@NotNull Set<String> detectedIDs, @NotNull String jsContent) {
        Intrinsics.checkNotNullParameter(detectedIDs, (String)"detectedIDs");
        Intrinsics.checkNotNullParameter((Object)jsContent, (String)"jsContent");
        if (StringsKt.contains$default((CharSequence)jsContent, (CharSequence)"googletagmanager.com", (boolean)false, (int)2, null)) {
            Regex regex = new Regex("GTM-[A-Z0-9]{7,}");
            Sequence matches = Regex.findAll$default((Regex)regex, (CharSequence)jsContent, (int)0, (int)2, null);
            CollectionsKt.addAll((Collection)detectedIDs, (Sequence)SequencesKt.map((Sequence)matches, (Function1)detectGTMIDs.1.INSTANCE));
            return true;
        }
        return false;
    }

    public final boolean detectGTM(@NotNull Document document) {
        Intrinsics.checkNotNullParameter((Object)document, (String)"document");
        String htmlString = document.html();
        Intrinsics.checkNotNull((Object)htmlString);
        return StringsKt.contains$default((CharSequence)htmlString, (CharSequence)"googletagmanager.com", (boolean)false, (int)2, null);
    }

    public final boolean detectPixelIdsAndCheckFbevents(@NotNull Set<String> detectedIDs, @NotNull String jsContent) {
        MatchResult it;
        Intrinsics.checkNotNullParameter(detectedIDs, (String)"detectedIDs");
        Intrinsics.checkNotNullParameter((Object)jsContent, (String)"jsContent");
        Regex fbqInitRegex = new Regex("fbq\\s*\\(\\s*['\"]init['\"]\\s*,\\s*['\"](\\d+)['\"]");
        Regex fbeventsIdRegex = new Regex("fbevents\\.js\\?id=(\\d+)", RegexOption.IGNORE_CASE);
        Regex trImgRegex = new Regex("/tr\\?id=(\\d+)");
        Sequence $this$forEach$iv = Regex.findAll$default((Regex)fbqInitRegex, (CharSequence)jsContent, (int)0, (int)2, null);
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            it = (MatchResult)element$iv;
            boolean bl = false;
            detectedIDs.add((String)it.getGroupValues().get(1));
        }
        $this$forEach$iv = Regex.findAll$default((Regex)fbeventsIdRegex, (CharSequence)jsContent, (int)0, (int)2, null);
        $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            it = (MatchResult)element$iv;
            boolean bl = false;
            detectedIDs.add((String)it.getGroupValues().get(1));
        }
        $this$forEach$iv = Regex.findAll$default((Regex)trImgRegex, (CharSequence)jsContent, (int)0, (int)2, null);
        $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            it = (MatchResult)element$iv;
            boolean bl = false;
            detectedIDs.add((String)it.getGroupValues().get(1));
        }
        return !detectedIDs.isEmpty() || StringsKt.contains((CharSequence)jsContent, (CharSequence)"fbevents.js", (boolean)true);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/webdetect/WebDetector$Companion;", "", "()V", "pixelScriptRegex", "Lkotlin/text/Regex;", "getPixelScriptRegex", "()Lkotlin/text/Regex;", "shopifyUniqueHeader", "", "getShopifyUniqueHeader", "()Ljava/lang/String;", "CMSPlatform", "signals.cloudbridge.v2.libs.cb-web-detect.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Regex getPixelScriptRegex() {
            return pixelScriptRegex;
        }

        @NotNull
        public final String getShopifyUniqueHeader() {
            return shopifyUniqueHeader;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/webdetect/WebDetector$Companion$CMSPlatform;", "", "description", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "shopify", "wordpress", "gtm", "UNDEFINED", "signals.cloudbridge.v2.libs.cb-web-detect.jar-java17"})
        public static final class CMSPlatform
        extends Enum<CMSPlatform> {
            @NotNull
            private final String description;
            public static final /* enum */ CMSPlatform shopify = new CMSPlatform("Shopify e-commerce platform");
            public static final /* enum */ CMSPlatform wordpress = new CMSPlatform("Wordpress content management");
            public static final /* enum */ CMSPlatform gtm = new CMSPlatform("Google tag manager");
            public static final /* enum */ CMSPlatform UNDEFINED = new CMSPlatform("Platform not identified");
            private static final /* synthetic */ CMSPlatform[] $VALUES;
            private static final /* synthetic */ EnumEntries $ENTRIES;

            private CMSPlatform(String description) {
                this.description = description;
            }

            @NotNull
            public final String getDescription() {
                return this.description;
            }

            public static CMSPlatform[] values() {
                return (CMSPlatform[])$VALUES.clone();
            }

            public static CMSPlatform valueOf(String value) {
                return Enum.valueOf(CMSPlatform.class, value);
            }

            @NotNull
            public static EnumEntries<CMSPlatform> getEntries() {
                return $ENTRIES;
            }

            static {
                $VALUES = cMSPlatformArray = new CMSPlatform[]{CMSPlatform.shopify, CMSPlatform.wordpress, CMSPlatform.gtm, CMSPlatform.UNDEFINED};
                $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
            }
        }
    }
}

