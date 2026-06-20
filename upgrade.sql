-- =============================================
-- 花店系统升级脚本
-- =============================================

USE flowershop;

-- =============================================
-- 1. 修改现有表
-- =============================================

-- 商品表增加库存字段
ALTER TABLE t_product ADD COLUMN kucun INT DEFAULT 100;

-- 商品表增加多图字段
ALTER TABLE t_product ADD COLUMN imgpath2 VARCHAR(255);
ALTER TABLE t_product ADD COLUMN imgpath3 VARCHAR(255);

-- 分类表增加父级ID（二级分类）
ALTER TABLE t_fenlei ADD COLUMN parentid INT DEFAULT 0;

-- 公告表增加置顶和过期字段
ALTER TABLE t_gonggao ADD COLUMN zhiding INT DEFAULT 0;
ALTER TABLE t_gonggao ADD COLUMN guoqishijian VARCHAR(255);

-- 用户表增加头像字段
ALTER TABLE t_user ADD COLUMN touxiang VARCHAR(255);

-- =============================================
-- 2. 新建表
-- =============================================

-- 订单评价表
CREATE TABLE IF NOT EXISTS t_pinglun (
  id INT AUTO_INCREMENT PRIMARY KEY,
  dingdanid INT,
  userid INT,
  productid INT,
  username VARCHAR(255),
  pname VARCHAR(255),
  content TEXT,
  pinfen INT DEFAULT 5,
  shijian VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 商品收藏表
CREATE TABLE IF NOT EXISTS t_shoucang (
  id INT AUTO_INCREMENT PRIMARY KEY,
  userid INT,
  productid INT,
  pname VARCHAR(255),
  shijian VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 优惠券表
CREATE TABLE IF NOT EXISTS t_youhuijuan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  mingcheng VARCHAR(255),
  jine DOUBLE,
  menkan DOUBLE DEFAULT 0,
  shuliang INT DEFAULT 0,
  status INT DEFAULT 0,
  shijian VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 用户优惠券关联表
CREATE TABLE IF NOT EXISTS t_user_youhuijuan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  userid INT,
  youhuijuanid INT,
  mingcheng VARCHAR(255),
  jine DOUBLE,
  menkan DOUBLE DEFAULT 0,
  status INT DEFAULT 0,
  shijian VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 收货地址表
CREATE TABLE IF NOT EXISTS t_dizhi (
  id INT AUTO_INCREMENT PRIMARY KEY,
  userid INT,
  xingming VARCHAR(255),
  dianhua VARCHAR(255),
  dizhi VARCHAR(255),
  moren INT DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 浏览历史表
CREATE TABLE IF NOT EXISTS t_liulan (
  id INT AUTO_INCREMENT PRIMARY KEY,
  userid INT,
  productid INT,
  pname VARCHAR(255),
  shijian VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 操作日志表
CREATE TABLE IF NOT EXISTS t_log (
  id INT AUTO_INCREMENT PRIMARY KEY,
  userid INT,
  username VARCHAR(255),
  action VARCHAR(255),
  ip VARCHAR(255),
  shijian VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- 通知表
CREATE TABLE IF NOT EXISTS t_tongzhi (
  id INT AUTO_INCREMENT PRIMARY KEY,
  userid INT,
  title VARCHAR(255),
  content VARCHAR(255),
  status INT DEFAULT 0,
  shijian VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
