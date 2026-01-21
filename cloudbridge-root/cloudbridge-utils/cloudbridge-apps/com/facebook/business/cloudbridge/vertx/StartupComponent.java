/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.DynamoDBLimitService
 *  com.facebook.business.cloudbridge.DynamoDBModule
 *  com.facebook.business.cloudbridge.FirestoreDBModule
 *  com.facebook.business.cloudbridge.SessionFactoryModule
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository
 *  com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.impl.ClusterDataServiceModule
 *  com.facebook.business.cloudbridge.lock.LockService
 *  com.facebook.business.cloudbridge.lock.LockServiceModule
 *  dagger.Component
 *  dagger.Component$Builder
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  org.hibernate.SessionFactory
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.DynamoDBLimitService;
import com.facebook.business.cloudbridge.DynamoDBModule;
import com.facebook.business.cloudbridge.FirestoreDBModule;
import com.facebook.business.cloudbridge.SessionFactoryModule;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository;
import com.facebook.business.cloudbridge.config.module.ConfigRepositoryModule;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ConfigDaoSettings;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterDataServiceModule;
import com.facebook.business.cloudbridge.lock.LockService;
import com.facebook.business.cloudbridge.lock.LockServiceModule;
import com.facebook.business.cloudbridge.vertx.StartupEnvironmentService;
import com.facebook.business.cloudbridge.vertx.StartupSupportModule;
import dagger.Component;
import java.time.Clock;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.hibernate.SessionFactory;
import org.jetbrains.annotations.NotNull;

@Singleton
@Component(modules={StartupSupportModule.class, ConfigRepositoryModule.class, SessionFactoryModule.class, DynamoDBModule.class, FirestoreDBModule.class, LockServiceModule.class, ClusterDataServiceModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0016J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/vertx/StartupComponent;", "", "clock", "Ljava/time/Clock;", "clusterDataService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterDataService;", "configDaoSettings", "Lcom/facebook/business/cloudbridge/infra/core/ConfigDaoSettings;", "configRepository", "Lcom/facebook/business/cloudbridge/config/access/ConfigRepository;", "databaseProvider", "Lcom/facebook/business/cloudbridge/infra/core/DatabaseProviders;", "dynamoDBLimitService", "Lcom/facebook/business/cloudbridge/DynamoDBLimitService;", "lockService", "Lcom/facebook/business/cloudbridge/lock/LockService;", "paginatedConfigRepository", "Lcom/facebook/business/cloudbridge/config/access/PaginatedConfigRepository;", "sessionFactory", "Lorg/hibernate/SessionFactory;", "startupEnvironment", "Lcom/facebook/business/cloudbridge/vertx/StartupEnvironmentService;", "Builder", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
public interface StartupComponent {
    @NotNull
    public Clock clock();

    @NotNull
    public ConfigDaoSettings configDaoSettings();

    @NotNull
    public SessionFactory sessionFactory();

    @NotNull
    public ConfigRepository configRepository();

    @NotNull
    public LockService lockService();

    @NotNull
    public DynamoDBLimitService dynamoDBLimitService();

    @NotNull
    public ClusterDataService clusterDataService();

    @NotNull
    public StartupEnvironmentService startupEnvironment();

    @NotNull
    public DatabaseProviders databaseProvider();

    @NotNull
    public PaginatedConfigRepository paginatedConfigRepository();

    @Component.Builder
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/vertx/StartupComponent$Builder;", "", "build", "Lcom/facebook/business/cloudbridge/vertx/StartupComponent;", "supportModule", "module", "Lcom/facebook/business/cloudbridge/vertx/StartupSupportModule;", "signals.cloudbridge.cloudbridge-root.cloudbridge-utils.cloudbridge-apps.jar-java17"})
    public static interface Builder {
        @NotNull
        public Builder supportModule(@NotNull StartupSupportModule var1);

        @NotNull
        public StartupComponent build();
    }
}

