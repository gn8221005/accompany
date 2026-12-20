-- 平台标准科室与现有医院开设科室种子数据（可重复执行）
-- 对标国家卫健委《医疗机构诊疗科目名录》及好大夫/微医挂号分类，覆盖10大类共63个标准临床门诊科室，
-- 并按真实临床开设情况为线上库现有医院（27/28/29）初始化 hospital_department。

START TRANSACTION;

-- 1. 预置标准科室（按名称幂等插入）
INSERT INTO `department` (`name`, `category`, `sort_num`, `deleted`)
SELECT t.`name`, t.`category`, t.`sort_num`, 0
FROM (
  -- 1 内科（12）
  SELECT '普通内科' AS `name`, 1 AS `category`, 10 AS `sort_num`
  UNION ALL SELECT '心血管内科', 1, 20
  UNION ALL SELECT '呼吸与危重症医学科', 1, 30
  UNION ALL SELECT '消化内科', 1, 40
  UNION ALL SELECT '神经内科', 1, 50
  UNION ALL SELECT '肾内科', 1, 60
  UNION ALL SELECT '内分泌科', 1, 70
  UNION ALL SELECT '血液内科', 1, 80
  UNION ALL SELECT '风湿免疫科', 1, 90
  UNION ALL SELECT '感染性疾病科', 1, 100
  UNION ALL SELECT '变态反应(过敏)科', 1, 110
  UNION ALL SELECT '老年医学科', 1, 120
  -- 2 外科（17）
  UNION ALL SELECT '普通外科', 2, 130
  UNION ALL SELECT '胃肠外科', 2, 140
  UNION ALL SELECT '肝胆胰外科', 2, 150
  UNION ALL SELECT '肛肠外科', 2, 160
  UNION ALL SELECT '甲状腺乳腺外科', 2, 170
  UNION ALL SELECT '骨科', 2, 180
  UNION ALL SELECT '脊柱外科', 2, 190
  UNION ALL SELECT '关节外科', 2, 200
  UNION ALL SELECT '手足显微外科', 2, 210
  UNION ALL SELECT '运动医学科', 2, 220
  UNION ALL SELECT '神经外科', 2, 230
  UNION ALL SELECT '泌尿外科', 2, 240
  UNION ALL SELECT '胸外科', 2, 250
  UNION ALL SELECT '心脏大血管外科', 2, 260
  UNION ALL SELECT '血管外科', 2, 270
  UNION ALL SELECT '整形美容外科', 2, 280
  UNION ALL SELECT '烧伤科', 2, 290
  -- 3 妇产科（5）
  UNION ALL SELECT '妇产科', 3, 300
  UNION ALL SELECT '妇科', 3, 310
  UNION ALL SELECT '产科', 3, 320
  UNION ALL SELECT '计划生育科', 3, 330
  UNION ALL SELECT '生殖医学科', 3, 340
  -- 4 儿科（5）
  UNION ALL SELECT '儿科', 4, 350
  UNION ALL SELECT '小儿内科', 4, 360
  UNION ALL SELECT '小儿外科', 4, 370
  UNION ALL SELECT '新生儿科', 4, 380
  UNION ALL SELECT '儿童保健科', 4, 390
  -- 5 五官科（5）
  UNION ALL SELECT '眼科', 5, 400
  UNION ALL SELECT '耳鼻咽喉头颈外科', 5, 410
  UNION ALL SELECT '口腔科', 5, 420
  UNION ALL SELECT '口腔颌面外科', 5, 430
  UNION ALL SELECT '口腔正畸与修复科', 5, 440
  -- 6 皮肤与医美（2）
  UNION ALL SELECT '皮肤性病科', 6, 450
  UNION ALL SELECT '医疗美容科', 6, 460
  -- 7 肿瘤科（4）
  UNION ALL SELECT '肿瘤内科', 7, 470
  UNION ALL SELECT '肿瘤外科', 7, 480
  UNION ALL SELECT '放射治疗科', 7, 490
  UNION ALL SELECT '介入治疗科', 7, 500
  -- 8 精神心理科（2）
  UNION ALL SELECT '精神科', 8, 510
  UNION ALL SELECT '临床心理科', 8, 520
  -- 9 中医与康复（5）
  UNION ALL SELECT '中医科', 9, 530
  UNION ALL SELECT '针灸推拿科', 9, 540
  UNION ALL SELECT '中西医结合科', 9, 550
  UNION ALL SELECT '康复医学科', 9, 560
  UNION ALL SELECT '疼痛科', 9, 570
  -- 10 其他临床与检查（6）
  UNION ALL SELECT '全科医学科', 10, 580
  UNION ALL SELECT '急诊医学科', 10, 590
  UNION ALL SELECT '麻醉科', 10, 600
  UNION ALL SELECT '临床营养科', 10, 610
  UNION ALL SELECT '体检中心', 10, 620
  UNION ALL SELECT '其他', 10, 630
) t
WHERE NOT EXISTS (
  SELECT 1 FROM `department` d WHERE d.`name` = t.`name` AND d.`deleted` = 0
);

-- 2. 九江市第一人民医院(活水院区) (hospital_id = 27) 真实开设临床门诊科室
INSERT INTO `hospital_department` (`hospital_id`, `department_id`, `deleted`)
SELECT 27, d.`id`, 0
FROM `department` d
WHERE d.`deleted` = 0
  AND EXISTS (SELECT 1 FROM `hospital` h WHERE h.`id` = 27 AND h.`deleted` = 0)
  AND d.`name` IN (
    '普通内科', '心血管内科', '呼吸与危重症医学科', '消化内科', '神经内科', '肾内科',
    '内分泌科', '血液内科', '风湿免疫科', '感染性疾病科', '老年医学科',
    '普通外科', '胃肠外科', '肝胆胰外科', '肛肠外科', '甲状腺乳腺外科',
    '骨科', '脊柱外科', '关节外科', '神经外科', '泌尿外科', '胸外科', '血管外科', '整形美容外科', '烧伤科',
    '妇科', '产科', '生殖医学科',
    '儿科', '新生儿科',
    '眼科', '耳鼻咽喉头颈外科', '口腔科', '口腔颌面外科',
    '皮肤性病科',
    '肿瘤内科', '放射治疗科', '介入治疗科',
    '中医科', '中西医结合科', '康复医学科', '疼痛科',
    '全科医学科', '急诊医学科', '麻醉科', '体检中心'
  )
  AND NOT EXISTS (
    SELECT 1 FROM `hospital_department` hd
    WHERE hd.`hospital_id` = 27 AND hd.`department_id` = d.`id` AND hd.`deleted` = 0
  );

-- 3. 九江学院第二附属医院 (hospital_id = 28) 真实开设临床门诊科室
INSERT INTO `hospital_department` (`hospital_id`, `department_id`, `deleted`)
SELECT 28, d.`id`, 0
FROM `department` d
WHERE d.`deleted` = 0
  AND EXISTS (SELECT 1 FROM `hospital` h WHERE h.`id` = 28 AND h.`deleted` = 0)
  AND d.`name` IN (
    '普通内科', '心血管内科', '呼吸与危重症医学科', '消化内科', '神经内科', '肾内科',
    '内分泌科', '血液内科', '老年医学科',
    '普通外科', '胃肠外科', '肝胆胰外科', '甲状腺乳腺外科',
    '骨科', '脊柱外科', '关节外科', '手足显微外科', '神经外科', '泌尿外科', '心脏大血管外科', '血管外科', '整形美容外科', '烧伤科',
    '妇产科', '妇科', '产科', '计划生育科',
    '儿科', '新生儿科',
    '眼科', '耳鼻咽喉头颈外科', '口腔科',
    '皮肤性病科', '医疗美容科',
    '肿瘤内科', '介入治疗科',
    '临床心理科',
    '中医科', '针灸推拿科', '中西医结合科', '康复医学科', '疼痛科',
    '急诊医学科', '麻醉科', '体检中心'
  )
  AND NOT EXISTS (
    SELECT 1 FROM `hospital_department` hd
    WHERE hd.`hospital_id` = 28 AND hd.`department_id` = d.`id` AND hd.`deleted` = 0
  );

-- 4. 北京协和医院 (hospital_id = 29) 真实开设临床门诊科室
INSERT INTO `hospital_department` (`hospital_id`, `department_id`, `deleted`)
SELECT 29, d.`id`, 0
FROM `department` d
WHERE d.`deleted` = 0
  AND EXISTS (SELECT 1 FROM `hospital` h WHERE h.`id` = 29 AND h.`deleted` = 0)
  AND d.`name` IN (
    '普通内科', '心血管内科', '呼吸与危重症医学科', '消化内科', '神经内科', '肾内科',
    '内分泌科', '血液内科', '风湿免疫科', '感染性疾病科', '变态反应(过敏)科', '老年医学科',
    '普通外科', '胃肠外科', '肝胆胰外科', '甲状腺乳腺外科',
    '骨科', '脊柱外科', '关节外科', '运动医学科', '神经外科', '泌尿外科', '胸外科', '心脏大血管外科', '血管外科', '整形美容外科',
    '妇产科', '妇科', '产科', '生殖医学科',
    '儿科', '小儿内科',
    '眼科', '耳鼻咽喉头颈外科', '口腔科',
    '皮肤性病科', '医疗美容科',
    '肿瘤内科', '放射治疗科',
    '临床心理科',
    '中医科', '康复医学科', '疼痛科',
    '全科医学科', '急诊医学科', '麻醉科', '临床营养科', '体检中心'
  )
  AND NOT EXISTS (
    SELECT 1 FROM `hospital_department` hd
    WHERE hd.`hospital_id` = 29 AND hd.`department_id` = d.`id` AND hd.`deleted` = 0
  );

COMMIT;
