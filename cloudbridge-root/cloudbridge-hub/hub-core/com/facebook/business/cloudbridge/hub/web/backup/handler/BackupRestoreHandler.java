/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.json.DecodeException
 *  io.vertx.core.json.Json
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.FileUpload
 *  io.vertx.ext.web.RoutingContext
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.backup.handler;

import com.facebook.business.capig.common.vertx.AbstractCoroutineRouteHandler;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.RestoreResult;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.handler.BackupRestoreHandler;
import com.facebook.business.cloudbridge.hub.web.backup.handler.BackupRestoreHandlerKt;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.json.DecodeException;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.FileUpload;
import io.vertx.ext.web.RoutingContext;
import java.io.FileInputStream;
import java.util.Base64;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0094@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/handler/BackupRestoreHandler;", "Lcom/facebook/business/capig/common/vertx/AbstractCoroutineRouteHandler;", "cloudBridgeBackupService", "Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupService;", "backupEncryptionService", "Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;", "infraMigrationBackupService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;", "(Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupService;Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;)V", "handleCoro", "", "ctx", "Lio/vertx/ext/web/RoutingContext;", "(Lio/vertx/ext/web/RoutingContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class BackupRestoreHandler
extends AbstractCoroutineRouteHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudbridgeBackupService cloudBridgeBackupService;
    @NotNull
    private final BackupEncryptionService backupEncryptionService;
    @NotNull
    private final InfraMigrationBackupService infraMigrationBackupService;
    @NotNull
    public static final String REQUEST_ATTR_PRIVATE_KEY = "private-key";

    @Inject
    public BackupRestoreHandler(@NotNull CloudbridgeBackupService cloudBridgeBackupService, @NotNull BackupEncryptionService backupEncryptionService, @NotNull InfraMigrationBackupService infraMigrationBackupService) {
        Intrinsics.checkNotNullParameter((Object)cloudBridgeBackupService, (String)"cloudBridgeBackupService");
        Intrinsics.checkNotNullParameter((Object)backupEncryptionService, (String)"backupEncryptionService");
        Intrinsics.checkNotNullParameter((Object)infraMigrationBackupService, (String)"infraMigrationBackupService");
        this.cloudBridgeBackupService = cloudBridgeBackupService;
        this.backupEncryptionService = backupEncryptionService;
        this.infraMigrationBackupService = infraMigrationBackupService;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object handleCoro(@NotNull RoutingContext var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleCoro.1)) ** GOTO lbl-1000
        var11_3 = $completion;
        if ((var11_3.label & -2147483648) != 0) {
            var11_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ BackupRestoreHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.handleCoro(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = ctx.fileUploads();
                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"fileUploads(...)");
                fileUpload = (FileUpload)CollectionsKt.first((List)v0);
                fileInputStream = new FileInputStream(fileUpload.uploadedFileName());
                key = Base64.getDecoder().decode(ctx.request().formAttributes().get("private-key"));
                v1 = fileInputStream;
                Intrinsics.checkNotNull((Object)key);
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.label = 1;
                v2 = this.backupEncryptionService.decryptBackupToByteArray(v1, key, (Continuation<? super byte[]>)$continuation);
                ** if (v2 != var12_5) goto lbl27
lbl26:
                // 1 sources

                return var12_5;
lbl27:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                ctx = (RoutingContext)$continuation.L$1;
                this = (BackupRestoreHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl35:
                // 2 sources

                bytes = (byte[])v2;
                $continuation.L$0 = this;
                $continuation.L$1 = ctx;
                $continuation.label = 2;
                v3 = this.infraMigrationBackupService.decryptBackup(bytes, (Continuation<? super BackupData>)$continuation);
                ** if (v3 != var12_5) goto lbl42
lbl41:
                // 1 sources

                return var12_5;
lbl42:
                // 1 sources

                ** GOTO lbl50
            }
            case 2: {
                ctx = (RoutingContext)$continuation.L$1;
                this = (BackupRestoreHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl50:
                // 2 sources

                backupData = (BackupData)v3;
                $continuation.L$0 = ctx;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v4 = this.cloudBridgeBackupService.restoreBackup(backupData, (Continuation<? super RestoreResult>)$continuation);
                ** if (v4 != var12_5) goto lbl57
lbl56:
                // 1 sources

                return var12_5;
lbl57:
                // 1 sources

                ** GOTO lbl64
            }
            case 3: {
                ctx = (RoutingContext)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl64:
                    // 2 sources

                    backupResult = (RestoreResult)v4;
                    message = JsonObject.mapFrom((Object)backupResult);
                    ctx.response().end(Json.encodePrettily((Object)message));
                }
                catch (BadPaddingException e) {
                    BackupRestoreHandlerKt.access$getLogger$p().error((Throwable)e, (Function0)handleCoro.2.INSTANCE);
                    ctx.fail(HttpResponseStatus.BAD_REQUEST.code());
                }
                catch (IllegalArgumentException e) {
                    BackupRestoreHandlerKt.access$getLogger$p().error((Throwable)e, (Function0)handleCoro.3.INSTANCE);
                    ctx.response().setStatusCode(HttpResponseStatus.UNPROCESSABLE_ENTITY.code()).end("Backup data is not able to be deserialized");
                }
                catch (DecodeException e) {
                    BackupRestoreHandlerKt.access$getLogger$p().error((Throwable)e, (Function0)handleCoro.4.INSTANCE);
                    ctx.response().setStatusCode(HttpResponseStatus.UNPROCESSABLE_ENTITY.code()).end("Backup data is not able to be deserialized");
                }
                catch (Exception e) {
                    BackupRestoreHandlerKt.access$getLogger$p().error((Throwable)e, (Function0)handleCoro.5.INSTANCE);
                    ctx.fail(HttpResponseStatus.INTERNAL_SERVER_ERROR.code());
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/handler/BackupRestoreHandler$Companion;", "", "()V", "REQUEST_ATTR_PRIVATE_KEY", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

