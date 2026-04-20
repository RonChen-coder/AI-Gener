# =============================================
# 签到系统 API 测试 curl 命令
# =============================================
# Base URL
BASE_URL="http://localhost:8080"

# =============================================
# 1. 注册教师 (无需认证)
# =============================================
curl -X POST "${BASE_URL}/api/teachers" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123",
    "name": "管理员",
    "phone": "13800138000"
  }'

# =============================================
# 2. 教师登录 (无需认证)
# =============================================
curl -X POST "${BASE_URL}/api/teachers/login" \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
# 登录成功会返回 token，复制这里返回的 token 替换下方的 YOUR_TOKEN

# =============================================
# 3. 添加学生 (需要认证)
# =============================================
curl -X POST "${BASE_URL}/api/students" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "studentNo": "2024001",
    "name": "张三",
    "className": "计算机1班",
    "phone": "13900139000"
  }'

# =============================================
# 4. 获取所有学生
# =============================================
curl -X GET "${BASE_URL}/api/students" \
  -H "Authorization: Bearer YOUR_TOKEN"

# =============================================
# 5. 学生签到
# =============================================
curl -X POST "${BASE_URL}/api/sign-records/sign-in" \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "studentNo": "2024001"
  }'

# =============================================
# 6. 获取所有签到记录
# =============================================
curl -X GET "${BASE_URL}/api/sign-records" \
  -H "Authorization: Bearer YOUR_TOKEN"

# =============================================
# 7. 按日期查询签到记录 (2026-04-16 格式)
# =============================================
curl -X GET "${BASE_URL}/api/sign-records/date/2026-04-16" \
  -H "Authorization: Bearer YOUR_TOKEN"

# =============================================
# 8. 按班级查询签到记录
# =============================================
curl -X GET "${BASE_URL}/api/sign-records/class/计算机1班?date=2026-04-16" \
  -H "Authorization: Bearer YOUR_TOKEN"

# =============================================
# 9. 搜索签到记录
# =============================================
curl -X GET "${BASE_URL}/api/sign-records/search?keyword=张三" \
  -H "Authorization: Bearer YOUR_TOKEN"
