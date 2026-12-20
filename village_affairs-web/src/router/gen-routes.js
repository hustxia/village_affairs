/* eslint-disable */
// 该文件由代码生成器自动维护，请勿手工编辑。
// 菜单树以 village_affairs.sys_menu 为准重建（业务域/页面分组）。
import Layout from '@/layout/index.vue'
import { h } from 'vue'
import { RouterView } from 'vue-router'
const GroupView = { name: 'GroupView', render: () => h(RouterView) }

export default [
  {
    path: '/village_affairs',
    component: Layout,
    meta: { title: '智慧村务管理系统', i18nKey: 'menu.village_affairs' },
    children: [
      {
        path: 'base',
        component: GroupView,
        meta: { title: '基础数据', i18nKey: 'menu.village_affairs.base' },
        children: [
          {
            path: 'village_area/list',
            name: 'VillageArea',
            component: () => import('@/views/village_area/index.vue'),
            meta: { title: '村组区划', i18nKey: 'menu.village_affairs.base.village_area' }
          },
          {
            path: 'village_household/list',
            name: 'VillageHousehold',
            component: () => import('@/views/village_household/index.vue'),
            meta: { title: '户籍户档案', i18nKey: 'menu.village_affairs.base.village_household' }
          },
          {
            path: 'village_resident/list',
            name: 'VillageResident',
            component: () => import('@/views/village_resident/index.vue'),
            meta: { title: '村民人口档案', i18nKey: 'menu.village_affairs.base.village_resident' }
          },
          {
            path: 'village_resident_relation/list',
            name: 'VillageResidentRelation',
            component: () => import('@/views/village_resident_relation/index.vue'),
            meta: { title: '家庭成员关系', i18nKey: 'menu.village_affairs.base.village_resident_relation' }
          },
          {
            path: 'village_population_change/list',
            name: 'VillagePopulationChange',
            component: () => import('@/views/village_population_change/index.vue'),
            meta: { title: '人口变动记录', i18nKey: 'menu.village_affairs.base.village_population_change' }
          },
          {
            path: 'village_special_group/list',
            name: 'VillageSpecialGroup',
            component: () => import('@/views/village_special_group/index.vue'),
            meta: { title: '特殊群体台账', i18nKey: 'menu.village_affairs.base.village_special_group' }
          },
          {
            path: 'village_enterprise/list',
            name: 'VillageEnterprise',
            component: () => import('@/views/village_enterprise/index.vue'),
            meta: { title: '村集体经营主体', i18nKey: 'menu.village_affairs.base.village_enterprise' }
          }
        ]
      },
      {
        path: 'land',
        component: GroupView,
        meta: { title: '房屋土地', i18nKey: 'menu.village_affairs.land' },
        children: [
          {
            path: 'village_house/list',
            name: 'VillageHouse',
            component: () => import('@/views/village_house/index.vue'),
            meta: { title: '农村房屋台账', i18nKey: 'menu.village_affairs.land.village_house' }
          },
          {
            path: 'village_land_parcel/list',
            name: 'VillageLandParcel',
            component: () => import('@/views/village_land_parcel/index.vue'),
            meta: { title: '土地确权地块', i18nKey: 'menu.village_affairs.land.village_land_parcel' }
          },
          {
            path: 'village_land_contract/list',
            name: 'VillageLandContract',
            component: () => import('@/views/village_land_contract/index.vue'),
            meta: { title: '土地承包合同', i18nKey: 'menu.village_affairs.land.village_land_contract' }
          },
          {
            path: 'village_land_transfer/list',
            name: 'VillageLandTransfer',
            component: () => import('@/views/village_land_transfer/index.vue'),
            meta: { title: '土地流转备案', i18nKey: 'menu.village_affairs.land.village_land_transfer' }
          }
        ]
      },
      {
        path: 'grid',
        component: GroupView,
        meta: { title: '网格档案', i18nKey: 'menu.village_affairs.grid' },
        children: [
          {
            path: 'village_grid/list',
            name: 'VillageGrid',
            component: () => import('@/views/village_grid/index.vue'),
            meta: { title: '治理网格', i18nKey: 'menu.village_affairs.grid.village_grid' }
          },
          {
            path: 'village_grid_member/list',
            name: 'VillageGridMember',
            component: () => import('@/views/village_grid_member/index.vue'),
            meta: { title: '网格员管理', i18nKey: 'menu.village_affairs.grid.village_grid_member' }
          },
          {
            path: 'village_grid_event/list',
            name: 'VillageGridEvent',
            component: () => import('@/views/village_grid_event/index.vue'),
            meta: { title: '网格事件上报', i18nKey: 'menu.village_affairs.grid.village_grid_event' }
          },
          {
            path: 'village_archive/list',
            name: 'VillageArchive',
            component: () => import('@/views/village_archive/index.vue'),
            meta: { title: '村务档案目录', i18nKey: 'menu.village_affairs.grid.village_archive' }
          },
          {
            path: 'village_archive_file/list',
            name: 'VillageArchiveFile',
            component: () => import('@/views/village_archive_file/index.vue'),
            meta: { title: '档案附件清单', i18nKey: 'menu.village_affairs.grid.village_archive_file' }
          },
          {
            path: 'village_archive_borrow/list',
            name: 'VillageArchiveBorrow',
            component: () => import('@/views/village_archive_borrow/index.vue'),
            meta: { title: '档案借阅登记', i18nKey: 'menu.village_affairs.grid.village_archive_borrow' }
          }
        ]
      },
      {
        path: 'party',
        component: GroupView,
        meta: { title: '党建管理', i18nKey: 'menu.village_affairs.party' },
        children: [
          {
            path: 'village_party_org/list',
            name: 'VillagePartyOrg',
            component: () => import('@/views/village_party_org/index.vue'),
            meta: { title: '村党组织', i18nKey: 'menu.village_affairs.party.village_party_org' }
          },
          {
            path: 'village_party_member/list',
            name: 'VillagePartyMember',
            component: () => import('@/views/village_party_member/index.vue'),
            meta: { title: '党员档案', i18nKey: 'menu.village_affairs.party.village_party_member' }
          },
          {
            path: 'village_party_member_change/list',
            name: 'VillagePartyMemberChange',
            component: () => import('@/views/village_party_member_change/index.vue'),
            meta: { title: '党员组织关系变动', i18nKey: 'menu.village_affairs.party.village_party_member_change' }
          },
          {
            path: 'village_party_meeting/list',
            name: 'VillagePartyMeeting',
            component: () => import('@/views/village_party_meeting/index.vue'),
            meta: { title: '三会一课记录', i18nKey: 'menu.village_affairs.party.village_party_meeting' }
          },
          {
            path: 'village_party_activity/list',
            name: 'VillagePartyActivity',
            component: () => import('@/views/village_party_activity/index.vue'),
            meta: { title: '主题党日活动', i18nKey: 'menu.village_affairs.party.village_party_activity' }
          },
          {
            path: 'village_party_learning/list',
            name: 'VillagePartyLearning',
            component: () => import('@/views/village_party_learning/index.vue'),
            meta: { title: '党员学习记录', i18nKey: 'menu.village_affairs.party.village_party_learning' }
          },
          {
            path: 'village_party_fee/list',
            name: 'VillagePartyFee',
            component: () => import('@/views/village_party_fee/index.vue'),
            meta: { title: '党费缴纳记录', i18nKey: 'menu.village_affairs.party.village_party_fee' }
          },
          {
            path: 'village_party_assess/list',
            name: 'VillagePartyAssess',
            component: () => import('@/views/village_party_assess/index.vue'),
            meta: { title: '党员民主评议', i18nKey: 'menu.village_affairs.party.village_party_assess' }
          },
          {
            path: 'village_party_volunteer/list',
            name: 'VillagePartyVolunteer',
            component: () => import('@/views/village_party_volunteer/index.vue'),
            meta: { title: '党员志愿服务', i18nKey: 'menu.village_affairs.party.village_party_volunteer' }
          }
        ]
      },
      {
        path: 'openness',
        component: GroupView,
        meta: { title: '村务公开', i18nKey: 'menu.village_affairs.openness' },
        children: [
          {
            path: 'village_disclosure/list',
            name: 'VillageDisclosure',
            component: () => import('@/views/village_disclosure/index.vue'),
            meta: { title: '三务公开信息', i18nKey: 'menu.village_affairs.openness.village_disclosure' }
          },
          {
            path: 'village_disclosure_file/list',
            name: 'VillageDisclosureFile',
            component: () => import('@/views/village_disclosure_file/index.vue'),
            meta: { title: '公开信息附件', i18nKey: 'menu.village_affairs.openness.village_disclosure_file' }
          },
          {
            path: 'village_disclosure_feedback/list',
            name: 'VillageDisclosureFeedback',
            component: () => import('@/views/village_disclosure_feedback/index.vue'),
            meta: { title: '公开意见反馈', i18nKey: 'menu.village_affairs.openness.village_disclosure_feedback' }
          },
          {
            path: 'village_meeting/list',
            name: 'VillageMeeting',
            component: () => import('@/views/village_meeting/index.vue'),
            meta: { title: '村民代表会议', i18nKey: 'menu.village_affairs.openness.village_meeting' }
          },
          {
            path: 'village_motion/list',
            name: 'VillageMotion',
            component: () => import('@/views/village_motion/index.vue'),
            meta: { title: '村民议议案', i18nKey: 'menu.village_affairs.openness.village_motion' }
          },
          {
            path: 'village_vote/list',
            name: 'VillageVote',
            component: () => import('@/views/village_vote/index.vue'),
            meta: { title: '民主表决事项', i18nKey: 'menu.village_affairs.openness.village_vote' }
          },
          {
            path: 'village_vote_record/list',
            name: 'VillageVoteRecord',
            component: () => import('@/views/village_vote_record/index.vue'),
            meta: { title: '表决明细记录', i18nKey: 'menu.village_affairs.openness.village_vote_record' }
          }
        ]
      },
      {
        path: 'dispute',
        component: GroupView,
        meta: { title: '矛盾调解', i18nKey: 'menu.village_affairs.dispute' },
        children: [
          {
            path: 'village_dispute/list',
            name: 'VillageDispute',
            component: () => import('@/views/village_dispute/index.vue'),
            meta: { title: '矛盾纠纷案件', i18nKey: 'menu.village_affairs.dispute.village_dispute' }
          },
          {
            path: 'village_dispute_mediator/list',
            name: 'VillageDisputeMediator',
            component: () => import('@/views/village_dispute_mediator/index.vue'),
            meta: { title: '人民调解员档案', i18nKey: 'menu.village_affairs.dispute.village_dispute_mediator' }
          },
          {
            path: 'village_dispute_record/list',
            name: 'VillageDisputeRecord',
            component: () => import('@/views/village_dispute_record/index.vue'),
            meta: { title: '纠纷调解记录', i18nKey: 'menu.village_affairs.dispute.village_dispute_record' }
          },
          {
            path: 'village_dispute_visit/list',
            name: 'VillageDisputeVisit',
            component: () => import('@/views/village_dispute_visit/index.vue'),
            meta: { title: '调解结案回访', i18nKey: 'menu.village_affairs.dispute.village_dispute_visit' }
          }
        ]
      },
      {
        path: 'assets',
        component: GroupView,
        meta: { title: '三资管理', i18nKey: 'menu.village_affairs.assets' },
        children: [
          {
            path: 'village_asset/list',
            name: 'VillageAsset',
            component: () => import('@/views/village_asset/index.vue'),
            meta: { title: '村集体固定资产', i18nKey: 'menu.village_affairs.assets.village_asset' }
          },
          {
            path: 'village_asset_change/list',
            name: 'VillageAssetChange',
            component: () => import('@/views/village_asset_change/index.vue'),
            meta: { title: '资产变动登记', i18nKey: 'menu.village_affairs.assets.village_asset_change' }
          },
          {
            path: 'village_asset_inventory/list',
            name: 'VillageAssetInventory',
            component: () => import('@/views/village_asset_inventory/index.vue'),
            meta: { title: '资产盘点记录', i18nKey: 'menu.village_affairs.assets.village_asset_inventory' }
          },
          {
            path: 'village_resource/list',
            name: 'VillageResource',
            component: () => import('@/views/village_resource/index.vue'),
            meta: { title: '村集体资源性资产', i18nKey: 'menu.village_affairs.assets.village_resource' }
          },
          {
            path: 'village_contract/list',
            name: 'VillageContract',
            component: () => import('@/views/village_contract/index.vue'),
            meta: { title: '集体经济合同', i18nKey: 'menu.village_affairs.assets.village_contract' }
          },
          {
            path: 'village_contract_payment/list',
            name: 'VillageContractPayment',
            component: () => import('@/views/village_contract_payment/index.vue'),
            meta: { title: '合同款项收付', i18nKey: 'menu.village_affairs.assets.village_contract_payment' }
          },
          {
            path: 'village_fund_account/list',
            name: 'VillageFundAccount',
            component: () => import('@/views/village_fund_account/index.vue'),
            meta: { title: '村集体资金账户', i18nKey: 'menu.village_affairs.assets.village_fund_account' }
          },
          {
            path: 'village_fund_transaction/list',
            name: 'VillageFundTransaction',
            component: () => import('@/views/village_fund_transaction/index.vue'),
            meta: { title: '资金收支流水', i18nKey: 'menu.village_affairs.assets.village_fund_transaction' }
          },
          {
            path: 'village_fund_budget/list',
            name: 'VillageFundBudget',
            component: () => import('@/views/village_fund_budget/index.vue'),
            meta: { title: '村级年度财务预算', i18nKey: 'menu.village_affairs.assets.village_fund_budget' }
          }
        ]
      },
      {
        path: 'service',
        component: GroupView,
        meta: { title: '便民服务', i18nKey: 'menu.village_affairs.service' },
        children: [
          {
            path: 'village_service_item/list',
            name: 'VillageServiceItem',
            component: () => import('@/views/village_service_item/index.vue'),
            meta: { title: '便民服务事项', i18nKey: 'menu.village_affairs.service.village_service_item' }
          },
          {
            path: 'village_service_apply/list',
            name: 'VillageServiceApply',
            component: () => import('@/views/village_service_apply/index.vue'),
            meta: { title: '便民办事申请', i18nKey: 'menu.village_affairs.service.village_service_apply' }
          },
          {
            path: 'village_service_material/list',
            name: 'VillageServiceMaterial',
            component: () => import('@/views/village_service_material/index.vue'),
            meta: { title: '办事申报材料', i18nKey: 'menu.village_affairs.service.village_service_material' }
          },
          {
            path: 'village_service_flow/list',
            name: 'VillageServiceFlow',
            component: () => import('@/views/village_service_flow/index.vue'),
            meta: { title: '办事办理环节', i18nKey: 'menu.village_affairs.service.village_service_flow' }
          },
          {
            path: 'village_service_evaluate/list',
            name: 'VillageServiceEvaluate',
            component: () => import('@/views/village_service_evaluate/index.vue'),
            meta: { title: '办件评价反馈', i18nKey: 'menu.village_affairs.service.village_service_evaluate' }
          },
          {
            path: 'village_service_agent/list',
            name: 'VillageServiceAgent',
            component: () => import('@/views/village_service_agent/index.vue'),
            meta: { title: '帮办代办员管理', i18nKey: 'menu.village_affairs.service.village_service_agent' }
          }
        ]
      },
      {
        path: 'env',
        component: GroupView,
        meta: { title: '人居环境', i18nKey: 'menu.village_affairs.env' },
        children: [
          {
            path: 'village_env_inspect/list',
            name: 'VillageEnvInspect',
            component: () => import('@/views/village_env_inspect/index.vue'),
            meta: { title: '人居环境检查', i18nKey: 'menu.village_affairs.env.village_env_inspect' }
          },
          {
            path: 'village_env_issue/list',
            name: 'VillageEnvIssue',
            component: () => import('@/views/village_env_issue/index.vue'),
            meta: { title: '环境问题工单', i18nKey: 'menu.village_affairs.env.village_env_issue' }
          },
          {
            path: 'village_env_clean_task/list',
            name: 'VillageEnvCleanTask',
            component: () => import('@/views/village_env_clean_task/index.vue'),
            meta: { title: '保洁清运任务', i18nKey: 'menu.village_affairs.env.village_env_clean_task' }
          },
          {
            path: 'village_env_facility/list',
            name: 'VillageEnvFacility',
            component: () => import('@/views/village_env_facility/index.vue'),
            meta: { title: '环卫设施台账', i18nKey: 'menu.village_affairs.env.village_env_facility' }
          }
        ]
      },
      {
        path: 'supervise',
        component: GroupView,
        meta: { title: '任务督办', i18nKey: 'menu.village_affairs.supervise' },
        children: [
          {
            path: 'village_task/list',
            name: 'VillageTask',
            component: () => import('@/views/village_task/index.vue'),
            meta: { title: '重点工作督办', i18nKey: 'menu.village_affairs.supervise.village_task' }
          },
          {
            path: 'village_task_assign/list',
            name: 'VillageTaskAssign',
            component: () => import('@/views/village_task_assign/index.vue'),
            meta: { title: '督办任务分派', i18nKey: 'menu.village_affairs.supervise.village_task_assign' }
          },
          {
            path: 'village_task_feedback/list',
            name: 'VillageTaskFeedback',
            component: () => import('@/views/village_task_feedback/index.vue'),
            meta: { title: '督办办理反馈', i18nKey: 'menu.village_affairs.supervise.village_task_feedback' }
          },
          {
            path: 'village_task_score/list',
            name: 'VillageTaskScore',
            component: () => import('@/views/village_task_score/index.vue'),
            meta: { title: '督办考核评分', i18nKey: 'menu.village_affairs.supervise.village_task_score' }
          }
        ]
      },
      {
        path: 'decision',
        component: GroupView,
        meta: { title: '决策分析', i18nKey: 'menu.village_affairs.decision' },
        children: [
          {
            path: 'village_dashboard_metric/list',
            name: 'VillageDashboardMetric',
            component: () => import('@/views/village_dashboard_metric/index.vue'),
            meta: { title: '村情大屏指标', i18nKey: 'menu.village_affairs.decision.village_dashboard_metric' }
          },
          {
            path: 'village_dashboard_snapshot/list',
            name: 'VillageDashboardSnapshot',
            component: () => import('@/views/village_dashboard_snapshot/index.vue'),
            meta: { title: '大屏数据快照', i18nKey: 'menu.village_affairs.decision.village_dashboard_snapshot' }
          },
          {
            path: 'village_mood_log/list',
            name: 'VillageMoodLog',
            component: () => import('@/views/village_mood_log/index.vue'),
            meta: { title: '民情日志记录', i18nKey: 'menu.village_affairs.decision.village_mood_log' }
          },
          {
            path: 'village_mood_visit/list',
            name: 'VillageMoodVisit',
            component: () => import('@/views/village_mood_visit/index.vue'),
            meta: { title: '民情走访记录', i18nKey: 'menu.village_affairs.decision.village_mood_visit' }
          },
          {
            path: 'village_mood_tag/list',
            name: 'VillageMoodTag',
            component: () => import('@/views/village_mood_tag/index.vue'),
            meta: { title: '民情标签管理', i18nKey: 'menu.village_affairs.decision.village_mood_tag' }
          },
          {
            path: 'village_assess_plan/list',
            name: 'VillageAssessPlan',
            component: () => import('@/views/village_assess_plan/index.vue'),
            meta: { title: '村干考核方案', i18nKey: 'menu.village_affairs.decision.village_assess_plan' }
          },
          {
            path: 'village_assess_score/list',
            name: 'VillageAssessScore',
            component: () => import('@/views/village_assess_score/index.vue'),
            meta: { title: '考核打分明细', i18nKey: 'menu.village_affairs.decision.village_assess_score' }
          },
          {
            path: 'village_assess_result/list',
            name: 'VillageAssessResult',
            component: () => import('@/views/village_assess_result/index.vue'),
            meta: { title: '考核结果汇总', i18nKey: 'menu.village_affairs.decision.village_assess_result' }
          },
          {
            path: 'village_notice/list',
            name: 'VillageNotice',
            component: () => import('@/views/village_notice/index.vue'),
            meta: { title: '村务通知公告', i18nKey: 'menu.village_affairs.decision.village_notice' }
          },
          {
            path: 'village_stat_report/list',
            name: 'VillageStatReport',
            component: () => import('@/views/village_stat_report/index.vue'),
            meta: { title: '村务统计报表', i18nKey: 'menu.village_affairs.decision.village_stat_report' }
          }
        ]
      },
      {
        path: 'system',
        component: GroupView,
        meta: { title: '系统管理', i18nKey: 'menu.village_affairs.system' },
        children: [
          {
            path: 'approval/list',
            name: 'Approval',
            component: () => import('@/views/approval/index.vue'),
            meta: { title: '审批单', i18nKey: 'menu.village_affairs.system.approval' }
          },
          {
            path: 'approval_node/list',
            name: 'ApprovalNode',
            component: () => import('@/views/approval_node/index.vue'),
            meta: { title: '审批节点', i18nKey: 'menu.village_affairs.system.approval_node' }
          },
          {
            path: 'attachment/list',
            name: 'Attachment',
            component: () => import('@/views/attachment/index.vue'),
            meta: { title: '附件管理', i18nKey: 'menu.village_affairs.system.attachment' }
          },
          {
            path: 'operation_log/list',
            name: 'OperationLog',
            component: () => import('@/views/operation_log/index.vue'),
            meta: { title: '操作日志', i18nKey: 'menu.village_affairs.system.operation_log' }
          },
          {
            path: 'notice/list',
            name: 'Notice',
            component: () => import('@/views/notice/index.vue'),
            meta: { title: '通知公告', i18nKey: 'menu.village_affairs.system.notice' }
          },
          {
            path: 'document/list',
            name: 'Document',
            component: () => import('@/views/document/index.vue'),
            meta: { title: '文档管理', i18nKey: 'menu.village_affairs.system.document' }
          },
          {
            path: 'task/list',
            name: 'Task',
            component: () => import('@/views/task/index.vue'),
            meta: { title: '任务管理', i18nKey: 'menu.village_affairs.system.task' }
          },
          {
            path: 'task_item/list',
            name: 'TaskItem',
            component: () => import('@/views/task_item/index.vue'),
            meta: { title: '任务明细', i18nKey: 'menu.village_affairs.system.task_item' }
          },
          {
            path: 'feedback/list',
            name: 'Feedback',
            component: () => import('@/views/feedback/index.vue'),
            meta: { title: '意见反馈', i18nKey: 'menu.village_affairs.system.feedback' }
          },
          {
            path: 'tag/list',
            name: 'Tag',
            component: () => import('@/views/tag/index.vue'),
            meta: { title: '标签管理', i18nKey: 'menu.village_affairs.system.tag' }
          },
          {
            path: 'tag_ref/list',
            name: 'TagRef',
            component: () => import('@/views/tag_ref/index.vue'),
            meta: { title: '标签关联', i18nKey: 'menu.village_affairs.system.tag_ref' }
          },
          {
            path: 'dict/list',
            name: 'Dict',
            component: () => import('@/views/dict/index.vue'),
            meta: { title: '数据字典', i18nKey: 'menu.village_affairs.system.dict' }
          },
          {
            path: 'config/list',
            name: 'Config',
            component: () => import('@/views/config/index.vue'),
            meta: { title: '系统配置', i18nKey: 'menu.village_affairs.system.config' }
          },
          {
            path: 'audit_trail/list',
            name: 'AuditTrail',
            component: () => import('@/views/audit_trail/index.vue'),
            meta: { title: '审计追踪', i18nKey: 'menu.village_affairs.system.audit_trail' }
          },
          {
            path: 'message/list',
            name: 'Message',
            component: () => import('@/views/message/index.vue'),
            meta: { title: '站内消息', i18nKey: 'menu.village_affairs.system.message' }
          }
        ]
      }
    ]
  },
]
