-- 平台用户、陪诊师申请演示数据（仅用于本地/测试环境）
-- 可重复执行：固定 ID 覆盖写入

REPLACE INTO `user`
(id, avatar, username, account, password, sex, open_id, age, phone, create_time, deleted, update_time)
VALUES
(1, 'https://oj.assets.slovej.icu/peizhen/defalutUserAvatar.svg', '张伟', '13800001001', '', 1, NULL, 32, '13800001001', '2026-08-03 09:12:00', 0, '2026-08-03 09:12:00'),
(3, 'https://oj.assets.slovej.icu/peizhen/defalutUserAvatar.svg', '李娜', '13800001003', '', 0, NULL, 28, '13800001003', '2026-08-09 14:26:00', 0, '2026-08-09 14:26:00'),
(4, 'https://oj.assets.slovej.icu/peizhen/defalutUserAvatar.svg', '赵敏', '13800001004', '', 0, NULL, 35, '13800001004', '2026-08-15 10:05:00', 0, '2026-08-15 10:05:00'),
(11, 'https://oj.assets.slovej.icu/peizhen/defalutUserAvatar.svg', '王强', '13800001011', '', 1, NULL, 41, '13800001011', '2026-09-02 16:40:00', 0, '2026-09-02 16:40:00'),
(18, 'https://qiniu.ycjdkf.com/peizhen-images/2025/11/19/691dd914e4b0d0987041fe56.jpg', '郑侦', '17808829084', '', 1, NULL, 30, '17808829084', '2026-09-18 11:20:00', 0, '2026-09-18 11:20:00');

REPLACE INTO apply_accompanying_medical_attendant
(id, accompanying_medical_attendant_id, avatar, sex, age, phone, real_name, id_card,
 front_image, back_image, status, service_city_id, home_city_id, familiar_hospital_id,
 experience_desc, dept_id, check_opinion, check_user, check_time, create_time, deleted, update_time)
VALUES
(9101, 60, 'https://qiniu.ycjdkf.com/peizhen-images/2025/11/19/691dd914e4b0d0987041fe56.jpg',
 1, 30, '17808829084', '郑一', '362322199601011234',
 'https://qiniu.ycjdkf.com/peizhen-images/2026/07/15/6a570b23e06d4b30583ed843.jpg',
 'https://qiniu.ycjdkf.com/peizhen-images/2026/07/15/6a570b23e06d4b30583ed843.jpg',
 0, '[3604]', 3604, '[27, 28]', '从事院内陪诊3年，熟悉九江市第一人民医院就诊流程。',
 359, NULL, NULL, NULL, '2026-11-25 09:30:00', 0, '2026-11-25 09:30:00'),
(9102, 57, 'https://oj.assets.slovej.icu/peizhen/defalutUserAvatar.svg',
 0, 27, '13800002057', '李芳', '360402199902024321',
 'https://qiniu.ycjdkf.com/peizhen-images/2026/07/15/6a570b23e06d4b30583ed843.jpg',
 'https://qiniu.ycjdkf.com/peizhen-images/2026/07/15/6a570b23e06d4b30583ed843.jpg',
 0, '[3604]', 3604, '[27]', '熟悉九江学院附属医院科室分布，可协助挂号、取药。',
 359, NULL, NULL, NULL, '2026-11-27 15:10:00', 0, '2026-11-27 15:10:00'),
(9103, 20, 'https://oj.assets.slovej.icu/peizhen/defalutUserAvatar.svg',
 1, 45, '13800002020', '胡明', '110101198103035678',
 'https://qiniu.ycjdkf.com/peizhen-images/2026/07/15/6a570b23e06d4b30583ed843.jpg',
 'https://qiniu.ycjdkf.com/peizhen-images/2026/07/15/6a570b23e06d4b30583ed843.jpg',
 1, '[1101]', 1101, '[29]', '北京三甲医院陪诊经验丰富，擅长老年患者全程陪同。',
 236, '材料齐全，服务经验符合要求，审核通过。', 'admin', '2026-11-26 10:20:00',
 '2026-11-20 08:45:00', 0, '2026-11-26 10:20:00'),
(9104, 155, 'https://qiniu.ycjdkf.com/peizhen-images/2026/07/15/6a570b23e06d4b30583ed843.jpg',
 1, 21, '17808829084', '郑二', '362322200410057216',
 'https://qiniu.ycjdkf.com/peizhen-images/2026/07/15/6a570b23e06d4b30583ed843.jpg',
 'https://qiniu.ycjdkf.com/peizhen-images/2026/07/15/6a570b23e06d4b30583ed843.jpg',
 2, '[1101]', 1101, '[29]', '希望利用周末时间提供陪诊服务。',
 236, '身份证照片不够清晰，请重新上传后再提交。', 'admin', '2026-11-28 09:15:00',
 '2026-11-24 19:05:00', 0, '2026-11-28 09:15:00');
