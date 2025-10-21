package br.com.exemplo.config;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import br.com.exemplo.dao.Database;

@WebListener
public class AppInitializer implements ServletContextListener {
    public void contextInitialized(ServletContextEvent sce) {
        Database.init();
    }
    public void contextDestroyed(ServletContextEvent sce) {
        // Encerrar recursos se necessário
    }
}
