/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Regex
 *  org.htmlunit.BrowserVersion
 *  org.htmlunit.WebClient
 *  org.htmlunit.html.HtmlPage
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.webdetect.pageloaders;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.htmlunit.BrowserVersion;
import org.htmlunit.WebClient;
import org.htmlunit.html.HtmlPage;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0080\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/webdetect/pageloaders/HTMLUnitDynamicPageLoader;", "", "()V", "GTM", "Lkotlin/text/Regex;", "webClient", "Lorg/htmlunit/WebClient;", "getWebClient$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17", "()Lorg/htmlunit/WebClient;", "setWebClient$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17", "(Lorg/htmlunit/WebClient;)V", "fetchPage", "Lorg/htmlunit/html/HtmlPage;", "url", "", "signals.cloudbridge.v2.libs.cb-web-detect.jar-java17"})
public final class HTMLUnitDynamicPageLoader {
    @NotNull
    private final Regex GTM = new Regex("GTM-[A-Z0-9]{5,}");
    @NotNull
    private WebClient webClient;

    /*
     * WARNING - void declaration
     */
    public HTMLUnitDynamicPageLoader() {
        void $this$webClient_u24lambda_u240;
        WebClient webClient;
        WebClient webClient2 = webClient = new WebClient(BrowserVersion.FIREFOX);
        HTMLUnitDynamicPageLoader hTMLUnitDynamicPageLoader = this;
        boolean bl = false;
        $this$webClient_u24lambda_u240.getOptions().setTimeout(40000);
        $this$webClient_u24lambda_u240.getOptions().setJavaScriptEnabled(true);
        $this$webClient_u24lambda_u240.getOptions().setCssEnabled(false);
        $this$webClient_u24lambda_u240.getOptions().setThrowExceptionOnScriptError(false);
        $this$webClient_u24lambda_u240.getOptions().setThrowExceptionOnFailingStatusCode(false);
        $this$webClient_u24lambda_u240.getOptions().setDownloadImages(false);
        $this$webClient_u24lambda_u240.waitForBackgroundJavaScript(20000L);
        $this$webClient_u24lambda_u240.waitForBackgroundJavaScriptStartingBefore(20000L);
        hTMLUnitDynamicPageLoader.webClient = webClient;
    }

    @NotNull
    public final WebClient getWebClient$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17() {
        return this.webClient;
    }

    public final void setWebClient$signals_cloudbridge_v2_libs_cb_web_detect_jar_java17(@NotNull WebClient webClient) {
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"<set-?>");
        this.webClient = webClient;
    }

    @NotNull
    public final HtmlPage fetchPage(@NotNull String url) {
        HtmlPage page;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        HtmlPage htmlPage = page = (HtmlPage)this.webClient.getPage(url);
        Intrinsics.checkNotNull((Object)htmlPage);
        return htmlPage;
    }
}

