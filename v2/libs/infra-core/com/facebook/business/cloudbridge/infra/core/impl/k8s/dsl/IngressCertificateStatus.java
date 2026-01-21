/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.databind.JsonDeserializer$None
 *  com.fasterxml.jackson.databind.annotation.JsonDeserialize
 *  io.fabric8.kubernetes.api.model.KubernetesResource
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.k8s.dsl;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import io.fabric8.kubernetes.api.model.KubernetesResource;
import io.vertx.core.json.JsonObject;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonDeserialize(using=JsonDeserializer.None.class)
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0015B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/IngressCertificateStatus;", "Lio/fabric8/kubernetes/api/model/KubernetesResource;", "()V", "conditions", "", "Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/IngressCertificateStatus$Condition;", "getConditions", "()Ljava/util/List;", "setConditions", "(Ljava/util/List;)V", "notAfter", "Ljava/util/Date;", "getNotAfter", "()Ljava/util/Date;", "setNotAfter", "(Ljava/util/Date;)V", "renewalTime", "getRenewalTime", "setRenewalTime", "toString", "", "Condition", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class IngressCertificateStatus
implements KubernetesResource {
    @Nullable
    private Date renewalTime;
    @Nullable
    private Date notAfter;
    @NotNull
    private List<Condition> conditions = CollectionsKt.emptyList();

    @Nullable
    public final Date getRenewalTime() {
        return this.renewalTime;
    }

    public final void setRenewalTime(@Nullable Date date) {
        this.renewalTime = date;
    }

    @Nullable
    public final Date getNotAfter() {
        return this.notAfter;
    }

    public final void setNotAfter(@Nullable Date date) {
        this.notAfter = date;
    }

    @NotNull
    public final List<Condition> getConditions() {
        return this.conditions;
    }

    public final void setConditions(@NotNull List<Condition> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.conditions = list;
    }

    @NotNull
    public String toString() {
        String string = JsonObject.mapFrom((Object)this).encodePrettily();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encodePrettily(...)");
        return string;
    }

    @JsonDeserialize(using=JsonDeserializer.None.class)
    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/k8s/dsl/IngressCertificateStatus$Condition;", "", "()V", "lastTransitionTime", "Ljava/util/Date;", "getLastTransitionTime", "()Ljava/util/Date;", "setLastTransitionTime", "(Ljava/util/Date;)V", "status", "", "getStatus", "()Z", "setStatus", "(Z)V", "type", "", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Condition {
        public Date lastTransitionTime;
        private boolean status;
        @Nullable
        private String type;

        @NotNull
        public final Date getLastTransitionTime() {
            Date date = this.lastTransitionTime;
            if (date != null) {
                return date;
            }
            Intrinsics.throwUninitializedPropertyAccessException((String)"lastTransitionTime");
            return null;
        }

        public final void setLastTransitionTime(@NotNull Date date) {
            Intrinsics.checkNotNullParameter((Object)date, (String)"<set-?>");
            this.lastTransitionTime = date;
        }

        public final boolean getStatus() {
            return this.status;
        }

        public final void setStatus(boolean bl) {
            this.status = bl;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        public final void setType(@Nullable String string) {
            this.type = string;
        }
    }
}

