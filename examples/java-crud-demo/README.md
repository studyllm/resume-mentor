# Java 订单项目体验样例

在可以读取项目文件的客户端打开此目录，加载 Resume Mentor，然后输入「分析当前 Java 项目，找出三个最值得提升我工程能力的实践机会」。

这是一个虚构的 Spring Boot 订单项目。它使用进程内存保存订单和库存，重启后清空。可以从订单与库存更新、列表查询、CSV 导出和 UTC 定时统计中找实践机会。

## 本地验证

使用 Java 17 和 Maven，在本目录运行。

```sh
mvn test
mvn spring-boot:run
```

默认端口为 8080，SKU 1 和 2 分别预置 50 和 25 件库存。服务启动后可新建、查询、导出和取消订单。

```sh
curl -H 'Content-Type: application/json' -d '{"sku":1,"quantity":2}' http://localhost:8080/orders
curl 'http://localhost:8080/orders?status=OPEN&sku=1'
curl 'http://localhost:8080/orders/export?sku=1'
curl -X POST http://localhost:8080/orders/1/cancel
```
