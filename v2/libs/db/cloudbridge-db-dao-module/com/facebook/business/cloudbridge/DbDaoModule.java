/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.ChangelogEntry
 *  com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl
 *  com.facebook.business.cloudbridge.config.access.customEventMapping.CustomEventMappingDaoImpl
 *  com.facebook.business.cloudbridge.config.access.datadestination.DataDestinationDbDaoImpl
 *  com.facebook.business.cloudbridge.config.access.dataset.health.DataSetHealthCheckAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.dataset.usage.DataSetUsageAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.inframigration.DatasetMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.config.access.inframigration.InfraMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.config.access.inframigration.PartnerMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.config.access.inframigration.TenantMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.config.access.inframigration.UserMigrationConfigDbDaoImpl
 *  com.facebook.business.cloudbridge.config.access.metrics.MetricsDaoImpl
 *  com.facebook.business.cloudbridge.config.access.partner.PartnerUsageAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.user.UserAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.whatsapp.WhatsAppCtwaClidDbDaoImpl
 *  com.facebook.business.cloudbridge.config.watch.ChangelogWatcher
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageDao
 *  com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetUsageDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.user.UserDbDao
 *  com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.flow.FlowCollector
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.ChangelogEntry;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl;
import com.facebook.business.cloudbridge.config.access.customEventMapping.CustomEventMappingDaoImpl;
import com.facebook.business.cloudbridge.config.access.datadestination.DataDestinationDbDaoImpl;
import com.facebook.business.cloudbridge.config.access.dataset.health.DataSetHealthCheckAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.dataset.usage.DataSetUsageAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.inframigration.DatasetMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.config.access.inframigration.InfraMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.config.access.inframigration.PartnerMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.config.access.inframigration.TenantMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.config.access.inframigration.UserMigrationConfigDbDaoImpl;
import com.facebook.business.cloudbridge.config.access.metrics.MetricsDaoImpl;
import com.facebook.business.cloudbridge.config.access.partner.PartnerUsageAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.user.UserAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.whatsapp.WhatsAppCtwaClidDbDaoImpl;
import com.facebook.business.cloudbridge.config.watch.ChangelogWatcher;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageDao;
import com.facebook.business.cloudbridge.dao.customEventMapping.CustomEventMappingDbDao;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.dao.dataset.DataSetUsageDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl;
import com.facebook.business.cloudbridge.dao.user.UserDbDao;
import com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Module
@CoverageIgnore(reason="Dagger module does not have any logic to test")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00f6\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 K2\u00020\u0001:\u0001KB\u0005\u00a2\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H\u0007J\u0016\u0010\u0010\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00120\u0006H\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u0018H\u0007J\u0016\u0010\u0019\u001a\u00020\u001a2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006H\u0007J\u0016\u0010\u001c\u001a\u00020\u001d2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0006H\u0007J\u0016\u0010\u001f\u001a\u00020 2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020!0\u0006H\u0007J\u0016\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u0006H\u0007J\u0016\u0010&\u001a\u00020'2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020(0\u0006H\u0007J\u0010\u0010)\u001a\u00020*2\u0006\u0010\u000e\u001a\u00020+H\u0007J\u0016\u0010,\u001a\u00020-2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020.0\u0006H\u0007J\u0016\u0010/\u001a\u0002002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002010\u0006H\u0007J<\u00102\u001a\u0002032\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u00062\f\u00106\u001a\b\u0012\u0004\u0012\u0002070\u00062\u0006\u00108\u001a\u0002092\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0007J,\u0010:\u001a\u00020;2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020<0\u00062\f\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00062\u0006\u00108\u001a\u000209H\u0007J\u0016\u0010?\u001a\u00020@2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020A0\u0006H\u0007J\u0016\u0010B\u001a\u00020C2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020D0\u0006H\u0007J\u0016\u0010E\u001a\u00020F2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020G0\u0006H\u0007J\u0016\u0010H\u001a\u00020I2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020J0\u0006H\u0007\u00a8\u0006L"}, d2={"Lcom/facebook/business/cloudbridge/DbDaoModule;", "", "()V", "provideConfigImageDao", "Lcom/facebook/business/cloudbridge/dao/cache/ConfigImageDao;", "provider", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/config/access/cache/ConfigImageDaoImpl;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "changelogWatcher", "Lcom/facebook/business/cloudbridge/config/watch/ChangelogWatcher;", "provideCustomMappingDbDao", "Lcom/facebook/business/cloudbridge/dao/customEventMapping/CustomEventMappingDbDao;", "accessDao", "Lcom/facebook/business/cloudbridge/config/access/customEventMapping/CustomEventMappingDaoImpl;", "provideDataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "Lcom/facebook/business/cloudbridge/config/access/datadestination/DataDestinationDbDaoImpl;", "provideDataSetHealthCheckDbDao", "Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;", "Lcom/facebook/business/cloudbridge/config/access/dataset/health/DataSetHealthCheckAccessDaoImpl;", "provideDataSetUsageDbDao", "Lcom/facebook/business/cloudbridge/dao/dataset/DataSetUsageDbDao;", "Lcom/facebook/business/cloudbridge/config/access/dataset/usage/DataSetUsageAccessDaoImpl;", "provideDataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "Lcom/facebook/business/cloudbridge/config/access/datasource/DataSourceAccessDaoImpl;", "provideDatasetMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/DatasetMigrationConfigDbDao;", "Lcom/facebook/business/cloudbridge/config/access/inframigration/DatasetMigrationConfigDbDaoImpl;", "provideInfraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "Lcom/facebook/business/cloudbridge/config/access/inframigration/InfraMigrationConfigDbDaoImpl;", "provideMetricsDbDao", "Lcom/facebook/business/cloudbridge/dao/metrics/MetricsDbDao;", "metricsDbDao", "Lcom/facebook/business/cloudbridge/config/access/metrics/MetricsDaoImpl;", "providePartnerMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/PartnerMigrationConfigDbDao;", "Lcom/facebook/business/cloudbridge/config/access/inframigration/PartnerMigrationConfigDbDaoImpl;", "providePartnerUsageDbDao", "Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;", "Lcom/facebook/business/cloudbridge/config/access/partner/PartnerUsageAccessDaoImpl;", "providePipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "Lcom/facebook/business/cloudbridge/config/access/pipeline/PipelineAccessDaoImpl;", "providePipelineHealthMetricsDbDao", "Lcom/facebook/business/cloudbridge/dao/pipelinehealth/PipelineHealthMetricsDbDao;", "Lcom/facebook/business/cloudbridge/config/access/pipelinehealth/PipelineHealthMetricsDaoImpl;", "provideTenantCacheWrapper", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapper;", "accessWrapper", "Lcom/facebook/business/cloudbridge/config/access/tenant/TenantAccessDaoCacheWrapperImpl;", "mdbWrapper", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoCacheWrapperImpl;", "databaseProvider", "Lcom/facebook/business/cloudbridge/infra/core/DatabaseProviders;", "provideTenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "Lcom/facebook/business/cloudbridge/config/access/tenant/TenantAccessDaoImpl;", "mdbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDaoImpl;", "provideTenantMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "Lcom/facebook/business/cloudbridge/config/access/inframigration/TenantMigrationConfigDbDaoImpl;", "provideUserDbDao", "Lcom/facebook/business/cloudbridge/dao/user/UserDbDao;", "Lcom/facebook/business/cloudbridge/config/access/user/UserAccessDaoImpl;", "provideUserMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/UserMigrationConfigDbDao;", "Lcom/facebook/business/cloudbridge/config/access/inframigration/UserMigrationConfigDbDaoImpl;", "provideWhatsAppCtwaClidDbDao", "Lcom/facebook/business/cloudbridge/dao/whatsapp/WhatsAppCtwaClidDbDao;", "Lcom/facebook/business/cloudbridge/config/access/whatsapp/WhatsAppCtwaClidDbDaoImpl;", "Companion", "signals.cloudbridge.v2.libs.db.cloudbridge-db-dao-module.jar-java17"})
public final class DbDaoModule {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Provides
    @Singleton
    @NotNull
    public final TenantDbDao provideTenantDbDao(@NotNull Provider<TenantAccessDaoImpl> accessDao, @NotNull Provider<TenantDbDaoImpl> mdbDao, @NotNull DatabaseProviders databaseProvider) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Intrinsics.checkNotNullParameter(mdbDao, (String)"mdbDao");
        Intrinsics.checkNotNullParameter((Object)databaseProvider, (String)"databaseProvider");
        return switch (WhenMappings.$EnumSwitchMapping$0[databaseProvider.ordinal()]) {
            case 1, 2 -> {
                Object v0 = accessDao.get();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"get(...)");
                yield (TenantDbDao)v0;
            }
            case 3 -> {
                Object v2 = mdbDao.get();
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"get(...)");
                yield (TenantDbDao)v2;
            }
            case 4 -> throw new Exception("Unable to connect to any database");
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    @Provides
    @Singleton
    @NotNull
    public final TenantDbDaoCacheWrapper provideTenantCacheWrapper(@NotNull Provider<TenantAccessDaoCacheWrapperImpl> accessWrapper, @NotNull Provider<TenantDbDaoCacheWrapperImpl> mdbWrapper, @NotNull DatabaseProviders databaseProvider, @NotNull ChangelogWatcher changelogWatcher, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter(accessWrapper, (String)"accessWrapper");
        Intrinsics.checkNotNullParameter(mdbWrapper, (String)"mdbWrapper");
        Intrinsics.checkNotNullParameter((Object)databaseProvider, (String)"databaseProvider");
        Intrinsics.checkNotNullParameter((Object)changelogWatcher, (String)"changelogWatcher");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        return switch (WhenMappings.$EnumSwitchMapping$0[databaseProvider.ordinal()]) {
            case 1, 2 -> {
                TenantAccessDaoCacheWrapperImpl wrapper = (TenantAccessDaoCacheWrapperImpl)accessWrapper.get();
                BuildersKt.launch$default((CoroutineScope)scopes.newScope("configObjectWatcher"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(changelogWatcher, wrapper, null){
                    int label;
                    final /* synthetic */ ChangelogWatcher $changelogWatcher;
                    final /* synthetic */ TenantAccessDaoCacheWrapperImpl $wrapper;
                    {
                        this.$changelogWatcher = $changelogWatcher;
                        this.$wrapper = $wrapper;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                this.label = 1;
                                Object object3 = this.$changelogWatcher.getChangelogFlow().collect(new FlowCollector(this.$wrapper){
                                    final /* synthetic */ TenantAccessDaoCacheWrapperImpl $wrapper;
                                    {
                                        this.$wrapper = $wrapper;
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    public final Object emit(ChangelogEntry var1_1, Continuation<? super Unit> $completion) {
                                        if (!($completion instanceof provideTenantCacheWrapper.emit.1)) ** GOTO lbl-1000
                                        var5_3 = $completion;
                                        if ((var5_3.label & -2147483648) != 0) {
                                            var5_3.label -= -2147483648;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            $continuation = new ContinuationImpl(this, $completion){
                                                /* synthetic */ Object result;
                                                final /* synthetic */ provideTenantCacheWrapper.1<T> this$0;
                                                int label;
                                                {
                                                    this.this$0 = this$0;
                                                    super($completion);
                                                }

                                                public final Object invokeSuspend(Object $result) {
                                                    this.result = $result;
                                                    this.label |= Integer.MIN_VALUE;
                                                    return this.this$0.emit(null, (Continuation<Unit>)((Continuation)this));
                                                }
                                            };
                                        }
                                        $result = $continuation.result;
                                        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch ($continuation.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result);
                                                $continuation.label = 1;
                                                v0 = this.$wrapper.applyChangelog(it.getChangingPk(), it.getChangingSk(), it.getNewValue(), (Continuation)$continuation);
                                                ** if (v0 != var6_5) goto lbl18
lbl17:
                                                // 1 sources

                                                return var6_5;
lbl18:
                                                // 1 sources

                                                ** GOTO lbl27
                                            }
                                            case 1: {
                                                try {
                                                    ResultKt.throwOnFailure((Object)$result);
                                                    v0 = $result;
                                                }
                                                catch (Exception e) {
                                                    DbDaoModule.access$getLogger$cp().error((Throwable)e, (Function0)provideTenantCacheWrapper.1.INSTANCE);
                                                }
lbl27:
                                                // 3 sources

                                                return Unit.INSTANCE;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                }, (Continuation)this);
                                if (object3 != object2) throw new KotlinNothingValueException();
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
                                throw new KotlinNothingValueException();
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null);
                TenantAccessDaoCacheWrapperImpl var6_7 = wrapper;
                Intrinsics.checkNotNull((Object)var6_7);
                yield (TenantDbDaoCacheWrapper)var6_7;
            }
            case 3 -> {
                Object v1 = mdbWrapper.get();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"get(...)");
                yield (TenantDbDaoCacheWrapper)v1;
            }
            case 4 -> throw new Exception("Unable to connect to any database");
            default -> throw new NoWhenBranchMatchedException();
        };
    }

    @Provides
    @Singleton
    @NotNull
    public final DataSetUsageDbDao provideDataSetUsageDbDao(@NotNull DataSetUsageAccessDaoImpl accessDao) {
        Intrinsics.checkNotNullParameter((Object)accessDao, (String)"accessDao");
        return (DataSetUsageDbDao)accessDao;
    }

    @Provides
    @Singleton
    @NotNull
    public final PartnerUsageDbDao providePartnerUsageDbDao(@NotNull PartnerUsageAccessDaoImpl accessDao) {
        Intrinsics.checkNotNullParameter((Object)accessDao, (String)"accessDao");
        return (PartnerUsageDbDao)accessDao;
    }

    @Provides
    @Singleton
    @NotNull
    public final DataSetHealthCheckDbDao provideDataSetHealthCheckDbDao(@NotNull DataSetHealthCheckAccessDaoImpl accessDao) {
        Intrinsics.checkNotNullParameter((Object)accessDao, (String)"accessDao");
        return (DataSetHealthCheckDbDao)accessDao;
    }

    @Provides
    @Singleton
    @NotNull
    public final PipelineHealthMetricsDbDao providePipelineHealthMetricsDbDao(@NotNull Provider<PipelineHealthMetricsDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (PipelineHealthMetricsDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final PipelineDbDao providePipelineDbDao(@NotNull Provider<PipelineAccessDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (PipelineDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final DataSourceDbDao provideDataSourceDbDao(@NotNull Provider<DataSourceAccessDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (DataSourceDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final DataDestinationDbDao provideDataDestinationDbDao(@NotNull Provider<DataDestinationDbDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (DataDestinationDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final InfraMigrationConfigDbDao provideInfraMigrationConfigDbDao(@NotNull Provider<InfraMigrationConfigDbDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (InfraMigrationConfigDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final TenantMigrationConfigDbDao provideTenantMigrationConfigDbDao(@NotNull Provider<TenantMigrationConfigDbDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (TenantMigrationConfigDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final DatasetMigrationConfigDbDao provideDatasetMigrationConfigDbDao(@NotNull Provider<DatasetMigrationConfigDbDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (DatasetMigrationConfigDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final UserMigrationConfigDbDao provideUserMigrationConfigDbDao(@NotNull Provider<UserMigrationConfigDbDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (UserMigrationConfigDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final UserDbDao provideUserDbDao(@NotNull Provider<UserAccessDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (UserDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final PartnerMigrationConfigDbDao providePartnerMigrationConfigDbDao(@NotNull Provider<PartnerMigrationConfigDbDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (PartnerMigrationConfigDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final ConfigImageDao provideConfigImageDao(@NotNull Provider<ConfigImageDaoImpl> provider, @NotNull CloudBridgeScopes scopes, @NotNull ChangelogWatcher changelogWatcher) {
        Intrinsics.checkNotNullParameter(provider, (String)"provider");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)changelogWatcher, (String)"changelogWatcher");
        ConfigImageDaoImpl configImageDao = (ConfigImageDaoImpl)provider.get();
        BuildersKt.launch$default((CoroutineScope)scopes.newScope("configObjectWatcher"), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(changelogWatcher, configImageDao, null){
            int label;
            final /* synthetic */ ChangelogWatcher $changelogWatcher;
            final /* synthetic */ ConfigImageDaoImpl $configImageDao;
            {
                this.$changelogWatcher = $changelogWatcher;
                this.$configImageDao = $configImageDao;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        this.label = 1;
                        Object object3 = this.$changelogWatcher.getChangelogFlow().collect(new FlowCollector(this.$configImageDao){
                            final /* synthetic */ ConfigImageDaoImpl $configImageDao;
                            {
                                this.$configImageDao = $configImageDao;
                            }

                            /*
                             * Unable to fully structure code
                             */
                            public final Object emit(ChangelogEntry var1_1, Continuation<? super Unit> $completion) {
                                if (!($completion instanceof provideConfigImageDao.emit.1)) ** GOTO lbl-1000
                                var5_3 = $completion;
                                if ((var5_3.label & -2147483648) != 0) {
                                    var5_3.label -= -2147483648;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    $continuation = new ContinuationImpl(this, $completion){
                                        /* synthetic */ Object result;
                                        final /* synthetic */ provideConfigImageDao.1<T> this$0;
                                        int label;
                                        {
                                            this.this$0 = this$0;
                                            super($completion);
                                        }

                                        public final Object invokeSuspend(Object $result) {
                                            this.result = $result;
                                            this.label |= Integer.MIN_VALUE;
                                            return this.this$0.emit(null, (Continuation<Unit>)((Continuation)this));
                                        }
                                    };
                                }
                                $result = $continuation.result;
                                var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch ($continuation.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        $continuation.label = 1;
                                        v0 = this.$configImageDao.applyConfigChange(it.getChangingPk(), it.getChangingSk(), it.getNewValue(), (Continuation)$continuation);
                                        ** if (v0 != var6_5) goto lbl18
lbl17:
                                        // 1 sources

                                        return var6_5;
lbl18:
                                        // 1 sources

                                        ** GOTO lbl27
                                    }
                                    case 1: {
                                        try {
                                            ResultKt.throwOnFailure((Object)$result);
                                            v0 = $result;
                                        }
                                        catch (Exception e) {
                                            DbDaoModule.access$getLogger$cp().error((Throwable)e, (Function0)provideConfigImageDao.1.INSTANCE);
                                        }
lbl27:
                                        // 3 sources

                                        return Unit.INSTANCE;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }, (Continuation)this);
                        if (object3 != object2) throw new KotlinNothingValueException();
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        throw new KotlinNothingValueException();
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        Intrinsics.checkNotNull((Object)configImageDao);
        return (ConfigImageDao)configImageDao;
    }

    @Provides
    @Singleton
    @NotNull
    public final MetricsDbDao provideMetricsDbDao(@NotNull Provider<MetricsDaoImpl> metricsDbDao) {
        Intrinsics.checkNotNullParameter(metricsDbDao, (String)"metricsDbDao");
        Object object = metricsDbDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (MetricsDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final WhatsAppCtwaClidDbDao provideWhatsAppCtwaClidDbDao(@NotNull Provider<WhatsAppCtwaClidDbDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (WhatsAppCtwaClidDbDao)object;
    }

    @Provides
    @Singleton
    @NotNull
    public final CustomEventMappingDbDao provideCustomMappingDbDao(@NotNull Provider<CustomEventMappingDaoImpl> accessDao) {
        Intrinsics.checkNotNullParameter(accessDao, (String)"accessDao");
        Object object = accessDao.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CustomEventMappingDbDao)object;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/DbDaoModule$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.db.cloudbridge-db-dao-module.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DatabaseProviders.values().length];
            try {
                nArray[DatabaseProviders.DYNAMO_DB.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DatabaseProviders.FIRESTORE_DB.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DatabaseProviders.MARIA_DB.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DatabaseProviders.PROVIDER_NOT_AVAILABLE.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

