import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;
import com.baomidou.mybatisplus.generator.fill.Column;

import java.util.Collections;

public class CodeGenerator {
    public static void main(String[] args) {
        // 数据源配置（改成你的数据库URL、用户名、密码）
        String url = "jdbc:mysql://localhost:3306/xm_resource_manager?useUnicode=true&characterEncoding=utf8&serverTimezone=UTC";
        String username = "root";  // 你的数据库用户名
        String password = "123456";  // 你的数据库密码

        FastAutoGenerator.create(url, username, password)
                // 全局配置
                .globalConfig(builder ->
                                builder.author("Frank")  // 作者名（生成在注释里）
//                                .enableSpringdoc()  // 开启Swagger注解（可选，如果用API文档）
                                        .outputDir("D:\\GitProgress\\企业人力资源管理系统\\resource_manager\\temp")  // 输出目录（改成你的项目java路径）
                                        .commentDate("yyyy-MM-dd")  // 注释日期格式
                )
                // 包配置（生成的类放哪个包）
                .packageConfig(builder ->
                        builder.parent("com.example")  // 父包名（改成你的，如com.yourcompany.hrms）
                                .entity("entity")  // Entity包
                                .mapper("mapper")  // Mapper包
                                .service("service")  // Service包
                                .serviceImpl("service.impl")  // ServiceImpl包
                                .controller("controller")  // Controller包

                                .pathInfo(Collections.singletonMap(OutputFile.xml, "D:\\GitProgress\\企业人力资源管理系统\\resource_manager\\temp"))  // Mapper XML输出路径（改成你的resources/mapper）
                )
                // 策略配置
                .strategyConfig(builder ->
                        builder.addInclude("holiday")  // 指定要生成的表名（多个用逗号，填你的所有表）
                                .addTablePrefix("t_", "sys_")  // 忽略表前缀（如果你的表有，如t_admin，生成时去掉t_）
                                .entityBuilder().enableFileOverride()  // Entity策略
                                .enableLombok()  // 开启Lombok（@Data等注解）

                                .enableTableFieldAnnotation()  // 字段注解
                                .addTableFills(  // 这里添加填充字段！
                                        new Column("create_time", FieldFill.INSERT),  // create_time: 新增时填充
                                        new Column("update_time", FieldFill.INSERT_UPDATE)  // update_time: 新增/更新时填充
                                )
                                .mapperBuilder().enableFileOverride()  // Mapper策略
                                .enableMapperAnnotation()  // @Mapper注解
                                .serviceBuilder().enableFileOverride()  // Service策略
                                .formatServiceFileName("%sService")  // Service文件名格式
                                .formatServiceImplFileName("%sServiceImpl")
                                .controllerBuilder().enableFileOverride()  // Controller策略
                                .enableRestStyle()  // RESTful风格
                                .enableHyphenStyle()  // 驼峰转连字符

                )
                // 指定模板引擎（默认Velocity）
                .templateEngine(new VelocityTemplateEngine())
                // 执行生成
                .execute();
    }
}
