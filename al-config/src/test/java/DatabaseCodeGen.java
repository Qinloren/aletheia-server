import com.alibaba.druid.pool.DruidDataSource;
import com.mybatisflex.codegen.Generator;
import com.mybatisflex.codegen.config.GlobalConfig;
import com.mybatisflex.codegen.dialect.IDialect;

import java.nio.file.Paths;

public class DatabaseCodeGen {
    public static final String MODULE_NAME = "config";
    private static final String[] TABLES = {
            "al_config",
            "al_config_group",
            "al_config_group",
            "al_config_log"
    };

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
        globalConfig.setBasePackage("com.zeeyeh.aletheia." + MODULE_NAME);
        globalConfig.setTablePrefix("al_");
        globalConfig.setGenerateTable(TABLES);
        globalConfig.setEntityGenerateEnable(true);
        globalConfig.setEntityWithLombok(true);
        globalConfig.setEntityJdkVersion(21);
        globalConfig.getJavadocConfig()
                        .setAuthor("Qinloren")
                                .setSince("1.0.0");
        globalConfig.setSourceDir(Paths.get(System.getProperty("user.dir"), "al-" + MODULE_NAME, "src", "main", "java").toAbsolutePath().toString());
        globalConfig.setMapperXmlPath(Paths.get(System.getProperty("user.dir"), "al-" + MODULE_NAME, "src", "main", "resources", "mapper").toAbsolutePath().toString());
        globalConfig.setEntityPackage("com.zeeyeh.aletheia." + MODULE_NAME + ".model.entity");
        globalConfig.setMapperPackage("com.zeeyeh.aletheia." + MODULE_NAME + ".mapper");
        globalConfig.setServiceGenerateEnable(true);
        globalConfig.setServicePackage("com.zeeyeh.aletheia." + MODULE_NAME + ".service");
        globalConfig.setServiceImplPackage("com.zeeyeh.aletheia." + MODULE_NAME + ".service.impl");
        globalConfig.setMapperGenerateEnable(true);
        return globalConfig;
    }
}
