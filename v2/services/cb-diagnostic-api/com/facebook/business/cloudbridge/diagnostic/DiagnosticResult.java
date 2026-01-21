/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.diagnostic;

import com.facebook.business.cloudbridge.diagnostic.DiagnosticResultStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSeverity;
import com.facebook.business.cloudbridge.storage.config.dataobjects.NotificationSubjectType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResult;", "", "name", "", "subjectId", "subjectType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "severity", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "status", "Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;)V", "getName", "()Ljava/lang/String;", "getSeverity", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSeverity;", "getStatus", "()Lcom/facebook/business/cloudbridge/diagnostic/DiagnosticResultStatus;", "getSubjectId", "getSubjectType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/NotificationSubjectType;", "signals.cloudbridge.v2.services.cb-diagnostic-api.jar-java17"})
public class DiagnosticResult {
    @NotNull
    private final String name;
    @NotNull
    private final String subjectId;
    @NotNull
    private final NotificationSubjectType subjectType;
    @NotNull
    private final NotificationSeverity severity;
    @NotNull
    private final DiagnosticResultStatus status;

    public DiagnosticResult(@NotNull String name, @NotNull String subjectId, @NotNull NotificationSubjectType subjectType, @NotNull NotificationSeverity severity, @NotNull DiagnosticResultStatus status) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)subjectId, (String)"subjectId");
        Intrinsics.checkNotNullParameter((Object)subjectType, (String)"subjectType");
        Intrinsics.checkNotNullParameter((Object)severity, (String)"severity");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        this.name = name;
        this.subjectId = subjectId;
        this.subjectType = subjectType;
        this.severity = severity;
        this.status = status;
    }

    public /* synthetic */ DiagnosticResult(String string, String string2, NotificationSubjectType notificationSubjectType, NotificationSeverity notificationSeverity, DiagnosticResultStatus diagnosticResultStatus, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            diagnosticResultStatus = DiagnosticResultStatus.UNKNOWN;
        }
        this(string, string2, notificationSubjectType, notificationSeverity, diagnosticResultStatus);
    }

    @NotNull
    public String getName() {
        return this.name;
    }

    @NotNull
    public String getSubjectId() {
        return this.subjectId;
    }

    @NotNull
    public NotificationSubjectType getSubjectType() {
        return this.subjectType;
    }

    @NotNull
    public NotificationSeverity getSeverity() {
        return this.severity;
    }

    @NotNull
    public DiagnosticResultStatus getStatus() {
        return this.status;
    }
}

