/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  okhttp3.OkHttpClient
 *  okhttp3.Request
 *  okhttp3.Request$Builder
 *  okhttp3.Response
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.ContentSecurityPolicy;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.ContentSecurityPolicyCheckResult;
import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.ContentSecurityPolicyCheckType;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ContentSecurityPolicyQuery;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CompletionStage;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\"\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bJ\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0000\u00a2\u0006\u0002\b\u0012J\u001d\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0000\u00a2\u0006\u0002\b\u0016J\u001d\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0000\u00a2\u0006\u0002\b\u0019R\u000e\u0010\u0007\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ContentSecurityPolicyQuery;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "httpClient", "Lokhttp3/OkHttpClient;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lokhttp3/OkHttpClient;)V", "CONNECT_SRC_TOKEN", "", "CSP_HEADER_KEY", "DEFAULT_SRC_TOKEN", "checkContentSecurityPolicy", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/domainmanage/ContentSecurityPolicyCheckResult;", "sourceDomain", "targetDomain", "checkContentSecurityPolicyInternal", "checkContentSecurityPolicyInternal$signals_cloudbridge_cloudbridge_root_cloudbridge_hub_hub_core_jar_java17", "matchDirective", "", "directive", "matchDirective$signals_cloudbridge_cloudbridge_root_cloudbridge_hub_hub_core_jar_java17", "matchDomain", "regexDomain", "matchDomain$signals_cloudbridge_cloudbridge_root_cloudbridge_hub_hub_core_jar_java17", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ContentSecurityPolicyQuery {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final OkHttpClient httpClient;
    @NotNull
    private final String CONNECT_SRC_TOKEN;
    @NotNull
    private final String DEFAULT_SRC_TOKEN;
    @NotNull
    private final String CSP_HEADER_KEY;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public ContentSecurityPolicyQuery(@NotNull CloudBridgeScopes scopes, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)httpClient, (String)"httpClient");
        this.scopes = scopes;
        this.httpClient = httpClient;
        this.CONNECT_SRC_TOKEN = "connect-src";
        this.DEFAULT_SRC_TOKEN = "default-src";
        this.CSP_HEADER_KEY = "Content-Security-Policy";
    }

    @NotNull
    public final DataFetcher<CompletionStage<ContentSecurityPolicyCheckResult>> checkContentSecurityPolicy(@NotNull String sourceDomain, @NotNull String targetDomain) {
        Intrinsics.checkNotNullParameter((Object)sourceDomain, (String)"sourceDomain");
        Intrinsics.checkNotNullParameter((Object)targetDomain, (String)"targetDomain");
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super ContentSecurityPolicyCheckResult>, Object>(this, sourceDomain, targetDomain, null){
            int label;
            final /* synthetic */ ContentSecurityPolicyQuery this$0;
            final /* synthetic */ String $sourceDomain;
            final /* synthetic */ String $targetDomain;
            {
                this.this$0 = $receiver;
                this.$sourceDomain = $sourceDomain;
                this.$targetDomain = $targetDomain;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        return this.this$0.checkContentSecurityPolicyInternal$signals_cloudbridge_cloudbridge_root_cloudbridge_hub_hub_core_jar_java17(this.$sourceDomain, this.$targetDomain);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super ContentSecurityPolicyCheckResult> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final ContentSecurityPolicyCheckResult checkContentSecurityPolicyInternal$signals_cloudbridge_cloudbridge_root_cloudbridge_hub_hub_core_jar_java17(@NotNull String sourceDomain, @NotNull String targetDomain) {
        Intrinsics.checkNotNullParameter((Object)sourceDomain, (String)"sourceDomain");
        Intrinsics.checkNotNullParameter((Object)targetDomain, (String)"targetDomain");
        Request sourceDomainRequest = new Request.Builder().url(sourceDomain).build();
        Request targetDomainRequest = new Request.Builder().url(targetDomain).build();
        Request requestWithUserAgent = sourceDomainRequest.newBuilder().header("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 14.7; rv:131.0) Gecko/20100101 Firefox/131.0").build();
        Closeable closeable = (Closeable)this.httpClient.newCall(requestWithUserAgent).execute();
        Throwable throwable = null;
        try {
            String string;
            Response response = (Response)closeable;
            boolean bl = false;
            if (!response.isSuccessful()) {
                logger.warn((Function0)new Function0<Object>(response, sourceDomain){
                    final /* synthetic */ Response $response;
                    final /* synthetic */ String $sourceDomain;
                    {
                        this.$response = $response;
                        this.$sourceDomain = $sourceDomain;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Got non successful[" + this.$response.code() + "] response from [" + this.$sourceDomain + "]";
                    }
                });
                ContentSecurityPolicyCheckResult contentSecurityPolicyCheckResult = new ContentSecurityPolicyCheckResult(sourceDomain, targetDomain, ContentSecurityPolicyCheckType.HTTP_HEADER_CHECK, ContentSecurityPolicy.REQUEST_FAILED);
                return contentSecurityPolicyCheckResult;
            }
            if (response.headers().get(this.CSP_HEADER_KEY) == null) {
                ContentSecurityPolicyCheckResult contentSecurityPolicyCheckResult = new ContentSecurityPolicyCheckResult(sourceDomain, targetDomain, ContentSecurityPolicyCheckType.HTTP_HEADER_CHECK, ContentSecurityPolicy.CONNECT_ALLOWED);
                return contentSecurityPolicyCheckResult;
            }
            String cspHeader = string;
            String[] stringArray = new String[]{";"};
            List cspDirectives = StringsKt.split$default((CharSequence)cspHeader, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
            String searchDirective = this.CONNECT_SRC_TOKEN;
            if (!StringsKt.contains$default((CharSequence)cspHeader, (CharSequence)this.CONNECT_SRC_TOKEN, (boolean)false, (int)2, null)) {
                searchDirective = this.DEFAULT_SRC_TOKEN;
                if (!StringsKt.contains$default((CharSequence)cspHeader, (CharSequence)this.DEFAULT_SRC_TOKEN, (boolean)false, (int)2, null)) {
                    ContentSecurityPolicyCheckResult contentSecurityPolicyCheckResult = new ContentSecurityPolicyCheckResult(sourceDomain, targetDomain, ContentSecurityPolicyCheckType.HTTP_HEADER_CHECK, ContentSecurityPolicy.CONNECT_ALLOWED);
                    return contentSecurityPolicyCheckResult;
                }
            }
            for (String directive : cspDirectives) {
                String trimmedDirective = ((Object)StringsKt.trim((CharSequence)directive)).toString();
                if (!StringsKt.startsWith$default((String)trimmedDirective, (String)searchDirective, (boolean)false, (int)2, null) || !this.matchDirective$signals_cloudbridge_cloudbridge_root_cloudbridge_hub_hub_core_jar_java17(trimmedDirective, targetDomainRequest.url().host())) continue;
                ContentSecurityPolicyCheckResult contentSecurityPolicyCheckResult = new ContentSecurityPolicyCheckResult(sourceDomain, targetDomain, ContentSecurityPolicyCheckType.HTTP_HEADER_CHECK, ContentSecurityPolicy.CONNECT_ALLOWED);
                return contentSecurityPolicyCheckResult;
            }
            Unit unit = Unit.INSTANCE;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
        }
        return new ContentSecurityPolicyCheckResult(sourceDomain, targetDomain, ContentSecurityPolicyCheckType.HTTP_HEADER_CHECK, ContentSecurityPolicy.CONNECT_DENIED);
    }

    public final boolean matchDirective$signals_cloudbridge_cloudbridge_root_cloudbridge_hub_hub_core_jar_java17(@NotNull String directive, @NotNull String targetDomain) {
        Intrinsics.checkNotNullParameter((Object)directive, (String)"directive");
        Intrinsics.checkNotNullParameter((Object)targetDomain, (String)"targetDomain");
        String[] stringArray = new String[]{" "};
        List connectSrcDomains = StringsKt.split$default((CharSequence)directive, (String[])stringArray, (boolean)false, (int)0, (int)6, null);
        List domains = CollectionsKt.drop((Iterable)connectSrcDomains, (int)1);
        for (String domain : domains) {
            String trimmedDomainExpression = ((Object)StringsKt.trim((CharSequence)domain)).toString();
            if (!this.matchDomain$signals_cloudbridge_cloudbridge_root_cloudbridge_hub_hub_core_jar_java17(trimmedDomainExpression, targetDomain)) continue;
            return true;
        }
        return false;
    }

    public final boolean matchDomain$signals_cloudbridge_cloudbridge_root_cloudbridge_hub_hub_core_jar_java17(@NotNull String regexDomain, @NotNull String targetDomain) {
        Intrinsics.checkNotNullParameter((Object)regexDomain, (String)"regexDomain");
        Intrinsics.checkNotNullParameter((Object)targetDomain, (String)"targetDomain");
        Pattern regex = Pattern.compile(StringsKt.replace$default((String)regexDomain, (String)"*", (String)".*", (boolean)false, (int)4, null));
        Matcher matcher = regex.matcher(targetDomain);
        return matcher.matches();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/ContentSecurityPolicyQuery$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

