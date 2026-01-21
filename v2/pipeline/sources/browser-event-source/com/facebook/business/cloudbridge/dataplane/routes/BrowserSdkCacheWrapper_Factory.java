/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.github.benmanes.caffeine.cache.Ticker
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.functions.Function6
 */
package com.facebook.business.cloudbridge.dataplane.routes;

import com.facebook.business.cloudbridge.dataplane.gatewaypixel.BrowserSdkConfig;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkCacheWrapper;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.github.benmanes.caffeine.cache.Ticker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserSdkCacheWrapper_Factory
implements Factory<BrowserSdkCacheWrapper> {
    private final Provider<BrowserSdkConfig> browserSdkConfigProvider;
    private final Provider<Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ?>> downloadSdkContentProvider;
    private final Provider<Function6<? super ConfigDao, ? super BrowserSdkHandler, ? super WebClient, ? super String, ? super Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ?>, ? super Continuation<? super String>, ?>> reloadSdkContentProvider;
    private final Provider<WebClient> webClientProvider;
    private final Provider<BrowserSdkHandler> browserSdkHandlerProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<Ticker> tickerProvider;
    private final Provider<CoroutineContext> loaderContextProvider;

    public BrowserSdkCacheWrapper_Factory(Provider<BrowserSdkConfig> browserSdkConfigProvider, Provider<Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ?>> downloadSdkContentProvider, Provider<Function6<? super ConfigDao, ? super BrowserSdkHandler, ? super WebClient, ? super String, ? super Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ?>, ? super Continuation<? super String>, ?>> reloadSdkContentProvider, Provider<WebClient> webClientProvider, Provider<BrowserSdkHandler> browserSdkHandlerProvider, Provider<ConfigDao> configDaoProvider, Provider<Ticker> tickerProvider, Provider<CoroutineContext> loaderContextProvider) {
        this.browserSdkConfigProvider = browserSdkConfigProvider;
        this.downloadSdkContentProvider = downloadSdkContentProvider;
        this.reloadSdkContentProvider = reloadSdkContentProvider;
        this.webClientProvider = webClientProvider;
        this.browserSdkHandlerProvider = browserSdkHandlerProvider;
        this.configDaoProvider = configDaoProvider;
        this.tickerProvider = tickerProvider;
        this.loaderContextProvider = loaderContextProvider;
    }

    public BrowserSdkCacheWrapper get() {
        return BrowserSdkCacheWrapper_Factory.newInstance((BrowserSdkConfig)this.browserSdkConfigProvider.get(), (Function4)this.downloadSdkContentProvider.get(), (Function6)this.reloadSdkContentProvider.get(), (WebClient)this.webClientProvider.get(), (BrowserSdkHandler)this.browserSdkHandlerProvider.get(), (ConfigDao)this.configDaoProvider.get(), (Ticker)this.tickerProvider.get(), (CoroutineContext)this.loaderContextProvider.get());
    }

    public static BrowserSdkCacheWrapper_Factory create(Provider<BrowserSdkConfig> browserSdkConfigProvider, Provider<Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ?>> downloadSdkContentProvider, Provider<Function6<? super ConfigDao, ? super BrowserSdkHandler, ? super WebClient, ? super String, ? super Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ?>, ? super Continuation<? super String>, ?>> reloadSdkContentProvider, Provider<WebClient> webClientProvider, Provider<BrowserSdkHandler> browserSdkHandlerProvider, Provider<ConfigDao> configDaoProvider, Provider<Ticker> tickerProvider, Provider<CoroutineContext> loaderContextProvider) {
        return new BrowserSdkCacheWrapper_Factory(browserSdkConfigProvider, downloadSdkContentProvider, reloadSdkContentProvider, webClientProvider, browserSdkHandlerProvider, configDaoProvider, tickerProvider, loaderContextProvider);
    }

    public static BrowserSdkCacheWrapper newInstance(BrowserSdkConfig browserSdkConfig, Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ?> downloadSdkContent2, Function6<? super ConfigDao, ? super BrowserSdkHandler, ? super WebClient, ? super String, ? super Function4<? super WebClient, ? super Boolean, ? super String, ? super Continuation<? super String>, ?>, ? super Continuation<? super String>, ?> reloadSdkContent2, WebClient webClient, BrowserSdkHandler browserSdkHandler, ConfigDao configDao, Ticker ticker, CoroutineContext loaderContext) {
        return new BrowserSdkCacheWrapper(browserSdkConfig, downloadSdkContent2, reloadSdkContent2, webClient, browserSdkHandler, configDao, ticker, loaderContext);
    }
}

