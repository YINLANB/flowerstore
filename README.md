# 🌸 网上花店系统 (Flower Store)

基于 Java Servlet + JSP + MySQL 的在线花店购物系统，支持前台商品浏览、购物车、订单管理，以及后台数据统计、商品管理、订单处理等完整功能。

---

## 📋 目录

- [功能特性](#功能特性)
- [技术栈](#技术栈)
- [项目结构](#项目结构)
- [环境要求](#环境要求)
- [安装部署](#安装部署)
- [数据库配置](#数据库配置)
- [账号信息](#账号信息)
- [功能说明](#功能说明)
- [新增功能](#新增功能)
- [常见问题](#常见问题)

---

## 🚀 功能特性

### 前台功能（用户端）
- 用户注册、登录、退出
- 商品浏览、搜索、分类筛选、价格区间筛选
- 商品详情查看（多图展示、库存显示）
- 购物车管理（添加、修改数量、删除、批量操作）
- 订单管理（下单、查看、取消未处理订单）
- 商品收藏/心愿单
- 订单评价（评分+评论）
- 优惠券领取与使用
- 收货地址管理（多个地址、设置默认）
- 浏览历史记录
- 站内通知
- 用户头像上传
- 找回密码
- 记住密码

### 后台功能（管理端）
- 数据统计仪表盘（今日订单、销售额、用户数等）
- 分类管理（支持二级分类）
- 商品管理（增删改查、库存管理、多图上传、推荐设置）
- 公告管理（增删改查、置顶功能）
- 订单管理（查看、处理、取消、批量删除）
- 用户管理（查看、删除、批量删除）
- 优惠券管理（创建、编辑、发放给用户）
- 评价管理（查看、删除）
- 收货地址管理（查看、删除）
- 操作日志记录

---

## 🛠 技术栈

| 技术 | 说明 |
|------|------|
| Java 8 | 后端开发语言 |
| Servlet 2.5 | Web 框架 |
| JSP + JSTL | 页面展示 |
| MySQL 8.0 | 数据库 |
| Tomcat 8.5 | Web 服务器 |
| jQuery | 前端交互 |
| SmartUpload | 文件上传组件 |

---

## 📁 项目结构

```
flowerstore/
├── src/                          # Java 源码
│   └── com/flower/
│       ├── bean/                 # 实体类（14个）
│       │   ├── User.java         # 用户
│       │   ├── Product.java      # 商品
│       │   ├── Fenlei.java       # 分类
│       │   ├── Gonggao.java      # 公告
│       │   ├── Dingdan.java      # 订单
│       │   ├── Gouwuche.java     # 购物车
│       │   ├── Pinglun.java      # 评价
│       │   ├── Shoucang.java     # 收藏
│       │   ├── Youhuijuan.java   # 优惠券
│       │   ├── UserYouhuijuan.java # 用户优惠券
│       │   ├── Dizhi.java        # 收货地址
│       │   ├── Liulan.java       # 浏览历史
│       │   ├── Log.java          # 操作日志
│       │   └── Tongzhi.java      # 通知
│       ├── dao/                  # 数据访问层（15个）
│       │   ├── BaseDao.java      # 基础DAO（通用CRUD）
│       │   ├── UserDao.java
│       │   ├── ProductDao.java
│       │   └── ...
│       ├── servlet/              # Servlet控制器
│       │   ├── IndexServlet.java # 前台请求处理
│       │   ├── ManageServlet.java # 后台请求处理
│       │   └── ShouyeServlet.java # 首页请求处理
│       └── util/                 # 工具类
│           ├── DBConn.java       # 数据库连接池
│           ├── Pager.java        # 分页工具
│           ├── PasswordUtil.java # 密码加密（SHA-256）
│           ├── VerifyCode.java   # 验证码生成
│           ├── QueryParam.java   # 查询参数封装
│           ├── Util.java         # 通用工具
│           ├── Arith.java        # 精确计算
│           └── Fenye.java        # 内存分页
├── WebRoot/                      # Web资源
│   ├── *.jsp                     # 前台页面（23个）
│   ├── head.jsp                  # 公共头部导航
│   ├── left.jsp                  # 公共侧边栏
│   ├── style.css                 # 样式表
│   ├── resp.css                  # 响应式样式
│   ├── images/                   # 图片资源
│   ├── js/                       # JavaScript
│   ├── uploadfile/               # 上传文件目录
│   ├── manage/                   # 后台页面（21个）
│   │   ├── index.jsp             # 仪表盘
│   │   ├── head.jsp              # 后台头部
│   │   ├── left.jsp              # 后台侧边栏
│   │   ├── login.jsp             # 管理员登录
│   │   ├── fenlei/               # 分类管理页面
│   │   ├── product/              # 商品管理页面
│   │   ├── gonggao/              # 公告管理页面
│   │   ├── dingdan/              # 订单管理页面
│   │   ├── user/                 # 用户管理页面
│   │   ├── youhuijuan/           # 优惠券管理页面
│   │   ├── pinglun/              # 评价管理页面
│   │   ├── dizhi/                # 地址管理页面
│   │   └── log/                  # 日志管理页面
│   └── WEB-INF/
│       ├── web.xml               # Servlet配置
│       ├── classes/              # 编译后的class文件
│       └── lib/                  # 依赖JAR包
├── flowerstore.sql               # 基础数据库脚本
├── upgrade.sql                   # 升级脚本（新增表和字段）
└── README.md                     # 项目说明文档
```

---

## 💻 环境要求

| 软件 | 版本要求 |
|------|----------|
| JDK | 1.8+ |
| MySQL | 5.7+ 或 8.0+ |
| Tomcat | 8.5+ 或 9.0+ |
| 浏览器 | Chrome、Firefox、Edge 等现代浏览器 |

---

## 📦 安装部署

### 1. 克隆/下载项目

将项目下载到本地目录，例如 `e:\123\15\flowerstore`

### 2. 创建数据库

```sql
-- 执行基础脚本
mysql -u root -p < flowerstore.sql

-- 执行升级脚本（新增功能）
mysql -u root -p flowershop < upgrade.sql
```

### 3. 修改数据库配置

编辑 `src/com/flower/util/DBConn.java`，修改数据库连接信息：

```java
private static String username = "root";        // 数据库用户名
private static String password = "123456";       // 数据库密码
private static String url = "jdbc:mysql://localhost:3306/flowershop?characterEncoding=utf-8&serverTimezone=GMT%2B8";
```

### 4. 部署到 Tomcat

**方式一：手动部署**
```bash
# 复制 WebRoot 内容到 Tomcat webapps
cp -r WebRoot/* {TOMCAT_HOME}/webapps/flowerstore/

# 编译 Java 源码
javac -encoding UTF-8 -source 1.8 -target 1.8 \
  -cp "{TOMCAT_HOME}/lib/servlet-api.jar;WebRoot/WEB-INF/lib/*.jar" \
  -d {TOMCAT_HOME}/webapps/flowerstore/WEB-INF/classes \
  src/com/flower/**/*.java
```

**方式二：IDE 部署**
1. 使用 IntelliJ IDEA 或 Eclipse 导入项目
2. 配置 Tomcat 服务器
3. 添加项目到 Tomcat
4. 启动服务器

### 5. 访问应用

- 前台首页：http://localhost:8080/flowerstore/
- 后台管理：http://localhost:8080/flowerstore/manage/login.jsp

---

## 🗄 数据库配置

### 数据库名：`flowershop`

### 表结构总览（共14张表）

| 表名 | 说明 | 关键字段 |
|------|------|----------|
| t_user | 用户表 | username, password, role, touxiang |
| t_product | 商品表 | pname, jiage, kucun, imgpath, xiaoliang |
| t_fenlei | 分类表 | fname, parentid |
| t_gonggao | 公告表 | biaoti, neirong, zhiding |
| t_dingdan | 订单表 | orderid, status, zongjia, xiangqing |
| t_gouwuche | 购物车表 | userid, pid, shuliang |
| t_pinglun | 评价表 | dingdanid, content, pinfen |
| t_shoucang | 收藏表 | userid, productid |
| t_youhuijuan | 优惠券表 | mingcheng, jine, menkan |
| t_user_youhuijuan | 用户优惠券表 | userid, youhuijuanid, status |
| t_dizhi | 收货地址表 | userid, xingming, dianhua, dizhi |
| t_liulan | 浏览历史表 | userid, productid |
| t_log | 操作日志表 | username, action, ip |
| t_tongzhi | 通知表 | userid, title, content, status |

---

## 🔐 账号信息

### 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | 111111 |
| 普通用户 | 111111 | 111111 |
| 普通用户 | 222222 | 222222 |

> 密码使用 SHA-256 + 盐值加密存储

---

## 📖 功能说明

### 前台用户操作流程

```
浏览商品 → 加入购物车 → 填写收货信息 → 选择优惠券 → 提交订单 → 等待处理 → 收货评价
```

### 后台管理操作流程

```
登录后台 → 查看数据统计 → 管理商品/分类/公告 → 处理订单 → 管理用户/优惠券/评价
```

### 订单状态流转

```
未处理 → 已处理（管理员确认）
未处理 → 已取消（用户取消）
```

---

## 🆕 新增功能

本项目在原有基础上新增了以下功能：

### 用户端新增
1. **订单取消** - 未处理订单可取消，自动回退库存
2. **购物车批量操作** - 全选、批量修改数量
3. **商品收藏** - 收藏感兴趣的商品
4. **订单评价** - 收货后评价打分
5. **优惠券系统** - 领取优惠券，下单时抵扣
6. **收货地址管理** - 多地址管理，设置默认地址
7. **浏览历史** - 记录最近浏览的商品
8. **站内通知** - 订单状态变更通知
9. **头像上传** - 个人头像设置
10. **找回密码** - 通过手机号验证重置密码
11. **记住密码** - Cookie 自动登录

### 管理端新增
1. **数据统计仪表盘** - 今日订单数、销售额、用户数、商品数
2. **库存管理** - 商品库存数量，下单自动扣减
3. **商品多图** - 支持上传3张商品图片
4. **二级分类** - 分类支持父子层级
5. **公告置顶** - 重要公告置顶显示
6. **优惠券管理** - 创建、编辑、发放优惠券
7. **评价管理** - 查看、删除用户评价
8. **操作日志** - 记录管理员操作行为
9. **批量删除** - 商品、订单、用户支持批量删除

### 安全增强
1. **密码加密** - SHA-256 + 盐值加密
2. **XSS 防护** - 输出内容 HTML 转义
3. **SQL 注入防护** - 参数化查询
4. **Session 安全** - 登录后重新生成 Session
5. **安全解析** - 数值解析异常处理

### 响应式适配
1. **Viewport 标签** - 所有页面已添加
2. **响应式 CSS** - 平板和手机端适配

---

## ❓ 常见问题

### Q: 数据库连接失败？
A: 检查 `DBConn.java` 中的数据库用户名、密码和连接地址是否正确。确保 MySQL 服务已启动。

### Q: 页面显示 500 错误？
A: 检查 Tomcat 日志（`logs/catalina.out`），通常是数据库连接或编译问题。确保已执行 `upgrade.sql` 脚本。

### Q: 中文乱码？
A: 确保数据库使用 UTF-8 编码，Tomcat 的 `logging.properties` 中控制台编码设置为 GBK。

### Q: 文件上传失败？
A: 检查 `WebRoot/uploadfile/` 目录是否有写入权限。上传文件大小限制为 15MB。

### Q: 如何添加新商品分类？
A: 登录后台 → 分类管理 → 添加分类 → 可选择父分类创建二级分类。

---

## 📝 更新日志

### v2.0 (2026-06-20)
- 新增 8 个实体类和 DAO
- 新增 22 项前台功能
- 新增 18 项后台功能
- 新增数据统计仪表盘
- 新增响应式适配
- 修复 JS 语法错误
- 修复 URI 数组越界风险
- 启用密码加密
- 添加 XSS 防护
- 添加 Session 安全加固

### v1.0 (初始版本)
- 基础商品浏览和搜索
- 购物车和订单管理
- 后台基础管理功能

---

## 📄 许可证

本项目仅供学习交流使用。
