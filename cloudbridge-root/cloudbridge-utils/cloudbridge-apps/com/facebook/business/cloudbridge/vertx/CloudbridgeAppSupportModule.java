/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.DbDaoModule
 *  com.facebook.business.cloudbridge.DynamoDBLimitService
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository
 *  com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlagsModule
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.JobMetadata
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.lock.LockService
 *  com.facebook.business.cloudbridge.meterRegistries.MeterRegistryModule
 *  com.facebook.business.cloudbridge.meters.MeterModule
 *  com.facebook.business.cloudbridge.meters.MeterOptionsProvider
 *  com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplModule
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessorModule
 *  dagger.Module
 *  dagger.Provides
 *  io.vertx.core.Vertx
 *  io.vertx.core.metrics.MetricsOptions
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.hibernate.SessionFactory
 *  org.jetbrains.annotations.NotNull
 *  org.xbill.DNS.SimpleResolver
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.DynamoDBLimitService;
import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository;
import com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlagsModule;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.infra.core.JobMetadata;
import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.lock.LockService;
import com.facebook.business.cloudbridge.meterRegistries.MeterRegistryModule;
import com.facebook.business.cloudbridge.meters.MeterModule;
import com.facebook.business.cloudbridge.meters.MeterOptionsProvider;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplModule;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessorModule;
import com.facebook.business.cloudbridge.vertx.CloudbridgeVertxFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule;
import com.facebook.business.cloudbridge.vertx.StartupComponent;
import dagger.Module;
import dagger.Provides;
import io.vertx.core.Vertx;
import io.vertx.core.metrics.MetricsOptions;
import java.time.Clock;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.hibernate.SessionFactory;
import org.jetbrains.annotations.NotNull;
import org.xbill.DNS.SimpleResolver;

@Module(includes={TenantAwareConfigAccessorModule.class, CloudbridgeMetricsImplModule.class, ConfigBasedCloudbridgeFlagsModule.class, CloudBridgeScopesModule.class, ConfigAccessPatternsModule.class, MeterRegistryModule.class, DbDaoModule.class, MeterModule.class})
@CoverageIgnore(reason="Integrations test for all the interfaces are added separately")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u0005H\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\u0007H\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0007J\b\u0010\u001b\u001a\u00020\tH\u0007J\b\u0010\u001c\u001a\u00020\u001dH\u0007J\b\u0010\u001e\u001a\u00020\u001fH\u0007J\b\u0010 \u001a\u00020!H\u0007J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2={"Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppSupportModule;", "", "startupComponent", "Lcom/facebook/business/cloudbridge/vertx/StartupComponent;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "jobMetadata", "Lcom/facebook/business/cloudbridge/infra/core/JobMetadata;", "meterConfig", "Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "(Lcom/facebook/business/cloudbridge/vertx/StartupComponent;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/infra/core/JobMetadata;Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;)V", "clock", "Ljava/time/Clock;", "provideClusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "provideClusterMetadata", "provideConfigDaoSettings", "Lcom/facebook/business/cloudbridge/infra/core/ConfigDaoSettings;", "provideConfigRepository", "Lcom/facebook/business/cloudbridge/config/access/ConfigRepository;", "provideDatabaseProvider", "Lcom/facebook/business/cloudbridge/infra/core/DatabaseProviders;", "provideDynamoDBLimitService", "Lcom/facebook/business/cloudbridge/DynamoDBLimitService;", "provideJobMetadata", "provideLockService", "Lcom/facebook/business/cloudbridge/lock/LockService;", "provideMeterConfig", "providePaginatedConfigRepository", "Lcom/facebook/business/cloudbridge/config/access/PaginatedConfigRepository;", "provideSessionFactory", "Lorg/hibernate/SessionFactory;", "provideSimpleResolver", "Lorg/xbill/DNS/SimpleResolver;", "provideVertx", "Lio/vertx/core/Vertx;", "meterOptionsProvider", "Lcom/facebook/business/cloudbridge/meters/MeterOptionsProvider;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
public final class CloudbridgeAppSupportModule {
    @NotNull
    private final StartupComponent startupComponent;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final JobMetadata jobMetadata;
    @NotNull
    private final MeterConfig meterConfig;

    public CloudbridgeAppSupportModule(@NotNull StartupComponent startupComponent, @NotNull ClusterMetadata clusterMetadata, @NotNull JobMetadata jobMetadata, @NotNull MeterConfig meterConfig) {
        Intrinsics.checkNotNullParameter((Object)startupComponent, (String)"startupComponent");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)jobMetadata, (String)"jobMetadata");
        Intrinsics.checkNotNullParameter((Object)meterConfig, (String)"meterConfig");
        this.startupComponent = startupComponent;
        this.clusterMetadata = clusterMetadata;
        this.jobMetadata = jobMetadata;
        this.meterConfig = meterConfig;
    }

    public /* synthetic */ CloudbridgeAppSupportModule(StartupComponent startupComponent, ClusterMetadata clusterMetadata, JobMetadata jobMetadata, MeterConfig meterConfig, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 8) != 0) {
            meterConfig = new MeterConfig(null, 0, false, null, null, null, false, false, null, null, null, null, 4095, null);
        }
        this(startupComponent, clusterMetadata, jobMetadata, meterConfig);
    }

    @Singleton
    @Provides
    @NotNull
    public final Clock clock() {
        return this.startupComponent.clock();
    }

    @Singleton
    @Provides
    @NotNull
    public final ConfigRepository provideConfigRepository() {
        return this.startupComponent.configRepository();
    }

    @Singleton
    @Provides
    @NotNull
    public final PaginatedConfigRepository providePaginatedConfigRepository() {
        return this.startupComponent.paginatedConfigRepository();
    }

    @Singleton
    @Provides
    @NotNull
    public final SessionFactory provideSessionFactory() {
        return this.startupComponent.sessionFactory();
    }

    @Singleton
    @Provides
    @NotNull
    public final LockService provideLockService() {
        return this.startupComponent.lockService();
    }

    @Singleton
    @Provides
    @NotNull
    public final DynamoDBLimitService provideDynamoDBLimitService() {
        return this.startupComponent.dynamoDBLimitService();
    }

    @Singleton
    @Provides
    @NotNull
    public final ConfigDaoSettings provideConfigDaoSettings() {
        return this.startupComponent.configDaoSettings();
    }

    @Singleton
    @Provides
    @NotNull
    public final ClusterDataService provideClusterDataService() {
        return this.startupComponent.clusterDataService();
    }

    @Singleton
    @Provides
    @NotNull
    public final Vertx provideVertx(@NotNull MeterOptionsProvider meterOptionsProvider, @NotNull MeterConfig meterConfig) {
        Intrinsics.checkNotNullParameter((Object)meterOptionsProvider, (String)"meterOptionsProvider");
        Intrinsics.checkNotNullParameter((Object)meterConfig, (String)"meterConfig");
        return CloudbridgeVertxFactory.INSTANCE.startVertx((MetricsOptions)meterOptionsProvider.getMeterMetricsOptions(meterConfig));
    }

    @Singleton
    @Provides
    @NotNull
    public final ClusterMetadata provideClusterMetadata() {
        return this.clusterMetadata;
    }

    @Singleton
    @Provides
    @NotNull
    public final JobMetadata provideJobMetadata() {
        return this.jobMetadata;
    }

    @Singleton
    @Provides
    @NotNull
    public final MeterConfig provideMeterConfig() {
        return this.meterConfig;
    }

    @Provides
    @Singleton
    @NotNull
    public final SimpleResolver provideSimpleResolver() {
        return new SimpleResolver();
    }

    @Provides
    @Singleton
    @NotNull
    public final DatabaseProviders provideDatabaseProvider() {
        return this.startupComponent.databaseProvider();
    }
}

