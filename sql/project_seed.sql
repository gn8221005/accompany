-- 项目管理演示数据：四套陪诊预订须知 + 四个陪诊服务
-- 内容基于公开陪诊服务规则整理，文案遵守中文与字母/数字之间不加空格的约定。
-- 可重复执行；本脚本只用于干净安装，当前线上库请勿重跑，避免恢复已软删除的历史服务。

START TRANSACTION;

INSERT INTO service_reservation_notice
  (name, appointment_time, accept_order_time, service_desc, service_content, create_time, update_time, deleted)
SELECT
  '1小时陪诊须知',
  '建议提前2小时预约。',
  '下单后，陪诊师接单后会主动与您联系，确认就诊时间、碰面地点与需要携带的资料。',
  '## 服务时间说明

- 陪诊服务从见到陪诊师开始计算时间。
- 本次服务时长为1小时，适合取号、取药、单项检查等短时需求。
- 超时30分钟以内不收费；超过30分钟后，每30分钟按20元计费。
- 实际服务时长不足1小时的，不退还差额。

## 特殊人群提示

75岁以上老人、临产孕妇、8岁以下儿童需由一名家属陪同。

## 回访服务

就诊完成后，平台将进行电话回访，了解就诊情况并收集您的建议。

## 特殊情况处理

如预约医生停诊，请及时联系客服，平台协助改期或退款。

## 订单退款处理

订单支付完成后，如需取消，按以下规则处理：

| 距离订单开始时间 | 取消订单时扣除比例 |
| --- | --- |
| 陪诊师未接单 | 不扣费 |
| 2小时及以上 | 不扣费 |
| 1小时及以上、2小时以内 | 扣除订单金额的20% |
| 1小时以内 | 扣除订单金额的50% |
| 服务开始后 | 不退款 |

退款以订单金额为基数，最终退款金额以人工审核为准。',
  '### 提供的服务

- 协助取号、挂号缴费
- 科室引导、候诊陪同
- 陪同完成单项检查
- 取药并核对药品清单
- 领取检查报告
- 记录医嘱与复诊时间

### 不提供的服务

- 院外接送
- 住院陪护、夜间陪护
- 急诊抢救、急诊留观陪护
- 加号、插队、指定专家
- 判读检查结果、提供医疗建议
- 代签医疗文书
- 垫付医疗费用',
  '2026-11-29 11:10:00', NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM service_reservation_notice WHERE name = '1小时陪诊须知');

INSERT INTO service_reservation_notice
  (name, appointment_time, accept_order_time, service_desc, service_content, create_time, update_time, deleted)
SELECT
  '2小时陪诊须知',
  '建议提前2小时预约。',
  '下单后，陪诊师接单后会主动与您联系，确认就诊时间、碰面地点与需要携带的资料。',
  '## 服务时间说明

- 陪诊服务从见到陪诊师开始计算时间。
- 本次服务时长为2小时，适合开药、复诊、单项检查等短时需求。
- 超时30分钟以内不收费；超过30分钟后，每30分钟按30元计费。
- 实际服务时长不足2小时的，不退还差额。

## 特殊人群提示

75岁以上老人、临产孕妇、8岁以下儿童需由一名家属陪同。

## 回访服务

就诊完成后，平台将进行电话回访，了解就诊情况并收集您的建议。

## 特殊情况处理

如预约医生停诊，请及时联系客服，平台协助改期或退款。

## 订单退款处理

订单支付完成后，如需取消，按以下规则处理：

| 距离订单开始时间 | 取消订单时扣除比例 |
| --- | --- |
| 陪诊师未接单 | 不扣费 |
| 4小时及以上 | 不扣费 |
| 2小时及以上、4小时以内 | 扣除订单金额的20% |
| 2小时以内 | 扣除订单金额的50% |
| 服务开始后 | 不退款 |

退款以订单金额为基数，最终退款金额以人工审核为准。',
  '### 提供的服务

- 协助取号、挂号缴费
- 科室引导、候诊陪同
- 陪同就诊，协助向医生转述病情
- 预约检查、送检样本
- 取药并核对药品清单
- 领取检查报告
- 记录医嘱与复诊时间

### 不提供的服务

- 院外接送
- 住院陪护、夜间陪护
- 急诊抢救、急诊留观陪护
- 加号、插队、指定专家
- 判读检查结果、提供医疗建议
- 代签医疗文书
- 垫付医疗费用',
  '2026-11-29 11:00:00', NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM service_reservation_notice WHERE name = '2小时陪诊须知');

INSERT INTO service_reservation_notice
  (name, appointment_time, accept_order_time, service_desc, service_content, create_time, update_time, deleted)
SELECT
  '半天陪诊须知',
  '建议提前1天预约。',
  '下单后，陪诊师接单后会主动与您联系；服务前会再次确认就诊安排。',
  '## 服务时间说明

- 陪诊服务从见到陪诊师开始计算时间。
- 本次服务时长为4小时，适合初诊、复诊、多项检查等场景。
- 超时30分钟以内不收费；超过30分钟后，每30分钟按30元计费。
- 实际服务时长不足4小时的，不退还差额。

## 特殊人群提示

75岁以上老人、临产孕妇、8岁以下儿童需由一名家属陪同。

## 回访服务

就诊完成后，平台将进行电话回访，了解就诊情况并收集您的建议。

## 特殊情况处理

如预约医生停诊，请及时联系客服，平台协助改期或退款。

## 订单退款处理

订单支付完成后，如需取消，按以下规则处理：

| 距离订单开始时间 | 取消订单时扣除比例 |
| --- | --- |
| 陪诊师未接单 | 不扣费 |
| 24小时及以上 | 不扣费 |
| 12小时及以上、24小时以内 | 扣除订单金额的20% |
| 4小时及以上、12小时以内 | 扣除订单金额的30% |
| 4小时以内 | 扣除订单金额的50% |
| 服务开始后 | 不退款 |

退款以订单金额为基数，最终退款金额以人工审核为准。',
  '### 提供的服务

- 协助取号、挂号缴费
- 科室引导、候诊陪同
- 陪同就诊，协助向医生转述病情
- 协助记录医嘱与复诊时间
- 预约检查、送检样本
- 协助办理入院登记
- 领取检查报告、药品并核对清单

### 不提供的服务

- 院外接送
- 住院陪护、夜间陪护
- 急诊抢救、急诊留观陪护
- 加号、插队、指定专家
- 判读检查结果、提供医疗建议
- 代签医疗文书
- 垫付医疗费用',
  '2026-11-29 10:50:00', NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM service_reservation_notice WHERE name = '半天陪诊须知');

INSERT INTO service_reservation_notice
  (name, appointment_time, accept_order_time, service_desc, service_content, create_time, update_time, deleted)
SELECT
  '全天陪诊须知',
  '建议提前1天预约；手术日建议更早预约。',
  '下单后，陪诊师接单后会主动与您联系；服务前会再次确认就诊安排。',
  '## 服务时间说明

- 陪诊服务从见到陪诊师开始计算时间。
- 本次服务时长为8小时，适合手术日、多科室就诊、异地就医等场景。
- 超时30分钟以内不收费；超过30分钟后，每30分钟按40元计费。
- 实际服务时长不足8小时的，不退还差额。

## 特殊人群提示

75岁以上老人、临产孕妇、8岁以下儿童需由一名家属陪同。

## 回访服务

就诊完成后，平台将进行电话回访，了解就诊情况并收集您的建议。

## 特殊情况处理

如预约医生停诊，请及时联系客服，平台协助改期或退款。

## 订单退款处理

订单支付完成后，如需取消，按以下规则处理：

| 距离订单开始时间 | 取消订单时扣除比例 |
| --- | --- |
| 陪诊师未接单 | 不扣费 |
| 48小时及以上 | 不扣费 |
| 24小时及以上、48小时以内 | 扣除订单金额的20% |
| 12小时及以上、24小时以内 | 扣除订单金额的30% |
| 12小时以内 | 扣除订单金额的50% |
| 服务开始后 | 不退款 |

退款以订单金额为基数，最终退款金额以人工审核为准。',
  '### 提供的服务

- 全天院内陪同
- 手术日等候，向家属同步进度
- 协助办理挂号、缴费、入院、出院手续
- 协助预约检查、复查
- 领取药品、检查报告、病历复印件
- 协助记录医嘱与注意事项
- 多科室就诊引导

### 不提供的服务

- 院外接送、住宿、餐饮
- 住院陪护、夜间陪护
- 进入手术室或参与医疗操作
- 急诊抢救、急诊留观陪护
- 加号、插队、指定专家
- 判读检查结果、提供医疗建议
- 代签医疗文书
- 垫付医疗费用',
  '2026-11-29 10:40:00', NOW(), 0
WHERE NOT EXISTS (SELECT 1 FROM service_reservation_notice WHERE name = '全天陪诊须知');

-- 4. 四个上架服务
SET @n_1h := (SELECT id FROM service_reservation_notice WHERE name = '1小时陪诊须知' AND deleted = 0 ORDER BY id LIMIT 1);
SET @n_2h := (SELECT id FROM service_reservation_notice WHERE name = '2小时陪诊须知' AND deleted = 0 ORDER BY id LIMIT 1);
SET @n_half := (SELECT id FROM service_reservation_notice WHERE name = '半天陪诊须知' AND deleted = 0 ORDER BY id LIMIT 1);
SET @n_full := (SELECT id FROM service_reservation_notice WHERE name = '全天陪诊须知' AND deleted = 0 ORDER BY id LIMIT 1);

INSERT INTO item (avatar, name, description, notice_id, create_time, update_time, deleted)
SELECT 'https://amc.ycjdkf.com/2026/11/29/amc20261129_6cce5cd9.png', '1小时陪诊',
       '1小时院内陪同，适合取号、取药等短时就医。',
       @n_1h, '2026-11-29 11:10:00', '2026-11-29 10:00:00', 0
WHERE NOT EXISTS (SELECT 1 FROM item WHERE name = '1小时陪诊' AND deleted = 0);

INSERT INTO item (avatar, name, description, notice_id, create_time, update_time, deleted)
SELECT 'https://amc.ycjdkf.com/2026/11/29/amc20261129_c10f104e.png', '2小时陪诊',
       '2小时院内陪同，适合复诊、单项检查等短时就医。',
       @n_2h, '2026-11-29 11:00:00', '2026-11-29 10:05:00', 0
WHERE NOT EXISTS (SELECT 1 FROM item WHERE name = '2小时陪诊' AND deleted = 0);

INSERT INTO item (avatar, name, description, notice_id, create_time, update_time, deleted)
SELECT 'https://amc.ycjdkf.com/2026/11/29/amc20261129_0188b57c.png', '半天陪诊',
       '4小时院内陪同，适合初诊、多项检查等半天就医。',
       @n_half, '2026-11-29 10:50:00', '2026-11-29 10:10:00', 0
WHERE NOT EXISTS (SELECT 1 FROM item WHERE name = '半天陪诊' AND deleted = 0);

INSERT INTO item (avatar, name, description, notice_id, create_time, update_time, deleted)
SELECT 'https://amc.ycjdkf.com/2026/11/29/amc20261129_4edc7fcc.png', '全天陪诊',
       '8小时院内陪同，适合手术日、多科室等全天就医。',
       @n_full, '2026-11-29 10:40:00', '2026-11-29 10:15:00', 0
WHERE NOT EXISTS (SELECT 1 FROM item WHERE name = '全天陪诊' AND deleted = 0);

COMMIT;
