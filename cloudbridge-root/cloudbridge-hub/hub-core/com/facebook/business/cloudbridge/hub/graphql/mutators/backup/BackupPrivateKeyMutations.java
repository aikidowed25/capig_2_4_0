/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.backup;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.data.backup.BackupPrivateKeyStatusDTO;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.security.Key;
import java.util.Base64;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/mutators/backup/BackupPrivateKeyMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "backupEncryptionService", "Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;)V", "refresh", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/backup/BackupPrivateKeyStatusDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class BackupPrivateKeyMutations {
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final BackupEncryptionService backupEncryptionService;

    @Inject
    public BackupPrivateKeyMutations(@NotNull CloudBridgeScopes scopes, @NotNull BackupEncryptionService backupEncryptionService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)backupEncryptionService, (String)"backupEncryptionService");
        this.scopes = scopes;
        this.backupEncryptionService = backupEncryptionService;
    }

    @NotNull
    public final DataFetcher<CompletionStage<BackupPrivateKeyStatusDTO>> refresh() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super BackupPrivateKeyStatusDTO>, Object>(this, null){
            Object L$0;
            int label;
            final /* synthetic */ BackupPrivateKeyMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = BackupPrivateKeyMutations.access$getBackupEncryptionService$p(this.this$0).createEncryptionSecret((Continuation<? super Unit>)((Continuation)this));
                        if (v0 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        var3_3 = Base64.getEncoder();
                        this.L$0 = var3_3;
                        this.label = 2;
                        v1 = BackupPrivateKeyMutations.access$getBackupEncryptionService$p(this.this$0).getEncryptionKey((Continuation<? super Key>)((Continuation)this));
                        if (v1 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl24
                    }
                    case 2: {
                        var3_3 = (Base64.Encoder)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl24:
                        // 2 sources

                        key = var3_3.encodeToString(((Key)v1).getEncoded());
                        Intrinsics.checkNotNull((Object)key);
                        return new BackupPrivateKeyStatusDTO("BackupPrivateKeyStatus", key);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super BackupPrivateKeyStatusDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static final /* synthetic */ BackupEncryptionService access$getBackupEncryptionService$p(BackupPrivateKeyMutations $this) {
        return $this.backupEncryptionService;
    }
}

