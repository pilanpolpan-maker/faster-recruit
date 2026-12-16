package com.example.rtsi.mixin;

import com.example.rtsi.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * AbstractRecruitEntity.tick() เรียก searchForTargets() เมื่อ (tickCount + tickPhase) % getTargetSearchInterval() == 0
 * ค่าเดิมคือ 60 (มีเป้าอยู่) หรือ 20 (ไม่มีเป้า) เขียนทับให้เป็นค่าเดียวจาก config (ค่าเริ่มต้น 30)
 * ครอบคลุม recruit ทุกชนิด เพราะเมธอดนี้อยู่ที่คลาสแม่ ไม่มีคลาสลูกไหนเขียนทับ
 */
@Mixin(targets = "com.talhanation.recruits.entities.AbstractRecruitEntity", remap = false)
public abstract class RecruitTargetIntervalMixin {

    @Inject(method = "getTargetSearchInterval", at = @At("HEAD"), cancellable = true, remap = false)
    private void rtsi$interval(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(Config.interval());
    }
}
