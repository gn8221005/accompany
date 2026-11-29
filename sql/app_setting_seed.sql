-- 轮播图、建议反馈演示数据
-- 可重复执行：按标题/内容判断是否已存在，不重复插入。

SET NAMES utf8mb4;
START TRANSACTION;

-- 轮播图：用户端 4 条，陪诊端 2 条
INSERT INTO banner (title, image_url, link_url, belong_to, sort_order, status, start_time, end_time, is_auto_enable, create_time, update_time, deleted)
SELECT '新用户首单立减', 'https://amc.ycjdkf.com/2026/11/29/amc20261129_6cce5cd9.png', '/pages/project/index', 1, 1, 1, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 0, NOW(), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM banner WHERE title = '新用户首单立减' AND deleted = 0);

INSERT INTO banner (title, image_url, link_url, belong_to, sort_order, status, start_time, end_time, is_auto_enable, create_time, update_time, deleted)
SELECT '三甲医院陪诊服务', 'https://amc.ycjdkf.com/2026/11/28/amc20261128_57b22c69.jpg', '/pages/hospital/select', 1, 2, 1, NULL, NULL, 1, NOW(), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM banner WHERE title = '三甲医院陪诊服务' AND deleted = 0);

INSERT INTO banner (title, image_url, link_url, belong_to, sort_order, status, start_time, end_time, is_auto_enable, create_time, update_time, deleted)
SELECT '半天陪诊·检查陪同', 'https://amc.ycjdkf.com/2026/11/29/amc20261129_eb28f9f4.png', '/pages/project/index', 1, 3, 1, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 15 DAY), 0, NOW(), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM banner WHERE title = '半天陪诊·检查陪同' AND deleted = 0);

INSERT INTO banner (title, image_url, link_url, belong_to, sort_order, status, start_time, end_time, is_auto_enable, create_time, update_time, deleted)
SELECT '就诊前准备清单', 'https://amc.ycjdkf.com/2026/11/29/amc20261129_4c1a8b70.png', '/pages/project/index', 1, 4, 0, NULL, NULL, 1, NOW(), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM banner WHERE title = '就诊前准备清单' AND deleted = 0);

INSERT INTO banner (title, image_url, link_url, belong_to, sort_order, status, start_time, end_time, is_auto_enable, create_time, update_time, deleted)
SELECT '接单前必读：服务规范', 'https://amc.ycjdkf.com/2026/11/29/amc20261129_4c1a8b70.png', '/pages/order/index', 2, 1, 1, NULL, NULL, 1, NOW(), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM banner WHERE title = '接单前必读：服务规范' AND deleted = 0);

INSERT INTO banner (title, image_url, link_url, belong_to, sort_order, status, start_time, end_time, is_auto_enable, create_time, update_time, deleted)
SELECT '服务完成及时上传记录', 'https://amc.ycjdkf.com/2026/11/29/amc20261129_c92a467c.png', '/pages/order/index', 2, 2, 1, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 30 DAY), 0, NOW(), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM banner WHERE title = '服务完成及时上传记录' AND deleted = 0);

-- 建议反馈：覆盖功能建议、问题反馈、服务投诉、其它
INSERT INTO feedback (type, contact_number, content, feedback_images, create_time, update_time, deleted)
SELECT 1, '13800000001', '希望增加检查报告代取后的电子回传功能，这样异地子女也能及时看到结果。',
       JSON_ARRAY('https://amc.ycjdkf.com/2026/11/29/amc20261129_6cce5cd9.png'),
       DATE_SUB(NOW(), INTERVAL 1 DAY), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM feedback WHERE content = '希望增加检查报告代取后的电子回传功能，这样异地子女也能及时看到结果。' AND deleted = 0);

INSERT INTO feedback (type, contact_number, content, feedback_images, create_time, update_time, deleted)
SELECT 2, '13900000002', '预约上午9点，陪诊师9点20才到，希望加强对准时到达的管理。',
       NULL, DATE_SUB(NOW(), INTERVAL 2 DAY), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM feedback WHERE content = '预约上午9点，陪诊师9点20才到，希望加强对准时到达的管理。' AND deleted = 0);

INSERT INTO feedback (type, contact_number, content, feedback_images, create_time, update_time, deleted)
SELECT 3, 'wx_test_001', '陪诊过程中陪诊师多次接听私人电话，体验不太好。',
       JSON_ARRAY('https://amc.ycjdkf.com/2026/11/29/amc20261129_4c1a8b70.png', 'https://amc.ycjdkf.com/2026/11/29/amc20261129_c92a467c.png'),
       DATE_SUB(NOW(), INTERVAL 3 DAY), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM feedback WHERE content = '陪诊过程中陪诊师多次接听私人电话，体验不太好。' AND deleted = 0);

INSERT INTO feedback (type, contact_number, content, feedback_images, create_time, update_time, deleted)
SELECT 4, '13700000003', '建议增加夜间急诊陪诊服务，方便突发情况。',
       NULL, DATE_SUB(NOW(), INTERVAL 4 DAY), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM feedback WHERE content = '建议增加夜间急诊陪诊服务，方便突发情况。' AND deleted = 0);

INSERT INTO feedback (type, contact_number, content, feedback_images, create_time, update_time, deleted)
SELECT 1, '13600000004', '希望支持为多位就诊人批量下单，家里老人多的时候会方便很多。',
       JSON_ARRAY('https://amc.ycjdkf.com/2026/11/29/amc20261129_6cce5cd9.png'),
       DATE_SUB(NOW(), INTERVAL 5 DAY), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM feedback WHERE content = '希望支持为多位就诊人批量下单，家里老人多的时候会方便很多。' AND deleted = 0);

INSERT INTO feedback (type, contact_number, content, feedback_images, create_time, update_time, deleted)
SELECT 2, NULL, '支付成功后订单状态没有及时更新，刷新后才显示待服务。',
       NULL, DATE_SUB(NOW(), INTERVAL 6 DAY), NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM feedback WHERE content = '支付成功后订单状态没有及时更新，刷新后才显示待服务。' AND deleted = 0);

COMMIT;
