package com.example.exception;

import cn.hutool.log.Log;
import cn.hutool.log.LogFactory;
import com.example.common.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;

@ControllerAdvice  // 已移除basePackages，确保全局
public class GlobalExceptionHandler {

    private static final Log log = LogFactory.get();

    // 统一异常处理：兜底所有Exception
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result error(HttpServletRequest request, Exception e) {
        String originalUrl = getOriginalUrl(request);  // 修改：方法名微调为getOriginalUrl（更精确）
        log.error("系统异常信息：原始URL={}, 异常详情：{}", originalUrl, e);
        return Result.error();
    }

    // 专门处理CustomException
    @ExceptionHandler(CustomException.class)
    @ResponseBody
    public Result customError(HttpServletRequest request, CustomException e) {
        String originalUrl = getOriginalUrl(request);  // 修改：方法名微调
        log.error("自定义异常：原始URL={}, code={}, msg={}", originalUrl, e.getCode(), e.getMsg());
        return Result.error(e.getCode(), e.getMsg());
    }

    // 修改：辅助方法，构建完整的原始URL（包括协议、主机、端口和路径）
    private String getOriginalUrl(HttpServletRequest request) {
        // 1. 获取路径（优先从错误属性中取原始路径，如果不存在则fallback到当前路径）
        String path = (String) request.getAttribute("javax.servlet.error.request_uri");
        if (path == null) {
            path = request.getRequestURI();  // fallback，例如非错误转发场景
        }

        // 2. 获取协议、主机和端口（这些在错误转发中保持不变）
        String scheme = request.getScheme();  // http 或 https
        String serverName = request.getServerName();  // localhost 或域名
        int serverPort = request.getServerPort();  // 9090 等

        // 3. 构建完整URL（如果端口是80或443，则省略端口）
        StringBuilder urlBuilder = new StringBuilder();
        urlBuilder.append(scheme).append("://").append(serverName);
        if ((scheme.equals("http") && serverPort != 80) || (scheme.equals("https") && serverPort != 443)) {
            urlBuilder.append(":").append(serverPort);
        }
        urlBuilder.append(path);

        // 可选：如果需要包含查询参数（如 ?param=1），可以添加
        // String queryString = request.getQueryString();
        // if (queryString != null) {
        //     urlBuilder.append("?").append(queryString);
        // }

        return urlBuilder.toString();
    }
}
