# 项目长期记忆

## 用户学习偏好
- 不喜欢死记源码行号和抽象调用链，明确反馈"太抽象、不好记、不知道有什么用"。
- 适合的教学方式：先用生活比喻建立直觉（如 BeanDefinition=菜谱、BeanFactory=厨房、getBean=点菜），再把链路翻译成"故障定位地图"——每段链路对应一类实际 bug 现象。
- 推荐采用"现象倒推"练习：给一个报错/异常现象，让用户自己判断出在链路哪一段，而不是顺着方法一路读下去。
- 行号只用于打断点，不要要求记忆；讲课时少报行号、多讲设计动机和排查价值。

## 待回顾（TAG）

### TAG: ignoreDependencyInterface —— 等学到依赖注入再回来
- 打 tag 时间：2026-12-10。用户表示不理解 ignore 逻辑，原因是还没学依赖注入流程，主动要求先跳过、不深究。
- 卡点定位：`prepareBeanFactory` 第③组里的 `ignoreDependencyInterface(ApplicationContextAware.class)` 等 6 个接口调用。
- 源码位置：`AbstractApplicationContext:698-704`（调用处）；`AbstractAutowireCapableBeanFactory.isExcludedFromDependencyCheck:1609`；`AutowireUtils.isSetterDefinedInInterface:110`。
- 已确认的结论（回头时不用重新讲）：判断单位是逐个 PropertyDescriptor，两条件同时满足才排除——类实现了被 ignore 的接口 且 接口里定义了同名同参的 setter。所以 `setApplicationContext()` 被排除、`setA()` 不排除。ignore 只挡 autowire byName/byType 与依赖检查，不挡 @Autowired 与 XML 显式 `<property>`。
- 回头时机：学到 `populateBean` / 依赖注入流程时，主动提醒用户回来重看这一段，届时用"从货架拿 vs 门口递"的比喻串起来即可。
