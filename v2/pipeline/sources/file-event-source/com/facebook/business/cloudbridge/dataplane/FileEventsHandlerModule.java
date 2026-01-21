/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandler;
import com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverter;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import dagger.Module;
import dagger.Provides;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@CoverageIgnore(reason="Module code tested during build.")
@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002Jz\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0001\u0010\u001f\u001a\u00020 H\u0007\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/FileEventsHandlerModule;", "", "()V", "provideAsyncJobFileEventsHandler", "Lcom/facebook/business/cloudbridge/dataplane/FileEventsHandler;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "eventConverter", "Lcom/facebook/business/cloudbridge/dataplane/StandardCsvEventConverter;", "fileFetcherFactory", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageServiceFactory;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "cloudbridgeFlags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "userDataFieldProcessor", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
public final class FileEventsHandlerModule {
    @Provides
    @NotNull
    public final FileEventsHandler provideAsyncJobFileEventsHandler(@NotNull CloudBridgeScopes scopes, @NotNull TenantAwareConfigDao configAccessor, @NotNull TenantDbDao tenantDbDao, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull StandardCsvEventConverter eventConverter, @NotNull CloudStorageServiceFactory fileFetcherFactory, @NotNull CloudbridgeMetrics metrics, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeFlags cloudbridgeFlags, @NotNull DomainHelper domainHelper, @NotNull InfraTelemetryPublisher infraTelemetryPublisher, @NotNull UserDataFieldProcessor userDataFieldProcessor, @NotNull ClusterSecretService secretService, @Named(value="WebClientFactory Default") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)eventConverter, (String)"eventConverter");
        Intrinsics.checkNotNullParameter((Object)fileFetcherFactory, (String)"fileFetcherFactory");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)cloudbridgeFlags, (String)"cloudbridgeFlags");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)userDataFieldProcessor, (String)"userDataFieldProcessor");
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        PipelineDispatcher dummyDispatcher2 = new PipelineDispatcher(){

            public Object dispatch(PipelineDataRequestVO data, Continuation<? super Unit> $completion) {
                return Unit.INSTANCE;
            }
        };
        return new FileEventsHandler(scopes, configAccessor, tenantDbDao, dataSourceIdHelper, dummyDispatcher2, eventConverter, fileFetcherFactory, metrics, clusterMetadata, cloudbridgeFlags, domainHelper, infraTelemetryPublisher, userDataFieldProcessor, secretService, webClientFactory);
    }
}

