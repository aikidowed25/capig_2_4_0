/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreenerAllowlistWrapper
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreenerImpl
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  dagger.Module
 *  dagger.Provides
 *  io.vertx.core.Vertx
 *  io.vertx.core.http.HttpVersion
 *  io.vertx.core.net.ProxyOptions
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.ext.web.client.WebClientOptions
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreenerAllowlistWrapper;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreenerImpl;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import dagger.Module;
import dagger.Provides;
import io.vertx.core.Vertx;
import io.vertx.core.http.HttpVersion;
import io.vertx.core.net.ProxyOptions;
import io.vertx.ext.web.client.WebClient;
import io.vertx.ext.web.client.WebClientOptions;
import java.net.InetAddress;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0012\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0007J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0012\u0010\u0015\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0007J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0018\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J \u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/vertx/WebClientModule;", "", "()V", "logger", "Lmu/KLogger;", "buildBaseOptions", "Lio/vertx/ext/web/client/WebClientOptions;", "buildHttp2Options", "createDevserverProxyOptions", "Lio/vertx/core/net/ProxyOptions;", "isRunningOnDevserver", "", "provideRemoteInstanceClientWebClient", "Lio/vertx/ext/web/client/WebClient;", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "provideRemoteInstanceClientWebClientFactory", "vertx", "Lio/vertx/core/Vertx;", "webRequestScreener", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "provideWebClient", "provideWebClientFactoryDefault", "provideWebClientFactoryHttp2", "provideWebClientFactoryInternal", "provideWebRequestScreener", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
@SourceDebugExtension(value={"SMAP\nWebClientModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebClientModule.kt\ncom/facebook/business/cloudbridge/vertx/WebClientModule\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,148:1\n1#2:149\n*E\n"})
public final class WebClientModule {
    @NotNull
    private final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    @Provides
    @NotNull
    public final WebClient provideWebClient(@Named(value="WebClientFactory HTTP2") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        return WebClientFactory.build$default((WebClientFactory)webClientFactory, null, null, (int)3, null);
    }

    @Provides
    @Named(value="WebClient Remote Instance Client")
    @NotNull
    public final WebClient provideRemoteInstanceClientWebClient(@Named(value="WebClientFactory Remote Instance Client") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        return WebClientFactory.build$default((WebClientFactory)webClientFactory, null, null, (int)3, null);
    }

    @Provides
    @Named(value="WebClientFactory Remote Instance Client")
    @NotNull
    public final WebClientFactory provideRemoteInstanceClientWebClientFactory(@NotNull Vertx vertx2, @NotNull WebRequestScreener webRequestScreener) {
        Intrinsics.checkNotNullParameter((Object)vertx2, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        WebClientOptions baseOptions = this.buildHttp2Options();
        WebRequestScreenerAllowlistWrapper cookieAllowScreener = new WebRequestScreenerAllowlistWrapper(webRequestScreener, SetsKt.setOf((Object)"Cookie"));
        return new WebClientFactory(vertx2, (WebRequestScreener)cookieAllowScreener, baseOptions);
    }

    @Provides
    @Named(value="WebClientFactory HTTP2")
    @NotNull
    public final WebClientFactory provideWebClientFactoryHttp2(@NotNull Vertx vertx2, @NotNull WebRequestScreener webRequestScreener) {
        Intrinsics.checkNotNullParameter((Object)vertx2, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        WebClientOptions baseOptions = this.buildHttp2Options();
        return new WebClientFactory(vertx2, webRequestScreener, baseOptions);
    }

    @Provides
    @Named(value="WebClientFactory Default")
    @NotNull
    public final WebClientFactory provideWebClientFactoryDefault(@NotNull Vertx vertx2, @NotNull WebRequestScreener webRequestScreener) {
        Intrinsics.checkNotNullParameter((Object)vertx2, (String)"vertx");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        WebClientOptions baseOptions = this.buildBaseOptions();
        return new WebClientFactory(vertx2, webRequestScreener, baseOptions);
    }

    @Provides
    @Named(value="WebClientFactory Internal")
    @NotNull
    public final WebClientFactory provideWebClientFactoryInternal(@NotNull Vertx vertx2) {
        Intrinsics.checkNotNullParameter((Object)vertx2, (String)"vertx");
        WebClientOptions baseOptions = this.buildBaseOptions();
        WebRequestScreener internalWebRequestScreener2 = new WebRequestScreener(){

            public boolean isHeaderRestricted(String header) {
                Intrinsics.checkNotNullParameter((Object)header, (String)"header");
                return false;
            }

            public boolean isHostRestricted(String host) {
                Intrinsics.checkNotNullParameter((Object)host, (String)"host");
                return false;
            }
        };
        return new WebClientFactory(vertx2, internalWebRequestScreener2, baseOptions);
    }

    @Provides
    @NotNull
    public final WebRequestScreener provideWebRequestScreener(@NotNull CloudbridgeFlags flags, @NotNull CloudBridgeScopes scopes, @NotNull ClusterMetadata clusterMetadata) {
        WebRequestScreener webRequestScreener;
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        if (clusterMetadata.getClusterType() == ClusterType.CBDEV) {
            webRequestScreener = new WebRequestScreener(){

                public boolean isHeaderRestricted(String header) {
                    Intrinsics.checkNotNullParameter((Object)header, (String)"header");
                    return false;
                }

                public boolean isHostRestricted(String host) {
                    Intrinsics.checkNotNullParameter((Object)host, (String)"host");
                    return false;
                }
            };
        } else {
            WebRequestScreenerImpl webRequestScreenerImpl;
            WebRequestScreenerImpl it = webRequestScreenerImpl = new WebRequestScreenerImpl();
            boolean bl = false;
            it.listenToFlags(flags, scopes);
            webRequestScreener = (WebRequestScreener)webRequestScreenerImpl;
        }
        return webRequestScreener;
    }

    private final boolean isRunningOnDevserver() {
        boolean bl;
        try {
            String string = InetAddress.getLocalHost().getHostName();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getHostName(...)");
            bl = StringsKt.startsWith$default((String)string, (String)"devvm", (boolean)false, (int)2, null);
        }
        catch (Exception e) {
            this.logger.error((Throwable)e, (Function0)isRunningOnDevserver.1.INSTANCE);
            bl = false;
        }
        return bl;
    }

    private final ProxyOptions createDevserverProxyOptions() {
        ProxyOptions proxyOptions;
        ProxyOptions $this$createDevserverProxyOptions_u24lambda_u241 = proxyOptions = new ProxyOptions();
        boolean bl = false;
        $this$createDevserverProxyOptions_u24lambda_u241.setHost("fwdproxy");
        $this$createDevserverProxyOptions_u24lambda_u241.setPort(8080);
        return proxyOptions;
    }

    private final WebClientOptions buildBaseOptions() {
        WebClientOptions webClientOptions;
        WebClientOptions $this$buildBaseOptions_u24lambda_u242 = webClientOptions = new WebClientOptions();
        boolean bl = false;
        if (this.isRunningOnDevserver()) {
            $this$buildBaseOptions_u24lambda_u242.setProxyOptions(this.createDevserverProxyOptions());
        }
        return webClientOptions;
    }

    private final WebClientOptions buildHttp2Options() {
        WebClientOptions webClientOptions;
        WebClientOptions $this$buildHttp2Options_u24lambda_u243 = webClientOptions = this.buildBaseOptions();
        boolean bl = false;
        $this$buildHttp2Options_u24lambda_u243.setProtocolVersion(HttpVersion.HTTP_2);
        $this$buildHttp2Options_u24lambda_u243.setUseAlpn(true);
        $this$buildHttp2Options_u24lambda_u243.setSsl(true);
        $this$buildHttp2Options_u24lambda_u243.setLogActivity(true);
        return webClientOptions;
    }
}

