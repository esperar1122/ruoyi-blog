@echo off
REM Set environment variables
set ANTHROPIC_BASE_URL=https://open.bigmodel.cn/api/anthropic
set ANTHROPIC_AUTH_TOKEN=00dbf1d8807447dc8ac08a96d44ee255.CCThh4u2foTr4987

REM Run claude command
@REM npx claude --dangerously-skip-permissions
npx claude --dangerously-skip-permissions
