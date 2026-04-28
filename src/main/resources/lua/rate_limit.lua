-- KEYS[1] : 限流 key（如 "rate_limit:user:123"）
-- ARGV[1] : 令牌生成速率（每秒多少个），单位：个/秒
-- ARGV[2] : 桶容量（最多存储多少令牌）
-- ARGV[3] : 当前时间戳（毫秒）

local key = KEYS[1]
local rate = tonumber(ARGV[1])
local capacity = tonumber(ARGV[2])
local now = tonumber(ARGV[3])
local requested = 1  -- 每次请求消耗 1 个令牌

-- 获取当前桶状态
local last_tokens = redis.call("hget", key, "last_tokens")
local last_time = redis.call("hget", key, "last_time")
if last_tokens == false then
    last_tokens = capacity
    last_time = now
end
last_tokens = tonumber(last_tokens)
last_time = tonumber(last_time)

-- 计算这段时间内新增的令牌数
local delta = math.max(0, now - last_time)
local filled_tokens = math.min(capacity, last_tokens + delta * rate / 1000)

-- 判断是否有足够令牌
if filled_tokens >= requested then
    local new_tokens = filled_tokens - requested
    redis.call("hset", key, "last_tokens", new_tokens)
    redis.call("hset", key, "last_time", now)
    return {1, new_tokens}  -- 允许通过，返回剩余令牌数
else
    return {0, filled_tokens}  -- 拒绝，返回当前令牌数
end