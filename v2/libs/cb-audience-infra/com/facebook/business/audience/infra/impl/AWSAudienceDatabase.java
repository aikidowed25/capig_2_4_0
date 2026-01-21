/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.db.Connection
 *  com.facebook.business.audience.infra.db.DbException
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  software.amazon.awssdk.auth.credentials.AwsCredentialsProvider
 *  software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider
 *  software.amazon.awssdk.regions.Region
 *  software.amazon.awssdk.services.athena.AthenaClient
 *  software.amazon.awssdk.services.athena.AthenaClientBuilder
 *  software.amazon.awssdk.services.athena.model.Database
 *  software.amazon.awssdk.services.athena.model.GetDatabaseRequest
 *  software.amazon.awssdk.services.athena.model.GetDatabaseResponse
 *  software.amazon.awssdk.services.athena.model.GetWorkGroupRequest
 *  software.amazon.awssdk.services.athena.model.GetWorkGroupResponse
 *  software.amazon.awssdk.services.athena.model.WorkGroup
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.db.Connection;
import com.facebook.business.audience.infra.db.DbException;
import com.facebook.business.audience.infra.db.impl.AthenaConnection;
import com.facebook.business.audience.infra.impl.AWSAudienceDatabase;
import com.facebook.business.audience.infra.impl.AWSCloudResourcesInfo;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.athena.AthenaClient;
import software.amazon.awssdk.services.athena.AthenaClientBuilder;
import software.amazon.awssdk.services.athena.model.Database;
import software.amazon.awssdk.services.athena.model.GetDatabaseRequest;
import software.amazon.awssdk.services.athena.model.GetDatabaseResponse;
import software.amazon.awssdk.services.athena.model.GetWorkGroupRequest;
import software.amazon.awssdk.services.athena.model.GetWorkGroupResponse;
import software.amazon.awssdk.services.athena.model.WorkGroup;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 !2\u00020\u0001:\u0001!B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0019\u001a\u00020\u001aH\u0096@\u00a2\u0006\u0002\u0010\u001bJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001e\u001a\u00020\u001dH\u0002J\u000e\u0010\u001f\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u0010\u001bR\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00158FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006\""}, d2={"Lcom/facebook/business/audience/infra/impl/AWSAudienceDatabase;", "Lcom/facebook/business/audience/infra/AudienceDatabase;", "cloudResourcesInfo", "Lcom/facebook/business/audience/infra/impl/AWSCloudResourcesInfo;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/audience/infra/impl/AWSCloudResourcesInfo;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "athenaClient", "Lsoftware/amazon/awssdk/services/athena/AthenaClient;", "getAthenaClient", "()Lsoftware/amazon/awssdk/services/athena/AthenaClient;", "athenaClient$delegate", "Lkotlin/Lazy;", "getCloudResourcesInfo", "()Lcom/facebook/business/audience/infra/impl/AWSCloudResourcesInfo;", "database", "Lsoftware/amazon/awssdk/services/athena/model/Database;", "getDatabase", "()Lsoftware/amazon/awssdk/services/athena/model/Database;", "database$delegate", "workgroup", "Lsoftware/amazon/awssdk/services/athena/model/WorkGroup;", "getWorkgroup", "()Lsoftware/amazon/awssdk/services/athena/model/WorkGroup;", "workgroup$delegate", "connect", "Lcom/facebook/business/audience/infra/db/Connection;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "databaseName", "", "workgroupName", "hasDatabase", "", "Companion", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
public final class AWSAudienceDatabase
implements AudienceDatabase {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final AWSCloudResourcesInfo cloudResourcesInfo;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final Lazy athenaClient$delegate;
    @NotNull
    private final Lazy database$delegate;
    @NotNull
    private final Lazy workgroup$delegate;
    @NotNull
    private static final String CATALOG_NAME = "AwsDataCatalog";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public AWSAudienceDatabase(@NotNull AWSCloudResourcesInfo cloudResourcesInfo, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)cloudResourcesInfo, (String)"cloudResourcesInfo");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.cloudResourcesInfo = cloudResourcesInfo;
        this.clusterMetadata = clusterMetadata;
        this.athenaClient$delegate = LazyKt.lazy((Function0)((Function0)new Function0<AthenaClient>(this){
            final /* synthetic */ AWSAudienceDatabase this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final AthenaClient invoke() {
                return (AthenaClient)((AthenaClientBuilder)((AthenaClientBuilder)AthenaClient.builder().region(Region.of((String)AWSAudienceDatabase.access$getClusterMetadata$p(this.this$0).getClusterRegion()))).credentialsProvider((AwsCredentialsProvider)DefaultCredentialsProvider.create())).build();
            }
        }));
        this.database$delegate = LazyKt.lazy((Function0)((Function0)new Function0<Database>(this){
            final /* synthetic */ AWSAudienceDatabase this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final Database invoke() {
                String databaseName = this.this$0.getCloudResourcesInfo().getDatabaseName();
                return AWSAudienceDatabase.access$getDatabase(this.this$0, databaseName);
            }
        }));
        this.workgroup$delegate = LazyKt.lazy((Function0)((Function0)new Function0<WorkGroup>(this){
            final /* synthetic */ AWSAudienceDatabase this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final WorkGroup invoke() {
                String workgroupName = this.this$0.getCloudResourcesInfo().getWorkgroupName();
                return AWSAudienceDatabase.access$getWorkgroup(this.this$0, workgroupName);
            }
        }));
    }

    @NotNull
    public final AWSCloudResourcesInfo getCloudResourcesInfo() {
        return this.cloudResourcesInfo;
    }

    private final AthenaClient getAthenaClient() {
        Lazy lazy = this.athenaClient$delegate;
        Object object = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"getValue(...)");
        return (AthenaClient)object;
    }

    @Nullable
    public final Database getDatabase() {
        Lazy lazy = this.database$delegate;
        return (Database)lazy.getValue();
    }

    @Nullable
    public final WorkGroup getWorkgroup() {
        Lazy lazy = this.workgroup$delegate;
        return (WorkGroup)lazy.getValue();
    }

    @Nullable
    public Object connect(@NotNull Continuation<? super Connection> $completion) {
        if (this.getDatabase() == null) {
            throw new DbException("Database " + this.cloudResourcesInfo.getDatabaseName() + " does not exist", null, 2, null);
        }
        if (this.getWorkgroup() == null) {
            throw new DbException("Workgroup " + this.cloudResourcesInfo.getWorkgroupName() + " does not exist", null, 2, null);
        }
        return new AthenaConnection(this, this.clusterMetadata);
    }

    @Nullable
    public Object hasDatabase(@NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((this.getDatabase() != null && this.getWorkgroup() != null ? 1 : 0) != 0);
    }

    private final Database getDatabase(String databaseName) {
        Object object;
        Object $this$getDatabase_u24lambda_u240;
        logger.info((Function0)new Function0<Object>(databaseName){
            final /* synthetic */ String $databaseName;
            {
                this.$databaseName = $databaseName;
                super(0);
            }

            public final Object invoke() {
                return "getting audience database " + this.$databaseName;
            }
        });
        Object object2 = this;
        try {
            $this$getDatabase_u24lambda_u240 = object2;
            boolean bl = false;
            GetDatabaseRequest request = (GetDatabaseRequest)GetDatabaseRequest.builder().catalogName(CATALOG_NAME).databaseName(databaseName).build();
            GetDatabaseResponse response = super.getAthenaClient().getDatabase(request);
            $this$getDatabase_u24lambda_u240 = Result.constructor-impl((Object)response.database());
        }
        catch (Throwable bl) {
            $this$getDatabase_u24lambda_u240 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$getDatabase_u24lambda_u240;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable ex = throwable;
            boolean bl = false;
            logger.warn((Function0)new Function0<Object>(databaseName, ex){
                final /* synthetic */ String $databaseName;
                final /* synthetic */ Throwable $ex;
                {
                    this.$databaseName = $databaseName;
                    this.$ex = $ex;
                    super(0);
                }

                public final Object invoke() {
                    return "failed to get audience database " + this.$databaseName + ": " + this.$ex.getMessage();
                }
            });
            object = null;
        }
        return (Database)object;
    }

    private final WorkGroup getWorkgroup(String workgroupName) {
        Object object;
        Object $this$getWorkgroup_u24lambda_u242;
        logger.info((Function0)new Function0<Object>(workgroupName){
            final /* synthetic */ String $workgroupName;
            {
                this.$workgroupName = $workgroupName;
                super(0);
            }

            public final Object invoke() {
                return "getting workgroup " + this.$workgroupName;
            }
        });
        Object object2 = this;
        try {
            $this$getWorkgroup_u24lambda_u242 = object2;
            boolean bl = false;
            GetWorkGroupRequest request = (GetWorkGroupRequest)GetWorkGroupRequest.builder().workGroup(workgroupName).build();
            GetWorkGroupResponse response = super.getAthenaClient().getWorkGroup(request);
            $this$getWorkgroup_u24lambda_u242 = Result.constructor-impl((Object)response.workGroup());
        }
        catch (Throwable bl) {
            $this$getWorkgroup_u24lambda_u242 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl));
        }
        object2 = $this$getWorkgroup_u24lambda_u242;
        Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
        if (throwable == null) {
            object = object2;
        } else {
            Throwable ex = throwable;
            boolean bl = false;
            logger.warn((Function0)new Function0<Object>(workgroupName, ex){
                final /* synthetic */ String $workgroupName;
                final /* synthetic */ Throwable $ex;
                {
                    this.$workgroupName = $workgroupName;
                    this.$ex = $ex;
                    super(0);
                }

                public final Object invoke() {
                    return "failed to get workgroup " + this.$workgroupName + ": " + this.$ex.getMessage();
                }
            });
            object = null;
        }
        return (WorkGroup)object;
    }

    public static final /* synthetic */ ClusterMetadata access$getClusterMetadata$p(AWSAudienceDatabase $this) {
        return $this.clusterMetadata;
    }

    public static final /* synthetic */ Database access$getDatabase(AWSAudienceDatabase $this, String databaseName) {
        return $this.getDatabase(databaseName);
    }

    public static final /* synthetic */ WorkGroup access$getWorkgroup(AWSAudienceDatabase $this, String workgroupName) {
        return $this.getWorkgroup(workgroupName);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/audience/infra/impl/AWSAudienceDatabase$Companion;", "", "()V", "CATALOG_NAME", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

