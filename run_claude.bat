@echo off
REM Set environment variables
set ANTHROPIC_BASE_URL=https://open.bigmodel.cn/api/anthropic
set ANTHROPIC_AUTH_TOKEN=2613621f880a4fccbd61708f1a3c8c74.uCjxNM7oPhrIQaDM

REM Run claude command
@REM npx claude --dangerously-skip-permissions
npx claude --dangerously-skip-permissions
