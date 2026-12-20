-- 陪诊师管理分组按部门隔离：接单表补 dept_id，并回填演示部门
-- 可重复执行

SET @ddl = (
    SELECT IF(
        COUNT(*) = 0,
        'ALTER TABLE take_order ADD COLUMN dept_id bigint DEFAULT NULL COMMENT ''部门id（用于数据隔离）''',
        'SELECT 1'
    )
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'take_order'
      AND column_name = 'dept_id'
);
PREPARE stmt FROM @ddl;
EXECUTE stmt;
DEALLOCATE PREPARE stmt;

-- 九江演示陪诊师：57、58、60、142
UPDATE accompanying_medical_attendant
SET home_city_id = 3604,
    dept_id = 359,
    update_time = NOW()
WHERE id IN (57, 58, 60, 142);

-- 北京演示陪诊师：20、155、156
UPDATE accompanying_medical_attendant
SET home_city_id = 1101,
    dept_id = 236,
    update_time = NOW()
WHERE id IN (20, 155, 156);

-- 接单按陪诊师归属部门回填
UPDATE take_order t
JOIN accompanying_medical_attendant a
  ON a.id = t.accompanying_medical_attendant_id
SET t.dept_id = a.dept_id
WHERE t.dept_id IS NULL
  AND a.dept_id IS NOT NULL;

-- 提现按陪诊师归属部门回填
UPDATE withdraw_apply w
JOIN accompanying_medical_attendant a
  ON a.id = w.accompanying_medical_attendant_id
SET w.dept_id = a.dept_id
WHERE w.dept_id IS NULL
  AND a.dept_id IS NOT NULL;

-- 订单按医院名称匹配医院部门回填（匹配不到的历史数据保持 NULL，仅平台可见）
UPDATE order_record o
JOIN appointment ap
  ON ap.id = o.appointment_id
JOIN hospital h
  ON h.name = ap.item_hospital_name
SET o.dept_id = h.dept_id
WHERE o.dept_id IS NULL
  AND h.dept_id IS NOT NULL;
