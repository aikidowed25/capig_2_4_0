/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.AppInstrumentHandler;
import com.facebook.business.cloudbridge.dataplane.CapiEventsRequestBodyHandler;
import com.facebook.business.cloudbridge.dataplane.CrashMinidumpHandler;
import com.facebook.business.cloudbridge.dataplane.DataSourceIdPathParamHandler;
import com.facebook.business.cloudbridge.dataplane.DataSourceIdPayloadParamHandler;
import com.facebook.business.cloudbridge.dataplane.DeferralLinkHandler;
import com.facebook.business.cloudbridge.dataplane.sources.CapiEventsPipelineSource;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapiEventsPipelineSource_Factory
implements Factory<CapiEventsPipelineSource> {
    private final Provider<CapiEventsRequestBodyHandler> capiRequestHandlerProvider;
    private final Provider<DataSourceIdPathParamHandler> dataSourceIdPathParamHandlerProvider;
    private final Provider<DataSourceIdPayloadParamHandler> dataSourceIdPayloadParamHandlerProvider;
    private final Provider<DeferralLinkHandler> deferralLinkHandlerProvider;
    private final Provider<AppInstrumentHandler> appInstrumentHandlerProvider;
    private final Provider<CrashMinidumpHandler> crashMinidumpHandlerProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public CapiEventsPipelineSource_Factory(Provider<CapiEventsRequestBodyHandler> capiRequestHandlerProvider, Provider<DataSourceIdPathParamHandler> dataSourceIdPathParamHandlerProvider, Provider<DataSourceIdPayloadParamHandler> dataSourceIdPayloadParamHandlerProvider, Provider<DeferralLinkHandler> deferralLinkHandlerProvider, Provider<AppInstrumentHandler> appInstrumentHandlerProvider, Provider<CrashMinidumpHandler> crashMinidumpHandlerProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.capiRequestHandlerProvider = capiRequestHandlerProvider;
        this.dataSourceIdPathParamHandlerProvider = dataSourceIdPathParamHandlerProvider;
        this.dataSourceIdPayloadParamHandlerProvider = dataSourceIdPayloadParamHandlerProvider;
        this.deferralLinkHandlerProvider = deferralLinkHandlerProvider;
        this.appInstrumentHandlerProvider = appInstrumentHandlerProvider;
        this.crashMinidumpHandlerProvider = crashMinidumpHandlerProvider;
        this.metricsProvider = metricsProvider;
    }

    public CapiEventsPipelineSource get() {
        return CapiEventsPipelineSource_Factory.newInstance((CapiEventsRequestBodyHandler)((Object)this.capiRequestHandlerProvider.get()), (DataSourceIdPathParamHandler)((Object)this.dataSourceIdPathParamHandlerProvider.get()), (DataSourceIdPayloadParamHandler)((Object)this.dataSourceIdPayloadParamHandlerProvider.get()), (DeferralLinkHandler)((Object)this.deferralLinkHandlerProvider.get()), (AppInstrumentHandler)((Object)this.appInstrumentHandlerProvider.get()), (CrashMinidumpHandler)((Object)this.crashMinidumpHandlerProvider.get()), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static CapiEventsPipelineSource_Factory create(Provider<CapiEventsRequestBodyHandler> capiRequestHandlerProvider, Provider<DataSourceIdPathParamHandler> dataSourceIdPathParamHandlerProvider, Provider<DataSourceIdPayloadParamHandler> dataSourceIdPayloadParamHandlerProvider, Provider<DeferralLinkHandler> deferralLinkHandlerProvider, Provider<AppInstrumentHandler> appInstrumentHandlerProvider, Provider<CrashMinidumpHandler> crashMinidumpHandlerProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new CapiEventsPipelineSource_Factory(capiRequestHandlerProvider, dataSourceIdPathParamHandlerProvider, dataSourceIdPayloadParamHandlerProvider, deferralLinkHandlerProvider, appInstrumentHandlerProvider, crashMinidumpHandlerProvider, metricsProvider);
    }

    public static CapiEventsPipelineSource newInstance(CapiEventsRequestBodyHandler capiRequestHandler, DataSourceIdPathParamHandler dataSourceIdPathParamHandler, DataSourceIdPayloadParamHandler dataSourceIdPayloadParamHandler, DeferralLinkHandler deferralLinkHandler, AppInstrumentHandler appInstrumentHandler, CrashMinidumpHandler crashMinidumpHandler, CloudbridgeMetrics metrics) {
        return new CapiEventsPipelineSource(capiRequestHandler, dataSourceIdPathParamHandler, dataSourceIdPayloadParamHandler, deferralLinkHandler, appInstrumentHandler, crashMinidumpHandler, metrics);
    }
}

