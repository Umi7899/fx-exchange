# GenAI Docker review

- 采纳“使用非 root 用户”：API 只读取 jar 并向 stdout 写日志，使用 `appuser` 可以降低容器进程权限；代价是应用不能再依赖 root 才能写入的目录或绑定低于 1024 的端口。
- 拒绝“直接改用 Alpine”：虽然镜像可能更小，但 libc、DNS 和 JVM 行为需要重新测量，不能为了体积牺牲已经验证过的运行环境。
- 对启动竞态问题的判断与实践一致：`depends_on` 只表示容器启动，数据库可用性必须由 healthcheck 加 `condition: service_healthy` 表达；单纯 sleep 或 restart 只是掩盖竞态。
- task05 已用独立数据库 healthcheck 和条件依赖启动成功；本次非 root 改动按要求先提交，未重复执行完整五服务重建验证。
