/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.Handler
 *  io.vertx.core.MultiMap
 *  io.vertx.core.Vertx
 *  io.vertx.core.dns.AddressResolverOptions
 *  io.vertx.core.http.HttpClient
 *  io.vertx.core.http.HttpClientAgent
 *  io.vertx.core.http.HttpClientOptions
 *  io.vertx.core.http.PoolOptions
 *  io.vertx.core.internal.resolver.NameResolver
 *  io.vertx.core.net.AddressResolver
 *  io.vertx.core.spi.endpoint.EndpointResolver
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.ext.web.client.WebClientOptions
 *  io.vertx.ext.web.client.impl.ClientPhase
 *  io.vertx.ext.web.client.impl.HttpContext
 *  io.vertx.ext.web.client.impl.WebClientBase
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.commons.web.filter.FilteringEndpointResolver;
import com.facebook.business.cloudbridge.commons.web.filter.HeaderRestrictedException;
import io.vertx.core.Handler;
import io.vertx.core.MultiMap;
import io.vertx.core.Vertx;
import io.vertx.core.dns.AddressResolverOptions;
import io.vertx.core.http.HttpClient;
import io.vertx.core.http.HttpClientAgent;
import io.vertx.core.http.HttpClientOptions;
import io.vertx.core.http.PoolOptions;
import io.vertx.core.internal.resolver.NameResolver;
import io.vertx.core.net.AddressResolver;
import io.vertx.core.spi.endpoint.EndpointResolver;
import io.vertx.ext.web.client.WebClient;
import io.vertx.ext.web.client.WebClientOptions;
import io.vertx.ext.web.client.impl.ClientPhase;
import io.vertx.ext.web.client.impl.HttpContext;
import io.vertx.ext.web.client.impl.WebClientBase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0014B!\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ<\u0010\f\u001a\u00020\r2\u0019\b\u0002\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u00a2\u0006\u0002\b\u00122\u0019\b\u0002\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u000f\u00a2\u0006\u0002\b\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "", "vertx", "Lio/vertx/core/Vertx;", "webRequestScreener", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "baseOptions", "Lio/vertx/ext/web/client/WebClientOptions;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;Lio/vertx/ext/web/client/WebClientOptions;)V", "addressResolverOptions", "Lio/vertx/core/dns/AddressResolverOptions;", "(Lio/vertx/core/Vertx;Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;Lio/vertx/ext/web/client/WebClientOptions;Lio/vertx/core/dns/AddressResolverOptions;)V", "build", "Lio/vertx/ext/web/client/WebClient;", "poolOptionsBuilder", "Lkotlin/Function1;", "Lio/vertx/core/http/PoolOptions;", "", "Lkotlin/ExtensionFunctionType;", "optionsBuilder", "FilteringInterceptor", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class WebClientFactory {
    @NotNull
    private final Vertx vertx;
    @NotNull
    private final WebRequestScreener webRequestScreener;
    @NotNull
    private final WebClientOptions baseOptions;
    @NotNull
    private final AddressResolverOptions addressResolverOptions;

    public WebClientFactory(@NotNull Vertx vertx, @NotNull WebRequestScreener webRequestScreener, @NotNull WebClientOptions baseOptions, @NotNull AddressResolverOptions addressResolverOptions) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        Intrinsics.checkNotNullParameter((Object)baseOptions, (String)"baseOptions");
        Intrinsics.checkNotNullParameter((Object)addressResolverOptions, (String)"addressResolverOptions");
        this.vertx = vertx;
        this.webRequestScreener = webRequestScreener;
        this.baseOptions = baseOptions;
        this.addressResolverOptions = addressResolverOptions;
    }

    @Inject
    public WebClientFactory(@NotNull Vertx vertx, @NotNull WebRequestScreener webRequestScreener, @NotNull WebClientOptions baseOptions) {
        Intrinsics.checkNotNullParameter((Object)vertx, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        Intrinsics.checkNotNullParameter((Object)baseOptions, (String)"baseOptions");
        this(vertx, webRequestScreener, baseOptions, new AddressResolverOptions());
    }

    public /* synthetic */ WebClientFactory(Vertx vertx, WebRequestScreener webRequestScreener, WebClientOptions webClientOptions, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            webClientOptions = new WebClientOptions();
        }
        this(vertx, webRequestScreener, webClientOptions);
    }

    @NotNull
    public final WebClient build(@NotNull Function1<? super PoolOptions, Unit> poolOptionsBuilder, @NotNull Function1<? super WebClientOptions, Unit> optionsBuilder) {
        Intrinsics.checkNotNullParameter(poolOptionsBuilder, (String)"poolOptionsBuilder");
        Intrinsics.checkNotNullParameter(optionsBuilder, (String)"optionsBuilder");
        WebClientOptions options = new WebClientOptions(this.baseOptions);
        optionsBuilder.invoke((Object)options);
        PoolOptions poolOptions = new PoolOptions();
        poolOptionsBuilder.invoke((Object)poolOptions);
        NameResolver baseResolver = new NameResolver(this.vertx, this.addressResolverOptions);
        AddressResolver filteringAddressResolver = arg_0 -> WebClientFactory.build$lambda$0(baseResolver, this, arg_0);
        HttpClientAgent httpClientAgent = this.vertx.httpClientBuilder().with((HttpClientOptions)options).with(poolOptions).withAddressResolver(filteringAddressResolver).build();
        Intrinsics.checkNotNullExpressionValue((Object)httpClientAgent, (String)"build(...)");
        HttpClient client = (HttpClient)httpClientAgent;
        WebClientBase webClient = new WebClientBase(client, options);
        webClient.addInterceptor((Handler)new FilteringInterceptor());
        return (WebClient)webClient;
    }

    public static /* synthetic */ WebClient build$default(WebClientFactory webClientFactory, Function1 function1, Function1 function12, int n, Object object) {
        if ((n & 1) != 0) {
            function1 = build.1.INSTANCE;
        }
        if ((n & 2) != 0) {
            function12 = build.2.INSTANCE;
        }
        return webClientFactory.build((Function1<? super PoolOptions, Unit>)function1, (Function1<? super WebClientOptions, Unit>)function12);
    }

    private static final EndpointResolver build$lambda$0(NameResolver $baseResolver, WebClientFactory this$0, Vertx vertx) {
        EndpointResolver endpointResolver = $baseResolver.endpointResolver(vertx);
        Intrinsics.checkNotNull((Object)endpointResolver, (String)"null cannot be cast to non-null type io.vertx.core.spi.endpoint.EndpointResolver<io.vertx.core.net.SocketAddress, kotlin.Any, kotlin.collections.Iterable<io.vertx.core.net.endpoint.ServerEndpoint>, kotlin.collections.Iterable<io.vertx.core.net.endpoint.ServerEndpoint>>{ com.facebook.business.cloudbridge.commons.web.WebClientFactoryKt.ServerEndpointResolver }");
        EndpointResolver endpointResolver2 = endpointResolver;
        return new FilteringEndpointResolver(endpointResolver2, this$0.webRequestScreener);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory$FilteringInterceptor;", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/client/impl/HttpContext;", "(Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;)V", "handle", "", "event", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nWebClientFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebClientFactory.kt\ncom/facebook/business/cloudbridge/commons/web/WebClientFactory$FilteringInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n774#2:88\n865#2,2:89\n*S KotlinDebug\n*F\n+ 1 WebClientFactory.kt\ncom/facebook/business/cloudbridge/commons/web/WebClientFactory$FilteringInterceptor\n*L\n78#1:88\n78#1:89,2\n*E\n"})
    private final class FilteringInterceptor
    implements Handler<HttpContext<?>> {
        /*
         * WARNING - void declaration
         */
        public void handle(@NotNull HttpContext<?> event) {
            Intrinsics.checkNotNullParameter(event, (String)"event");
            if (event.phase() == ClientPhase.SEND_REQUEST) {
                void $this$filterTo$iv$iv;
                void $this$filter$iv;
                MultiMap headers = event.request().headers();
                Set set = headers.names();
                Intrinsics.checkNotNullExpressionValue((Object)set, (String)"names(...)");
                Iterable iterable = set;
                WebClientFactory webClientFactory = WebClientFactory.this;
                boolean $i$f$filter = false;
                void var7_6 = $this$filter$iv;
                Collection destination$iv$iv = new ArrayList();
                boolean $i$f$filterTo = false;
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    String it = (String)element$iv$iv;
                    boolean bl = false;
                    WebRequestScreener webRequestScreener = webClientFactory.webRequestScreener;
                    Intrinsics.checkNotNull((Object)it);
                    if (!webRequestScreener.isHeaderRestricted(it)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                List blockedHeaders = (List)destination$iv$iv;
                if (!((Collection)blockedHeaders).isEmpty()) {
                    event.fail((Throwable)new HeaderRestrictedException("Headers " + blockedHeaders + " not allowed"));
                }
            }
            event.next();
        }
    }
}

