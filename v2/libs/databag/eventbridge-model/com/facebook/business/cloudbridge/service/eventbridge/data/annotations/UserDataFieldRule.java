/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.annotation.AnnotationRetention
 *  kotlin.annotation.AnnotationTarget
 *  kotlin.annotation.Retention
 *  kotlin.annotation.Target
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.annotations;

import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextNormalizer;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextValidator;
import java.lang.annotation.RetentionPolicy;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;

@Target(allowedTargets={AnnotationTarget.PROPERTY})
@Retention(value=AnnotationRetention.RUNTIME)
@java.lang.annotation.Retention(value=RetentionPolicy.RUNTIME)
@java.lang.annotation.Target(value={})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001B$\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\bR\u000f\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0006\u001a\u0004\b\u0002\u0010\nR\u000f\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u000b\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/annotations/UserDataFieldRule;", "", "normalizers", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextNormalizer;", "validator", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextValidator;", "hashBeforeSendingMeta", "", "()Z", "()[Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextNormalizer;", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/TextValidator;", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
public @interface UserDataFieldRule {
    public TextNormalizer[] normalizers() default {};

    public TextValidator validator() default TextValidator.NO_OP;

    public boolean hashBeforeSendingMeta() default false;
}

