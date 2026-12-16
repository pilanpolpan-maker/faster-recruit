Recruits Target Interval (NeoForge 1.21.1)  [modId rtsi]

ทำอะไร: ให้ recruit ทุกชนิดตรวจหาเป้า (searchForTargets) ทุก 30 tick แทนค่าเดิมของ Recruits
  ค่าเดิม: มีเป้าอยู่แล้ว = 60 tick, ไม่มีเป้า = 20 tick  -> เขียนทับด้วยค่าเดียว 30 tick
  ผลที่ตามมา: ตอนไม่มีเป้า ตรวจช้าลง (20 -> 30) ตอนมีเป้า ตรวจถี่ขึ้น (60 -> 30)

ตั้งค่า: config/rtsi-common.toml  ->  targetSearchIntervalTicks (ค่าเริ่มต้น 30, 20 tick = 1 วินาที) รีสตาร์ตเพื่อให้มีผล

ไม่ได้แตะ: การตรวจสายตาของเป้าทุก 10 tick, และ goal เลือกเป้าแบบดั้งเดิม (เช่น NearestAttackableTarget, Protect, HurtBy)
ต้องมี: Recruits 1.15.2+
Build: push ขึ้น GitHub แล้วดูแท็บ Actions -> Artifacts   ยังไม่ได้ compile/ทดสอบในเกม
