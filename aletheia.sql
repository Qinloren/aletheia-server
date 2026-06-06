/*

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 90600 (9.6.0)
 Source Host           : localhost:3306
 Source Schema         : aletheia

 Target Server Type    : MySQL
 Target Server Version : 90600 (9.6.0)
 File Encoding         : 65001

 Date: 29/04/2026 13:57:41
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for al_config
-- ----------------------------
DROP TABLE IF EXISTS `al_config`;
CREATE TABLE `al_config` (
  `id` bigint NOT NULL COMMENT '配置Id',
  `group_id` bigint NOT NULL COMMENT '分组Id',
  `key` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '配置唯一标识',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '配置名称',
  `value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '配置值',
  `value_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '0' COMMENT '值类型：0字符串，1数字，2布尔，3JSON，4富文本',
  `default_value` text COMMENT '默认值',
  `required_flag` tinyint NOT NULL DEFAULT '0' COMMENT '是否必填：0否，1是',
  `editable_flag` tinyint NOT NULL DEFAULT '1' COMMENT '是否可编辑：0否，1是',
  `visible` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '1' COMMENT '是否前台可见：0否，1是，json条件字符串',
  `encrypted_flag` tinyint NOT NULL DEFAULT '0' COMMENT '是否加密存储：0否，1是',
  `sort` int DEFAULT NULL COMMENT '排序编号',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态： 0禁用， 1启用',
  `built_in` tinyint NOT NULL COMMENT '是否内置： 0否，1是',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `created_by` bigint DEFAULT NULL COMMENT '创建人',
  `updated_by` bigint DEFAULT NULL COMMENT '更新人',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_at` datetime NOT NULL COMMENT '更新时间',
  `deleted` tinyint NOT NULL COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_config_key` (`key`),
  KEY `idx_group_id` (`group_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='配置项表';

-- ----------------------------
-- Records of al_config
-- ----------------------------
BEGIN;
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871191539712, 404753689786593280, 'site.basic.name', '站点名称', 'Aletheia AI 社区', '0', 'Aletheia AI 社区', 1, 1, '1', 0, 0, 1, 1, '站点主名称，用于页面标题、导航栏和系统基础标识。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871241871360, 404753689786593280, 'site.basic.sub_name', '站点副标题', '连接真实观点与智能创作的社区', '0', '连接真实观点与智能创作的社区', 1, 1, '1', 0, 0, 1, 1, '站点副标题，用于首页横幅、SEO补充说明和品牌文案。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871258648576, 404753689786593280, 'site.basic.logo', '站点Logo', 'https://static.aletheia.com/assets/logo.png', '0', 'https://static.aletheia.com/assets/logo.png', 1, 1, '1', 0, 0, 1, 1, '站点 Logo 图片地址，建议使用透明底 PNG/SVG。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871275425792, 404753689786593280, 'site.basic.favicon', '站点图标', 'https://static.aletheia.com/assets/favicon.ico', '0', 'https://static.aletheia.com/assets/favicon.ico', 1, 1, '1', 0, 0, 1, 1, '浏览器标签页图标地址，建议使用 ico 或 png。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871292203008, 404753689786593280, 'site.basic.pc_domain', 'PC 域名', 'https://www.aletheia.com', '0', 'https://www.aletheia.com', 1, 1, '1', 0, 0, 1, 1, 'PC 端访问域名，需包含协议头。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871308980224, 404753689786593280, 'site.basic.h5_domain', 'H5域名', 'https://m.aletheia.com', '0', 'https://m.aletheia.com', 1, 1, '1', 0, 0, 1, 1, 'H5 / 移动端访问域名，需包含协议头。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871334146048, 404753689786593280, 'site.basic.api.domain', 'API 域名', 'https://api.aletheia.com', '0', 'https://api.aletheia.com', 1, 1, '1', 0, 0, 1, 1, '后端 API 对外访问域名，前后端联调和回调地址会用到。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871350923264, 404753689786593280, 'site.basic.icp_no', 'ICP 备案号', '蜀ICP备2026000001号', '0', '蜀ICP备2026000001号', 1, 1, '1', 0, 0, 1, 1, '工信部 ICP 备案号，用于页脚与合规展示。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871367700480, 404753689786593280, 'site.basic.police_no', '公安备案号', '蜀公网安备51010002000001号', '0', '蜀公网安备51010002000001号', 1, 1, '1', 0, 0, 1, 1, '公安网安备案号，用于合规展示。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871384477696, 404753689786593280, 'site.basic.copyright', '版权信息', '© 2026 Aletheia. All Rights Reserved.', '0', '© 2026 Aletheia. All Rights Reserved.', 1, 1, '1', 0, 0, 1, 1, '站点版权文案，通常显示于页脚。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871422226432, 404753689786593280, 'site.basic.customer_email', '客服邮箱', 'support@aletheia.com', '0', 'support@aletheia.com', 1, 1, '1', 0, 0, 1, 1, '客服邮箱地址，用于用户咨询与问题反馈。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871455780864, 404753689786593280, 'site.basic.customer_url', '客服链接', 'https://www.aletheia.com/support', '0', 'https://www.aletheia.com/support', 1, 1, '1', 0, 0, 1, 1, '客服页面或在线工单入口链接。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871476752384, 404753690281521152, 'site.seo.title', 'SEO 标题', 'Aletheia AI 社区 - 智能创作与交流平台', '0', 'Aletheia AI 社区 - 智能创作与交流平台', 1, 1, '1', 0, 0, 1, 1, '全站默认 SEO 标题，未单独配置页面标题时生效。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871493529600, 404753690281521152, 'site.seo.keywords', 'SEO 关键词', 'AI社区,人工智能,大模型,技术论坛,内容创作', '0', 'AI社区,人工智能,大模型,技术论坛,内容创作', 1, 1, '1', 0, 0, 1, 1, 'SEO 关键词，建议以英文逗号分隔。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871510306816, 404753690281521152, 'site.seo.description', 'SEO 描述', 'Aletheia 是一个聚焦人工智能、内容创作与高质量讨论的 AI 驱动社区。', '0', 'Aletheia 是一个聚焦人工智能、内容创作与高质量讨论的 AI 驱动社区。', 1, 1, '1', 0, 0, 1, 1, '全站默认 SEO 描述，建议 50~120 字。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871522889728, 404753690281521152, 'site.seo.robots', 'Robots 策略', 'index,follow', '0', 'index,follow', 1, 1, '1', 0, 0, 1, 1, '搜索引擎抓取策略，推荐生产环境使用 index,follow。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871539666944, 404753690281521152, 'site.seo.sitemap_enabled', '是否启用网站地图', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '控制是否生成并对外暴露站点 sitemap.xml。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871548055552, 404753690281521152, 'site.seo.default_share_image', '默认分享图', 'https://static.aletheia.com/assets/share-default.png', '0', 'https://static.aletheia.com/assets/share-default.png', 1, 1, '1', 0, 0, 1, 1, '未配置单独分享图时使用的默认分享图片。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871560638464, 404753690373795840, 'site.ui.theme_mode', '默认主题模式', 'system', '0', 'system', 1, 1, '1', 0, 0, 1, 1, '站点默认主题模式。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871573221376, 404753690373795840, 'site.ui.home_layout', '首页布局模式', 'feed', '0', 'feed', 1, 1, '1', 0, 0, 1, 1, '首页默认布局方式。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871585804288, 404753690373795840, 'site.ui.footer_notice', '页脚公告', '理性讨论，友善交流，禁止发布违法违规与侵权内容。', '4', '理性讨论，友善交流，禁止发布违法违规与侵权内容。', 1, 1, '1', 0, 0, 1, 1, '页脚公告文案，支持富文本或多行内容。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871594192896, 404753690373795840, 'site.ui.announcement_enabled', '顶部公告开关', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '控制顶部公告区域是否展示。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871606775808, 404753690373795840, 'site.ui.register_entry_visible', '注册入口可见', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '控制前台页面是否展示注册入口。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871615164416, 404753690373795840, 'site.ui.ai_assistant_entry_visible', 'AI 助手入口可见', '1', '2', '1', 1, 1, '{\"field\":\"ai.assistant.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '控制前台页面是否展示 AI 助手入口。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871627747328, 404753690453487616, 'user.register.enabled', '是否允许注册', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '控制全站用户注册功能是否开放。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871640330240, 404753690453487616, 'user.register.invite_code_required', '是否需要邀请码', '0', '2', '0', 1, 1, '{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '注册时是否必须填写邀请码。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871652913152, 404753690453487616, 'user.register.captcha_required', '注册是否需要验证码', '1', '2', '1', 1, 1, '{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '注册提交时是否必须校验图形或行为验证码。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871665496064, 404753690453487616, 'user.register.email_verify_required', '是否要求邮箱验证', '1', '2', '1', 1, 1, '{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '注册时是否必须完成邮箱验证。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871678078976, 404753690453487616, 'user.register.mobile_verify_required', '是否要求手机号验证', '0', '2', '0', 1, 1, '{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '注册时是否必须完成手机号验证。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871690661888, 404753690453487616, 'user.register.default_role_id', '默认角色Id', '2', '1', '2', 1, 1, '{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '新注册用户默认分配的角色 ID，建议指向普通用户角色。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871703244800, 404753690453487616, 'user.register.nickname_prefix', '默认昵称前缀', '用户', '0', '用户', 1, 1, '{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '系统自动生成昵称时使用的默认前缀。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871715827712, 404753690453487616, 'user.register.username_min_length', '用户名最小长度', '4', '1', '4', 1, 1, '{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '用户名最小长度限制。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871728410624, 404753690453487616, 'user.register.username_max_length', '用户名最大长度', '20', '1', '20', 1, 1, '{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '用户名最大长度限制。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871740993536, 404753690453487616, 'user.register.password_min_length', '密码最小长度', '8', '1', '8', 1, 1, '{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '用户密码最小长度限制。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871753576448, 404753690554150912, 'user.profile.nickname_modify_enabled', '是否允许修改昵称', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许用户主动修改昵称。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871770353664, 404753690554150912, 'user.profile.nickname_modify_interval_days', '昵称修改间隔天数', '30', '1', '30', 1, 1, '{\"field\":\"user.profile.nickname_modify_enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '两次修改昵称之间的最小间隔天数。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871782936576, 404753690554150912, 'user.profile.signature_max_length', '个性签名最大长度', '80', '1', '80', 1, 1, '1', 0, 0, 1, 1, '个性签名最大字符长度限制。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871795519488, 404753690554150912, 'user.profile.avatar_review_required', '头像是否需要审核', '0', '2', '0', 1, 1, '1', 0, 0, 1, 1, '用户上传头像后是否进入审核。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871808102400, 404753690554150912, 'user.profile.bio_review_required', '简介是否需要审核', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '用户简介提交后是否进入审核。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871820685312, 404753690554150912, 'user.profile.default_avatar_url', '默认头像', 'https://static.aletheia.com/assets/default-avatar.png', '0', 'https://static.aletheia.com/assets/default-avatar.png', 1, 1, '1', 0, 0, 1, 1, '未上传头像时展示的默认头像地址。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871833268224, 404753690633842688, 'auth.login.password.enabled', '密码登录开关', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许账号密码登录。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871845851136, 404753690633842688, 'auth.login.email_code.enabled', '邮箱验证码登录开关', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许邮箱验证码登录。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871862628352, 404753690633842688, 'auth.login.sms_code.enabled', '短信验证码登录开关', '0', '2', '0', 1, 1, '1', 0, 0, 1, 1, '是否允许短信验证码登录。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871875211264, 404753690633842688, 'auth.login.oauth.enabled', '第三方登录总开关', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否开启第三方 OAuth 登录能力。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871883599872, 404753690633842688, 'auth.security.max_fail_count', '最大失败次数', '5', '1', '5', 1, 1, '1', 0, 0, 1, 1, '单账号或单终端连续登录失败的最大次数。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871896182784, 404753690633842688, 'auth.security.lock_minutes', '锁定时长(分钟)', '30', '1', '30', 1, 1, '1', 0, 0, 1, 1, '达到失败阈值后的锁定时长，单位分钟。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871904571392, 404753690633842688, 'auth.session.signle_device', '是否单端登录', '0', '2', '0', 1, 1, '1', 0, 0, 1, 1, '是否限制同一账号只能单端在线。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871912960000, 404753690633842688, 'auth.session.access_token_ttl_seconds', 'AccessToken 有效期', '7200', '1', '7200', 1, 1, '1', 0, 0, 1, 1, 'AccessToken 默认有效期，单位秒。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871925542912, 404753690633842688, 'auth.session.refresh_token_ttl_seconds', 'RefreshToken 有效期', '2592000', '1', '2592000', 1, 1, '1', 0, 0, 1, 1, 'RefreshToken 默认有效期，单位秒。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871938125824, 404753690713534464, 'content.post.create.enabled', '是否允许发帖', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许普通用户发帖。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871946514432, 404753690713534464, 'content.post.edit.enabled', '是否允许编辑帖子', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许用户编辑帖子。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871959097344, 404753690713534464, 'content.post.delete.self_enabled', '是否允许用户删除自己帖子', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许用户删除自己发布的帖子。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871971680256, 404753690713534464, 'content.post.title_max_length', '标题最大长度', '120', '1', '120', 1, 1, '1', 0, 0, 1, 1, '帖子标题最大长度限制。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871980068864, 404753690713534464, 'content.post.content_max_length', '正文最大长度', '20000', '1', '20000', 1, 1, '1', 0, 0, 1, 1, '帖子正文最大长度限制。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806871992651776, 404753690713534464, 'content.post.tag_max_count', '标签最大数量', '5', '1', '5', 1, 1, '1', 0, 0, 1, 1, '单篇帖子允许选择的最大标签数量。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872005234688, 404753690713534464, 'content.post.draft_enabled', '是否开启草稿功能', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否开启帖子草稿箱功能。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872013623296, 404753690713534464, 'content.comment.enabled', '是否允许评论', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许评论功能。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872026206208, 404753690713534464, 'content.comment.max_length', '评论最大长度', '1000', '1', '1000', 1, 1, '1', 0, 0, 1, 1, '单条评论最大长度限制。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872038789120, 404753690713534464, 'content.reply.max_depth', '回复层级限制', '3', '1', '3', 1, 1, '1', 0, 0, 1, 1, '评论回复的最大嵌套层级。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872047177728, 404753690793226240, 'content.like.enabled', '是否允许点赞', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许点赞功能。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872063954944, 404753690793226240, 'content.favorite.enabled', '是否允许收藏', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许收藏功能。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872072343552, 404753690793226240, 'content.follow.enabled', '是否允许关注', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许关注功能。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872084926464, 404753690793226240, 'content.report.enabled', '是否允许举报', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许用户举报内容。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872105897984, 404753690793226240, 'content.view_count.enabled', '是否允许计算浏览次数', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否记录并统计内容浏览次数。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872122675200, 404753690793226240, 'content.share.enabled', '是否允许分享', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否允许分享内容。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872139452416, 404753690793226240, 'content.report.reason_options', '举报原因选项', '[\"垃圾广告\",\"色情低俗\",\"违法违规\",\"人身攻击\",\"虚假信息\",\"侵权内容\",\"其他\"]', '3', '[\"垃圾广告\",\"色情低俗\",\"违法违规\",\"人身攻击\",\"虚假信息\",\"侵权内容\",\"其他\"]', 1, 1, '1', 0, 0, 1, 1, '前台举报弹窗可选原因列表，value 建议存 JSON 数组字符串。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872156229632, 404753690872918016, 'moderation.post_review.required', '发帖是否需要审核', '0', '2', '0', 1, 1, '1', 0, 0, 1, 1, '发帖后是否需要人工或系统审核通过才能展示。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872177201152, 404753690872918016, 'moderation.comment_review_required', '评论是否需要审核', '0', '2', '0', 1, 1, '1', 0, 0, 1, 1, '评论发布后是否需要审核。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872193978368, 404753690872918016, 'moderation.sensitive_word.enabled', '需要开启敏感词检测', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否启用敏感词检测。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872214949888, 404753690872918016, 'moderation.auto_block.enabled', '是否开启自动拦截', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '命中高风险规则后是否自动拦截内容。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872235921408, 404753690872918016, 'moderation.ai_review.enabled', '是否开启 AI 审核', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否启用 AI 审核能力。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872256892928, 404753690872918016, 'moderation.ai_review_threshold', 'AI 审核阈值', '80', '1', '80', 1, 1, '{\"field\":\"moderation.ai_review.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, 'AI 审核风险阈值，达到该值时触发拦截或转人工。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872277864448, 404753690872918016, 'moderation.report_auto_hide_threshold', '举报自动隐藏阈值', '3', '1', '3', 1, 1, '{\"field\":\"content.report.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '内容被举报达到该次数后自动隐藏。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872294641664, 404753690872918016, 'moderation.black_ip.enabled', '是否开启 IP 黑名单', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否启用 IP 黑名单拦截。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872311418880, 404753690872918016, 'moderation.black_words_versoin', '敏感词版本号', '1', '1', '1', 1, 1, '{\"field\":\"moderation.sensitive_word.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '敏感词库版本号，每次词库更新后递增。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872328196096, 404753690948415488, 'ai.enabled', '是否启用 AI', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, 'AI 能力总开关。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872344973312, 404753690948415488, 'ai.default.provider_id', '默认服务商Id', '1', '1', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '默认 AI 服务商 ID，建议关联第三方服务商配置表。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872365944832, 404753690948415488, 'ai.default.chat_model', '默认对话模型', 'gpt-4.1-mini', '0', 'gpt-4.1-mini', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '默认对话模型标识。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872378527744, 404753690948415488, 'ai.default.summary_model', '默认摘要模型', 'gpt-4.1-mini', '0', 'gpt-4.1-mini', 1, 1, '{\"conditions\":[{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"},{\"field\":\"ai.summary.enabled\",\"operator\":\"eq\",\"value\":\"1\"}]}', 0, 0, 1, 1, '默认摘要模型标识。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872395304960, 404753690948415488, 'ai.default.mderation_model', '默认审核模型', 'omni-moderation-latest', '0', 'omni-moderation-latest', 1, 1, '{\"conditions\":[{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"},{\"field\":\"moderation.ai_review.enabled\",\"operator\":\"eq\",\"value\":\"1\"}]}', 0, 0, 1, 1, '默认审核模型标识。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872412082176, 404753690948415488, 'ai.default.timeout_ms', 'AI请求超时(毫秒)', '30000', '1', '30000', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, 'AI 请求超时时间，单位毫秒。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872428859392, 404753690948415488, 'ai.request.max_retry', '最大重试次数', '2', '1', '2', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, 'AI 请求失败后的最大重试次数。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872445636608, 404753690948415488, 'ai.request.fallback.enabled', '失败是否回退', '1', '2', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '主模型失败时是否允许自动回退到备用策略。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872462413824, 404753690948415488, 'ai.request.context_max_tokens', '上下文最大 Token', '8192', '1', '8192', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '单次请求允许的最大上下文 Token 数。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872479191040, 404753691032301568, 'ai.summary.enabled', '是否启用 AI 摘要', '1', '2', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '是否启用 AI 摘要功能。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872495968256, 404753691032301568, 'ai.summary.max_input_length', '摘要最大输入长度', '12000', '1', '12000', 1, 1, '{\"conditions\":[{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"},{\"field\":\"ai.summary.enabled\",\"operator\":\"eq\",\"value\":\"1\"}]}', 0, 0, 1, 1, '摘要功能允许处理的最大输入长度。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872516939776, 404753691032301568, 'ai.rewrite.enabled', '是否启用 AI 润色', '1', '2', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '是否启用 AI 润色能力。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872537911296, 404753691032301568, 'ai.tagging.enabled', '是否启用 AI 标签推荐', '1', '2', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '是否启用 AI 标签推荐。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872558882816, 404753691032301568, 'ai.qa.enabled', '是否启用 AI 问答', '1', '2', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '是否启用 AI 问答功能。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872579854336, 404753691032301568, 'ai.assistant.enabled', '是否启用 AI助手', '1', '2', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '是否启用站内 AI 助手。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872592437248, 404753691032301568, 'ai.assitant.system_prompt', '助手系统提示词', '你是 Aletheia 社区的智能助手，需要以专业、友善、准确的方式回答用户问题，并遵守社区规范。', '4', '你是 Aletheia 社区的智能助手，需要以专业、友善、准确的方式回答用户问题，并遵守社区规范。', 1, 1, '{\"conditions\":[{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"},{\"field\":\"ai.assistant.enabled\",\"operator\":\"eq\",\"value\":\"1\"}]}', 0, 0, 1, 1, 'AI 助手系统提示词，用于约束助手人设与回答策略。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872605020160, 404753691032301568, 'ai.post_generate.enabled', '是否启用 AI 生成帖子', '1', '2', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '是否启用 AI 生成帖子草稿。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872617603072, 404753691032301568, 'ai.comment_suggest.enabled', '是否启用 AI 评论建议', '1', '2', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '是否启用 AI 评论建议。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872630185984, 404753691032301568, 'ai.output.watermark.enabled', '是否启用 AI 生成内容标识', '1', '2', '1', 1, 1, '{\"field\":\"ai.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, 'AI 生成内容是否自动添加 AI 标识或水印。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872642768896, 404753691107799040, 'upload.image.max_size_mb', '图片最大大小(单位: MB)', '10', '1', '10', 1, 1, '1', 0, 0, 1, 1, '图片上传最大大小，单位 MB。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872655351808, 404753691107799040, 'upload.video.max_size_mb', '视频最大大小(单位: MB)', '200', '1', '200', 1, 1, '1', 0, 0, 1, 1, '视频上传最大大小，单位 MB。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872667934720, 404753691107799040, 'upload.file.max_size_mb', '文件最大大小(单位: MB)', '50', '1', '50', 1, 1, '1', 0, 0, 1, 1, '通用文件上传最大大小，单位 MB。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872714072064, 404753691107799040, 'upload.image.allowed_exts', '图片允许后缀', '[\"jpg\",\"jpeg\",\"png\",\"gif\",\"webp\",\"svg\"]', '3', '[\"jpg\",\"jpeg\",\"png\",\"gif\",\"webp\",\"svg\"]', 1, 1, '1', 0, 0, 1, 1, '允许上传的图片后缀列表，value 建议存 JSON 数组字符串。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872739237888, 404753691107799040, 'upload.video.allowed_exts', '视频允许后缀', '[\"mp4\",\"mov\",\"webm\",\"m4v\"]', '3', '[\"mp4\",\"mov\",\"webm\",\"m4v\"]', 1, 1, '1', 0, 0, 1, 1, '允许上传的视频后缀列表，value 建议存 JSON 数组字符串。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872756015104, 404753691107799040, 'upload.file.allowed_exts', '文件允许后缀', '[\"pdf\",\"doc\",\"docx\",\"xls\",\"xlsx\",\"ppt\",\"pptx\",\"zip\"]', '3', '[\"pdf\",\"doc\",\"docx\",\"xls\",\"xlsx\",\"ppt\",\"pptx\",\"zip\"]', 1, 1, '1', 0, 0, 1, 1, '允许上传的通用文件后缀列表，value 建议存 JSON 数组字符串。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872772792320, 404753691107799040, 'upload.image.compress.enabled', '是否开启图片压缩', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否对上传图片进行压缩处理。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872852484096, 404753691107799040, 'upload.storage.public_domain', '资源访问域名', 'https://static.aletheia.com', '0', 'https://static.aletheia.com', 1, 1, '1', 0, 0, 1, 1, '对象存储或静态资源访问域名。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872877649920, 404753691107799040, 'upload.audit_required', '上传文件是否审核', '0', '2', '0', 1, 1, '1', 0, 0, 1, 1, '上传的文件资源是否需要审核后才能使用。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872894427136, 404753691187490816, 'notify.site_message.enabled', '是否开启站内信', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否启用站内信通知。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872911204352, 404753691187490816, 'notify.email.enabled', '是否开启邮件通知', '1', '2', '1', 1, 1, '1', 0, 0, 1, 1, '是否启用邮件通知。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872923787264, 404753691187490816, 'notify.sms.enabled', '是否开启短信通知', '0', '2', '0', 1, 1, '1', 0, 0, 1, 1, '是否启用短信通知。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872936370176, 404753691187490816, 'notify.register.walcome.enabled', '是否开启注册欢迎通知', '1', '2', '1', 1, 1, '{\"conditions\":[{\"field\":\"user.register.enabled\",\"operator\":\"eq\",\"value\":\"1\"},{\"field\":\"notify.site_message.enabled\",\"operator\":\"eq\",\"value\":\"1\"}]}', 0, 0, 1, 1, '新用户注册成功后是否发送欢迎通知。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872948953088, 404753691187490816, 'notify.post_review_result.enabled', '是否开启审核结果通知', '1', '2', '1', 1, 1, '{\"field\":\"moderation.post_review.required\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '帖子审核完成后是否向作者发送结果通知。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872961536000, 404753691187490816, 'notify.comment_reply.enabled', '是否开启评论回复通知', '1', '2', '1', 1, 1, '{\"field\":\"content.comment.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '收到评论回复时是否发送通知。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872974118912, 404753691187490816, 'notify.like.enabled', '是否开启点赞通知', '1', '2', '1', 1, 1, '{\"field\":\"content.like.enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '内容被点赞时是否发送通知。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806872990896128, 404753691187490816, 'notify.system_announcement.enabled', '是否开启系统公告通知', '1', '2', '1', 1, 1, '{\"field\":\"site.ui.announcement_enabled\",\"operator\":\"eq\",\"value\":\"1\"}', 0, 0, 1, 1, '系统公告发布时是否向用户发送通知。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806873007673344, 404753691279765504, 'argeement.user_terms', '用户协议', '欢迎使用 Aletheia AI 社区。在使用本平台服务前，请认真阅读并遵守用户协议相关条款。', '4', '欢迎使用 Aletheia AI 社区。在使用本平台服务前，请认真阅读并遵守用户协议相关条款。', 1, 1, '1', 0, 0, 1, 1, '用户协议正文，建议使用富文本格式维护。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806873024450560, 404753691279765504, 'argeement.privacy_policy', '隐私政策', '我们重视并保护您的个人信息安全，将按照隐私政策收集、使用和存储相关数据。', '4', '我们重视并保护您的个人信息安全，将按照隐私政策收集、使用和存储相关数据。', 1, 1, '1', 0, 0, 1, 1, '隐私政策正文，建议使用富文本格式维护。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806873041227776, 404753691279765504, 'argeement.community_rules', '社区公约', '请保持友善、理性交流，禁止发布违法违规、侵权、骚扰或恶意攻击内容。', '4', '请保持友善、理性交流，禁止发布违法违规、侵权、骚扰或恶意攻击内容。', 1, 1, '1', 0, 0, 1, 1, '社区公约正文，建议在前台提供独立查看页。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806873062199296, 404753691279765504, 'argeement.copyright_notice', '版权声明', '平台尊重原创与知识产权，未经授权请勿转载、搬运或发布侵权内容。', '4', '平台尊重原创与知识产权，未经授权请勿转载、搬运或发布侵权内容。', 1, 1, '1', 0, 0, 1, 1, '版权声明正文。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404806873083170816, 404753691279765504, 'argeement.ai_content_notice', 'AI 内容说明', '平台部分内容可能由 AI 生成或参与生成，请用户注意甄别并理性参考。', '4', '平台部分内容可能由 AI 生成或参与生成，请用户注意甄别并理性参考。', 1, 1, '1', 0, 0, 1, 1, 'AI 内容说明，用于解释平台 AI 参与生成的内容标识与责任边界。', NULL, NULL, '2026-04-23 14:18:59', '2026-04-23 14:18:59', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406567283952164864, 406565421840572416, 'email.smtp.host', '邮件服务器地址', 'smtp.example.com', '0', 'smtp.example.com', 1, 1, '0', 0, 0, 1, 1, '用于配置邮件发送的SMTP服务器地址', NULL, NULL, '2026-04-28 10:54:14', '2026-04-28 10:54:14', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406567556758085632, 406565421840572416, 'email.smtp.port', '邮件服务器端口', '587', '1', '587', 1, 1, '0', 0, 0, 1, 1, '用于配置邮件发送的SMTP服务器端口', NULL, NULL, '2026-04-28 10:55:19', '2026-04-28 10:55:19', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406568179805167616, 406565421840572416, 'email.smtp.username', '邮件账户用户名', 'your_email@example.com', '0', 'your_email@example.com', 1, 1, '0', 0, 0, 1, 1, '用于配置邮件发送的SMTP账户用户名', NULL, NULL, '2026-04-28 10:57:48', '2026-04-28 10:57:48', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406568348302942208, 406565421840572416, 'email.smtp.password', '邮件账户密码', 'your_password', '0', 'your_password', 1, 1, '0', 0, 0, 1, 1, '用于配置邮件发送的SMTP账户密码', NULL, NULL, '2026-04-28 10:58:28', '2026-04-28 10:58:28', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406568665216163840, 406565421840572416, 'email.sender', '邮件发送人邮箱', 'your_email@example.com', '0', 'your_email@example.com', 1, 1, '0', 0, 0, 1, 1, '用于配置邮件发送的发件人邮箱', NULL, NULL, '2026-04-28 10:59:43', '2026-04-28 10:59:43', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406573331370975232, 406565625738272768, 'sms.provider', '短信服务提供商', '阿里云', '0', '阿里云', 1, 1, '0', 0, 0, 1, 1, '当前使用的短信服务提供商，如：\'阿里云\'、\'腾讯云\'等', NULL, NULL, '2026-04-28 11:18:16', '2026-04-28 11:18:16', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406573607444258816, 406565625738272768, 'sms.accessKeyId', 'AccessKeyId', 'your_access_key_id', '0', 'your_access_key_id', 1, 1, '0', 0, 0, 1, 1, '短信服务的AccessKeyId', NULL, NULL, '2026-04-28 11:19:22', '2026-04-28 11:19:22', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406573680978796544, 406565625738272768, 'sms.accessKeySecret', 'AccessKeySecret', 'your_access_key_secret', '0', 'your_access_key_secret', 1, 1, '0', 0, 0, 1, 1, '短信服务的AccessKeySecret', NULL, NULL, '2026-04-28 11:19:39', '2026-04-28 11:19:39', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406576439937441792, 406565625738272768, 'sms.signName', '短信签名', 'your_sms_sign_name', '0', 'your_sms_sign_name', 1, 1, '0', 0, 0, 1, 1, '短信签名', NULL, NULL, '2026-04-28 11:30:37', '2026-04-28 11:30:37', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406576840413782016, 406565625738272768, 'sms.templateCode', '短信模版Id', 'your_sms_template_code', '0', 'your_sms_template_code', 1, 1, '0', 0, 0, 1, 1, '短信模版Id', NULL, NULL, '2026-04-28 11:32:13', '2026-04-28 11:32:13', 0);
INSERT INTO `al_config` (`id`, `group_id`, `key`, `name`, `value`, `value_type`, `default_value`, `required_flag`, `editable_flag`, `visible`, `encrypted_flag`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406577085080117248, 406565625738272768, 'sms.extra', '额外配置', 'null', '0', 'null', 1, 1, '0', 0, 0, 1, 1, '短信服务额外配置（如某县提供商特定的配置项）', NULL, NULL, '2026-04-28 11:33:11', '2026-04-28 11:33:11', 0);
COMMIT;

-- ----------------------------
-- Table structure for al_config_group
-- ----------------------------
DROP TABLE IF EXISTS `al_config_group`;
CREATE TABLE `al_config_group` (
  `id` bigint NOT NULL COMMENT '配置组Id',
  `key` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分组唯一标识',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分组名称',
  `description` varchar(255) DEFAULT NULL COMMENT '分组描述',
  `sort` int NOT NULL DEFAULT '0' COMMENT '排序编号',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态：0禁用，1启用',
  `built_in` tinyint NOT NULL DEFAULT '0' COMMENT '是否内置：0否，1是',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `created_by` bigint DEFAULT NULL COMMENT '创建人',
  `updated_by` bigint DEFAULT NULL COMMENT '更新人',
  `created_at` datetime DEFAULT NULL COMMENT '创建时间',
  `updated_at` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_group_key` (`key`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='配置分组表';

-- ----------------------------
-- Records of al_config_group
-- ----------------------------
BEGIN;
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753689786593280, 'site.basic', '站点基础设置', '站点名称、LOGO、域名、备案号等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753690281521152, 'site.seo', 'SEO设置', '标题模版、关键词、描述、robots等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753690373795840, 'site.ui', '前台展示', '首页布局、主题、页脚文案导航开关等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753690453487616, 'user.register', '用户注册设置', '是否运行注册、邀请码、验证码、默认角色等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753690554150912, 'user.profile', '用户资料设置', '昵称规则、头像规则、签名长度、资料可见范围等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753690633842688, 'auth.control', '认证与登录控制', '登录方式开关、失败限制、会话策略等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753690713534464, 'content.publish', '内容发布设置', '发帖、评论、编辑、删除、草稿、标签等规则', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753690793226240, 'content.interact', '内容互动设置', '点赞、收藏、关注、举报、浏览计数等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753690872918016, 'moderation', '风控于审核设置', '敏感词、人工审核、AI 审核阈值、黑名单等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753690948415488, 'ai.basic', 'AI 基础设置', 'AI 总开关、默认服务商、默认模型、超时重试等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753691032301568, 'ai.feature', 'AI功能设置', 'AI 摘要润色、标签、问答、助手、生成规则等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753691107799040, 'upload.storage', '上传于存储设置', '文件类型、大小、图片压缩、对象存储访问域名等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753691187490816, 'notification', '消息通知设置', '站内信、邮件、短小、系统通知模板开关等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753691279765504, 'agreement', '协议于法律设置', '用户协议、隐私政策、社区公约、版权声明等', 0, 1, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753691367845888, 'operation.policy', '运营策略设置', '积分、经验、等级、签到、勋章等', 0, 0, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (404753691455926272, 'third.party', '第三方接入设置', 'OAuth登录开关、回调地址、跳转策略等', 0, 0, 1, '', NULL, NULL, '2026-04-23 10:47:40', '2026-04-23 10:47:40', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406565421840572416, 'email', '邮件服务配置', '邮件服务相关配置，包括SMTP服务器、账户和发送配置', 0, 1, 1, '用于配置邮件发送服务的 SMTP服务器、账户等相关信息', NULL, NULL, '2026-04-28 10:46:50', '2026-04-28 10:46:50', 0);
INSERT INTO `al_config_group` (`id`, `key`, `name`, `description`, `sort`, `status`, `built_in`, `remark`, `created_by`, `updated_by`, `created_at`, `updated_at`, `deleted`) VALUES (406565625738272768, 'sms', '短信服务配置', '短信服务相关配置', 0, 1, 1, '用于配置短信发送服务的相关信息', NULL, NULL, '2026-04-28 10:47:39', '2026-04-28 10:47:39', 0);
COMMIT;

-- ----------------------------
-- Table structure for al_config_log
-- ----------------------------
DROP TABLE IF EXISTS `al_config_log`;
CREATE TABLE `al_config_log` (
  `id` bigint NOT NULL COMMENT '记录Id',
  `config_id` bigint NOT NULL COMMENT '配置Id',
  `config_key` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '配置键',
  `old_value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '旧值',
  `new_value` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '新值',
  `changed_by` bigint DEFAULT NULL COMMENT '修改人',
  `reason` varchar(255) DEFAULT NULL COMMENT '修改原因',
  `changed_at` datetime DEFAULT NULL COMMENT '修改时间',
  `client_ip` varchar(64) DEFAULT NULL COMMENT '操作IP',
  `version` int NOT NULL COMMENT '历史版本',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  KEY `idx_config_id` (`config_id`),
  KEY `idx_config_key` (`config_key`),
  KEY `idx_changed_at` (`changed_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='配置变更记录表';

-- ----------------------------
-- Records of al_config_log
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for al_config_version
-- ----------------------------
DROP TABLE IF EXISTS `al_config_version`;
CREATE TABLE `al_config_version` (
  `config_id` bigint NOT NULL COMMENT '配置Id',
  `version` int NOT NULL COMMENT '最新版本',
  PRIMARY KEY (`config_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='配置版本表';

-- ----------------------------
-- Records of al_config_version
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for al_notice
-- ----------------------------
DROP TABLE IF EXISTS `al_notice`;
CREATE TABLE `al_notice` (
  `id` bigint NOT NULL COMMENT '通知',
  `business_type` varchar(64) NOT NULL COMMENT '业务类型',
  `channel` varchar(32) NOT NULL COMMENT '渠道',
  `receiver` varchar(128) NOT NULL COMMENT '接收用户',
  `template_code` varchar(64) DEFAULT NULL COMMENT '模版编码',
  `title` varchar(255) DEFAULT NULL COMMENT '标题（邮件）',
  `content` text COMMENT '发送内容',
  `params_json` json DEFAULT NULL COMMENT '模版参数 Json',
  `provider` varchar(64) DEFAULT NULL COMMENT '提供商',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '状态：0-待发送，1-发送成功，2-发送失败',
  `response_message` varchar(1000) DEFAULT NULL COMMENT '响应消息',
  `send_at` datetime DEFAULT NULL COMMENT '发送时间',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '是否删除：0-否，1-是',
  PRIMARY KEY (`id`),
  KEY `idx_status_retry` (`status`),
  KEY `idx_receiver` (`receiver`),
  KEY `idx_business_type` (`business_type`),
  KEY `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='通知表';

-- ----------------------------
-- Records of al_notice
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for al_notice_template
-- ----------------------------
DROP TABLE IF EXISTS `al_notice_template`;
CREATE TABLE `al_notice_template` (
  `id` bigint NOT NULL COMMENT '模版Id',
  `code` varchar(64) NOT NULL COMMENT '模版唯一编码',
  `name` varchar(128) NOT NULL COMMENT '模版名称',
  `channel` varchar(32) NOT NULL COMMENT '通知渠道',
  `business_type` varchar(64) DEFAULT NULL COMMENT '业务类型',
  `title` varchar(255) DEFAULT NULL COMMENT '标题',
  `content` text NOT NULL COMMENT '模版内容，占位符格式：${code}',
  `lang` varchar(16) DEFAULT 'zh-CN' COMMENT '语言标识',
  `status` tinyint NOT NULL DEFAULT '1' COMMENT '状态：0-禁用，1-启用',
  `built_in` tinyint NOT NULL DEFAULT '0' COMMENT '是否内置：0-否，1-是',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `created_by` bigint DEFAULT NULL COMMENT '创建用户',
  `updated_by` bigint DEFAULT NULL COMMENT '更新用户',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '是否删除：0-否，1-是',
  PRIMARY KEY (`id`),
  KEY `uk_code` (`code`),
  KEY `idx_channel` (`channel`),
  KEY `idx_business_type` (`business_type`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='通知模版表';

-- ----------------------------
-- Records of al_notice_template
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for al_user
-- ----------------------------
DROP TABLE IF EXISTS `al_user`;
CREATE TABLE `al_user` (
  `id` bigint NOT NULL COMMENT '用户Id',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `nickname` varchar(50) NOT NULL COMMENT '昵称',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱地址',
  `mobile` varchar(30) DEFAULT NULL COMMENT '手机号',
  `status` tinyint NOT NULL COMMENT '状态：0-禁用，1-正常，2-冻结，3-注销',
  `register_source` varchar(30) DEFAULT NULL COMMENT '注册来源',
  `register_ip` varchar(64) DEFAULT NULL COMMENT '注册Ip',
  `last_login_at` datetime DEFAULT NULL COMMENT '最后登录时间',
  `last_login_ip` varchar(64) DEFAULT NULL COMMENT '最后登录Ip',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_at` datetime NOT NULL COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '是否删除：0-否，1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`),
  UNIQUE KEY `uk_email` (`email`),
  UNIQUE KEY `uk_mobile` (`mobile`),
  KEY `idx_status` (`status`),
  KEY `idx_created_at` (`created_at`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';

-- ----------------------------
-- Records of al_user
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for al_user_follow
-- ----------------------------
DROP TABLE IF EXISTS `al_user_follow`;
CREATE TABLE `al_user_follow` (
  `id` bigint NOT NULL COMMENT '主键Id',
  `user_id` bigint NOT NULL COMMENT '关注用户Id',
  `target_user_id` bigint NOT NULL COMMENT '被关注用户Id',
  `status` tinyint NOT NULL COMMENT '状态：0-取消，1-关注',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_target` (`user_id`,`target_user_id`),
  KEY `idx_target_user_id` (`target_user_id`),
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户关注表';

-- ----------------------------
-- Records of al_user_follow
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for al_user_notice
-- ----------------------------
DROP TABLE IF EXISTS `al_user_notice`;
CREATE TABLE `al_user_notice` (
  `id` bigint NOT NULL COMMENT '消息Id',
  `user_id` bigint NOT NULL COMMENT '用户Id',
  `business_type` varchar(64) DEFAULT NULL COMMENT '业务类型',
  `title` varchar(255) NOT NULL COMMENT '标题',
  `content` text NOT NULL COMMENT '内容',
  `read_flag` tinyint NOT NULL DEFAULT '0' COMMENT '是否已读：0-未读，1-已读',
  `read_time` datetime DEFAULT NULL COMMENT '阅读时间',
  `jump_url` varchar(500) DEFAULT NULL COMMENT '跳转链接',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '是否删除：0-否，1-是',
  PRIMARY KEY (`id`),
  KEY `idx_user_read` (`user_id`,`read_flag`),
  KEY `idx_user_time` (`user_id`,`created_at`),
  KEY `idx_business_type` (`business_type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户消息表';

-- ----------------------------
-- Records of al_user_notice
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for al_user_profile
-- ----------------------------
DROP TABLE IF EXISTS `al_user_profile`;
CREATE TABLE `al_user_profile` (
  `id` bigint NOT NULL COMMENT '资料Id',
  `user_id` bigint NOT NULL COMMENT '用户Id',
  `nickname` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '昵称',
  `avatar` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '头像URL',
  `gender` tinyint DEFAULT '0' COMMENT '性别：0-未知，1-男，2-女',
  `birthday` date DEFAULT NULL COMMENT '生日',
  `signature` varchar(255) DEFAULT NULL COMMENT '个性签名',
  `location` varchar(100) DEFAULT NULL COMMENT '所在地',
  `website` varchar(255) DEFAULT NULL COMMENT '个人网站',
  `company` varchar(100) DEFAULT NULL COMMENT '公司/组织',
  `position` varchar(100) DEFAULT NULL COMMENT '职位',
  `education` varchar(100) DEFAULT NULL COMMENT '教育经历',
  `interests` json DEFAULT NULL COMMENT '兴趣标签',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '是否删除：0-否，1-是',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户资料表';

-- ----------------------------
-- Records of al_user_profile
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for al_user_security
-- ----------------------------
DROP TABLE IF EXISTS `al_user_security`;
CREATE TABLE `al_user_security` (
  `id` bigint NOT NULL COMMENT '信息Id',
  `user_id` bigint NOT NULL COMMENT '用户Id',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '密码',
  `password_updated_at` datetime DEFAULT NULL COMMENT '密码更新时间',
  `email_verified` tinyint NOT NULL DEFAULT '0' COMMENT '是否验证邮箱',
  `mobile_verified` tinyint NOT NULL DEFAULT '0' COMMENT '是否验证手机号',
  `real_name_verified` tinyint NOT NULL DEFAULT '0' COMMENT '是否实名验证',
  `login_fail_count` int NOT NULL DEFAULT '0' COMMENT '连续登录失败次数',
  `locked_until` datetime DEFAULT NULL COMMENT '锁定截止时间',
  `created_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updated_at` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted` tinyint NOT NULL DEFAULT '0' COMMENT '是否删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户安全信息表';

-- ----------------------------
-- Records of al_user_security
-- ----------------------------
BEGIN;
COMMIT;

-- ----------------------------
-- Table structure for undo_log
-- ----------------------------
DROP TABLE IF EXISTS `undo_log`;
CREATE TABLE `undo_log` (
  `branch_id` bigint NOT NULL COMMENT 'branch transaction id',
  `xid` varchar(128) NOT NULL COMMENT 'global transaction id',
  `context` varchar(128) NOT NULL COMMENT 'undo_log context,such as serialization',
  `rollback_info` longblob NOT NULL COMMENT 'rollback info',
  `log_status` int NOT NULL COMMENT '0:normal status,1:defense status',
  `log_created` datetime(6) NOT NULL COMMENT 'create datetime',
  `log_modified` datetime(6) NOT NULL COMMENT 'modify datetime',
  UNIQUE KEY `ux_undo_log` (`xid`,`branch_id`),
  KEY `ix_log_created` (`log_created`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='AT transaction mode undo table';

-- ----------------------------
-- Records of undo_log
-- ----------------------------
BEGIN;
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
