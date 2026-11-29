-- 四套陪诊预订须知：1小时、2小时、半天、全天
-- 停用旧的标准/半天/全天须知，新建四套并按服务重新绑定。
-- 可重复执行；执行前请确认旧后端已停止或使用新代码。

START TRANSACTION;

-- 1. 停用当前库旧须知（仅旧ID 1/2/3），保留历史引用
-- 注意：不要按名称停用，避免重复执行时误伤新建的半天/全天须知。
UPDATE service_reservation_notice
SET deleted = 1,
    name = CONCAT(name, '（已停用）'),
    update_time = NOW()
WHERE deleted = 0
  AND id IN (1, 2, 3)
  AND create_time < '2026-11-29 00:00:00';

-- 2. 新建1小时陪诊须知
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

-- 3. 新建2小时陪诊须知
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

-- 4. 新建半天陪诊须知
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

-- 5. 新建全天陪诊须知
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

-- 6. 重新绑定四个上架服务
SET @n_1h := (SELECT id FROM service_reservation_notice WHERE name = '1小时陪诊须知' AND deleted = 0 ORDER BY id LIMIT 1);
SET @n_2h := (SELECT id FROM service_reservation_notice WHERE name = '2小时陪诊须知' AND deleted = 0 ORDER BY id LIMIT 1);
SET @n_half := (SELECT id FROM service_reservation_notice WHERE name = '半天陪诊须知' AND deleted = 0 ORDER BY id LIMIT 1);
SET @n_full := (SELECT id FROM service_reservation_notice WHERE name = '全天陪诊须知' AND deleted = 0 ORDER BY id LIMIT 1);

UPDATE item SET notice_id = @n_1h, update_time = NOW()
WHERE name = '1小时陪诊' AND deleted = 0 AND @n_1h IS NOT NULL;

UPDATE item SET notice_id = @n_2h, update_time = NOW()
WHERE name = '2小时陪诊' AND deleted = 0 AND @n_2h IS NOT NULL;

UPDATE item SET notice_id = @n_half, update_time = NOW()
WHERE name = '半天陪诊' AND deleted = 0 AND @n_half IS NOT NULL;

UPDATE item SET notice_id = @n_full, update_time = NOW()
WHERE name = '全天陪诊' AND deleted = 0 AND @n_full IS NOT NULL;

-- 统一服务描述中的数字写法，避免中文与数字之间出现空格
UPDATE item
SET description = REPLACE(REPLACE(REPLACE(description, '2 小时', '2小时'), '4 小时', '4小时'), '8 小时', '8小时')
WHERE deleted = 0;

COMMIT;
