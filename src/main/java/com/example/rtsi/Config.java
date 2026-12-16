package com.example.rtsi;

import net.neoforged.neoforge.common.ModConfigSpec;

/** config/rtsi-common.toml (แก้ได้โดยไม่ต้อง build ใหม่ รีสตาร์ตเกม/เซิร์ฟเวอร์เพื่อให้มีผล) */
public final class Config {
    private static final ModConfigSpec.Builder B = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue TARGET_SEARCH_INTERVAL = B
            .comment("recruit ทุกชนิดตรวจหาเป้าทุกกี่ tick (20 tick = 1 วินาที) ใช้ค่านี้แทนค่าเดิมของ Recruits (มีเป้า 60 / ไม่มีเป้า 20)")
            .defineInRange("targetSearchIntervalTicks", 30, 1, 1200);

    public static final ModConfigSpec SPEC = B.build();

    private Config() {}

    /** ค่าช่วงตรวจหาเป้า ถ้าอ่านค่า config ไม่ได้ (ยังไม่โหลด) ใช้ 30 */
    public static int interval() {
        try {
            return TARGET_SEARCH_INTERVAL.get();
        } catch (Throwable t) {
            return 30;
        }
    }
}
