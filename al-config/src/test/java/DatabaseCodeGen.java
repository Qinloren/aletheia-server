import com.alibaba.druid.pool.DruidDataSource;
import com.mybatisflex.codegen.Generator;
import com.mybatisflex.codegen.config.GlobalConfig;
import com.mybatisflex.codegen.dialect.IDialect;

import java.nio.file.Paths;

public class DatabaseCodeGen {
    public static void main(String[] args) {
        try (DruidDataSource dataSource = new DruidDataSource()) {
            dataSource.setUrl("jdbc:mysql://127.0.0.1:3306/aletheia?characterEncoding=utf-8");
            dataSource.setUsername("aletheia");
            dataSource.setPassword("FtuU18XbR0u3p69Y");
            GlobalConfig globalConfig = createGlobalConfig();
            Generator generator = new Generator(dataSource, globalConfig, IDialect.MYSQL);
            generator.generate();
        }
    }

    public static GlobalConfig createGlobalConfig() {
        GlobalConfig globalConfig = new GlobalConfig();
        globalConfig.setBasePackage("com.zeeyeh.aletheia.config");
        globalConfig.setTablePrefix("al_");
        globalConfig.setGenerateTable("al_config", "al_config_group", "al_config_group", "al_config_log");
        globalConfig.setEntityGenerateEnable(true);
        globalConfig.setEntityWithLombok(true);
        globalConfig.setEntityJdkVersion(21);
        globalConfig.getJavadocConfig()
                        .setAuthor("Qinloren")
                                .setSince("1.0.0");
        globalConfig.setSourceDir(Paths.get(System.getProperty("user.dir"), "al-config", "src", "main", "java").toAbsolutePath().toString());
        globalConfig.setMapperXmlPath(Paths.get(System.getProperty("user.dir"), "al-config", "src", "main", "java").toAbsolutePath().toString());
        globalConfig.setEntityPackage(".model.entity");
        globalConfig.setMapperPackage(".mapper");
        globalConfig.setServiceGenerateEnable(true);
        globalConfig.setServicePackage(".service");
        globalConfig.setServiceImplPackage(".service.impl");
        globalConfig.setMapperGenerateEnable(true);
        return globalConfig;
    }
}
