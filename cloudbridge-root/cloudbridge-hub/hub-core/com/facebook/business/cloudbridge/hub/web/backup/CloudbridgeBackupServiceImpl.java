/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup;

import com.facebook.business.cloudbridge.commons.automaticbackup.BackupStorageProvider;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupServiceImplKt;
import com.facebook.business.cloudbridge.hub.web.backup.RestoreResult;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.storage.CloudbridgeBackupStorageProvider;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData;
import java.security.Key;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Base64;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0010H\u0002J\u001e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0015\u001a\u00020\u0010H\u0096@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u0019H\u0096@\u00a2\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupService;", "cloudbridgeBackupStorageProvider", "Lcom/facebook/business/cloudbridge/hub/web/backup/storage/CloudbridgeBackupStorageProvider;", "backupEncryptionService", "Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;", "infraMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;", "infraMigrationBackupService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/hub/web/backup/storage/CloudbridgeBackupStorageProvider;Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "cloudStorageBackup", "", "backupData", "", "backupFileIndex", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBackupFileIndex", "localStorageBackup", "performBackup", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreBackup", "Lcom/facebook/business/cloudbridge/hub/web/backup/RestoreResult;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudbridgeBackupServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudbridgeBackupServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupServiceImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class CloudbridgeBackupServiceImpl
implements CloudbridgeBackupService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudbridgeBackupStorageProvider cloudbridgeBackupStorageProvider;
    @NotNull
    private final BackupEncryptionService backupEncryptionService;
    @NotNull
    private final InfraMigrationService infraMigrationService;
    @NotNull
    private final InfraMigrationBackupService infraMigrationBackupService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    private static final int MAX_BACKUPS = 60;

    @Inject
    public CloudbridgeBackupServiceImpl(@NotNull CloudbridgeBackupStorageProvider cloudbridgeBackupStorageProvider, @NotNull BackupEncryptionService backupEncryptionService, @NotNull InfraMigrationService infraMigrationService, @NotNull InfraMigrationBackupService infraMigrationBackupService, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)cloudbridgeBackupStorageProvider, (String)"cloudbridgeBackupStorageProvider");
        Intrinsics.checkNotNullParameter((Object)backupEncryptionService, (String)"backupEncryptionService");
        Intrinsics.checkNotNullParameter((Object)infraMigrationService, (String)"infraMigrationService");
        Intrinsics.checkNotNullParameter((Object)infraMigrationBackupService, (String)"infraMigrationBackupService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.cloudbridgeBackupStorageProvider = cloudbridgeBackupStorageProvider;
        this.backupEncryptionService = backupEncryptionService;
        this.infraMigrationService = infraMigrationService;
        this.infraMigrationBackupService = infraMigrationBackupService;
        this.clusterMetadata = clusterMetadata;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object performBackup(@NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof performBackup.1)) ** GOTO lbl-1000
        var6_2 = $completion;
        if ((var6_2.label & -2147483648) != 0) {
            var6_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.performBackup((Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.infraMigrationBackupService.getCurrentSystemBackup((Continuation<? super BackupData>)$continuation);
                if (v0 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CloudbridgeBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                backupData = (BackupData)v0;
                $continuation.L$0 = this;
                $continuation.label = 2;
                v1 = this.backupEncryptionService.encryptBackup(backupData, (Continuation<? super String>)$continuation);
                if (v1 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl33
            }
            case 2: {
                this = (CloudbridgeBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                encryptedBackupData = (String)v1;
                backupFileIndex = this.getBackupFileIndex();
                $continuation.L$0 = this;
                $continuation.L$1 = encryptedBackupData;
                $continuation.L$2 = backupFileIndex;
                $continuation.label = 3;
                v2 = this.localStorageBackup(encryptedBackupData, backupFileIndex, (Continuation<? super Unit>)$continuation);
                if (v2 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl49
            }
            case 3: {
                backupFileIndex = (String)$continuation.L$2;
                encryptedBackupData = (String)$continuation.L$1;
                this = (CloudbridgeBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl49:
                // 2 sources

                $continuation.L$0 = encryptedBackupData;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v3 = this.cloudStorageBackup(encryptedBackupData, backupFileIndex, (Continuation<? super Unit>)$continuation);
                if (v3 == var7_4) {
                    return var7_4;
                }
                ** GOTO lbl61
            }
            case 4: {
                encryptedBackupData = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl61:
                // 2 sources

                return encryptedBackupData;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object restoreBackup(@NotNull BackupData var1_1, @NotNull Continuation<? super RestoreResult> $completion) {
        if (!($completion instanceof restoreBackup.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.restoreBackup(null, (Continuation<? super RestoreResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = backupData;
                $continuation.label = 1;
                v0 = this.infraMigrationBackupService.validateBackupData(backupData, (Continuation<? super Boolean>)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                backupData = (BackupData)$continuation.L$1;
                this = (CloudbridgeBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if (!((Boolean)v0).booleanValue()) {
                    throw new IllegalArgumentException("Restoring backup not supported for cluster " + this.clusterMetadata.getClusterType() + ". Please use Migration feature.");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.infraMigrationBackupService.saveBackup(backupData, (Continuation<? super String>)$continuation);
                if (v1 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl37
            }
            case 2: {
                this = (CloudbridgeBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                migrationId = (String)v1;
                BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getIO())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, migrationId, null){
                    int label;
                    final /* synthetic */ CloudbridgeBackupServiceImpl this$0;
                    final /* synthetic */ String $migrationId;
                    {
                        this.this$0 = $receiver;
                        this.$migrationId = $migrationId;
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
                                Object object3 = CloudbridgeBackupServiceImpl.access$getInfraMigrationService$p(this.this$0).migrateInstance(this.$migrationId, (Continuation<? super Unit>)((Continuation)this));
                                if (object3 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
                                return Unit.INSTANCE;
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
                return new RestoreResult(migrationId);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object localStorageBackup(String var1_1, String var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof localStorageBackup.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CloudbridgeBackupServiceImpl.access$localStorageBackup(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                backupFileName = "capig-backup-" + backupFileIndex + ".txt";
                $continuation.L$0 = this;
                $continuation.L$1 = backupData;
                $continuation.L$2 = backupFileIndex;
                $continuation.L$3 = backupFileName;
                $continuation.label = 1;
                v0 = this.cloudbridgeBackupStorageProvider.getLocalStorageProvider((Continuation<? super BackupStorageProvider>)$continuation);
                if (v0 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl29
            }
            case 1: {
                backupFileName = (String)$continuation.L$3;
                backupFileIndex = (String)$continuation.L$2;
                backupData = (String)$continuation.L$1;
                this = (CloudbridgeBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                localStorageProvider = (BackupStorageProvider)v0;
                localStorageProvider.save((String)backupFileName, var1_1);
                var8_9 = Base64.getEncoder();
                $continuation.L$0 = backupFileIndex;
                $continuation.L$1 = localStorageProvider;
                $continuation.L$2 = var8_9;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.backupEncryptionService.getEncryptionKey((Continuation<? super Key>)$continuation);
                if (v1 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl47
            }
            case 2: {
                var8_9 = (Base64.Encoder)$continuation.L$2;
                localStorageProvider = (BackupStorageProvider)$continuation.L$1;
                backupFileIndex = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl47:
                // 2 sources

                restoreKey = var8_9.encodeToString(((Key)v1).getEncoded());
                restoreKeyFileName = "capig-restore-key-" + backupFileIndex + ".txt";
                Intrinsics.checkNotNull((Object)restoreKey);
                localStorageProvider.save(restoreKeyFileName, restoreKey);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object cloudStorageBackup(String var1_1, String var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof cloudStorageBackup.1)) ** GOTO lbl-1000
        var14_4 = $completion;
        if ((var14_4.label & -2147483648) != 0) {
            var14_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ CloudbridgeBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CloudbridgeBackupServiceImpl.access$cloudStorageBackup(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this;
                $this$cloudStorageBackup_u24lambda_u241 = var4_7;
                $i$a$-runCatching-CloudbridgeBackupServiceImpl$cloudStorageBackup$2 = false;
                backupFileName = "capig-backup-" + (String)backupFileIndex + ".txt";
                restoreKeyFileName = "capig-restore-key-" + (String)backupFileIndex + ".txt";
                var9_15 = Base64.getEncoder();
                $continuation.L$0 = backupData;
                $continuation.L$1 = $this$cloudStorageBackup_u24lambda_u241;
                $continuation.L$2 = backupFileName;
                $continuation.L$3 = restoreKeyFileName;
                $continuation.L$4 = var9_15;
                $continuation.label = 1;
                v0 = $this$cloudStorageBackup_u24lambda_u241.backupEncryptionService.getEncryptionKey((Continuation<? super Key>)$continuation);
                ** if (v0 != var15_6) goto lbl30
lbl29:
                // 1 sources

                return var15_6;
lbl30:
                // 1 sources

                ** GOTO lbl42
            }
            case 1: {
                $i$a$-runCatching-CloudbridgeBackupServiceImpl$cloudStorageBackup$2 = false;
                var9_15 = (Base64.Encoder)$continuation.L$4;
                restoreKeyFileName = (String)$continuation.L$3;
                backupFileName = (String)$continuation.L$2;
                $this$cloudStorageBackup_u24lambda_u241 = (CloudbridgeBackupServiceImpl)$continuation.L$1;
                backupData = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl42:
                // 2 sources

                restoreKey = var9_15.encodeToString(((Key)v0).getEncoded());
                $continuation.L$0 = backupData;
                $continuation.L$1 = backupFileName;
                $continuation.L$2 = restoreKeyFileName;
                $continuation.L$3 = restoreKey;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v1 = $this$cloudStorageBackup_u24lambda_u241.cloudbridgeBackupStorageProvider.getBackupStorageProvider((Continuation<? super BackupStorageProvider>)$continuation);
                ** if (v1 != var15_6) goto lbl52
lbl51:
                // 1 sources

                return var15_6;
lbl52:
                // 1 sources

                ** GOTO lbl63
            }
            case 2: {
                $i$a$-runCatching-CloudbridgeBackupServiceImpl$cloudStorageBackup$2 = false;
                restoreKey = (String)$continuation.L$3;
                restoreKeyFileName = (String)$continuation.L$2;
                backupFileName = (String)$continuation.L$1;
                backupData = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl63:
                    // 2 sources

                    v2 = (BackupStorageProvider)v1;
                    if (v2 != null) {
                        it = v2;
                        $i$a$-let-CloudbridgeBackupServiceImpl$cloudStorageBackup$2$1 = false;
                        it.save((String)backupFileName, backupData);
                        Intrinsics.checkNotNull((Object)restoreKey);
                        it.save((String)restoreKeyFileName, restoreKey);
                        v3 = Unit.INSTANCE;
                    } else {
                        v3 = null;
                    }
                    var5_8 = Result.constructor-impl(v3);
                }
                catch (Throwable $i$a$-runCatching-CloudbridgeBackupServiceImpl$cloudStorageBackup$2) {
                    var5_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-CloudbridgeBackupServiceImpl$cloudStorageBackup$2));
                }
                var4_7 = var5_8;
                v4 = Result.exceptionOrNull-impl((Object)var4_7);
                if (v4 != null) {
                    it = var5_8 = v4;
                    $i$a$-onFailure-CloudbridgeBackupServiceImpl$cloudStorageBackup$3 = false;
                    CloudbridgeBackupServiceImplKt.access$getLogger$p().warn((Throwable)it, (Function0)new Function0<Object>((Throwable)it){
                        final /* synthetic */ Throwable $it;
                        {
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Error while storing in cloud - " + this.$it.getMessage();
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String getBackupFileIndex() {
        long halfDaysSinceEpoch = LocalDateTime.now().toEpochSecond(ZoneOffset.UTC) / (Duration.ofDays(1L).getSeconds() / (long)2);
        long backupCycleNumber = halfDaysSinceEpoch % (long)60;
        return String.valueOf(backupCycleNumber);
    }

    public static final /* synthetic */ InfraMigrationService access$getInfraMigrationService$p(CloudbridgeBackupServiceImpl $this) {
        return $this.infraMigrationService;
    }

    public static final /* synthetic */ Object access$localStorageBackup(CloudbridgeBackupServiceImpl $this, String backupData, String backupFileIndex, Continuation $completion) {
        return $this.localStorageBackup(backupData, backupFileIndex, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$cloudStorageBackup(CloudbridgeBackupServiceImpl $this, String backupData, String backupFileIndex, Continuation $completion) {
        return $this.cloudStorageBackup(backupData, backupFileIndex, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupServiceImpl$Companion;", "", "()V", "MAX_BACKUPS", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

