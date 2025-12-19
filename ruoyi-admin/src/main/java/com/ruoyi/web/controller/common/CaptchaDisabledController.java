package com.ruoyi.web.controller.common;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.domain.AjaxResult;

/**
 * 验证码接口（已禁用，用于向前端兼容）
 *
 * @author ruoyi
 */
@RestController
@RequestMapping({"/", "/dev-api"})
public class CaptchaDisabledController
{
    /**
     * 验证码接口（已禁用）
     * 返回固定结果，向前端兼容
     */
    @GetMapping("/captchaImage")
    public AjaxResult captcha()
    {
        // 验证码功能已禁用，返回空结果
        // 前端应该跳过验证码校验
        return AjaxResult.success().put("captchaEnabled", false);
    }
}